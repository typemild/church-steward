package org.church.steward.ui.view.report;

import java.awt.FlowLayout;
import java.time.LocalDate;

import javax.swing.Box;
import javax.swing.JPanel;

import org.church.steward.ui.component.ComponentSize;
import org.church.steward.ui.component.button.SecondaryButton;
import org.church.steward.ui.component.field.StyledDatePicker;
import org.church.steward.ui.component.label.FieldLabel;

/**
 * 회계 연도 결산 보고서와 회계 연도 결산 세부 내역서의 결산일을 고르는 영역. 보고서는 회계 연도의 시작일부터 결산일까지(결산 기간)를
 * 집계한다. 결산일은 회계 연도의 기간({@link #setLimits}) 안에서만 고를 수 있고, 기본값은 오늘이다. 오늘이 기간
 * 밖이면(지난 회계 연도를 보고 있을 때 등) 기간에서 오늘과 가장 가까운 날(시작일 또는 종료일)이다. "오늘" 버튼은 결산일을 오늘로
 * 정하며, 오늘이 기간 밖이거나 결산일이 이미 오늘이면 꺼진다(주간 보고서의 "오늘"과 같다). 결산일은 저장하지 않으며, 두 보고서가 이
 * 영역 하나를 함께 써서 한 보고서에서 정한 결산일이 다른 보고서에도 그대로 쓰인다.
 */
class SettlementDatePanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private static final int GAP = 8;

    private final Runnable onDateChanged;

    private final StyledDatePicker datePicker = new StyledDatePicker(ComponentSize.MEDIUM);
    private final SecondaryButton todayButton = new SecondaryButton("오늘", ComponentSize.MEDIUM);

    /** 결산일로 고를 수 있는 날짜의 범위(양 끝 포함). 아직 지정하지 않았으면 null이며 제한하지 않는다. */
    private LocalDate firstAllowedDate;
    private LocalDate lastAllowedDate;
    /** 코드에서 날짜 피커의 값을 바꾸는 중인지 여부. 이때 발생한 변경 이벤트는 무시한다. */
    private boolean updatingPicker = false;

    /**
     * @param onDateChanged 날짜 피커나 "오늘" 버튼으로 결산일을 바꿨을 때 실행할 동작
     */
    SettlementDatePanel(Runnable onDateChanged) {
        this.onDateChanged = onDateChanged;

        setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));
        setOpaque(false);

        // 결산일을 지우면 집계할 기간을 알 수 없으므로 빈 값을 허용하지 않는다. 피커는 이때 오늘로 채운다.
        datePicker.getSettings()
                .setAllowEmptyDates(false);
        datePicker.showDayOfWeek();
        todayButton.setToolTipText("결산일을 오늘로 정합니다.");

        add(new FieldLabel("결산일", ComponentSize.MEDIUM));
        add(Box.createHorizontalStrut(GAP));
        add(datePicker);
        add(Box.createHorizontalStrut(GAP));
        add(todayButton);

        setDate(todayWithinLimits());

        datePicker.addDateChangeListener(_ -> onDatePicked());
        // 버튼은 오늘이 회계 연도의 기간 안일 때만 켜지므로 오늘로 정하면 된다.
        todayButton.addActionListener(_ -> {
            setDate(LocalDate.now());
            onDateChanged.run();
        });
    }

    /**
     * 결산일. 회계 연도의 기간 안의 날짜다.
     */
    LocalDate getSettlementDate() {
        return datePicker.getDate();
    }

    /**
     * 결산일을 회계 연도의 기간 안으로 제한한다. 기간이 바뀌면(회계 연도를 바꾸거나 회계 연도 관리에서 기간을 고친 경우) 결산일을 기본값으로
     * 되돌린다. 결산일이 바뀌어도 변경 동작은 실행하지 않는다.
     *
     * @param firstAllowedDate 회계 연도의 시작일
     * @param lastAllowedDate  회계 연도의 종료일
     */
    void setLimits(LocalDate firstAllowedDate, LocalDate lastAllowedDate) {
        if (firstAllowedDate.equals(this.firstAllowedDate) && lastAllowedDate.equals(this.lastAllowedDate)) {
            return;
        }
        this.firstAllowedDate = firstAllowedDate;
        this.lastAllowedDate = lastAllowedDate;

        // 날짜 피커는 허용 범위 밖의 날짜를 받지 않으므로, 이전 제한을 풀고 날짜를 옮긴 뒤 새 제한을 건다.
        datePicker.setDateRange(null, null);
        setDate(todayWithinLimits());
        datePicker.setDateRange(firstAllowedDate, lastAllowedDate);
    }

    /**
     * 오늘. 허용 범위가 있고 오늘이 그 밖이면 범위에서 오늘과 가장 가까운 날(시작일 또는 종료일)이다.
     */
    private LocalDate todayWithinLimits() {
        LocalDate today = LocalDate.now();
        if (firstAllowedDate == null) {
            return today;
        }
        if (today.isBefore(firstAllowedDate)) {
            return firstAllowedDate;
        }
        if (today.isAfter(lastAllowedDate)) {
            return lastAllowedDate;
        }
        return today;
    }

    private void onDatePicked() {
        if (updatingPicker) {
            return;
        }
        updateTodayButton();
        onDateChanged.run();
    }

    private void setDate(LocalDate date) {
        updatingPicker = true;
        try {
            datePicker.setDate(date);
        } finally {
            updatingPicker = false;
        }
        updateTodayButton();
    }

    /**
     * 오늘이 회계 연도의 기간 밖이거나 결산일이 이미 오늘이면 "오늘" 버튼을 끈다.
     */
    private void updateTodayButton() {
        LocalDate today = LocalDate.now();
        boolean todayAllowed = firstAllowedDate == null
                || (!today.isBefore(firstAllowedDate) && !today.isAfter(lastAllowedDate));
        todayButton.setEnabled(todayAllowed && !today.equals(datePicker.getDate()));
    }
}
