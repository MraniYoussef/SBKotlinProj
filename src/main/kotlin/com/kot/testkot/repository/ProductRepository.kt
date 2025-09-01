package com.kot.testkot.repository

import com.kot.testkot.product.Product
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.jdbc.core.RowMapper
import org.springframework.stereotype.Repository

@Repository
class ProductRepository(private val jdbcTemplate: JdbcTemplate) {

    private val rowMapper = RowMapper { rs, _ ->
        Product(
            id = rs.getLong("id"),
            title = rs.getString("title"),
            price = rs.getBigDecimal("price"),
            vendor = rs.getString("vendor"),
            jsonData = rs.getString("json_data")
        )
    }

    fun findAll(): List<Product> =
        jdbcTemplate.query("SELECT id, title, price, vendor, json_data FROM products ORDER BY id", rowMapper)

    fun save(product: Product) {
        jdbcTemplate.update(
            "INSERT INTO products (title, price, vendor, json_data) VALUES (?, ?, ?, ?::jsonb)",
            product.title, product.price, product.vendor, product.jsonData
        )
    }

    fun deleteById(id: Long) {
        jdbcTemplate.update("DELETE FROM products WHERE id = ?", id)
    }

    fun findByTitleContainingIgnoreCase(title: String): List<Product> =
        jdbcTemplate.query(
            "SELECT id, title, price, vendor, json_data FROM products WHERE LOWER(title) LIKE LOWER(?) ORDER BY id",
            rowMapper,
            "%$title%"
        )

    fun findById(id: Long): Product? =
        jdbcTemplate.query(
            "SELECT id, title, price, vendor, json_data FROM products WHERE id = ?",
            rowMapper,
            id
        ).firstOrNull()

    fun update(product: Product) {
        jdbcTemplate.update(
            "UPDATE products SET title = ?, price = ?, vendor = ?, json_data = ?::jsonb WHERE id = ?",
            product.title, product.price, product.vendor, product.jsonData, product.id
        )
    }

}