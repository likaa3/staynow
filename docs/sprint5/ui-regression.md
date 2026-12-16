# UI-регресія на demo — Спринт 5 (задача 3.4)

Виконавець: Бєлянцева А. · 14.12.2026, 00:31–00:32 · macOS, Google Chrome, OpenJDK 27.0.1, Maven 3.10.3 · HEAD `5d4cd11`
Команда: `mvn -B test -DexcludedGroups=none -Dtest=StayNowHomePageTest,StayNowAdminAuthTest` → **Tests run: 11, Failures: 2, Errors: 1** (звіти — `ui-run/TEST-…ui.*.xml`)

| Тест-метод | TC | v1 (26.11.2026) | v2 (14.12.2026) | Коментар |
|---|---|---|---|---|
| `StayNowHomePageTest#homePageShowsHotelNameBookNowAndMenu` | TC-001 | Passed | Passed | |
| `StayNowHomePageTest#menuAnchorsAndAdminOpenLoginPage` | TC-002 | Passed | Passed | |
| `StayNowHomePageTest#ourRoomsSectionShowsRoomCards` | TC-003 | Passed | Passed | |
| `StayNowHomePageTest#checkAvailabilityUpdatesRoomLinks` | TC-004 | Passed | **Failed (Error)** | Timeout 10 с. Ймовірна причина — тест, а не demo: поле дати очищується `Keys.CONTROL + "a"` (`StayNowHomePage.java:120`); на macOS у Chrome Ctrl+A не виділяє текст, дата дописується до старої. Ручний TC-004 13.12.2026 — Passed. **Перепрогін 15.12.2026 — знову Error** (Timeout на `StayNowHomePage.java:132`, очікування оновлених посилань «Book now») з фіксом select-all за ОС (⌘A на macOS); причина не усунена. **Перепрогін 15.12.2026 14:52 після e6d14ac — Passed** (перепрогін після фікса тесту) |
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

Проміжний підсумок після першого перепрогону: 9 Passed, 2 Failed (TC-025 — дефект demo #12; TC-004 — збій тесту).

## Перепрогін 2 після фікса TC-004 (коміт e6d14ac) — 15.12.2026

Виконавець: Бєлянцева А. · 15.12.2026, 14:52 · macOS, Chrome, OpenJDK 27.0.1.1, Maven 3.10.3 · `main` на `e6d14ac` «[TC-004] select-all за ОС» (Чаплюк Д.: ⌘A на macOS / Ctrl+A на Windows і Linux за `os.name`, Enter для фіксації дати) — локальних змін у `src/` немає
Команда: `mvn -B test -DexcludedGroups=none -Dtest=StayNowHomePageTest,StayNowAdminAuthTest` → **Tests run: 11, Failures: 1, Errors: 0** (лог — `ui-rerun2/06-ui-rerun2.log`, звіти Surefire — `ui-rerun2/`)

| Тест-метод | TC | 15.12.2026 01:53 | 15.12.2026 14:52 | Висновок |
|---|---|---|---|---|
| `StayNowHomePageTest#checkAvailabilityUpdatesRoomLinks` | TC-004 | Failed (Error) | **Passed** | перепрогін після фікса тесту — у журналі v2 = Passed |
| `StayNowAdminAuthTest#adminLoginOpensDashboard` | TC-023 | Passed | Passed | стабільно після `waitRoomsLoaded()` |
| `StayNowAdminAuthTest#logoutReturnsToLoginPage` | TC-025 | Failed | Failed | дефект demo Issue #12 відтворюється |
| решта 8 сценаріїв | | Passed | Passed | |

**Фінал UI на v2: 10 Passed, 1 Failed** (TC-025 — дефект demo #12). Журнал (`regression-log.xlsx`, «Підсумок») — WebDriver 10 / 1. На Windows UI-набір відтворив аудитор Шкарупа М. 16.12.2026 (задача 9.4; Windows 11, Chrome 158, Temurin JDK 17.0.21.1; `audit-protocol.md`): `Tests run: 11, Failures: 1, Errors: 0` — той самий результат; TC-004 на Windows — Passed (рецензія 9.1, Б5).
