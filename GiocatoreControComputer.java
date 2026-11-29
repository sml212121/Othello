class GiocatoreControComputer{

    public static void mossaGiocatore(char[][] scacchiera,char giocatore){
        boolean mossaOk;
        char lettera;
        int riga,colonna;

        do{
            System.out.println("Tocca a te ("+giocatore+")");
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
    }

    public static void mossaComputer(char[][] scacchiera,char computer){
        int migliorRiga=0;
        int migliorColonna=0;
        int massimo=0;

        for(int riga=0;riga<Grafica.RIGHE;riga++){
            for(int colonna=0;colonna<Grafica.COLONNE;colonna++){ // seleziona ogni casella....
                
                // per ogni casella controlla le 8 direzioni
                for(int direzione=0;direzione<8;direzione++){
                    
                    // conta quante pedine conquista
                    int pedineDaGirare=Regole.pedineDaGirare(scacchiera,riga,colonna,direzione, computer);
                    
                    // Salva il massimo
                    if(pedineDaGirare > 0 && pedineDaGirare > massimo){
                        massimo=pedineDaGirare;
                        migliorRiga=riga;
                        migliorColonna=colonna;
                    }
                }
                
                
                
                
                
            }
        }

        char lettera=(char)('A'+migliorColonna);
        System.out.println("Il computer ("+computer+") gioca in "+lettera+(migliorRiga+1)+" e mangia "+massimo+" pedine");
        Regole.faiMossa(scacchiera,migliorRiga,migliorColonna,computer);
    }

    public static void gioca(){
        char[][] scacchiera=Grafica.creaScacchiera();
        char giocatore='O';
        char umano='O';
        char computer='X';
        char risposta;
        boolean fine=false;

        System.out.println("OTHELLO - Giocatore contro Computer");
        System.out.println("O = Nero (inizia), X = Bianco");

        do{
            System.out.print("Vuoi iniziare tu? (s/n): ");
            risposta=Leggi.unChar();
        }while(risposta!='s' && risposta!='n');
        if(risposta=='n'){
            umano='X';
            computer='O';
        }

        while(!fine){
            Grafica.stampa(scacchiera);

            if(giocatore==umano){
                mossaGiocatore(scacchiera,giocatore);
            }
            else{
                mossaComputer(scacchiera,giocatore);
            }

            char altro='O';
            if(giocatore=='O'){
                altro='X';
            }

            if(GiocatoreControGiocatore.haMosse(scacchiera,altro)){
                giocatore=altro;
            }
            else if(GiocatoreControGiocatore.haMosse(scacchiera,giocatore)){
                System.out.println("Il giocatore "+altro+" non ha mosse e salta il turno");
            }
            else{
                fine=true;
            }
        }

        Grafica.stampa(scacchiera);
        int pedineUmano=Grafica.conta(scacchiera,umano);
        int pedineComputer=Grafica.conta(scacchiera,computer);
        System.out.println("Partita finita! Tu: "+pedineUmano+"  Computer: "+pedineComputer);
        if(pedineUmano>pedineComputer){
            System.out.println("Hai vinto!");
        }
        else if(pedineComputer>pedineUmano){
            System.out.println("Ha vinto il computer");
        }
        else{
            System.out.println("Pareggio");
        }
    }
}