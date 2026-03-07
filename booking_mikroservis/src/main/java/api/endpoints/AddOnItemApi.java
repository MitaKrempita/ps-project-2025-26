package api.endpoints;

import api.DTO.request.AddOnItemRequestDTO;
import api.DTO.request.mapper.AddOnItemMapperRequest;
import api.DTO.response.AddOnItemResponseDTO;
import api.DTO.response.mapper.AddOnItemMapperResponse;
import application.useCase.AddOnItemUseCase;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class AddOnItemApi {
    @Autowired private AddOnItemMapperRequest requestMapper;
    @Autowired private AddOnItemMapperResponse responseMapper;
    @Autowired private AddOnItemUseCase useCase;

    @GetMapping("/bookings/{bookingId}")
    public List<AddOnItemResponseDTO> findAll(@Valid @PathVariable Integer bookingId)
    {
        return useCase.findAllByBookingId(bookingId)
                .stream()
                .map(responseMapper::zaResponse)
                .toList();
    }
    @PostMapping()
    public AddOnItemResponseDTO save(@Valid @RequestBody AddOnItemRequestDTO addOnItemRequestDTO)
    {
        return responseMapper.zaResponse(useCase.save(requestMapper.zaDomen(addOnItemRequestDTO)));
    }
    @GetMapping("/{id}")
    public ResponseEntity<AddOnItemResponseDTO> findById(@Valid @PathVariable Integer id)
    {
        return useCase.findById(id)
                .map(responseMapper::zaResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @GetMapping("/bookings/{bookingId}/total")
    public Double getTotal(@Valid @PathVariable Integer bookingId)
    {
        return useCase.totalByBookingId(bookingId);
    }
}
