public class Main {
    public static void main(String[] args) {

        RegistroDisquera departamentoMarketing = RegistroDisquera.getInstance();
        RegistroDisquera departamentoProduccion = RegistroDisquera.getInstance();

        departamentoMarketing.registrarArtista("Dua Lipa");
        departamentoMarketing.registrarArtista("The Weeknd");
        departamentoProduccion.registrarArtista("Rosalía");
        //Puro artista de calidad y no mamadas
        departamentoProduccion.registrarArtista("Cult Member");
        departamentoProduccion.registrarArtista("Mass of the Fermenting Dregs");
        departamentoProduccion.registrarArtista("Mia Martina");
        departamentoProduccion.registrarArtista("Outkast");
        departamentoProduccion.registrarArtista("Lonown");
        departamentoProduccion.registrarArtista("Lex Armani");
        departamentoProduccion.registrarArtista("Halcali");
        departamentoProduccion.registrarArtista("Stakillaz");
        departamentoProduccion.registrarArtista("Inoha");

        departamentoProduccion.mostrarArtistas();

        System.out.println(departamentoMarketing == departamentoProduccion);
    }
}