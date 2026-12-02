package com.tripsync.expense.entity;

import com.tripsync.user.entity.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "expense_split",
uniqueConstraints={
  @UniqueConstraint(
          name = "uk_expense_split_expense_user",
          columnNames = {"expense_id","user_id"}
  )
})
public class ExpenseSplit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "expense_id",nullable = false)
    private Expense expense;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user_id",nullable = false)
    private User user;

    @Column(nullable = false,precision = 12,scale = 2)
    private BigDecimal shareAmount;
}
