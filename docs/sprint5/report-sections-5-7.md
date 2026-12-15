# Звіт про якість «СтейНау» — розділи 5–7 (чернетка ІТ)

Автор: Бєлянцева А. (ІТ) · Задачі 8.3 (розд. 5), 8.4 (розд. 6–7) · Стан: 15.12.2026 (статуси затверджено КТ 14.12.2026; UI — перепрогони 15.12.2026; 4.2 — 15.12.2026) · Рецензія — Чаплюк Д. (9.1)
Джерела чисел: `docs/sprint5/regression-log.xlsx` (журнал), GitHub Issues (трекер), `surefire-summary-v2.md`, `surefire-compare.md`, `ui-regression.md`, `dossier-v4-automation.md`.
Рецензія 9.1 (Чаплюк Д., 14.12.2026): виправлено А3 (колонка «Вимога»), А4 (приклад повного звіту — 5.4), А5 (позначення пріоритету за рішенням КТ), А6 (рядок Issue #12), Б4 («Як запустити», посилання на README §2–3), В2 (автори кейсів і виконавець Run 1); Б5 — UI-цифри оновлено за перепрогонами 15.12.2026 (фінал 10 / 1 на `e6d14ac`); В3, В4 — заповнено після 4.2.
Дані прогону Вігури С. (4.2, 15.12.2026) внесено в журнал; числа в розд. 5 і 7 — з аркуша «Підсумок» закритого журналу. Статус «Closed (not reproducible)» для BUG-002, 005, 009 — пропозиція ІТ, чинний після затвердження КТ.

---

## 5. Дефекти (зведення трекера)

### 5.1 Дефекти модуля

| ID | Issue | Вимога | Severity / Priority | Що | v1 | Перевірка на v2 (14.12.2026, Бєлянцева А.) | Статус після регресії |
|---|---|---|---|---|---|---|---|
| BUG-M01 | #7 | BL-10 | Major / High (`priority:high`) | 30 ночей відхиляються | Open | `nightsAreAllowedFromOneToThirty` Failed → Passed; TC-045 Passed | **Closed** (Verified; затв. Гетьман Є., 14.12.2026) |
| BUG-M02 | #8 | BL-10 | Major / High (`priority:high`) | перевіряється checkOut замість checkIn | Open | `checkInBeforeTodayIsRejected` Failed → Failed; TC-050 Failed | **Reopened** (затв. Гетьман Є., 14.12.2026) |
| BUG-M03 | #4 | BL-30 | Major / High (`priority:high`) | вихідні — сб/нд замість пт/сб | Open | 3 методи Failed → Passed; у `seasonAndWeekendCombine` рядки M03 проходять; TC-054, 071, 072 Passed | **Closed** (Verified; затв. Гетьман Є., 14.12.2026) |
| BUG-M04 | #6 | BL-50 | Major / High (`priority:high`) | округлення DOWN замість HALF_UP | Open | `nightPriceRoundsHalfUp` Failed → Passed; TC-061 Passed | **Closed** (Verified; затв. Гетьман Є., 14.12.2026) |
| BUG-M05 | #2 | BL-70 | Major / High (`priority:high`) | «спина до спини» вважається перетином | Open | 3 методи Failed/Error → Passed; TC-066 Passed | **Closed** (Verified; затв. Гетьман Є., 14.12.2026) |
| BUG-M06 | #3 | BL-60 | Major / High (`priority:high`) | `> 7` замість `>= 7` у плату за скасування | Open | `cancellationFeeAtBoundaries`, `refundAtBoundaries` Failed → Failed; TC-063 Failed | **Reopened** (затв. Гетьман Є., 14.12.2026) |
| **BUG-M07** | #24 | BL-40 | Major / High (`priority:high`) | **регресія v2**: листопад не низький сезон | — (на v1 тест зелений) | `seasonFactorAtBoundaries` Passed → Failed; `seasonAndWeekendCombine` [4]–[6] | **New / Open** |

### 5.2 Дефекти demo

| ID | Issue | Вимога | Severity / Priority | Кейс | Перевірка 13–15.12.2026 | Статус |
|---|---|---|---|---|---|---|
| BUG-001 | #10 | F-50 ¹ | Critical / P2 | TC-007 | не відтворюється (Бєлянцева А., 13.12) | **Closed (not reproducible)** (затв. Гетьман Є., 14.12.2026) |
| BUG-002 | #13 | F-90 | Major / P3 (`priority:low`) | TC-027 | не відтворюється (Вігура С., 15.12) | **Closed (not reproducible)** — на затвердження КТ |
| BUG-003 | #14 | GUI-70 ¹ | Minor / P3 (`priority:low`) | TC-024 | відтворюється (Вігура С., 15.12) | Open, «підтверджено на v2, 15.12.2026» |
| BUG-004 | #15 | F-90 | Major / P3 (`priority:low`) | TC-026 | відтворюється (Вігура С., 15.12) | Open, «підтверджено на v2, 15.12.2026» |
| BUG-005 | #16 | S-20 ¹ | Major / P3 (`priority:low`) | TC-030 | не відтворюється (Вігура С., 15.12) | **Closed (not reproducible)** — на затвердження КТ |
| BUG-006 | #17 | F-70 | Minor / P3 (`priority:low`) | TC-073 | відтворюється (Вігура С., 15.12) | Open, «підтверджено на v2, 15.12.2026» |
| BUG-007 | #18 | F-70 | Minor / P3 (`priority:low`) | TC-074 | відтворюється (Вігура С., 15.12) | Open, «підтверджено на v2, 15.12.2026» |
| BUG-008 | #19 | F-70 | Minor / P3 (`priority:low`) | TC-075 | відтворюється (Вігура С., 15.12) | Open, «підтверджено на v2, 15.12.2026» |
| BUG-009 | #20 | F-100 | Major / P3 (`priority:low`) | TC-028 | не відтворюється (Вігура С., 15.12) | **Closed (not reproducible)** — на затвердження КТ |
| BUG-010 | #21 | GUI-20 | Minor / P3 (`priority:low`) | TC-032 | відтворюється (Вігура С., 15.12) | Open, «підтверджено на v2, 15.12.2026» |
| Issue #12 (дефект demo, кейс TC-025) | #12 | F-85 | Minor / P3 (`priority:low`; КТ, 14.12.2026) | TC-025 | відтворюється (UI-тест 14–15.12; ручний — Вігура С., 15.12) | Open |
| **BUG-011** | #22 | GUI-60 | Minor / P3 (`priority:low`) | TC-010, 013, 014, 017, 037 | новий, 13.12 | **New / Open** |
| **BUG-012** | #23 | F-60 | Major / P3 (`priority:low`) | TC-019 | новий, 13.12 | **New / Open** |
| **BUG-013** | #25 | F-120 | Major / P3 (`priority:low`; пропозиція ТА) | TC-029 | новий, 15.12 (Вігура С., 4.2) | **New / Open** |

¹ У звіті спринту 3 дефект прив'язано до двох вимог; тут — одна, найконкретніша, за пропозицією плану регресії (розд. 1, п. 4); остаточно — у матриці (Вігура С., 6.2).

Позначення пріоритету — дві шкали (рішення КТ, 14.12.2026, рецензія 9.1 п. А5): дефекти модуля (5.1) мають пріоритет High, у трекері — мітка `priority:high`; дефекти demo (5.2) — шкала P1–P3 спринту 3 (тут P2 і P3), у трекері P3 позначається міткою `priority:low`. Severity в обох таблицях — одна шкала (Critical / Major / Minor).

### 5.3 Підсумок за severity (відкриті після регресії)

| Severity | Модуль | Demo | Разом |
|---|---|---|---|
| Blocker / Critical | 0 | 0 (BUG-001 закрито) | **0** |
| Major | 3 (M02, M06, M07) | 3 (BUG-004, 012, 013) | **6** |
| Minor / Trivial | 0 | 7 (BUG-003, 006, 007, 008, 010, 011, #12) | **7** |

Разом відкритих — **13** (за умови, що КТ затвердить Closed (not reproducible) для BUG-002, 005, 009; інакше Major demo — 6, разом 16).

Регресійних дефектів v2 відкрито: **1** (BUG-M07) — критерій К4 «0 відкритих» **не виконано**.

### 5.4 Приклад повного звіту — BUG-M07 (регресія v2, Issue #24)

**Title:** `PriceCalculator.seasonFactor` у v2 не відносить листопад до низького сезону: ночі 01–30.11 рахуються з коефіцієнтом 1,00 замість 0,80 (BL-40)
**Severity:** Major · **Priority:** High (`priority:high`) · **Linked:** BL-40 (також BL-50), тест-виявник `PriceCalculatorSeasonTest#seasonFactorAtBoundaries` · **Reporter:** Бєлянцева А., 14.12.2026

**Description.** У v2 сезонний коефіцієнт для будь-якої ночі листопада дорівнює 1,00, хоча BL-40 відносить листопад до низького сезону (×0,80). У v1 тест-виявник проходив усі 22 рядки — це регресія v2. Вартість листопадової ночі завищена на 25 %.

**Steps to reproduce.** 1) Зібрати модуль v2 (`code/modules/staynow/v2`) з тестами команди, `mvn -B clean test`. 2) Переглянути `seasonFactorAtBoundaries` для рядків `2026-11-01, 0.80` і `2026-11-30, 0.80`. 3) Порівняти з тим самим тестом на v1.

**Actual result.** v2: рядки [20], [21] — `expected: <0.80> but was: <1.00>`; `seasonAndWeekendCombine` [4]–[6] — 115.00 замість 92.00, 100.00 замість 80.00. v1: 22 з 22 Passed.

**Expected result.** `seasonFactor(01.11)` = `seasonFactor(30.11)` = 0.80; `nightPrice(100, пт 13.11.2026)` = 92.00.

**Environment.** staynow-module 2.0.0, HEAD `5d4cd11`; macOS, OpenJDK 27.0.1, Maven 3.10.3; 14.12.2026. **Attachments:** `surefire-v1/`, `surefire-v2/`, `surefire-compare.md` (рядки 28–29). Інші звіти — `docs/sprint5/defects-regression.md`.

---

## 6. Автоматизація

**Набір спринту 4** (`dossier-v4-automation.md`): 43 юніт-методи JUnit 5 — AvailabilityTest 15, PriceCalculatorTotalTest 10, BookingValidatorTest 7, PriceCalculatorSeasonTest 6, BookingContactsTest 5 (127 запусків разом із параметризованими); 11 UI-сценаріїв Selenium WebDriver на demo; 2 сценарії Selenium IDE. На v1 тести знайшли 6 із 6 закладених дефектів модуля.

**Як запустити** (команди — README §3 «Запуск тестів»; структура репозиторію — README §2 «Структура репозиторію»: `src/main/java` — модуль v1, `src/test/java` — юніт- і UI-тести, `code/modules/staynow/v2` — модуль v2, `docs/sprint5` — протоколи):

```bash
mvn clean test                                   # юніт-тести v1 (UI з тегом ui виключені)
mvn test -DexcludedGroups=none                   # юніт- + UI-тести
cd code/modules/staynow/v2 && mvn clean test     # ті самі юніт-тести на модулі v2
mvn test -DexcludedGroups=none -Dtest=StayNowHomePageTest,StayNowAdminAuthTest   # лише 11 UI-сценаріїв
```

**Регресія на v2.** Тести команди скомпілювалися з модулем v2 без жодних змін (3.1).

| Прогін | Tests run | Failures | Errors |
|---|---|---|---|
| v1, `mvn clean test` на `main` (14.12.2026) | 129 | 17 | 1 |
| v2, `mvn clean test` у `code/modules/staynow/v2` (14.12.2026) | 129 | 9 | 0 |
| UI, 11 сценаріїв на demo (14.12.2026) | 11 | 2 | 1 |
| UI, перепрогін після фікса TC-023 (15.12.2026 01:53) | 11 | 1 | 1 |
| UI, перепрогін після фікса TC-004, `e6d14ac` (15.12.2026 14:52) | 11 | 1 | 0 |

Базова лінія v1 збігається з фінальним прогоном спринту 4 (129 / 17 / 1).

**Порівняння по 43 методах** (`surefire-compare.md`): Passed → Passed 30; Failed → Passed 8 (кандидати Verified для BUG-M01, M03, M04, M05); Failed → Failed 4 (BUG-M02, BUG-M06, а також `seasonAndWeekendCombine`, де падають уже рядки листопада); Passed → Failed 1 — `seasonFactorAtBoundaries`, регресійний дефект BUG-M07. Тобто автонабір без змін виявив і чотири виправлення, і два невиправлені дефекти, і одну регресію v2.

**UI.** Фінал — перепрогін 15.12.2026 14:52 на `main` `e6d14ac` (macOS, Chrome; лог і звіти — `docs/sprint5/ui-rerun2/`): **10 із 11** зелених. Обидва збої тестів першого прогону 14.12 усунено фіксами Чаплюка Д.: `adminLoginOpensDashboard` (TC-023) — `waitRoomsLoaded()` (коміт `59adb05`, Passed з 15.12 01:53); `checkAvailabilityUpdatesRoomLinks` (TC-004) — select-all за ОС (⌘A на macOS / Ctrl+A на Windows і Linux) і фіксація дати Enter (коміт `e6d14ac`, Passed 15.12 14:52; у перепрогоні 01:53 ще падав з Timeout). Єдиний червоний — `logoutReturnsToLoginPage` (TC-025), дефект demo Issue #12 (відтворюється). Ручний TC-004 13.12 — теж Passed. Перепрогін на Windows (рецензія 9.1, Б5) не виконувався.

---

## 7. Регресія

**Обсяг** (план регресії, розд. 2): **129** кейсів = 75 ручних (49 demo + 26 модульних) + 43 JUnit-методи + 11 WebDriver-сценаріїв; 100 % кейсів спринту 3 і 100 % автонабору спринту 4. Одиниця — кейс / метод / сценарій; запуски параметризованих тестів у pass rate не входять; `ExampleTest` не входить.

**Хто виконував:** Бєлянцева А. — 24 demo-кейси (13.12), 26 модульних через jshell (13.12), JUnit v1/v2 і UI (14.12); Вігура С. — 25 demo-кейсів (4.2). Автори кейсів спринту 3 — Чаплюк Д. (72) і Шкарупа М. (3); Run 1 (11.11.2026) виконував Шкарупа М. Жоден з виконавців регресії не автор кейсів і не виконавець Run 1.

**Результати на v2** (журнал, аркуш «Підсумок»):

| Тип | Кейсів | Passed | Failed | Blocked |
|---|---|---|---|---|
| Ручні demo | 49 | 35 | 14 | 0 |
| Ручні модуль | 26 | 24 | 2 | 0 |
| JUnit | 43 | 38 | 5 | 0 |
| WebDriver | 11 | 10 | 1 | 0 |
| **Разом** | **129** | **107** | **22** | **0** |

**Метрики:** PR = passed / (passed + failed) · 100 % = 107 / (107 + 22) · 100 % = **82,9 %** (поріг К3 — ≥ 90 %); E = (passed + failed) / 129 · 100 % = 129 / 129 · 100 % = **100 %** (поріг К5 — ≥ 90 %, Blocked = 0). Ручні demo: 18 / 6 — Бєлянцева А. (4.1, 13.12), 17 / 8 — Вігура С. (4.2, 15.12).

**Що змінилося порівняно з v1:**
- BUG-001 більше не блокує бронювання: 17 кейсів, що в Run 1 були Blocked, виконано; Blocked на v2 — 0 (після 4.2 виконано всі 129 кейсів).
- Модульні кейси, що в Run 1 були Skipped (модуль не передано), виконано всі 26.
- Нові дефекти: BUG-011 (Minor), BUG-012 (Major) — demo, у спринті 3 не спостерігались через BUG-001; BUG-M07 (Major) — регресія модуля v2; BUG-013 (#25, Major/P3 — пропозиція ТА) — demo, знайдений у 4.2 (TC-029: Passed у Run 1 → Failed).
- Reopened: BUG-M02, BUG-M06.

**Для висновку КТ (розд. 9):** К4 порушено (BUG-M07 — відкритий регресійний дефект); К3 — друга умова порушена (є Failed, пов'язані з Major: BUG-M02, M06, M07, BUG-004, BUG-012, BUG-013). PR = 82,9 % < 90 % (порушено й першу умову К3); E = 100 % (К5 виконано).
