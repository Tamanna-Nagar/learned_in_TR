package Collection;

import java.util.*;

public class IteratorClass {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(5);
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);

        HashMap map = new HashMap();
        Queue<Integer> queue = new java.util.LinkedList<>();
        Comparator<Integer> comparator = new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2.compareTo(o1) - o1;
            }
        };

        Collections.sort(list, comparator);

        Iterator<Integer> iterator = list.iterator();
        System.out.println("Iterator");
        while(iterator.hasNext())
        {
            int val = iterator.next();
            System.out.println(val);
            if (val == 2)
            {
                iterator.remove();
            }
        }

        System.out.println("For each loop");
        for(int i : list){
            System.out.println(i);
        }

        System.out.println("For each loop using lambda");
        list.forEach(val -> System.out.println(val));
    }
}


// hash - equal method
//

// Iterator : It is an interface which is implemented by Collection interface. It is an interface which is used to iterate over the elements of a collection. It is used to traverse a collection object elements one by one.
// Methods of Iterator interface:
// 1. hasNext() : It is used to check if there is any element present in the collection.
// 2. next() : It is used to get the next element from the collection.
// 3. remove() : It is used to remove the last element returned by the iterator.
// 4. forEachRemaining() : It is used to perform the given action for each remaining element until all elements have been processed or the action throws an exception.
// 5. removeIf() : It is used to remove all the elements from the collection that satisfy the given predicate.
// 6. forEach() : It is used to perform the given action for each element of the Iterable until all elements have been processed or the action throws an exception.


// Collection: It is an interface which is used to represent a group of objects as a single entity. It is a root interface of the Collection framework. It is used to store, retrieve, manipulate, and communicate to the group of objects.
// Methods of Collection interface:
// 1. add() : It is used to add an element to the collection.
// 2. addAll() : It is used to add all the elements of a collection to the collection.
// 3. remove() : It is used to remove an element from the collection. It returns true if the element is removed successfully. Otherwise, it returns false. It throws an exception if the element is not present in the collection. It throws an exception if the collection is read-only.
// It will remove first element if there are multiple elements with same value.
// 4. removeAll() : It is used to remove all the elements of a collection from the collection.
// 5. removeIf() : It is used to remove all the elements from the collection that satisfy the given predicate.
// 6. retainAll() : It is used to retain all the elements of a collection that are present in the specified collection.
// 7. clear() : It is used to remove all the elements from the collection.
// 8. contains() : It is used to check if an element is present in the collection.
// 9. containsAll() : It is used to check if all the elements of a collection are present in the collection.
// 10. isEmpty() : It is used to check if the collection is empty.
// 11. size() : It is used to get the number of elements in the collection.
// 12. toArray() : It is used to convert the collection into an array.
// 13. iterator() : It is used to return an iterator over the elements of the collection.
// 14. forEach() : It is used to perform the given action for each element of the Iterable until all elements have been processed or the action throws an exception.
// 15. spliterator() : It is used to create a late-binding and fail-fast Spliterator over the elements of the collection.
// 16. stream() : It is used to return a sequential Stream with the collection as its source.
// 17. parallelStream() : It is used to return a possibly parallel Stream with the collection as its source.
// 18. equals() : It is used to compare the specified object with the collection.
// 19. hashCode() : It is used to return the hash code value of the collection.
// 20. toString() : It is used to return the string representation of the collection.
// 21. spliterator() : It is used to create a late-binding and fail-fast Spliterator over the elements of the collection.

// Collections: It is a utility class in Java which is used to perform various operations on collections. It is a class that consists of only static methods which are used to operate on objects of type Collection. It is used to sort, search, shuffle, reverse, and synchronize the collection.
// Which contains all the static methods.
// It's an add on to Collection interface.


// Queue: It is an interface which is used to represent a collection of objects prior to processing. It is used to store the elements in the FIFO (First In First Out) order. It is an ordered list of objects with its use limited to insert elements at the end of the list and deleting elements from the start of the list.
// Priority Queue: It is an unbounded queue based on a priority heap. The elements of the priority queue are ordered according to their natural ordering(increasing order), or by a Comparator provided at the time of the priority queue construction time(decreasing order).
// Methods of Queue interface:
// 1. add() : It is used to insert the specified element into the queue.
// 2. offer() : It is used to insert the specified element into the queue.
// 3. remove() : It is used to remove the head of the queue.
// 4. poll() : It is used to remove the head of the queue.
// 5. element() : It is used to retrieve the head of the queue.
// 6. peek() : It is used to retrieve the head of the queue.
// 7. clear() : It is used to remove all the elements from the queue.
// min heap :  root is minimum element. 1 2 3 4 5. When you don't provide value in constructor then it will take as min heap.
// max heap: root is maximum element. 5 4 3 2 1. To make it max heap you need to provide comparator in constructor.




