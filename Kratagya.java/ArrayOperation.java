import java.util.Arrays;
import java.util.Scanner;

public class ArrayOperation{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        
        int[] numbers = new int[n];
        
        //getting elements from the user
        System.out.println("Enter " + n + " elements" );
        for(int i =0;i<n;i++){
            System.out.print("Element " + (i+1) + " : ");
            numbers[i] = sc.nextInt();
        }
        
        //creating an object
        SectionH1 a = new SectionH1(numbers);
    
        System.out.println("--------Original Array-------");
        a.display();
        
        
        System.out.println("Enter element to search: ");
        int target = sc.nextInt();
        int searchResult = a.search(target);
        if(searchResult != -1){
            System.out.println("Element foound at index : " + searchResult);
        }else{
            System.out.println("element not found!");
        }
        
        int secondMax = a.secondMax();
        if(secondMax !=  -1){
            System.out.println("Second maximum element in the array is : " + secondMax);
        }else{
            System.out.println("Cannot found , not enough elements");
        }
        
        System.out.println("-----------sorting array -----------");
        a.sort();
        System.out.println("Array after sorting: ");
        a.display();
        
        sc.close();
        
    }
}


abstract class ArrayOperations{
    protected int[] arr;
    
    public ArrayOperations(int[] arr){
        this.arr =arr;
    }
    
    //abstract methods
    public abstract int search(int target);
    public abstract void sort();
    public abstract int secondMax();
    
    
    //display
    public void display(){
        System.out.println("Arrays: " + Arrays.toString(arr));
    }
}

class SectionH1 extends ArrayOperations{
    public SectionH1(int[] arr){
        super(arr); //parent class contructor called
    }
    
    @Override
    public int search(int target){
        for(int i =0; i< arr.length; i++){
            if(arr[i] == target){
                return i; //return index of element if found
            }
        }
        return -1; //-1 indicates element not found
    }
    
    @Override 
    public void sort(){
        int n = arr.length;
        for(int i = 0; i< n-1;i++){
            for(int j =0 ; j<n-i-1 ; j++){
                if(arr[j] > arr[j+1]){
                    //swap elements
                    int temp= arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }
    
    @Override
    public int secondMax(){
        if(arr.length < 2){ //base condition
            return -1;
        }
        
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        
        //for each
        for(int num : arr){
            if(num > max){
                secondMax = max;
                max = num;
            }else if(num > secondMax && num != max){
                secondMax = max;
            }
        }
        return (secondMax == Integer.MIN_VALUE) ? -1 : secondMax;
    }
}