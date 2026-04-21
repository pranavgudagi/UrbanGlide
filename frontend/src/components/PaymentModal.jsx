import { useState } from 'react';
import { FiCreditCard, FiCheckCircle } from 'react-icons/fi';

export default function PaymentModal({ ride, onPay, onClose }) {
  const [processing, setProcessing] = useState(false);
  const [success, setSuccess] = useState(false);

  const handlePayment = async (e) => {
    e.preventDefault();
    setProcessing(true);
    
    // Simulate payment processing delay
    setTimeout(async () => {
      await onPay(ride.rideId);
      setSuccess(true);
      setTimeout(() => {
        onClose();
      }, 1500);
    }, 1500);
  };

  if (success) {
    return (
      <div className="modal-overlay">
        <div className="modal-content fade-in" style={{ textAlign: 'center', padding: '3rem 2rem' }}>
          <FiCheckCircle style={{ fontSize: '4rem', color: 'var(--accent-green)', marginBottom: '1rem' }} />
          <h2>Payment Successful!</h2>
          <p style={{ color: 'var(--text-muted)' }}>Thank you for riding with UrbanGlide.</p>
        </div>
      </div>
    );
  }

  return (
    <div className="modal-overlay">
      <div className="modal-content fade-in">
        <div className="modal-header">
          <h2>Complete Payment</h2>
          <button className="btn-close" onClick={onClose}>✕</button>
        </div>
        
        <div style={{ marginBottom: '1.5rem', padding: '1rem', background: 'var(--bg-secondary)', borderRadius: '8px' }}>
          <p style={{ margin: '0 0 0.5rem 0', color: 'var(--text-muted)' }}>Ride Completed!</p>
          <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
            <span style={{ fontSize: '1.25rem', fontWeight: 'bold' }}>Total Fare:</span>
            <span style={{ fontSize: '1.5rem', color: 'var(--accent-green)', fontWeight: 'bold' }}>
              ₹{ride.totalFare?.toFixed(2)}
            </span>
          </div>
          <p style={{ margin: '0.5rem 0 0 0', fontSize: '0.875rem' }}>
            Distance: {ride.distance?.toFixed(1)} km | Driver: {ride.driverName}
          </p>
        </div>

        <form onSubmit={handlePayment}>
          <div className="form-group">
            <label>Payment Method</label>
            <select className="form-control" required defaultValue="card">
              <option value="card">Credit / Debit Card</option>
              <option value="upi">UPI</option>
              <option value="wallet">UrbanGlide Wallet</option>
            </select>
          </div>
          
          <div className="form-group">
            <label>Card Number / UPI ID</label>
            <input type="text" className="form-control" placeholder="**** **** **** ****" required />
          </div>

          <div className="modal-actions" style={{ marginTop: '2rem' }}>
            <button type="button" className="btn btn-outline" onClick={onClose} disabled={processing}>
              Cancel
            </button>
            <button type="submit" className="btn btn-success" disabled={processing}>
              <FiCreditCard /> {processing ? 'Processing...' : `Pay ₹${ride.totalFare?.toFixed(2)}`}
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}
