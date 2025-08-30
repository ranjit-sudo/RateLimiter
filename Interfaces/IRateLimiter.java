package Interfaces;

public interface IRateLimiter{
    boolean tryAcquire(String userId);
}