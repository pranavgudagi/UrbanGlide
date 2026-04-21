import { getStatusBadgeClass, getStatusLabel } from '../utils/helpers';
import { FiMapPin, FiNavigation, FiClock, FiDollarSign, FiUser } from 'react-icons/fi';

export default function RideCard({ ride, actions, showDriver = true }) {
  return (
    <div className="ride-card fade-in">
      {/* Route Info */}
      <div className="ride-route">
        <div className="ride-route-dots">
          <div className="ride-dot"></div>
          <div className="ride-route-line"></div>
          <div className="ride-dot dest"></div>
        </div>
        <div className="ride-locations">
          <div className="ride-location">
            <FiMapPin style={{ marginRight: '0.25rem', color: '#4dd0e1' }} />
            {ride.pickupLocation}
          </div>
          <div className="ride-location muted" style={{ marginTop: '0.5rem' }}>
            <FiNavigation style={{ marginRight: '0.25rem', color: '#ff8a65' }} />
            {ride.destination}
          </div>
        </div>
        <span className={`badge ${getStatusBadgeClass(ride.status)}`}>
          {getStatusLabel(ride.status)}
        </span>
      </div>

      {/* Meta Info */}
      <div className="ride-meta">
        {ride.totalFare != null && (
          <div className="ride-fare">
            <FiDollarSign style={{ marginRight: '0.125rem' }} />
            ₹{ride.totalFare?.toFixed(2)}
          </div>
        )}
        {ride.distance != null && (
          <span style={{ color: 'var(--text-muted)', fontSize: '0.8125rem' }}>
            <FiClock style={{ marginRight: '0.25rem' }} />
            {ride.distance?.toFixed(1)} km
          </span>
        )}
        {showDriver && ride.driverName && (
          <div className="ride-driver">
            <FiUser />
            <span>Driver: {ride.driverName}</span>
          </div>
        )}
        {ride.userName && !showDriver && (
          <div className="ride-driver">
            <FiUser />
            <span>Rider: {ride.userName}</span>
          </div>
        )}
      </div>

      {/* Actions */}
      {actions && (
        <div className="ride-actions">
          {actions}
        </div>
      )}
    </div>
  );
}
