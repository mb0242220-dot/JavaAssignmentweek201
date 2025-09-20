public class Hello_World {
    public static void main(String[] args) {

        int arr[]  = {5, -3, 0, 12, -9, 0, 7};

        int posCount = 0;
        int negCount = 0;
        int zeroCount = 0;

        for(int i=0; i<arr.length; i++){

            if (arr[i] > 0){
                posCount++;
                System.out.println("Possitive numbers:"+ posCount);
            }
            else if(arr[i]<0){
                negCount++;
                System.out.println("Negative numbers:"+ negCount);
            }
            else {
                zeroCount++;
                System.out.println("zeros:"+ zeroCount);
            }

        }


    }
}
