

class ASSIGNMENT1 {
    private int accountNumber;
    private String holderName;
    private double balance;

    public ASSIGNMENT1(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;

    }
    public void displayBalance() { 
        System.out.println("Balance: " + balance);
        System.out.println("AccountNumber: " + accountNumber);
        System.out.println("holderName: " + holderName);
    
    
    }

    public void deposit(double amount) {
        System.out.println("enter the amount:");
        // Scanner scanner = new Scanner(System.in);
        // double amount = scanner.nextDouble(); 
        if (amount > 0 ){
            balance += amount;
            System.out.println("Deposited:" + amount);
        } else {
            System.out.println("invalid amount!!!!!!!!");

        }
         
    }
    
    public void withdraw(double amount) { 
        if (amount <= balance)
         {
        balance -= amount; System.out.println("Withdrawn: " + amount);
        } else {
           System.out.println("Garibii layoo hai!!!!!");
        
        }
    }
    
      public static void main(String[] args){
    
         ASSIGNMENT1 acc = new ASSIGNMENT1(2344284, "SUMANTHARU", 1000);
         acc.deposit(10000);
         acc.withdraw(4000);
         acc.displayBalance();
      }
        
    } 



