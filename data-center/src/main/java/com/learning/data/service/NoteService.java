package com.learning.data.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.learning.data.entity.Note;

import java.util.List;

public interface NoteService {
    Note create(Note note);
    Note update(Note note);
    void delete(Long id, Long userId);
    Note getById(Long id);
    IPage<Note> listByUserId(Long userId, int page, int size, String keyword);
    List<Note> listByCategory(Long userId, String category);
}
