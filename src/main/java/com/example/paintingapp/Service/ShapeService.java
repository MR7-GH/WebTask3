package com.example.paintingapp.Service;



import com.example.paintingapp.DTO.ShapeRequest;
import com.example.paintingapp.DTO.ShapeResponse;
import com.example.paintingapp.Model.Shape;
import com.example.paintingapp.Model.User;
import com.example.paintingapp.Repository.ShapeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ShapeService {

    @Autowired
    private ShapeRepository shapeRepository;

    @Autowired
    private UserService userService;

    public ShapeResponse saveShape(Long userId, ShapeRequest request) {
        User user = userService.findUserById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Shape shape = new Shape(request.getX(), request.getY(), request.getType(), user);
        Shape savedShape = shapeRepository.save(shape);

        return new ShapeResponse(savedShape.getId(), savedShape.getX(),
                savedShape.getY(), savedShape.getType(), savedShape.getColor());
    }

    public List<ShapeResponse> getShapesByUserId(Long userId) {
        return shapeRepository.findByUserId(userId).stream()
                .map(shape -> new ShapeResponse(shape.getId(), shape.getX(),
                        shape.getY(), shape.getType(), shape.getColor()))
                .collect(Collectors.toList());
    }

    public List<ShapeResponse> getShapesByUserIdAndType(Long userId, String type) {
        return shapeRepository.findByUserIdAndType(userId, type).stream()
                .map(shape -> new ShapeResponse(shape.getId(), shape.getX(),
                        shape.getY(), shape.getType(), shape.getColor()))
                .collect(Collectors.toList());
    }

    public Optional<ShapeResponse> getShapeById(Long id) {
        return shapeRepository.findById(id)
                .map(shape -> new ShapeResponse(shape.getId(), shape.getX(),
                        shape.getY(), shape.getType(), shape.getColor()));
    }

    public void deleteShape(Long id) {
        shapeRepository.deleteById(id);
    }

    public List<ShapeResponse> getAllShapes() {
        return shapeRepository.findAll().stream()
                .map(shape -> new ShapeResponse(shape.getId(), shape.getX(),
                        shape.getY(), shape.getType(), shape.getColor()))
                .collect(Collectors.toList());
    }
}
