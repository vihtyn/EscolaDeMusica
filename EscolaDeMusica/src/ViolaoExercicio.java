public class ViolaoExercicio extends Instrumentos {
    private int numeroCordas;

    public ViolaoExercicio (String nome, String material, int numeroCordas){
        super(nome, material);
        this.numeroCordas = numeroCordas;
    }

    @Override
    public void tocar() {
        System.out.println("Tocando notas suaves no "+ nome + " com "+ numeroCordas +"cordas");
        System.out.println("Dedilhando com estilo");
    }
    @Override
    public void afinar(){
        super.afinar();
        System.out.println("Afinando as "+numeroCordas+" cordas");
    }

    @Override
    public void mostrarInformacoes(){
        super.mostrarInformacoes();
        System.out.println("Numero de cordas: "+numeroCordas);
    }

    public int getNumeroCordas() {
        return numeroCordas;
    }
}
