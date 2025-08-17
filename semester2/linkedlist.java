import java.util.LinkedList;


class linkedlist{
   public static void main(String[] args) {

//        create the class of linkedlist
       LinkedList<Integer> ll = new LinkedList<>();

//         use to add the element to linkedlist
       ll.add(1);
       ll.add(2);
       ll.add(3);
       ll.add(4);

//        add the element the first or last index
       ll.addFirst(5);
       ll.addLast(6);
       System.out.println(ll);


//        to get the element form linkedlist first and last
       System.out.println(ll.getFirst());
       System.out.println(ll.getLast());


//        to check the element of linkedlist
       System.out.println(ll.peekFirst());
       System.out.println(ll.peekLast());


//        to clear all the data from linkedlist
       ll.clear();
       System.out.println(ll);

       ll.add(7);
       ll.add(8);
       ll.add(9);
       ll.add(10);

//        use clone to pass the value one to another
       LinkedList<Integer> ll2 = (LinkedList<Integer>)ll.clone();
       System.out.println(ll2);
       System.out.println(ll2.remove(0) + " : and the size is : " + ll2.size());
   }
}