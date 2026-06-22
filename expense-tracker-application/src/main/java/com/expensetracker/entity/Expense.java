
package com.expensetracker.entity;
import jakarta.persistence.*;
@Entity
public class Expense{
 @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;
 private String category;
 private double amount;
 public Expense(){}
 public Long getId(){return id;}
 public String getCategory(){return category;}
 public void setCategory(String category){this.category=category;}
 public double getAmount(){return amount;}
 public void setAmount(double amount){this.amount=amount;}
}
