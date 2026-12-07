// Shared helpers used by every page
const $ = id => document.getElementById(id);
const escapeHtml = value => String(value).replace(/[&<>"']/g, c => ({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));
const displayStudentName = student => {
  const name = student && typeof student.name === 'string' ? student.name.trim() : '';
  return name && name.toLowerCase() !== 'undefined' ? name : 'Student';
};
async function api(path, data) {
  const r = await fetch('/api' + path, { method: 'POST', body: new URLSearchParams(data || {}) });
  const j = await r.json();
  if (!r.ok) throw new Error(j.error || 'Something went wrong');
  return j;
}
const me = () => JSON.parse(sessionStorage.getItem('student') || 'null');
function requireLogin() { if (!me()) location.href = 'login.html'; }
function logout() { sessionStorage.clear(); location.href = 'login.html'; }
function toast(t) { const e = $('toast'); e.textContent = t; e.style.display = 'block'; clearTimeout(toast.t); toast.t = setTimeout(() => e.style.display = 'none', 3500); }
const fmt = m => { const h = Math.floor(m / 60); return `${h % 12 || 12}:${String(m % 60).padStart(2, '0')} ${h >= 12 ? 'PM' : 'AM'}`; };
const dname = d => ['Sunday','Monday','Tuesday','Wednesday','Thursday','Friday','Saturday'][(d + 1) % 7]; // Dec 1, 2026 = Tuesday
const cd = ms => { const s = Math.floor(Math.max(0, ms) / 1000); return [s / 3600 | 0, (s / 60 | 0) % 60, s % 60].map(x => String(x).padStart(2, '0')).join(':'); };
function header(active) {
  const s = me();
  $('hdr').innerHTML = `<div class="brand"><img src="img/logo.png" alt="logo"><div><h1>Guidance Counseling Appointment</h1><small>MSU-IIT Guidance and Counseling Center</small></div></div>` +
    (s ? `<nav>Student: ${escapeHtml(displayStudentName(s))} | College: ${escapeHtml(s.college || '')} | <a href="book.html" class="${active == 'book' ? 'on' : ''}" onclick="sessionStorage.removeItem('resched')">Book</a><a href="appointments.html" class="${active == 'mine' ? 'on' : ''}">My Appointments</a><a href="#" onclick="logout()">Log out</a></nav>` : '<nav>Student Portal</nav>');
}
