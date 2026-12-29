# Supply365 frontend dev server: serves static files and proxies /api/* to the backend (avoids CORS).
# Usage: pwsh -File dev-server.ps1 [-Port 5500] [-Backend http://localhost:8085]
param(
    [int]$Port = 5500,
    [string]$Backend = 'http://localhost:8085'
)

$ErrorActionPreference = 'Stop'
$root = [System.IO.Path]::GetFullPath($PSScriptRoot).TrimEnd('\') + '\'
$Backend = $Backend.TrimEnd('/')

$mime = @{
    '.html' = 'text/html; charset=utf-8'; '.css' = 'text/css; charset=utf-8'
    '.js' = 'application/javascript; charset=utf-8'; '.json' = 'application/json; charset=utf-8'
    '.png' = 'image/png'; '.jpg' = 'image/jpeg'; '.jpeg' = 'image/jpeg'; '.svg' = 'image/svg+xml'
    '.ico' = 'image/x-icon'; '.md' = 'text/plain; charset=utf-8'
}

$client = [System.Net.Http.HttpClient]::new()
$client.Timeout = [TimeSpan]::FromSeconds(60)

$listener = [System.Net.HttpListener]::new()
$listener.Prefixes.Add("http://localhost:$Port/")
$listener.Start()
Write-Host "Supply365 frontend running at http://localhost:$Port/  (proxying /api -> $Backend)"

function Send-Bytes($res, [int]$status, [string]$type, [byte[]]$bytes) {
    $res.StatusCode = $status
    if ($type) { $res.ContentType = $type }
    $res.ContentLength64 = $bytes.Length
    $res.OutputStream.Write($bytes, 0, $bytes.Length)
}

function Send-Text($res, [int]$status, [string]$type, [string]$text) {
    Send-Bytes $res $status $type ([System.Text.Encoding]::UTF8.GetBytes($text))
}

function Invoke-Proxy($req, $res) {
    $target = $Backend + $req.Url.PathAndQuery
    $msg = [System.Net.Http.HttpRequestMessage]::new([System.Net.Http.HttpMethod]::new($req.HttpMethod), $target)
    if ($req.HasEntityBody) {
        $ms = [System.IO.MemoryStream]::new()
        $req.InputStream.CopyTo($ms)
        $msg.Content = [System.Net.Http.ByteArrayContent]::new($ms.ToArray())
        if ($req.ContentType) {
            $msg.Content.Headers.ContentType = [System.Net.Http.Headers.MediaTypeHeaderValue]::Parse($req.ContentType)
        }
    }
    # "auth" carries the employee login credentials (Base64 of email:password).
    foreach ($name in 'Accept', 'auth') {
        if ($req.Headers[$name]) { [void]$msg.Headers.TryAddWithoutValidation($name, $req.Headers[$name]) }
    }
    try {
        $resp = $client.SendAsync($msg).GetAwaiter().GetResult()
        $body = $resp.Content.ReadAsByteArrayAsync().GetAwaiter().GetResult()
        $type = if ($resp.Content.Headers.ContentType) { $resp.Content.Headers.ContentType.ToString() } else { $null }
        Send-Bytes $res ([int]$resp.StatusCode) $type $body
        return [int]$resp.StatusCode
    } catch {
        $err = @{ message = "Backend not reachable at $Backend. Is the WIMS service running?" } | ConvertTo-Json -Compress
        Send-Text $res 502 'application/json; charset=utf-8' $err
        return 502
    }
}

function Send-Static($req, $res) {
    $rel = [Uri]::UnescapeDataString($req.Url.AbsolutePath).TrimStart('/')
    if ([string]::IsNullOrEmpty($rel)) { $rel = 'index.html' }
    $full = [System.IO.Path]::GetFullPath((Join-Path $root $rel))
    if (-not $full.StartsWith($root, [StringComparison]::OrdinalIgnoreCase)) {
        Send-Text $res 403 'text/plain' 'Forbidden'; return 403
    }
    if (Test-Path $full -PathType Container) { $full = Join-Path $full 'index.html' }
    if (-not (Test-Path $full -PathType Leaf)) {
        Send-Text $res 404 'text/plain' 'Not found'; return 404
    }
    $ext = [System.IO.Path]::GetExtension($full).ToLowerInvariant()
    $type = if ($mime.ContainsKey($ext)) { $mime[$ext] } else { 'application/octet-stream' }
    $res.Headers['Cache-Control'] = 'no-cache'
    Send-Bytes $res 200 $type ([System.IO.File]::ReadAllBytes($full))
    return 200
}

try {
    while ($listener.IsListening) {
        $ctx = $listener.GetContext()
        $req = $ctx.Request; $res = $ctx.Response
        $status = 500
        try {
            if ($req.Url.AbsolutePath.StartsWith('/api/', [StringComparison]::OrdinalIgnoreCase)) {
                $status = Invoke-Proxy $req $res
            } else {
                $status = Send-Static $req $res
            }
        } catch {
            try { Send-Text $res 500 'text/plain' 'Internal server error' } catch { }
            Write-Host "Error: $($_.Exception.Message)"
        } finally {
            Write-Host ("{0:HH:mm:ss} {1} {2} -> {3}" -f (Get-Date), $req.HttpMethod, $req.Url.PathAndQuery, $status)
            $res.Close()
        }
    }
} finally {
    $listener.Stop()
    $client.Dispose()
}
