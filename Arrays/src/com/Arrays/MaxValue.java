package com.Arrays;

import java.util.Arrays;

public class MaxValue {
	public static void main(String[] args) {
		int []arr= {1,3,4,88,32,231};
		
		
		System.out.println(max(arr));
	}
	public static int max(int[]arr) {
		int max=arr[0];
		
		for(int i=1;i<arr.length;i++)
		{
			if(max<arr[i])
			{
				max=arr[i];
			}
		}
		return max;
	}
}
