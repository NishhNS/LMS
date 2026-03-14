package com.noice.LMS.service.impl;

import com.noice.LMS.modal.Genre;
import com.noice.LMS.repository.GenreRepository;
import com.noice.LMS.service.GenreService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GenreServiceImpl implements GenreService {

    private final GenreRepository genreRepository;

    @Override
    public Genre createGenre(Genre genre) {
        return genreRepository.save(genre);
    }
}
