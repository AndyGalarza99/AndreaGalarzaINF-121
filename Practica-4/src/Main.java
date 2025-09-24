public class Main {
    public static void main ( String [] args ) {
        CriaturaMarina [] elementos = { new Calamar () , new Delfin () , new Mamifero () , new CriaturaMarina () };
        for (int i = 0; i < elementos . length ; i ++) {
            System . out . println ( elementos [ i ]) ;
            elementos [ i ]. metodo1 () ;
            elementos [ i ]. metodo2 () ;
            System . out . println () ;
        }
        System.out.println("-----");
        //App2
        CriaturaMarina [] elementos2 = { new Calamar () , new Delfin () , new Mamifero () ,
                new CriaturaMarina () };
        for (int i = 0; i < elementos2 . length ; i ++) {

            elementos2 [ i ]. metodo2 () ;
            System . out . println ( elementos2 [ i ]) ;
            elementos2 [ i ]. metodo1 () ;
            System . out . println () ;
        }
    }
}

