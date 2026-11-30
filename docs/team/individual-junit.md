# Перевірка індивідуальних JUnit-внесків

29.11.2026 · Чотири PR об’єднано в `codex/sprints-3-5-audit` методом merge commit. У кожному PR — один файл і один коміт із підтвердженим GitHub-акаунтом учасника. Підсумковий JUnit-прогін виконано з редакції після всіх чотирьох злиттів.

| Автор і клас | Перевірені правила SRS П3 §5 | v1 | v2 | Рецензенти за відповідями |
|---|---|---|---|---|
| Микуляк Марко · `LeaveAccrualContributionTest` | BL-10: 2 місяці → 4 дні. BL-20: залишок 2 → 2. BL-30: 05–07.09.2026 включно → 1 робочий день. | 2/3. BL-30: 0 замість 1, MOD-002. | 3/3 | Лебідь Антон |
| Гавриш Роман · `PayrollContributionTest` | BL-50: 42.42 × 0.77 → 32.66. BL-60: 16800 / 168 → 100.00. BL-70: 0.50 × 0.5 × 1.5 → 0.38, HALF_UP. | 2/3. BL-50: 33.05 замість 32.66, MOD-003. | 3/3 | Микуляк Марко |
| Дарнопих Артем · `EmployeeFieldsContributionTest` | BL-80: відхилення пошти без локальної частини й РНОКПП із пробілом, прийняття 29.02.2024 до поточної дати 01.03.2024. | 3/3 | 3/3 | Гавриш Роман, Микуляк Марко |
| Лебідь Антон · `EmployeeErrorsContributionTest` | BL-80: один неправильний аргумент і один відповідний код EMAIL, TAX_ID або HIRE_DATE. | 3/3 | 3/3 | Дарнопих Артем, Микуляк Марко |

Усі 12 перевірок скомпілювалися та виконалися на кожній версії. Виправлень у класах за результатами перевірки не потрібно. Відхилення v1 відповідають двом уже зареєстрованим дефектам. Поріг BL-50, доданий у SRS 1.1, не змінює результат для 42,42 грн.

## Реєстр злитих PR

| PR і автор | Особиста гілка | Коміт автора | Merge commit |
|---|---|---|---|
| [#4](https://github.com/moggd/tzyaps/pull/4) · Raman-2313 | `contribution/roman-payroll` | [`237e898077e0aee68fa7cb0abe7e7d78eb746640`](https://github.com/moggd/tzyaps/commit/237e898077e0aee68fa7cb0abe7e7d78eb746640) | [`8fa2c45ac4a4df7206c228661cee43d0ce080206`](https://github.com/moggd/tzyaps/commit/8fa2c45ac4a4df7206c228661cee43d0ce080206) |
| [#5](https://github.com/moggd/tzyaps/pull/5) · Artem-Darnopykh | `contribution/artem-employee-fields` | [`84b907783ea0ec74d6fabb90d1d0b2171e8325c6`](https://github.com/moggd/tzyaps/commit/84b907783ea0ec74d6fabb90d1d0b2171e8325c6) | [`219b3ebd9106bfbe15f3fda98a8ad7d7f3f34065`](https://github.com/moggd/tzyaps/commit/219b3ebd9106bfbe15f3fda98a8ad7d7f3f34065) |
| [#6](https://github.com/moggd/tzyaps/pull/6) · Jonahamore | `contribution/anton-employee-errors` | [`e7e147f3834dbb9de07604e2dcdf6d586a751b3e`](https://github.com/moggd/tzyaps/commit/e7e147f3834dbb9de07604e2dcdf6d586a751b3e) | [`9d2df86a2bccfef72d20a6b31e87fdec0e4d588c`](https://github.com/moggd/tzyaps/commit/9d2df86a2bccfef72d20a6b31e87fdec0e4d588c) |
| [#7](https://github.com/moggd/tzyaps/pull/7) · moggd | `contribution/marko-leave` | [`56bde8337f71af7f8607dbff52f7da33779ba2ef`](https://github.com/moggd/tzyaps/commit/56bde8337f71af7f8607dbff52f7da33779ba2ef) | [`c5d12fc08233e9c6a56df676eb11eaab3c1914fa`](https://github.com/moggd/tzyaps/commit/c5d12fc08233e9c6a56df676eb11eaab3c1914fa) |

У PR #4–#6 вилучено лише порожній рядок перед фінальною дужкою та завершальний перенос рядка. #7 збігається побайтово. Перевірено точне порівняння байтів після цієї однозначної нормалізації, однаковість Java-коду й відсутність інших змін. Обидва батьківські SHA кожного merge-коміту перевірено. Після злиття повторено всі 95 викликів на обох оригінальних модулях. Ключі, стани й повідомлення тверджень повністю збіглися з тимчасовою інтеграцією.

| Файл | SHA-256 завантаженого файлу | SHA-256 раніше перевіреного файлу |
|---|---|---|
| `PayrollContributionTest.java` | `c5ca2c31504ffe945d5b044b8ad7810665b5941f715f58ca2ea9cc49491f4593` | `6624e531d8ed46613f93316af0cd7a2cfbd63c3c55e5369633cd3c0ff6d0584c` |
| `EmployeeFieldsContributionTest.java` | `f6a503028a4a79bd75cfebcce29a544b6e25927d79f95ba337c1d579a56915d3` | `e40cace289fa069947b839c0aa85db6b779d98de099e2880ab734fd21f301e1f` |
| `EmployeeErrorsContributionTest.java` | `5b29896d8e6c6a197486b63176df8fb73aa5d98182c3417b240fd3f959b46cd4` | `79ad76226af7009527da95eeea04dffef30360f6c04b7830137f4a2b99c60dcc` |
| `LeaveAccrualContributionTest.java` | `21ce2574e9fe7a7340255049261d48ce4679ac43e13ba0bbfcecba86e790ba76` | `21ce2574e9fe7a7340255049261d48ce4679ac43e13ba0bbfcecba86e790ba76` |

[Підсумкові звіти Surefire](../surefire-summary.md) · [Журнал рецензій](review-confirmations.md) · [Робочі місця](workstation-evidence.md)

## Слід особистих рецензій у GitHub

У кожному з чотирьох PR фактичний рецензент опублікував зі свого акаунта підсумок рецензії від 28.11.2026. У коментарях звірено ім’я класу, рішення та SHA авторського коміту з відповідним PR. Коментарі додано після злиття PR.

| PR | Рецензент | Авторський коміт | Запис рецензії |
|---|---|---|---|
| [#4](https://github.com/moggd/tzyaps/pull/4) | Микуляк Марко · `moggd` | `237e898077e0aee68fa7cb0abe7e7d78eb746640` | [Коментар](https://github.com/moggd/tzyaps/pull/4#issuecomment-7283153083) |
| [#5](https://github.com/moggd/tzyaps/pull/5) | Гавриш Роман · `Raman-2313` | `84b907783ea0ec74d6fabb90d1d0b2171e8325c6` | [Коментар](https://github.com/moggd/tzyaps/pull/5#issuecomment-7283300890) |
| [#6](https://github.com/moggd/tzyaps/pull/6) | Дарнопих Артем · `Artem-Darnopykh` | `e7e147f3834dbb9de07604e2dcdf6d586a751b3e` | [Коментар](https://github.com/moggd/tzyaps/pull/6#issuecomment-7284240498) |
| [#7](https://github.com/moggd/tzyaps/pull/7) | Лебідь Антон · `Jonahamore` | `56bde8337f71af7f8607dbff52f7da33779ba2ef` | [Коментар](https://github.com/moggd/tzyaps/pull/7#issuecomment-7284571877) |
