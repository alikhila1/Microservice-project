package com.levi.microservicedemo.repository;

import com.levi.microservicedemo.domain.PcPortable;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PcPortableRepository extends MongoRepository<PcPortable, String> {

    List<PcPortable> findByType(String type);
    List<PcPortable> findByMarque(String marque);

}
