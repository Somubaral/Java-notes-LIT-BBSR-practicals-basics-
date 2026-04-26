class Table{
    public void printCountTable(int num) throws Exception {
        for(int i=0;i<=10;i++){
            System.out.println(num*i);
            Thread.sleep(100);
        }
    }
}
class Chitta implements Runnable{
    Table t;
    Chhitta (Table t){this.t;
    new Thread(this).start();.}
}