package hello.codehierarchyvalidator.vo;

import lombok.*;

import java.io.Serializable;

@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
public class CodeId implements Serializable {
    private String codeGroup;
    private String codeVal;
}
