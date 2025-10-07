package com.techdevsimplified.item.dto;

import java.math.BigDecimal;

public record ItemResponse(String id, String name, String description, String skuCode, BigDecimal price) {
}
