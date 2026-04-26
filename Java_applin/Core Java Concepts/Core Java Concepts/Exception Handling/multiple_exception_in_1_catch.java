class Test{
   public static void main(String[] args) {
    System.out.println("Hello !!!");
    try{
        System.out.println((Integer.parseInt(args[0])/(Integer.parseInt(args[1]))));
    }
    catch(ArithmeticException | NumberFormatException | ArrayIndexOutOfBoundsException e){

    }
    System.out.println("Hi");
   }
}