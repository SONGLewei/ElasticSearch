package com.stagefun.demoelasticrabbitmq;

import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.index.query.TermQueryBuilder;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootTest
public class SpringDataESSearchTest {

    @Autowired
    private ProductDao productDao;

    @Test
    public void termQuery(){
        List<Product> products = productDao.findByTitle("Xiaomi");

        for (Product product : products) {
            System.out.println("Res TermQuery : " + product);
        }
    }

    @Test
    public void termQueryByPage(){
        Sort sort = Sort.by(Sort.Direction.DESC,"id");
        int currentPage = 0;
        int pageSize = 5;

        PageRequest pageRequest = PageRequest.of(currentPage,pageSize,sort);

        List<Product> products = productDao.findByTitle("Xiaomi", pageRequest);

        for (Product product : products){
            System.out.println("termQueryByPage : " + product);
        }

    }


}
