package com.levi.microservicedemo.service;

import com.levi.microservicedemo.domain.PcPortable;
import com.levi.microservicedemo.repository.PcPortableRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class PcPortableService {

    @Autowired
    PcPortableRepository pcPortableRepository;

    public PcPortable getPcPortableById(String id) {
        log.info("Getting PcPortable {} from the repository.", id);

        Optional<PcPortable> optionalPcPortable = pcPortableRepository.findById(id);

        PcPortable pcPortable = optionalPcPortable.get();
        log.info("Found PcPortable with title '{}' and id {}", pcPortable.getTitle(), id);
        return pcPortable;
    }

    public List<PcPortable> getPcPortableByType(String type) {
        log.info("Getting PcPortables of type '{}' from the repository.", type);

        List<PcPortable> pcPortableList = pcPortableRepository.findByType(type);

        if (CollectionUtils.isEmpty(pcPortableList)) {
            log.info("No PcPortables found of type '{}'", type);
            return new ArrayList<>();
        }
        log.info("Found {} PcPortables of type '{}'", pcPortableList.size(), type);
        return pcPortableList;
    }

    public List<PcPortable> getPcPortableByMarque(String marque) {
        log.info("Getting PcPortables of marque '{}' from the repository.", marque);

        List<PcPortable> pcPortableList = pcPortableRepository.findByMarque(marque);

        if (CollectionUtils.isEmpty(pcPortableList)) {
            log.info("No PcPortables found of marque '{}'", marque);
            return new ArrayList<>();
        }
        log.info("Found {} PcPortables of marque '{}'", pcPortableList.size(), marque);
        return pcPortableList;
    }

    public PcPortable addPcPortable(PcPortable pcPortable) {
        log.info("Adding PcPortable '{}' to database", pcPortable.getTitle());
        PcPortable newPcPortable = pcPortableRepository.insert(pcPortable);
        log.info("Added PcPortable '{}' successfully", newPcPortable.getTitle());
        return newPcPortable;
    }
}
