//Java program to Find element which is lowest in row and highest in column 
class LowestHighest {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        
         int[][] matrix = {
            {6, 3, 1},
            {9, 7, 8},
            {2, 4, 5}
        };
        
        int rows = matrix.length;
        int cols = matrix[0].length;

        for (int i = 0; i < rows; i++) {
            // Find the minimum element in the row
            int minElement = matrix[i][0];
            int minCol = 0;
            for (int j = 1; j < cols; j++) {
                if (matrix[i][j] < minElement) {
                    minElement = matrix[i][j];
                    minCol = j;
                }
            }

            // Check if this minimum element is the largest in its column
            boolean isLargestInCol = true;
            for (int k = 0; k < rows; k++) {
                if (matrix[k][minCol] > minElement) {
                    isLargestInCol = false;
                    break;
                }
            }

            if (isLargestInCol) {
                System.out.println("Element found: " + minElement);
                return;
            }
        }

        System.out.println("No such element found");
        
        
    }
}