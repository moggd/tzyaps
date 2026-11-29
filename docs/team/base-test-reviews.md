# Рецензування базових тест-класів · С4

Підтвердження від 29.11.2026 передав Марко. [Оригінальні відповіді](base-test-review-responses.md) · [Рецензії авторських класів](review-confirmations.md)

| Рецензент | Базовий клас | Результат і редакція |
|---|---|---|
| Гавриш Роман | [LeaveCalculatorTest](../../src/test/java/ua/kpi/tzyapz/personal/LeaveCalculatorTest.java) | Рецензію завершено 29.11.2026, критичних зауважень немає. Роман через Марка підтвердив редакцію [`04fcef969032dcf8e01ce18a22c5cd0a16c09015`](https://github.com/moggd/tzyaps/commit/04fcef969032dcf8e01ce18a22c5cd0a16c09015). Файл побайтово збігається з поточним. |
| Дарнопих Артем | [PayrollCalculatorTest](../../src/test/java/ua/kpi/tzyapz/personal/PayrollCalculatorTest.java) | Критичних зауважень немає, 29.11.2026. Вказаний `35e7e41` однозначно відповідає [`35e7e418fba2e8e6a8f76c1338c8ea97fa69445c`](https://github.com/moggd/tzyaps/commit/35e7e418fba2e8e6a8f76c1338c8ea97fa69445c). Файл у цій редакції збігається з поточним. |
| Лебідь Антон | [EmployeeValidatorTest](../../src/test/java/ua/kpi/tzyapz/personal/EmployeeValidatorTest.java) | Погоджено за результатами статичного огляду 29.11.2026. [`04fcef969032dcf8e01ce18a22c5cd0a16c09015`](https://github.com/moggd/tzyaps/commit/04fcef969032dcf8e01ce18a22c5cd0a16c09015). Файл у цій редакції збігається з поточним. |
| Микуляк Марко | [OrangeHrmUiTest](../../src/test/java/ua/kpi/tzyapz/personal/ui/OrangeHrmUiTest.java) | Технічний статичний огляд і проєкт висновку готові. Особистий висновок і дата очікуються. [Картка](orangehrm-ui-personal-review.md). |

## Технічне звіряння

- **LeaveCalculatorTest.** Є `@ParameterizedTest` з `@CsvSource`, `assertAll` для некоректного інтервалу, межі BL-10–BL-40, новорічний перехід і перевірки `null`. `@DisplayName` містить BL-ID. MOD-001, MOD-002 і MOD-008 зазначено в коментарях відповідних перевірок. Описані методи є в поточному файлі. Його Git blob `809aab99336c570ed59104441e4934b3ea7707c1` однаковий у `35e7e41`, `04fcef9` і поточній гілці. Роман підтвердив, що читав редакцію `04fcef9` за посиланням, яке йому надіслав Марко. Попередню відповідь щодо `LeaveCalculator.java` для цього запису не використано.
- **PayrollCalculatorTest.** У перевіреній редакції є `BigDecimal`, параметри BL-50–BL-70, точні очікування HALF_UP, межі 0, 0.01, 10000000.00, перевищення 10000000.01 і всі три названі негативні методи. У тестах HALF_UP представлено очікуваними значеннями. Реалізацію округлення перевіряють порівнянням результату.
- **EmployeeValidatorTest.** У підтвердженому SHA є фіксовані дати, граничні дати найму й віку, параметризовані перевірки пошти та РНОКПП, окремі списки кодів помилок. Обсяг підтвердження залишається статичним оглядом.

З базових рецензій очікується особистий висновок Марка після читання `OrangeHrmUiTest`.
