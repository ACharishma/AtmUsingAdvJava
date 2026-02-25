package proatm;
import java.util.*;
public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
                  int atmnumber=12345;
                  int atmpin=123;
                  Scanner sc= new Scanner(System.in);
                  System.out.println("welcome to Atm Machine");
                  System.out.print("enter Atm Number :");
                  int atmNumber=sc.nextInt();
                  System.out.print("enter Atm Pin :");
                  int atmPin=sc.nextInt();
                  AtmOperationInterface op=new AtmOperationImpl(); 
                  if((atmnumber==atmNumber) && (atmpin==atmPin)) {
                	 while(true) {
                		 System.out.println("\n--- ATM Menu ---");
                         System.out.println("1) Check balance");
                         System.out.println("2) Withdraw");
                         System.out.println("3) Deposit");
                         System.out.println("4) Transaction history");
                         System.out.println("5) Change PIN");
                         System.out.println("6) Exit");
                         System.out.print("Enter the choice");
                         int ch=sc.nextInt();
                         switch (ch) {
                         case 1:
                             op.viewBalance();
                             break;
                         case 2:System.out.println("Enter Amount to withdraw");
                         double withdrawAmount=sc.nextDouble();
                        int val= op.withdrawAmount(withdrawAmount);
                        while(val==0) {
                        	System.out.println("Enter Amount to withdraw");
                            withdrawAmount=sc.nextDouble();
                           val=op.withdrawAmount( withdrawAmount);
                        	
                        }
                         break;
                         case 3:
                            System.out.println("Enter Amount to deposit");
                            double depositAmount=sc.nextDouble();
                            op.depositAmount(depositAmount);
                            
                             break;
                         case 4:op.ViewMiniStatement();
                        	 break;
                         case 5:
                        	 System.out.println("please enter the current Pin");
                 		     int CurPin=sc.nextInt();
                 		     if(CurPin==atmPin) {
                 		    	 System.out.println("Enter the new Pin");
                 		    	 int newPin=sc.nextInt();
                 		    	 atmPin=newPin;
                 		    	 System.out.println("new pin successfully set");
                 		     }
                 		     else {
                 		    	 System.out.println("please enter the correct current pin to change");
                 		     }
                        	
                        	 break;
                         case 6:
                        	 System.out.println("collect your atm card \nThank You for using Atm Machine");
                        	 System.exit(0);
                    
                        	 break;
                         default:System.out.println("Please Enter correct choice");
                         
                	 }
                  }
                  }
                  else {
                	  System.out.println("Incorrect Atm or Pin");
                	  System.exit(0);
                  }
                  
                  
                  
                  
	}

}
