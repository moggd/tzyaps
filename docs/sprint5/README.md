# Досьє якості · Спринт 5

- [План і критерії випуску](regression-plan.md)
- [Журнал регресії](regression-log.xlsx) · [Метрики й формули](metrics.md)
- [Матриця простежуваності](traceability-matrix.xlsx)
- [Повторна перевірка дефектів](defects-regression.md)
- [Звіт про якість](quality-report.pdf) · [редагований DOCX](quality-report.docx)
- [Презентація до захисту](presentation.pdf)

- [Технічна рецензія](technical-review.md) · [Чекліст рецензента](review-checklist.md) · [Пакет GitHub Issues](issues-publication.md)
- [Завдання та доповідачі](tasks.md) · [Ретроспектива семестру](retro-semester.md)
- [Підсумковий аудит](final-audit.md)

Після злиття чотирьох власних PR зіставлено 149 пар. JUnit виконано 29.11.2026 з c5d12fc. Початковий набір — 116 Passed, 31 Failed, 2 Blocked. У регресії — 128 Passed, 19 Failed, 2 Blocked. Pass rate виконань — 87,1%. За 143 унікальними сценаріями та викликами повтор дав 122 Passed, 19 Failed, 2 Blocked, тобто 86,5%. Відкрита регресія MOD-008 і невиконаний поріг pass rate обґрунтовують No-Go для продукту.

Окреме [відтворення сценарію Selenium IDE](ui/selenium-ide-recorded-replay.log) завершилось успішно. У 149 пар враховано підтверджені браузерні та WebDriver-прогони 28.11.2026 і підсумковий JUnit-прогін 29.11.2026. Роман підтвердив 128/19/2 і No-Go, Артем — 87,1%. Підтвердження передав Марко. Підсумкові результати JUnit збіглися з інтеграцією за всіма 95 ключами на кожній версії. [Комплект для викладача](submission-index.md). [Авторські внески](../team/individual-junit.md)
