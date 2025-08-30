package Stratergies;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import Interfaces.IRateLimiter;

public class TokenBucketRateLimiter implements IRateLimiter{
    private final int capacity;
    private final int refillRate;
    private final ConcurrentHashMap<String,AtomicInteger> userTokens = new ConcurrentHashMap<>();
    private final ScheduledExecutorService scheduler;

    public TokenBucketRateLimiter(int capacity, int refillRate){
        this.capacity = capacity;
        this.refillRate = refillRate;

        scheduler = Executors.newScheduledThreadPool(1);
        scheduler.scheduleAtFixedRate(()->{
            for(var entry : userTokens.entrySet()){
                entry.getValue().set(Math.min(capacity, entry.getValue().get() + refillRate ));
            }
        },0,1, TimeUnit.SECONDS);
    }

    @Override
    public boolean tryAcquire(String userId){
        userTokens.putIfAbsent(userId, new AtomicInteger(capacity));
        AtomicInteger tokens = userTokens.get(userId);

        int current;
        do{
            current = tokens.get();
            if(current == 0)    return false;
        }while(!tokens.compareAndSet(current,current-1));

        return true;

    }
}