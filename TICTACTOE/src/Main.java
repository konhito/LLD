public class Main {
    public static void main(String[] args) {
        System.out.println("hii");
    }
    public Board start(){
        return new Board();
    }

    public void move(Board board,Player player , Move move){

    }
    public GameResult isComplete(Board board){
        if(board instanceof TicTacToeBoard){
            TicTacToeBoard board1 = (TicTacToeBoard) board;
            String firstChar = "-";
            boolean rowComplete = false;
            for(int i = 0;i<3;i++){
                 rowComplete = true;
                 firstChar = board1.cells[i][0];
                for(int j = 1;j<3;j++){
                    if(!board1.cells[i][j].equals(firstChar)){
                        rowComplete = false;
                        break;
                    }
                }
            }
            if(rowComplete){
                return new GameResult(true,firstChar);
            }
            boolean colComplete = false;
            for(int i = 0;i<3;i++){
                colComplete = true;
                 firstChar = board1.cells[0][i];
                for(int j = 1;j<3;j++){
                    if(!board1.cells[j][i].equals(firstChar)){
                        colComplete = false;
                        break;
                    }
                }
            }
            if(colComplete){
                return new GameResult(true,firstChar);
            }
            boolean diagComplete = false;
            for(int i = 0;i<3;i++){
                 diagComplete = true;
                 firstChar = board1.cells[0][0];
                if(!board1.cells[i][i].equals(firstChar)){
                    diagComplete = false;
                    break;
                }
            }
            if(diagComplete){
                return new GameResult(true,firstChar);
            }
            boolean revdiagComplete = false;
            for(int i = 0;i<3;i++){
                 revdiagComplete = true;
                 firstChar = board1.cells[0][2];
                if(!board1.cells[i][2-i].equals(firstChar)){
                    revdiagComplete = false;
                    break;
                }
            }
            if(revdiagComplete){
                return new GameResult(true,firstChar);
            }


            int cntFilledCells = 0;
            for(int i = 0;i<3;i++){
                for(int j  = 0;j<3;j++){
                    if(board1.cells[i][j] != null)cntFilledCells++;
                }
            }
            if(cntFilledCells == 9){
                return new GameResult(true,"-");
            }else{
                retune  new GameResult(false,"-");
            }

        }else{
            retune  new GameResult(false,"-");
        }

        return null;
    }



}

class Board{}

class TicTacToeBoard extends Board{
    String cells [][] = new String[3][3];
}

class Move{}

class GameResult{
    boolean isOver;
    String winner;

    GameResult(boolean isOver,String winner){
        this.isOver = isOver;
        this.winner = winner;
    }
}