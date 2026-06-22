
package com.expensetracker.controller;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/expenses")
public class ExpenseController{
 @GetMapping
 public String status(){
   return "Expense Tracker API Running";
 }
}
