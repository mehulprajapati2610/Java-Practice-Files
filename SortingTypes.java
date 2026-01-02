public class SortingTypes {
    static void bubbleSort(int []arr){
        boolean isswap=false;
        for(int i=0;i< arr.length-1;i++){
            for(int j=0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    isswap=true;
                }
            }
            if(!isswap){
                return;
            }
        }
    }
    static void printArray(int []arr){
        for(int i=0;i<arr.length-1;i++){
            System.out.print (arr[i]+" ");
        }
    }

    static void selectionSort(int [] arr){
        for(int i=0;i<arr.length-1;i++){
            int smallestIndex=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[smallestIndex]){
                    smallestIndex=j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[smallestIndex];
            arr[smallestIndex] = temp;
        }
    }

    static void insertionSort(int []arr){
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j>0;j--){
                if(arr[j]<arr[j-1]){
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                }
                else{
                    break;
                }
            }
        }
    }

    public static void main(String[] args) {
        int []a={5,6,9,1,2,7,3,4};
        insertionSort ( a );
        printArray ( a );
    }

}