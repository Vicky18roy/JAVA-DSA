public class sortarray {
    public static void main(String[] args) {
        int[] arr = {1,0,1,1,0,0,1,1,1};
        int noOfzeros = 0;
        int noOfones = 0;

       for(int i=0;i<arr.length;i++){
            if(arr[i] == 0){
                noOfzeros++;
            }else{
                noOfones++;
            }
            
       }
       for(int i=0;i<noOfzeros;i++){
            arr[i] = 0;
       }
       for(int i=noOfzeros;i<arr.length;i++){
            arr[i] = 1;
       }
       for(int x : arr){
        System.out.print(x+" ");
       }
       
            
        }
    }


