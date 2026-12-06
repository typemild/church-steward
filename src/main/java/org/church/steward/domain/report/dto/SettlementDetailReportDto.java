package org.church.steward.domain.report.dto;

import java.time.LocalDate;
import java.util.List;

import org.church.steward.domain.budget.entity.BudgetType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 회계 연도 수입 결산 세부 내역서 또는 회계 연도 지출 결산 세부 내역서의 데이터
 */
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SettlementDetailReportDto {
    private String fiscalYearName;
    /** 회계 연도의 기간. 제목 아래에 적는다. */
    private LocalDate fiscalYearStartDate;
    private LocalDate fiscalYearEndDate;
    /** 결산일. 회계 연도의 시작일부터 이 날까지(결산 기간)의 내역을 집계한다. */
    private LocalDate settlementDate;
    private BudgetType type;

    /** 예산 관리 화면의 트리와 같은 순서로 나열한 예산 */
    private List<BudgetExecutionDto> rows;
    private long totalBudgetedAmount;
    private long totalActualAmount;
    /** 예산 총액 대비 집행 총액의 비율(%). 예산 총액이 0이면 null */
    private Double totalExecutionRate;
}
