package hello.codehierarchyvalidator.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@EqualsAndHashCode
@Builder
@AllArgsConstructor
@Getter
public class CodeHierarchyRule {
    private final String parentFieldName;
    private final String childFieldName;
}
