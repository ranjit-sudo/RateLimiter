package Fatories;

import Interfaces.IRateLimiter;
import Stratergies.TokenBucketRateLimiter;

public class RateLimiterFactory{
    public static IRateLimiter getRateLimiter(String algo, int capacity, int refillRate){
        return switch (algo.toLowerCase()){
            case "token" -> new TokenBucketRateLimiter(capacity, refillRate);
            default -> throw new IllegalArgumentException("Unknown algo provided");
        };
    }
}