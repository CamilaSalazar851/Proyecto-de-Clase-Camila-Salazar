package com.taskflow.api.controller;

import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.taskflow.api.dto.TaskRequestDTO;
import com.taskflow.api.dto.TaskResponseDTO;
import com.taskflow.api.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
@Tag(name = "Tareas", description = "Gestion de tareas")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) { this.taskService = taskService; }

    @Operation(summary = "Listar y filtrar tareas")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Operacion exitosa")})
    @GetMapping
    public ResponseEntity<List<TaskResponseDTO>> getAll(@RequestParam(required = false) Boolean completed,
                                                        @RequestParam(required = false) String search) {
        return ResponseEntity.ok(taskService.getAllTasks(completed, search));
    }

    @Operation(summary = "Buscar tarea por ID")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Operacion exitosa"), @ApiResponse(responseCode = "404", description = "No encontrado")})
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.getTaskById(id));
    }

    @Operation(summary = "Crear tarea")
    @ApiResponses({@ApiResponse(responseCode = "201", description = "Creado"), @ApiResponse(responseCode = "400", description = "Datos invalidos")})
    @PostMapping
    public ResponseEntity<TaskResponseDTO> create(@Valid @RequestBody TaskRequestDTO dto) {
        TaskResponseDTO created = taskService.createTask(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(created.id()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    @Operation(summary = "Actualizar tarea")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Operacion exitosa"), @ApiResponse(responseCode = "404", description = "No encontrado")})
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> update(@PathVariable Long id, @Valid @RequestBody TaskRequestDTO dto) {
        return ResponseEntity.ok(taskService.updateTask(id, dto));
    }

    @Operation(summary = "Completar tarea")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Operacion exitosa"), @ApiResponse(responseCode = "404", description = "No encontrado")})
    @PatchMapping("/{id}/complete")
    public ResponseEntity<TaskResponseDTO> complete(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.markAsCompleted(id));
    }

    @Operation(summary = "Eliminar tarea")
    @ApiResponses({@ApiResponse(responseCode = "204", description = "Eliminado"), @ApiResponse(responseCode = "404", description = "No encontrado")})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
