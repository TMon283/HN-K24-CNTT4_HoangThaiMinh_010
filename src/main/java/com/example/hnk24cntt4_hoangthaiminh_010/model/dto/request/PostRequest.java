package com.example.hnk24cntt4_hoangthaiminh_010.model.dto.request;

import com.example.hnk24cntt4_hoangthaiminh_010.model.entity.Status;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class PostRequest {
    @NotBlank(message = "Tên không được để trống")
    private String username;
    @NotBlank(message = "Content không được để trống")
    private String content;
    @Min(value = 0, message = "Số lượng like phải lớn hơn hoặc bằng 0")
    private Integer likes;
    private Status status;
    private boolean is_deleted;
}
