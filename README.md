# Персонал+ · Досьє якості бригади С

Репозиторій П3 «Персонал+», ФБ-46. [Трекер дефектів](https://github.com/moggd/tzyaps/issues).

- [Спринт 1. Продукт, беклог і процеси](docs/sprint1/product.md)
- [Спринт 2. Вимоги та стратегія](docs/sprint2/SRS-1.1.md) · [Реєстр вимог](docs/sprint2/requirements-defects.xlsx)
- [Спринт 3. Кейси, прогони і дефекти](docs/sprint3/README.md)
- [Спринт 4. Автоматизовані перевірки](docs/sprint4/README.md)
- [Спринт 5. Регресія та готовність](docs/sprint5/README.md)
- [Комплект матеріалів для викладача](docs/sprint5/submission-index.md)
- [Команда і ротація](docs/team/charter.md) · [власні тести та рецензування](docs/team/participation.md)

## Відтворення автоматизованих перевірок

Потрібні Python 3, JDK 17, Maven, Chrome для WebDriver та доступ до demo. Завантажте оригінальні ZIP спринтів 4 і 5 з курсу у `_materials/`. Скрипт перевіряє SHA-256 і розпаковує лише модуль `personal`. Файли модуля залишаються локально. Підготовка v2 копіює актуальні тестові файли з тієї самої копії Git.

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

Якщо існує попередня підготовлена копія `.qa-local/v2`, скрипт захищає її від перезапису зміненими тестовими файлами. Для перевірки іншої редакції підготуйте v2 у новій робочій копії Git. Для Selenium IDE відкрийте файл `selenium-ide/personal.side` і запустіть TC032 Empty Login. Підсумок v1/v2 з фактичними падіннями — [протокол](docs/surefire-summary.md).

Тести розроблено за допомогою Codex. Особисті внески, рецензування та захист підтверджує команда.
