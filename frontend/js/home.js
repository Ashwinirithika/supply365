(function () {
  'use strict';

  document.getElementById('year').textContent = new Date().getFullYear();

  const search = document.getElementById('serviceSearch');
  const tiles = Array.from(document.querySelectorAll('#tiles .tile'));
  const noResults = document.getElementById('noResults');

  search.addEventListener('input', () => {
    const q = search.value.trim().toLowerCase();
    let visible = 0;
    tiles.forEach(tile => {
      const haystack = (tile.textContent + ' ' + (tile.dataset.keywords || '')).toLowerCase();
      const match = !q || q.split(/\s+/).every(term => haystack.includes(term));
      tile.hidden = !match;
      if (match) visible++;
    });
    noResults.hidden = visible > 0;
  });

  search.addEventListener('keydown', e => {
    if (e.key !== 'Enter') return;
    const first = tiles.find(t => !t.hidden && t.tagName === 'A');
    if (first) window.location.href = first.getAttribute('href');
  });
})();
