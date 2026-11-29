import java.util.*;

public class test {
    public static void main(String[] args) {
        
          System.out.println("Scegli la modalità di gioco \n1) Giocatore contro giocatore \n2) Giocatore contro computer \nPremi 1 o 2: ");
          int input =Leggi.unInt();
        
                
          if(input == 1){
              GiocatoreControGiocatore.gioca();
               
          } else if(input == 2){
        
             GiocatoreControComputer.gioca();
          }
    
    }


    
        
}