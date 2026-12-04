package com.serach;

public class LinerSerachEx {
	public static void main(String[] args) {
		int [] arr= {18,12,19,14,77,50};
		int finds=14;
		for(int i=0;i<arr.length;i++)
		{
			if(finds==arr[i]) {
				System.out.println("Found "+arr[i]+"At index"+i);
			}
		}
		
		for(Integer num:arr)
		{
			if(finds==num) {
				System.out.println("Found At index"+num);
			}
			
		}
		
	}
}
