package extras;
import java.util.HashMap;
import java.util.Map;
public class SessionTrackingDemo {
    public static void main(String[] args) {
        Map<String, Integer> visits = new HashMap<>();
        String[] requests = {"A", "B", "A"};
        for (String sessionId : requests) {
            int count = visits.getOrDefault(sessionId, 0) + 1;
            visits.put(sessionId, count);
            System.out.println("Session " + sessionId + ": visit " + count);
        }
    }
}
