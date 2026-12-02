class Solution {
   void fun(int[][] image ,int i , int j ,int color , int oldcolor){
    int m = image.length;
    int n = image[0].length;

    if(i < 0 || j < 0 || i >= m || j >= n || image[i][j] != oldcolor){
        return;
    }
    image[i][j] = color;
    fun(image , i+1 ,j ,color,oldcolor);
    fun(image , i-1 ,j ,color,oldcolor);
    fun(image , i ,j+1 ,color,oldcolor);
    fun(image , i ,j-1,color,oldcolor);


   }

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int oldcolor = image[sr][sc];

        if(color == oldcolor){
            return image;

        }
        fun(image, sr,sc,color,oldcolor);
        return image;

    }
}