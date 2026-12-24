# Problem Name
Bank Account With Exception
## Problem Information

- Platform : Internship
- Difficulty : Easy
- Topic : OOP , Exception Handling and ArrayList
- Problem Link : N/A
- Date Solved : 23rd December 2026

## Problem Statement
Model a bank account that refuses an overdraft instead of allowing a negative balance.

- Deposit, withdraw and balance
- A custom exception for insufficient funds
- A transaction list you can print



### Example 1

## Input:
- Initial Balance : 2000
- Deposit : 4000 
- First Withdrawal : 5000
- Second Withdrawal : 4000

## Output:
4000.00 Deposited Successfully!
5000.00 Withdrawn Successfully
Insufficient Balance!
Available Balance : 1000.00
Transaction History :
Deposited : 2000.0
Deposited : 4000.0
Withdrawn : 5000.0

## Explanation:
  The account starts with a balance of 2000.
  After depositing 4000, the balance becomes 6000. A successful withdrawal of 5000 reduces the balance to 1000.
  The second withdrawal of 4000 throws an InsufficientFundsException because the available balance is insufficient.

## Constraints

- The account must not allow overdrafts.
- Deposit and withdrawal amounts should be positive.
- The initial balance should be non-negative.
- Failed withdrawals must not change the balance.

## Approach

- Use a Bank_Account class to manage banking operations.
- Use a constructor to initialize the account balance.
- Use an ArrayList to store transaction history.
- Use a custom InsufficientFundsException to handle insufficient balance.
- Use try-catch in the Driver class to handle exceptions.
- Use an enhanced for-loop to display transaction history.

## Algorithm

1. Create a bank account with an initial balance.
2. Deposit money and update the balance.
3. Record the deposit in the transaction list.
4. Check whether the withdrawal amount is within the available balance.
5. If sufficient funds are available, deduct the amount and record the transaction.
6. Otherwise, throw InsufficientFundsException.
7. Handle the exception using try-catch.
8. Display the available balance.
9. Print the transaction history. 

## Java Solution

- [View Java Implementation](Driver.java)
- [View Java Implementation](Bank_Account.java)

## Complexity Analysis

- **Time Complexity:O(n)**
- **Space Complexity:O(n)**

### Explanation

- Time: Printing transaction history requires traversing all n stored transaction records.
- Space:  The ArrayList stores n transaction records.

## Edge Cases

| Input                      | Expected Output       | Reason               |
|----------------------------|-----------------------|----------------------|
| Withdraw more than balance | Insufficient Balance! | Prevents overdraft   |
| Withdraw equal to balance  | Balance becomes 0     | Sufficient funds     |
| Withdraw from zero balance | Insufficient Balance! | No available funds   |
| Multiple deposits          | Updated balance       | Adds each deposit    |
| Failed withdrawal          | Balance unchanged     | Transaction rejected |



