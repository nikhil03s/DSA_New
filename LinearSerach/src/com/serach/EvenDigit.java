package com.serach;
//https://leetcode.com/problems/find-numbers-with-even-number-of-digits/
public class EvenDigit {
	public static void main(String[] args) {
		int []nums = {555,9901,482,1771};
		System.out.println(findNumbers(nums));
	}
	
	public static boolean hasEvenDigit(int num)
	{
		int cout=0;
		while(num>0)
		{
			num=num/10;
			cout++;
		}
		return cout%2==0;
	}
	static int findNumbers(int []nums) {
		int out=0;
		for(int num:nums)
		{
			if(hasEvenDigit(num))
				out++;
		}
		return out;
	}
	
	
	
	
//	static int findNumbers(int []nums) {
//		int even=0;
//		for(Integer n:nums)
//		{
//			int count=0;
//			while(n>0)
//			{
//				n=n/10;
//				count++;
//			}
//			if(count%2==0)
//			{
//				even++;
//			}
//		}
//		return even;
//	}

}
