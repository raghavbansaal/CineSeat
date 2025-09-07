const API = location.origin;
let TOKEN = localStorage.getItem('token');
let ROLE = localStorage.getItem('role');

function setAuth(token, role){
  TOKEN = token; ROLE = role;
  if(token){ localStorage.setItem('token', token); }
  if(role){ localStorage.setItem('role', role); }
  document.getElementById('btnLogin').classList.toggle('hidden', !!TOKEN);
  document.getElementById('btnLogout').classList.toggle('hidden', !TOKEN);
  document.getElementById('adminSection').classList.toggle('hidden', ROLE !== 'ADMIN');
  const who = document.getElementById('whoami');
  who.textContent = TOKEN ? `Signed in as ${parseJwtUser(TOKEN)} (${ROLE})` : '';
}

async function login(username, password){
  const res = await fetch(`${API}/auth/login`, {
    method:'POST', headers:{'Content-Type':'application/json'},
    body: JSON.stringify({username, password})
  });
  if(!res.ok) throw new Error(await res.text());
  const data = await res.json();
  const payload = JSON.parse(atob(data.token.split('.')[1]));
  setAuth(data.token, payload.role);
  return data;
}

async function register(username, password, isAdmin, adminSecret){
  const res = await fetch(`${API}/auth/register`, {
    method:'POST', headers:{'Content-Type':'application/json'},
    body: JSON.stringify({username, password, admin: !!isAdmin, adminSecret})
  });
  if(!res.ok) throw new Error(await res.text());
  const data = await res.json();
  const payload = JSON.parse(atob(data.token.split('.')[1]));
  setAuth(data.token, payload.role);
  return data;
}

function authHeader(){
  return TOKEN ? { 'Authorization': `Bearer ${TOKEN}` } : {};
}

window.addEventListener('DOMContentLoaded', () => {
  setAuth(TOKEN, ROLE);

  const backdrop = document.getElementById('authBackdrop');
  const modal = document.getElementById('authModal');
  const openAuth = ()=>{ if(backdrop&&modal){backdrop.classList.remove('hidden'); modal.classList.remove('hidden');} };
  const closeAuth = ()=>{ if(backdrop&&modal){backdrop.classList.add('hidden'); modal.classList.add('hidden');} };

  const btnLogin = document.getElementById('btnLogin');
  if(btnLogin) btnLogin.onclick = openAuth;
  const btnClose = document.getElementById('authClose');
  if(btnClose) btnClose.onclick = closeAuth;
  if(backdrop) backdrop.onclick = closeAuth;

  const userSection = document.getElementById('userSection');
  const adminSection = document.getElementById('adminSection');
  function reflectRole(){
    const isAdmin = ROLE === 'ADMIN';
    userSection.classList.toggle('hidden', isAdmin);
    adminSection.classList.toggle('hidden', !isAdmin);
  }
  reflectRole();

  document.getElementById('btnLogout').onclick = ()=>{
    localStorage.removeItem('token');
    localStorage.removeItem('role');
    setAuth(null, null);
    location.reload();
  };

  // Login
  document.getElementById('loginSubmit').onclick = async ()=>{
    const u = document.getElementById('loginUsername').value;
    const p = document.getElementById('loginPassword').value;
    try{ await login(u,p); closeAuth(); }
    catch(e){ alert(e.message); }
  };

  // Register admin toggle
  const adminRow = document.getElementById('adminRow');
  const adminCheck = document.createElement('div');
  adminCheck.innerHTML = `<label style="display:flex;gap:8px;align-items:center"><input type="checkbox" id="regIsAdmin"/> Register as admin</label><input id="regAdminSecret" placeholder="Admin secret" class="hidden"/>`;
  if(adminRow) adminRow.replaceChildren(adminCheck);
  const regIsAdmin = adminCheck.querySelector('#regIsAdmin');
  const regAdminSecret = adminCheck.querySelector('#regAdminSecret');
  regIsAdmin.onchange = ()=> regAdminSecret.classList.toggle('hidden', !regIsAdmin.checked);

  // Register
  document.getElementById('registerSubmit').onclick = async ()=>{
    const u = document.getElementById('regUsername').value;
    const p = document.getElementById('regPassword').value;
    const isAdmin = regIsAdmin.checked;
    const secret = regAdminSecret.value;
    try{ await register(u,p,isAdmin,secret); closeAuth(); toast('Welcome!'); reflectRole(); }
    catch(e){ alert(e.message); }
  };
});

function parseJwtUser(token){
  try{
    const payload = JSON.parse(atob(token.split('.')[1]));
    return payload.sub || 'user';
  }catch{return 'user'}
}

function toast(msg){
  const t = document.getElementById('toast');
  t.textContent = msg; t.classList.remove('hidden');
  setTimeout(()=> t.classList.add('hidden'), 2200);
}


