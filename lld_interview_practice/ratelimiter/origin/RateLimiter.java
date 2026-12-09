package ratelimiter.origin;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ratelimiter.origin.utils.RateLimitResult;
import ratelimiter.origin.utils.limiterfactory.Limiter;
import ratelimiter.origin.utils.limiterfactory.LimiterFactory;

public class RateLimiter {
    private Map<String, Limiter> limiters;
    private Limiter defaultLimiter;

    public RateLimiter(List<Map<String, Object>> configs, Map<String, Object> defaultConfig) {
        LimiterFactory limiterFactory = new LimiterFactory();
        this.limiters = new HashMap<>();
        for(Map<String, Object> config:configs) {
            String endpoint = (String) config.get("endpoint");
            if(endpoint == null) continue;
            Limiter limiter = limiterFactory.create(config);
            this.limiters.put(endpoint, limiter);
        }
        this.defaultLimiter = limiterFactory.create(defaultConfig);
    } 

    public RateLimitResult allow(String clientId, String endpoint) {
        Limiter limiter = limiters.getOrDefault(endpoint, defaultLimiter);
        return limiter.allow(clientId);
    }
}
