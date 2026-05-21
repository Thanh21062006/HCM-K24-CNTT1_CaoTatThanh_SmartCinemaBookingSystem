package com.example.hcmk24cntt1_caotatthanh.util;

import com.example.hcmk24cntt1_caotatthanh.entity.Role;
import java.io.Serializable;

public record SessionUser(Long id, String username, Role role) implements Serializable {
}
