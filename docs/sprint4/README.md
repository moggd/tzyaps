# Досьє якості · Спринт 4

| Критерій для 4 осіб | Норма | Фактичні докази |
|---|---:|---|
| JUnit методи | ≥16 | 45 методів, 95 викликів у підсумковому прогоні гілки · [матриця](../coverage-matrix.md) |
| WebDriver | ≥6 | 6 методів, 6 Passed · [сценарії та протокол](../ui-scenarios.md) |
| Різні дефекти модуля v1 | ≥4 | 6 за SRS 1.0, ще 1 за правкою BL-50 · [картки](module-defects.md) |
| Selenium IDE | 1–2 | 1 записаний сценарій SIDE, Java-експорт і успішне відтворення · [протокол](../ui-scenarios.md) |
| Внесок кожного студента | ≥3 методи | По три методи, чотири особисті PR злиті · [результати](../team/individual-junit.md) |
| Starter на робочих місцях | Maven на JDK 17 і 7/7 | Підтверджено на чотирьох робочих місцях. Сім знімків перевірено. [Реєстр](../team/workstation-evidence.md) |
| Рецензування кожного класу | 100% | Чотири базові й чотири авторські класи пройшли рецензування. OrangeHrmUiTest погоджено з некритичними зауваженнями. [Реєстр](../team/base-test-reviews.md) · [журнал](../team/review-confirmations.md) |

У підсумковому прогоні 21 падіння JUnit на v1 охоплює сім окремих причин. Два додані випадки відтворюють наявні MOD-002 та MOD-003. Виконання підтверджують [підсумкові звіти Surefire](../sprint5/surefire-final-v1/). Код модуля використано з архіву викладача.

**Mac Микуляка Марка, 29.11.2026.** [Вивід `mvn -v`](workstation-marko/mvn-version.log) · [вивід `mvn test`](workstation-marko/mvn-test.log). У доказах видно Maven 3.10.2, JDK 17.0.21.1 та 7/7. Особистий запуск о 20:49:16 має окремі [PNG версії](workstation-evidence/marko/mvn-version.png) і [PNG результату](workstation-evidence/marko/mvn-test.png). [Картка рецензії OrangeHrmUiTest](../team/orangehrm-ui-personal-review.md).
