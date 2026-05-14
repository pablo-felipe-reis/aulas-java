package Interface;

import Model.Livro;

import java.util.List;

public interface ILivroDAO {
    void salvar(Livro entidade) throws Exception;

    Livro buscarPorId(Integer id) throws Exception;

    List<Livro> listarTodos() throws Exception;

    void atualizar(Livro entidade) throws Exception;

    void excluir(Integer id) throws Exception;
}
