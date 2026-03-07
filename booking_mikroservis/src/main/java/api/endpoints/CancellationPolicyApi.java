package api.endpoints;

import jakarta.validation.Valid;
import api.DTO.request.CancellationPolicyRequestDTO;
import api.DTO.request.mapper.CancellationPolicyMapperRequest;
import api.DTO.response.CancellationPolicyResponseDTO;
import api.DTO.response.mapper.CancellationPolicyMapperResponse;
import application.useCase.CancellationPolicyUseCase;
import domain.model.CancellationPolicyModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/policy")
public class CancellationPolicyApi {
    @Autowired private CancellationPolicyMapperResponse cancellationPolicyMapperResponse;
    @Autowired private CancellationPolicyMapperRequest  cancellationPolicyMapperRequest;
    @Autowired private CancellationPolicyUseCase cancellationPolicyUseCase;
    @PostMapping
    public CancellationPolicyResponseDTO save(@Valid @RequestBody CancellationPolicyRequestDTO cancellationPolicyRequestDTO)
    {
        CancellationPolicyModel model = cancellationPolicyMapperRequest.zaDomen(cancellationPolicyRequestDTO);
        model = cancellationPolicyUseCase.save(model);
        return cancellationPolicyMapperResponse.zaResponse(model);
    }
    @PutMapping("/{id}")
    public CancellationPolicyResponseDTO update(@Valid @RequestBody CancellationPolicyRequestDTO cancellationPolicyRequestDTO
            ,@PathVariable Integer id)
    {
        CancellationPolicyModel model = cancellationPolicyMapperRequest.zaDomen(cancellationPolicyRequestDTO);
        model.setId(id);
        model = cancellationPolicyUseCase.update(model);
        return cancellationPolicyMapperResponse.zaResponse(model);
    }
    @DeleteMapping
    public void delete (@RequestBody CancellationPolicyRequestDTO cancellationPolicyRequestDTO)
    {
        CancellationPolicyModel model = cancellationPolicyMapperRequest.zaDomen(cancellationPolicyRequestDTO);
        cancellationPolicyUseCase.delete(model);
    }
}
