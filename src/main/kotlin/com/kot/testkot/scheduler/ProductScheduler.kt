package com.kot.testkot.scheduler

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.kot.testkot.product.Product
import com.kot.testkot.repository.ProductRepository
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Service
import org.springframework.web.client.RestTemplate

@Service
class ProductScheduler(private val repo: ProductRepository) {

    private val restTemplate = RestTemplate()
    private val objectMapper = jacksonObjectMapper()

    @Scheduled(initialDelay = 0, fixedRate = 86400000)
    fun fetchProducts() {
        val url = "https://famme.no/products.json"
        val response = restTemplate.getForObject(url, Map::class.java) ?: return

        val productsList = (response["products"] as List<Map<String, Any>>)
            .take(50)
            .map {
                val variants = it["variants"] as List<Map<String, Any>>
                Product(
                    title = it["title"] as String,
                    price = (variants[0]["price"] as String).toBigDecimal(),
                    vendor = it["vendor"] as String,
                    jsonData = objectMapper.writeValueAsString(it)
                )
            }

        productsList.forEach { repo.save(it) }
    }
}