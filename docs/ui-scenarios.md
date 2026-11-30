# Сценарії публічного demo

Клас `OrangeHrmUiTest`, окремий Chrome на метод і явні очікування, тег `ui`. Автоматизовано визначені контрольні точки кейсів спринту 3.

| TC · метод | Дія і локатор | Перевірка |
|---|---|---|
| TC-001 · validLoginAndLogout | name=username, name=password, button[type=submit], назви модулів, меню Logout | Форма маскує пароль, відкривається Dashboard, видно ключові модулі, вихід повертає Login |
| TC-002 · invalidPassword | Ввести неправильний пароль один раз, чекати [role=alert] | Invalid credentials за F-20, форма доступна після відмови |
| TC-004 · usernameBelowMinimum | Власний працівник PIM, Admin → Add, ESS, Enabled, коректний пароль і підтвердження. Username із 4 символів, Save | Єдине попередження про мінімум у 5 символів. Маршрут створення лишається. Пошук до й після Save не знаходить імені |
| TC-009 · employeeProfileTabs | PIM → Employee List, точне ім’я власного працівника, Search, результат. Очікування оновленої таблиці, URL і значень профілю | Знайдено власний профіль і 10 вкладок. Personal Details, Contact Details та Job відкривають свої розділи |
| TC-020 · employeeNameRequired | PIM → Add Employee, Save, помилки поряд з name=firstName і name=lastName | Позначка *, два Required, Add Employee лишається відкритою |
| TC-032 · emptyLoginFieldsAreRequired | Login, кнопка submit, Required у власній групі кожного поля | Два Required, поля й маршрут входу лишаються доступними |
| TC-041 · leaveApplicationFormForOwnEmployee | Власний ESS → Leave → Apply, вибрати доступний тип | Leave Balance у форматі N.NN Day(s), видимі From Date, To Date, Comments і Apply. Заявка не подається |

[Тест Selenium IDE TC-032](../selenium-ide/personal.side) додано у форматі SIDE. Використано команди open, click, waitForElementVisible, assertElementPresent, assertText і verifyText. [Java-експорт](../selenium-ide/export/) створено офіційним експортером. Відтворення виконано [Selenium IDE SIDE Runner](sprint4/ui/selenium-ide.log) з одним воркером. У [графічному Selenium IDE](sprint4/ui/selenium-ide-desktop.log) перевірено початкові дев’ять команд. Пізніше натискання Login записано в режимі Record і додано на місце кроку Click. Основний локатор уточнено. [Запис](sprint4/ui/selenium-ide-record.log) · [перший запуск з тайм-аутом](sprint4/ui/selenium-ide-first-replay.log) · [успішне відтворення С4](sprint4/ui/selenium-ide-recorded-replay.log) · [незалежне відтворення С5](sprint5/ui/selenium-ide-recorded-replay.log).

Канонічний SIDE містить дев’ять кроків. Такий самий порядок має Java-експорт: відкриття форми, очікування двох полів, перевірка маскування, Login, очікування й перевірка двох попереджень та перевірка наявності Username. Два додаткові експериментальні кроки запису виконували повторний клік за згенерованим атрибутом і прокрутку. Оригінальний запис збережено в Git у редакції `3dff08f`, а ці кроки вилучено зі сценарію відтворення. [Повторне відтворення дев’яти кроків 30.11.2026](sprint4/ui/teacher-review/selenium-ide-replay.log) завершилося 1/1, у журналі наведено SHA-256 SIDE.

Попередні повні результати WebDriver — [С4](sprint4/ui/maven.log) і [С5](sprint5/ui/maven.log).

## Додаткові перевірки WebDriver від 29.11.2026

Історичний прогін 28.11 включає шість методів. Код цієї редакції має окрему особисту рецензію Марка від 29.11 для `04fcef9`. Додаткові запуски відбулися в Chrome 158 на JDK 17. Їхні результати обліковуються окремо від 149 пар виконань.

| Перевірка | Уточнення | Фактичний результат 29.11.2026 |
|---|---|---|
| TC-004 | Після Save очікування заново знаходить групу Username й звіряє повідомлення. Форма лишається відкритою. Інші поля не заповнюються. Це контроль повідомлення про довжину. | Passed, 23:33:15. |
| TC-032 | Окремо перевірено видиме `Required` у найближчій групі кожного поля. Маршрут лишається Login. HTTP-запит окремо не вимірюється. | Passed, 23:33:15. |
| GUI-70 · перевірка форми, що відповідає TC-041 | Під власним ESS обрано тип, перевірено формат балансу, наявність полів From Date, To Date, Comments і кнопки Apply. Поля дат не заповнювали, заявку не подавали. | Passed, 23:33:56. Перед успішними запусками відновлено синтетичний ESS і його ліміт. |
| TC-009 · історичний | Видимість десяти вкладок і відкриття трьох. | Обсяг історичної перевірки збережено. |

[Журнал точкового запуску](sprint4/ui/audit-targeted/maven-targeted.log) містить три успішні перевірки, зокрема початкову перевірку полів Leave після відновлення ліміту. [Окремий запуск форми](sprint4/ui/audit-targeted/maven-leave.log) і [Surefire XML](sprint4/ui/audit-targeted/TEST-OrangeHrmUiTest-leave.xml) підтверджують завершену версію перевірки. Копії журналів очищено від локальних імен. Підтвердження поведінки форми не замінює замір зручності TC-030.

Селектор у команді першого запуску: `-Dtest=OrangeHrmUiTest#usernameBelowMinimum+emptyLoginFieldsAreRequired+leaveApplicationFormForOwnEmployee`. Окремий запуск мав селектор `-Dtest=OrangeHrmUiTest#leaveApplicationFormForOwnEmployee`. Обидва запускали з `-DexcludedGroups=none`.

## Повний контроль після доопрацювання С4

30.11.2026 о 15:46:46 UTC+02:00 завершено прогін редакції `4a3300c178791dc0f66e866aafa496ccc9807871` на JDK 17, Selenium 4.21.0 та Chrome 158.0.8127.37. TC-001, TC-002, TC-004, TC-009, TC-020, TC-032 і опційний TC-041 пройшли, без невдалих тверджень, помилок або пропусків. Для TC-009 прогін підтвердив очікування нового рядка та завантажених полів власного профілю. Для TC-004 підтверджено відхилення лише за довжиною. Для TC-041 підтверджено формат балансу без подання заявки. Докази — [Maven](sprint4/ui/teacher-review/maven-webdriver.log), [Surefire XML](sprint4/ui/teacher-review/TEST-OrangeHrmUiTest.xml). У копіях вилучено робочі шляхи й несуттєві системні метадані. Цей прогін є окремим доказом С4. Історичні 149 пар С5 залишаються без змін.
