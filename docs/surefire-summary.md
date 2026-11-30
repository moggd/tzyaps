# Протокол запуску JUnit

28.11.2026, macOS 27.2.1, JDK 17, Maven 3.10.2, JUnit 5.10.2. Початковий `code/starter` — 7 пройшли, 0 падінь. Власний набір — [33 тест-методи](coverage-matrix.md), 83 запуски на версію з урахуванням параметризації.

| Версія | Passed | Failed | Errors | Skipped | Доказ |
|---|---:|---:|---:|---:|---|
| personal v1 | 64 | 19 | 0 | 0 | [Surefire v1](sprint5/surefire-v1/) |
| personal v2 | 74 | 9 | 0 | 0 | [Surefire v2](sprint5/surefire-v2/) |

Команди `mvn clean test` і `mvn -f .qa-local/v2/pom.xml clean test` завершилися ненульовим кодом через невдалі твердження. Падіння v1 охоплюють [сім дефектів](sprint4/module-defects.md). Повторна перевірка встановила [чотири виправлення, три відтворені дефекти й одну регресію](sprint5/defects-regression.md). Протокол стосується Java-модуля, прогони WebDriver оформлено окремо.

Попередній набір із 71 виклику задокументовано у Git до розширення. Обидва нові прогони виконано з однаковими 33 методами та тими самими параметризаціями. Додані падіння мають відповідні MOD-ID.

## Інтеграційна перевірка з отриманими внесками

Окремі тимчасові копії, 28.11.2026, JDK 17, Maven 3.10.2. До 33 наявних методів додано 12 переданих методів. У кожному модулі виконано `clean test` з однаковими тестовими файлами, 45 методів і 95 викликів.

| Версія | Passed | Failed | Errors | Skipped | Особисті тести | Доказ |
|---|---:|---:|---:|---:|---:|---|
| personal v1 | 74 | 21 | 0 | 0 | 10/12 | [Surefire інтеграція v1](sprint5/surefire-integration-v1/) |
| personal v2 | 86 | 9 | 0 | 0 | 12/12 | [Surefire інтеграція v2](sprint5/surefire-integration-v2/) |

У повному наборі Maven повернув код 1 на обох версіях через невдалі твердження. Два додані падіння v1 відповідають MOD-002 і MOD-003. Підсумковий повтор із гілки наведено нижче. [Перевірка авторських класів](team/individual-junit.md)

## Підсумковий прогін після злиття

29.11.2026 о 20:26:56 UTC+02:00 завершено два запуски `mvn clean test` на оригінальних модулях з архівів С4 і С5. Тести в обох копіях узяті з коміту [c5d12fc](https://github.com/moggd/tzyaps/commit/c5d12fc08233e9c6a56df676eb11eaab3c1914fa), 45 методів і 95 викликів на версію. У протоколах замінено локальні шляхи й ім’я користувача. Результати тестів збережено.

| Модуль | Passed | Failed | Errors | Skipped | Доказ |
|---|---:|---:|---:|---:|---|
| v1 | 74 | 21 | 0 | 0 | [XML, TXT і Maven](sprint5/surefire-final-v1/) |
| v2 | 86 | 9 | 0 | 0 | [XML, TXT і Maven](sprint5/surefire-final-v2/) |

Усі 95 ключів, результати та повідомлення тверджень для кожної версії збіглися з інтеграцією від 28.11. Обидва запуски повернули код 1 через невдалі твердження. Індивідуальні методи дали 10/12 на v1 та 12/12 на v2. [Реєстр PR і SHA](team/individual-junit.md)

## Повний перелік невдалих викликів v1 · 29.11.2026

Джерело — збережені XML підсумкового прогону v1. Індекси в квадратних дужках відповідають викликам параметризованого методу. MOD-ID звірено з журналом регресії.

| Метод і виклик Surefire | MOD | Повідомлення твердження | XML |
|---|---|---|---|
| `EmployeeValidatorTest.requiresFullSixteenYears(int, boolean)[1]` | MOD-006 | `expected: <false> but was: <true>` | [Surefire](sprint5/surefire-final-v1/TEST-ua.kpi.tzyapz.personal.EmployeeValidatorTest.xml) |
| `EmployeeValidatorTest.requiresTenTaxIdDigits(String, boolean)[1]` | MOD-005 | `expected: <false> but was: <true>` | [Surefire](sprint5/surefire-final-v1/TEST-ua.kpi.tzyapz.personal.EmployeeValidatorTest.xml) |
| `LeaveAccrualContributionTest.countsOneWeekdayFromSaturdayToMonday` | MOD-002 | `expected: <1> but was: <0>` | [Surefire](sprint5/surefire-final-v1/TEST-ua.kpi.tzyapz.personal.LeaveAccrualContributionTest.xml) |
| `LeaveCalculatorTest.accrualCapsAtTwentyFour(int, int)[6]` | MOD-001 | `expected: <24> but was: <26>` | [Surefire](sprint5/surefire-final-v1/TEST-ua.kpi.tzyapz.personal.LeaveCalculatorTest.xml) |
| `LeaveCalculatorTest.countsCalendarWeekdaysAcrossNewYear` | MOD-002 | `expected: <2> but was: <1>` | [Surefire](sprint5/surefire-final-v1/TEST-ua.kpi.tzyapz.personal.LeaveCalculatorTest.xml) |
| `LeaveCalculatorTest.countsWeekdaysInclusively(int, int, int)[1]` | MOD-002 | `expected: <1> but was: <0>` | [Surefire](sprint5/surefire-final-v1/TEST-ua.kpi.tzyapz.personal.LeaveCalculatorTest.xml) |
| `LeaveCalculatorTest.countsWeekdaysInclusively(int, int, int)[2]` | MOD-002 | `expected: <5> but was: <4>` | [Surefire](sprint5/surefire-final-v1/TEST-ua.kpi.tzyapz.personal.LeaveCalculatorTest.xml) |
| `LeaveCalculatorTest.countsWeekdaysInclusively(int, int, int)[3]` | MOD-002 | `expected: <2> but was: <1>` | [Surefire](sprint5/surefire-final-v1/TEST-ua.kpi.tzyapz.personal.LeaveCalculatorTest.xml) |
| `LeaveCalculatorTest.keepsAnnualCapAfterTwoYears` | MOD-001 | `expected: <24> but was: <48>` | [Surefire](sprint5/surefire-final-v1/TEST-ua.kpi.tzyapz.personal.LeaveCalculatorTest.xml) |
| `PayrollCalculatorTest.deductsBothTaxesFromGross(BigDecimal, BigDecimal)[4]` | MOD-003 | `expected: <7700.00> but was: <7790.00>` | [Surefire](sprint5/surefire-final-v1/TEST-ua.kpi.tzyapz.personal.PayrollCalculatorTest.xml) |
| `PayrollCalculatorTest.deductsBothTaxesFromGross(BigDecimal, BigDecimal)[5]` | MOD-003 | `expected: <9506.17> but was: <9617.28>` | [Surefire](sprint5/surefire-final-v1/TEST-ua.kpi.tzyapz.personal.PayrollCalculatorTest.xml) |
| `PayrollCalculatorTest.deductsBothTaxesFromGross(BigDecimal, BigDecimal)[6]` | MOD-003 | `expected: <7699999.99> but was: <7789999.99>` | [Surefire](sprint5/surefire-final-v1/TEST-ua.kpi.tzyapz.personal.PayrollCalculatorTest.xml) |
| `PayrollCalculatorTest.deductsBothTaxesFromGross(BigDecimal, BigDecimal)[7]` | MOD-003 | `expected: <7700000.00> but was: <7790000.00>` | [Surefire](sprint5/surefire-final-v1/TEST-ua.kpi.tzyapz.personal.PayrollCalculatorTest.xml) |
| `PayrollCalculatorTest.rejectsGrossAboveLimit` | MOD-007 | `Expected java.lang.IllegalArgumentException to be thrown, but nothing was thrown.` | [Surefire](sprint5/surefire-final-v1/TEST-ua.kpi.tzyapz.personal.PayrollCalculatorTest.xml) |
| `PayrollCalculatorTest.roundsHourlyHalfCentUp` | MOD-004 | `expected: <0.06> but was: <0.05>` | [Surefire](sprint5/surefire-final-v1/TEST-ua.kpi.tzyapz.personal.PayrollCalculatorTest.xml) |
| `PayrollCalculatorTest.roundsHourlyRate(BigDecimal, BigDecimal)[3]` | MOD-004 | `expected: <0.01> but was: <0.00>` | [Surefire](sprint5/surefire-final-v1/TEST-ua.kpi.tzyapz.personal.PayrollCalculatorTest.xml) |
| `PayrollCalculatorTest.roundsHourlyRate(BigDecimal, BigDecimal)[4]` | MOD-004 | `expected: <0.01> but was: <0.00>` | [Surefire](sprint5/surefire-final-v1/TEST-ua.kpi.tzyapz.personal.PayrollCalculatorTest.xml) |
| `PayrollCalculatorTest.roundsHourlyRate(BigDecimal, BigDecimal)[6]` | MOD-004 | `expected: <148.81> but was: <148.80>` | [Surefire](sprint5/surefire-final-v1/TEST-ua.kpi.tzyapz.personal.PayrollCalculatorTest.xml) |
| `PayrollCalculatorTest.roundsNetUpAtHalfCent` | MOD-003 | `expected: <25.80> but was: <26.10>` | [Surefire](sprint5/surefire-final-v1/TEST-ua.kpi.tzyapz.personal.PayrollCalculatorTest.xml) |
| `PayrollCalculatorTest.usesHalfUpHourlyRateInOvertime` | MOD-004 | `expected: <0.30> but was: <0.15>` | [Surefire](sprint5/surefire-final-v1/TEST-ua.kpi.tzyapz.personal.PayrollCalculatorTest.xml) |
| `PayrollContributionTest.deductsTaxesFromGrossOf42Point42` | MOD-003 | `expected: <32.66> but was: <33.05>` | [Surefire](sprint5/surefire-final-v1/TEST-ua.kpi.tzyapz.personal.PayrollContributionTest.xml) |
