# Реєстр дефектів у GitHub

У трекері 17 карток. Синхронізація після повтору 30.11.2026 додала результати й рецензії. Фактичні стани збережено: 13 Open і 4 Closed. Активні MOD-004/006/007 мають мітку `status:reopened`.

## Опубліковані картки

| Локальний ID | GitHub | Стан | Доказ синхронізації |
|---|---|---|---|
| BUG-001 | [#2](https://github.com/moggd/tzyaps/issues/2) | Open | [Коментар](https://github.com/moggd/tzyaps/issues/2#issuecomment-7284938039) |
| BUG-002 | [#1](https://github.com/moggd/tzyaps/issues/1) | Open | [Коментар](https://github.com/moggd/tzyaps/issues/1#issuecomment-7284937163) |
| BUG-003 | [#8](https://github.com/moggd/tzyaps/issues/8) | Open | [Коментар](https://github.com/moggd/tzyaps/issues/8#issuecomment-7284958077) |
| BUG-010 | [#9](https://github.com/moggd/tzyaps/issues/9) | Open | [Коментар](https://github.com/moggd/tzyaps/issues/9#issuecomment-7284959421) |
| BUG-011 | [#10](https://github.com/moggd/tzyaps/issues/10) | Open | [Коментар](https://github.com/moggd/tzyaps/issues/10#issuecomment-7284960928) |
| BUG-013 | [#11](https://github.com/moggd/tzyaps/issues/11) | Open | [Коментар](https://github.com/moggd/tzyaps/issues/11#issuecomment-7284961682) |
| BUG-014 | [#12](https://github.com/moggd/tzyaps/issues/12) | Open | [Коментар](https://github.com/moggd/tzyaps/issues/12#issuecomment-7284962690) |
| BUG-015 | [#13](https://github.com/moggd/tzyaps/issues/13) | Open | [Коментар](https://github.com/moggd/tzyaps/issues/13#issuecomment-7284964104) |
| BUG-016 | [#14](https://github.com/moggd/tzyaps/issues/14) | Open | [Коментар](https://github.com/moggd/tzyaps/issues/14#issuecomment-7284964825) |
| MOD-001 | [#15](https://github.com/moggd/tzyaps/issues/15) | Closed | [Коментар](https://github.com/moggd/tzyaps/issues/15#issuecomment-7284966319) |
| MOD-002 | [#16](https://github.com/moggd/tzyaps/issues/16) | Closed | [Коментар](https://github.com/moggd/tzyaps/issues/16#issuecomment-7284967930) |
| MOD-003 | [#17](https://github.com/moggd/tzyaps/issues/17) | Closed | [Коментар](https://github.com/moggd/tzyaps/issues/17#issuecomment-7284969632) |
| MOD-004 | [#18](https://github.com/moggd/tzyaps/issues/18) | Open | [Коментар](https://github.com/moggd/tzyaps/issues/18#issuecomment-7284971116) |
| MOD-005 | [#19](https://github.com/moggd/tzyaps/issues/19) | Closed | [Коментар](https://github.com/moggd/tzyaps/issues/19#issuecomment-7284972510) |
| MOD-006 | [#20](https://github.com/moggd/tzyaps/issues/20) | Open | [Коментар](https://github.com/moggd/tzyaps/issues/20#issuecomment-7284974163) |
| MOD-007 | [#21](https://github.com/moggd/tzyaps/issues/21) | Open | [Коментар](https://github.com/moggd/tzyaps/issues/21#issuecomment-7284975842) |
| MOD-008 | [#22](https://github.com/moggd/tzyaps/issues/22) | Open | [Коментар](https://github.com/moggd/tzyaps/issues/22#issuecomment-7284976618) |

## Оновлення двох наявних карток

| Картка | Зміна та стан |
|---|---|
| [#1](https://github.com/moggd/tzyaps/issues/1) · BUG-002 · F-30 | У картці зафіксовано TC-006/025, час і докази. Major / P3, Open. |
| [#2](https://github.com/moggd/tzyaps/issues/2) · BUG-001 · F-130 | У картці зафіксовано TC-018/023, XML RSS із власними вакансіями та P3. Open до визначення прийнятності агрегованого RSS. Закриття як «не відтворено» потребує погодженого критерію та дозволу на зміну стану. |

## Сім доданих карток публічного demo

| ID | Вимога, кейси | Severity / priority | Стан |
|---|---|---|---|
| BUG-003 | GUI-50 (основна), S-10 (вторинна) · TC-022, TC-042 | Major / P3 | Open |
| BUG-010 | GUI-50 (основна), S-10 (вторинна) · TC-021 | Major / P3 | Open |
| BUG-011 | GUI-50 (основна), S-10 (вторинна) · TC-043 | Major / P3 | Open |
| BUG-013 | GUI-80 · TC-035 | Normal / P3 | Open |
| BUG-014 | SRS 1.1 §4, рядок сповіщення без ID · TC-036 | Trivial / P3 | Open |
| BUG-015 | GUI-40 (основна), U-10 (вторинна) · TC-039 | Minor / P3 | Open |
| BUG-016 | F-60 · TC-047 | Normal / P3 | Open |

Кроки, очікувані та фактичні результати, час, виконавець і область рецензії — у [картках С3](../sprint3/bug-reports.md). Докази прогонів А/Б — у [журналі С3](../sprint3/execution-log.xlsx) і [журналі регресії](regression-log.xlsx). GUI-90 залишається вимогою до форми кандидата.

## Вісім карток Java

| ID | Вимога та ключ у Surefire | Severity / priority | Стан після реєстрації і внесення результату v2 |
|---|---|---|---|
| MOD-001 | BL-10 · `LeaveCalculatorTest#accrualCapsAtTwentyFour` | Major / P3 | Closed, verified для перевіреного входу |
| MOD-002 | BL-30 · `LeaveCalculatorTest#countsWeekdaysInclusively` | Major / P3 | Closed, verified для перевірених входів |
| MOD-003 | BL-50 · `PayrollCalculatorTest#deductsBothTaxesFromGross` | Critical / P3 | Closed, verified для перевірених входів |
| MOD-004 | BL-60 · `PayrollCalculatorTest#roundsHourlyRate` | Minor / P3 | Reopened · повторно відтворено на v2 |
| MOD-005 | BL-80 · `EmployeeValidatorTest#requiresTenTaxIdDigits` | Major / P3 | Closed, verified для перевірених входів |
| MOD-006 | BL-80 · `EmployeeValidatorTest#requiresFullSixteenYears` | Major / P3 | Reopened · повторно відтворено на v2 |
| MOD-007 | BL-50 (SRS 1.1) · `PayrollCalculatorTest#rejectsGrossAboveLimit` | Major / P3 | Reopened · повторно відтворено на v2 |
| MOD-008 | BL-40 · `LeaveCalculatorTest#requiresPositiveDurationWithinBalance[5]`, `LeaveCalculatorTest#allowsMinimumDurationWithExactBalance` | Major / P2 | Open, регресія v2 |

Симптоми v1 і повтор v2 наведено з [карток С4](../sprint4/module-defects.md) і [реєстру С5](defects-regression.md). Для кожного ключа доступні посилання на XML відповідного класу в `surefire-final-v1/` і `surefire-final-v2/`, середовище та час із відповідних [протоколів](../surefire-summary.md). Дефекти, які повторно відтворилися на v2, мають навчальний статус Reopened і технічний стан GitHub Open. Два додаткові спостереження BL-10/BL-30 залишаються в [триажі](defects-regression.md#спостереження-поза-звітним-набором). F-50 залишається кандидатом С2, TC-026 і TC-030 залишаються Blocked.

[Основні вимоги й узгоджений облік станів](defect-traceability.md).

## Синхронізація рецензій, пріоритетів і станів

У картках #15–21 зафіксовано рецензію Микуляка Марка від 30.11.2026. Для #15, #16, #17, #19, #20 та #21 P2 замінено на P3 за С3 §4.13. Відтворення дійшло до Failed, підтверджених заблокованих кейсів немає. #18 зберегла P3. Severity кожної картки збережено. [Рецензія карток](../sprint4/module-defects.md#особиста-рецензія-карток).

Стани MOD-004, MOD-006 і MOD-007 за навчальним циклом позначено `status:reopened`. Технічний GitHub Open збережено. У коментарях зазначено результат на v2 і час 30.11.2026, 17:09:27 за Києвом. [MOD-004](https://github.com/moggd/tzyaps/issues/18#issuecomment-7284971116) · [MOD-006](https://github.com/moggd/tzyaps/issues/20#issuecomment-7284974163) · [MOD-007](https://github.com/moggd/tzyaps/issues/21#issuecomment-7284975842).

У #8, #9 і #10 основна вимога GUI-50, вторинна S-10. У #13 основна GUI-40, вторинна U-10. У #18 основна BL-60, вторинна BL-70. Дефект у щільності враховується лише за основною вимогою. Нові докази наявні в усіх 17 картках, зокрема [XML вакансій BUG-001](https://github.com/moggd/tzyaps/issues/2#issuecomment-7284938039) та [повтор регресії MOD-008](https://github.com/moggd/tzyaps/issues/22#issuecomment-7284976618). [Браузерний журнал](regression-2026-11-30/browser-results.json) · [Журнал Maven v2](regression-2026-11-30/surefire/v2/maven.log).
