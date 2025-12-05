package iocode.web.app.DIVABANK.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private Long accountId;

    private Double balance;
    private String accountName;
    private String accountNumber;
    private String currency;
    private String code;
    private String label;
    private Character symbol;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
    private LocalDateTime createdAt;
    private String status;
    private String type;
}