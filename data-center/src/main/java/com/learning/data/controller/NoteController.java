package com.learning.data.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.learning.common.dto.NoteDTO;
import com.learning.common.result.Result;
import com.learning.data.entity.Note;
import com.learning.data.service.NoteService;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/note")
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @PostMapping
    public Result<NoteDTO> create(@RequestBody Note note) {
        Note created = noteService.create(note);
        NoteDTO dto = new NoteDTO();
        BeanUtils.copyProperties(created, dto);
        return Result.success(dto);
    }

    @PutMapping
    public Result<NoteDTO> update(@RequestBody Note note) {
        Note updated = noteService.update(note);
        NoteDTO dto = new NoteDTO();
        BeanUtils.copyProperties(updated, dto);
        return Result.success(dto);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id, @RequestParam Long userId) {
        noteService.delete(id, userId);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<NoteDTO> getById(@PathVariable Long id) {
        Note note = noteService.getById(id);
        if (note == null) {
            return Result.failed("笔记不存在");
        }
        NoteDTO dto = new NoteDTO();
        BeanUtils.copyProperties(note, dto);
        return Result.success(dto);
    }

    @GetMapping("/list")
    public Result<IPage<NoteDTO>> list(
            @RequestParam Long userId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String keyword) {
        IPage<Note> notePage = noteService.listByUserId(userId, page, size, keyword);
        IPage<NoteDTO> dtoPage = notePage.convert(n -> {
            NoteDTO dto = new NoteDTO();
            BeanUtils.copyProperties(n, dto);
            return dto;
        });
        return Result.success(dtoPage);
    }

    @GetMapping("/category")
    public Result<List<NoteDTO>> listByCategory(
            @RequestParam Long userId,
            @RequestParam String category) {
        List<Note> notes = noteService.listByCategory(userId, category);
        List<NoteDTO> dtoList = notes.stream().map(n -> {
            NoteDTO dto = new NoteDTO();
            BeanUtils.copyProperties(n, dto);
            return dto;
        }).collect(Collectors.toList());
        return Result.success(dtoList);
    }
}
