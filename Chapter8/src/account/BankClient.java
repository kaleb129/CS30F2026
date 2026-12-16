package account;

import java.text.NumberFormat;

public class BankClient 
{
    public static void main(String[] args) 
    {
        NumberFormat money = NumberFormat.getCurrencyInstance();

        // Test PersonalAcct
        System.out.println("--- Testing Personal Account ---");
        PersonalAcct pAcct = new PersonalAcct(150.00, "Jane", "Doe", "123 Maple St", "Calgary", "AB", "T2P 1J9");
        System.out.println(pAcct);
        
        System.out.println("\nWithdrawing $30.00 (remains above $100)...");
        pAcct.withdrawal(30.00);
        System.out.println("Balance: " + money.format(pAcct.getBalance()));

        System.out.println("\nWithdrawing $40.00 (drops below $100, triggers $2.00 fee)...");
        pAcct.withdrawal(40.00);
        System.out.println("Balance: " + money.format(pAcct.getBalance()));

        // Test BusinessAcct
        System.out.println("\n--- Testing Business Account ---");
        BusinessAcct bAcct = new BusinessAcct(600.00, "John", "Smith", "456 Oak Ave", "Edmonton", "AB", "T5J 2N3");
        System.out.println(bAcct);

        System.out.println("\nDepositing $100.00...");
        bAcct.deposit(100.00);
        System.out.println("Balance: " + money.format(bAcct.getBalance()));

        System.out.println("\nWithdrawing $250.00 (drops below $500, triggers $10.00 fee)...");
        bAcct.withdrawal(250.00);
        System.out.println("Balance: " + money.format(bAcct.getBalance()));
    }
}
/*--- Testing Personal Account ---
Jane Doe
123 Maple St
Calgary, AB  T2P 1J9
Current balance is $150.00

Withdrawing $30.00 (remains above $100)...
Balance: $120.00

Withdrawing $40.00 (drops below $100, triggers $2.00 fee)...
Balance is below $100.00, A $2.00 fee has been charged to your account.
Balance: $78.00

--- Testing Business Account ---
John Smith
456 Oak Ave
Edmonton, AB  T5J 2N3
Current balance is $600.00

Depositing $100.00...
Balance: $700.00

Withdrawing $250.00 (drops below $500, triggers $10.00 fee)...
Balance below $500.00. A $10.00 fee has been charged.
Balance: $440.00
*/
