public class TicTacToe {

    char[][] board = new char[4][4];

    public TicTacToe(){
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                board[i][j] = '.';
            }
        }
    }

    public void printBoard() {
        System.out.println("-----------------");
        for (int i = 0; i < 4; i++) {
            System.out.print("| ");
            for (int j = 0; j < 4; j++) {
                if(board[i][j]=='.'){
                    System.out.print(' '+ " | ");
                }
                else{
                    System.out.print(board[i][j] + " | ");
                }

            }
            System.out.println();
            System.out.println("-----------------");
        }
    }
    public void placePiece(char piece, int row, int col){

        if(isValidMove(row,col)&& (piece=='O' || piece=='X')){
            board[row][col]= piece;
        }

    }
    public boolean isValidMove(int row, int col) {
        if (row < 0 || row > 3 || col < 0 || col > 3) {
            return false;
        }

        return board[row][col] == '.';
    }
    public boolean isDraw(){
        for(int i=0;i<4; i++){
            for(int j=0;j<4;j++){
                if (board[i][j] == '.') {
                    return false;
                }
            }
        }
        return true;
    }
    public boolean isWin(char player){
        // horizontal wins
        for(int i=0;i<4;i++){
            int matchCount=0;
            for(int j=0;j<4;j++){
                if(board[i][j]==player){
                    matchCount++;
                }
            }
            if(matchCount==4){
                return true;
            }

        }
        // Vertical wins
        for(int j=0;j<4;j++){
            int matchCount=0;
            for(int i=0;i<4;i++){
                if(board[i][j]==player){
                    matchCount++;
                }
            }
            if(matchCount==4){
                return true;
            }

        }
        //Positive diagonal win
        int matchCount=0;
        for(int i=0;i<4;i++){

            if (board[i][i]==player) {
                matchCount++;
            }

        }
        if(matchCount==4){
            return true;
        }
        //Negative diagonal win
        matchCount = 0; // Initialize outside the loop
        for(int i = 0; i < 4; i++) {
            // This checks (0,3), (1,2), (2,1), (3,0)
            if (board[i][3 - i] == player) {
                matchCount++;
            }
        }
        if(matchCount == 4) {
            return true;
        }
        return false;
    }
}