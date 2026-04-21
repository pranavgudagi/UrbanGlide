import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { FiLogOut, FiUser, FiTruck, FiMap, FiHome } from 'react-icons/fi';

export default function Navbar() {
  const { user, logout, isDriver } = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate('/');
  };

  return (
    <nav className="navbar">
      <Link to="/" className="navbar-brand">
        <div className="navbar-logo">UG</div>
        <span className="navbar-title">UrbanGlide</span>
      </Link>

      <div className="navbar-links">
        {user ? (
          <>
            <Link to="/dashboard" className="navbar-link">
              <FiHome style={{ marginRight: '0.25rem' }} /> Dashboard
            </Link>
            {!isDriver() && (
              <Link to="/request-ride" className="navbar-link">
                <FiMap style={{ marginRight: '0.25rem' }} /> Request Ride
              </Link>
            )}
            <Link to="/rides" className="navbar-link">
              <FiTruck style={{ marginRight: '0.25rem' }} /> My Rides
            </Link>
          </>
        ) : (
          <>
            <Link to="/login" className="navbar-link">Login</Link>
            <Link to="/register" className="btn btn-primary btn-sm">Sign Up</Link>
          </>
        )}
      </div>

      {user && (
        <div className="navbar-user">
          <div className="navbar-avatar">{user.name?.charAt(0).toUpperCase()}</div>
          <span className="navbar-username">{user.name}</span>
          <span className="badge badge-info">{user.role}</span>
          <button className="navbar-link" onClick={handleLogout} title="Logout">
            <FiLogOut />
          </button>
        </div>
      )}
    </nav>
  );
}
