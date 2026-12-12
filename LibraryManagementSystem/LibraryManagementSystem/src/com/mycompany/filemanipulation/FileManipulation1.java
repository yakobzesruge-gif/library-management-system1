/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.filemanipulation;
/**
 *
 * @author hope
 */
// file is content written on am memory
// why
// 1. volatile memory i.e., variable, array, object, String, Enum, Collection
//2. persitent storage LS SS
// 3. Real app dev't
// Stream -- sequential data
// Stream objects in java.io
// System.in
// System.out
// System.err
import java.io.*;// universal import
public class FileManipulation1 {

   
    // gateway of the JVM
    public static void main(String[] args) throws IOException{
        System.out.println("enter your letter: ");
        // Scanner sc=  new Scanner(System.in);
        // java has built in method to work with files
        // e.g., read() (InputStream)
       int myletter= System.in.read();
       // the below code prints the refrence of myletter
       // type casst ofr conversion
       System.out.println("my leotter is: "+(char)myletter);
       // System.err
       if(myletter =='z'){
       System.err.println("erro 'z' is not supported");
       }
       // Byte -- 8 bits  
       // Character  16 bits
       
       // Stream classes FileInputStream, FileOutputStream
       // read() is a method InputStream
       // write() is a method for OutputStream
       // bytes code using array volatile memory
       // array syntax: DT [] varaible= {};
       // Int age=26;
       // int age =28;
       //Byte[] nums ={65, 66, 67, 72};  
       byte[] nums ={65, 66, 67, 72};  
       // to work with Byte , we need to create
        //InputStream fin= new InputStream(numnumss);
       InputStream fin= new ByteArrayInputStream(nums);
       // -1 --> End of Line (EOL) !=-1
       // .read()
       int c;
       // public String DispName(String name="Abebe"){} // rest param, default
       // fin.DispName(); // Abebe
       while((c = fin.read())!=-1){
       // while(num<5)
     System.out.print("  "+c);
    }
     
    }
}