package com.ms.cliente.controller;


import com.ms.cliente.dto.ApiResponse;
import com.ms.cliente.dto.PersonaDto;
import com.ms.cliente.service.PersonasService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/persona")
@RequiredArgsConstructor
public class PersonaController {

    private final PersonasService personasService;


    @PostMapping
    public ResponseEntity<ApiResponse<PersonaDto>> crearPersona(@Valid  @RequestBody PersonaDto personaDto){
        PersonaDto resultado = personasService.crearPersona(personaDto);
        ApiResponse<PersonaDto> res = ApiResponse.<PersonaDto>builder()
                .exito(Boolean.TRUE)
                .mensaje("Persona Creada")
                .datos(resultado)
                .build();
        return ResponseEntity.ok(res);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PersonaDto>> obtenerPersona(@PathVariable Integer id){
        PersonaDto resul = personasService.obtenerPersona(id);
        ApiResponse<PersonaDto> res = ApiResponse.<PersonaDto>builder()
                .exito(Boolean.TRUE)
                .mensaje("Persona obtenida")
                .datos(resul)
                .build();
        return ResponseEntity.ok(res);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PersonaDto>> actualizarPersona(@PathVariable PersonaDto personaDto){
        PersonaDto result = personasService.editarPersona(personaDto);
        ApiResponse<PersonaDto> res = ApiResponse.<PersonaDto>builder()
                .exito(Boolean.TRUE)
                .mensaje("Persona actualizada correctamente")
                .datos(result)
                .build();
        return  ResponseEntity.ok(res);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> eliminarPersona(@PathVariable Integer id){
        personasService.eliminarPersona(id);
        ApiResponse<Object> res = ApiResponse.<Object>builder()
                .exito(Boolean.TRUE)
                .mensaje("Eliminado correctamente")
                .datos(null)
                .build();
        return ResponseEntity.ok(res);
    }


}
