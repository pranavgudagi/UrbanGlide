import { Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { FiMapPin, FiShield, FiClock, FiStar, FiZap, FiSmartphone } from 'react-icons/fi';

export default function HomePage() {
  const { user } = useAuth();

  return (
    <div className="fade-in">
      {/* Hero Section */}
      <section className="hero">
        <div className="hero-content">
          <h1>Your Ride, Your Way.</h1>
          <p>
            Experience seamless urban transportation with UrbanGlide. 
            Request rides instantly, track in real-time, and travel safely.
          </p>
          <div style={{ display: 'flex', gap: '1rem', justifyContent: 'center', flexWrap: 'wrap' }}>
            {user ? (
              <Link to="/dashboard" className="btn btn-primary btn-lg">
                Go to Dashboard
              </Link>
            ) : (
              <>
                <Link to="/register" className="btn btn-primary btn-lg">
                  Get Started
                </Link>
                <Link to="/login" className="btn btn-secondary btn-lg">
                  Sign In
                </Link>
              </>
            )}
          </div>
        </div>
      </section>

      {/* Features */}
      <section className="page-container">
        <h2 className="section-title" style={{ textAlign: 'center', marginBottom: '2rem', fontSize: '1.75rem' }}>
          Why Choose UrbanGlide?
        </h2>
        <div className="grid-3">
          <FeatureCard
            icon={<FiZap />}
            color="blue"
            title="Instant Booking"
            desc="Request a ride in seconds. Our smart system matches you with the nearest available driver."
          />
          <FeatureCard
            icon={<FiMapPin />}
            color="orange"
            title="Real-Time Tracking"
            desc="Track your driver in real-time. Know exactly when they'll arrive at your pickup location."
          />
          <FeatureCard
            icon={<FiShield />}
            color="green"
            title="Safe & Secure"
            desc="Verified drivers, real-time monitoring, and emergency support for worry-free rides."
          />
          <FeatureCard
            icon={<FiClock />}
            color="purple"
            title="24/7 Available"
            desc="Need a ride at 3 AM? UrbanGlide operates round the clock, rain or shine."
          />
          <FeatureCard
            icon={<FiStar />}
            color="orange"
            title="Rate & Review"
            desc="Share your experience. Both riders and drivers can rate each other for quality assurance."
          />
          <FeatureCard
            icon={<FiSmartphone />}
            color="blue"
            title="Smart Fare"
            desc="Transparent pricing with no hidden charges. Pay what you see, every time."
          />
        </div>
      </section>

      {/* Stats */}
      <section className="page-container" style={{ paddingTop: '0' }}>
        <div className="grid-4" style={{ marginTop: '2rem' }}>
          <StatItem value="50K+" label="Happy Riders" />
          <StatItem value="10K+" label="Active Drivers" />
          <StatItem value="1M+" label="Rides Completed" />
          <StatItem value="4.8★" label="Average Rating" />
        </div>
      </section>
    </div>
  );
}

function FeatureCard({ icon, color, title, desc }) {
  return (
    <div className="card" style={{ textAlign: 'center' }}>
      <div className={`stat-icon ${color}`} style={{ margin: '0 auto 1rem', width: '56px', height: '56px', fontSize: '1.5rem' }}>
        {icon}
      </div>
      <h3 style={{ fontSize: '1.0625rem', fontWeight: 600, marginBottom: '0.5rem' }}>{title}</h3>
      <p style={{ color: 'var(--text-muted)', fontSize: '0.875rem', lineHeight: 1.6 }}>{desc}</p>
    </div>
  );
}

function StatItem({ value, label }) {
  return (
    <div className="stat-card" style={{ flexDirection: 'column', textAlign: 'center' }}>
      <h3 style={{ fontSize: '2rem', fontWeight: 800, background: 'var(--gradient-primary)', WebkitBackgroundClip: 'text', WebkitTextFillColor: 'transparent' }}>
        {value}
      </h3>
      <p style={{ color: 'var(--text-muted)', fontSize: '0.875rem' }}>{label}</p>
    </div>
  );
}
