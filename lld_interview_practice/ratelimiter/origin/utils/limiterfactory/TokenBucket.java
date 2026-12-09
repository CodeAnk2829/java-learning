package ratelimiter.origin.utils.limiterfactory;

import ratelimiter.origin.utils.RateLimitResult;

public class TokenBucket implements Limiter {
    private int capacity;
    private int refillRate;

    public TokenBucket(int capacity, int refillRate) {
        this.capacity = capacity;
        this.refillRate = refillRate;
    }

    public RateLimitResult allow(String key) {
        return null;
    }
}
