package com.exemple.dict.service;

import com.exemple.dict.domain.Dictionary;
import com.exemple.dict.domain.Entry;
import com.exemple.dict.repo.DictionaryRepository;
import com.exemple.dict.repo.EntryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AppService {
    private final DictionaryRepository dictionaryRepository;
    private final EntryRepository entryRepository;

    public AppService(DictionaryRepository dictionaryRepository, EntryRepository entryRepository) {
        this.dictionaryRepository = dictionaryRepository;
        this.entryRepository = entryRepository;
    }

    public Dictionary createDictionary(String type) {
        Dictionary d = new Dictionary();
        d.setType(type);
        return dictionaryRepository.save(d);
    }

    public List<Dictionary> listDictionaries() { return dictionaryRepository.findAll(); }

    public Entry addValue(Long dictId, String key, String value) {
        validateKey(dictId, key);
        Entry e = new Entry();
        e.setDictionaryId(dictId);
        e.setKey(key);
        e.setValue(value);
        return entryRepository.save(e);
    }

    public void deleteEntry(Long entryId) { entryRepository.deleteById(entryId); }

    public List<Entry> search(Long dictId, String q) {
        if (dictId != null) return entryRepository.findByDictionaryIdAndEntryKeyContainingIgnoreCase(dictId, q);
        return entryRepository.findByEntryKeyContainingIgnoreCaseOrEntryValueContainingIgnoreCase(q, q);
    }

    private void validateKey(Long dictId, String key) {
        Dictionary d = dictionaryRepository.findById(dictId).orElseThrow();
        if ("NUM".equalsIgnoreCase(d.getType()) && !key.matches("[0-9]{5}")) {
            throw new IllegalArgumentException("Key must be 5 digits for NUM dictionary");
        }
        if ("SYMB".equalsIgnoreCase(d.getType()) && !key.matches("[a-zA-Z]{4}")) {
            throw new IllegalArgumentException("Key must be 4 letters for SYMB dictionary");
        }
    }

    public List<Entry> listEntries(Long dictId) {
        return entryRepository.findByDictionaryId(dictId);
    }

    public Entry updateEntry(Long entryId, String newValue) {
        Entry e = entryRepository.findById(entryId).orElseThrow();
        e.setValue(newValue);
        return entryRepository.save(e);
    }
}


