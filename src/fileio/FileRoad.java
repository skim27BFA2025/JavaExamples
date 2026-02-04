package fileio;
import java.io.*;
import java.util.Scanner;

public class FileRoad {

    public static void main (String[] args){

    String fileName ="src/fileio/names.txt"    ;
    File cFile = new File(fileName);

    System.out.println(cFile.getName());

    System.out.println(cFile.getAbsolutePath());

    Scanner obj = null;
    try {
         obj = new Scanner(cFile);
        }
    catch(FileNotFoundException ex)// what to do when there is an error
    {
        System.out.println("!!! Could not open " +fileName);
    }
    //System.out.println(obj.nextLine());
    //System.out.println(obj.nextLine());
    //System.out.println(obj.hasNext());
    Syetem.out.println(obj.nextInt());
    System.out.pritnln(obj.nextInt());

    int total =0;
    int num;
    while(objct.hasNext())
    {
        total+=obj.nextInt();
        num++;
    }
    if (num>0)
    {
        System.out.println((double)total/num);
    }+



    while(obj.hasNext())
    {
        System.out.println(obj.nextLine());
    }

    obj.close();

    String fileName2="src/fileio/names2.txt";
    File nFile=new File(FileName2);
    System.out.println(cFile.getName());
    System.out.println(cFile.getAbsolutePath());
    Scanner obj = null;
    try {
         obj = new Scanner(nFile);
         }
    catch(FileNotFoundException ex)// what to do when there is an error
    {
        System.out.println("!!! Could not open " +fileName2);
    }

    }

}
