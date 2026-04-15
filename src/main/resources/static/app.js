const baseUrl = '/api';

// --- Authentication UI Logic ---
function login() {
    const user = document.getElementById('username').value;
    if(user) {
        document.getElementById('auth-overlay').classList.add('hidden');
        document.getElementById('app').classList.remove('hidden');
        document.getElementById('current-user').innerText = user;
        loadDashboardStats();
    }
}

function logout() {
    document.getElementById('auth-overlay').classList.remove('hidden');
    document.getElementById('app').classList.add('hidden');
}

// --- Navigation ---
function showSection(sectionId) {
    // Hide all sections
    document.querySelectorAll('.page-section').forEach(sec => sec.classList.add('hidden'));
    // Show target section
    document.getElementById(sectionId).classList.remove('hidden');
    
    // Update active nav link
    document.querySelectorAll('.nav-links li').forEach(li => li.classList.remove('active'));
    event.currentTarget.classList.add('active');

    // Update title
    document.getElementById('page-title').innerText = sectionId.charAt(0).toUpperCase() + sectionId.slice(1);

    // Fetch data based on section
    if(sectionId === 'dashboard') loadDashboardStats();
    if(sectionId === 'vendors') loadVendors();
    if(sectionId === 'products') loadProducts();
    if(sectionId === 'orders') loadOrders();
    if(sectionId === 'payments') loadPayments();
}

// --- Modals ---
function openModal(id) {
    document.getElementById(id).classList.remove('hidden');
}

function closeModal(id) {
    document.getElementById(id).classList.add('hidden');
}

// --- API Calls ---

async function loadDashboardStats() {
    try {
        const res = await fetch(`${baseUrl}/dashboard/stats`);
        if(res.ok) {
            const data = await res.json();
            document.getElementById('stat-vendors').innerText = data.totalVendors || 0;
            document.getElementById('stat-orders').innerText = data.totalOrders || 0;
            document.getElementById('stat-payments').innerText = data.pendingPayments || 0;
        }
    } catch(err) {
        console.error("Failed to load dashboard stats", err);
    }
}

async function loadVendors() {
    try {
        const res = await fetch(`${baseUrl}/vendors`);
        if(res.ok) {
            const vendors = await res.json();
            const tbody = document.getElementById('vendor-table-body');
            tbody.innerHTML = '';
            vendors.forEach(v => {
                tbody.innerHTML += `
                    <tr>
                        <td>${v.vendorId}</td>
                        <td>${v.name}</td>
                        <td>${v.companyName}</td>
                        <td>${v.email}</td>
                        <td>${v.phone}</td>
                        <td>
                            <button onclick="deleteVendor(${v.vendorId})" style="background:none; border:none; color:var(--danger); cursor:pointer;"><i class="fa-solid fa-trash"></i></button>
                        </td>
                    </tr>
                `;
            });
        }
    } catch(err) {
        console.error("Failed to load vendors", err);
    }
}

async function saveVendor(e) {
    e.preventDefault();
    const vendor = {
        name: document.getElementById('v_name').value,
        companyName: document.getElementById('v_company').value,
        email: document.getElementById('v_email').value,
        phone: document.getElementById('v_phone').value,
        address: document.getElementById('v_address').value,
        gstNumber: document.getElementById('v_gst').value
    };

    try {
        const res = await fetch(`${baseUrl}/vendors`, {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify(vendor)
        });
        if(res.ok) {
            closeModal('vendorModal');
            document.getElementById('vendorForm').reset();
            loadVendors();
            loadDashboardStats();
        }
    } catch(err) {
        console.error("Failed to save vendor", err);
    }
}

async function deleteVendor(id) {
    if(confirm("Are you sure you want to delete this vendor?")) {
        try {
            await fetch(`${baseUrl}/vendors/${id}`, { method: 'DELETE' });
            loadVendors();
            loadDashboardStats();
        } catch(err) {
            console.error("Failed to delete vendor", err);
        }
    }
}

async function loadProducts() {
    try {
        const res = await fetch(`${baseUrl}/products`);
        if(res.ok) {
            const products = await res.json();
            const tbody = document.getElementById('product-table-body');
            tbody.innerHTML = '';
            products.forEach(p => {
                tbody.innerHTML += `
                    <tr>
                        <td>${p.productId}</td>
                        <td>${p.productName}</td>
                        <td>${p.category}</td>
                        <td>$${p.price.toFixed(2)}</td>
                        <td>${p.vendor ? p.vendor.vendorId : 'N/A'}</td>
                    </tr>
                `;
            });
        }
    } catch(err) {}
}

async function loadOrders() {
    try {
        const res = await fetch(`${baseUrl}/orders`);
        if(res.ok) {
            const orders = await res.json();
            const tbody = document.getElementById('order-table-body');
            tbody.innerHTML = '';
            orders.forEach(o => {
                tbody.innerHTML += `
                    <tr>
                        <td>${o.orderId}</td>
                        <td>${o.vendor ? o.vendor.vendorId : 'N/A'}</td>
                        <td>${o.orderDate}</td>
                        <td><span style="padding:4px 8px; border-radius:4px; font-size:0.8rem; background: ${o.status==='Completed' ? 'rgba(34,197,94,0.2)' : 'rgba(239,68,68,0.2)'}; color: ${o.status==='Completed' ? 'var(--success)' : 'var(--danger)'}">${o.status}</span></td>
                    </tr>
                `;
            });
        }
    } catch(err) {}
}

async function loadPayments() {
    try {
        const res = await fetch(`${baseUrl}/payments`);
        if(res.ok) {
            const payments = await res.json();
            const tbody = document.getElementById('payment-table-body');
            tbody.innerHTML = '';
            payments.forEach(p => {
                tbody.innerHTML += `
                    <tr>
                        <td>${p.paymentId}</td>
                        <td>${p.order ? p.order.orderId : 'N/A'}</td>
                        <td>$${p.amount.toFixed(2)}</td>
                        <td>${p.paymentStatus}</td>
                    </tr>
                `;
            });
        }
    } catch(err) {}
}
