package com.stagefun.demoelasticrabbitmq;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductDao extends ElasticsearchRepository<Product,Long> {

    List<Product> findByTitle(String title);

    List<Product> findByTitle(String title, PageRequest pageRequest);
}

