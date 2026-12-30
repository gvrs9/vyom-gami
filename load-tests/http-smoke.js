import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
  vus: 1,
  iterations: 5,
};

export default function () {
  const baseUrl = __ENV.BASE_URL || 'http://localhost:8080';
  const response = http.get(`${baseUrl}/actuator/health`);

  check(response, {
    'health endpoint returns 200': (r) => r.status === 200,
  });

  sleep(1);
}
