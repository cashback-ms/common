package com.company.common.event;

import com.company.common.enums.OperationType;
import com.company.common.enums.PaymentType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static lombok.AccessLevel.PRIVATE;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = PRIVATE)
public class TransactionEvent {
    BigDecimal amount;
    Long accountId;
    PaymentType paymentType;
    OperationType operation;
    LocalDateTime timestamp;
}
