public class life {

    public static int[][] game = new int[1][1];
    //this will be used later, it's so we can save the current state of the game.

    public static void print2darray(int[][] my) {
        String v = "[";
        for(int[] a:my) {
            for(int x=0; x<a.length; x++) {
                if(x!=a.length-1) v = v + a[x] + " ";
                if(x==a.length-1) v = v + a[x] + "]";
            }
        v = v.replaceAll("0", "\s");
        //optional, i just added this in to make it more visible.
        System.out.println(v);
        v = "[";
        }
    // this method prints a 2d grid by printing out each row seperately.
    }
    public static void lifestep(int[][] colony) {
        int[][]temp = new int[colony.length][colony[0].length];
        //here this creates a new array that's equal in size to colony so that colony is not modified by lifestep.
        for(int row=0; row<temp.length; row++) {
            for(int col=0; col<temp[row].length; col++) {
                int liveCount = sumNeighbors(colony, row, col);
                //goes over the grid, then sumneighbors each row and col.
                if(colony[row][col] == 1) {
                    if(liveCount == 2 || liveCount == 3) temp[row][col] = 1;
                    else if(liveCount < 2 || liveCount > 3) temp[row][col] = 0;
                }
                //rules for the game of life updating the current tile if it's a 1
                else if(colony[row][col] == 0 && liveCount == 3) {
                    temp[row][col] = 1;
                }
                //rule for updating 0's under the correct condition.
            }
        }
        print2darray(temp);
        game = temp;
        //if it's just one step of the game this line can be removed, it updates what the current state of the game is
    }
    public static void printNeighbors(int[][] colony) {
        String ix = "[";
            for(int row=0; row<colony.length; row++) {
                for(int col=0; col<colony[row].length; col++) {
                    int val = sumNeighbors(colony, row, col);
                    if(col!=colony[row].length-1) ix = ix + val + " ";
                    if(col==colony[row].length-1) ix = ix + val + "]";
                }
                ix = ix.replaceAll("0", "\s");
                System.out.println(ix);
                ix = "[";
        }
        //i just used this during testing to make sure neighbors where counted correctly.
    }
    public static int sumNeighbors(int[][] colony, int row, int col) {
        int count = 0;
        for(int i=-1; i<=1; i++) {
            //with z and i starting at -1 and going up to 1, 
            //it effectively gets every point in a 9x9 area on the 2d grid.
            for(int z=-1; z<=1; z++) {
                if ((row+i >= 0 && row+i < colony.length) && (col+z >= 0 && col+z < colony[row].length)) {
                    //makes sure that there wont be an out of bounds error.
                    if(i!=0 || z !=0) {
                        //makes sure that it isn't the current tile.
                        if(colony[row+i][col+z] == 1) count++;
                        //adds the current neighbor viewed to count if they are live, 1.
                    }
                }
            }
        }
        return count;
    }

    public static void playgame(int[][] colony, int steps) {
        for(int s = 0; s<=steps; s++) {
            System.out.println( "turn: " + s);
            if(s == 0) {
                print2darray(colony);
                System.out.println("\n");
            }
            //prints the current grid
            else if(s == 1) {
                lifestep(colony);
                System.out.println("\n");
            }
            //lifesteps the current grid
            else lifestep(game);
            //sense game is temp now, keeps updating game
            if(s != steps) System.out.println("\n");
        }
    }
    public static void main (String[] args) {
        int[][] j = {
        {0, 0, 0, 0, 0, 0, 0}, 
        {0, 0, 1, 0, 1, 0, 0}, 
        {0, 1, 0, 1, 0, 1, 0},
        {0, 0, 1, 1, 1, 0, 0},
        {0, 0, 0, 1, 0, 0, 0},
        {0, 0, 1, 0, 1, 1, 0},
        {0, 0, 0, 0, 0, 0, 0}};
        playgame(j, 4);
        System.out.println("\n");
        int[][] glider = {
        {0, 0, 0, 0, 0, 0, 0}, 
        {0, 0, 1, 0, 0, 0, 0}, 
        {1, 0, 1, 0, 0, 0, 0},
        {0, 1, 1, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0, 0}, 
        {0, 0, 0, 0, 0, 0, 0}, 
        {0, 0, 0, 0, 0, 0, 0}};
        playgame(glider, 4);
    }
}