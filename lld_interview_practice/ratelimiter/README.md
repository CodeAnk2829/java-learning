# Rate Limiter LLD

## Requirements
- Configurations are provided at startup (loaded once)
- Each endpoint has configuration specifying: 
    - Algorithm to use
    - Algorithm-specific paramters
    ```
        {
            "endpoint": "/search",
            "algorithm": "TokenBucket",
            "algoConfig": {
                "capacity": 1000,
                "refillRate": 10
            }
        }
    ```
- Different algorithm would have diffrent configurations
- System receives a ClienId and an endpoint
- System enforces rate limiting by checking clientId against an endpoint's configuration
- System returns structured results: {allowed: boolean, remaining: int, retryAfterMs: long}
- If an endpoint is not provided with any configuration then use a default configuration

## Out of Scope
- Distributed Rate Limiter
- Handle concurrent requests from multiple threads
- Dynamic configuration updates

## Core Entities and Relationships
- **RateLimiter**: The orchestrator and entry point for the system. It receives incoming requests with clientId and endpoint, looks up the appropriate endpoint configuration and delegates to the right algorithm to make rate limiting decision. It stores a collection of algorithm instances one per configured endpoint and fallback to default configuration when request hits endpoint we don't have a configuration for.

- **Limiter**: An interface (or a contract) that all the different algorithms would implement. It has a single method: `allow(key)` which returns a `RateLimitResult`. Each concrete algorithms such as *TokenBucket*, *SlidingWindowLog*, *etc* must implement this interface with its own logic and per-key state management approach.

- **RateLimitResult**: A return object that the system would eventually return to the user. It consists of three things: 
    - **allowed**: Whether the client is allowed to make a request in that specific time window
    - **remaining**: Tells the remaining quota for that specific time window
    - **retryAfterMs**: Null or RetryTime if request is denied

## Class Design
```
class RateLimiter:
    - limiters: Map<string, Limiter>
    - defaultLimiter: Limiter

    + RateLimiter(configs, defaultConfig)
    + allow(clientId, endpoint) -> RateLimitResult

class LimiterFactory: 
    + create(configData) -> Limiter

interface Limiter: 
    + allow(key) -> RateLimitResult

class RateLimitResult: 
    - allowed: boolean
    - remaining: int
    - retryAfterMs: long | null

    + RateLimitResult(allowed, remaining, retryAfterMs)
    + isAllowed() -> boolean
    + getRemaining() -> int
    + getRetryAfterMs() -> long | null
```