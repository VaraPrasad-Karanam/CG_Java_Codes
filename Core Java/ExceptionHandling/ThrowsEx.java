package ExceptionHandling;

import java.io.FileReader;

import javax.management.RuntimeErrorException;

import java.io.FileReader;

public class ThrowsEx {

    static void demo() throws Exception {
        FileReader f = new FileReader("abc.txt");
        //throw new Exception("Custom Exception");
    }

    public static void main(String[] args) {
        try {
            demo();
        } catch (Exception e) {
            System.out.println(e.getLocalizedMessage());
            System.out.println("exception handled");
        }
    }
}
