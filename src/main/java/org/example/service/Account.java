package org.example.service;
import org.example.model.Transaction;
import java.util.*;

public class Account implements  AccountService {

private int balance = 0;
ArrayList<Transaction> transactions = new ArrayList<>();
   //FIFO
   private Queue<String> dates = new LinkedList<>();
    {
        dates.add("10-01-2012");
        dates.add("13-01-2012");
        dates.add("14-01-2012");
    }

    @Override
    public void deposit(int amount) {
    if (amount <= 0) {
     throw new IllegalArgumentException("Deposit Amount must be greater than 0");
    }
    balance += amount;
    String date = dates.poll();
    transactions.add(new Transaction(date,amount ,balance));

}

    @Override
    public void withdraw(int amount) {
     if (amount <= 0) {
         throw new IllegalArgumentException("Withdraw Amount must be greater than 0");
     }
     if (amount > balance) {
         throw new IllegalArgumentException("Insufficient balance");
     }
     balance -= amount;
     String date = dates.poll();
     transactions.add(new Transaction(date,-amount ,balance));

    }

    @Override
    public void printStatement() {
    System.out.println("Date       || Amount || Balance");
        ArrayList<Transaction> reverseOrder = new ArrayList<>(transactions);
        Collections.reverse(reverseOrder);
        for(Transaction t : reverseOrder) {
            System.out.println(t.getDate() + " || " + t.getAmount() + "   || " + t.getBalance());
        }

    }
}
