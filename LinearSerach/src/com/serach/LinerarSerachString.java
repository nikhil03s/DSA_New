package com.serach;

public class LinerarSerachString {
	public static void main(String[] args) {
		String name="Nikhil";
		char target= 'c';
		
		System.out.println(CharSearch(name, target));
		
	}
	static boolean CharSearch(String str, char target)
	{
		for( char ch:str.toCharArray())
		{
			if(ch==target)
				return true;
		}
		return false;
	}
}
