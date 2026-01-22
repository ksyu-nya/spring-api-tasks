package com.example.demo.repository;

import com.example.demo.models.Item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.JdbcTemplate;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class ItemRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<Item> itemRowMapper = (rs, rowNum) -> {
        Item item = new Item();
        item.setId(rs.getLong("id"));
        item.setTitle(rs.getString("title"));
        item.setDescription(rs.getString("description"));
        item.setDifficulty(rs.getInt("difficulty"));
        return item;
    };

    public Item save(Item item) {
        if (item.getId() == null) {
            return insert(item);
        } else {
            return update(item);
        }
    }

    private Item insert(Item item) {
        String sql = "INSERT INTO items (title, description, difficulty) " + "VALUES(?,?,?) RETURNING id";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, item.getTitle());
            ps.setString(2, item.getDescription());
            ps.setInt(3, item.getDifficulty());
            return ps;
        }, keyHolder);

        if (keyHolder.getKey() != null) {
            item.setId(keyHolder.getKey().longValue());
        }
        return item;
    }

    private Item update(Item item) {
        String sql = "UPDATE items SET title = ?, description = ?, difficulty = ? WHERE id = ?";
        jdbcTemplate.update(sql,
                item.getTitle(),
                item.getDescription(),
                item.getDifficulty(),
                item.getId());
        return item;
    }

    public Optional<Item> findById(Long id) {
        String sql = "SELECT * FROM items WHERE id = ?";

        try {
            Item item = jdbcTemplate.queryForObject(sql, itemRowMapper, id);
            return Optional.ofNullable(item);
        } catch (EmptyResultDataAccessException ex) {
            return Optional.empty();
        }
    }

    public List<Item> findAll() {
        String sql = "SELECT * FROM items";
        return jdbcTemplate.query(sql, itemRowMapper);
    }

    public boolean deleteById(Long id) {
        String sql = "DELETE FROM items WHERE id = ?";
        int rowsAffected = jdbcTemplate.update(sql, id);
        return rowsAffected > 0;
    }
}
