import { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { rideAPI, driverAPI } from '../services/api';
import RideCard from '../components/RideCard';
import { FiMapPin, FiTruck, FiDollarSign, FiStar, FiNavigation, FiActivity } from 'react-icons/fi';

export default function DashboardPage() {
  const { user, isDriver } = useAuth();
  const [rides, setRides] = useState([]);
  const [loading, setLoading] = useState(true);
  const [isAvailable, setIsAvailable] = useState(true);

  useEffect(() => {
    fetchData();
    const interval = setInterval(fetchData, 5000); // Auto-refresh every 5s
    return () => clearInterval(interval);
  }, [user]);

  const fetchData = async () => {
    try {
      let res;
      if (isDriver()) {
        res = await rideAPI.getByDriver(user.id);
        setIsAvailable(user.isAvailable !== false);
      } else {
        res = await rideAPI.getByUser(user.id);
      }
      setRides(res.data);
    } catch (err) {
      console.error('Failed to fetch rides:', err);
    } finally {
      setLoading(false);
    }
  };

  const toggleAvailability = async () => {
    try {
      await driverAPI.updateAvailability(user.id, !isAvailable);
      setIsAvailable(!isAvailable);
    } catch (err) {
      console.error('Failed to toggle availability:', err);
    }
  };

  const activeRides = rides.filter(r => 
    !['RIDE_CLOSED', 'CANCELLED', 'PAYMENT_SUCCESSFUL'].includes(r.status)
  );
  const completedRides = rides.filter(r => 
    ['RIDE_CLOSED', 'PAYMENT_SUCCESSFUL'].includes(r.status)
  );
  const totalEarnings = completedRides.reduce((sum, r) => sum + (r.totalFare || 0), 0);
  const avgRating = user.rating || 0;

  return (
    <div className="page-container fade-in">
      {/* Header */}
      <div className="dashboard-header">
        <h1>Welcome, {user.name}! 👋</h1>
        <p>{isDriver() ? 'Manage your rides and earnings' : 'Book and track your rides'}</p>
      </div>

      {/* Driver Availability Toggle */}
      {isDriver() && (
        <div className="available-toggle">
          <label className="toggle-switch">
            <input type="checkbox" checked={isAvailable} onChange={toggleAvailability} />
            <span className="toggle-slider"></span>
          </label>
          <div>
            <strong style={{ color: isAvailable ? 'var(--accent-green)' : 'var(--text-muted)' }}>
              {isAvailable ? '🟢 Online - Accepting Rides' : '🔴 Offline'}
            </strong>
            <p style={{ fontSize: '0.8125rem', color: 'var(--text-muted)' }}>
              Toggle your availability to receive ride requests
            </p>
          </div>
        </div>
      )}

      {/* Stats */}
      <div className="grid-4" style={{ marginBottom: '2rem' }}>
        <div className="stat-card">
          <div className="stat-icon blue"><FiMapPin /></div>
          <div className="stat-content">
            <h3>{rides.length}</h3>
            <p>Total Rides</p>
          </div>
        </div>
        <div className="stat-card">
          <div className="stat-icon orange"><FiActivity /></div>
          <div className="stat-content">
            <h3>{activeRides.length}</h3>
            <p>Active Rides</p>
          </div>
        </div>
        <div className="stat-card">
          <div className="stat-icon green"><FiDollarSign /></div>
          <div className="stat-content">
            <h3>₹{totalEarnings.toFixed(0)}</h3>
            <p>{isDriver() ? 'Earnings' : 'Spent'}</p>
          </div>
        </div>
        <div className="stat-card">
          <div className="stat-icon purple"><FiStar /></div>
          <div className="stat-content">
            <h3>{avgRating.toFixed(1)} ★</h3>
            <p>Rating</p>
          </div>
        </div>
      </div>

      {/* Quick Actions */}
      {!isDriver() && (
        <div style={{ marginBottom: '2rem' }}>
          <Link to="/request-ride" className="btn btn-primary btn-lg">
            <FiNavigation /> Request a Ride
          </Link>
        </div>
      )}

      {/* Active Rides */}
      {activeRides.length > 0 && (
        <div style={{ marginBottom: '2rem' }}>
          <h2 className="section-title">🚗 Active Rides</h2>
          <div className="grid-2">
            {activeRides.map(ride => (
              <RideCard key={ride.rideId} ride={ride} showDriver={!isDriver()}
                actions={
                  <Link to="/rides" className="btn btn-outline btn-sm">
                    View Details
                  </Link>
                }
              />
            ))}
          </div>
        </div>
      )}

      {/* Recent Rides */}
      <div>
        <h2 className="section-title">📋 Recent Rides</h2>
        {loading ? (
          <div className="loading-spinner"><div className="spinner"></div></div>
        ) : rides.length === 0 ? (
          <div className="empty-state">
            <div className="empty-state-icon">🚗</div>
            <h3>No rides yet</h3>
            <p>{isDriver() ? 'Go online to start receiving ride requests' : 'Book your first ride to get started!'}</p>
          </div>
        ) : (
          <div className="grid-2">
            {rides.slice(0, 6).map(ride => (
              <RideCard key={ride.rideId} ride={ride} showDriver={!isDriver()} />
            ))}
          </div>
        )}
      </div>
    </div>
  );
}
