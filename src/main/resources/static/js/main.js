// main.js

// Carrito inicial (puede venir del backend o LocalStorage)
let carrito = [
    { id: 1, nombre: "Conjunto Éxtasis", precio: 29990, cantidad: 1 },
    { id: 2, nombre: "Body Tentación", precio: 38500, cantidad: 2 }
];

/**
 * Renderiza los productos en la tabla de checkout
 */
function renderCheckout() {
    const checkoutItems = document.getElementById('checkoutItems');
    const checkoutTotal = document.getElementById('checkoutTotal');
    if (!checkoutItems || !checkoutTotal) return;

    checkoutItems.innerHTML = '';
    let total = 0;

    carrito.forEach(item => {
        const subtotal = item.precio * item.cantidad;
        total += subtotal;
        checkoutItems.appendChild(createCheckoutRow(item, subtotal));
    });

    checkoutTotal.textContent = total.toLocaleString();
}

/**
 * Crea una fila de la tabla de checkout para un producto
 * @param {Object} item
 * @param {number} subtotal
 * @returns {HTMLTableRowElement}
 */
function createCheckoutRow(item, subtotal) {
    const row = document.createElement('tr');
    row.innerHTML = `
        <td>${item.nombre}</td>
        <td class="cantidad">${item.cantidad}</td>
        <td class="precio">${item.precio.toLocaleString()}</td>
        <td class="subtotal">${subtotal.toLocaleString()}</td>
    `;
    return row;
}

/**
 * Actualiza el badge del carrito en el navbar
 */
function updateCartBadge() {
    const badge = document.getElementById('cartBadge');
    if (!badge) return;
    badge.textContent = getCantidadTotal();
}

/**
 * Calcula la cantidad total de productos en el carrito
 * @returns {number}
 */
function getCantidadTotal() {
    return carrito.reduce((sum, item) => sum + item.cantidad, 0);
}

/**
 * Agrega un producto al carrito
 * @param {number} productoId
 * @param {string} nombre
 * @param {number} precio
 * @param {number} [cantidad=1]
 */
function agregarAlCarrito(productoId, nombre, precio, cantidad = 1) {
    const index = carrito.findIndex(p => p.id === productoId);
    if (index !== -1) {
        carrito[index].cantidad += cantidad;
    } else {
        carrito.push({ id: productoId, nombre, precio, cantidad });
    }
    renderCheckout();
    updateCartBadge();
}

/**
 * Elimina un producto del carrito
 * @param {number} productoId
 */
function eliminarDelCarrito(productoId) {
    carrito = carrito.filter(item => item.id !== productoId);
    renderCheckout();
    updateCartBadge();
}

// Inicializar al cargar la página
document.addEventListener('DOMContentLoaded', () => {
    renderCheckout();
    updateCartBadge();
});
