class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int oldColor = image[sr][sc];
        // Avoid infinite recursion
        if (oldColor == color) {
            return image;
        }
        dfs(image, sr, sc, oldColor, color);
        return image;
    }

    private void dfs(int[][] image, int i, int j, int oldColor, int color) {
        // Base condition
        if (i < 0 || j < 0 || i >= image.length || j >= image[0].length || image[i][j] != oldColor) {
            return;
        }
        // Change the color
        image[i][j] = color;

        // Traverse in four directions
        dfs(image, i - 1, j, oldColor, color); // Up
        dfs(image, i + 1, j, oldColor, color); // Down
        dfs(image, i, j - 1, oldColor, color); // Left
        dfs(image, i, j + 1, oldColor, color); // Right
    }
}