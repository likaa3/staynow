# UI-регресія на demo — Спринт 5 (задача 3.4)

Виконавець: Бєлянцева А. · 14.12.2026, 00:31–00:32 · macOS, Google Chrome, OpenJDK 27.0.1, Maven 3.10.3 · HEAD `5d4cd11`
Команда: `mvn -B test -DexcludedGroups=none -Dtest=StayNowHomePageTest,StayNowAdminAuthTest` → **Tests run: 11, Failures: 2, Errors: 1** (звіти — `ui-run/TEST-…ui.*.xml`)

| Тест-метод | TC | v1 (26.11.2026) | v2 (14.12.2026) | Коментар |
|---|---|---|---|---|
| `StayNowHomePageTest#homePageShowsHotelNameBookNowAndMenu` | TC-001 | Passed | Passed | |
| `StayNowHomePageTest#menuAnchorsAndAdminOpenLoginPage` | TC-002 | Passed | Passed | |
| `StayNowHomePageTest#ourRoomsSectionShowsRoomCards` | TC-003 | Passed | Passed | |
| `StayNowHomePageTest#checkAvailabilityUpdatesRoomLinks` | TC-004 | Passed | **Failed (Error)** | Timeout 10 с. Ймовірна причина — тест, а не demo: поле дати очищується `Keys.CONTROL + "a"` (`StayNowHomePage.java:120`); на macOS у Chrome Ctrl+A не виділяє текст, дата дописується до старої. Ручний TC-004 13.12.2026 — Passed. **Перепрогін 15.12.2026 — знову Error** (Timeout на `StayNowHomePage.java:132`, очікування оновлених посилань «Book now») з фіксом select-all за ОС (⌘A на macOS); причина не усунена → лишається Failed (збій тесту, не demo). Дія: Чаплюк Д. |
| `StayNowHomePageTest#contactFormWithValidDataShowsThanks` | TC-020 | Passed | Passed | |
| `StayNowHomePageTest#shortSubjectIsRejected` | TC-021 | Passed | Passed | |
| `StayNowHomePageTest#shortMessageIsRejected` | TC-022 | Passed | Passed | |
| `StayNowAdminAuthTest#adminLoginOpensDashboard` | TC-023 | Passed | **Failed** | Вхід, адреса `/admin/`, Rooms/Report/Messages/Branding — пройшли; впала одна перевірка «перелік номерів 101/102/103»: у знімку (перші 300 символів) лише меню й заголовок таблиці. Причина не встановлена (перелік не довантажився або змінилися дані demo). **Перепрогін після фікса тесту 15.12.2026 — Passed** (`waitRoomsLoaded()`, коміт `59adb05`): перелік 101/102/103 знайдено, причина — race condition тесту |
| `StayNowAdminAuthTest#wrongPasswordShowsErrorAndKeepsLoginForm` | TC-024 | Passed | Passed | |
| `StayNowAdminAuthTest#logoutReturnsToLoginPage` | TC-025 | Failed (Issue #12) | **Failed** | «після Logout очікується сторінка входу /admin, фактично: https://automationintesting.online/» — дефект demo **Issue #12 відтворюється** |
| `StayNowAdminAuthTest#adminLoginPageHeaderShowsFrontPageAndLogout` | TC-069 | Passed | Passed | |

Підсумок першого прогону (14.12.2026): 8 Passed, 3 Failed (1 — дефект demo #12, 2 — потребували повторного прогону: збій тесту на macOS і нез'ясована перевірка дашборда).

## Перепрогін після фікса тестів — 15.12.2026

Виконавець: Бєлянцева А. · 15.12.2026, 01:53 · macOS 15.3.2, Chrome 159.0.8154.59, OpenJDK 27.0.1.1, Maven 3.10.3 · `main` на `32c738c` (містить фікс `59adb05`) + `StayNowHomePage.java` у переробленій версії Чаплюка Д. (select-all за ОС, ще не в `main`)
Команда: та сама → **Tests run: 11, Failures: 1, Errors: 1** (звіти — `runs/ui-rerun/`, лог — `runs/05-ui-rerun.log`)

| Тест-метод | TC | 14.12.2026 | 15.12.2026 | Висновок |
|---|---|---|---|---|
| `StayNowAdminAuthTest#adminLoginOpensDashboard` | TC-023 | Failed | **Passed** | перепрогін після фікса тесту — у журналі v2 = Passed |
| `StayNowHomePageTest#checkAvailabilityUpdatesRoomLinks` | TC-004 | Failed (Error) | **Failed (Error)** | Timeout 10 с на очікуванні посилань (`StayNowHomePage.java:132`); фікс select-all за ОС не допоміг — лишається Failed, причину шукає Чаплюк Д. |
| `StayNowAdminAuthTest#logoutReturnsToLoginPage` | TC-025 | Failed | Failed | дефект demo Issue #12 відтворюється |
| решта 8 сценаріїв | | Passed | Passed | |

Фінал UI на v2: **9 Passed, 2 Failed** (TC-025 — дефект demo #12; TC-004 — збій тесту). Журнал (`regression-log.xlsx`, «Підсумок») оновлено: WebDriver 9 / 2; без частини Вігури (4.2) — 89 passed, 15 failed із 104 виконаних. Перепрогін на Windows (рецензія 9.1, Б5) — не виконувався.
