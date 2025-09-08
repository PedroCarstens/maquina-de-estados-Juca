
public class Main {
    public static void main(String[] args) {

        //======== cria objeto ========
        JucaFSM juca = new JucaFSM();
        //=============================

        //======== looop que executa 20 ciclos ========
        for (int i = 0; i < 20; i++) {
            juca.tick();
        }
        //===================================
    }
}
