package com.serach;

public class MaxWelth {
public static void main(String[] args) {
	int[][] accounts = {{1,2,3},{3,2,1,1}};
	System.out.println(maximumWealth(accounts));
}

	public static int maximumWealth(int[][] accounts) {
		int max=0;
		for(int row=0;row<accounts.length;row++)		
		{
			int total=0;
			for(int col=0;col<accounts[row].length;col++)
			{
				total += accounts[row][col];
			}
			if(total>max)
			{
				max=total;
			}
		}
		return max;
	}
}
