package hello.codehierarchyvalidator.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@AllArgsConstructor
@Builder
@Getter
public class CodeDto {
    private String codeId;
    private String codeVal;
    private String codeValName;
    private String parentCodeId;
    private String parentCodeVal;
}
