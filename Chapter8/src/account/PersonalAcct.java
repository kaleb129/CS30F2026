package account;

public class PersonalAcct extends Account 
{
    private static final double MIN_BALANCE = 100.00;
    private static final double FEE = 2.00;

    
    public PersonalAcct(double bal, String fName, String lName, String str, String city, String st, String zip) 
    {
        super(bal, fName, lName, str, city, st, zip);
    }

   
    public void withdrawal(double amt) 
    {
        double prevBalance = super.getBalance();
        super.withdrawal(amt);
        
        
        if (super.getBalance() < prevBalance && super.getBalance() < MIN_BALANCE) 
        {
            System.out.println("Balance is below $100.00, A $2.00 fee has been charged to your account.");
            super.withdrawal(FEE);
        }
    }
}

