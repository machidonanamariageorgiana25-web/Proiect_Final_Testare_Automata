# Proiect Final - Testare Automata Aplicatia ParaBank
- Parabank: https://parabank.parasoft.com/

Proiectul utilizează următoarele tehnologii definite în pom.xml:

Core: Java 25

UI Testing: Selenium Java 

API Testing: RestAssured 

Test Framework: TestNG 

Raportare: * Allure 

Utilitare: WebDriverManager , Lombok

Structura Proiectului
```
src/main/java/org.example/
├── pages/                  # Clasele Page Object 
│   ├── BasePage.java      # Clasa părinte 
│   ├── LoginPage.java
│   ├── NewAccountPage.java
│   ├── RegisterPage.java
│   ├── RequestLoanPage.java
│   └── UpdateInfoPage.java
└── utils/                 # Clase utilitare 
    ├── ConfigReader.java  # Citirea fișierelor de configurare
    ├── DriverFactory.java # Inițializarea și managementul WebDriver
    └── WaitUtils.java     # Metode pentru așteptări explicite/implicite
    src/test/
├── java/
│   ├── baseTest/          # Clasele părinte (setup/teardown pentru UI și API)
│   ├── config/            # Gestionarea configurărilor de test
│   ├── data/              # Clase cu date de test 
│   ├── tests/             # Clasele efective de test 
│   └── utils/             # Utilitare specifice testelor (ex: ScreenshotUtils)
└── resources/
    └── tests.xml          # Suita TestNG care orchestrează execuția
```
   

Teste  (UI)
LoginPageTest: Verifică logarea cu succes a utilizatorului.

RegisterPageTest: Testează crearea unui cont nou în aplicație.

NewAccountPageTest: Verifică deschiderea unui cont nou.

RequestLoanPageTest: Testează completarea formularului pentru un împrumut.

UpdateInfoPageTest: Verifică salvarea noilor date de profil.

  Teste API
VerificareContTest1:

   Scenariu Pozitiv (GET): Verifică un cont existent și validează soldul.

   Scenariu Negativ (GET): Caută un cont fictiv (92765) și verifică dacă serverul dă eroarea corectă (400 Bad Request).

 OverviewConturiTest2 (GET): Extrage lista de conturi și verifică dacă returnează date valide.

 TransferBaniTest3 (POST): Testează mutarea banilor dintr-un cont în altul.

 ImprumutBancarTest4 (POST): Trimite o cerere de împrumut direct către server și verifică aprobarea 

Bug report 

1.Instabilitate UI:  Eroare 500 dupa ce am rulat testele.

2.Fiecare user nou creeat, dupa ce se face log out din pagina, nu mai exista