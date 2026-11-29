# Досьє якості · Спринт 4

| Критерій для 4 осіб | Норма | Фактичні докази |
|---|---:|---|
| JUnit методи | ≥16 | 45 методів, 95 викликів у підсумковому прогоні гілки · [матриця](../coverage-matrix.md) |
| WebDriver | ≥6 | 6 Passed в історичному прогоні 28.11. Адресні запуски новішої редакції збережено окремо. [Сценарії та протокол](../ui-scenarios.md) |
| Різні дефекти модуля v1 | ≥4 | 6 за SRS 1.0, ще 1 за правкою BL-50 · [картки](module-defects.md) |
| Selenium IDE | 1–2 | 1 записаний сценарій SIDE, Java-експорт і успішне відтворення · [протокол](../ui-scenarios.md) |
| Внесок кожного студента | ≥3 методи | По три методи, чотири особисті PR злиті · [результати](../team/individual-junit.md) |
| Starter на робочих місцях | Maven на JDK 17 і 7/7 | Підтверджено на чотирьох робочих місцях. Сім знімків перевірено. [Реєстр](../team/workstation-evidence.md) |
| Рецензування кожного класу | Рецензія зміненого UI-класу очікується | Збережено погодження чотирьох авторських і трьох незмінених базових класів. Погодження Марка для `OrangeHrmUiTest` стосується `04fcef9`. [Реєстр](../team/base-test-reviews.md) · [межі рецензії UI](../team/orangehrm-ui-personal-review.md) |

У підсумковому прогоні 21 падіння JUnit на v1 охоплює сім окремих причин. Два додані випадки відтворюють наявні MOD-002 та MOD-003. Виконання підтверджують [підсумкові звіти Surefire](../sprint5/surefire-final-v1/). Код модуля використано з архіву викладача.

**Mac Микуляка Марка, 29.11.2026.** [Вивід `mvn -v`](workstation-marko/mvn-version.log) · [вивід `mvn test`](workstation-marko/mvn-test.log). У доказах видно Maven 3.10.2, JDK 17.0.21.1 та 7/7. Особистий запуск о 20:49:16 має окремі [PNG версії](workstation-evidence/marko/mvn-version.png) і [PNG результату](workstation-evidence/marko/mvn-test.png). [Картка рецензії OrangeHrmUiTest](../team/orangehrm-ui-personal-review.md).

## Відтворення запусків

Виконуйте команди з кореня репозиторію. Потрібні Python 3, JDK 17, Maven, Chrome для WebDriver та доступ до demo. Завантажте оригінальні ZIP спринтів 4 і 5 з курсу у `_materials/`. Скрипт перевіряє SHA-256 і розпаковує лише модуль `personal`. Файли модуля залишаються локально. Підготовка v2 копіює актуальні тестові файли з тієї самої копії Git.

```sh
mvn -v
python3 scripts/prepare-module.py v1 _materials/*4_code.zip
mvn clean test
mvn -Dtest=OrangeHrmUiTest -DexcludedGroups=none test
python3 scripts/prepare-module.py v2 _materials/*5_code.zip
mvn -f .qa-local/v2/pom.xml clean test
```

Перед прогоном перевірте, що саме Maven використовує JDK 17. На macOS можна встановити `openjdk@17` через Homebrew та встановити `JAVA_HOME="$(brew --prefix openjdk@17)/libexec/openjdk.jdk/Contents/Home"`. Наведені команди модульного прогону повертають ненульовий код через відтворені дефекти. Surefire зберігає результати в `target/surefire-reports` кожної копії.

Для запуску лише WebDriver вкажіть обидва параметри `-Dtest=OrangeHrmUiTest -DexcludedGroups=none`. Без фільтра Maven включить і модульні тести. Опційна перевірка форми Leave потребує змінних середовища `ORANGEHRM_ESS_USERNAME` і `ORANGEHRM_ESS_PASSWORD` для власного синтетичного ESS. Без них базові сценарії запускаються окремо. Не зберігайте ці значення в репозиторії.

Якщо існує попередня підготовлена копія `.qa-local/v2`, скрипт захищає її від перезапису зміненими тестовими файлами. Для перевірки іншої редакції підготуйте v2 у новій робочій копії Git. Для Selenium IDE відкрийте файл `selenium-ide/personal.side` і запустіть TC032 Empty Login. Підсумок v1/v2 з фактичними падіннями — [протокол](../surefire-summary.md).
