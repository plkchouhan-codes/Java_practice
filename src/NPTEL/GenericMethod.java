package NPTEL;

public class GenericMethod {
    <T> void printArr(T [] arr){
        for(T value : arr){
            System.out.print(value +" ");
        }
        System.out.println();
    }
    void main(){
        Integer [] intArr={2,5,3,7,8};// Use Integer instead int bcz generic follow wrapped class
        Double[]doubleArr={2.3,4.6,8.5,0.9,5.3};// same as Double instead of double
        Character[] charArr={'P','A','L','A','K'};// Character instead of char
        printArr(intArr);
        printArr(doubleArr);
        printArr(charArr);
    }
}
