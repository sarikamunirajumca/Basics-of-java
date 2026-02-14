import java.util.LinkedList;

public class Geeks {

    public static void main(String[] args){
        LinkedList<String> l = new LinkedList<>();
        l.add("One");
        l.add("Two");
        l.add("Three");
        l.add("Four");
        l.add("Five");
        l.add("Six");
        System.out.println(l);
    }
}

// Linked list is faster to insert and delete the data
// Dynamic Size: LinkedList grows or shrinks dynamically at runtime.
// Maintains Insertion Order: Elements are stored in the order they are added.
// Allows Duplicates: Duplicate elements are allowed.
// Not Synchronized: By default, LinkedList is not thread-safe. To make Thread-safe use of Collections.synchronizedList().
// Efficient Insertion/Deletion: Adding or removing elements at the beginning or middle is faster compared to ArrayList.
