import { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { userAPI, driverAPI } from '../services/api';
import { FiMail, FiLock } from 'react-icons/fi';

export default function LoginPage() {
  const [role, setRole] = useState('USER');
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);
  const { login } = useAuth();
  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setLoading(true);

    try {
      const loginData = { email, password, role };
      let res;
      if (role === 'USER') {
        res = await userAPI.login(loginData);
      } else {
        res = await driverAPI.login(loginData);
      }
      login(res.data);
      navigate('/dashboard');
    } catch (err) {
      setError(err.response?.data?.error || 'Login failed. Please check your credentials.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="auth-container">
      <div className="auth-card slide-in">
        <div style={{ textAlign: 'center', marginBottom: '1.5rem' }}>
          <div className="navbar-logo" style={{ margin: '0 auto 1rem', width: '48px', height: '48px', fontSize: '1.25rem' }}>UG</div>
          <h1>Welcome Back</h1>
          <p className="subtitle">Sign in to your UrbanGlide account</p>
        </div>

        {/* Role Tabs */}
        <div className="auth-tabs">
          <button
            className={`auth-tab ${role === 'USER' ? 'active' : ''}`}
            onClick={() => setRole('USER')}
          >
            🧑 Rider
          </button>
          <button
            className={`auth-tab ${role === 'DRIVER' ? 'active' : ''}`}
            onClick={() => setRole('DRIVER')}
          >
            🚗 Driver
          </button>
        </div>

        {error && <div className="error-message">{error}</div>}

        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label className="form-label">
              <FiMail style={{ marginRight: '0.25rem' }} /> Email
            </label>
            <input
              type="email"
              className="form-input"
              placeholder="Enter your email"
              value={email}
              onChange={(e) => setEmail(e.target.value)}
              required
            />
          </div>

          <div className="form-group">
            <label className="form-label">
              <FiLock style={{ marginRight: '0.25rem' }} /> Password
            </label>
            <input
              type="password"
              className="form-input"
              placeholder="Enter your password"
              value={password}
              onChange={(e) => setPassword(e.target.value)}
              required
            />
          </div>

          <button type="submit" className="btn btn-primary btn-block btn-lg" disabled={loading}>
            {loading ? 'Signing in...' : 'Sign In'}
          </button>
        </form>

        <div className="auth-footer">
          Don't have an account? <Link to="/register">Sign up here</Link>
        </div>

        {/* Quick login hint */}
        <div style={{ marginTop: '1.5rem', padding: '1rem', background: 'var(--bg-secondary)', borderRadius: 'var(--radius-sm)', fontSize: '0.8125rem', color: 'var(--text-muted)' }}>
          <strong style={{ color: 'var(--text-secondary)' }}>Demo Accounts:</strong><br />
          <span>Rider: sarah@example.com / password123</span><br />
          <span>Driver: mark@example.com / password123</span>
        </div>
      </div>
    </div>
  );
}
