// Author: Joshua Adjei
// Project: BANK ACCOUNT SIMULATION APPLICATOIN
// Date: October 16, 2025

import java.util.Scanner;

public class TestBankAccount {
  public static void main(String[] args) {
    System.out.println(); // Print a new line

    System.out.println("WELCOME TO THE BANK ACCOUNT SIMULATION APPLICATOIN");
    System.out.println("--------------------------------------------------");
    System.out.println(); // Print a new line

    try(Scanner input = new Scanner(System.in)) {

      BankAccount savAcc1 = new BankAccount(BankAccount.AccountType.SAVINGS, "SAV001", 200);

      BankAccount curAcc1 = new BankAccount(BankAccount.AccountType.CURRENT, "CUR001");

      System.out.println("--- Account detials ---");
      System.out.println("========================");
      // Testing Various methods(getters) of BankAccount(savAcc)
      testSavingsAccountGetters(savAcc1); 

      System.out.println(); // Print a new line
      
      // Testing Various methods(getters) of BankAccount(curAcc)
      testCurrentAccountGetters(curAcc1);

      System.out.println(); // Print a new line

      // Testing the deposite method
      System.out.printf("How much do you want to deposit into account %s: ", savAcc1.getAccountID());
      double amountIntoSavAcc1 = input.nextInt();

      System.out.printf("How much do you want to deposit into account %s: ", curAcc1.getAccountID());
      double amountIntoCurAcc1 = input.nextInt();

      savAcc1.deposit(amountIntoSavAcc1);
      curAcc1.deposit(amountIntoCurAcc1);

      System.out.println(); // Print a new line

      // Testing Various methods(getters) of BankAccount(savAcc) after deposit
      System.out.println("--- Account detials after deposit ---");
      System.out.println("=====================================");
      testSavingsAccountGetters(savAcc1);

      System.out.println(); // Print a new line
      
      // Testing Various methods(getters) of BankAccount(curAcc) after deposit
      testCurrentAccountGetters(curAcc1);

      System.out.println(); // Print a new line

      // Testing the withdrawal method
      System.out.printf("How much do you want to withdraw from account %s: ", savAcc1.getAccountID());
      int amountFromSavAcc1 = input.nextInt();
      System.out.printf("How much do you want to withdraw from account %s: ", curAcc1.getAccountID());
      int amountFromCurAcc1 = input.nextInt();

      System.out.println(); // Print a new line

      savAcc1.withdraw(amountFromSavAcc1);
      curAcc1.withdraw(amountFromCurAcc1);

      System.out.println(); // Print a new line

      // Testing the performMonthlyMaintenance method
      System.out.println("--- Check monthly maintenance details ---");
      System.out.println("==========================================");
      System.out.println();

      
      savAcc1.performMonthlyMaintenance();

      System.out.println();

      curAcc1.performMonthlyMaintenance();

      System.out.println(); // Print a new line

      // Test the transfer method
      System.out.printf("How much do you want to transfer to account %s: ", curAcc1.getAccountID());
      int amountToTransfer = input.nextInt();

      System.out.println(); // Print a new line

      // make a transfer
      savAcc1.transfer(true, curAcc1, amountToTransfer);

      testSavingsAccountGetters(savAcc1);
      System.out.println();
      testCurrentAccountGetters(curAcc1);

      System.out.println(); // Print a new line

      System.out.printf("How much do you want to withdraw from account %s: ", curAcc1.getAccountID());
      int amountToWithdraw = input.nextInt();

      System.out.println(); // Print a new line

      // make a withdrawal
      savAcc1.transfer(false, curAcc1, amountToWithdraw);

      testSavingsAccountGetters(savAcc1);
      System.out.println();
      testCurrentAccountGetters(curAcc1);

      System.out.println(); // Print a new line
      System.out.println("Thank you for using our application!");

    }

    


    System.out.println(); // Print a new line

  }

  // General ethods for tesing various methods
  public static void testSavingsAccountGetters(BankAccount account) {

    System.out.println("For Savings Account_1");
    System.out.println("---------------------");

    // Testing Various methods(getters) of BankAccount(savAcc)
    System.out.printf("Account Balance: GH¢ %.2f %n", account.getBalance());
    System.out.printf("Account Type: %s %n", account.getAccountType());
    System.out.printf("Account ID: %s %n", account.getAccountID());
    System.out.printf("Account Minimum Balance: GH¢ %.2f %n", account.getMinBalance());

  }

  public static void testCurrentAccountGetters(BankAccount account) {

    System.out.println("For Current Account_1");
    System.out.println("---------------------");
    
    // Testing Various methods(getters) of BankAccount(curAcc)
    System.out.printf("Account Balance: GH¢ %.2f %n", account.getBalance());
    System.out.printf("Account Type: %s %n", account.getAccountType());
    System.out.printf("Account ID: %s %n", account.getAccountID());
    System.out.printf("Account Minimum Balance: GH¢ %.2f %n", account.getMinBalance());

  }

}
