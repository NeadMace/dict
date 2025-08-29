package com.exemple.dict.web;

import com.exemple.dict.domain.Dictionary;
import com.exemple.dict.domain.Entry;
import com.exemple.dict.service.AppService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {
    private final AppService service;
    public ApiController(AppService service) { this.service = service; }

    @GetMapping("/dictionaries")
    public List<Dictionary> list() { return service.listDictionaries(); }

    @PostMapping("/dictionaries")
    public Dictionary create(@RequestBody Map<String, String> body) { return service.createDictionary(body.getOrDefault("type", "GENERIC")); }

    @PostMapping("/dictionaries/{dictId}/entries")
    public Entry add(@PathVariable("dictId") Long dictId, @RequestBody Map<String, String> body) { return service.addValue(dictId, body.get("key"), body.get("value")); }

    @DeleteMapping("/entries/{entryId}")
    public ResponseEntity<Void> delete(@PathVariable("entryId") Long entryId) { service.deleteEntry(entryId); return ResponseEntity.noContent().build(); }

    @GetMapping("/search")
    public List<Entry> search(@RequestParam(name = "dictId", required = false) Long dictId, @RequestParam(name = "q") String q) { return service.search(dictId, q); }

    @GetMapping("/dictionaries/{dictId}/entries")
    public List<Entry> listEntries(@PathVariable("dictId") Long dictId) { return service.listEntries(dictId); }

    @PutMapping("/entries/{entryId}")
    public Entry update(@PathVariable("entryId") Long entryId, @RequestBody Map<String, String> body) { return service.updateEntry(entryId, body.get("value")); }
}


