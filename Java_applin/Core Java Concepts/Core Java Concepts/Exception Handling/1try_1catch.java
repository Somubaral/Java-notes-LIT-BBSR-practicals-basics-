class Test{
    public static void main(String[] args) {
        System.out.println("Welcome !!");
        try{System.out.println(args[0]);}
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("please , Enter any value at Command Line Input.");
        }
        System.out.println("End of the application !!");
    }
}