package domain;

import java.time.LocalDateTime;

public class Transaction {
    private String accountNumber;
    private String id;
    private Type type;
    private Double amount;
    private LocalDateTime timeStamp;
    private String note;

    public Transaction(String accountNumber, String id, Double amount, LocalDateTime timeStamp, String note) {
        this.accountNumber = accountNumber;
        this.id = id;
        this.amount = amount;
        this.timeStamp = timeStamp;
        this.note = note;
    }

}
