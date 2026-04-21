import { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { userAPI, driverAPI } from '../services/api';
import { FiUser, FiMail, FiLock, FiPhone, FiCreditCard, FiTruck } from 'react-icons/fi';

export default function RegisterPage() {
  const [role, setRole] = useState('USER');
  const [formData, setFormData] = useState({
    name: '', email: '', password: '', phoneNumber: '',
    // Driver fields
    licenseNumber: '', vehiclePlateNumber: '', vehicleModel: '',
    vehicleType: 'SEDAN', vehicleColor: '', vehicleYear: 2024,
  });
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);
  const { login } = useAuth();
  const navigate = useNavigate();

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setLoading(true);

    try {
      let res;
      if (role === 'USER') {
        res = await userAPI.register({
          name: formData.name,
          email: formData.email,
          password: formData.password,
          phoneNumber: formData.phoneNumber,
        });
      } else {
        res = await driverAPI.register({
          name: formData.name,
          email: formData.email,
          password: formData.password,
          phoneNumber: formData.phoneNumber,
          licenseNumber: formData.licenseNumber,
          vehiclePlateNumber: formData.vehiclePlateNumber,
          vehicleModel: formData.vehicleModel,
          vehicleType: formData.vehicleType,
          vehicleColor: formData.vehicleColor,
          vehicleYear: parseInt(formData.vehicleYear),
        });
      }
      login(res.data);
      navigate('/dashboard');
    } catch (err) {
      setError(err.response?.data?.error || 'Registration failed.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="auth-container">
      <div className="auth-card slide-in" style={{ maxWidth: '520px' }}>
        <div style={{ textAlign: 'center', marginBottom: '1.5rem' }}>
          <div className="navbar-logo" style={{ margin: '0 auto 1rem', width: '48px', height: '48px', fontSize: '1.25rem' }}>UG</div>
          <h1>Join UrbanGlide</h1>
          <p className="subtitle">Create your account and start riding</p>
        </div>

        {/* Role Tabs */}
        <div className="auth-tabs">
          <button className={`auth-tab ${role === 'USER' ? 'active' : ''}`} onClick={() => setRole('USER')}>
            🧑 Rider
          </button>
          <button className={`auth-tab ${role === 'DRIVER' ? 'active' : ''}`} onClick={() => setRole('DRIVER')}>
            🚗 Driver
          </button>
        </div>

        {error && <div className="error-message">{error}</div>}

        <form onSubmit={handleSubmit}>
          {/* Common Fields */}
          <div className="grid-2">
            <div className="form-group">
              <label className="form-label"><FiUser style={{ marginRight: '0.25rem' }} /> Full Name</label>
              <input type="text" name="name" className="form-input" placeholder="John Doe" value={formData.name} onChange={handleChange} required />
            </div>
            <div className="form-group">
              <label className="form-label"><FiPhone style={{ marginRight: '0.25rem' }} /> Phone</label>
              <input type="tel" name="phoneNumber" className="form-input" placeholder="+91-9876543210" value={formData.phoneNumber} onChange={handleChange} required />
            </div>
          </div>

          <div className="form-group">
            <label className="form-label"><FiMail style={{ marginRight: '0.25rem' }} /> Email</label>
            <input type="email" name="email" className="form-input" placeholder="you@example.com" value={formData.email} onChange={handleChange} required />
          </div>

          <div className="form-group">
            <label className="form-label"><FiLock style={{ marginRight: '0.25rem' }} /> Password</label>
            <input type="password" name="password" className="form-input" placeholder="At least 6 characters" value={formData.password} onChange={handleChange} required minLength={6} />
          </div>

          {/* Driver-specific Fields */}
          {role === 'DRIVER' && (
            <>
              <div style={{ borderTop: '1px solid var(--border-color)', paddingTop: '1.25rem', marginTop: '0.5rem', marginBottom: '1rem' }}>
                <h3 style={{ fontSize: '0.9375rem', fontWeight: 600, marginBottom: '1rem', color: 'var(--primary-400)' }}>
                  <FiTruck style={{ marginRight: '0.25rem' }} /> Vehicle Information
                </h3>
              </div>

              <div className="grid-2">
                <div className="form-group">
                  <label className="form-label"><FiCreditCard style={{ marginRight: '0.25rem' }} /> License Number</label>
                  <input type="text" name="licenseNumber" className="form-input" placeholder="DL-2024-001" value={formData.licenseNumber} onChange={handleChange} required />
                </div>
                <div className="form-group">
                  <label className="form-label">Plate Number</label>
                  <input type="text" name="vehiclePlateNumber" className="form-input" placeholder="KA-01-AB-1234" value={formData.vehiclePlateNumber} onChange={handleChange} required />
                </div>
              </div>

              <div className="grid-2">
                <div className="form-group">
                  <label className="form-label">Vehicle Model</label>
                  <input type="text" name="vehicleModel" className="form-input" placeholder="Swift Dzire" value={formData.vehicleModel} onChange={handleChange} required />
                </div>
                <div className="form-group">
                  <label className="form-label">Vehicle Type</label>
                  <select name="vehicleType" className="form-select" value={formData.vehicleType} onChange={handleChange}>
                    <option value="SEDAN">Sedan</option>
                    <option value="SUV">SUV</option>
                    <option value="HATCHBACK">Hatchback</option>
                    <option value="LUXURY">Luxury</option>
                    <option value="AUTO_RICKSHAW">Auto Rickshaw</option>
                    <option value="BIKE">Bike</option>
                  </select>
                </div>
              </div>

              <div className="grid-2">
                <div className="form-group">
                  <label className="form-label">Color</label>
                  <input type="text" name="vehicleColor" className="form-input" placeholder="White" value={formData.vehicleColor} onChange={handleChange} />
                </div>
                <div className="form-group">
                  <label className="form-label">Year</label>
                  <input type="number" name="vehicleYear" className="form-input" value={formData.vehicleYear} onChange={handleChange} min={2000} max={2030} />
                </div>
              </div>
            </>
          )}

          <button type="submit" className="btn btn-primary btn-block btn-lg" disabled={loading}>
            {loading ? 'Creating Account...' : 'Create Account'}
          </button>
        </form>

        <div className="auth-footer">
          Already have an account? <Link to="/login">Sign in</Link>
        </div>
      </div>
    </div>
  );
}
