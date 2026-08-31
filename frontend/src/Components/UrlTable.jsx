import '../css/UrlTable.css';

function UrlTable({ urls, selectedCode, onSelectUrl }) {
  return (
    <div className="url-table-card">
      <div className="table-header">
        <div>
          <h2>Your Short URLs</h2>
          <p>Click a URL to view detailed analytics</p>
        </div>

        <span className="url-count">
          {urls.length} {urls.length === 1 ? 'URL' : 'URLs'}
        </span>
      </div>

      <div className="table-container">
        <table className="url-table">
          <thead>
            <tr>
              <th>Short Code</th>
              <th>Long URL</th>
              <th>Total Clicks</th>
            </tr>
          </thead>

          <tbody>
            {urls.map(url => (
              <tr
                key={url.shortCode}
                onClick={() => onSelectUrl(url.shortCode)}
                className={
                  selectedCode === url.shortCode
                    ? 'selected-row'
                    : ''
                }
              >
                <td>
                  <span className="short-code">
                    /{url.shortCode}
                  </span>
                </td>

                <td>
                  <div className="long-url">
                    {url.longUrl}
                  </div>
                </td>

                <td>
                  <span className="click-count">
                    {url.totalClicks}
                  </span>
                </td>
              </tr>
            ))}
          </tbody>
        </table>

        {urls.length === 0 && (
          <div className="empty-table">
            <div className="empty-icon">🔗</div>
            <h3>No URLs yet</h3>
            <p>Create your first shortened URL above.</p>
          </div>
        )}
      </div>
    </div>
  );
}

export default UrlTable;