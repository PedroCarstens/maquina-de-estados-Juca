
public class JucaFSM {

    //========== variáveis ==========
    private Estado estadoAtual;
    private int fome;
    private int cansaço;
    //===============================

    //========== construtor ==========
    public JucaFSM() {
        this.estadoAtual = Estado.WORKING;
        this.fome = 0;
        this.cansaço = 0;
    }
    //===============================

    //=========== Atualiza estados ===============
    public void tick() {

        //====== atualiza variáveis conforme estado atual ======
        switch (estadoAtual) {
            case WORKING: //trabalho da fome e cançaso
                fome += 2;
                cansaço += 5;
                System.out.println("Trabalhando...");
                break;
            case EATING: // comer retira fome
                fome -= 5;
                System.out.println("Comendo...");
                break;
            case SLEEPING: //dormir retira cançaso mas da fome
                fome += 1;
                cansaço -= 10;
                System.out.println("Dormindo...");
                break;
        }
        //======================================================

        //====== garante limites mínimos ======
        fome = Math.max(fome, 0);
        cansaço = Math.max(cansaço, 0);
        //=====================================

        //====== imprime valores atuais ======
        System.out.println("Fome: " + fome);
        System.out.println("Cansaço: " + cansaço);
        //====================================

        //=========== lógica de transição ============
        switch (estadoAtual) {
            case WORKING:
                if (cansaço > 50) {
                    estadoAtual = Estado.SLEEPING;
                    System.out.println("Bateu um sono...");
                } else if (fome > 10) {
                    estadoAtual = Estado.EATING;
                    System.out.println("Bateu uma fome...");
                }
                break;

            case EATING:
                if (fome <= 0) {
                    fome = 0;
                    System.out.println("Ufa! Já estou cheio...");
                    estadoAtual = Estado.WORKING;
                    System.out.println("Hora de ir para o trabalho!");
                }
                break;

            case SLEEPING:
                if (cansaço <= 0) {
                    cansaço = 0;
                    if (fome <= 10) {
                        estadoAtual = Estado.WORKING;
                        System.out.println("Hora de ir para o trabalho!");
                    } else {
                        estadoAtual = Estado.EATING;
                        System.out.println("Bateu uma fome...");
                    }
                }
                break;
        }
        //=============================================

        //====== separador visual de ciclos ======
        System.out.println("---------------");
        //========================================
    }
}
