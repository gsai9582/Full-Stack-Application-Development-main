const API_URL = '/api/products';

// Mock data for demonstration when API is not available
let mockProducts = [
    { id: 1, name: 'MacBook Pro M3', category: 'Electronics', price: 1999.99, stockQuantity: 12, description: 'Apple M3 chip laptop' },
    { id: 2, name: 'Ergonomic Chair', category: 'Furniture', price: 299.00, stockQuantity: 45, description: 'Office ergonomic chair' },
    { id: 3, name: 'Wireless Mouse', category: 'Accessories', price: 49.99, stockQuantity: 150, description: 'Bluetooth wireless mouse' }
];

let products = [];
let isUsingMock = false;

// DOM Elements
const productList = document.getElementById('product-list');
const productForm = document.getElementById('product-form');
const productModal = document.getElementById('product-modal');
const addProductBtn = document.getElementById('add-product-btn');
const closeModalBtns = document.querySelectorAll('.close-modal');
const loader = document.getElementById('loader');
const emptyState = document.getElementById('empty-state');
const stats = {
    total: document.getElementById('total-count'),
    value: document.getElementById('total-value'),
    lowStock: document.getElementById('low-stock-count')
};

// Initialize
document.addEventListener('DOMContentLoaded', () => {
    fetchProducts();
});

// Fetch Products
async function fetchProducts() {
    showLoader(true);
    try {
        const response = await fetch(API_URL);
        if (!response.ok) throw new Error('API unreachable');
        products = await response.json();
        isUsingMock = false;
        renderProducts();
    } catch (error) {
        console.warn('Backend not running, using mock data for visualization');
        products = [...mockProducts];
        isUsingMock = true;
        renderProducts();
        showToast('Running in demo mode (Backend offline)', 'warning');
    } finally {
        showLoader(false);
    }
}

// Render Products
function renderProducts() {
    productList.innerHTML = '';
    
    if (products.length === 0) {
        emptyState.classList.remove('hidden');
    } else {
        emptyState.classList.add('hidden');
        products.forEach(p => {
            const tr = document.createElement('tr');
            tr.innerHTML = `
                <td>#${p.id}</td>
                <td><strong>${p.name}</strong></td>
                <td><span class="badge">${p.category}</span></td>
                <td>$${p.price.toFixed(2)}</td>
                <td>${p.stockQuantity}</td>
                <td>
                    <div style="display: flex; gap: 0.5rem;">
                        <button onclick="editProduct(${p.id})" class="btn btn-icon-only btn-edit">✎</button>
                        <button onclick="deleteProduct(${p.id})" class="btn btn-icon-only btn-delete">🗑</button>
                    </div>
                </td>
            `;
            productList.appendChild(tr);
        });
    }
    updateStats();
}

// Update Stats
function updateStats() {
    stats.total.innerText = products.length;
    const totalVal = products.reduce((sum, p) => sum + (p.price * p.stockQuantity), 0);
    stats.value.innerText = `$${totalVal.toLocaleString(undefined, {minimumFractionDigits: 2})}`;
    const lowStock = products.filter(p => p.stockQuantity < 10).length;
    stats.lowStock.innerText = lowStock;
}

// Add/Edit Product
productForm.addEventListener('submit', async (e) => {
    e.preventDefault();
    clearErrors();

    const id = document.getElementById('product-id').value;
    const productData = {
        name: document.getElementById('name').value,
        category: document.getElementById('category').value,
        price: parseFloat(document.getElementById('price').value),
        stockQuantity: parseInt(document.getElementById('stockQuantity').value),
        description: document.getElementById('description').value
    };

    if (isUsingMock) {
        handleMockSave(id, productData);
        return;
    }

    try {
        const method = id ? 'PUT' : 'POST';
        const url = id ? `${API_URL}/${id}` : API_URL;
        
        const response = await fetch(url, {
            method: method,
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(productData)
        });

        if (!response.ok) {
            const errorData = await response.json();
            if (errorData.validationErrors) {
                Object.keys(errorData.validationErrors).forEach(field => {
                    showError(field, errorData.validationErrors[field]);
                });
                return;
            }
            throw new Error('Save failed');
        }

        showToast(`Product ${id ? 'updated' : 'added'} successfully!`, 'success');
        closeModal();
        fetchProducts();
    } catch (error) {
        showToast(error.message, 'error');
    }
});

function handleMockSave(id, data) {
    if (id) {
        const index = products.findIndex(p => p.id == id);
        products[index] = { ...products[index], ...data };
    } else {
        const newId = products.length ? Math.max(...products.map(p => p.id)) + 1 : 1;
        products.push({ id: newId, ...data });
    }
    renderProducts();
    showToast('Demo: Product saved locally', 'success');
    closeModal();
}

// Delete Product
async function deleteProduct(id) {
    if (!confirm('Are you sure you want to delete this product?')) return;

    if (isUsingMock) {
        products = products.filter(p => p.id != id);
        renderProducts();
        showToast('Demo: Product deleted', 'success');
        return;
    }

    try {
        const response = await fetch(`${API_URL}/${id}`, { method: 'DELETE' });
        if (!response.ok) throw new Error('Delete failed');
        showToast('Product deleted', 'success');
        fetchProducts();
    } catch (error) {
        showToast(error.message, 'error');
    }
}

// Helpers
function editProduct(id) {
    const p = products.find(prod => prod.id == id);
    if (!p) return;
    
    document.getElementById('modal-title').innerText = 'Edit Product';
    document.getElementById('product-id').value = p.id;
    document.getElementById('name').value = p.name;
    document.getElementById('category').value = p.category;
    document.getElementById('price').value = p.price;
    document.getElementById('stockQuantity').value = p.stockQuantity;
    document.getElementById('description').value = p.description;
    
    openModal();
}

function openModal() {
    productModal.classList.remove('hidden');
}

function closeModal() {
    productModal.classList.add('hidden');
    productForm.reset();
    document.getElementById('product-id').value = '';
    document.getElementById('modal-title').innerText = 'Add New Product';
    clearErrors();
}

function showLoader(show) {
    if (show) loader.classList.remove('hidden');
    else loader.classList.add('hidden');
}

function showToast(msg, type) {
    const toast = document.createElement('div');
    toast.className = `toast toast-${type}`;
    toast.innerHTML = `<span>${type === 'success' ? '✅' : '⚠️'}</span> ${msg}`;
    document.getElementById('toast-container').appendChild(toast);
    setTimeout(() => toast.remove(), 3000);
}

function showError(field, msg) {
    const errorEl = document.getElementById(`${field}-error`);
    if (errorEl) errorEl.innerText = msg;
    const inputEl = document.getElementById(field);
    if (inputEl) inputEl.style.borderColor = 'var(--danger)';
}

function clearErrors() {
    document.querySelectorAll('.error-msg').forEach(el => el.innerText = '');
    document.querySelectorAll('input, select, textarea').forEach(el => el.style.borderColor = 'var(--border)');
}

addProductBtn.addEventListener('click', openModal);
closeModalBtns.forEach(btn => btn.addEventListener('click', closeModal));
