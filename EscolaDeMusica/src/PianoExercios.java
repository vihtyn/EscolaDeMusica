public class PianoExercios extends Instrumentos{
    private int numeroTecla;

    public PianoExercios(String nome, String material, int numeroTeclas){
        super(nome, material);
        this.numeroTecla = numeroTeclas;
    }

    @Override
    public void tocar(){
        System.out.println("Tocando no " + nome + " com " +numeroTecla+ "teclas");
        System.out.println("Tocando musica classica");
    }

    @Override
    public void afinar(){
        super.afinar();
        System.out.println("Afinando o piano");
    }

    @Override
    public void mostrarInformacoes(){
        super.mostrarInformacoes();
        System.out.println("Numero de teclas: "+numeroTecla);
    }
    public int getNumeroTecla() {
        return numeroTecla;
    }
}
