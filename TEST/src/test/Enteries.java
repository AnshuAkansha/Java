package test;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

@Getter
@Data
public class Enteries {
    String id;
    int amount;
    String status;
    int timestamp;

    public Enteries(String id, int amount, String status, int timestamp) {
        this.id = id;
        this.amount = amount;
        this.status = status;
        this.timestamp = timestamp;
    }
}
/**
 *  { id: "a1", amount: 100, status: "success",  timestamp: 1000 },
 *
 *   { id: "a2", amount: 200, status: "failed",   timestamp: 1001 },
 *
 *   { id: "a3", amount: 50,  status: "success",  timestamp: 1002 },
 */