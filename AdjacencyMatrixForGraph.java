package array;

public class AdjacencyMatrixForGraph {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		        int arr[][] = new int[4][4];
		        arr[0][1] = 1;
		        arr[1][0] = 1;

		        arr[0][2] = 1;
		        arr[2][0] = 1;

		        arr[1][3] = 1;
		        arr[3][1] = 1;
		        
		        arr[2][3] = 1;
		        arr[3][2] = 1;
		        System.out.println("Adjacency Matrix:");
		        for (int i = 0; i < 4; i++) {
		            for (int j = 0; j < 4; j++) {
		                System.out.print(arr[i][j] + " ");
		            }
		            System.out.println();
		        }
		    }
		}
		
