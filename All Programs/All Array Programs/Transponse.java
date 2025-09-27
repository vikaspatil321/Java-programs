//Java program to find transpose matrix
class Transponse {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int row=2, column = 3;
        
        int [][] matrix ={{1,2,3},{4,5,6}};
        System.out.println("matrix");
        display(matrix);
        
        //Transpose matrix
        int[][] transpose = new int [column][row];
        
        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
                transpose[j][i] = matrix[i][j];
            }
        }
        System.out.println("Transpose matrix");
        display(transpose);
        
    } 
        public  static void display(int[][]a){
        
        for(int[]raw:a){
            
            for(int column: raw){
                System.out.print(column+" ");
            }
            System.out.println(" ");
        }
        }
}