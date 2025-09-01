package com.kot.testkot.controller

import com.kot.testkot.product.Product
import com.kot.testkot.repository.ProductRepository
import jakarta.servlet.http.HttpServletRequest
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.*

@Controller
class ProductController(private val repo: ProductRepository) {

    @GetMapping("/")
    fun home(model: Model, request: HttpServletRequest): String {
        model.addAttribute("products", repo.findAll())
        return "index"
    }

    @GetMapping("/products")
    fun getProducts(model: Model): String {
        model.addAttribute("products", repo.findAll())
        return "fragments/productTable :: table"
    }

    @GetMapping("/search")
    fun searchProducts(@RequestParam q: String, model: Model): String {
        val results = repo.findAll().filter { it.title.contains(q, ignoreCase = true) }
        model.addAttribute("products", results)
        return "fragments/productTable :: table"
    }

    @GetMapping("/products/update/{id}")
    fun showUpdateForm(@PathVariable id: Long, model: Model): String {
        val product = repo.findById(id) ?: throw IllegalArgumentException("Invalid product id: $id")
        model.addAttribute("product", product)
        return "update"
    }

    @PostMapping("/add")
    fun addProduct(
        @RequestParam title: String,
        @RequestParam price: String,
        @RequestParam vendor: String,
        model: Model
    ): String {
        repo.save(Product(title = title, price = price.toBigDecimal(), vendor = vendor, jsonData = "{}"))
        model.addAttribute("products", repo.findAll())
        return "fragments/productTable :: table"
    }

    @PostMapping("/products/update/{id}")
    fun updateProduct(
        @PathVariable id: Long,
        @RequestParam title: String,
        @RequestParam price: String,
        @RequestParam vendor: String
    ): String {
        val product = repo.findById(id) ?: throw IllegalArgumentException("Invalid product id: $id")
        product.title = title
        product.price = price.toBigDecimal()
        product.vendor = vendor

        repo.update(product)

        return "redirect:/"
    }


    @DeleteMapping("/delete/{id}")
    @ResponseBody
    fun deleteProduct(@PathVariable id: Long) {
        repo.deleteById(id)
    }

}