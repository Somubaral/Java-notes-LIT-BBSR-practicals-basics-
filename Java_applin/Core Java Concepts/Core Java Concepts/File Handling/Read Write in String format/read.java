import java.io.*;
class ReadWriteStringFormat{
    public static void main(String[] args) throws Exception {
        BufferedReader br =new BufferedReader(new FileReader("kanha.txt"));

        BufferedWriter bw = new BufferedWriter(new FileWriter("asutosh.txt"));

        String text;
        while((text=br.readLine())!=null){
        System.out.println(text);
        bw.write(text);
        }
        br.close();
        bw.close();
    }
}