package com.vidhyan.bank.model;
import java.time.LocalDateTime;
import lombok.*;
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Transaction {
    private  String type;
    private double amount;
    private LocalDateTime timestamp;

}
