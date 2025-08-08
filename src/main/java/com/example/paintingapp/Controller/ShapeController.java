package com.example.paintingapp.Controller;


import com.example.paintingapp.DTO.ShapeRequest;
import com.example.paintingapp.DTO.ShapeResponse;
import com.example.paintingapp.Service.ShapeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/shapes")
@CrossOrigin(origins = "*")
public class ShapeController {

    @Autowired
    private ShapeService shapeService;

    @PostMapping("/user/{userId}")
    public ResponseEntity<?> saveShape(@PathVariable Long userId,
                                       @Valid @RequestBody ShapeRequest request) {
        try {
            ShapeResponse shape = shapeService.saveShape(userId, request);
            return ResponseEntity.ok(Map.of("success", true, "shape", shape));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("success", false, "message", e.getMessage()));
        }
    }

    @PostMapping("/user/{userId}/batch")
    public ResponseEntity<?> saveMultipleShapes(@PathVariable Long userId,
                                                @Valid @RequestBody List<ShapeRequest> requests) {
        try {
            List<ShapeResponse> shapes = requests.stream()
                    .map(request -> shapeService.saveShape(userId, request))
                    .toList();
            return ResponseEntity.ok(Map.of("success", true, "shapes", shapes));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("success", false, "message", e.getMessage()));
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<Map<String, Object>> getShapesByUserId(@PathVariable Long userId) {
        List<ShapeResponse> shapes = shapeService.getShapesByUserId(userId);
        return ResponseEntity.ok(Map.of("success", true, "shapes", shapes));
    }

    @GetMapping("/user/{userId}/type/{type}")
    public ResponseEntity<Map<String, Object>> getShapesByUserIdAndType(@PathVariable Long userId,
                                                                        @PathVariable String type) {
        List<ShapeResponse> shapes = shapeService.getShapesByUserIdAndType(userId, type);
        return ResponseEntity.ok(Map.of("success", true, "shapes", shapes));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getShapeById(@PathVariable Long id) {
        return shapeService.getShapeById(id)
                .map(shape -> ResponseEntity.ok(Map.of("success", true, "shape", shape)))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteShape(@PathVariable Long id) {
        shapeService.deleteShape(id);
        return ResponseEntity.ok(Map.of("success", true, "message", "Shape deleted successfully"));
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllShapes() {
        List<ShapeResponse> shapes = shapeService.getAllShapes();
        return ResponseEntity.ok(Map.of("success", true, "shapes", shapes));
    }
}