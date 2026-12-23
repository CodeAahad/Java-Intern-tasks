package Task_2;

import java.util.ArrayList;

public class Bank_Account {

    private ArrayList<String> transactions = new ArrayList<>();


    private double balance ;
    public Bank_Account(double amount){
        if(amount <= 0){
            throw new IllegalArgumentException("Invalid Deposit ! ");
        }
        this.balance = amount;
        transactions.add("Deposited : "+balance);
    }

    protected void showBalance() {
        System.out.printf("Available Balance : %.2f %n",balance);
    }

    protected void deposit(double amount){
        if(amount <= 0){
            throw new IllegalArgumentException("Invalid Deposit ! ");
        }
        balance = balance + amount;
        System.out.printf("%.2f Deposited Successfully! %n",amount);
        transactions.add("Deposited : "+amount);
    }
    protected void withdraw(double amount)throws InsufficientFundsException{
        if(amount <= 0){
            throw new IllegalArgumentException("Invalid Withdraw ! ");
        }
            if(balance>=amount){
                balance = balance- amount;
                System.out.printf("%.2f Withdrawn Successfully %n",amount);
                transactions.add("Withdrawn : "+amount);
            }else {
                throw new InsufficientFundsException("Insufficient Balance!");
            }

    }
    protected void showTransactions(){
        System.out.println("Transaction History : ");

        for (String transaction : transactions){
            System.out.println(transaction);
        }
    }

}
