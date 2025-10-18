//Transpose of matrix,rotation of matrix,pascal triangle..row  change to coloumn coloumn change to row
//but diagonal elemengts will be same
//ans[i][j]=A[j][i]
import java.util.Scanner;
public class arrayprblm {
    static void printMatrix(int[][] matrix){
        for(int i=0 ; i< matrix.length;i++){
            for(int j=0; j< matrix[i].length;j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

    }
    static int[][] findTranspose(int[][] matrix,int r,int c){
        int [][] ans =new int[c][r];
        for(int i=0 ;i < c;i++){
            for(int j=0 ; j<r;j++){
                ans[i][j] =matrix [j][i];
            }
        }
        return ans;
    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter number of rows and coloumn of matrix");
        int r=sc.nextInt();
        int c=sc.nextInt();
        int[][] matrix=new int[r][c];
        int totalElements=r*c;
        System.out.println("Enter"+ totalElements+"values");
        for(int i=0 ;i<r;i++){
            for(int j=0; j<c;j++){
                matrix[i][j]=sc.nextInt();
            }
        }
        System.out.println("Input Matrix");
        printMatrix(matrix);
        System.out.println("Transpose of matrix");
        int[][] ans= findTranspose(matrix,r,c);
        printMatrix(ans);
    }


}
