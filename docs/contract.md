# Foundation API contract

Application APIs are intentionally unavailable until their contracts and security are implemented. JSON errors produced by the security layer follow the existing platform's `status`, `statusCode`, `message`, and `data` envelope, with HTTP status matching `statusCode`. A message contains `type`, `code`, and `message`; optional code and data currently serialize as null. Example:

```json
{"status":"ERROR","statusCode":401,"message":[{"type":"ERROR","code":null,"message":"Authentication required"}],"data":null}
```

Only liveness and readiness probes are public. Their actuator response is a deliberate exception to the envelope. This foundation does not assert compatibility for feature APIs; OpenAPI, representative existing endpoints, pagination, authentication, uploads, downloads and error examples must be reviewed before those APIs are implemented.
