class Regole{

    static int[] spostamentoRiga={-1,-1,-1,0,0,1,1,1};
    static int[] spostamentoColonna={-1,0,1,-1,1,-1,0,1};

    public static int pedineDaGirare(char[][] scacchiera,int riga,int colonna,int direzione,char colore){
        char avversario='O';
        if(colore=='O'){
            avversario='X';
        }
        int pedineAvversarie=0;
        int r=riga+spostamentoRiga[direzione];
        int c=colonna+spostamentoColonna[direzione];
        while(r>=0 && r<Grafica.RIGHE && c>=0 && c<Grafica.COLONNE && scacchiera[r][c]==avversario){
            pedineAvversarie++;
            r=r+spostamentoRiga[direzione];
            c=c+spostamentoColonna[direzione];
        }
        if(pedineAvversarie>0 && r>=0 && r<Grafica.RIGHE && c>=0 && c<Grafica.COLONNE && scacchiera[r][c]==colore){
            return pedineAvversarie;
        }
        return 0;
    }

    public static boolean mossaValida(char[][] scacchiera,int riga,int colonna,char colore){
        if(scacchiera[riga][colonna]!=' '){
            return false;
        }
        for(int direzione=0;direzione<8;direzione++){
            if(pedineDaGirare(scacchiera,riga,colonna,direzione,colore)>0){
                return true;
            }
        }
        return false;
    }

    public static void faiMossa(char[][] scacchiera,int riga,int colonna,char colore){
        for(int direzione=0;direzione<8;direzione++){
            int pedineGirate=pedineDaGirare(scacchiera,riga,colonna,direzione,colore);
            for(int passo=1;passo<=pedineGirate;passo++){
                scacchiera[riga+spostamentoRiga[direzione]*passo][colonna+spostamentoColonna[direzione]*passo]=colore;
            }
        }
        scacchiera[riga][colonna]=colore;
    }
}
