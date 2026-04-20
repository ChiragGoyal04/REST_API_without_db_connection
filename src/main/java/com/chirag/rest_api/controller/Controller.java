package com.chirag.rest_api.controller;

import com.chirag.rest_api.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("entry")
public class Controller {

    public Map<Long,JournalEntry> journalEntries = new HashMap<>();

    @GetMapping
    public List<JournalEntry> getAll(){
        return new ArrayList<>(journalEntries.values());
    }
    @GetMapping("{id}")
    public JournalEntry getEntryById(@PathVariable Long id){
        if(journalEntries.containsKey(id)) {
            return journalEntries.get(id);
        }
        return null;
    }

    @PostMapping("{id}")
    public String createEntry(@PathVariable Long id,@RequestBody JournalEntry myEntry){
        journalEntries.put(id,myEntry);
        return "Entry added successfully";
    }
    @DeleteMapping("{id}")
    public String deleteEntry(@PathVariable Long id){
        journalEntries.remove(id);
        return "Entry Deleted Successfully";
    }

    @PutMapping("{id}")
    public String updateEntry(@PathVariable Long id, @RequestBody JournalEntry putEntry){
        journalEntries.put(id,putEntry);
        return "Entry updated successfully";
    }

    @PatchMapping("{id}")
    public String partialUpdateEntry(@PathVariable Long id, @RequestBody JournalEntry partialUpdate){
        if(journalEntries.containsKey(id)){

            JournalEntry oldEntry=journalEntries.get(id);
            if(partialUpdate.getTitle()!=null){
               oldEntry.setTitle(partialUpdate.getTitle());
            }
            if(partialUpdate.getContent()!=null) {
                oldEntry.setContent(partialUpdate.getContent());
            }
        }
        else {
            return "Entry not found";
        }
        return "Entry updated Successfully";
    }
}
