import { useState } from 'react';
import '../css/UrlForm.css';

function UrlForm({ onUrlCreated }) {
  const [newUrl, setNewUrl] = useState('');

  const handleSubmit = (e) => {
    e.preventDefault();

    fetch('http://localhost:8081/api/shorten', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ url: newUrl })
    })
      .then(response => response.json())
      .then(() => {
        setNewUrl('');
        onUrlCreated();
      })
      .catch(error => console.error('Failed to shorten URL:', error));
  };

  return (
    <form className="url-form" onSubmit={handleSubmit}>
      <div className="url-input-wrapper">
        <input
          type="text"
          value={newUrl}
          onChange={(e) => setNewUrl(e.target.value)}
          placeholder="Paste your long URL here..."
          required
        />

        <button type="submit">
          Shorten URL
        </button>
      </div>
    </form>
  );
}

export default UrlForm;