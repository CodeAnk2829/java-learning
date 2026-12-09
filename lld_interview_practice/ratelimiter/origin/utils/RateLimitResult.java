package ratelimiter.origin.utils;

public class RateLimitResult {
    private boolean allowed;
    private int remaining;
    private long retryAfterMS;

    public RateLimitResult(boolean allowed, int remaining, long retryAfterMS) {
        this.allowed = allowed;
        this.remaining = remaining;
        this.retryAfterMS = retryAfterMS;
    }   

    public boolean isAllowed() {
        return this.allowed;
    }

    public int getRemaining() {
        return this.remaining;
    }

    public long getRetryAfter() {
        return this.retryAfterMS;
    }
}
