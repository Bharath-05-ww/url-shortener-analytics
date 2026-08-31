import {
  LineChart,
  Line,
  XAxis,
  YAxis,
  CartesianGrid,
  Tooltip,
  ResponsiveContainer
} from 'recharts';

import '../css/ClicksChart.css';

function ClicksChart({ selectedCode, timeseries }) {
  if (!selectedCode) return null;

  return (
    <div className="analytics-card">
      <div className="analytics-header">
        <div>
          <p className="analytics-label">ANALYTICS</p>
          <h2>Clicks over time</h2>
        </div>

        <span className="selected-code">
          /{selectedCode}
        </span>
      </div>

      {timeseries.length === 0 ? (
        <div className="no-clicks">
          <div className="chart-empty-icon">📊</div>
          <h3>No clicks yet</h3>
          <p>
            Analytics will appear here once someone visits your
            shortened URL.
          </p>
        </div>
      ) : (
        <div className="chart-wrapper">
          <ResponsiveContainer width="100%" height={320}>
            <LineChart
              data={timeseries}
              margin={{
                top: 10,
                right: 20,
                left: 0,
                bottom: 10
              }}
            >
              <CartesianGrid
                strokeDasharray="3 3"
                stroke="#e5e7eb"
                vertical={false}
              />

              <XAxis
                dataKey="day"
                axisLine={false}
                tickLine={false}
                tick={{
                  fill: '#64748b',
                  fontSize: 12
                }}
              />

              <YAxis
                allowDecimals={false}
                axisLine={false}
                tickLine={false}
                tick={{
                  fill: '#64748b',
                  fontSize: 12
                }}
              />

              <Tooltip
                contentStyle={{
                  background: '#ffffff',
                  border: '1px solid #e5e7eb',
                  borderRadius: '8px',
                  boxShadow: '0 5px 15px rgba(0,0,0,0.08)'
                }}
              />

              <Line
                type="monotone"
                dataKey="clicks"
                stroke="#4f46e5"
                strokeWidth={3}
                dot={{
                  r: 4,
                  fill: '#4f46e5'
                }}
                activeDot={{
                  r: 6
                }}
              />
            </LineChart>
          </ResponsiveContainer>
        </div>
      )}
    </div>
  );
}

export default ClicksChart;