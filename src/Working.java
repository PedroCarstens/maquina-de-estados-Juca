//==================================
// Estado: Trabalhando
//==================================
public class Working implements Estado {

    //=========== Atualiza estado ============
    @Override
    public void tick(JucaFSM juca) {
        //====== atualiza variáveis ======
        juca.setFome(juca.getFome() + 2);
        juca.setCansaco(juca.getCansaco() + 5);
        //================================

        System.out.println("Trabalhando...");
        System.out.println("Fome: " + juca.getFome());
        System.out.println("Cansaço: " + juca.getCansaco());

        //====== lógica de transição ======
        if (juca.getCansaco() > 50) {
            System.out.println("Bateu um sono...");
            juca.setEstado(new Sleeping());
        } else if (juca.getFome() > 10) {
            System.out.println("Bateu uma fome...");
            juca.setEstado(new Eating());
        }
        //==================================

        System.out.println("---------------");
    }
    //=========================================
}
