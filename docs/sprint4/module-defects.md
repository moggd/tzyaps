# Дефекти Java-модуля v1

Середовище — оригінальний модуль personal 1.0.0, macOS 27.2.1, OpenJDK 17, Maven 3.10.2, JUnit 5.10.2, Surefire 3.2.5. Відповідальний за модульні перевірки — Дарнопих Артем, інженер з тестування С4. Дата та повний протокол у [звіті Maven](../sprint5/surefire-v1/maven.log). Для відтворення виконати команду `mvn -Dtest=Клас#метод test` на v1 за [інструкцією](../../README.md). Перші шість причин встановлено за правилами початкової SRS, MOD-007 виявлено за зміною 1.1. Картки опубліковано у спільному GitHub-трекері.

| ID · вимога | Метод і вхід | Очікувано | Фактично на v1 | Severity / Priority та наслідок |
|---|---|---|---|---|
| MOD-001 [#15](https://github.com/moggd/tzyaps/issues/15) · BL-10 | LeaveCalculatorTest#accrualCapsAtTwentyFour, 13 місяців | 24 | 26 | Major / P3. Річна квота завищена. |
| MOD-002 [#16](https://github.com/moggd/tzyaps/issues/16) · BL-30 | LeaveCalculatorTest#countsWeekdaysInclusively, 07–11.09.2026 | 5 | 4 | Major / P3. Кінцевий робочий день не списується. Для одного робочого дня повертається 0. |
| MOD-003 [#17](https://github.com/moggd/tzyaps/issues/17) · BL-50 | PayrollCalculatorTest#deductsBothTaxesFromGross, 10 000 грн | 7 700,00 грн | 7 790,00 грн | Critical / P3. Помилкова база військового збору змінює виплату. |
| MOD-004 [#18](https://github.com/moggd/tzyaps/issues/18) · BL-60 | PayrollCalculatorTest#roundsHourlyRate, 25 000 грн | 148,81 грн | 148,80 грн | Minor / P3. Відхилення в копійках на годину накопичується при багаторазовому розрахунку. |
| MOD-005 [#19](https://github.com/moggd/tzyaps/issues/19) · BL-80 | EmployeeValidatorTest#requiresTenTaxIdDigits, 012345678 | false | true | Major / P3. До картки може пройти неповний РНОКПП. |
| MOD-006 [#20](https://github.com/moggd/tzyaps/issues/20) · BL-80 | EmployeeValidatorTest#requiresFullSixteenYears, народження 07.09.2010, найм 06.09.2026 | false | true | Major / P3. Перевірка пропускає найм до досягнення вікової межі. |
| MOD-007 [#21](https://github.com/moggd/tzyaps/issues/21) · BL-50 (1.1) | PayrollCalculatorTest#rejectsGrossAboveLimit, 10 000 000,01 грн | IllegalArgumentException | Обчислення завершилося без винятку | Major / P3. Модуль обчислює виплату за межами явно встановленого діапазону. |

Додаткові незалежні приклади з персональних класів відтворили MOD-002 і MOD-003 на v1. Обидва пройшли на v2. [Результати за класами](../team/individual-junit.md)

## Особиста рецензія карток

Микуляк Марко, 30.11.2026. Рецензент погодив вимоги, кроки відтворення та очікувані й фактичні результати MOD-001–007. Severity усіх семи карток погоджено. Для історичних P2 рецензент зауважив, що підтверджених заблокованих кейсів немає, і доручив уточнити пріоритет за С3 §4.13.

Звірено визначення P1–P3, журнал регресії та записи Surefire: усі випадки дійшли до твердження та мають Failed. TC-026 і TC-030 Blocked з незалежних причин. Для MOD-001/002/003/005/006/007 виправлено локальний Priority з P2 на P3. MOD-004 уже мав P3. Наслідки дефектів і результати тестів збережено. [Записи рецензії та виправлення на GitHub](../sprint5/issues-publication.md#синхронізація-рецензій-пріоритетів-і-станів).

| Картки | Дата й рецензент | Рішення |
|---|---|---|
| MOD-001/002/003/005/006/007 | 30.11.2026 · Микуляк Марко | Погоджено з виправленим зауваженням до Priority. |
| MOD-004 | 30.11.2026 · Микуляк Марко | Погоджено. |

[MOD-001](https://github.com/moggd/tzyaps/issues/15#issuecomment-7284966319) · [MOD-002](https://github.com/moggd/tzyaps/issues/16#issuecomment-7284967930) · [MOD-003](https://github.com/moggd/tzyaps/issues/17#issuecomment-7284969632) · [MOD-004](https://github.com/moggd/tzyaps/issues/18#issuecomment-7284971116) · [MOD-005](https://github.com/moggd/tzyaps/issues/19#issuecomment-7284972510) · [MOD-006](https://github.com/moggd/tzyaps/issues/20#issuecomment-7284974163) · [MOD-007](https://github.com/moggd/tzyaps/issues/21#issuecomment-7284975842)
