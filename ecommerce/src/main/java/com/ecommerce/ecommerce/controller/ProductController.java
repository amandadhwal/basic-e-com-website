package com.ecommerce.ecommerce.controller;

import com.ecommerce.ecommerce.model.Product;
import com.ecommerce.ecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProducts(){
        return new ResponseEntity<>(productService.getAllProdcuts(),HttpStatus.ACCEPTED);
    }
    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id){
        Product product = productService.getProductById(id);
        if(product!=null)
        {
            return new ResponseEntity<>(product,HttpStatus.OK);
        }else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getImageByProductId(@PathVariable int productId)
    {
        Product product=productService.getProductById(productId);
        if(product.getId()>0)
        {
            return new ResponseEntity<>(product.getImageData(),HttpStatus.OK);

        }else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping(value = "/product",consumes = "multipart/form-data")
    public ResponseEntity<?> addProduct(@RequestPart("product") Product product , @RequestPart("imageFile") MultipartFile imageFile)
    {
//        Product savedProduct= null;
        try {
            Product savedProduct = productService.addProduct(product,imageFile);
            return new ResponseEntity<>(savedProduct,HttpStatus.CREATED);
        } catch (IOException e) {
           return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    //update
    @PutMapping("/product/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable int id, @RequestPart("product") Product product, @RequestPart("imageFile") MultipartFile imageFile)
    {
//       Product updateProduct =null;
       try{
           Product updateProduct=productService.updateProduct(product,imageFile);
           return new ResponseEntity<>("update",HttpStatus.OK);
       }catch(IOException e)
       {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
       }
    }

    //delete
    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id)
    {
        try{
            Product product= productService.getProductById(id);
            if(product != null)
            {
                productService.deleteProduct(id);
                return new ResponseEntity<>("delete successfully",HttpStatus.OK);

            }else
            {
                return  new ResponseEntity<>("Product not found",HttpStatus.NOT_FOUND);
            }
        }catch(Exception e)
        {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }

    //search
    @GetMapping("/product/search")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword)
    {
        List<Product> products= productService.searchProduct(keyword);
        System.out.println("searching keyword"+keyword);
        return  new ResponseEntity<>(products,HttpStatus.OK);
    }
}
