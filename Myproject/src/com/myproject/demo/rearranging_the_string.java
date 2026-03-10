package com.myproject.demo;

public class rearranging_the_string {

	public static void main(String[] args) {
		String s = "Hello World";
        String u = "";
        String re = "";
        int n = s.length();
        for(int i=0;i<n;i++){
            if(Character.isUpperCase(s.charAt(i))){
               u = u + s.charAt(i);
            }
            else{
                re = re + s.charAt(i);
            }
        }
        System.out.println(re + u);
    }
	
}


