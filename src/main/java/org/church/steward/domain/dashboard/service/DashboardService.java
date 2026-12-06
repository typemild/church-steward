package org.church.steward.domain.dashboard.service;

import java.time.LocalDate;
import java.util.List;

import org.church.steward.domain.dashboard.dto.BreakdownDto;
import org.church.steward.domain.dashboard.dto.BudgetProgressDto;
import org.church.steward.domain.dashboard.dto.FiscalYearSummaryDto;
import org.church.steward.domain.dashboard.dto.MonthlyTrendDto;
import org.church.steward.domain.dashboard.dto.RecentTransactionDto;

public interface DashboardService {
    FiscalYearSummaryDto getFiscalYearSummary(Long fiscalYearId);

    List<BudgetProgressDto> getBudgetProgress(Long fiscalYearId);

    /**
     * 회계 연도의 월별 수입/지출 합계를 달 순서대로 반환한다. 회계 연도 기간의 시작월부터 종료월까지는 내역이 없어도 항상 포함한다.
     */
    List<MonthlyTrendDto> getMonthlyTrend(Long fiscalYearId);

    /**
     * 회계 연도의 시작일부터 종료일까지의 월별 수입/지출 합계를 달 순서대로 반환한다. 회계 연도 기간의 시작월부터 종료일이 속한 달까지는
     * 내역이 없어도 항상 포함하며, 종료일 뒤의 내역은 넣지 않는다.
     *
     * @param endDate 집계의 종료일. null이면 회계 연도의 종료일이다.
     */
    List<MonthlyTrendDto> getMonthlyTrend(Long fiscalYearId, LocalDate endDate);

    List<BreakdownDto> getIncomeBreakdown(Long fiscalYearId);

    List<BreakdownDto> getExpenseBreakdown(Long fiscalYearId);

    List<RecentTransactionDto> getRecentTransactions(Long fiscalYearId);
}
