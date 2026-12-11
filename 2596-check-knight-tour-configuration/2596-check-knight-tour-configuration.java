class Solution {
    public boolean checkValidGrid(int[][] grid) {
      return helper(grid , 0 , 0 , 0);  
    }

    public boolean helper(int[][] grid , int row , int col , int expVal){
        if(row <0 || col < 0 || row >= grid.length || col>= grid.length || grid[row][col] != expVal){
            return false;
        }

        if(expVal == Math.pow(grid.length , 2)-1){
            return true;
        }

        boolean n1 = helper(grid , row-2 , col+1 , expVal+1);
        boolean n2 = helper(grid , row-1 , col+2 , expVal+1);
        boolean n3 = helper(grid , row+1 , col+2 , expVal+1);
        boolean n4 = helper(grid , row+2 , col+1 , expVal+1);
        boolean n5 = helper(grid , row+2 , col-1 , expVal+1);
        boolean n6 = helper(grid , row+1 , col-2 , expVal+1);
        boolean n7 = helper(grid , row-1 , col-2 , expVal+1);
        boolean n8 = helper(grid , row-2 , col-1 , expVal+1);
        
        return n1 || n2 || n3 || n4 || n5 || n6 || n7 || n8;
    }
}