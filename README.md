# Proiect Final - Testare Automata ParaBank

##Testare UI:** Selenium WebDriver
##Testare API:** REST Assured
##Rulare teste:** TestNG
##Arhitectura:** Page Object Model (POM)

Structura Proiectului

src/main/java/pages** - POM
* **src/test/java/tests/ui** - Test UI
* **src/test/java/tests/api** - Teste API

Teste  (UI)
* **LoginPageTest**: Verifică logarea cu succes a utilizatorului.
* **RegisterPageTest**: Testează crearea unui cont nou în aplicație.
* **NewAccountPageTest**: Verifică deschiderea unui cont nou din.
* **RequestLoanPageTest**: Testează completarea formularului pentru un împrumut.
* **UpdateInfoPageTest**: Verifică salvarea noilor date de profil.

### 🔌 Teste API
* **VerificareContTest1**:
  * *Scenariu Pozitiv (GET)*: Verifică un cont existent și validează soldul.
  * *Scenariu Negativ (GET)*: Caută un cont fictiv (#92765) și verifică dacă serverul dă eroarea corectă (400 Bad Request).
* **OverviewConturiTest2 (GET)**: Extrage lista de conturi și verifică dacă returnează date valide.
* **TransferBaniTest3 (POST)**: Testează mutarea banilor dintr-un cont în altul.
* **ImprumutBancarTest4 (POST)**: Trimite o cerere de împrumut direct către server și verifică aprobarea (200 OK).
