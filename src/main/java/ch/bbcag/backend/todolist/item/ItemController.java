package ch.bbcag.backend.todolist.item;

import ch.bbcag.backend.todolist.person.Person;
import ch.bbcag.backend.todolist.person.PersonMapper;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {
    private final ItemRepository itemRepository;
    public ItemController(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        Item item = itemRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        return ResponseEntity.ok(item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Long id) {
        itemRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody Item item) {
        itemRepository.save(item);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<Item>> findItems(@RequestParam(required = false) String name) {
        if (name != null) {
            return ResponseEntity.ok(itemRepository.findByName(name));
        }
        return ResponseEntity.ok(itemRepository.findAll());
    }
}
