import java.util.Scanner;
public class Ejercicios
{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
		int bebes=0;
		int ninos=0;
		int adolescente=0;
		int adulto=0;
		int anciano=0;
		for(int i=1; i<20; i++)
		{
			System.out.print("Dame la edad: ");
			int edad=sc.nextInt();
			if (edad>=0 && edad<=2)
			{
				bebes++;
			}
			else if (edad>=3 && edad<=10)
			{
				ninos++;
			}
			else if (edad>=11 && edad<=17)
			{
				adolescente++;
			}
			else if (edad>=18 && edad<=59)
			{
				adulto++;
			}
			else if (edad>=60)
			{
				anciano++;
			}
			else
			{
				System.out.println("Edad Invalida");
			}
		}
		System.out.println("");
		System.out.println("hay "+bebes+" bebes");
		System.out.println("hay "+ninos+" ninos");
		System.out.println("hay "+adolescente+" adolescente");
		System.out.println("hay "+adulto+" adulto");
		System.out.println("hay "+anciano+" anciano");

    }
}