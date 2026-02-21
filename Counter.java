import java.util.Scanner;

class Counter {
    int value = 3;
    void increment(){
        value +=1;
    }
    void decrement(){
        value -=1;
    }
    
    public static void main(String[] args) {
        Counter v1=new Counter();
        v1.increment();
        System.out.println("After increment: " + v1.value);
        
        Counter v2=new Counter();
        v2.decrement();
        System.out.println("After decrement: " + v2.value);
    }
}
