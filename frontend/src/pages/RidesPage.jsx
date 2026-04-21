import { useState, useEffect } from 'react';
import { useAuth } from '../context/AuthContext';
import { rideAPI } from '../services/api';
import RideCard from '../components/RideCard';
import RatingModal from '../components/RatingModal';
import PaymentModal from '../components/PaymentModal';
import { FiRefreshCw } from 'react-icons/fi';

export default function RidesPage() {
  const { user, isDriver } = useAuth();
  const [rides, setRides] = useState([]);
  const [loading, setLoading] = useState(true);
  const [filter, setFilter] = useState('ALL');
  const [ratingRide, setRatingRide] = useState(null);
  const [paymentRide, setPaymentRide] = useState(null);
  const [actionLoading, setActionLoading] = useState(null);

  useEffect(() => {
    fetchRides(true);
    const interval = setInterval(() => fetchRides(false), 5000); // Auto-refresh every 5s
    return () => clearInterval(interval);
  }, [user]);

  const fetchRides = async (showLoading = false) => {
    if (showLoading) setLoading(true);
    try {
      let res;
      if (isDriver()) {
        res = await rideAPI.getByDriver(user.id);
      } else {
        res = await rideAPI.getByUser(user.id);
      }
      setRides(res.data);
    } catch (err) {
      console.error('Failed to fetch rides:', err);
    } finally {
      if (showLoading) setLoading(false);
    }
  };

  // ===== Driver Actions =====
  const handleAcceptRide = async (rideId) => {
    setActionLoading(rideId);
    try {
      await rideAPI.accept(rideId, user.id);
      fetchRides();
    } catch (err) { console.error(err); }
    finally { setActionLoading(null); }
  };

  const handleStartRide = async (rideId) => {
    setActionLoading(rideId);
    try {
      await rideAPI.start(rideId, user.id);
      fetchRides();
    } catch (err) { console.error(err); }
    finally { setActionLoading(null); }
  };

  const handleEndRide = async (rideId) => {
    setActionLoading(rideId);
    try {
      const distance = prompt('Enter trip distance (km):', '10');
      if (!distance) { setActionLoading(null); return; }
      await rideAPI.end(rideId, user.id, parseFloat(distance));
      fetchRides();
    } catch (err) { console.error(err); }
    finally { setActionLoading(null); }
  };

  // ===== User Actions =====
  const handlePayment = async (rideId) => {
    setActionLoading(rideId);
    try {
      await rideAPI.pay(rideId);
      fetchRides();
    } catch (err) { console.error(err); }
    finally { setActionLoading(null); }
  };

  const handleCancel = async (rideId) => {
    if (!confirm('Are you sure you want to cancel this ride?')) return;
    setActionLoading(rideId);
    try {
      await rideAPI.cancel(rideId);
      fetchRides();
    } catch (err) { console.error(err); }
    finally { setActionLoading(null); }
  };

  const handleRateSubmit = async ({ score, comments }) => {
    try {
      const revieweeId = isDriver() ? ratingRide.userId : ratingRide.driverId;
      await rideAPI.rate(ratingRide.rideId, {
        reviewerId: user.id,
        revieweeId: revieweeId,
        score,
        comments,
      });
      setRatingRide(null);
      fetchRides();
    } catch (err) {
      console.error('Failed to submit rating:', err);
    }
  };

  // Get actions for a ride based on status and role
  const getRideActions = (ride) => {
    const isLoadingThis = actionLoading === ride.rideId;
    const btnProps = { disabled: isLoadingThis };

    if (isDriver()) {
      // Driver actions
      switch (ride.status) {
        case 'RIDE_REQUESTED':
          return (
            <button className="btn btn-success btn-sm" onClick={() => handleAcceptRide(ride.rideId)} {...btnProps}>
              ✓ Accept Ride
            </button>
          );
        case 'DRIVER_ASSIGNED':
          return (
            <button className="btn btn-primary btn-sm" onClick={() => handleStartRide(ride.rideId)} {...btnProps}>
              ▶ Start Ride
            </button>
          );
        case 'DRIVER_EN_ROUTE':
        case 'RIDE_STARTED':
        case 'RIDE_IN_PROGRESS':
          return (
            <button className="btn btn-accent btn-sm" onClick={() => handleEndRide(ride.rideId)} {...btnProps}>
              ⏹ End Ride
            </button>
          );
        case 'RIDE_CLOSED':
        case 'PAYMENT_SUCCESSFUL':
          return (
            <button className="btn btn-outline btn-sm" onClick={() => setRatingRide(ride)}>
              ⭐ Rate Rider
            </button>
          );
        default:
          return null;
      }
    } else {
      // User actions
      switch (ride.status) {
        case 'RIDE_REQUESTED':
        case 'DRIVER_ASSIGNED':
          return (
            <button className="btn btn-danger btn-sm" onClick={() => handleCancel(ride.rideId)} {...btnProps}>
              ✕ Cancel Ride
            </button>
          );
        case 'FARE_CALCULATED':
          return (
            <>
              <button className="btn btn-success btn-sm" onClick={() => setPaymentRide(ride)} {...btnProps}>
                💳 Pay ₹{ride.totalFare?.toFixed(2)}
              </button>
              <span style={{ fontSize: '0.8125rem', color: 'var(--text-muted)' }}>
                Fare: ₹{ride.totalFare?.toFixed(2)}
              </span>
            </>
          );
        case 'PAYMENT_FAILED':
          return (
            <button className="btn btn-accent btn-sm" onClick={() => setPaymentRide(ride)} {...btnProps}>
              🔄 Retry Payment
            </button>
          );
        case 'RIDE_CLOSED':
        case 'PAYMENT_SUCCESSFUL':
          return (
            <button className="btn btn-outline btn-sm" onClick={() => setRatingRide(ride)}>
              ⭐ Rate Driver
            </button>
          );
        default:
          return null;
      }
    }
  };

  // Filter rides
  const filteredRides = rides.filter(r => {
    if (filter === 'ALL') return true;
    if (filter === 'ACTIVE') return !['RIDE_CLOSED', 'CANCELLED', 'PAYMENT_SUCCESSFUL'].includes(r.status);
    if (filter === 'COMPLETED') return ['RIDE_CLOSED', 'PAYMENT_SUCCESSFUL'].includes(r.status);
    if (filter === 'CANCELLED') return r.status === 'CANCELLED';
    return true;
  });

  return (
    <div className="page-container fade-in">
      <div className="dashboard-header" style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'flex-start' }}>
        <div>
          <h1>My Rides</h1>
          <p>{isDriver() ? 'Manage your assigned rides' : 'Track and manage your rides'}</p>
        </div>
        <button className="btn btn-secondary btn-sm" onClick={fetchRides}>
          <FiRefreshCw /> Refresh
        </button>
      </div>

      {/* Filter Tabs */}
      <div className="auth-tabs" style={{ maxWidth: '500px', marginBottom: '1.5rem' }}>
        {['ALL', 'ACTIVE', 'COMPLETED', 'CANCELLED'].map(f => (
          <button
            key={f}
            className={`auth-tab ${filter === f ? 'active' : ''}`}
            onClick={() => setFilter(f)}
          >
            {f.charAt(0) + f.slice(1).toLowerCase()}
            {f === 'ACTIVE' && ` (${rides.filter(r => !['RIDE_CLOSED', 'CANCELLED', 'PAYMENT_SUCCESSFUL'].includes(r.status)).length})`}
          </button>
        ))}
      </div>

      {/* Rides List */}
      {loading ? (
        <div className="loading-spinner"><div className="spinner"></div></div>
      ) : filteredRides.length === 0 ? (
        <div className="empty-state">
          <div className="empty-state-icon">📭</div>
          <h3>No rides found</h3>
          <p>No rides match the selected filter.</p>
        </div>
      ) : (
        <div className="grid-2">
          {filteredRides.map(ride => (
            <RideCard
              key={ride.rideId}
              ride={ride}
              showDriver={!isDriver()}
              actions={getRideActions(ride)}
            />
          ))}
        </div>
      )}

      {/* Rating Modal */}
      {ratingRide && (
        <RatingModal
          ride={ratingRide}
          revieweeType={isDriver() ? 'USER' : 'DRIVER'}
          onSubmit={handleRateSubmit}
          onClose={() => setRatingRide(null)}
        />
      )}

      {/* Payment Modal */}
      {paymentRide && (
        <PaymentModal
          ride={paymentRide}
          onPay={handlePayment}
          onClose={() => setPaymentRide(null)}
        />
      )}
    </div>
  );
}
