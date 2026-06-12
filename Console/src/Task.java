import java.util.*;
import java.io.*;
class taskWriter
{
    public static void main(String[] args)throws IOException // Why do i have to write a main named function to execute a program in vs code? 
    {
        Scanner obj=new Scanner(System.in);
        PrintWriter pw=new PrintWriter("Tasks.txt");
        String s="";
        char c;
        int i=1;

        do{
            
            System.out.print("Task: ");
            s=obj.nextLine();
            pw.println(i+") "+s);
            System.out.println("Would you like to add another task ? (Y/N)");
            c=obj.next().charAt(0);
        }while("Yy".indexOf(c)>-1);
        pw.close();
        obj.close();
    }
}