public class Eating implements Estado {
    @Override
    public void tick(JucaFSM juca) {
        juca.setFome(juca.getFome() - 5);
        System.out.println("Comendo...");
        juca.setFome(Math.max(juca.getFome(), 0));
        System.out.println("Fome: " + juca.getFome());
        System.out.println("Cansaço: " + juca.getCansaco());

        if (juca.getFome() <= 0) {
            System.out.println("Ufa! Já estou cheio...");
            juca.setEstado(new Working());
            System.out.println("Hora de ir para o trabalho!");
        }
        System.out.println("---------------");
    }
}
