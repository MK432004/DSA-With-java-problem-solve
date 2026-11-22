public class Selectionshort02 {
    public static void selectionshort( int array[]){
        for(int i=0; i<array.length-1; i++){
            int minPosition = i;
            for(int j=i+1; j<array.length; j++){
                if(array[minPosition] > array[j]){
                    minPosition = j;
                }
            }
            int tem = array[minPosition];
            array[minPosition] = array[i];
            array[i] = tem;


        }
    }

    public static void printaraay(int array [] ){
        for(int i=0; i<array.length; i++){
            System.out.print(array[i] + " ");
        }
    
    }



    public static void main(String [] args){
        int array [] = {5,4,1,3,2};
        selectionshort(array);
        printaraay(array);
        
    }
}
