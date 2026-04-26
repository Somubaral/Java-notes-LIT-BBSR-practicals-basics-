class X {
};

class Y {
};

class Z {
};

class Pupil {
};

class Raja {
};

class Cuttack {
};

class Jspur {
};

class Post {
};

class Course {
};

class Java {
};

class Python {
};

class Oracle {
};

class Student {
    static Raja getName(X x, Y y, Z z, Pupil p) {
        System.out.println();
        System.out.println("-----------Raja() Class---------------");
        System.out.println("getName() method.....");
        System.out.println("{");
        System.out.println(" X-class Object is : " + x);
        System.out.println(" Y-class Object is : " + y);
        System.out.println(" Z-class Object is : " + z);
        System.out.println(" Pupil-class Object is : " + p);
        System.out.println("}");
        return new Raja();
    }
    
    Jspur getAddress(Cuttack ctc, Jspur js, Post p) {
        System.out.println();
        System.out.println("--------------Jspur() Class------------");
        System.out.println("getAddress() method.....");
        System.out.println("{");
        System.out.println(" Cuttack-class Object is : " + ctc);
        System.out.println(" Jspur-class Object is : " + js);
        System.out.println(" Post-class Object is : " + p);
        System.out.println("}");
        return new Jspur();
    }
    
    Course studentDetails(Java j, Python p, Oracle o) {
        System.out.println();
        System.out.println("------------Course() Class-----------");
        System.out.println("studentDetails() method.....");
        System.out.println("{");
        System.out.println(" Java-class Object is : " + j);
        System.out.println(" Python-class Object is : " + p);
        System.out.println(" Oracle-class Object is : " + o);
        System.out.println("}");
        return new Course();
    }
    
    Student setDetails(String name, int rollno, double mark) {
        System.out.println();
        System.out.println("-------------Student() Class------------");
        System.out.println("setDetails() method.....");
        System.out.println("{");
        System.out.println(" Student's Name is : " + name);
        System.out.println(" Student's Roll No. is : " + rollno);
        System.out.println(" Student's Mark is : " + mark);
        System.out.println("}");
        return this;
    }

    public static void main(String[] args) {

        //creating required objects of every  class
        X x=new X();
        Y y=new Y();
        Z z=new Z();
        Pupil p=new Pupil();
        Raja r=new Raja();
        Cuttack ctc=new Cuttack();
        Jspur js=new Jspur();
        Post po=new Post();
        Java j=new Java();
        Python py=new Python();
        Oracle o=new Oracle();
        Student st=new Student();
        Course cs=new Course();


        r=Student.getName(x,y,z,p);
        System.out.println("\nRaja Class Object : "+r+"\n");
        
        System.out.println("=================================================");
        
        js=st.getAddress(ctc, js, po);
        System.out.println("\nJspur Class Object : "+js+"\n");
        
        System.out.println("=================================================");
        
        cs=st.studentDetails(j, py, o);
        System.out.println("\nCourse Class Object : "+cs+"\n");
        
        System.out.println("=================================================");

        st=st.setDetails("Asutosh", 12,95.8);
        System.out.println("\nStudent Class Object : "+st+"\n");

    }

}