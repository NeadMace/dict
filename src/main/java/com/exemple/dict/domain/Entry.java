package com.exemple.dict.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "entries", indexes = {
        @Index(name = "idx_dict_key", columnList = "dictionary_id, entry_key"),
        @Index(name = "idx_value", columnList = "entry_value")
})
public class Entry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "dictionary_id", nullable = false)
    private Long dictionaryId;

    @Column(name = "entry_key", nullable = false)
    private String entryKey;

    @Column(name = "entry_value", nullable = false)
    private String entryValue;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getDictionaryId() { return dictionaryId; }
    public void setDictionaryId(Long dictionaryId) { this.dictionaryId = dictionaryId; }

    @JsonProperty("key")
    public String getKey() { return entryKey; }
    @JsonProperty("key")
    public void setKey(String key) { this.entryKey = key; }

    @JsonProperty("value")
    public String getValue() { return entryValue; }
    @JsonProperty("value")
    public void setValue(String value) { this.entryValue = value; }
}


