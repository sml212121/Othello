class GiocatoreControGiocatore{

    public static boolean haMosse(char[][] scacchiera,char colore){
        for(int riga=0;riga<Grafica.RIGHE;riga++){
            for(int colonna=0;colonna<Grafica.COLONNE;colonna++){
                if(scacchiera[riga][colonna]==' ' && Regole.mossaValida(scacchiera,riga,colonna,colore)){
                    return true;
                }
            }
        }
        return false;
    }

    public static void gioca(){
        char[][] scacchiera=Grafica.creaScacchiera();
        char giocatore='O';
        boolean fine=false;
        boolean mossaOk;
        char lettera;
        int riga,colonna;

        System.out.println("OTHELLO - Giocatore contro Giocatore");
        System.out.println("O = Nero (inizia), X = Bianco");

        while(!fine){
            Grafica.stampa(scacchiera);

            do{
                System.out.println("Tocca al giocatore "+giocatore);
                do{
                    System.out.print("Colonna (A-H): ");
                    lettera=Leggi.unChar();
                }while(lettera<'A' || lettera>'A'+Grafica.COLONNE-1);
                colonna=lettera-'A';

                do{
                    System.out.print("Riga (1-8): ");
                    riga=Leggi.unInt();
                }while(riga<1 || riga>Grafica.RIGHE);
                riga=riga-1;

                mossaOk=scacchiera[riga][colonna]==' ' && Regole.mossaValida(scacchiera,riga,colonna,giocatore);
                if(!mossaOk){
                    System.out.println("Mossa non valida, riprova");
                }
            }while(!mossaOk);

            Regole.faiMossa(scacchiera,riga,colonna,giocatore);

            char altro='O';
            if(giocatore=='O'){
                altro='X';
            }

            if(haMosse(scacchiera,altro)){
                giocatore=altro;
            }
            else if(haMosse(scacchiera,giocatore)){
                System.out.println("Il giocatore "+altro+" non ha mosse e salta il turno");
            }
            else{
                fine=true;
            }
        }

        Grafica.stampa(scacchiera);
        int nere=Grafica.conta(scacchiera,'O');
        int bianche=Grafica.conta(scacchiera,'X');
        System.out.println("Partita finita! O: "+nere+"  X: "+bianche);
        if(nere>bianche){
            System.out.println("Vince il giocatore O");
        }
        else if(bianche>nere){
            System.out.println("Vince il giocatore X");
        }
        else{
            System.out.println("Pareggio");
        }
    }
}
