import java.util.Random;
public class Ejercicios
{
    public static void main(String[]args)
    {
        Random rand=new Random();
        int[] dias=new int[30] {18,40,50,25,70};
        for(int i=0;i<dias.length;i++)
        {
            System.out.println("Dia "+(i+1)+": "+dias[i]+" ventas");
        }

    }
}