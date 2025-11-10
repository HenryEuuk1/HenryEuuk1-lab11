import org.junit.Test;
import static org.junit.Assert.assertEquals;
import java.util.*;
import java.io.*;
import java.net.*;
import java.time.*;

public class Lab11_Tests {
    /*
        Complete the test case below that checks to see that threads A and B have both contributed 100 entries respectively
        to the shared ArrayList when they have both finished running.
    */
    @Test
    public void test1() {
        ArrayList<String> newList = new ArrayList<String>();
        Lab11_Thread threadA = new Lab11_Thread("A1", 100);
        Lab11_Thread threadB = new Lab11_Thread("B1", 100);
        threadA.setData(newList);
        threadA.start();
        threadB.start();

        try {
            threadA.join();
            threadB.join();
        }catch (Exception e){
            e.printStackTrace();
        }
        ArrayList<String>data = threadA.getData();
        assertEquals(200, data.size());
        int counta = 0;
        int countb = 0;
        String a;
        for(int i = 0; i < data.size(); i++){
            a = data.get(i);
            if(a.startsWith("A1")){
                counta++;
            }else if(a.startsWith("B1")){
                countb++;
            }
        }
        assertEquals(100, counta);
        assertEquals(100,countb);

    }

    /*
        Complete the test case below that checks to see if the shared ArrayList has at least 10 entries after 500ms of system time
    */
    @Test
    public void test2() {
        ArrayList<String> newList = new ArrayList<String>();
        
        Lab11_Thread threadA = new Lab11_Thread("A2", 500);
        Lab11_Thread threadB = new Lab11_Thread("B2", 500);
        threadA.setData(newList);
        threadA.start();
        threadB.start();
        try {
            Thread.sleep(500); 
        } catch (Exception e){
            e.printStackTrace();
        }
        ArrayList<String> data = threadA.getData();
        int count = 0;
        for(int i = 0;i< data.size();i++){
            count++;
        }
        boolean iften = count >= 10;
        assertEquals(true,iften);
        try{
            threadA.join();
            threadB.join();
        } catch(Exception e){
            e.printStackTrace();
        }
    }

    /*
        Complete the test case below that checks to see if thread A finishes adding its 10 entries before thread B was allowed to 
        add anything to the shared ArrayList
    */
    @Test
    public void test3() {
        ArrayList<String> newList = new ArrayList<String>();
        Lab11_Thread threadA = new Lab11_Thread("A3", 10);
        Lab11_Thread threadB = new Lab11_Thread("B3", 10);
        threadA.setData(newList);
        threadA.start();
        try {
            threadA.join();
        } catch (Exception e){
            e.printStackTrace();
        }
        ArrayList<String>A = threadA.getData();
        assertEquals(10,A.size());
        int counta = 0;
        int countb = 0;
        String a;
        for(int i = 0; i< A.size();i++){
            a = A.get(i);
            if(a.startsWith("A3")) counta++;
            if(a.startsWith("B3")) countb++;

        }
        assertEquals(10, counta);
        assertEquals(0, countb);
        threadB.start();
        try{
            threadB.join();
        }catch (Exception e){
            e.printStackTrace();
        }
        A = threadA.getData();
        assertEquals(20, A.size());
    }
}
