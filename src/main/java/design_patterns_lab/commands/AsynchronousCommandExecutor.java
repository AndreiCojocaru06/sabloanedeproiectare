package design_patterns_lab.commands;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Component
public class AsynchronousCommandExecutor {
    private final ExecutorService executorService = Executors.newFixedThreadPool(4);
    private final Map<String, String> requestStatuses = new ConcurrentHashMap<>();
    private final Map<String, Object> requestResults = new ConcurrentHashMap<>();

    public <T> String submitCommand(Command<T> command) {
        String requestId = UUID.randomUUID().toString();
        requestStatuses.put(requestId, "IN_PROGRESS");

        executorService.submit(() -> {
            try {
                T result = command.execute();
                requestResults.put(requestId, result);
                requestStatuses.put(requestId, "COMPLETED");
            } catch (Exception e) {
                requestStatuses.put(requestId, "FAILED: " + e.getMessage());
            }
        });

        return requestId;
    }

    public String getStatus(String requestId) {
        return requestStatuses.getOrDefault(requestId, "NOT_FOUND");
    }

    public Object getResult(String requestId) {
        return requestResults.get(requestId);
    }
}