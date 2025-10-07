package com.techdevsimplified.item.dto;

import java.math.BigDecimal;

public record ItemRequest(String name, String description, String skuCode, BigDecimal price) {
}
