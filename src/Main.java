public class Main {
    public static void main(String[] args) {
        JucaFSM juca = new JucaFSM();
        for (int i = 0; i < 20; i++) {
            juca.tick();
        }
    }
}
