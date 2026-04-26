import java.io.*;

class Test {
    public static void main(String[] args) throws Exception {
        File f1 = new File("Kanha.txt");
        System.out.println(f1.createNewFile());
        System.out.println(f1.length());
        System.out.println(f1.getName());// Kanha.txt
        System.out.println(f1.getAbsolutePath());// D:\LIT\File Handling\Kanha.txt
        System.out.println(f1.lastModified());// 1717752822392
        System.out.println(new java.util.Date(f1.lastModified()));// Fri Jun 07 15:03:42 IST 2024
        System.out.println(new java.sql.Date(f1.lastModified()));// 2024-06-07
        System.out.println(f1.isFile());// true
        System.out.println(f1.isDirectory());// false
        System.out.println(f1.canWrite());// true
        System.out.println(f1.canRead());// true
        System.out.println(f1.canExecute());// true
        System.out.println(f1.isHidden());// false
        
        
        f1.setWritable(false);// This line can make your file "READ-ONLY"
        System.out.println(f1.canWrite());//false
        f1.setWritable(true);// This line can make your file  writable
        System.out.println(f1.canWrite());//true

        System.out.println(f1.renameTo(new File("Asutosh.txt")));//changed file name to "Asutosh.txt" from "Kanha.txt"

        
    }
}