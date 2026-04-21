/**
 * Helper utilities for the UrbanGlide frontend
 */

// Map ride status to CSS class
export function getStatusBadgeClass(status) {
  const map = {
    'RIDE_REQUESTED': 'status-requested',
    'DRIVER_ASSIGNED': 'status-assigned',
    'DRIVER_EN_ROUTE': 'status-en-route',
    'RIDE_STARTED': 'status-started',
    'RIDE_IN_PROGRESS': 'status-in-progress',
    'RIDE_COMPLETED': 'status-completed',
    'FARE_CALCULATED': 'status-fare-calculated',
    'PAYMENT_PROCESSING': 'status-payment-processing',
    'PAYMENT_SUCCESSFUL': 'status-payment-success',
    'PAYMENT_FAILED': 'status-payment-failed',
    'RIDE_CLOSED': 'status-closed',
    'CANCELLED': 'status-cancelled',
  };
  return map[status] || 'badge-info';
}

// Map ride status to readable label
export function getStatusLabel(status) {
  const map = {
    'RIDE_REQUESTED': 'Requested',
    'DRIVER_ASSIGNED': 'Driver Assigned',
    'DRIVER_EN_ROUTE': 'En Route',
    'RIDE_STARTED': 'Started',
    'RIDE_IN_PROGRESS': 'In Progress',
    'RIDE_COMPLETED': 'Completed',
    'FARE_CALCULATED': 'Fare Ready',
    'PAYMENT_PROCESSING': 'Processing Payment',
    'PAYMENT_SUCCESSFUL': 'Paid',
    'PAYMENT_FAILED': 'Payment Failed',
    'RIDE_CLOSED': 'Closed',
    'CANCELLED': 'Cancelled',
  };
  return map[status] || status;
}

// Format date/time
export function formatDateTime(dateStr) {
  if (!dateStr) return '—';
  const d = new Date(dateStr);
  return d.toLocaleString('en-IN', {
    day: 'numeric', month: 'short', year: 'numeric',
    hour: '2-digit', minute: '2-digit',
  });
}

// Format currency
export function formatCurrency(amount) {
  if (amount == null) return '—';
  return `₹${amount.toFixed(2)}`;
}
