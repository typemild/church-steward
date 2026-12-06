package org.church.steward.domain.report.dto;

import java.time.LocalDate;
import java.util.List;

import org.church.steward.domain.dashboard.dto.MonthlyTrendDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 회계 연도 결산 보고서의 데이터
 */
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnnualSettlementReportDto {
    private String fiscalYearName;
    /** 회계 연도의 기간. 머리 부분에 회계 연도의 이름과 함께 적는다. */
    private LocalDate fiscalYearStartDate;
    private LocalDate fiscalYearEndDate;
    /** 결산일. 회계 연도의 시작일부터 이 날까지(결산 기간)를 집계한다. */
    private LocalDate settlementDate;

    /** 직전 회계 연도의 이름. 직전 회계 연도가 없으면 null */
    private String previousFiscalYearName;
    /** 직전 회계 연도의 기간. 직전 회계 연도가 없으면 null */
    private LocalDate previousFiscalYearStartDate;
    private LocalDate previousFiscalYearEndDate;
    /** 직전 회계 연도 전체의 수입/지출 총액. 직전 회계 연도가 없으면 null */
    private ReportSummaryDto previousYear;
    /** 결산 기간의 수입/지출 총액 */
    private ReportSummaryDto currentYear;

    /** 결산 기간의 월별 수입/지출. 대시보드의 월별 차트와 같은 방식으로 집계한다. */
    private List<MonthlyTrendDto> monthlyTrend;

    /** 최상위 예산별 현황. 집행액은 결산 기간의 내역이다. */
    private List<BudgetExecutionDto> incomeStatus;
    private List<BudgetExecutionDto> expenseStatus;
}
