package com.serach;

public class Search2DArray {
	public static void main(String[] args) {
		int [][]arr= {
				{44,88,52,96,65},
				{45,36,12,85,96},
				{89,56,26,123,48}
		};
		int target=56;
		
		for(int row=0;row<arr.length;row++)
		{
			for(int col=0;col<arr[row].length;col++)
			{
				System.out.print(arr[row][col]+" ");
			}
			System.out.println();
		}
		System.out.println();
		System.out.println(search(arr,target));
	}
//	
	static String search(int[][]arr ,int target) {
		for(int row=0;row<arr.length;row++)
		{
			for(int col=0;col<arr[row].length;col++)
			{
				if(target==arr[row][col])
				{
					return "Row Index : "+row+" Col Index:"+col;
				}
			}
		}
		return null;
	}
}
