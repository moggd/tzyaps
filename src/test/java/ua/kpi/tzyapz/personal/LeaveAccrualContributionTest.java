package ua.kpi.tzyapz.personal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LeaveAccrualContributionTest {
    @Test
    @DisplayName("BL-10 4 дні за 2 повні місяці")
    void accruesFourDaysAfterTwoMonths() {
        LeaveCalculator calculator = new LeaveCalculator();
        assertEquals(4, calculator.accrued(2));
    }

    @Test
    @DisplayName("BL-20 Перенести залишок 2 дні")
    void carriesTwoUnusedDays() {
        LeaveCalculator calculator = new LeaveCalculator();
        assertEquals(2, calculator.carryOver(2));
    }

    @Test
    @DisplayName("BL-30 Субота–понеділок містить один робочий день")
    void countsOneWeekdayFromSaturdayToMonday() {
        LeaveCalculator calculator = new LeaveCalculator();
        assertEquals(1, calculator.durationDays(LocalDate.of(2026, 9, 5), LocalDate.of(2026, 9, 7)));    // MOD-002: відтворюється на модулі v1.
    void countsOneWeekdayFromSaturdayToMonday() {
        LeaveCalculator calculator = new LeaveCalculator();
        assertEquals(1, calculator.durationDays(LocalDate.of(2026, 9, 5), LocalDate.of(2026, 9, 7)));
    }

}
