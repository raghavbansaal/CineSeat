async function fetchJSON(url, options){
  const res = await fetch(url, options);
  if(!res.ok) throw new Error(await res.text());
  return res.json();
}

async function loadTheatres(){
  const theatres = await fetchJSON('/theatres');
  const el = document.getElementById('theatreList');
  el.innerHTML = theatres.map(t=>`<div class="item"><div><h4>${t.name}</h4><div class="muted">${t.location}</div></div><button class="btn" data-th="${t.id}">View</button></div>`).join('');
  el.querySelectorAll('button').forEach(btn=>btn.onclick = ()=> loadMovies(btn.dataset.th));
}

async function loadMovies(theatreId){
  const movies = await fetchJSON(`/movies/theatre/${theatreId}`);
  const el = document.getElementById('movieList');
  el.innerHTML = movies.map(m=>`<div class="item"><div><h4>${m.title}</h4><div class="muted">${m.genre}</div></div><button class="btn" data-mv="${m.id}">Seats</button></div>`).join('');
  el.querySelectorAll('button').forEach(btn=>btn.onclick = ()=> loadSeats(btn.dataset.mv));
}

async function loadSeats(movieId){
  const seats = await fetchJSON(`/seats/movie/${movieId}`);
  const el = document.getElementById('seatList');
  // Render seat map 10 per row
  const seatButtons = seats.map(s=>`<button class="seat ${s.booked? 'taken':'free'}" ${s.booked? 'disabled':''} data-seat="${s.id}" title="${s.seatNumber}">${s.seatNumber}</button>`).join('');
  el.innerHTML = `<div class="seatmap">${seatButtons}</div><div class="checkout"><span id="cartInfo" class="muted">No seats selected</span><button id="checkoutBtn" class="btn primary" disabled>Checkout</button></div>`;
  const selected = new Set();
  el.querySelectorAll('.seat.free').forEach(btn=>{
    btn.onclick = ()=>{
      const id = btn.dataset.seat;
      if(selected.has(id)){ selected.delete(id); btn.classList.remove('selected'); }
      else { selected.add(id); btn.classList.add('selected'); }
      const info = document.getElementById('cartInfo');
      info.textContent = selected.size? `${selected.size} seat(s) selected` : 'No seats selected';
      document.getElementById('checkoutBtn').disabled = selected.size===0;
    };
  });
  document.getElementById('checkoutBtn').onclick = ()=> checkout(Array.from(selected));
}

async function bookSeat(seatId){
  try{
    const res = await fetch('/bookings', { method:'POST', headers: { 'Content-Type':'application/json', ...authHeader() }, body: JSON.stringify({ seatId: Number(seatId) }) });
    if(!res.ok) throw new Error(await res.text());
    toast('Booked successfully');
    // refresh seat view
    const movieBtn = document.querySelector('#movieList button');
    if(movieBtn) loadSeats(movieBtn.dataset.mv);
  }catch(e){ alert(e.message); }
}

async function checkout(seatIds){
  try{
    for(const id of seatIds){
      await bookSeat(id);
    }
    toast('Booking confirmed');
  }catch(e){ alert(e.message); }
}

window.addEventListener('DOMContentLoaded', () => {
  loadTheatres();
  document.getElementById('btnHome').onclick = loadTheatres;
});


