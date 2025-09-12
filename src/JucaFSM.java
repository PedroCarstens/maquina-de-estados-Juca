//==================================
// Classe principal do Juca FSM
//==================================
public class JucaFSM {

    //========== variáveis ==========
    private Estado estadoAtual;
    private int fome;
    private int cansaco;
    //===============================

    //========== construtor ==========
    public JucaFSM() {
        this.estadoAtual = new Working();
        this.fome = 0;
        this.cansaco = 0;
    }
    //===============================

    //=========== Atualiza estado ============
    public void tick() {
        estadoAtual.tick(this);
    }
    //========================================

    //=========== Getters e Setters ==========
    public int getFome() { return fome; }
    public void setFome(int fome) { this.fome = fome; }

    public int getCansaco() { return cansaco; }
    public void setCansaco(int cansaco) { this.cansaco = cansaco; }

    public void setEstado(Estado novoEstado) {
        this.estadoAtual = novoEstado;
    }
    //========================================
}
