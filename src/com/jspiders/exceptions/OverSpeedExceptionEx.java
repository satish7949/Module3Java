package com.jspiders.exceptions;

class OverSpeedException extends Exception{
	
}
class HighwayPatrol{
	static void checkSpeed(int speed) throws OverSpeedException
	{
		if(speed>80)
		{
			throw new OverSpeedException();
		}
	}
}
public class OverSpeedExceptionEx {
	public static void main(String[] args) {
		try {
			HighwayPatrol.checkSpeed(65);//-----------------no exception
			HighwayPatrol.checkSpeed(75);//-----------------no exception
			HighwayPatrol.checkSpeed(85);//-----------------exception due to over speed
		}
		catch(OverSpeedException e)
		{
			e.printStackTrace();
		}
	}
}
