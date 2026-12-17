package com.tka.string_task_2;

public class Panagram {
   public boolean checkPanagram(String s) {
	   s = s.toLowerCase();
	   if(s.length()<26) {
		   return false;
	   }else {
		   for(char ch='a';ch<='z';ch++) {
			   if(s.indexOf(ch)<0) {
				   return false;
			   }
		   }
		   return true;
	   }
   }
}
