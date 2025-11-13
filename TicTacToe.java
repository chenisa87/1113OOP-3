public class TicTacToe{
    private char[][] board;
    private int moves;

    public TicTacToe(){
        board = new char[3][3];
        moves = 0;
        // init set
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                board[i][j] = ' ';
            }
        }
    }

    // set 方法：玩家放置 O 或 X
    // row, col 從 0~2
    public boolean set(int row, int col, char player) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            System.out.println("位置不合法！");
            return false;
        }
        if (player != 'O' && player != 'X') {
            System.out.println("玩家必須是 O 或 X！");
            return false;
        }
        if (board[row][col] != ' ') {
            System.out.println("該位置已經有棋子！");
            return false;
        }

        board[row][col] = player;
        moves++;
        return true;
    }

    // evaluate 方法：判斷遊戲狀態
    public String evaluate() {
        // 檢查行和列
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' &&
                board[i][0] == board[i][1] && 
                board[i][1] == board[i][2]) {
                return board[i][0] + " 勝利！";
            }
            if (board[0][i] != ' ' &&
                board[0][i] == board[1][i] &&
                board[1][i] == board[2][i]) {
                return board[0][i] + " 勝利！";
            }
        }

        // 檢查對角線
        if (board[0][0] != ' ' &&
            board[0][0] == board[1][1] &&
            board[1][1] == board[2][2]) {
            return board[0][0] + " 勝利！";
        }
        if (board[0][2] != ' ' &&
            board[0][2] == board[1][1] &&
            board[1][1] == board[2][0]) {
            return board[0][2] + " 勝利！";
        }

        // 檢查平手
        if (moves == 9) {
            return "平手！";
        }

        return "遊戲尚未結束";
    }

    // 顯示盤面
    public void printBoard() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    // 測試主程式
    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();

        game.set(0, 0, 'X');
        game.set(1, 1, 'O');
        game.set(0, 1, 'X');
        game.set(1, 0, 'O');
        game.set(0, 2, 'X'); // X 勝利

        game.printBoard();
        System.out.println(game.evaluate());
    }
}