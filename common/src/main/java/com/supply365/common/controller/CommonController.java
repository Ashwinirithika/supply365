package com.supply365.common.controller;

import com.supply365.common.exceptions.InvalidCredentialsException;
import com.supply365.common.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

@RestController
@RequestMapping("/api/v1/common")
public class CommonController {
    private AuthService authService;

    @Autowired
    public CommonController(AuthService authService){
        this.authService = authService;
    }

    /**
     * Work of this function is to validate employees credentials and if valid then provide response if not valid then reject the request
     * @param auth
     * @return
     */
    @PostMapping("/login")
    public ResponseEntity loginEmployee(@RequestHeader String auth){
        try{
            //ToDo - Rightnow we are returning complete employee object but we need to return via response DTO
            String token = authService.loginEmployee(auth);
            HashMap<String, String> resp = new HashMap<>();
            resp.put("token", token);
            return new ResponseEntity(resp, HttpStatus.OK);
        }catch (InvalidCredentialsException e){
            HashMap<String, String> resp = new HashMap<>();
            resp.put("message", e.getMessage());
            return new ResponseEntity(resp, HttpStatus.FORBIDDEN);
        }catch (Exception e){
            HashMap<String, String> resp = new HashMap<>();
            resp.put("message", e.getMessage());
            return new ResponseEntity(resp, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
