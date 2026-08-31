import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
  vus: 20,           // 20 virtual users hitting the endpoint concurrently
  duration: '30s',   // for 30 seconds
};

export default function () {
  const res = http.get('http://localhost:8081/1'); // use a real short code from your data
  check(res, {
    'status is 302': (r) => r.status === 302,
  });
  sleep(0.1);
}