
import org.junit.*;

public class TicTacToeTest {

    // 測試勝利
    @Test
    public void testEndGame() {
        TicTacToe ttt = new TicTacToe();
        ttt.set(0, 0, 'O');
        ttt.set(1, 0, 'X');
        ttt.set(0, 1, 'O');
        ttt.set(1, 1, 'X');
        ttt.set(0, 2, 'O');
        Assert.assertEquals("O 勝利！", ttt.evaluate());

    }

    // 測試平手和遊戲還沒結束
    @Test
    public void testDrawGame() {
        TicTacToe ttt = new TicTacToe();
        ttt.set(0, 0, 'O');
        ttt.set(0, 2, 'X');
        ttt.set(0, 1, 'O');
        ttt.set(1, 0, 'X');
        Assert.assertEquals("遊戲尚未結束", ttt.evaluate());
        ttt.set(1, 1, 'O');
        ttt.set(2, 1, 'X');
        ttt.set(1, 2, 'O');
        ttt.set(2, 2, 'X');
        ttt.set(2, 0, 'O');
        Assert.assertEquals("平手！", ttt.evaluate());

    }

}
