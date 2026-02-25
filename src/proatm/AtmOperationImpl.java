package proatm;
import java.util.*;
public class AtmOperationImpl implements AtmOperationInterface{
      ATM atm=new ATM();
      Map<Double,String> ministmt=new HashMap<>();
      
	@Override
	public void viewBalance() {
		System.out.println("AvaliableBalance is :"+atm.getBalance());
		// TODO Auto-generated method stub
		
	}

	@Override
	public int withdrawAmount(double withdrawAmount) {
		// TODO Auto-generated method stub
		if(withdrawAmount%500==0) {
		if(atm.getBalance()>=withdrawAmount) {
			ministmt.put(withdrawAmount, "Amount Withdrawn");
	System.out.println("collect the cash"+withdrawAmount);
		atm.setBalance(atm.getBalance()-withdrawAmount);
		viewBalance();
		return 1;
	}

		else {
			System.out.println("Insufficient Balance");
			return 1;
		}
	
	}
		else
		{ System.out.println("Please enter the amount in multiple of 500");
		  return 0;
		}
		
		
		}
		
	@Override
	public void depositAmount(double depositAmount) {
		ministmt.put(depositAmount, "Amount Deposited");
		System.out.println(depositAmount+" Deposited Successfully");
		atm.setBalance(atm.getBalance()+depositAmount);
		viewBalance();
		
	}

	@Override
	public void ViewMiniStatement() {
		// TODO Auto-generated method stub
		for(Map.Entry<Double,String>m:ministmt.entrySet()) {
			System.out.println(m.getKey()+""+m.getValue());
	}
		
	}
	

}
