public class TwoDArray {
    public static void main(String[] args) {

        // Multi-Dimensional array
        int num[][] = new int[3][4];

        // store random values
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 4; j++){
                num[i][j] = (int)(Math.random()*10);    //We used random values to store in array
            }
        }

        // Display array elements
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 4;j++){
                System.out.print(num[i][j] + " ");
            }
            System.out.println();
        }

        // printing elements using Enhanced for loop.
        for (int n[] : num)
        {
            for (int m : n)
            {
                System.out.print(m + " ");
            }
            System.out.println();
        }
        
    }
}
