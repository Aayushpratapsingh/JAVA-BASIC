public class rectangle{

public int length;
public int breadth;

//DEFAULT CONSTRUCTOR 
public rectangle()
{
this.length = 0;
this.breadth = 0;
}

//Parameterized constructor 
public rectangle(int length, int breadth)
{
this.length = length;
this.breadth = breadth;
}

//method to calculate area
public void area()
{
int result = length * breadth;
System.out.println("result is :" + result);
}
public static void main(String[] args)
{
rectangle myrect = new rectangle(2,4);

rectangle newrect = new rectangle();
newrect.length = 2;
newrect.breadth = 4;

myrect.area();
}
}

