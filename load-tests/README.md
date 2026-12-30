# Load testing with Grafana k6

We use [Grafana k6](https://grafana.com/oss/k6/) for HTTP and WebSocket load testing.

Install k6 separately in the Codespace or local development environment. Load-test scripts are JavaScript/TypeScript and live outside the Kotlin application.

Start with a smoke test, then define realistic workload profiles and thresholds before running stress, spike, or soak tests. Do not run high-volume tests against systems you do not own or have explicit permission to test.

See: https://grafana.com/docs/k6/latest/testing-guides/api-load-testing/
