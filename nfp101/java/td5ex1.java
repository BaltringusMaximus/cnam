import java.lang.IllegalArgumentException;
import java.util.List;
import java.util.Arrays;

public class Piece
{
    private static final List<String> LISTE_PIECE_STRINGS = Arrays.asList("pion     ","roi      ","reine    ","fou      ","cavalier ","tour     ");
//    private boolean live;
    private final boolean colour; //true = white // false = black
    private final String pieceType;
    public Piece(boolean colour, String pieceType)
    {
//        if (LISTE_PIECE_STRINGS.contains(pieceType)){this.pieceType = pieceType;}
//        else {throw new IllegalArgumentException("invalid piece type " + pieceType + "|");} // useless anyways since pieces are initialised from Echequier..  
        this.pieceType = pieceType;
//        this.live = true;
        this.colour = colour;
    }
    /*
    public void gotKilled()
    {
        this.live = false;
    }
    */
    public boolean getColour()
    {
        if(this.colour){return true;}
        else {return false;}
    }
    public String getPieceType()
    {
        String returnedPieceType = this.pieceType;
        return returnedPieceType;
    }
    @Override
    public String toString()
    {
        return String.format("piece %s white ? = %b",this.pieceType,this.colour);
    }
}
public class Echiquier
{
//    private Piece null = null;
    private Piece[][] board;
    private static final List<List<String>> VALID_COORDINATES = Arrays.asList(Arrays.asList("a","b","c","d","e","f","g"),Arrays.asList("1","2","3","4","5","6","7","8"));
    /*
    private Piece[][] board = {
        {null,null,null,null,null,null,null,null},
        {null,null,null,null,null,null,null,null},
        {null,null,null,null,null,null,null,null},
        {null,null,null,null,null,null,null,null},
        {null,null,null,null,null,null,null,null},
        {null,null,null,null,null,null,null,null},
        {null,null,null,null,null,null,null,null},
        {null,null,null,null,null,null,null,null},
        };
    */
    private Piece pb,cb,fb,tb,rb,Rb,pn,cn,fn,tn,rn,Rn;
    public Echiquier()
    {
        this.pb = new Piece(true,"pion      ");
        this.cb = new Piece(true,"cavalier  ");
        this.fb = new Piece(true,"fou       ");
        this.tb = new Piece(true,"tour      ");
        this.Rb = new Piece(true,"roi       ");
        this.rb = new Piece(true,"reine     ");
        this.pn = new Piece(false,"pion     ");
        this.cn = new Piece(false,"cavalier ");
        this.fn = new Piece(false,"fou      ");
        this.tn = new Piece(false,"tour     ");
        this.Rn = new Piece(false,"roi      ");
        this.rn = new Piece(false,"reine    ");
        this.board = new Piece[][]{
        {tn,cn,fn,rn,Rn,fn,cn,tn},
        {pn,pn,pn,pn,pn,pn,pn,pn},
        {null,null,null,null,null,null,null,null},
        {null,null,null,null,null,null,null,null},
        {null,null,null,null,null,null,null,null},
        {null,null,null,null,null,null,null,null},
        {pb,pb,pb,pb,pb,pb,pb,pb},
        {tb,cb,fb,Rb,rb,fb,cb,tb},
        };
    }
    //for the graphic interface:
    public Echiquier(Echiquier autre)
    {
        /*
        this.pb = new Piece(true,"pion      ");
        this.cb = new Piece(true,"cavalier  ");
        this.fb = new Piece(true,"fou       ");
        this.tb = new Piece(true,"tour      ");
        this.Rb = new Piece(true,"roi       ");
        this.rb = new Piece(true,"reine     ");
        this.pn = new Piece(false,"pion     ");
        this.cn = new Piece(false,"cavalier ");
        this.fn = new Piece(false,"fou      ");
        this.tn = new Piece(false,"tour     ");
        this.Rn = new Piece(false,"roi      ");
        this.rn = new Piece(false,"reine    ");
        */
        this.board = new Piece[8][8];
        for (int i = 0;i<8;i++)
        {
            for (int j = 0; j<8;j++)
            {
                 this.board[i][j] = autre.board[i][j];
            }
        }
    }
    private int[] convertCoords(String a)
    {
        if (a.length()!=2){System.out.println("unable to process these coords"); return null;}
        if (VALID_COORDINATES.get(0).contains(a.substring(0,1)) && VALID_COORDINATES.get(1).contains(a.substring(1,2)))
        {
//            System.out.println("valid coords!");
//            System.out.println(VALID_COORDINATES.get(0).indexOf(a.substring(0,1)));
//            System.out.println(VALID_COORDINATES.get(1).indexOf(a.substring(1,2)));
            return new int[]{VALID_COORDINATES.get(0).indexOf(a.substring(0,1)),VALID_COORDINATES.get(1).indexOf(a.substring(1,2))};
        }
        else{System.out.println("invalid coords");return null;}
        

    }
    public void movePiece(String xy, String x2y2)
    {
        int[] originalCoord = this.convertCoords(xy);
        int[] newCoord = this.convertCoords(x2y2);
        this.movePiece(originalCoord[0], originalCoord[1], newCoord[0], newCoord[1]);
    }
    public void movePiece(int x, int y, int x2, int y2)
    {
//        Piece pieceInitiale = this.board[x][y];
        if ( x<8 && y<8 && x2<8 && y2<8 && this.board[x][y] != null)
        {
                    if (this.board[x2][y2] != null && this.board[x2][y2].getColour() == this.board[x][y].getColour()){System.out.println("position already used by same team");}
                    else{
                        this.board[x2][y2] = this.board[x][y];
                        this.board[x][y] = null;
                    }
        }
        else{System.out.println("null piece or invalid coordinates");}
    }
    @Override
    public String toString()
    {
        String tableau = new String();
        Integer i = 0;
        for (Piece[] line : this.board)
        {
            tableau = tableau + "\n" + i.toString();
            for (Piece piece : line)
            {
                if (piece != null)
                {
                    if  (piece.getColour()){tableau = tableau + "|" + piece.getPieceType() + "  w |";}
                    else{tableau = tableau + "|" + piece.getPieceType() + "  b  |";}
                    
                }
                else{tableau = tableau + "|              |";}
            }
            i += 1;
//            tableau = tableau + "\n_________________________________________________________________________________________________________________________________";
            tableau = tableau + "\n=================================================================================================================================";
            
        }
        return tableau;
    }
}
public class td5ex1
{
    public static void main(String[] args) 
    {
        System.out.println("welcome to my chess game!");
        Echiquier chessBoard = new Echiquier();
        System.out.println(chessBoard.toString());
        chessBoard.movePiece(1, 0, 6, 0);
        System.out.println(chessBoard.toString());
//        chessBoard.convertCoords("d5");
        chessBoard.movePiece("b2","c2");
        System.out.println(chessBoard.toString());
        Echiquier chessBoard2 = new Echiquier(chessBoard);
        System.out.println("copied new chessboard = ");
        System.out.println(chessBoard2.toString());
        chessBoard2.movePiece("a1","b1");
        System.out.println(chessBoard2.toString());
        System.out.println(chessBoard.toString());
//        System.out.println(chessBoard.board[0][1].toString());

    }

}



/*

Pour ces questions, on ne tient pas compte de la validité du mouvement selon les règles des échecs, l'exercice a pour but de parler de l'encapsulatio et de l'intégrité des copies
Question 1:
NO : les attributs sont la couleur, savoir si la pièce est vivante, la liste des pièces acceptables et son type (fou, roi, reine, pion, cavalier, tour)
les attributs sont la couleur, le type de la pièce, et la liste des pièces acceptables

Question 2:
NO: Elle doit être mutable: son état peut passer d'actif à éliminé
Mieux: Elle peut être immutable
Question 3:
NO: une méhode 'got killed', indiquant que la pièce s'est faite prendre, une méthode toString() et des getters pouraient être implementés

une méthode getColour(), on peut implémenter une méthode toString() et une méthode getPiece() pour les mouvements possibles, mais non nécessaire pour cette exercice

Question 4:
un tableau de type piece, pour contenir la pièce dans chaque case

Question 5:
Pour préserver l'encapsulation et protéger l'intégrité du tableau

Question 6:
Elle crée un échiquier déjà initialisé, pour ne pas avoir à l'initialiser manuellement plus tard. le programme est plus cours ainsi

Question 7:
une méthode movePiece() qui déplace une pièce sur l'échiquier si la place ne contient pas de pièce de la même couleur, et qui remplace la pièce initiale par la pièce bougée si elle a une couleur différente

Question 8:
Elle peut renvoyer une copie défensive de l'échiquier, ou simplement une chaine de caractère formattée. La méthode clone() (https://www.geeksforgeeks.org/java/clone-method-in-java-2/) renvoit une copie superficielle, elle n'est donc pas suffisante.
il faut implémenter une copie profonde pour protéger l'encapsulation

Question 9:
Non, plusieurs cases peuvent réferencer le même objet. L'immutabilité de la pièce garantit que l'objet référencé ne changera pas d'état en modifiant une case.

Question 10:
Elles peuvent throw une erreur, ou bien ne pas prendre en compte le déplacement.

Question 11:
Oui, elle l'est : l'échiquier n'est modifiable que par les méthodes qu'il expose, et les pièces sont immuables : les getters retournent de nouveaux objets 


 */