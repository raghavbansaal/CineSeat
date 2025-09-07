async function postJSON(url, body){
  const res = await fetch(url, { method:'POST', headers:{ 'Content-Type':'application/json', ...authHeader() }, body: JSON.stringify(body) });
  if(!res.ok) throw new Error(await res.text());
  return res.json();
}
async function putJSON(url, body){
  const res = await fetch(url, { method:'PUT', headers:{ 'Content-Type':'application/json', ...authHeader() }, body: JSON.stringify(body) });
  if(!res.ok) throw new Error(await res.text());
  return res.json();
}
async function del(url){
  const res = await fetch(url, { method:'DELETE', headers: { ...authHeader() } });
  if(!res.ok) throw new Error(await res.text());
  return res.json();
}

window.addEventListener('DOMContentLoaded', () => {
  document.getElementById('btnAdmin').onclick = ()=>{
    document.getElementById('adminSection').classList.remove('hidden');
  };
  document.getElementById('aThCreate').onclick = async ()=>{
    try{ const r = await postJSON('/admin/theatres', { name: aThName.value, location: aThLoc.value }); toast('Theatre created #'+r.id); }catch(e){ alert(e.message); }
  };
  document.getElementById('aMvCreate').onclick = async ()=>{
    try{ const r = await postJSON('/admin/movies', { title: aMvTitle.value, genre: aMvGenre.value, theatreId: Number(aMvTheatreId.value) }); toast('Movie created #'+r.id); }catch(e){ alert(e.message); }
  };
  document.getElementById('aStCreate').onclick = async ()=>{
    try{ const r = await postJSON('/admin/seats', { seatNumber: aStNum.value, movieId: Number(aStMovieId.value), booked: false }); toast('Seat created #'+r.id); }catch(e){ alert(e.message); }
  };
});


