import { useState, useEffect } from 'react';
import UrlForm from './Components/UrlForm';
import UrlTable from './Components/UrlTable';
import ClicksChart from './Components/ClicksChart';

import './App.css';

function App() {
  const [urls, setUrls] = useState([]);
  const [loading, setLoading] = useState(true);
  const [selectedCode, setSelectedCode] = useState(null);
  const [timeseries, setTimeseries] = useState([]);

  const fetchUrls = () => {
    fetch('http://localhost:8081/api/urls')
      .then(response => response.json())
      .then(data => {
        setUrls(data);
        setLoading(false);
      })
      .catch(error => {
        console.error('Failed to fetch URLs:', error);
        setLoading(false);
      });
  };

  useEffect(() => {
    fetchUrls();
  }, []);

  const handleSelectUrl = (shortCode) => {
    setSelectedCode(shortCode);

    fetch(`http://localhost:8081/api/analytics/${shortCode}/timeseries`)
      .then(response => response.json())
      .then(data => setTimeseries(data))
      .catch(error =>
        console.error('Failed to fetch timeseries:', error)
      );
  };

  if (loading) {
    return (
      <div className="loading-screen">
        <div className="loading-spinner"></div>
        <p>Loading your dashboard...</p>
      </div>
    );
  }

  return (
    <div className="app">
      <header className="dashboard-header">
        <div className="header-content">
          <div className="brand">
            <div className="brand-icon">↗</div>

            <div>
              <h1>URL Shortener</h1>
              <p>Short links. Powerful analytics.</p>
            </div>
          </div>

          <div className="status">
            <span className="status-dot"></span>
            System Online
          </div>
        </div>
      </header>

      <main className="dashboard">
        <section className="welcome-section">
          <div>
            <p className="section-label">DASHBOARD</p>
            <h2>Manage your links</h2>
            <p className="section-description">
              Create short URLs and track their performance in real time.
            </p>
          </div>
        </section>

        <section className="create-section">
          <div className="card-title">
            <div className="card-icon">🔗</div>

            <div>
              <h3>Create a short URL</h3>
              <p>Paste a long URL to generate a short link.</p>
            </div>
          </div>

          <UrlForm onUrlCreated={fetchUrls} />
        </section>

        <UrlTable
          urls={urls}
          selectedCode={selectedCode}
          onSelectUrl={handleSelectUrl}
        />

        <ClicksChart
          selectedCode={selectedCode}
          timeseries={timeseries}
        />
      </main>
    </div>
  );
}

export default App;