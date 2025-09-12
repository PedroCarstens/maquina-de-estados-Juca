public class Sleeping implements Estado {
    @Override
    public void tick(JucaFSM juca) {

        juca.setFome(juca.getFome() + 1);
        juca.setCansaco(juca.getCansaco() - 10);
        System.out.println("Dormindo...");
        juca.setFome(Math.max(juca.getFome(), 0));
        juca.setCansaco(Math.max(juca.getCansaco(), 0));
        System.out.println("Fome: " + juca.getFome());
        System.out.println("Cansaço: " + juca.getCansaco());

        if (juca.getCansaco() <= 0) {
            if (juca.getFome() <= 10) {
                juca.setEstado(new Working());
                System.out.println("Hora de ir para o trabalho!");
            } else {
                juca.setEstado(new Eating());
                System.out.println("Bateu uma fome...");
            }
        }
        System.out.println("---------------");
    }
}
