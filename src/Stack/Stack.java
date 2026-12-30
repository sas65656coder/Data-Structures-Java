package Stack;

public interface Stack<E> {

        void push(E data);
        E pop();
        E top();
        int size();
        boolean isEmpty();
}

