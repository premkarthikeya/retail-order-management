package com.example.retailorder.dto;

import java.math.BigDecimal;

public class SalesReportDto {

    private BigDecimal totalSales;

    public SalesReportDto() {}

    public SalesReportDto(BigDecimal totalSales) {
        this.totalSales = totalSales;
    }

    public BigDecimal getTotalSales() {
        return totalSales;
    }

    public void setTotalSales(BigDecimal totalSales) {
        this.totalSales = totalSales;
    }
}

