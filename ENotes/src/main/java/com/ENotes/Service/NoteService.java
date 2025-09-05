package com.ENotes.Service;

import com.ENotes.Entity.Note;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public interface NoteService {
    List<Note> getAllNotes();
    Note createNote(Note noteDto);
    Note updateNote(Long id, Note noteDto);
    void deleteNote(Long id);
}