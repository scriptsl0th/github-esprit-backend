package adridi.user_service.Controller;

import adridi.user_service.DTO.ClassRoomRequest;
import adridi.user_service.DTO.ClassRoomResponse;
import adridi.user_service.DTO.OrganizationDTO;
import adridi.user_service.Models.ClassRoom;
import adridi.user_service.Services.ClassRoomService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.ArrayList;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/classroom")
@RequiredArgsConstructor
@Tag(name = "Classrooms", description = "Classroom management operations")
public class ClassRoomController {

}