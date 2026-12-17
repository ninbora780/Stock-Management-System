package org.istad.stockms.dto;

import java.util.UUID;

public record UserRespond(
        UUID id,
        String name,
        Boolean isActive
) {
}
