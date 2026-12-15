# Дефекти, знайдені під час регресії — Спринт 5

Задача 5.3 · Автор: Бєлянцева А. (ІТ) · Рецензент: Вігура С. · Формат звіту — як у `docs/sprint3/bug_reports.md` (спринт 3, задача 4.11).

| ID | Джерело | Чим знайдено | Severity / Priority | Issue |
|---|---|---|---|---|
| BUG-011 | demo | TC-010, TC-013, TC-014, TC-017, TC-037 (4.1, 13.12.2026) | Minor / P3 | #22 |
| BUG-012 | demo | TC-019 (4.1, 13.12.2026) | Major / P3 | #23 |
| BUG-M07 | модуль v2 — **регресія v2** | 3.3: `PriceCalculatorSeasonTest#seasonFactorAtBoundaries` Passed → Failed (14.12.2026) | Major / High | #24 |
| BUG-013 | demo | TC-029 (4.2, 15.12.2026) | Major / P3 | #25 — **Closed (not reproducible)** |

BUG-011 і BUG-012 — **не регресія v2 модуля**: це дефекти demo. У спринті 3 їх не було видно, бо сторінка бронювання не завантажувалась (BUG-001, 17 кейсів blocked). 13.12.2026 BUG-001 не відтворюється, тож ці кейси виконано вперше.

BUG-013 (TC-029, F-120: підтверджене бронювання не відображалося у звіті «Report» адмінпанелі) — **Closed (not reproducible)**. 16.12.2026 Гетьман Є. повторно перевірив TC-029: бронювання 24–26.05.2027 відображається в Report; Failed 15.12 не відтворився. У журналі регресії TC-029 на v2 — Passed (16.12.2026).

---
name: Звіт про дефект
labels: ["bug", "demo", "sprint:5", "severity:minor", "priority:low"]
---
**Bug ID:** BUG-011 · **GitHub Issue:** #22
**Title:** Повідомлення валідації форми бронювання не називають поле, до якого належить помилка (GUI-60)
**Severity:** Minor | **Priority:** P3
**Linked:** test case TC-010 (також TC-013, TC-014, TC-017, TC-037), requirement GUI-60
**Reviewer:** Гетьман Є., 14.12.2026 (затвердження 5.4)

### Description
Якщо дані гостя у формі бронювання некоректні, бронювання правильно не зберігається і над кнопкою «Reserve Now» з'являється перелік помилок. Але більшість повідомлень не називають поле: «size must be between 3 and 18», «size must be between 11 and 21», «must not be empty», «size must be between 3 and 30». Гість не знає, яке поле виправити. GUI-60 вимагає, щоб повідомлення називало поле і причину. Severity Minor: функція (відхилення некоректних даних) працює, порушено лише зрозумілість повідомлення. Priority P3: дефект не блокує інших кейсів.

### Steps to reproduce
1. Відкрити https://automationintesting.online у браузері (нова сесія).
2. У поле «Check In» ввести 31.03.2027, у поле «Check Out» — 02.04.2027, натиснути «Check Availability».
3. На картці «Single» натиснути «Book now».
4. Натиснути «Reserve Now».
5. Заповнити: Firstname — `Al`, Lastname — `Tester`, Email — `tc.tester@example.com`, Phone — `01234567890`.
6. Натиснути «Reserve Now».

### Actual result
Після кроку 6 бронювання не збережено; над кнопкою показано одне повідомлення «size must be between 3 and 18» — без назви поля «Firstname». Так само для Phone з 10 і 22 символів («size must be between 11 and 21») і для порожньої форми (5 із 7 повідомлень без назви поля).

### Expected result
Після кроку 6 бронювання не збережено; повідомлення називає поле і причину, наприклад «Firstname: довжина має бути від 3 до 18 символів» (GUI-60).

### Environment
demo https://automationintesting.online (restful-booker-platform v2.2), 2026-12-13; Chromium (desktop), macOS; без входу в обліковий запис

### Attachments
[BUG-011-1.jpg](attachments/BUG-011-1.jpg) — перелік помилок порожньої форми бронювання: повідомлення «size must be between …», «must not be empty» без назв полів.

![BUG-011-1](attachments/BUG-011-1.jpg)

---
name: Звіт про дефект
labels: ["bug", "demo", "sprint:5", "severity:major", "priority:low"]
---
**Bug ID:** BUG-012 · **GitHub Issue:** #23
**Title:** Спроба забронювати вже зайнятий номер ламає сторінку бронювання замість повідомлення про помилку (F-60)
**Severity:** Major | **Priority:** P3
**Linked:** test case TC-019, requirement F-60
**Reviewer:** Гетьман Є., 14.12.2026 (затвердження 5.4)

### Description
Якщо номер уже заброньований на вибрані дати, сервер правильно відхиляє друге бронювання (`POST /ui-api/booking` → 409 «Failed to create booking»). Але інтерфейс не показує гостю жодного повідомлення: сторінка перестає відображатися, у консолі браузера — `TypeError: Cannot read properties of undefined (reading 'length')`. Severity Major: ключовий сценарій бронювання (F-60) завершується зламаною сторінкою без пояснення, гість не розуміє, що сталося. Priority P3: подвійного бронювання не відбувається, інші кейси не блокуються.

### Steps to reproduce
1. Відкрити https://automationintesting.online, ввести «Check In» 15.05.2027 і «Check Out» 17.05.2027, натиснути «Check Availability».
2. На картці «Single» натиснути «Book now», натиснути «Reserve Now».
3. Заповнити: Firstname — `Testa`, Lastname — `Tester`, Email — `tc.tester@example.com`, Phone — `01234567890`; натиснути «Reserve Now» (з'являється «Booking Confirmed»).
4. У тій самій вкладці відкрити https://automationintesting.online/reservation/1?checkin=2027-05-15&checkout=2027-05-17 і натиснути «Reserve Now».
5. Заповнити: Firstname — `Bobby`, Lastname — `Tester`, Email — `tc.tester2@example.com`, Phone — `01234567890`.
6. Натиснути «Reserve Now».

### Actual result
Після кроку 6 друге бронювання не збережено (запит повертає 409), але замість переліку помилок сторінка перестає відображатися («This page couldn't load»); у консолі — `Uncaught TypeError: Cannot read properties of undefined (reading 'length')`. Відтворено двічі 13.12.2026.

### Expected result
Після кроку 6 бронювання не збережено, сторінка номера лишається відкритою, над кнопкою «Reserve Now» показано повідомлення, що номер зайнятий на ці дати (F-60).

### Environment
demo https://automationintesting.online (restful-booker-platform v2.2), 2026-12-13; Chromium (desktop), macOS; без входу в обліковий запис

### Attachments
[BUG-012-1.jpg](attachments/BUG-012-1.jpg) — сторінка після кроку 6.

![BUG-012-1](attachments/BUG-012-1.jpg)

---

## Регресійний дефект модуля v2

---
name: Звіт про дефект
labels: ["bug", "module", "regression", "sprint:5", "severity:major", "priority:high"]
---
**Bug ID:** BUG-M07 (регресія v2) · **GitHub Issue:** #24
**Title:** `PriceCalculator.seasonFactor` у v2 не відносить листопад до низького сезону: ночі 01–30.11 рахуються з коефіцієнтом 1,00 замість 0,80 (BL-40)
**Severity:** Major | **Priority:** High
**Linked:** requirement BL-40 (також BL-50), тест-виявник `PriceCalculatorSeasonTest#seasonFactorAtBoundaries`
**Reviewer:** Гетьман Є., 14.12.2026 (затвердження 5.4)

### Description
У версії 2.0.0 модуля сезонний коефіцієнт для будь-якої ночі листопада дорівнює 1,00, хоча BL-40 (і README модуля v2) відносять листопад до низького сезону (×0,80). У v1 листопад оброблявся правильно — тест-виявник на v1 проходив усі 22 рядки, тобто це **регресія v2**: доопрацювання модуля зламало робочу функцію. Через це вартість кожної листопадової ночі завищена на 25 % (100.00 замість 80.00 у будній день, 115.00 замість 92.00 у п'ятницю/суботу). Severity Major: неправильна ціна проживання для цілого місяця. Priority High: впливає на критерій К4 (регресійних дефектів v2 має бути 0) і рішення go/no-go.

### Steps to reproduce
1. Зібрати модуль v2 (`code/modules/staynow/v2`, staynow-module 2.0.0) з тестами команди: `mvn -B clean test`.
2. Переглянути результат `PriceCalculatorSeasonTest#seasonFactorAtBoundaries` для рядків `2026-11-01, 0.80` і `2026-11-30, 0.80`.
3. Для порівняння виконати той самий тест на v1 (`mvn -B clean test` у корені репозиторію).

### Actual result
На v2 рядки [20] `2026-11-01` і [21] `2026-11-30`: `expected: <0.80> but was: <1.00>`. Також `seasonAndWeekendCombine` [4]–[6] (13–15.11.2026, тариф 100): `expected: <92.00> but was: <115.00>`, `<92.00>`/`<115.00>`, `<80.00>`/`<100.00>`. На v1 `seasonFactorAtBoundaries` — Passed (22 з 22).

### Expected result
`seasonFactor` для 01.11 і 30.11 повертає 0.80; `nightPrice(100, пт 13.11.2026)` = 92.00, `nightPrice(100, нд 15.11.2026)` = 80.00 (BL-40, BL-50).

### Environment
Модуль staynow-module 2.0.0 (архів `ТЗЯПЗ_Спринт5_code.zip`) з тестами команди, HEAD `5d4cd11`; macOS, OpenJDK 27.0.1, Apache Maven 3.10.3; прогін 14.12.2026 00:31

### Attachments
`surefire-v2/ua.kpi.tzyapz.staynow.PriceCalculatorSeasonTest.txt`, `surefire-v1/…PriceCalculatorSeasonTest.txt`, `surefire-compare.md` (рядки 28–29)

Примітка для розробників: у v2 `LOW_SEASON_MONTHS = EnumSet.of(Month.FEBRUARY, Month.MARCH)` — бракує `Month.NOVEMBER`.
