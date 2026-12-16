# Перевірка дефектів на v2 — Спринт 5 (задачі 5.1, 5.2)

Виконавець: Бєлянцева А. (ІТ) · Затвердження змін статусу: Гетьман Є. (КТ, 5.4) · Дата перевірок: 13–16.12.2026 (jshell і demo 13.12; UI-прогін 14.12; demo-адмінпанель — Вігура С., 4.2, 15.12; повторна перевірка TC-029 / BUG-013 — Гетьман Є., 16.12)
Правило (план регресії, розд. 4, пп. 5–6): статус змінюється лише після повторного виконання кроків; Fixed ≠ Closed; кожну зміну затверджує КТ.
Джерело severity/priority і кроків — поточна `docs/sprint3/bug_reports.md` у репозиторії (HEAD 5d4cd11). Мітки трекера: P3 → `priority:low`, High (модуль) → `priority:high`.

## 5.1 Дефекти модуля BUG-M01…M06 (модуль v2, staynow-module 2.0.0)

Доказ 1 — модульні кейси через jshell (`jshell-module-v2.md`, 13.12.2026). Доказ 2 — перехід тесту-виявника у `surefire-compare.md` (3.3, прогін 14.12.2026: v1 129/17 F/1 E → v2 129/9 F/0 E).

Новий регресійний дефект v2: **BUG-M07 (#24)** (`seasonFactorAtBoundaries` Passed → Failed) — звіт у `defects-regression.md`.

| ID | Issue | Кейс jshell на v2 | Тест-виявник (Surefire v1 → v2) | Статус | Затверджено КТ |
|---|---|---|---|---|---|
| BUG-M01 | #7 | TC-045 Passed: 30 ночей → [] | `BookingValidatorTest#nightsAreAllowedFromOneToThirty`: v1 Failed (1 з 6) → v2 Passed (6) | **Verified → Closed** | Гетьман Є., 14.12.2026 |
| BUG-M02 | #8 | TC-050 **Failed**: заїзд 31.10 при today 01.11 → [] | `BookingValidatorTest#checkInBeforeTodayIsRejected`: v1 Failed (2 з 3) → v2 Failed (2 з 3), «Очікувалась помилка CHECK_IN_IN_PAST, отримано: []» | **Reopened** | Гетьман Є., 14.12.2026 |
| BUG-M03 | #4 | TC-054 Passed (пт → true), TC-071 Passed (сб → true), TC-072 Passed (нд → false) | `weekendNightsAreFridayAndSaturday` 2 F → Passed; `weekendSurchargeAppliedOnFridayAndSaturdayOnly` 2 F → Passed; `totalAcrossSeasonBoundaryMayToJune` 1 F → Passed; `seasonAndWeekendCombine` — рядки BUG-M03 [1], [3] тепер Passed, падають лише рядки листопада [4]–[6] (це BUG-M07) | **Verified → Closed** | Гетьман Є., 14.12.2026 |
| BUG-M04 | #6 | TC-061 Passed: 10.30 × 1,15 → 11.85 | `PriceCalculatorTotalTest#nightPriceRoundsHalfUp`: v1 Failed → v2 Passed | **Verified → Closed** | Гетьман Є., 14.12.2026 |
| BUG-M05 | #2 | TC-066 Passed: виїзд у день заїзду → true | `checkInOnPreviousGuestCheckOutDayIsAllowed` F → Passed; `checkOutOnNextGuestCheckInDayIsAllowed` F → Passed; `bookBackToBackRegistersSecondStay` E → Passed | **Verified → Closed** | Гетьман Є., 14.12.2026 |
| BUG-M06 | #3 | TC-063 **Failed**: 7 днів → 500.00 замість 0.00 | `cancellationFeeAtBoundaries` [3] 7 днів: expected 0.00, was 500.00; `refundAtBoundaries` [2]: expected 1000.00, was 500.00 — v1 Failed → v2 Failed | **Reopened** | Гетьман Є., 14.12.2026 |

Коментар в Issue #8 і #3 (вже можна публікувати):

> Повторна перевірка на модулі v2 (staynow-module 2.0.0), 13.12.2026, Бєлянцева А.
> TC-050 (jshell): `validate(2026-10-31, 2026-11-02, 2, 4, 2026-11-01)` → `[]`, очікувано `CHECK_IN_IN_PAST` — дефект відтворюється.
> Статус **Reopened** — затверджено КТ (Гетьман Є.), 14.12.2026.

(для #3: TC-063 (jshell): `cancellationFee(1000.00, 7)` → `500.00`, очікувано `0.00`.)

Коментар для #7, #4, #6, #2 (приклад #7; для інших — свій кейс і тест із таблиці):

> Повторна перевірка на модулі v2 (staynow-module 2.0.0), 13.12.2026, Бєлянцева А.
> TC-045 (jshell): `validate(2026-12-01, 2026-12-31, 2, 4, 2026-11-01)` → `[]`.
> Тест `BookingValidatorTest#nightsAreAllowedFromOneToThirty`: v1 Failed (1 з 6) → v2 Passed (6), прогін Surefire 14.12.2026.
> **Verified → Closed** — затверджено КТ (Гетьман Є.), 14.12.2026.

## 5.2 Дефекти demo BUG-001…BUG-010 (#10, #13–#21) і Issue #12

Дефекти адмінпанелі й контактної форми перевірено прогоном Вігури С. (задача 4.2, 15.12.2026; Windows 11, Chrome en-US / uk-UA) — кейси, до яких прив'язані звіти; результати — з його аркуша прогону і журналу (`regression-log.xlsx`, «Ручні»). Статус «Closed (not reproducible)» ставиться за правилом плану (кроки звіту виконано повторно, дефект не відтворився). Усі статуси 5.2 затверджено КТ (колонка «Затверджено КТ»); вони збігаються з коментарями в Issues #13–#21, #12 і #25.

| ID | Issue | Severity / Priority | Кейс | Хто і коли перевірив | Результат | Статус | Затверджено КТ |
|---|---|---|---|---|---|---|---|
| BUG-001 | #10 | Critical / P2 | TC-007 | Бєлянцева А., 13.12.2026 | **Не відтворюється**: `/reservation/1?checkin=2027-03-16&checkout=2027-03-18` завантажує опис, правила, календар, Price Summary (£240) і «Reserve Now»; бронювання підтверджуються (TC-005, 009, 011, 012, 015, 016) | **Closed (not reproducible)** | Гетьман Є., 14.12.2026 |
| BUG-002 | #13 | Major / P3 | TC-027 (видалення R027 → 500) | Вігура С., 4.2 — 15.12.2026 | **Не відтворюється**: номер R027 видалено успішно, HTTP 200 (TC-027 Passed) | **Closed (not reproducible)** — причина: на v2 видалення номера працює | Closed (not reproducible), Гетьман Є., 15.12.2026 |
| BUG-003 | #14 | Minor / P3 | TC-024 | Вігура С., 4.2 — 15.12.2026 | **Відтворюється**: показано лише текст «Invalid credentials», рамки полів не підсвічуються червоним (TC-024 Failed) | Open, «підтверджено на v2, 15.12.2026» | Open, підтверджено, Гетьман Є., 15.12.2026 |
| BUG-004 | #15 | Major / P3 | TC-026 | Вігура С., 4.2 — 15.12.2026 | **Відтворюється**: створений номер R026 (£137) не відображається в «Our Rooms» (TC-026 Failed) | Open, «підтверджено на v2, 15.12.2026» | Open, підтверджено, Гетьман Є., 15.12.2026 |
| BUG-005 | #16 | Major / P3 | TC-030 | Вігура С., 4.2 — 15.12.2026 | **Не відтворюється**: після 31 хв неактивності перехід у Messages повернув на сторінку Login (TC-030 Passed) | **Closed (not reproducible)** — причина: на v2 сесія завершується за S-20 | Closed (not reproducible), Гетьман Є., 15.12.2026 |
| BUG-006 | #17 | Minor / P3 | TC-073 | Вігура С., 4.2 — 15.12.2026 | **Відтворюється**: форма прийняла Phone `abcdefghijk` і показала подяку (TC-073 Failed) | Open, «підтверджено на v2, 15.12.2026» | Open, підтверджено, Гетьман Є., 15.12.2026 |
| BUG-007 | #18 | Minor / P3 | TC-074 | Вігура С., 4.2 — 15.12.2026 | **Відтворюється**: форма прийняла Name `!@#$%` і показала подяку (TC-074 Failed) | Open, «підтверджено на v2, 15.12.2026» | Open, підтверджено, Гетьман Є., 15.12.2026 |
| BUG-008 | #19 | Minor / P3 | TC-075 | Вігура С., 4.2 — 15.12.2026 | **Відтворюється**: форма прийняла Email `test@com` і показала подяку (TC-075 Failed) | Open, «підтверджено на v2, 15.12.2026» | Open, підтверджено, Гетьман Є., 15.12.2026 |
| BUG-009 | #20 | Major / P3 | TC-028 (видалення повідомлення → 500) | Вігура С., 4.2 — 15.12.2026 | **Не відтворюється**: повідомлення «TC028 subject» відкрито й видалено без помилки 500 (TC-028 Passed) | **Closed (not reproducible)** — причина: на v2 видалення повідомлення працює | Closed (not reproducible), Гетьман Є., 15.12.2026 |
| BUG-010 | #21 | Minor / P3 | TC-032 (Chrome en-US, формат дати) | Вігура С., 4.2 — 15.12.2026 | **Відтворюється**: у Chrome en-US поля Check In / Check Out показують ДД/ММ/РРРР замість ММ/ДД/РРРР (TC-032 Failed) | Open, «підтверджено на v2, 15.12.2026» | Open, підтверджено, Гетьман Є., 15.12.2026 |
| TC-025 | #12 | Minor / P3 | TC-025 (Logout) | UI-тест `logoutReturnsToLoginPage`, Бєлянцева А., 14.12.2026; ручний TC-025 — Вігура С., 4.2, 15.12.2026 (Failed: після Logout редирект на головну замість /admin) | **Відтворюється**: після Logout відкривається https://automationintesting.online/ замість /admin | Open, «підтверджено на v2, 15.12.2026» | Open, підтверджено, Гетьман Є., 15.12.2026 (severity Minor / P3 — рішення КТ 14.12.2026) |
| BUG-013 | #25 | Major / P3 | TC-029 (звіт «Report» адмінпанелі) | Вігура С., 4.2 — 15.12.2026 (Failed); повторно — Гетьман Є., 16.12.2026 | **Не відтворюється**: при повторній перевірці бронювання 24–26.05.2027 відображається в Report; Failed 15.12 не відтворився (TC-029 Passed, 16.12.2026) | **Closed (not reproducible)** | Closed (not reproducible), Гетьман Є., 16.12.2026 |

Примітка до BUG-006/007/008: 13.12.2026 (4.1) контактна форма теж прийняла Phone `abcdefghijk`, Name `12345!@#$%` і Email `test@com`; статус поставлено за кроками поточних звітів — прогін Вігури С. 15.12.2026 (TC-073…075).

Нові дефекти demo, знайдені в 4.1: **BUG-011 (#22)** (Minor/P3) і **BUG-012 (#23)** (Major/P3) — звіти в `defects-regression.md`, Issues заведено 14.12.2026 з мітками `bug`, `demo`, `sprint:5`, severity і `priority:low`.

Новий дефект demo, знайдений у 4.2: **BUG-013 (#25)** — TC-029 (F-120): підтверджене бронювання Single на 20–22.05.2027 не відображалося у звіті «Report» адмінпанелі (v1 Passed → v2 Failed, 15.12.2026). Severity Major / P3. Issue заведено 15.12.2026 (мітки `bug`, `demo`, `sprint:5`, `severity:major`, `priority:low`). Повторна перевірка 16.12.2026 (Гетьман Є.): бронювання 24–26.05.2027 відображається в Report, Failed 15.12 не відтворився → **Closed (not reproducible)**; у журналі TC-029 на v2 — Passed (16.12.2026).

Підсумок 5.2: відтворюються — BUG-003, 004, 006, 007, 008, 010, #12 (Open, затв. КТ 15.12); не відтворюються — BUG-001 (Closed, затв. КТ 14.12), BUG-002, 005, 009 (Closed (not reproducible), затв. КТ 15.12), BUG-013 (Closed (not reproducible), затв. КТ 16.12); нові відкриті — BUG-011, 012.

Вплив на критерії (для КТ): BUG-001 (Critical) закрито як not reproducible (Гетьман Є., 14.12.2026). BUG-012 має severity Major, тож Failed TC-019 порушує другу умову К3 («кожен Failed — лише з дефектом Minor/Trivial P3»).
