public class Working implements Estado {
    @Override
    public void tick(JucaFSM juca) {
        juca.setFome(juca.getFome() + 2);
        juca.setCansaco(juca.getCansaco() + 5);
        System.out.println("Trabalhando...");
        System.out.println("Fome: " + juca.getFome());
        System.out.println("Cansaço: " + juca.getCansaco());

        if (juca.getCansaco() > 50) {
            System.out.println("Bateu um sono...");
            juca.setEstado(new Sleeping());
        } else if (juca.getFome() > 10) {
            System.out.println("Bateu uma fome...");
            juca.setEstado(new Eating());
        }
        System.out.println("---------------");
    }
}
