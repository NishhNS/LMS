package com.noice.LMS.mapper;

import com.noice.LMS.modal.Genre;
import com.noice.LMS.payload.dto.GenreDTO;
import com.noice.LMS.repository.GenreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class GenreMapper {

    private final GenreRepository genreRepository;

    public GenreDTO toDTO(Genre savedGenre) {
        if(savedGenre == null){
            return null;
        } else {
            GenreDTO dto = GenreDTO.builder()
                    .id(savedGenre.getId())
                    .code(savedGenre.getCode())
                    .name(savedGenre.getName())
                    .description(savedGenre.getDescription())
                    .displayOrder(savedGenre.getDisplayOrder())
                    .active(savedGenre.getActive())
                    .createdAt(savedGenre.getCreatedAt())
                    .updatedAt(savedGenre.getUpdatedAt()).build();

            if(savedGenre.getParentGenre() != null){
                dto.setParentGenreId(savedGenre.getParentGenre().getId());
                dto.setParentGenreName(savedGenre.getParentGenre().getName());
            }
            if(savedGenre.getSubGenres() != null && !savedGenre.getSubGenres().isEmpty()) {
                dto.setSubGenre(savedGenre.getSubGenres().stream()
                        .filter(subGenre -> subGenre.getActive())
                        .map(subGenre -> toDTO(subGenre))
                        .collect(Collectors.toList()));
            }
            //dto.setBookCount();

            return dto;
        }
    }

    public Genre toEntity(GenreDTO genreDTO){
        if(genreDTO == null){
            return null;
        } else {
            Genre genre = Genre.builder()
                    .code(genreDTO.getCode())
                    .name(genreDTO.getName())
                    .description(genreDTO.getDescription())
                    .displayOrder(genreDTO.getDisplayOrder())
                    .active(true)
                    .build();

            if(genreDTO.getParentGenreId() != null){
                genreRepository.findById(genreDTO.getParentGenreId()).ifPresent(
                        genre::setParentGenre
                );
            }
            return genre;
        }
    }

    public void updateEntityFromDTO(GenreDTO dto, Genre genre){
        if(dto == null || genre == null){
            return ;
        }
        genre.setCode(dto.getCode());
        genre.setName(dto.getName());
        genre.setDescription(dto.getDescription());
        genre.setDisplayOrder(dto.getDisplayOrder() != null ? dto.getDisplayOrder() : 0);
        if(dto.getActive() != null){
            genre.setActive(dto.getActive());
        }
        if(dto.getParentGenreId() != null) {
            genreRepository.findById(dto.getParentGenreId())
                    .ifPresent(genre::setParentGenre);
        }
    }

    public List<GenreDTO> toDtoList(List<Genre> genreList){
        return genreList.stream().map(genre -> toDTO(genre)).collect(Collectors.toList());
    }
}
