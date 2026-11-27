public class inerstionshort03 {
    public static void insertionshort(int array []){
    for(int i=1; i<array.length; i++){
        int j=i;
        while (j>0 && array[j]<array[j-1]) {
            int tem = array[j];
            array[j] = array[j-1];
            array[j-1] = tem;
            j--;
            
        }
    }
    
    }
    public static void printarray(int array []) {
        for(int i=0 ; i<array.length; i++){
            System.out.print( array[i] + " ");
        }

    }
    public static void main(String args []){
        int array [] = {4, 7, 8, 5, 3, 2, 8,1,0};
        insertionshort(array);
        printarray(array);
    }

    
}
