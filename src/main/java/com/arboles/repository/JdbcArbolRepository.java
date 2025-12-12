package com.arboles.repository;

import com.arboles.model.Arbol;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcArbolRepository implements ArbolRepository {

    private final JdbcTemplate jdbc;

    public JdbcArbolRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static class ArbolMapper implements RowMapper<Arbol> {
        @Override
        public Arbol mapRow(ResultSet rs, int rowNum) throws SQLException {
            Arbol a = new Arbol();
            a.setId(rs.getInt("id"));
            a.setNombreComun(rs.getString("nombre_comun"));
            a.setTipoFlor(rs.getString("tipo_flor"));
            a.setDurezaMadera(rs.getString("dureza_madera"));
            BigDecimal alt = rs.getBigDecimal("altura_promedio");
            a.setAlturaPromedio(alt != null ? alt.doubleValue() : null);
            a.setImagen(rs.getString("imagen"));
            return a;
        }
    }

    @Override
    public List<Arbol> findAll() {
        String sql = "SELECT id, nombre_comun, tipo_flor, dureza_madera, altura_promedio, imagen " +
                     "FROM arbol ORDER BY id DESC";
        return jdbc.query(sql, new ArbolMapper());
    }

    @Override
    public Optional<Arbol> findById(int id) {
        String sql = "SELECT id, nombre_comun, tipo_flor, dureza_madera, altura_promedio, imagen " +
                     "FROM arbol WHERE id = ?";
        List<Arbol> r = jdbc.query(sql, new ArbolMapper(), id);
        return r.isEmpty() ? Optional.empty() : Optional.of(r.get(0));
    }

    @Override
    public int save(Arbol a) {
        String sql = "INSERT INTO arbol (nombre_comun, tipo_flor, dureza_madera, altura_promedio, imagen) " +
                     "VALUES (?,?,?,?,?)";
        return jdbc.update(sql,
                a.getNombreComun(),
                a.getTipoFlor(),
                a.getDurezaMadera(),
                a.getAlturaPromedio(),
                a.getImagen());
    }

    @Override
    public int update(Arbol a) {
        String sql = "UPDATE arbol SET nombre_comun=?, tipo_flor=?, dureza_madera=?, altura_promedio=?, imagen=? " +
                     "WHERE id=?";
        return jdbc.update(sql,
                a.getNombreComun(),
                a.getTipoFlor(),
                a.getDurezaMadera(),
                a.getAlturaPromedio(),
                a.getImagen(),
                a.getId());
    }

    @Override
    public int delete(int id) {
        String sql = "DELETE FROM arbol WHERE id = ?";
        return jdbc.update(sql, id);
    }
}
