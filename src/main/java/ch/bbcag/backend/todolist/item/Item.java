package ch.bbcag.backend.todolist.item;

import ch.bbcag.backend.todolist.commons.BaseEntity;
import ch.bbcag.backend.todolist.person.Person;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "item")
public class Item extends BaseEntity {
    private String description;
    private Boolean done;
    @ManyToOne
    @JoinColumn(name = "person_id")
    private Person person;
    private String name;

    public Item(Long id) {
        super(id);
    }
    public Item(){
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getDone() {
        return done;
    }

    public void setDone(Boolean done) {
        this.done = done;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}


