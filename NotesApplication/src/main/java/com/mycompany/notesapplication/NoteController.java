package com.mycompany.notesapplication;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/notes")
public class NoteController {

    private final JdbcTemplate database;

    public NoteController(JdbcTemplate database) {
        this.database = database;
    }

    public record Note(long id, String title) {
    }

    public record NewNote(String title) {
    }

    @GetMapping
    public List<Note> getNotes() {
        String sql = "SELECT id, title FROM notes ORDER BY id";

        return database.query(sql, (row, rowNumber) ->
            new Note(
                row.getLong("id"),
                row.getString("title")
            )
        );
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void addNote(@RequestBody NewNote note) {
        if (note.title() == null
                || note.title().isBlank()
                || note.title().length() > 200) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Title must contain 1 to 200 characters."
            );
        }

        String sql = "INSERT INTO notes (title) VALUES (?)";

        database.update(sql, note.title());
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateNote(@PathVariable("id") long id,
                           @RequestBody NewNote note) {

        if (note.title() == null
                || note.title().isBlank()
                || note.title().length() > 200) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Title must contain 1 to 200 characters."
            );
        }

        String sql = "UPDATE notes SET title = ? WHERE id = ?";

        int rowsChanged = database.update(sql, note.title(), id);

        if (rowsChanged == 0) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Note not found."
            );
        }
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteNote(@PathVariable("id") long id) {

        String sql = "DELETE FROM notes WHERE id = ?";

        int rowsChanged = database.update(sql, id);

        if (rowsChanged == 0) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Note not found."
            );
        }
    }
}
