package com.exemple.dict.repo;

import com.exemple.dict.domain.Dictionary;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DictionaryRepository extends JpaRepository<Dictionary, Long> {
    Dictionary findFirstByType(String type);
}


