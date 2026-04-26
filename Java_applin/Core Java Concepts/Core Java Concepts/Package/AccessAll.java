package jspur;

import ctc.*;
import bbsr.*;

public class AccessAll {
    public static void main(String[] args) {
        System.out.println("---------------CTC PACKAGE-----------------");
        System.out.println("------With Respect to Sbc class------");
        Sbc obj1 = new Sbc();
        obj1.show();
        System.out.println("------With Respect to Ssc class------");
        Ssc obj2 = new Ssc();
        obj2.show();
        System.out.println("------With Respect to Sic class------");
        Sic obj3 = new Sic();
        obj3.show();
        System.out.println();

        System.out.println("---------------BBSR PACKAGE-----------------");
        System.out.println();
        System.out.println("------With Respect to Osc class------");
        Osc obj4 = new Osc();
        obj4.show();
        System.out.println("------With Respect to Oic class------");
        Oic obj5 = new Oic();
        obj5.show();

    }

}
