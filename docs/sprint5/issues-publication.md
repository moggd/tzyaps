# Реєстр GitHub Issues і порядок публікації досьє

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
| BUG-003 | GUI-50, S-10 · TC-022, TC-042 | Major / P3 | Open |
| BUG-010 | GUI-50, S-10 · TC-021 | Major / P3 | Open |
| BUG-011 | GUI-50, S-10 · TC-043 | Major / P3 | Open |
| BUG-013 | GUI-80 · TC-035 | Normal / P3 | Open |
| BUG-014 | SRS 1.1 §4, рядок сповіщення без ID · TC-036 | Trivial / P3 | Open |
| BUG-015 | GUI-40, U-10 · TC-039 | Minor / P3 | Open |
| BUG-016 | F-60 · TC-047 | Normal / P3 | Open |

Кроки, очікувані та фактичні результати, час, виконавець і область рецензії — у [картках С3](../sprint3/bug-reports.md). Докази прогонів А/Б — у [журналі С3](../sprint3/execution-log.xlsx) і [журналі регресії](regression-log.xlsx). GUI-90 залишається вимогою до форми кандидата.

## Вісім карток Java

| ID | Вимога та ключ у Surefire | Severity / priority | Стан після реєстрації і внесення результату v2 |
|---|---|---|---|
| MOD-001 | BL-10 · `LeaveCalculatorTest#accrualCapsAtTwentyFour` | Major / P2 | Closed, verified для перевіреного входу |
| MOD-002 | BL-30 · `LeaveCalculatorTest#countsWeekdaysInclusively` | Major / P2 | Closed, verified для перевірених входів |
| MOD-003 | BL-50 · `PayrollCalculatorTest#deductsBothTaxesFromGross` | Critical / P2 | Closed, verified для перевірених входів |
| MOD-004 | BL-60 · `PayrollCalculatorTest#roundsHourlyRate` | Minor / P3 | Open, відтворюється на v2 |
| MOD-005 | BL-80 · `EmployeeValidatorTest#requiresTenTaxIdDigits` | Major / P2 | Closed, verified для перевірених входів |
| MOD-006 | BL-80 · `EmployeeValidatorTest#requiresFullSixteenYears` | Major / P2 | Open, відтворюється на v2 |
| MOD-007 | BL-50 (SRS 1.1) · `PayrollCalculatorTest#rejectsGrossAboveLimit` | Major / P2 | Open, відтворюється на v2 |
| MOD-008 | BL-40 · `LeaveCalculatorTest#requiresPositiveDurationWithinBalance[5]`, `LeaveCalculatorTest#allowsMinimumDurationWithExactBalance` | Major / P2 | Open, регресія v2 |

Перенести симптоми v1 і повтор v2 з [карток С4](../sprint4/module-defects.md) і [реєстру С5](defects-regression.md). Для кожного ключа дати посилання на XML відповідного класу в `surefire-final-v1/` і `surefire-final-v2/`, середовище та час із відповідних [протоколів](../surefire-summary.md). Позначку Reopened у GitHub використовувати лише за наявності фактичного попереднього закриття. Два додаткові спостереження BL-10/BL-30 залишаються в [триажі](defects-regression.md#спостереження-поза-звітним-набором). F-50 залишається кандидатом С2, TC-026 і TC-030 залишаються Blocked.

## Початковий порядок публікації та збереження авторства

1. Після дозволу зафіксувати затверджений SHA, перевірити доступ викладача та узгоджений порядок подачі. Прочитати поточні віддалені SHA `main` і `codex/sprints-3-5-audit` та правила захисту `main`. Перевірити, що віддалений стан сумісний із підготовленою історією. Якщо зʼявилися нові віддалені коміти або обмеження на спосіб злиття, зупинити публікацію до звірки.
2. Перевірити `git diff --check`, склад файлів від віддаленого `main` і коміти, що стануть доступними на сервері. Просканувати їхній вміст і журнали на ключі, паролі, токени й персональні дані. Переглянути знімки, XML, архіви та метадані DOCX/XLSX/PDF. Перевірити, що локальні нотатки, оригінали матеріалів викладача, файл доступу до підготовленого ESS та сторонній локальний ZIP відсутні в історії, яка публікується. Виявлені витоки зупиняють публікацію до узгодженої реакції.
3. Перевірити `git merge-base --is-ancestor SHA <затверджений-SHA>` для чотирьох комітів внесків і звірити авторів за [реєстром](../team/individual-junit.md).

   - Роман · `237e898077e0aee68fa7cb0abe7e7d78eb746640`
   - Артем · `84b907783ea0ec74d6fabb90d1d0b2171e8325c6`
   - Антон · `e7e147f3834dbb9de07604e2dcdf6d586a751b3e`
   - Марко · `56bde8337f71af7f8607dbff52f7da33779ba2ef`

4. За дозволом на push опублікувати лише робочу гілку звичайним push. Відкрити PR з `codex/sprints-3-5-audit` у `main`. За дозволом на інтеграцію використати **Create a merge commit**, щоб зберегти коміти авторів і наявні PR #4–#7. Обійти правила, використати force push або інтегрувати через squash/rebase цим планом не передбачено. Після інтеграції звірити чотири SHA та авторів у віддаленій `main`, доступність README, артефактів і посилань із правами викладача.
5. За дозволом на зміни Issues перечитати #1 і #2 та пошукати всі локальні ID, включно із закритими картками. Додати лише відсутні ID, кожному картку з відтворенням, середовищем, точним часом і часовою зоною, очікуванням, фактом, відповідальними та підтвердженою рецензією, якщо є. Використати посилання на зафіксований коміт із дозволеним доступом. Застосувати наявні узгоджені мітки. Звірити фактичні номери, стани і доступність посилань та записати їх у реєстрі.
