

import java.util.Arrays;

public class Sorting{
    public static void main(String[] args){
        int[] a = { 5 , 3 , 4 , 1 , 2 };
        quickSort(a,0,a.length-1);
        System.out.println(Arrays.toString(a));
    }

    static void cyclic(int[] arr){
        int i=0;
        while(i<arr.length){
            int correct=arr[i]-1;
            if(arr[i] != arr[correct]){
                swap(arr,i,correct);
            }else {
                i++;
            }
        }
    }

    static void insertion(int[] arr){
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j>0;j--){
                if(arr[j]<arr[j-1]){
                    swap(arr,j,j-1);
                }else {
                    break;
                }
            }

        }
    }

    static void selection(int[] arr){
        for(int i=0;i<arr.length;i++){
            int last=arr.length - i - 1;
            int maxIndex = getMaxIndex(arr,0,last);
            swap(arr,maxIndex,last);
        }
    }

    static int getMaxIndex(int[] arr , int start,int end){
        int max=start;
        for(int i=start;i<=end;i++){
            if(arr[max]<arr[i]){
                max=i;
            }
        }
        return max;
    }

    static void swap(int [] arr,int first,int second){
        int temp = arr[first];
        arr[first]=arr[second];
        arr[second]=temp;
    }
    static void bubble(int[] arr){
        boolean swapped=false;
        for(int i=0;i<arr.length;i++){
            for(int j=1;j<arr.length-i;j++){
                if(arr[j]<arr[j-1]){
                    int temp=arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;
                    swapped=true;
                }
            }
            if(!swapped){
                break;
            }

        }
    }

    static int[] mergeSort(int[] arr){
        if(arr.length==1){
            return arr;
        }

        int mid=arr.length/2;

        int[] left=mergeSort(Arrays.copyOfRange(arr,0,mid));
        int[] right=mergeSort(Arrays.copyOfRange(arr,mid,arr.length));

        return merge(left,right);
    }

    static int[] merge(int[] first,int[] second){
        int[] mix=new int[first.length+second.length];

        int i=0;
        int j=0;
        int k=0;

        while(i < first.length && j < second.length){
            if(first[i] < second[j]){
                mix[k]=first[i];
                i++;
            }else{
                mix[k]=second[j];
                j++;
            }
            k++;
        }

        while(i < first.length){
            mix[k]=first[i];
            i++;
            k++;
        }

        while(j < second.length){
            mix[k]=second[j];
            j++;
            k++;
        }
        return mix;
    }

    static void mergeSortInPlace(int[] arr,int s,int e){
        if(e - s==1){
            return;
        }

        int mid=(s+e)/2;

        mergeSortInPlace(arr,s,mid);
        mergeSortInPlace(arr,mid,arr.length);

        mergeInPlace(arr,s,mid,e);
    }

    static void mergeInPlace(int[] arr,int s,int m,int e ){
        int[] mix=new int[e - s];

        int i=s;
        int j=m;
        int k=0;

        while(i < m && j < e){
            if(arr[i] < arr[j]){
                mix[k]=arr[i];
                i++;
            }else{
                mix[k]=arr[j];
                j++;
            }
            k++;
        }

        while(i < m){
            mix[k]=arr[i];
            i++;
            k++;
        }

        while(j < e){
            mix[k]=arr[j];
            j++;
            k++;
        }
        for(int l=0; l<mix.length;l++){
            arr[s+l]=mix[l];
        }
    }

    static void quickSort(int[] arr,int low,int high){
        if (low > high) {
            return;
        }

        int s=low;
        int e=high;
        int m= s + (e - s) / 2;
        int pivot = arr[m];

        while(s<=e){

            while(arr[s] < pivot){
                s++;
            }

            while(arr[e] > pivot){
                e--;
            }

            if(s<=e){
                int temp=arr[s];
                arr[s]=arr[e];
                arr[e]=temp;
                s++;
                e--;

            }
        }
        quickSort(arr,low,e);
        quickSort(arr,s,high);
    }
}
