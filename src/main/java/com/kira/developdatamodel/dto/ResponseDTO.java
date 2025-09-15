package com.kira.developdatamodel.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO 类用于在不同层之间传输数据，它可以：
 * 隐藏实体类的内部结构
 * 减少数据传输量
 * 提供类型安全的数据传输
 * 便于前后端数据交互
 *
 * ResponseDTO 用于给前端返回状态码
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseDTO<T> {
    private int status;
    private String message;
    private T data;

    public static <T> ResponseDTO<T> success(T data) {
        return new ResponseDTO<>(200, "操作成功", data);
    }

    public static <T> ResponseDTO<T> success(String message, T data) {
        return new ResponseDTO<>(200, message, data);
    }

    public static <T> ResponseDTO<T> error(int status, String message, T data) {
        return new ResponseDTO<>(400, "客户端请求错误", null);
    }

    public static <T> ResponseDTO<T> error(String message) {
        return new ResponseDTO<>(500, message, null);
    }

    public static <T> ResponseDTO<T> error(int status, String message) {
        return new ResponseDTO<>(status, message, null);
    }
}
