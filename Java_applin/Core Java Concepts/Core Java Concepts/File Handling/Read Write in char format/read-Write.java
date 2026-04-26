import java.io.*;
class ReadWriteCharFormat{
    public static void main(String[] args) throws Exception
     {
        FileInputStream fis=new FileInputStream("chandra.txt");
        FileOutputStream fos=new FileOutputStream("Asutosh.txt");
        int ch ;
        while ((ch=fis.read())!=-1) {
            Thread.sleep(1000);
            System.out.print((char)ch);
            fos.write(ch);
        }

        fis.close();
        fos.close();

    }
}
