package com.levi.microservicedemo.controller;

import com.levi.microservicedemo.domain.PcPortable;
import com.levi.microservicedemo.service.PcPortableService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@Slf4j
public class GraphQLPcPortableController {

    @Autowired
    PcPortableService pcPortableService;

    @QueryMapping
    public PcPortable pcPortableById(@Argument String id) {
        log.info("Querying PcPortable in GraphQL Server by id {}", id);
        PcPortable pcPortable = pcPortableService.getPcPortableById(id);
        return pcPortable;
    }

    @QueryMapping
    public List<PcPortable> pcPortableByType(@Argument String type) {
        log.info("Querying PcPortables in GraphQL Server by type '{}'", type);
        List<PcPortable> pcPortables = pcPortableService.getPcPortableByType(type);
        return pcPortables;
    }

    @QueryMapping
    public List<PcPortable> pcPortableByMarque(@Argument String marque) {
        log.info("Querying PcPortables in GraphQL Server by marque '{}'", marque);
        List<PcPortable> pcPortables = pcPortableService.getPcPortableByMarque(marque);
        return pcPortables;
    }

    @MutationMapping
    public PcPortable addPcPortable(
            @Argument String type,
            @Argument String reference,
            @Argument String title,
            @Argument String description,
            @Argument String link,
            @Argument String price,
            @Argument String marque) {

        PcPortable pcPortable = new PcPortable();
        pcPortable.setId(UUID.randomUUID().toString());
        pcPortable.setType(type);
        pcPortable.setReference(reference);
        pcPortable.setTitle(title);
        pcPortable.setDescription(description);
        pcPortable.setLink(link);
        pcPortable.setPrice(price);
        pcPortable.setMarque(marque);

        pcPortableService.addPcPortable(pcPortable);

        return pcPortable;
    }
}
