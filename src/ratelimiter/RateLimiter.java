package ratelimiter;

public class RateLimiter {

    private final TokenBucket tokenBucket;

    public RateLimiter(int capacity, int refillRate) {
        this.tokenBucket = new TokenBucket(capacity, refillRate);
    }

    public boolean allowRequest() {
        return tokenBucket.allowRequest();
    }
}
