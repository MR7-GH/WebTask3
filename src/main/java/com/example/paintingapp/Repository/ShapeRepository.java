package com.example.paintingapp.Repository;

import com.example.paintingapp.Model.Shape;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ShapeRepository extends JpaRepository<Shape, Long> {
    List<Shape> findByUserId(Long userId);
    List<Shape> findByUserIdAndType(Long userId, String type);
}
