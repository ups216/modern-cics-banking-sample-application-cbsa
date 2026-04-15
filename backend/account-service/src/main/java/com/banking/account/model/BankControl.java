package com.banking.account.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "bank_control")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BankControl {

    @Id
    @Column(length = 32)
    private String name;

    @Column(name = "value_num")
    private Integer valueNum;

    @Column(length = 40, name = "value_str")
    private String valueStr;
}
