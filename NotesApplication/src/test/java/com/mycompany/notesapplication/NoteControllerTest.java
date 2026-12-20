package com.mycompany.notesapplication;

import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;

class NoteControllerTest {
    // No Spring context or database connection. Record the bound values only.
    static class RecordingJdbc extends JdbcTemplate {
        int calls;
        int rows = 1;
        Object[] values;

        @Override
        public int update(String sql, Object... args) {
            calls++;
            values = args;
            return rows;
        }
    }

    private final RecordingJdbc db = new RecordingJdbc();
    private final NoteController controller = new NoteController(db);

    @Test
    void invalidTitlesNeverReachTheDatabase() {
        for (String title : new String[]{null, "", "  ", "x".repeat(201)}) {
            var input = new NoteController.NewNote(title);
            assertEquals(400, assertThrows(ResponseStatusException.class,
                () -> controller.addNote(input)).getStatusCode().value());
            assertEquals(400, assertThrows(ResponseStatusException.class,
                () -> controller.updateNote(1L, input)).getStatusCode().value());
        }
        assertEquals(0, db.calls);
    }

    @Test
    void acceptsBoundaryLengthsAndBindsTheIdSeparately() {
        controller.addNote(new NoteController.NewNote("a"));
        assertArrayEquals(new Object[]{"a"}, db.values);
        String title = "x".repeat(200);
        controller.updateNote(7L, new NoteController.NewNote(title));
        assertArrayEquals(new Object[]{title, 7L}, db.values);
        assertEquals(2, db.calls);
    }

    @Test
    void missingRowsReturnNotFound() {
        db.rows = 0;
        assertEquals(404, assertThrows(ResponseStatusException.class,
            () -> controller.updateNote(7L, new NoteController.NewNote("test"))).getStatusCode().value());
        assertEquals(404, assertThrows(ResponseStatusException.class,
            () -> controller.deleteNote(7L)).getStatusCode().value());
        assertArrayEquals(new Object[]{7L}, db.values);
    }
}
