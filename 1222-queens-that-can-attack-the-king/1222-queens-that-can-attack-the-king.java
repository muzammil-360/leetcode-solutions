class Solution {
    public List<List<Integer>> queensAttacktheKing(int[][] queens, int[] king) {
        List<List<Integer>> ans=new ArrayList<>();

        boolean[][] board=new boolean[8][8];
        for(int[] arr:queens){
            board[arr[0]][arr[1]]=true;
        }

        int x_ind=king[0];
        int y_ind=king[1];

        int x=0;
        int y=0;

        x=x_ind;
        y=y_ind;
        while(x>=0){
            if(board[x][y]){
                ans.add(Arrays.asList(x,y));
                break;
            }
            x--;
        }

        x=x_ind;
        y=y_ind;
        while(x<=7){
            if(board[x][y]){
                ans.add(Arrays.asList(x,y));
                break;
            }
            x++;
        }

        x=x_ind;
        y=y_ind;
        while(y>=0){
            if(board[x][y]){
                ans.add(Arrays.asList(x,y));
                break;
            }
            y--;
        }

        x=x_ind;
        y=y_ind;
        while(y<=7){
            if(board[x][y]){
                ans.add(Arrays.asList(x,y));
                break;
            }
            y++;
        }

        x=x_ind;
        y=y_ind;
        while(x>=0 && y>=0){
            if(board[x][y]){
                ans.add(Arrays.asList(x,y));
                break;
            }
            x--;
            y--;
        }

        x=x_ind;
        y=y_ind;
        while(x<=7 && y<=7){
            if(board[x][y]){
                ans.add(Arrays.asList(x,y));
                break;
            }
            x++;
            y++;
        }

        x=x_ind;
        y=y_ind;
        while(x>=0 && y<=7){
            if(board[x][y]){
                ans.add(Arrays.asList(x,y));
                break;
            }
            x--;
            y++;
        }

        x=x_ind;
        y=y_ind;
        while(x<=7 && y>=0){
            if(board[x][y]){
                ans.add(Arrays.asList(x,y));
                break;
            }
            x++;
            y--;
        }

        return ans;
    }
}