// Author: Joshua Adjei
// Project: BANK ACCOUNT SIMULATION APPLICATOIN
// Date: October 16, 2025

public class BankAccount {

  // Account type enumeration
  public enum AccountType {
      CURRENT, SAVINGS
  }

  // Contants
  private static final double CURRENT_ACCT_MIN_BALANCE = 80;
  private static final double SAVINGS_ACCT_MIN_BALANCE = 120;
  private static final double SAVINGS_ACCT_INTEREST_RATE = 0.05;
  private static final double CURRENT_ACCT_MAINTENANCE_FEE = 10;
  private static final int SAVINGS_WITHDRAWAL_LIMIT = 2;


  // Member variables
  private AccountType acctType;
  private String acctID;
  private double balance;
  private int numWithdrawals;
  private boolean inTheRed;
  private  double minBalance;
  private double interestRate;
  private double maintenanceFee;
  private int withdrawalLimit;

  // Constructor
  public BankAccount(AccountType type, String id) {
    this.acctType = type;
    this.acctID = id;
    this.balance = 0;
    this.numWithdrawals = 0;

    if (type == AccountType.CURRENT) {
      this.minBalance = CURRENT_ACCT_MIN_BALANCE;
      this.interestRate = 0;
      this.maintenanceFee = CURRENT_ACCT_MAINTENANCE_FEE;
      this.withdrawalLimit = -1;

    } else {
      this.minBalance = SAVINGS_ACCT_MIN_BALANCE;
      this.interestRate = SAVINGS_ACCT_INTEREST_RATE;
      this.maintenanceFee = 0;
      this.withdrawalLimit = SAVINGS_WITHDRAWAL_LIMIT;
    }

    this.inTheRed = this.balance < this.minBalance;

  } // end of first constructor

  // Opening account balance constructor
  public BankAccount(AccountType type, String id, double openingBalance) {
    this.acctType = type;
    this.acctID = id;
    this.balance = openingBalance;

    this.numWithdrawals = 0;

    if (type == AccountType.CURRENT) {
      this.minBalance = CURRENT_ACCT_MIN_BALANCE;
      this.interestRate = 0;
      this.maintenanceFee = CURRENT_ACCT_MAINTENANCE_FEE;
      this.withdrawalLimit = -1;

    } else {
      this.minBalance = SAVINGS_ACCT_MIN_BALANCE;
      this.interestRate = SAVINGS_ACCT_INTEREST_RATE;
      this.maintenanceFee = 0;
      this.withdrawalLimit = SAVINGS_WITHDRAWAL_LIMIT;
    }

    this.inTheRed = this.balance < this.minBalance;

  } // end of second constructor

  // Accessor: getters
  public double getBalance() {    
    return balance;
  }
  public AccountType getAccountType() {    
    return acctType;
  }
  public String getAccountID() {    
    return acctID;
  }
  public double getMinBalance() {    
    return minBalance;
  }

  // Methods
  public boolean withdraw(double amount) {

    // Check if the number of withdrawals has been exceeded
    if(withdrawalLimit != -1 && numWithdrawals >= withdrawalLimit) {
      System.out.println("Sorry, could not perform withdrawal: Withdrawal limit reached!");
      return false;
    }
    
    // Check if account is "in the red"
    if(inTheRed) {
      System.out.println("Sorry, could not perform withdrawal: Account is in the red");
      return false;
    }

    // Check if there is enough balance
    if(balance - amount <= minBalance) {
      System.out.println("Sorry, could not perform withdrawal: Insufficient balance.");
      return false;
    }

    // Perform withdrawal now
    balance -= amount;
    numWithdrawals++;

    // Update status
    inTheRed = balance < minBalance;

    System.out.printf("Withdrawal of GH¢ %.2f successful. New Balance: ¢ %.2f %n", amount, balance);

    return true;

  }

  public void deposit(double amount) {
    balance += amount;
    inTheRed = balance < minBalance;
  }

  public void performMonthlyMaintenance() {
    
    // Check whether interest rate is greater that 0 to ensure it is the savings account.
    double monthlyEarnedInterest = 0;

    if(interestRate > 0) {
      monthlyEarnedInterest = balance * (interestRate / 12);
      balance += monthlyEarnedInterest;
    
    }

    balance -= maintenanceFee;
    inTheRed = balance < minBalance;

    numWithdrawals = 0;

    System.out.printf("Earned interest: GH¢ %.2f %n", monthlyEarnedInterest);
    System.out.printf("Maintenance fee: GH¢ %.2f %n", maintenanceFee);
    System.out.printf("Updated balance: GH¢ %.2f %n", balance);

    // Print warning message if account in the red
    if(inTheRed) {
      System.out.println("WARNING: This account is in the red!");
    }

  }

  public boolean transfer(boolean transferTo, BankAccount otherAccount, double amount) {
    // Send money from this account to the other account
    if(transferTo) {
      // Alert user of attempt of money transfer
      System.out.printf("You are about to transfer GH¢ %.2f to account %s %n", amount, otherAccount.acctID);

      if(this.withdraw(amount)) {
        otherAccount.deposit(amount);
        System.out.printf("Transfer of GH¢ %.2f to account %s is successful! New Balance: GH¢ %.2f %n%n", amount, otherAccount.acctID, this.balance);
        return true;

      } else {
        System.out.printf("Transfer of GH¢ %.2f to account %s failed! New Balance: GH¢ %.2f %n%n", amount, otherAccount.acctID, this.balance);
        return false;

      }

    } // Withdraw money from other account to this account
    else {
      // Alert user of attempt of money withdrawal
      System.out.printf("You are about to withdraw GH¢ %.2f from account %s %n", amount, otherAccount.acctID);

      if(otherAccount.withdraw(amount)) {
        this.deposit(amount);
        System.out.printf("Withdrawal of GH¢ %.2f from account %s successful! New Balance: GH¢ %.2f %n%n", amount, otherAccount.acctID, this.balance);
        return true;

      } else {
        System.out.printf("Withdrawal of GH¢ %.2f from account %s failed! New Balance: GH¢ %.2f %n%n", amount, otherAccount.acctID, this.balance);
        return false;
      }

    }

  }


} // end of BankAccount class
