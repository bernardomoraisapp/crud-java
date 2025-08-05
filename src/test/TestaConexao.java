package test;

import connection.ConexaoMySQL;
import java.sql.Connection;

public class TestaConexao {
    public static void main(String[] args) {
        ConexaoMySQL c = new ConexaoMySQL();
        Connection instance = ConexaoMySQL.getInstance();
        System.out.println(instance);
    }
}
