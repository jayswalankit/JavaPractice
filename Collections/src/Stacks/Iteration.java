package Stacks;

import java.util.*;

public class Iteration {
    public static void main(String[] args) {
        Stack<Integer>stack=new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);

        System.out.println(stack.get(3));
        System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.size());
        System.out.println("search "+stack.search(5));

        // using ArrayDeque;;;
        System.out.println("using Arraydeque");
        Deque<Integer>arrayDeque=new ArrayDeque<>();
        arrayDeque.offer(1);
        arrayDeque.offer(2);
        arrayDeque.offer(3);
        arrayDeque.offer(4);
        arrayDeque.offer(5);
        System.out.println(arrayDeque.poll());
        System.out.println(arrayDeque.pop());
        System.out.println(arrayDeque.peek());
        System.out.println(arrayDeque);

        //    Using LinkList
        System.out.println("Using LinkList");
        LinkedList<Integer>list=new LinkedList<>();
        list.offer(12);
        list.offer(13);
        list.offer(14);
        list.offer(16);
        list.push(null);
        System.out.println(list.peek());
        System.out.println(list.poll());
        System.out.println(list.pop());
        System.out.println(list.pollFirst());
        System.out.println(list.size());
        System.out.println(list);


        System.out.println("Using queue");
//        Using queue
        Queue<Integer>queue=new ArrayDeque<>();
        queue.add(13);
        queue.add(120);
        queue.add(16);
        queue.add(17);
//        queue.add(null);
//        null is not allowed in queue


        System.out.println(queue.peek());


    }
///  offer is to add elements at tail ....
    /// so use it carefully while working with stacks



}
