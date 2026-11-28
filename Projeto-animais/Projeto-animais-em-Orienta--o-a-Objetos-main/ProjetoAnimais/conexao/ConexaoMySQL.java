package ProjetoAnimais.conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import ProjetoAnimais.excecao.PersistenciaException;

// Abre conexões JDBC com o banco MySQL //
// Requer o driver mysql-connector-j no classpath //
// Configuração padrão (pode ser trocada por variáveis de ambiente): //
//   DB_HOST (localhost), DB_PORT (3306), DB_NAME (animais), DB_USER (root), DB_PASSWORD (vazia) //

public final class ConexaoMySQL {

    private static final String HOST = valor("DB_HOST", "localhost");
    private static final String PORTA = valor("DB_PORT", "3306");
    private static final String BANCO = valor("DB_NAME", "animais");
    private static final String USUARIO = valor("DB_USER", "root");
    private static final String SENHA = valor("DB_PASSWORD", "2906");

    // createDatabaseIfNotExist cria o schema "animais" na primeira execução //
    private static final String URL = "jdbc:mysql://" + HOST + ":" + PORTA + "/" + BANCO
            + "?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true"
            + "&serverTimezone=UTC&characterEncoding=UTF-8";

    private ConexaoMySQL() {
    }

    private static String valor(String variavel, String padrao) {
        String v = System.getenv(variavel);
        return (v == null || v.isEmpty()) ? padrao : v;
    }

    public static Connection abrir() throws SQLException {
        // No MySQL (InnoDB) as chaves estrangeiras já são respeitadas, sem PRAGMA //
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }

    // Cria as tabelas se ainda não existirem (não é uma migration: apenas garante o esquema inicial) //
    public static void criarTabelas() throws PersistenciaException {
        String tabelaTutor = "CREATE TABLE IF NOT EXISTS tutor (" +
                " id       INT AUTO_INCREMENT PRIMARY KEY," +
                " nome     VARCHAR(100) NOT NULL," +
                " telefone VARCHAR(30)" +
                ") ENGINE=InnoDB";

        String tabelaAnimal = "CREATE TABLE IF NOT EXISTS animal (" +
                " id               INT AUTO_INCREMENT PRIMARY KEY," +
                " tutor_id         INT          NOT NULL," +
                " tipo             VARCHAR(20)  NOT NULL," +
                " nome             VARCHAR(100) NOT NULL," +
                " especie          VARCHAR(100) NOT NULL," +
                " idade            INT          NOT NULL," +
                " peso             DOUBLE       NOT NULL," +
                " numero_patas     INT," +
                " producao_leite   DOUBLE," +
                " envergadura_asas DOUBLE," +
                " capacidade_voo   TINYINT(1)," +
                " CONSTRAINT fk_animal_tutor FOREIGN KEY (tutor_id)" +
                "   REFERENCES tutor(id) ON DELETE CASCADE" +
                ") ENGINE=InnoDB";

        try (Connection conexao = abrir(); Statement st = conexao.createStatement()) {
            st.execute(tabelaTutor);
            st.execute(tabelaAnimal);
        } catch (SQLException e) {
            throw new PersistenciaException("Erro ao criar as tabelas do banco", e);
        }
    }
}
