package com.multidimensional;

import java.util.Scanner;

public class MultiArray {
	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		int[][] multi=new int[3][3];
		
		for(int row=0;row<multi.length;row++)
		{
			for(int col=0;col<multi[row].length;col++)
			{
				System.out.println("Enter"+row+"of"+col+":");
				multi[row][col]=sc.nextInt();
			}
		}
		
		for(int i=0;i<multi.length;i++)
		{
			for(int j=0;j<multi[i].length;j++) {
				System.out.print(multi[i][j]);}
			System.out.println();
		}
		
	}
}
