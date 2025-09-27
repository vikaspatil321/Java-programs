//Java program to addition of two matrix
class AddMatrix {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int rows = 2, columns = 3;
        int[][] firstMatrix = { {2, 3, 4}, {5, 2, 3} };
        int[][] secondMatrix = { {-4, 5, 3}, {5, 6, 3} };
        
        int sum[][] = new int[rows][columns];
        
        for(int i=0;i<rows;i++){
            
            for(int j=0;j<columns;j++){
               sum[i][j] = firstMatrix[i][j]+secondMatrix[i][j];
            }
        }
        
        for(int[] r:sum){
            for(int c:r){
                System.out.print(c+" ");
            }
            System.out.println(" ");
        }
    }
}