# Реєстр дефектів у GitHub

30.11.2026 оновлено дві наявні картки й створено 15 нових після звірки відкритих і закритих Issues. Докази у картках посилаються на контрольний SHA 2b79c9fc29684bba47cdef53cd824d775760975a. Стан після синхронізації — 13 Open, 4 Closed.

## Опубліковані картки

| Локальний ID | GitHub | Стан |
|---|---|---|
| BUG-001 | [#2](https://github.com/moggd/tzyaps/issues/2) | Open |
| BUG-002 | [#1](https://github.com/moggd/tzyaps/issues/1) | Open |
| BUG-003 | [#8](https://github.com/moggd/tzyaps/issues/8) | Open |
| BUG-010 | [#9](https://github.com/moggd/tzyaps/issues/9) | Open |
| BUG-011 | [#10](https://github.com/moggd/tzyaps/issues/10) | Open |
| BUG-013 | [#11](https://github.com/moggd/tzyaps/issues/11) | Open |
| BUG-014 | [#12](https://github.com/moggd/tzyaps/issues/12) | Open |
| BUG-015 | [#13](https://github.com/moggd/tzyaps/issues/13) | Open |
| BUG-016 | [#14](https://github.com/moggd/tzyaps/issues/14) | Open |
| MOD-001 | [#15](https://github.com/moggd/tzyaps/issues/15) | Closed |
| MOD-002 | [#16](https://github.com/moggd/tzyaps/issues/16) | Closed |
| MOD-003 | [#17](https://github.com/moggd/tzyaps/issues/17) | Closed |
| MOD-004 | [#18](https://github.com/moggd/tzyaps/issues/18) | Open |
| MOD-005 | [#19](https://github.com/moggd/tzyaps/issues/19) | Closed |
| MOD-006 | [#20](https://github.com/moggd/tzyaps/issues/20) | Open |
| MOD-007 | [#21](https://github.com/moggd/tzyaps/issues/21) | Open |
| MOD-008 | [#22](https://github.com/moggd/tzyaps/issues/22) | Open |

## Оновлення двох наявних карток

| Картка | Зміна та стан |
|---|---|
| [#1](https://github.com/moggd/tzyaps/issues/1) · BUG-002 · F-30 | Додати TC-006/025 з обох прогонів, час, докази, severity Major і P3. Залишити Open. |
| [#2](https://github.com/moggd/tzyaps/issues/2) · BUG-001 · F-130 | Додати TC-018/023, які підтверджують XML RSS і наявність власних вакансій, та P3. Залишити Open до рішення, чи задовольняє вимогу агрегований RSS. Закриття як «не відтворено» потребує погодженого критерію та дозволу на зміну стану. |

## Сім нових карток публічного demo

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

## Підготовлене уточнення станів С5

| Issue | Зміна після дозволу | Результат повтору 29.11.2026, 20:26:56 (Київ) |
|---|---|---|
| [#18 · MOD-004](https://github.com/moggd/tzyaps/issues/18) | Замінити `status:open` на `status:reopened`, залишити GitHub Open | На v2 за окладу 25 000 грн отримано 148,80 грн замість 148,81 грн. Також відтворилися інші набори на округлення. |
| [#20 · MOD-006](https://github.com/moggd/tzyaps/issues/20) | Замінити `status:open` на `status:reopened`, залишити GitHub Open | На v2 за день до 16-річчя отримано `true` замість `false`. |
| [#21 · MOD-007](https://github.com/moggd/tzyaps/issues/21) | Замінити `status:open` на `status:reopened`, залишити GitHub Open | На v2 для 10 000 000,01 грн виняток `IllegalArgumentException` не виник. |

Під час читання трекера 30.11.2026 мітки `status:reopened` ще не було. Після дозволу створити її з описом «Дефект v1 повторно відтворився у v2».

§3.3 методички С5 передбачає навчальний стан Fixed під час передавання v2. Повторне відтворення дає Reopened. У кожному коментарі вказати дату повтору й посилання на відповідний [звіт Surefire v2](surefire-final-v2/). #2 лишається Open до визначення прийнятності агрегованого RSS. Після змін звірити 13 Open, 4 Closed і три мітки `status:reopened`. Технічний стан GitHub уже Open у всіх трьох картках, тому проміжне закриття не потрібне. Пакет підготовлено локально.

Для карток [#8](https://github.com/moggd/tzyaps/issues/8), [#9](https://github.com/moggd/tzyaps/issues/9) і [#10](https://github.com/moggd/tzyaps/issues/10) основна вимога GUI-50, S-10 лишається вторинною. Для [#13](https://github.com/moggd/tzyaps/issues/13) основна вимога GUI-40, U-10 вторинна. Для [#18](https://github.com/moggd/tzyaps/issues/18) основна вимога BL-60, BL-70 вторинна. Якщо поля карток подають обидві вимоги на одному рівні, після дозволу уточнити їхні формулювання за цим переліком.


## Погодження модульних карток і пріоритети

- Для #15–#21 додати запис фактичної рецензії Микуляка Марка від 30.11.2026. Вимоги, кроки, очікуване, фактичне й Severity погоджено. [Реєстр рецензування](../sprint4/module-defects.md#особиста-рецензія-карток).
- Для #15, #16, #17, #19, #20, #21 замінити `priority:P2` на `priority:P3`. За С3 §4.13 P2 потребує заблокованих кейсів з ID. Релевантні виклики мають Failed, обидва історичні Blocked мають інші причини. #18 уже має P3. Застосовувати окремо від станів і зберегти Severity, module та sprint.
- Історичний знімок і зазначені в картках результати прогонів зберігаються. Пакет підготовлено локально.

## Докази для наступного оновлення

- У коментарях #18, #20, #21 і #22 після дозволу додати новий повтор v2 від 30.11.2026 о 17:09:27 (Київ). Зіставлення 95 викликів підтвердило попередні повідомлення і статуси. [XML та Maven v2](regression-2026-11-30/surefire/v2/).
- Для #1, #2 і #8–#14 використати [браузерний журнал](regression-2026-11-30/browser-results.json) з фактичним часом, ID та доказом. Для #2 зафіксувати XML власних вакансій за TC-018 і TC-023. Стан Open зберегти до рішення щодо агрегованого RSS.
- Для чотирьох Closed verified стан не змінювати. Стан GitHub #18, #20 і #21 залишається Open, запланована мітка відображає навчальний Reopened. Зміни пріоритетів #15, #16, #17, #19, #20, #21 та записи рецензії підготовлено вище.
