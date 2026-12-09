package ratelimiter.origin.utils.limiterfactory;

import ratelimiter.origin.utils.RateLimitResult;

public class SlidingWindowLog implements Limiter {
    private int maxRequests;
    private long windowMs;

    public SlidingWindowLog(int maxRequests, long windowMs) {
        this.maxRequests = maxRequests;
        this.windowMs = windowMs;
    }

    public RateLimitResult allow(String key) {
        return null;
    }
}
