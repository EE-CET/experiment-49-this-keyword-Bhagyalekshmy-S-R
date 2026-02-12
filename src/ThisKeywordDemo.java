import java.util.Scanner;

class ThisDemo {

    int value; // instance variable

    // Method using 'this' keyword
    void setValue(int value) {
        this.value = value; // distinguish instance variable from parameter
    }

    void display() {
        System.out.println("Value: " + value);
    }
}

public class ThisKeywordDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int val = sc.nextInt();

        ThisDemo obj = new ThisDemo();
        obj.setValue(val);
        obj.display();

        sc.close();
    }
}

