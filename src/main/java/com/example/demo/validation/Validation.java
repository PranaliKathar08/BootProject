package com.example.demo.validation;

import com.example.demo.exception.InvalidIdException;
import com.example.demo.exception.InvalidMobException;
import com.example.demo.exception.InvalidModDateException;
import com.example.demo.exception.InvalidRegDateException;

public class Validation {
	
	public static boolean validmobno(String mobno)throws InvalidMobException
	{
		if(mobno.length()==10)
		{
			return true;
		}
		else
		{
			throw new InvalidMobException("mobile no is not valid");
		}
	}
	
	public static boolean validregdate(int regdate)throws InvalidRegDateException
	{
		if(regdate>=1 && regdate<=31)
		{
			return true;
		}
		else
		{
			throw new InvalidRegDateException(" Registration Date is not valid");
		}
	}
	
	public static boolean validModdate(int moddate)throws InvalidModDateException
	{
		if(moddate>=1 && moddate<=31)
		{
			return true;
		}
		else
		{
			throw new InvalidModDateException(" Modified Date is not valid");
		}
	}
	
	public static boolean validId(int id)throws InvalidIdException
	{
		if(id<=0)
		{
			throw new InvalidIdException("Id always be positive");
		}
		else {
			return true;
		}
	}
}
