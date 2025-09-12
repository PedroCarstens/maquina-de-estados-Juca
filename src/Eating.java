//==================================
// Estado: Comendo
//==================================
public class Eating implements Estado {

    //=========== Atualiza estado ============
    @Override
    public void tick(JucaFSM juca) {
        //====== atualiza variáveis ======
        juca.setFome(juca.getFome() - 5);
        juca.setFome(Math.max(juca.getFome(), 0));
        //================================

        System.out.println("Comendo...");
        System.out.println("Fome: " + juca.getFome());
        System.out.println("Cansaço: " + juca.getCansaco());

        //====== lógica de transição ======
        if (juca.getFome() <= 0) {
            System.out.println("Ufa! Já estou cheio...");
            juca.setEstado(new Working());
            System.out.println("Hora de ir para o trabalho!");
        }
        //==================================

        System.out.println("---------------");
    }
    //=========================================
}
