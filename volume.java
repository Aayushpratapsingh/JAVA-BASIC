public class volume{ 
    
//defaut
public int length;
public int width;
public int height;

public volume()
{
this.length = 0;
this.width = 0;
this.height = 0;
}
public volume(int length, int width, int height)
{
this.length = length;
this.width = width;
this.height = height;
}

public void volume()
{
int result = length * width * height;
System.out.println("result:"+ result);
}
public static void main(String[] args)
{
volume cud = new volume(2,4,5);
volume newcud = new volume();
newcud.length = 2;
newcud.width = 4;
newcud.height = 5;


cud.volume();


}
}