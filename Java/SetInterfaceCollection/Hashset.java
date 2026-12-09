package Java.SetInterfaceCollection;

import java.util.HashSet;
import java.util.Set;
import java.util.Arrays;
public class Hashset {
    public static void main(String[] args) {
        // HashSet is a class that implements the Set interface. It is backed by a hash
        // table (actually a HashMap instance). It makes no guarantees as to the
        // iteration order of the set; in particular, it does not guarantee that the
        // order will remain constant over time. This class permits the null element.
        // This class offers constant time performance for the basic operations (add,
        // remove, contains and size), assuming the hash function disperses the elements
        // properly among the buckets.
        Set<Integer> st1 = new HashSet<>();
        Set<Integer> st2 = new HashSet<>();
        st1.add(10);
        st1.add(10); // duplicate element, will not be added
        st1.add(20);
        st1.add(30);
        st1.add(40);
        st1.add(50);
        st2.add(30);
        st2.add(40);
        st2.add(50);
        st2.add(60);
        System.out.println("HashSet: st1: " + st1);
        System.out.println("HashSet: st2: " + st2);
        // union of two sets
        st1.addAll(st2);
        System.out.println("Union: " + st1);
        // intersection of two sets
        st1.retainAll(st2);
        System.out.println("Intersection: " + st1);
        
        // isEmpty() method is used to check if this set contains no elements.
        System.out.println("Is st1 empty? " + st1.isEmpty());
        // size() method is used to return the number of elements in this set.
        System.out.println("Size of st1: " + st1.size());
        // contains() method is used to check if this set contains the specified
        // element.
        System.out.println("Does st1 contain 10? " + st1.contains(10));
        //  toArray() method is used to return an array containing all of the elements in
        // this set.
        Object[] arr = st1.toArray();
        System.out.println("Array: " + Arrays.toString(arr));
        // clear() method is used to remove all of the elements from this set.
        st1.clear();
        // difference of two sets
        st1.removeAll(st2);
        System.out.println("Difference: " + st1);
    }
}
