package Stack;

import java.util.ArrayList;

public class Stack{
private ArrayList <Integer>stackList = new ArrayList<>();

  public boolean emptyStack() {return  true;}

 public void push(int number){stackList.add(number);}

 public int peek() {
   return stackList.get(stackList.size()-1);
 }

 public int countOfElements() {return stackList.size();}

 public int pop() {
  return stackList.remove(stackList.size()-1);
 }

 public int search(int number) {
   for(int elements : stackList){
    if(elements == number){
     return number;
    }
   }
   return 0;
 }
}