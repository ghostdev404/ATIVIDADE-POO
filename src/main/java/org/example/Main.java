public class Main {

    public static void main(String[] args) {

        BibliotecaController controller = new BibliotecaController();

        controller.adicionarLivro(
                "Dom Casmurro",
                "Machado de Assis"
        );

        controller.adicionarLivro(
                "O Pequeno Príncipe",
                "Antoine de Saint-Exupéry"
        );

        controller.mostrarLivros();
    }
}