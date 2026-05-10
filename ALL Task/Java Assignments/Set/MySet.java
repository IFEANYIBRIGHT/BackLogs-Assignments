package Set;

import java.util.ArrayList;

public class MySet {
    private ArrayList<Integer>setList = new ArrayList<>();

    public boolean add(int number) {
        for(int count = 0;count < setList.size();count++) {
            if (number == setList.get(count)) {
                throw new NoDuplicatesExceptions("No Duplicates Allowed");}}setList.add(number);return true;
        }

    public int numberOfElement() {return setList.size();}


    public void clear() {setList.clear();}

    public boolean contains(int number) {
        for(int count = 0;count < setList.size();count++){
            if(number == setList.get(count)){
                return true;}}return false;
    }


    public boolean remove(int number) {
        for(int count = 0;count < setList.size();count++){
            if(number == setList.get(count)){
                setList.remove( setList.get(count));
                return true;}}return false;
    }

    public int size() {return setList.size(); }

    public boolean isEmpty() {
        if(setList.size() == 0){return true;}return false;}

}