package api.endpoints;

import jakarta.validation.Valid;
import api.DTO.request.GuestRequestDTO;
import api.DTO.response.GuestResponseDTO;
import application.useCase.GuestUseCase;
import domain.model.GuestModel;
import api.DTO.request.mapper.GuestMapperRequest;
import api.DTO.response.mapper.GuestMapperResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/guests")
public class GuestApi {
    @Autowired private GuestMapperRequest guestMapperRequest;
    @Autowired private GuestMapperResponse guestMapperResponse;
    @Autowired private GuestUseCase guestUseCase;

    @GetMapping("/all")
    public List<GuestResponseDTO> getAllGuests()
    {
        return guestUseCase.getAllGuests()
                .stream()
                .map(guestMapperResponse::zaResponse)
                .toList();
    }
    @GetMapping("/email/{email}")
    public GuestResponseDTO getGuestByEmail(@PathVariable String email)
    {
        return guestMapperResponse.zaResponse(guestUseCase.getGuestByEmail(email));
    }
    @GetMapping("/id/{id}")
    public GuestResponseDTO getGuestById(@PathVariable int id)
    {
        return guestMapperResponse.zaResponse(guestUseCase.getGuestById(id));
    }
    @DeleteMapping("/id/{id}")
    public void deleteGuestById(@PathVariable int id)
    {
        guestUseCase.deleteGuestById(id);
    }
    @PostMapping
    public GuestResponseDTO saveGuest(@Valid @RequestBody GuestRequestDTO guestRequestDTO)
    {
        GuestModel model = guestMapperRequest.zaDomen(guestRequestDTO);
        GuestModel guestModel = guestUseCase.saveGuest(model);
        return guestMapperResponse.zaResponse(guestModel);
    }
    @PutMapping
    public GuestResponseDTO updateGuest(@Valid @RequestBody GuestRequestDTO guestRequestDTO)
    {
        GuestModel model = guestMapperRequest.zaDomen(guestRequestDTO);
        GuestModel guestModel = guestUseCase.updateGuest(model);
        return  guestMapperResponse.zaResponse(guestModel);
    }

    @GetMapping("/telefon/{telefon}")
    public GuestResponseDTO getGuestByTelefon(@PathVariable String telefon)
    {
        return guestMapperResponse.zaResponse(guestUseCase.getGuestByTelefon(telefon));
    }
}
