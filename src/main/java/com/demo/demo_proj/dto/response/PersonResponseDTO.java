package com.demo.demo_proj.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class PersonResponseDTO {
    private Long id;
    private String name;
    private String email;
    private String merge;
    private String test="Jisu";
}
