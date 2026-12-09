package ratelimiter.origin.utils.limiterfactory;

import ratelimiter.origin.utils.RateLimitResult;

public interface Limiter {
    RateLimitResult allow(String key);
}
