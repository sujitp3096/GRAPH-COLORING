/* problem: Coloring countries on a map so that no two 
neighboring countries have the same color.*/

public class MapColoring {
    public static void main(String[] args) {
        int[][] map = {
            {0,1,1,0},Map Coloring (Regions on a Map
            {1,0,1,1},
            {1,1,0,1},
            {0,1,1,0}
        };
        int n = map.length;
        int[] color = new int[n];
        for (int i = 0; i < n; i++) {
            boolean[] used = new boolean[n];
            for (int j = 0; j < n; j++)
                if (map[i][j] == 1 && color[j] != 0)
                    used[color[j]-1] = true;
            for (int c = 1; c <= n; c++)
                if (!used[c-1]) { color[i] = c; break; }
        }
        for (int i = 0; i < n; i++)
            System.out.println("Region " + i + " ---> Color " + color[i]);
    }
}
