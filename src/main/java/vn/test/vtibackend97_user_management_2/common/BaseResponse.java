package vn.test.vtibackend97_user_management_2.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.domain.Page;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BaseResponse<T> {
    private T data;
    private String message;
    private Metadata meta = new Metadata();

    public BaseResponse(T data, String message) {
        this.data = data;
        this.message = message;
    }

    public static <T> BaseResponse<List<T>> ofSuccess(Page<T> page) {
        BaseResponse<List<T>> response = new BaseResponse<>();
        response.data = page.getContent();
        response.meta.page = page.getNumber();
        response.meta.size = page.getSize();
        response.meta.total = page.getTotalElements();
        return response;
    }

    @Getter
    @Setter
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public static class Metadata {
        private Integer page;
        private Integer size;
        private Long total;
    }
}
