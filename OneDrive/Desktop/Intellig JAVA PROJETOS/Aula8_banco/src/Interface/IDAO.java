package Interface;

import java.util.List;

public interface IDAO<T, ID> {

    void salvar(T entidade) throws Exception;

    T buscarPorId(ID id) throws Exception;

    List<T> listarTodos() throws Exception;

    void atualizar(T entidade) throws Exception;

    void excluir(ID id) throws Exception;
}
