package com.serach;

public class SerachRange {
	public static void main(String[] args) {
		int[]arr= {1,55,16,8,66,89,83};
		int target=66;
		//find in index of [3,6]
		System.out.println(range(arr, target));
	}
	static int range(int[] arr, int target) {
		for(int i=3;i<7;i++)
		{
			if(target==arr[i])
			{
				return i;
			}
		}
		return -1;
	}
}
