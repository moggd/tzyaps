# Покриття бізнес-логіки «Персонал+»

Джерело правил — SRS П3 §5, стор. 5–6, та журнал змін редакції 1.1 (верхня межа BL-50). За базовий набір модульних перевірок відповідає Дарнопих Артем, інженер з тестування С4. Чотири класи учасників перевірено в інтеграції й повторно після злиття персональних комітів.

| Вимога | Правило та дані | JUnit |
|---|---|---|
| BL-10 | 2 дні за місяць, максимум 24; 11/12/13 міс., 0 і −1 | LeaveCalculatorTest.accrualCapsAtTwentyFour, rejectsNegativeMonths, keepsAnnualCapAfterTwoYears |
| BL-20 | min(залишок, 5); 4/5/6 днів, 0 і −1 | LeaveCalculatorTest.carryOverCapsAtFive, rejectsNegativeRemainder, capsFullUnusedAnnualAllowance |
| BL-30 | Обидві дати включно, Пн–Пт; один день, перехід через вихідні, нуль робочих днів, інверсія та null | LeaveCalculatorTest.countsWeekdaysInclusively, rejectsInvalidInterval, countsCalendarWeekdaysAcrossNewYear |
| BL-40 | 1 ≤ тривалість ≤ баланс; −1/0/1, 4/5/6 за балансу 5, нульовий баланс | LeaveCalculatorTest.requiresPositiveDurationWithinBalance, allowsMinimumDurationWithExactBalance |
| BL-50 | 0,77 × gross; HALF_UP; нуль, дробова сума, межа ±0,01, від’ємна сума та null | PayrollCalculatorTest.deductsBothTaxesFromGross, rejectsGrossAboveLimit, rejectsInvalidGross, roundsNetUpAtHalfCent |
| BL-60 | monthly / 168 з HALF_UP; 0,83/0,84/0,85 навколо округлення, типові оклади, null та від’ємне число | PayrollCalculatorTest.roundsHourlyRate, rejectsInvalidMonthlySalary, roundsHourlyHalfCentUp |
| BL-70 | Округлена ставка × 1,5 × hours; цілі й дробові години, нулі, HALF_UP, null та від’ємні аргументи | PayrollCalculatorTest.overtimeUsesRoundedHourlyRate, rejectsInvalidOvertimeInputs, usesHalfUpHourlyRateInOvertime, roundsFractionalOvertimeUpAtHalfCent |
| BL-80 | Формат пошти, довжина зони 1/2/3, РНОКПП 9/10/11, зайві символи, дата найму ±1 день, вік ±1 день від 16-річчя, коди помилок, null | EmployeeValidatorTest.validatesEmail, requiresTenTaxIdDigits, hireDateCannotBeInFuture, requiresFullSixteenYears, rejectsMissingDates, validRecordHasNoErrors, returnsEveryApplicableError, rejectsSpaceInEmailLocalPart, acceptsSixteenthBirthdayAcrossYears, returnsOnlyEmailAndAgeErrors, returnsOnlyTaxIdAndHireDateErrors |

Розширений набір охоплює 33 методи й 83 виклики. Додано перехід року, мінімальний точний баланс, округлення половини копійки у трьох правилах, складений набір помилок і перевірки полів BL-80. Висновки про відхилення див. у [протоколі](surefire-summary.md).

## Подані класи та особиста рецензія

| Клас | Вимоги | Автор | Отримана рецензія 28.11.2026 |
|---|---|---|---|
| LeaveAccrualContributionTest | BL-10, BL-20, BL-30 | Микуляк Марко | Лебідь Антон, погоджено |
| PayrollContributionTest | BL-50, BL-60, BL-70 | Гавриш Роман | Микуляк Марко, погоджено |
| EmployeeFieldsContributionTest | BL-80 | Дарнопих Артем | Гавриш Роман і Микуляк Марко, погоджено |
| EmployeeErrorsContributionTest | BL-80 | Лебідь Антон | Дарнопих Артем і Микуляк Марко, погоджено |

Підсумковий прогін охопив 45 методів, 95 викликів на версію. Особисті коміти злиті, рецензії базових класів обліковуються окремо. [Звіряння внесків](team/individual-junit.md) · [Журнал рецензій](team/review-confirmations.md)

[Розподіл рецензування базових класів](team/base-test-reviews.md).

## Дванадцять індивідуальних методів

| Автор · клас і метод | Вимога й перевірений вхід | Очікуваний результат | v1 / v2 | Рецензент |
|---|---|---|---|---|
| Микуляк · `LeaveAccrualContributionTest#accruesFourDaysAfterTwoMonths` | BL-10 · два повні місяці | 4 дні | Passed / Passed | Лебідь |
| Микуляк · `LeaveAccrualContributionTest#carriesTwoUnusedDays` | BL-20 · залишок 2 дні, нижче межі 5 | 2 дні | Passed / Passed | Лебідь |
| Микуляк · `LeaveAccrualContributionTest#countsOneWeekdayFromSaturdayToMonday` | BL-30 · 05–07.09.2026, кінцевий понеділок включно | 1 робочий день | Failed MOD-002 / Passed | Лебідь |
| Гавриш · `PayrollContributionTest#deductsTaxesFromGrossOf42Point42` | BL-50 · 42,42 грн, дробові копійки після податків | 32,66 грн | Failed MOD-003 / Passed | Микуляк |
| Гавриш · `PayrollContributionTest#calculatesHourlyRateFrom16800` | BL-60 · 16 800 грн / 168 год | 100,00 грн | Passed / Passed | Микуляк |
| Гавриш · `PayrollContributionTest#roundsOvertimePayForHalfAnHour` | BL-70 · ставка з окладу 84 грн, 0,5 год, результат до округлення 0,375 | 0,38 грн | Passed / Passed | Микуляк |
| Дарнопих · `EmployeeFieldsContributionTest#rejectsEmailWithNoLocalPart` | BL-80 · порожня частина перед @ | false | Passed / Passed | Гавриш, Микуляк |
| Дарнопих · `EmployeeFieldsContributionTest#rejectsTaxIdWithSpaceAndNineDigits` | BL-80 · 9 цифр і пробіл, загалом 10 символів | false | Passed / Passed | Гавриш, Микуляк |
| Дарнопих · `EmployeeFieldsContributionTest#acceptsLeapDayHireDateBeforeToday` | BL-80 · найм 29.02.2024, поточна дата 01.03.2024 | true | Passed / Passed | Гавриш, Микуляк |
| Лебідь · `EmployeeErrorsContributionTest#reportsOnlyEmailError` | BL-80 · лише пошта invalid | [EMAIL] | Passed / Passed | Дарнопих, Микуляк |
| Лебідь · `EmployeeErrorsContributionTest#reportsOnlyTaxIdError` | BL-80 · 10 символів, літера у РНОКПП | [TAX_ID] | Passed / Passed | Дарнопих, Микуляк |
| Лебідь · `EmployeeErrorsContributionTest#reportsOnlyFutureHireDateError` | BL-80 · найм на один день після поточної дати | [HIRE_DATE] | Passed / Passed | Дарнопих, Микуляк |

[PR та підсумкові прогони](team/individual-junit.md) · [Зафіксовані особисті рецензії](team/review-confirmations.md).
