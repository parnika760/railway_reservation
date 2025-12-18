// Railway Reservation System - Common JavaScript Utilities

const API_BASE_URL = 'http://localhost:8080/api';

// Local Storage Keys
const TOKEN_KEY = 'railway_token';
const USER_KEY = 'railway_user';

// Get auth token
function getToken() {
    return localStorage.getItem(TOKEN_KEY);
}

// Get user data
function getUser() {
    const user = localStorage.getItem(USER_KEY);
    return user ? JSON.parse(user) : null;
}

// Set auth data
function setAuthData(token, user) {
    localStorage.setItem(TOKEN_KEY, token);
    localStorage.setItem(USER_KEY, JSON.stringify(user));
}

// Clear auth data
function clearAuthData() {
    localStorage.removeItem(TOKEN_KEY);
    localStorage.removeItem(USER_KEY);
}

// Check if user is logged in
function isLoggedIn() {
    return !!getToken();
}

// Check if user is admin
function isAdmin() {
    const user = getUser();
    return user && user.role === 'ADMIN';
}

// Logout
function logout() {
    clearAuthData();
    window.location.href = '/login.html';
}

// Make API request
async function apiRequest(endpoint, options = {}) {
    const token = getToken();
    const headers = {
        'Content-Type': 'application/json',
        ...options.headers
    };

    if (token) {
        headers['Authorization'] = `Bearer ${token}`;
    }

    try {
        const response = await fetch(`${API_BASE_URL}${endpoint}`, {
            ...options,
            headers
        });

        const data = await response.json();

        if (!response.ok) {
            if (response.status === 401) {
                clearAuthData();
                window.location.href = '/login.html';
            }
            throw new Error(data.message || 'An error occurred');
        }

        return data;
    } catch (error) {
        console.error('API Request Error:', error);
        throw error;
    }
}

// Show alert message
function showAlert(message, type = 'info') {
    const alertDiv = document.createElement('div');
    alertDiv.className = `alert alert-${type}`;
    alertDiv.textContent = message;
    
    const container = document.querySelector('.container') || document.body;
    container.insertBefore(alertDiv, container.firstChild);
    
    setTimeout(() => {
        alertDiv.remove();
    }, 5000);
}

// Show loading spinner
function showLoading() {
    const spinner = document.createElement('div');
    spinner.className = 'spinner';
    spinner.id = 'loading-spinner';
    document.body.appendChild(spinner);
}

// Hide loading spinner
function hideLoading() {
    const spinner = document.getElementById('loading-spinner');
    if (spinner) {
        spinner.remove();
    }
}

// Format date
function formatDate(dateString) {
    const date = new Date(dateString);
    return date.toLocaleDateString('en-US', {
        year: 'numeric',
        month: 'long',
        day: 'numeric'
    });
}

// Format time
function formatTime(timeString) {
    if (!timeString) return '';
    const [hours, minutes] = timeString.split(':');
    const hour = parseInt(hours);
    const ampm = hour >= 12 ? 'PM' : 'AM';
    const displayHour = hour % 12 || 12;
    return `${displayHour}:${minutes} ${ampm}`;
}

// Format currency
function formatCurrency(amount) {
    return `₹${parseFloat(amount).toFixed(2)}`;
}

// Protect page (redirect if not logged in)
function protectPage() {
    if (!isLoggedIn()) {
        window.location.href = '/login.html';
    }
}

// Protect admin page
function protectAdminPage() {
    protectPage();
    if (!isAdmin()) {
        showAlert('Access denied. Admin only.', 'error');
        window.location.href = '/dashboard.html';
    }
}

// Initialize navbar
function initNavbar() {
    const navbar = document.querySelector('.navbar');
    if (!navbar) return;

    const user = getUser();
    if (!user) return;

    const navbarUser = document.querySelector('.navbar-user');
    if (navbarUser) {
        navbarUser.innerHTML = `
            <span>Welcome, ${user.username}</span>
            <button class="btn btn-secondary" onclick="logout()">Logout</button>
        `;
    }

    // Update menu based on role
    const navbarMenu = document.querySelector('.navbar-menu');
    if (navbarMenu && isAdmin()) {
        navbarMenu.innerHTML = `
            <li><a href="/admin-dashboard.html">Dashboard</a></li>
            <li><a href="/admin-users.html">Users</a></li>
            <li><a href="/admin-bookings.html">Bookings</a></li>
        `;
    }
}

// Initialize page
document.addEventListener('DOMContentLoaded', () => {
    initNavbar();
});
