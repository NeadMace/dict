package com.exemple.dict.repo;

import com.exemple.dict.domain.Entry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EntryRepository extends JpaRepository<Entry, Long> {
    List<Entry> findByDictionaryId(Long dictionaryId);
    List<Entry> findByDictionaryIdAndEntryKeyContainingIgnoreCase(Long dictionaryId, String key);
    List<Entry> findByEntryKeyContainingIgnoreCaseOrEntryValueContainingIgnoreCase(String key, String value);
}


