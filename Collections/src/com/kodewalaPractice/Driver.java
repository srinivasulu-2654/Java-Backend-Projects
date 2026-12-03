package com.kodewalaPractice;

import java.util.ArrayList;

public class Driver {
	
	public static void main(String[] args) {
		
		ArrayList<SBIUser> list = new ArrayList<SBIUser>();
		
		SBIUser u1 = new SBIUser("sreenu", "Gandipark", "SBIN000067", 444);
		SBIUser u2 = new SBIUser("sreenu", "Gandipark", "SBIN000067", 424234);
		SBIUser u3 = new SBIUser("sreenu", "Gandipark", "SBIN000067", 443);
		SBIUser u4 = new SBIUser("sreenu", "Gandipark", "SBIN000067", 42332);
		SBIUser u5 = new SBIUser("sreenu", "Gandipark", "SBIN000067", 10000);
		
		list.add(u1);
		list.add(u2);
		list.add(u3);
		list.add(u4);
		list.add(u5);
		
		for(int i=0;i<list.size();i++)
		{
			SBIUser user = list.get(i);
			
			if(user.getBalance() > 1000) {
				System.out.println(user.getName() + " has this much balance: " + user.getBalance());
			}
		}
	}
}
