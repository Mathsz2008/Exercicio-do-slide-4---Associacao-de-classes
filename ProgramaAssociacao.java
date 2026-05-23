public class ProgramaAssociacao {

    public static void main(String[] args) {

        Autor autor = new Autor();
        autor.setNome("Rayara Cosmica e Silva");

        Capitulo cap1 = new Capitulo();
        cap1.setTitulo("Capítulo 1 - O início");

        Capitulo cap2 = new Capitulo();
        cap2.setTitulo("Capítulo 2 - Desenvolvimento");

        Livro livro = new Livro();
        livro.setTitulo("Você Acredita Em Estrelas?");
        livro.setAutor(autor);

        livro.adicionarCapitulo(cap1);
        livro.adicionarCapitulo(cap2);

        Biblioteca biblioteca = new Biblioteca();
        biblioteca.setNome("Biblioteca Santanense");

        biblioteca.adicionarLivro(livro);

        biblioteca.mostrarBiblioteca();
    }
}