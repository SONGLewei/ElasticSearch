package com.stagefun.demoelasticrabbitmq;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class SpringDataESProductDaoTest {

    @Autowired
    private ProductDao productDao;

    @Test
    public void save(){
        Product product = new Product();
        product.setId(2L);
        product.setTitle("HuaWei");
        product.setCategory("phone");
        product.setPrice(2999.0);
        product.setImages("http://www.atguigu/hw.jpg");
        productDao.save(product);
    }

    @Test
    public void update(){
        Product product = new Product();
        product.setId(2L);
        product.setTitle("Xiaomi");
        product.setCategory("phone");
        product.setPrice(9999.0);
        product.setImages("http://www.atguigu/xm.jpg");
        productDao.save(product);
    }

    @Test
    public void findById(){
        Product product = productDao.findById(1L).get();
        System.out.println("Res of findById : "+product);
    }

    @Test
    public void findAll(){
        Iterable<Product> products = productDao.findAll();
        for (Product product:products){
            System.out.println("Res of findAll : " + product);
        }
    }

    @Test
    public void delete(){
        Product product = new Product();
        product.setId(2L);
        productDao.delete(product);
    }

    @Test
    public void saveAll(){
        List<Product> productList = new ArrayList<>();

        for (int i = 0; i<10; i++){
            Product product = new Product();
            product.setId(Long.valueOf(i));
            product.setTitle("[" +i+ "] Xiaomi Phone");
            product.setCategory("Phone");
            product.setPrice(1999.0+i);
            product.setImages("http://www.atquiqu/xm.jpg");
            productList.add(product);
        }

        productDao.saveAll(productList);
    }

    @Test
    public void findByPageable(){
        Sort sort = Sort.by(Sort.Direction.DESC,"id");
        int from = 0;
        int size = 5;

        PageRequest pageRequest = PageRequest.of(from,size,sort);

        Page<Product> productPage = productDao.findAll(pageRequest);

        for (Product product : productPage.getContent()){
            System.out.println("Find By Pageable : "+product);
        }

    }

}
