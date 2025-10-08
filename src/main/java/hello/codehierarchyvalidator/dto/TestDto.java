package hello.codehierarchyvalidator.dto;

import hello.codehierarchyvalidator.aop.CodeHierarchy;
import hello.codehierarchyvalidator.aop.CodeUsable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@CodeHierarchy({
        @CodeHierarchy.Rule(parentName = "aCode", childName = "bCode")
})
public class TestDto {
    @CodeUsable(codeId = "A_CODE", nullable = false)
    String aCode;

    @CodeUsable(codeId = "B_CODE", nullable = false)
    String bCode;
}
