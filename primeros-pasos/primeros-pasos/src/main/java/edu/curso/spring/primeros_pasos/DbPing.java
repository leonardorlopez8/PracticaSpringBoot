package edu.curso.spring.primeros_pasos;

import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DbPing implements CommandLineRunner {
    private final JdbcTemplate jdbc;
    public DbPing(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    @Override public void run(String... args) {
        Integer one = jdbc.queryForObject("SELECT 1", Integer.class);
        System.out.println("DB OK -> " + one);
    }
}
