import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { rideAPI } from '../services/api';
import { FiMapPin, FiNavigation, FiSend } from 'react-icons/fi';

// Popular locations for demo
const POPULAR_LOCATIONS = [
  { name: 'Koramangala', dist: 5.2 },
  { name: 'Indiranagar', dist: 7.8 },
  { name: 'Whitefield', dist: 15.3 },
  { name: 'Electronic City', dist: 12.1 },
  { name: 'HSR Layout', dist: 6.5 },
  { name: 'Marathahalli', dist: 10.2 },
  { name: 'JP Nagar', dist: 8.3 },
  { name: 'MG Road', dist: 4.1 },
];

export default function RequestRidePage() {
  const { user } = useAuth();
  const navigate = useNavigate();
  const [pickup, setPickup] = useState('');
  const [destination, setDestination] = useState('');
  const [estimatedDistance, setEstimatedDistance] = useState('');
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [success, setSuccess] = useState(null);

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setLoading(true);

    try {
      const res = await rideAPI.request({
        userId: user.id,
        pickupLocation: pickup,
        destination: destination,
        estimatedDistance: estimatedDistance ? parseFloat(estimatedDistance) : null,
      });
      setSuccess(res.data);
    } catch (err) {
      setError(err.response?.data?.error || 'Failed to request ride.');
    } finally {
      setLoading(false);
    }
  };

  const selectQuickLocation = (loc, type) => {
    if (type === 'pickup') {
      setPickup(loc.name);
    } else {
      setDestination(loc.name);
      setEstimatedDistance(loc.dist.toString());
    }
  };

  if (success) {
    return (
      <div className="page-container fade-in">
        <div style={{ maxWidth: '600px', margin: '0 auto', textAlign: 'center' }}>
          <div className="card" style={{ padding: '3rem' }}>
            <div style={{ fontSize: '4rem', marginBottom: '1rem' }}>🎉</div>
            <h1 style={{ marginBottom: '0.5rem' }}>Ride Requested!</h1>
            <p style={{ color: 'var(--text-muted)', marginBottom: '1.5rem' }}>
              {success.driverName 
                ? `Driver ${success.driverName} has been assigned to your ride.`
                : 'Looking for a driver... Please wait.'}
            </p>

            <div className="ride-card" style={{ textAlign: 'left', marginBottom: '1.5rem' }}>
              <div className="ride-route">
                <div className="ride-route-dots">
                  <div className="ride-dot"></div>
                  <div className="ride-route-line"></div>
                  <div className="ride-dot dest"></div>
                </div>
                <div className="ride-locations">
                  <div className="ride-location">{success.pickupLocation}</div>
                  <div className="ride-location muted" style={{ marginTop: '0.5rem' }}>{success.destination}</div>
                </div>
              </div>
              {success.driverName && (
                <div style={{ padding: '0.75rem', background: 'var(--bg-secondary)', borderRadius: 'var(--radius-sm)', marginTop: '0.5rem' }}>
                  <p style={{ fontSize: '0.875rem', color: 'var(--text-secondary)' }}>
                    🚗 Driver: <strong>{success.driverName}</strong>
                    {success.vehicleDetails && <span> — {success.vehicleDetails}</span>}
                  </p>
                </div>
              )}
            </div>

            <div style={{ display: 'flex', gap: '1rem', justifyContent: 'center' }}>
              <button onClick={() => navigate('/rides')} className="btn btn-primary">
                Track Ride
              </button>
              <button onClick={() => { setSuccess(null); setPickup(''); setDestination(''); setEstimatedDistance(''); }} className="btn btn-secondary">
                Book Another
              </button>
            </div>
          </div>
        </div>
      </div>
    );
  }

  return (
    <div className="page-container fade-in">
      <div style={{ maxWidth: '700px', margin: '0 auto' }}>
        <div className="dashboard-header">
          <h1><FiNavigation style={{ marginRight: '0.5rem' }} /> Request a Ride</h1>
          <p>Enter your pickup and destination to get started</p>
        </div>

        <div className="ride-request-card">
          {error && <div className="error-message">{error}</div>}

          <form onSubmit={handleSubmit}>
            <div className="form-group">
              <label className="form-label">
                <FiMapPin style={{ marginRight: '0.25rem', color: '#4dd0e1' }} /> Pickup Location
              </label>
              <input
                type="text"
                className="form-input"
                placeholder="Enter pickup location"
                value={pickup}
                onChange={(e) => setPickup(e.target.value)}
                required
              />
            </div>

            <div className="form-group">
              <label className="form-label">
                <FiNavigation style={{ marginRight: '0.25rem', color: '#ff8a65' }} /> Destination
              </label>
              <input
                type="text"
                className="form-input"
                placeholder="Where are you going?"
                value={destination}
                onChange={(e) => setDestination(e.target.value)}
                required
              />
            </div>

            <div className="form-group">
              <label className="form-label">
                Estimated Distance (km) — optional
              </label>
              <input
                type="number"
                className="form-input"
                placeholder="e.g. 10.5"
                value={estimatedDistance}
                onChange={(e) => setEstimatedDistance(e.target.value)}
                step="0.1"
                min="0.1"
              />
            </div>

            <button type="submit" className="btn btn-primary btn-block btn-lg" disabled={loading}>
              <FiSend /> {loading ? 'Requesting...' : 'Request Ride'}
            </button>
          </form>
        </div>

        {/* Quick Locations */}
        <div style={{ marginTop: '2rem' }}>
          <h3 className="section-title">📍 Quick Pickup</h3>
          <div style={{ display: 'flex', flexWrap: 'wrap', gap: '0.5rem', marginBottom: '1.5rem' }}>
            {POPULAR_LOCATIONS.slice(0, 4).map(loc => (
              <button key={loc.name} className="btn btn-secondary btn-sm" onClick={() => selectQuickLocation(loc, 'pickup')}>
                {loc.name}
              </button>
            ))}
          </div>

          <h3 className="section-title">🎯 Quick Destination</h3>
          <div style={{ display: 'flex', flexWrap: 'wrap', gap: '0.5rem' }}>
            {POPULAR_LOCATIONS.map(loc => (
              <button key={loc.name} className="btn btn-secondary btn-sm" onClick={() => selectQuickLocation(loc, 'dest')}>
                {loc.name} ({loc.dist} km)
              </button>
            ))}
          </div>
        </div>
      </div>
    </div>
  );
}
