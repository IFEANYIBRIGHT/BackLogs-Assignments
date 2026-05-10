package Queue;

import java.util.ArrayList;

public class MyQueue {
    private ArrayList<Integer>queueList = new ArrayList<>(4);

    public boolean add(int element) {
        queueList.add(element);
        if(queueList.size() > 4){
            throw new IllegalStateException();
        }
        return true;
    }

    public int size() {return queueList.size();}

    public int retrieveElement() {
        return queueList.get(0);
    }


    public boolean offer(int element) {
        int index = queueList.indexOf(queueList.get(1));
          queueList.set(index,23);
          return true;
    }

    public int peek() {
        return queueList.get(queueList.size() -1);
    }

    public int poll() {
         if(queueList.get(0) == null){
             System.out.println("Queue is Empty ");
         }
        return queueList.remove(0);

    }

    public int remove() {
        return queueList.remove(0);
    }
}
