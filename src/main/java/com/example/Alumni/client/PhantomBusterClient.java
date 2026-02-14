package com.example.Alumni.client;

import org.springframework.http.MediaType;
import org.springframework.http.HttpMethod;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import com.example.Alumni.dto.AlumniRequestDTO;
import com.example.Alumni.dto.AlumniResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;

@Component
@RequiredArgsConstructor
public class PhantomBusterClient {

    @Value("${phantombuster.api.key}")
    private String apiKey;

    @Value("${phantombuster.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public List<AlumniResponseDTO> searchAlumni(AlumniRequestDTO request) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("X-Phantombuster-Key", apiKey);
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<String> entity = new HttpEntity<>(headers);
            ResponseEntity<String> response = restTemplate.exchange(apiUrl, HttpMethod.GET, entity, String.class);
            
            System.out.println("PhantomBuster Response: " + response.getBody());
        } catch (Exception e) {
            System.err.println("PhantomBuster API Error: " + e.getMessage());
        }
        
        // Return sample data for demonstration
        List<AlumniResponseDTO> alumniList = new ArrayList<>();
        
        alumniList.add(AlumniResponseDTO.builder()
            .name("Telukutla Chandana")
            .currentRole("Software Engineer")
            .university(request.getUniversity())
            .location("India")
            .linkedinHeadline("Associate software engineer intern at Publicis Sapient")
            .passoutYear(request.getPassoutYear())
            .build());
            
        alumniList.add(AlumniResponseDTO.builder()
            .name("Praveena Katla")
            .currentRole("Software Engineer")
            .university(request.getUniversity())
            .location("India")
            .linkedinHeadline("Software Engineer")
            .passoutYear(request.getPassoutYear())
            .build());
            
        alumniList.add(AlumniResponseDTO.builder()
            .name("Pallavi Katakam")
            .currentRole("Software Intern")
            .university(request.getUniversity())
            .location("India")
            .linkedinHeadline("Software Intern @ G360 Technologies")
            .passoutYear(request.getPassoutYear())
            .build());
            
        alumniList.add(AlumniResponseDTO.builder()
            .name("Sriharsha Sannichiraju")
            .currentRole("Software Engineer")
            .university(request.getUniversity())
            .location("India")
            .linkedinHeadline("Software Engineer")
            .passoutYear(request.getPassoutYear())
            .build());
            
        alumniList.add(AlumniResponseDTO.builder()
            .name("Polaki Gunakar")
            .currentRole("Associate Software Engineer")
            .university(request.getUniversity())
            .location("India")
            .linkedinHeadline("Associate Software Engineer | Full Stack Developer")
            .passoutYear(request.getPassoutYear())
            .build());

        return alumniList;
    }
}
