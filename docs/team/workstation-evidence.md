# Перевірка робочих місць · С4

За методичкою С4, с. 15, на кожному робочому місці перевіряють `mvn -v` з JDK 17 та виконують `mvn test` у `code/starter/`. Сім знімків передав і розподілив за учасниками Микуляк Марко. Розподіл звірено з видимим середовищем, Maven, JDK, назвою Starter, результатом і часом.

Усі чотири проходи від 29.11.2026 показують **Maven 3.10.2, JDK 17.0.21.1, 7 тестів, 0 failures, 0 errors, 0 skipped і BUILD SUCCESS**.

| Учасник | ОС і постачальник JDK | Час завершення, UTC+02:00 | Докази |
|---|---|---|---|
| Микуляк Марко | macOS, Homebrew | 20:49:16 | [mvn -v](../sprint4/workstation-evidence/marko/mvn-version.png) · [mvn test](../sprint4/workstation-evidence/marko/mvn-test.png) |
| Гавриш Роман | Windows 11, Microsoft | 20:30:21 | [Обидві команди](../sprint4/workstation-evidence/roman/mvn-both.png) |
| Дарнопих Артем | Windows 10, Eclipse Adoptium | 20:42:46 | [mvn -v](../sprint4/workstation-evidence/artem/mvn-version.png) · [Результат Starter](../sprint4/workstation-evidence/artem/mvn-test.png) |
| Лебідь Антон | Windows 11, Eclipse Adoptium | 20:22:30 | [mvn -v](../sprint4/workstation-evidence/anton/mvn-version.png) · [mvn test](../sprint4/workstation-evidence/anton/mvn-test.png) |

Стан: перевірку середовища підтверджено для всіх чотирьох. На другому знімку Артема видно клас `ua.kpi.tzyapz.starter.CalculatorTest`, підсумок, час і робочу папку `code\starter`; початкова команда поза кадром. На знімку версії Maven видно JDK 17 і ту саму папку. Попередні повідомлення про JDK 25 у Артема й JDK 21 у Антона стосуються їхніх ранніх запусків.

Окремий технічний прогін Codex на Mac Марка завершився о 20:42:31 UTC+02:00. Збережено [версію Maven](../sprint4/workstation-marko/mvn-version.log) і [лог тестів](../sprint4/workstation-marko/mvn-test.log). Ці логи й особисті PNG належать двом різним запускам. У копії лога `mvn test` вилучено лише кінцеві пробіли.

## Оригінали й копії

Оригінальні PNG і JPG залишені в локальній `.qa-local/workstation-evidence/`. До досьє додано PNG-копії без метаданих. У знімках із локальними іменами облікових записів та зайвими частинами шляхів ці області закриті. Версії, підсумки, часи й видимі команди не змінено. [Контрольні суми та перелік копій](../sprint4/workstation-evidence/README.md).
