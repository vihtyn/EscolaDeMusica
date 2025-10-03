public class SaxofoneExercicio extends Instrumentos {
    private String tipo;

    public SaxofoneExercicio(String nome, String material, String tipo){
        super(nome, material);
        this.tipo = tipo;
    }

    @Override
    public void tocar(){
        System.out.println("Tocando um jazz no "+ super.getNome() + " " + tipo +"...");
        System.out.println("Melodia mais agitada no saxofone. ");
    }
    @Override
    public void afinar(){
        super.afinar();
        System.out.println("Ajustando o saxofone");
    }

    @Override
    public void mostrarInformacoes(){
        super.mostrarInformacoes();
        System.out.println("Tipo: " + tipo);
    }

    public String getTipo() {
        return tipo;
    }
}
