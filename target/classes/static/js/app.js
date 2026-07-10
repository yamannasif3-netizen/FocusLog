// API Base URL config
// Detects if we are running from file system (direct HTML double-click) or served from local spring boot
const API_BASE = window.location.protocol === 'file:' ? 'http://localhost:8080' : '';

// Session Management helper
function checkAuth() {
  const user = getLoggedInUser();
  const isAuthPage = window.location.pathname.endsWith('index.html') || window.location.pathname === '/' || window.location.pathname === '';
  
  if (!user && !isAuthPage) {
    // Redirect unauthorized users to login page
    window.location.href = 'index.html';
  } else if (user && isAuthPage) {
    // Redirect authenticated users trying to access login page to dashboard
    window.location.href = 'dashboard.html';
  }
}

// Session retriever
function getLoggedInUser() {
  const userData = localStorage.getItem('focuslog_user');
  if (!userData) return null;
  try {
    return JSON.parse(userData);
  } catch (e) {
    localStorage.removeItem('focuslog_user');
    return null;
  }
}

function setLoggedInUser(user) {
  localStorage.setItem('focuslog_user', JSON.stringify(user));
}

function logout() {
  localStorage.removeItem('focuslog_user');
  window.location.href = 'index.html';
}

// Global UI Rendering Helpers
function setupNavbar() {
  const user = getLoggedInUser();
  if (!user) return;
  
  // Set user profile indicators in navigation
  const userNameElem = document.getElementById('nav-user-name');
  if (userNameElem) userNameElem.textContent = user.name;
  
  const userAvatarElem = document.getElementById('nav-user-avatar');
  if (userAvatarElem) {
    // Get initials
    const initials = user.name.split(' ').map(n => n[0]).join('').toUpperCase().substring(0, 2);
    userAvatarElem.textContent = initials || 'U';
  }

  // Bind logout button
  const logoutBtn = document.getElementById('btn-logout');
  if (logoutBtn) {
    logoutBtn.addEventListener('click', logout);
  }
}

// Toast Alert System
function showToast(message, type = 'success') {
  // Check if a toast element already exists, otherwise create it
  let toast = document.getElementById('toast-notification');
  if (!toast) {
    toast = document.createElement('div');
    toast.id = 'toast-notification';
    toast.className = 'toast';
    document.body.appendChild(toast);
  }
  
  toast.className = `toast show ${type}`;
  toast.textContent = message;
  
  setTimeout(() => {
    toast.classList.remove('show');
  }, 3500);
}

// Date Formatter helper
function formatDate(dateString) {
  if (!dateString) return 'Kein Datum';
  const options = { year: 'numeric', month: '2-digit', day: '2-digit' };
  return new Date(dateString).toLocaleDateString('de-DE', options);
}

// Run auth check automatically on script load
document.addEventListener('DOMContentLoaded', () => {
  checkAuth();
  setupNavbar();
});
