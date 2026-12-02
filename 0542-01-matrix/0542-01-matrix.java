class Solution {
    static int[] dx = { -1, 1, 0, 0 };
    static int[] dy = { 0, 0 ,- 1, 1 };

    public int[][] updateMatrix(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        Queue<int[]>q = new LinkedList<>();
        int [][] dist = new  int [n][m];
       
        for(int i = 0 ; i < n;i++){
            for(int j = 0 ; j < m;j++){
                if(mat[i][j]==0){
                    q.add(new int[]{i, j});
                    dist[i][j]=0;
                }else{
                    dist[i][j]=-1;
                }
            }
        }
        while(!q.isEmpty()){
            int [] a  = q.remove();
            int x = a[0];
            int y = a[1];
            for(int k = 0 ; k <4;k++){
                int nx = x + dx[k];
                int ny = y + dy[k];
                if (nx >= 0 && ny >= 0 && nx < n && ny < m && dist[nx][ny] == -1) {
                    dist[nx][ny] = dist[x][y] + 1;
                    q.add(new int[]{nx, ny});
                }
            }
        }
        return dist;
    }
}