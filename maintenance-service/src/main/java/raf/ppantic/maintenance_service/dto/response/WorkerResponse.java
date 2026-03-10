package raf.ppantic.maintenance_service.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Worker details returned by the API")
public class WorkerResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String specialty;
}
