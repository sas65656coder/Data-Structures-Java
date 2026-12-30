package Stack;

public class LinkedStack<E> implements Stack<E>{


    @Override
    public void push(E data) {
        slist.addFirst();

    }

    @Override
    public E pop() {
        return slist.removeFirst() ;
    }

    @Override
    public E top() {
        return slist.getFirst();
    }

    @Override
    public int size() {
        return 0;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }
    public void display(){
        slist.display();
    }
}
