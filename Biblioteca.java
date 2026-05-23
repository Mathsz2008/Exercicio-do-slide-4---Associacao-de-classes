import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private String nome;
    private List<Livro> livros = new ArrayList<>();

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public void mostrarBiblioteca() {

        System.out.println("Biblioteca: " + nome);
        System.out.println();

        for (Livro l : livros) {
            l.mostrarDetalhes();
        }
    }
}