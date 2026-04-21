import { useState } from 'react';
import { FiStar } from 'react-icons/fi';

export default function RatingModal({ ride, onSubmit, onClose, revieweeType }) {
  const [score, setScore] = useState(0);
  const [hoverScore, setHoverScore] = useState(0);
  const [comments, setComments] = useState('');

  const handleSubmit = (e) => {
    e.preventDefault();
    if (score === 0) return;
    onSubmit({ score, comments });
  };

  return (
    <div className="modal-overlay" onClick={onClose}>
      <div className="modal slide-in" onClick={e => e.stopPropagation()}>
        <h2>Rate Your {revieweeType === 'DRIVER' ? 'Driver' : 'Rider'}</h2>
        <p style={{ color: 'var(--text-muted)', marginBottom: '1.5rem', fontSize: '0.875rem' }}>
          How was your experience on this ride?
        </p>

        <form onSubmit={handleSubmit}>
          {/* Stars */}
          <div style={{ textAlign: 'center', marginBottom: '1.5rem' }}>
            <div className="stars" style={{ justifyContent: 'center', fontSize: '2rem' }}>
              {[1, 2, 3, 4, 5].map((s) => (
                <FiStar
                  key={s}
                  className={`star ${s <= (hoverScore || score) ? 'filled' : ''}`}
                  style={{
                    fill: s <= (hoverScore || score) ? '#ffc107' : 'none',
                    cursor: 'pointer',
                    fontSize: '2rem',
                  }}
                  onClick={() => setScore(s)}
                  onMouseEnter={() => setHoverScore(s)}
                  onMouseLeave={() => setHoverScore(0)}
                />
              ))}
            </div>
            <p style={{ color: 'var(--text-muted)', marginTop: '0.5rem', fontSize: '0.875rem' }}>
              {score === 0 ? 'Select a rating' : 
               score === 1 ? 'Poor' : 
               score === 2 ? 'Fair' : 
               score === 3 ? 'Good' : 
               score === 4 ? 'Very Good' : 'Excellent!'}
            </p>
          </div>

          {/* Comments */}
          <div className="form-group">
            <label className="form-label">Comments (optional)</label>
            <textarea
              className="form-input"
              rows="3"
              placeholder="Share your experience..."
              value={comments}
              onChange={(e) => setComments(e.target.value)}
              style={{ resize: 'vertical' }}
            />
          </div>

          <div style={{ display: 'flex', gap: '0.75rem' }}>
            <button type="button" className="btn btn-secondary" onClick={onClose} style={{ flex: 1 }}>
              Cancel
            </button>
            <button
              type="submit"
              className="btn btn-primary"
              disabled={score === 0}
              style={{ flex: 1 }}
            >
              Submit Rating
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}
