package MyArrayList;

public class MyList {
    private int number[] = new int[30];
    private  int size = 0;
    public boolean add(int num) {
        number[0] = num;
        return true;

    }

    public boolean isEmpty() {
    if(number.length == 0){
        return true;
    }
return false;
    }

    public boolean contains(int element) {
        for(int count = 0;count < number.length;count++){
              if(element == number[count]){
                  return true;
              }
        } return false;}

    public int[] sort() {
        for (int count = 0; count < number.length - 1; count++) {

            for (int index = 0; index < number.length - 1 - count; index++) {

                if (number[index] > number[index + 1]) {

                    int temp = number[index];
                    number[index] = number[index + 1];
                    number[index + 1] = temp;
                }
            }
        }
        return number;
    }

    public int remove(int element){
        int newLength[] = new int [number.length -1];
        for(int count = 0 ; count < number.length;count ++){
            if(element == number[count]){
                return number[element];
            }
            if(element <0 || element > number.length){
                throw new ArrayIndexOutOfBoundsException();
            }
        }
    return element;
    }

                }


