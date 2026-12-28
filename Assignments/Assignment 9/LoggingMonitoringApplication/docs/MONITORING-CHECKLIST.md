# Production Monitoring Checklist

## Project
Logging Monitoring Application

## 1. Availability Monitoring

- [ ] Verify that the application starts successfully.
- [ ] Monitor the Spring Boot Actuator health endpoint.
- [ ] Check application availability regularly.
- [ ] Configure alerts when the application becomes unavailable.
- [ ] Monitor application restart failures.

**Endpoint:** `/actuator/health`

## 2. Latency Monitoring

- [ ] Monitor API response times.
- [ ] Track average response time.
- [ ] Identify slow API endpoints.
- [ ] Monitor high response-time variations.
- [ ] Set acceptable response-time thresholds.

**Metric:** `http.server.requests`

## 3. Error Monitoring

- [ ] Monitor HTTP 4xx responses.
- [ ] Monitor HTTP 5xx responses.
- [ ] Track application exceptions.
- [ ] Review ERROR and WARN log entries.
- [ ] Identify repeated application failures.
- [ ] Verify correlation IDs during troubleshooting.

**Metric:** `http.server.requests`

## 4. Resource Utilization Monitoring

- [ ] Monitor CPU usage.
- [ ] Monitor JVM memory usage.
- [ ] Monitor garbage collection activity.
- [ ] Monitor active and peak threads.
- [ ] Check disk usage and log file growth.
- [ ] Configure alerts for high resource consumption.

**Useful metrics:**
- `system.cpu.usage`
- `jvm.memory.used`
- `jvm.threads.live`
- `process.uptime`

## 5. Logging and Security

- [ ] Verify that application logs are generated.
- [ ] Check that correlation IDs appear in diagnostic logs.
- [ ] Ensure passwords and tokens are never logged.
- [ ] Avoid unnecessary personal information in logs.
- [ ] Configure log rotation and retention.
- [ ] Restrict access to production logs.

## Conclusion

This checklist provides a basic approach to monitoring application availability, latency, errors, resource utilization, logging, and security in a production environment.