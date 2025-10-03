public class BateriaExercicio extends Instrumentos{

    private int numeroPecas;

    public BateriaExercicio(String nome, String material, int numeroPecas){
        super(nome, material);
        this.numeroPecas = numeroPecas;
    }

    @Override
    public void tocar(){
        System.out.println("Tocando o rotimo com a "+nome+" com "+numeroPecas+" pecas");
        System.out.println("Bom! Tas! Bomm!");
    }

    @Override
    public void afinar(){
        super.afinar();
        System.out.println("Afiando a " +nome );
    }

    @Override
    public void mostrarInformacoes(){
        super.mostrarInformacoes();
        System.out.println("Numero de pecas: " + numeroPecas);
    }

    public int getNumeroPecas(){
        return numeroPecas;
    }
}
