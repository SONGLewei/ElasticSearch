package com.stagefun.demoelasticrabbitmq;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.IndexOperations;

@SpringBootTest
public class SpringDataESIndexTest {

    @Autowired
    private ElasticsearchOperations elasticsearchOperations;

    @Test
    public void createIndex() {
        IndexOperations indexOps = elasticsearchOperations.indexOps(Product.class);

            boolean result = indexOps.create();
            System.out.println("Create index：" + result);

            indexOps.putMapping(indexOps.createMapping());
            System.out.println("images config finished");
    }

    @Test
    public void deleteIndex() {
        IndexOperations indexOps = elasticsearchOperations.indexOps(Product.class);
        boolean flg = indexOps.delete();
        System.out.println("Delete index = " + flg);
    }
}
