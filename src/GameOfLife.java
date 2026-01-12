import java.util.Scanner;

public class GameOfLife {
    public void gameOfLife(int[][] board) {
        int r=board.length;
        int c=board[0].length;
        int[] dx={1,0,-1,0,1,-1,1,-1};
        int[] dy={1,-1,1,-1,0,0,1,-1};
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                int live=0;
                for(int s=0;s<8;s++){
                    int cur_x=i+dx[s],cur_y=j+dy[s];
                    if(isValid(cur_x,cur_y,board) && (Math.abs(board[cur_x][cur_y])==1)){
                        live++;
                    }
                }
                if(board[i][j]==1 && (live <2 || live > 3)){
                    board[i][j]=-1;
                }
                if(board[i][j]==1 && (live ==2 || live == 3)){
                    board[i][j]=2;
                }
                if(board[i][j]==0 && live==3){
                    board[i][j]=2;
                }
            }
        }
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(board[i][j]>=1){
                    board[i][j]=1;
                }
                else{
                    board[i][j]=0;
                }
            }
        }
    }
    public boolean isValid(int i,int j, int[][] matrix){
        return ((i>=0 && i<matrix.length) && (j>=0 && j<matrix[0].length));
    }
    public static void main(String[] args) {
        GameOfLife sol = new GameOfLife();
        Scanner scan=new Scanner(System.in);
        int n= scan.nextInt();
        int m= scan.nextInt();
        int[][] nums=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                nums[i][j]= scan.nextInt();
            }
        }
        //int k= scan.nextInt();

        sol.gameOfLife(nums); // Output: [1, 2, 3, 4]
    }
}
