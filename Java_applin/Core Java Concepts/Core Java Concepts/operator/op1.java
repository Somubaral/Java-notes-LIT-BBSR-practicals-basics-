class Test{
public static void main(String[] args){
String str = null;
String result = (str != null && str.length() > 0) ? str : "Default";
System.out.println(result);


}
}
