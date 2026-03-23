import java.util.*;
class distance
{
	int feet,inches;
	distance(int feet,int inches)
	{
		this.feet=feet;
		this.inches=inches;
	}
	void Sum(distance d1,distance d2)
	{
		if(d1.inches<12&&d2.inches<12)
			{
				inches=d1.inches+d2.inches;
				feet=d1.feet+d2.feet+(inches/12);
				inches=inches%12;
				System.out.println("total distance is:\nfeet:"+feet+"\t inches:"+inches);
			}
			else 
			System.out.println("inches should be less than 12!!");	
	}
}
class data
{
	public static void main(String args[])
	{
		int feet1,feet2,inches1,inches2;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter distance1");
		System.out.println("enter feet1");
		feet1=sc.nextInt();
		System.out.println("enter inches1");
		inches1=sc.nextI                                                                                                                                                                    nt();
		System.out.println("enter feet2");
		feet2=sc.nextInt();
		System.out.println("enter inches2");
		inches2=sc.nextInt();
		distance d1=new distance(feet1,inches1);
		distance d2=new distance(feet2,inches2);
		d2.Sum(d1,d2);
		sc.close();
	}
}