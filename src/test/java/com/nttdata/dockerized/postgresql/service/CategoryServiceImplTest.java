package com.nttdata.dockerized.postgresql.service;

import com.nttdata.dockerized.postgresql.exception.ResourceNotFoundException;
import com.nttdata.dockerized.postgresql.model.dto.CategoryRequestDto;
import com.nttdata.dockerized.postgresql.model.entity.Category;
import com.nttdata.dockerized.postgresql.repository.CategoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CategoryServiceImplTest {

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private CategoryServiceImpl categoryService;

    private Category category1;
    private Category category2;

    @BeforeEach
    void init(){
        category1 = new Category();
        category1.setId(1L);
        category1.setName("Hardware");

        category2 = new Category();
        category2.setId(2L);
        category2.setName("Software");
    }

    @Test
    void findAllTest(){
        when(categoryRepository.findAll()).thenReturn(List.of(category1,category2));

        List<Category> result = categoryService.listAll();

        assertThat(result).hasSize(2).containsExactly(category1,category2);
    }

    @Test
    void findByIdTest(){
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category1));

        Category result = categoryService.findById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Hardware");
    }

    @Test
    void saveTest(){
        Category categoryToSave = new Category();
        categoryToSave.setName("Nuevos");

        Category saved = new Category();
        saved.setId(10L);
        saved.setName("Nuevos");

        when(categoryRepository.save(eq(categoryToSave))).thenReturn(saved);

        Category result = categoryService.save(categoryToSave);

        assertThat(result.getId()).isEqualTo(10L);
        assertThat(result.getName()).isEqualTo("Nuevos");
        verify(categoryRepository).save(categoryToSave);
    }

    @Test
    void updateTest(){
        CategoryRequestDto dto = new CategoryRequestDto();
        dto.setName("Periféricos");

        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category1));
        when(categoryRepository.save(any(Category.class))).thenAnswer(inv -> inv.getArgument(0));

        Category result = categoryService.update(dto, 1L);

        assertThat(result.getName()).isEqualTo("Periféricos");
    }

    @Test
    void deleteTest(){
        when(categoryRepository.existsById(1L)).thenReturn(true);
        doNothing().when(categoryRepository).deleteById(1L);

        categoryService.delete(1L);

        verify(categoryRepository).existsById(1L);
        verify(categoryRepository).deleteById(1L);
    }

    @Test
    void findByIdNotFoundExceptionTest(){
        when(categoryRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> categoryService.findById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Categoría")
                .hasMessageContaining("99");
    }

    @Test
    void saveInternalServerError(){
        Category toSave = new Category();
        toSave.setName("X");
        when(categoryRepository.save(any(Category.class)))
                .thenThrow(new IllegalStateException("Falla inesperada"));

        assertThatThrownBy(() -> categoryService.save(toSave))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("Falla inesperada");
    }
}
