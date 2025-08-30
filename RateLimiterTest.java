import Interfaces.IRateLimiter;
import Fatories.RateLimiterFactory;

public class RateLimiterTest{
    public static void main(String[] args) throws InterruptedException {
        IRateLimiter limiter = RateLimiterFactory.getRateLimiter("token", 3, 2);

        for(int i=0;i<1000;i++){
            String user = (i%2 == 0) ? "UserA" : "UserB";
            boolean allowed = limiter.tryAcquire(user);
            System.out.println("Req-" + i + " for " + user + " -> " + (allowed ? "Allowed" : "Denied"));
            Thread.sleep(200);
        }
    }
}