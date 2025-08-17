
import com.sun.jdi.Value;
import java.util.Iterator;
import java.util.Vector;
import java.util.*;
;k7
public class vector {
    public static void main(String[] args){
        int n = 6;
        Vector<Integer> vector = new Vector<>(n);

        // add method use to add the velue to vector
        for(int i = 0; i < n; i++){
            vector.add(i + 1);
        }

        // addElement method use to add the value to the end of vector
        vector.addElement(6);

        // use remove to delete specific index
        vector.remove(0);

        // print the result
        for(int i = 0; i < vector.size(); i++)
        {
            System.out.println(vector.get(i));
        }

        // size
        System.out.println("Size of vector" + vector.size());

        // print the first element
        System.out.println("The First Element : " + vector.firstElement());

        // print the last element
        System.out.println("The last element : " + vector.lastElement());

        // using set to repalce the index with the specified value
        vector.set(2, 10);
        System.out.println("Initailize new value : " + vector.get(2));


        // use iterator to pass the value from 
        Iterator iterator = vector.iterator();

        while(iterator.hashNext()){
            System.out.println(iterator.next());
        }
    }  
}
