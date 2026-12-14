package account;

public class BusinessAcct extends Account 
{
    private static final double MIN_BALANCE = 500.00;
    private static final double FEE = 10.00;

   
    public BusinessAcct(double bal, String fName, String lName, String str, String city, String st, String zip) 
    {
        super(bal, fName, lName, str, city, st, zip);
    }

   
    public void withdrawal(double amt) 
    {
        double prevBalance = super.getBalance();
        super.withdrawal(amt);
        
    
        if (super.getBalance() < prevBalance && super.getBalance() < MIN_BALANCE) 
        {
            System.out.println("Balance below $500.00. A $10.00 fee has been charged.");
            super.withdrawal(FEE);
        }
    }
}

