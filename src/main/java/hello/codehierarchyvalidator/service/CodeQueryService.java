package hello.codehierarchyvalidator.service;

import hello.codehierarchyvalidator.dto.CodeDto;
import hello.codehierarchyvalidator.vo.CodeId;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;

@Service
public class CodeQueryService {

    private ConcurrentHashMap<CodeId, CodeDto> codeMap = new ConcurrentHashMap<>();

    CodeQueryService() {
        initialize();
    }

    private void initialize() {
        codeMap.put(
                CodeId.builder().codeGroup("A_CODE").codeVal("A").build(),
                CodeDto.builder().codeId("A_CODE").codeVal("A").codeValName("A").build()
        );
        codeMap.put(
                CodeId.builder().codeGroup("A_CODE").codeVal("B").build(),
                CodeDto.builder().codeId("A_CODE").codeVal("B").codeValName("B").build()
        );
        codeMap.put(
                CodeId.builder().codeGroup("B_CODE").codeVal("1").build(),
                CodeDto.builder().codeId("B_CODE").codeVal("1").codeValName("1").parentCodeId("A_CODE").parentCodeVal("A").build()
        );
        codeMap.put(
                CodeId.builder().codeGroup("B_CODE").codeVal("2").build(),
                CodeDto.builder().codeId("B_CODE").codeVal("2").codeValName("2").parentCodeId("A_CODE").parentCodeVal("A").build()
        );
        codeMap.put(
                CodeId.builder().codeGroup("B_CODE").codeVal("3").build(),
                CodeDto.builder().codeId("B_CODE").codeVal("3").codeValName("3").parentCodeId("A_CODE").parentCodeVal("B").build()
        );
    }

    public CodeDto findById(CodeId codeId) {
        return codeMap.get(codeId);
    }

}
