
package accounts;

public class Account {
    int accNo;
    String name;
    double balance;

    public Account(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public double getBalance() {
        return balance;
    }

    public void display() {
        System.out.println("\nAccount Number: " + accNo);
        System.out.println("Customer Name: " + name);
        System.out.println("Balance: " + balance);
    }
}



package services;

import accounts.Account;

public class Interest {
    public void calculate(Account a) {
        double interest = a.getBalance() * 5 / 100;
        a.deposit(interest);
        System.out.println("Interest Added: " + interest);
    }
}


import accounts.Account;
import services.Interest;

public class BankDemo {
    public static void main(String[] args) {

        Account a = new Account(101, "Vaishnavi", 10000);

        a.display();

        a.deposit(2000);
        a.withdraw(3000);

        Interest i = new Interest();
        i.calculate(a);

        System.out.println("\nUpdated Account Details:");
        a.display();
    }
}
