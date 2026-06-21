package com.learning.data.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.learning.data.entity.Note;
import com.learning.data.mapper.NoteMapper;
import com.learning.data.service.NoteService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class NoteServiceImpl implements NoteService {

    private final NoteMapper noteMapper;

    public NoteServiceImpl(NoteMapper noteMapper) {
        this.noteMapper = noteMapper;
    }

    @Override
    public Note create(Note note) {
        noteMapper.insert(note);
        return note;
    }

    @Override
    public Note update(Note note) {
        Note existing = noteMapper.selectById(note.getId());
        if (existing == null || !existing.getUserId().equals(note.getUserId())) {
            throw new RuntimeException("笔记不存在或无权限修改");
        }
        noteMapper.updateById(note);
        return noteMapper.selectById(note.getId());
    }

    @Override
    public void delete(Long id, Long userId) {
        Note existing = noteMapper.selectById(id);
        if (existing == null || !existing.getUserId().equals(userId)) {
            throw new RuntimeException("笔记不存在或无权限删除");
        }
        noteMapper.deleteById(id);
    }

    @Override
    public Note getById(Long id) {
        return noteMapper.selectById(id);
    }

    @Override
    public IPage<Note> listByUserId(Long userId, int page, int size, String keyword) {
        Page<Note> p = new Page<>(page, size);
        LambdaQueryWrapper<Note> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Note::getUserId, userId);
        if (StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(Note::getTitle, keyword)
                    .or().like(Note::getContent, keyword));
        }
        wrapper.orderByDesc(Note::getUpdateTime);
        return noteMapper.selectPage(p, wrapper);
    }

    @Override
    public List<Note> listByCategory(Long userId, String category) {
        LambdaQueryWrapper<Note> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Note::getUserId, userId)
                .eq(Note::getCategory, category)
                .orderByDesc(Note::getUpdateTime);
        return noteMapper.selectList(wrapper);
    }
}
