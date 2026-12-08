package ch.bbcag.backend.todolist.item;

import ch.bbcag.backend.todolist.person.Person;
import ch.bbcag.backend.todolist.person.PersonMapper;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping
public class ItemController {
    private final ItemRepository itemRepository;
    public ItemController(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @GetMapping("/items/{id}")
    public ResponseEntity<Item> findById(@PathVariable Long id) {
        Item item = itemRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        return ResponseEntity.ok(item);
    }

    @DeleteMapping("/items/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Long id) {
        itemRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/items")
    public ResponseEntity<?> save(@RequestBody Item item) {
        itemRepository.save(item);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/items?name={name}")
    public ResponseEntity<?> findByName(@PathVariable String name) {
        List<Item> items = itemRepository.findByName(name);
        return ResponseEntity.ok().body(items);
    }
}
