import javax.imageio.stream.MemoryCacheImageOutputStream;

public class EscolaMusical {
    public static void main(String[] args) {

        System.out.println("Inicar a orquestra");

        Instrumentos[] banda = new Instrumentos[4];

        banda[0] = new ViolaoExercicio("gibson","madeira",6 );
        banda[1] = new PianoExercios("Piano básico", "madeira", 90);
        banda[2]= new SaxofoneExercicio("Saxofone do lula molusco", "metal", "Baixo");
        banda[3] = new BateriaExercicio("Bateria top", "metal e madeira", 9);

        EscolaMusical escola = new EscolaMusical();
        escola.apresentar(banda);
        escola.contarInstrumentosPorTipo(banda);

    }
    public void apresentar(Instrumentos[] banda){
        System.out.println("=============A Banda Vai tocar=================");

        System.out.println("---------Afinação dos Instrumentos-----------\n");
        for (Instrumentos instrumentos : banda){
            instrumentos.afinar();
        }

        System.out.println("---------- Isntrumentos Começaram a tocar------------");
        for (Instrumentos instrumentos: banda){
            instrumentos.tocar();
        }
        System.out.println("------------ Mostrando as Informacoes ----------------------");
        for (int i = 0 ; i < banda.length; i++){
            System.out.println("Instrumento musical " + ( i + 1) + " : ");
            banda[i].mostrarInformacoes();
            System.out.println();
        }
    }

    public void contarInstrumentosPorTipo(Instrumentos[] instrumentos){
        System.out.println("=============Estatistica da Orquestra======================");

        int violoes = 0 ,pianos = 0, saxofones = 0, baterias = 0, outros = 0;

        for (Instrumentos instrumento : instrumentos){
            if (instrumento instanceof ViolaoExercicio){
                violoes++;
            }
            if (instrumento instanceof PianoExercios){
                pianos++;
            }
            if (instrumento instanceof SaxofoneExercicio){
                saxofones++;
            }
            if (instrumento instanceof BateriaExercicio){
                baterias++;
            }
            else {
                outros++;
            }
        }

        System.out.println("Total de instrumentos: " + instrumentos.length);
        System.out.println("Violões: " + violoes);
        System.out.println("Saxfones: " + saxofones);
        System.out.println("Baterias: " + baterias);
        System.out.println("Pianos: " + pianos);
        System.out.println("Outros: " + outros);
    }
}