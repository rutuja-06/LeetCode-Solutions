class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        if(matrix == null || matrix[0].length == 0 || matrix.length == 0){
            return false;
        }

        int m = matrix.length;
        int n = matrix[0].length;

        int low = 0;
        int high = m * n - 1;

        while(low <= high){
            int mid = low + (high - low)/2;

            int midVal = matrix[mid/n][mid%n];

            if(target == midVal){
                return true;
            }else if(target < midVal){
                high = mid - 1;
            }else if(target > midVal){
                low = mid + 1;
            }
        }
        return false;
    }
}