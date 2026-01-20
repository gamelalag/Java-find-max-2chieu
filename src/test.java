import java.util.Scanner;

public class test {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số hàng: ");
        int rows = scanner.nextInt();
        System.out.print("Nhập số cột: ");
        int cols = scanner.nextInt();
        int[][] matrix = new int[rows][cols];
        System.out.println("Nhap cac phan tu cua mnag :");
        for(int i =0;i<rows;i++){
            for(int j =0;j<cols;j++){
                System.out.printf("Phan tu tai [%d][%d] ",i,j);
                matrix[i][j] = scanner.nextInt();
            }
        }
        System.out.println("Mang vua nhap la");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
        int max =matrix[0][0];
            int rowMax = 0;
            int cloMax = 0;
            for(int i =0;i<rows;i++){
                for(int j =0;j<cols;j++){
                    if(matrix[i][j]>max){
                        max = matrix[i][j];
                        rowMax=i;
                        cloMax =j;
                    }
                }
            }
        System.out.println("Phan tu lon nhat la :" + max);
        System.out.println("Tọa độ trong mảng: matrix[" + rowMax + "][" + cloMax + "]");    }
}
