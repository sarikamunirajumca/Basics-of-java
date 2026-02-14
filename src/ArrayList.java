import java.util.ArrayList;

class Main {
    public static void main (String[] args) {
        ArrayList<Integer> a = new ArrayList<Integer>();
        a.add(1);
        a.add(2);
        a.add(3);
        System.out.println(a);
    }
}

//Indexed Access: Elements can be accessed using their index, just like arrays.
//Allows Duplicates: Duplicate elements are allowed.
//Maintains Insertion Order: Elements are stored in the order they are inserted.
//Not Synchronized: ArrayList is not thread-safe. To make it thread-safe, you must wrap it manually using Collections.synchronizedList().
// Sort arr in Descending order= (arr,Collection.reverseOrder().
// Sort arr in ascending order = Arrays.sort(arr1).