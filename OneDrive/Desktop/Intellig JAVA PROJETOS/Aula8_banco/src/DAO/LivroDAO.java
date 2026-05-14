package DAO;

import Interface.IDAO;
import Interface.ILivroDAO;
import Model.Livro;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

//public class LivroDAO implements IDAO<Livro, Integer> {
    public class LivroDAO implements ILivroDAO {

    private static final String DEFAULT_URL = "jdbc:postgresql://localhost:5433/biblioteca";
    private static final String URL = System.getProperty("db.url", DEFAULT_URL);
    private static final String USER = System.getProperty("db.user", "usuario_teste");
    private static final String PWD = System.getProperty("db.password", "1234");

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(
                    "Driver JDBC do PostgreSQL nao encontrado no classpath. " +
                            "Adicione o arquivo postgresql-*.jar nas dependencias do modulo.",
                    e
            );
        }
    }

    @Override
    public void salvar(Livro livro) throws SQLException {
        String sql = "INSERT INTO livro (titulo, autor, ano_publicacao, disponivel) VALUES (?, ?, ?, ?)";

        try (Connection c = DriverManager.getConnection(URL, USER, PWD);
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, livro.getTitulo());
            ps.setString(2, livro.getAutor());
            ps.setInt(3, livro.getAnoPublicacao());
            ps.setBoolean(4, livro.isDisponivel());
            ps.executeUpdate();
        }
    }

    @Override
    public Livro buscarPorId(Integer id) throws SQLException {
        String sql = "SELECT id, titulo, autor, ano_publicacao, disponivel FROM livro WHERE id = ?";

        try (Connection c = DriverManager.getConnection(URL, USER, PWD);
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Livro(
                            rs.getInt("id"),
                            rs.getString("titulo"),
                            rs.getString("autor"),
                            rs.getInt("ano_publicacao"),
                            rs.getBoolean("disponivel")
                    );
                }
            }
        }

        return null;
    }

    @Override
    public List<Livro> listarTodos() throws SQLException {
        String sql = "SELECT id, titulo, autor, ano_publicacao, disponivel FROM livro ORDER BY titulo";
        List<Livro> livros = new ArrayList<>();

        try (Connection c = DriverManager.getConnection(URL, USER, PWD);
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                livros.add(new Livro(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getInt("ano_publicacao"),
                        rs.getBoolean("disponivel")
                ));
            }
        }

        return livros;
    }

    @Override
    public void atualizar(Livro livro) throws SQLException {
        String sql = "UPDATE livro SET titulo = ?, autor = ?, ano_publicacao = ?, disponivel = ? WHERE id = ?";

        try (Connection c = DriverManager.getConnection(URL, USER, PWD);
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, livro.getTitulo());
            ps.setString(2, livro.getAutor());
            ps.setInt(3, livro.getAnoPublicacao());
            ps.setBoolean(4, livro.isDisponivel());
            ps.setInt(5, livro.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void excluir(Integer id) throws SQLException {
        String sql = "DELETE FROM livro WHERE id = ?";

        try (Connection c = DriverManager.getConnection(URL, USER, PWD);
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public List<Livro> buscarPorAutor(String autor) throws SQLException {
        String sql = "SELECT id, titulo, autor, ano_publicacao, disponivel FROM livro WHERE autor ILIKE ? ORDER BY titulo";
        List<Livro> livros = new ArrayList<>();

        try (Connection c = DriverManager.getConnection(URL, USER, PWD);
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, "%" + autor + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    livros.add(new Livro(
                            rs.getInt("id"),
                            rs.getString("titulo"),
                            rs.getString("autor"),
                            rs.getInt("ano_publicacao"),
                            rs.getBoolean("disponivel")
                    ));
                }
            }
        }

        return livros;
    }

    public String gerarEstatisticas() throws SQLException {
        String sql = "SELECT COUNT(*) AS total, " +
                "SUM(CASE WHEN disponivel = true THEN 1 ELSE 0 END) AS disponiveis " +
                "FROM livro";

        try (Connection c = DriverManager.getConnection(URL, USER, PWD);
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                int total = rs.getInt("total");
                int disponiveis = rs.getInt("disponiveis");
                int indisponiveis = total - disponiveis;

                return String.format(
                        "Total: %d livros | Disponiveis: %d | Indisponiveis: %d",
                        total,
                        disponiveis,
                        indisponiveis
                );
            }
        }

        return "Sem dados";
    }
}
