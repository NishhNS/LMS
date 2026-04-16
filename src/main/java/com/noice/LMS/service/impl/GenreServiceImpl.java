package com.noice.LMS.service.impl;

import com.noice.LMS.exception.GenreException;
import com.noice.LMS.mapper.GenreMapper;
import com.noice.LMS.modal.Genre;
import com.noice.LMS.payload.dto.GenreDTO;
import com.noice.LMS.repository.GenreRepository;
import com.noice.LMS.service.GenreService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GenreServiceImpl implements GenreService {

    private final GenreRepository genreRepository;
    private final GenreMapper genreMapper;

    @Override
    public GenreDTO createGenre(GenreDTO genreDTO) {

        Genre genre = genreMapper.toEntity(genreDTO);
        Genre savedGenre = genreRepository.save(genre);

        return genreMapper.toDTO(savedGenre);
    }

    @Override
    public List<GenreDTO> getAllGenres() {
        return genreRepository.findAll().stream().map(genreMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public GenreDTO getGenreById(Long genreId) throws GenreException {
        Genre genre = genreRepository.findById(genreId).orElseThrow(
                ()-> new GenreException("GenreNotFound")
        );
        return genreMapper.toDTO(genre);
    }

    @Override
    public GenreDTO updateGenre(Long genreId, GenreDTO genre) throws GenreException {
        Genre exist = genreRepository.findById(genreId).orElseThrow(
                ()-> new GenreException("GenreNotFound")
        );
        genreMapper.updateEntityFromDTO(genre, exist);

        Genre updated = genreRepository.save(exist);

        return genreMapper.toDTO(updated);
    }

    @Override
    public void deleteGenre(Long genreId) throws GenreException {
        Genre exist = genreRepository.findById(genreId).orElseThrow(
                ()-> new GenreException("GenreNotFound")
        );
        exist.setActive(false);
        genreRepository.save(exist);
    }

    @Override
    public void hardDeleteGenre(Long genreId) throws GenreException {
        Genre exist = genreRepository.findById(genreId).orElseThrow(
                ()-> new GenreException("GenreNotFound")
        );
        genreRepository.delete(exist);
    }

    @Override
    public List<GenreDTO> getAllActiveGenresWithSubGenres() {
        List<Genre> topLevelGenres = genreRepository.findByParentGenreIsNullAndActiveTrueOrderByDisplayOrderAsc();

        return genreMapper.toDtoList(topLevelGenres);
    }

    @Override
    public List<GenreDTO> getTopLevelGenres() {
        List<Genre> topLevelGenres = genreRepository.findByParentGenreIsNullAndActiveTrueOrderByDisplayOrderAsc();

        return genreMapper.toDtoList(topLevelGenres);
    }

    @Override
    public long getTotalActiveGenres() {
        return genreRepository.countByActiveTrue();
    }

    @Override
    public long getBookCountByGenre(Long genreId) {
        return genreRepository.countBooksByGenreId(genreId);
    }


}
