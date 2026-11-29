class Grafica{

    public static final int RIGHE=8;
    public static final int COLONNE=8;

    public static char[][] creaScacchiera(){
        char[][] scacchiera=new char[RIGHE][COLONNE];
        for(int riga=0;riga<RIGHE;riga++){
            for(int colonna=0;colonna<COLONNE;colonna++){
                scacchiera[riga][colonna]=' ';
            }
        }
        scacchiera[3][3]='X';
        scacchiera[3][4]='O';
        scacchiera[4][3]='O';
        scacchiera[4][4]='X';
        return scacchiera;
    }

    public static int conta(char[][] scacchiera,char colore){
        int pedine=0;
        for(int riga=0;riga<RIGHE;riga++){
            for(int colonna=0;colonna<COLONNE;colonna++){
                if(scacchiera[riga][colonna]==colore){
                    pedine++;
                }
            }
        }
        return pedine;
    }

    public static void stampa(char[][] scacchiera){
        System.out.println();
        System.out.println("   +---+---+---+---+---+---+---+---+");
        for(int riga=0;riga<RIGHE;riga++){
            System.out.print(" "+(riga+1)+" |");
            for(int colonna=0;colonna<COLONNE;colonna++){
                System.out.print(" "+scacchiera[riga][colonna]+" |");
            }
            System.out.println();
            System.out.println("   +---+---+---+---+---+---+---+---+");
        }
        System.out.println("     A   B   C   D   E   F   G   H");
        System.out.println();
    }
}
