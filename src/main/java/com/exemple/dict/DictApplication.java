package com.exemple.dict;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import com.exemple.dict.domain.Dictionary;
import com.exemple.dict.domain.Entry;
import com.exemple.dict.repo.DictionaryRepository;
import com.exemple.dict.repo.EntryRepository;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

@SpringBootApplication
public class DictApplication {
    private final DictionaryRepository dictRepo;
    private final EntryRepository entryRepo;

    public DictApplication(DictionaryRepository dictRepo, EntryRepository entryRepo) {
        this.dictRepo = dictRepo;
        this.entryRepo = entryRepo;
    }

    public static void main(String[] args) {
        SpringApplication.run(DictApplication.class, args);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void loadFromFilesOnStartup() {
        try {
            loadFile("dict.txt", "SYMB");
        } catch (Exception ignored) { }
        try {
            loadFile("dict_number.txt", "NUM");
        } catch (Exception ignored) { }
    }

    private void loadFile(String fileName, String type) throws Exception {
        // 1) Пробуем из classpath (src/main/resources)
        Resource resource = new ClassPathResource(fileName);
        boolean readFromClasspath = resource.exists();
        Path fsPath = Path.of(fileName);
        boolean readFromFs = Files.exists(fsPath);
        if (!readFromClasspath && !readFromFs) return; // файла нет ни в ресурсах, ни рядом — пропускаем

        Dictionary d = dictRepo.findFirstByType(type);
        if (d == null) {
            d = new Dictionary();
            d.setType(type);
            d = dictRepo.save(d);
        }

        List<Entry> toSave = new ArrayList<>();
        if (readFromClasspath) {
            try (InputStream is = resource.getInputStream();
                 BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(" : ");
                    if (parts.length == 2) {
                        Entry e = new Entry();
                        e.setDictionaryId(d.getId());
                        e.setKey(parts[0].trim());
                        e.setValue(parts[1].trim());
                        toSave.add(e);
                    }
                }
            }
        } else if (readFromFs) {
            try (BufferedReader br = Files.newBufferedReader(fsPath)) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(" : ");
                    if (parts.length == 2) {
                        Entry e = new Entry();
                        e.setDictionaryId(d.getId());
                        e.setKey(parts[0].trim());
                        e.setValue(parts[1].trim());
                        toSave.add(e);
                    }
                }
            }
        }
        if (!toSave.isEmpty()) entryRepo.saveAll(toSave);
    }
}


