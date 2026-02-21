# ToDo – CRUD Roomilla

## 1. Mikä on Room ja miten sitä käytetään tässä projektissa?

Room on Androidin tietokantakirjasto, joka helpottaa SQLite-tietokannan käyttöä.  
Se tarjoaa turvallisen ja selkeän tavan tallentaa, lukea ja muokata pysyvää dataa.

Projektissa käytetään seuraavaa rakennetta:

- **Entity**  
  Määrittelee tietokannan taulun rakenteen. Tässä projektissa Task-luokka kuvaa yksittäistä tehtävää.

- **DAO**  
  Sisältää SQL-kyselyt ja funktiot, joilla tietokantaa käsitellään (insert, update, delete, get).

- **Database**  
  RoomDatabase-luokka, joka yhdistää entityt ja DAO:t ja luo tietokantayhteyden.

- **Repository**  
  Välikerros, joka yhdistää DAO:n ja ViewModelin. Se huolehtii tietokantaoperaatioista.

- **ViewModel**  
  Sisältää sovelluksen tilan ja liiketoimintalogiikan. Se hakee datan repositoriosta ja välittää sen käyttöliittymälle.

- **UI**  
  Näyttää datan käyttäjälle ja lähettää käyttäjän toiminnot ViewModelille.

---

## 2. Projektin rakenne

Projektin pääkansiot ja rakenne:

**data**  
Sisältää kaiken tietokantaan liittyvän logiikan:  
- model: Task-entity, joka määrittelee tietokannan taulun  
- dao: TaskDao, joka sisältää SQL-kyselyt  
- database: AppDatabase, joka luo Room-tietokannan  
- repository: Repository, joka toimii välikerroksena ViewModelin ja tietokannan välillä  

**viewmodel**  
Sisältää TaskViewModelin, joka hallitsee sovelluksen tilaa, käsittelee käyttäjän toiminnot ja välittää datan näkymille.  

**view**  
Sisältää kaikki käyttöliittymän ruudut ja dialogit:  
- HomeScreen – tehtävälista  
- CalendarScreen – tehtävien kalenterinäkymä  
- SettingsScreen – asetukset  
- AddDialog – uuden tehtävän lisääminen  
- DetailDialog – tehtävän muokkaus ja poisto  

**navigation**  
Sisältää navigaatioreitit ja sovelluksen näkymien välisen siirtymisen määrittelyn.  

**MainActivity**  
Sovelluksen käynnistyspiste, jossa asetetaan teema, navigaatio ja ViewModel.

---

Rakenne noudattaa MVVM-arkkitehtuuria (Model – View – ViewModel), joka tekee koodista selkeää.

---

## 3. Miten datavirta kulkee sovelluksessa?

Datan kulku tapahtuu seuraavasti:

1. Käyttäjä tekee toiminnon käyttöliittymässä (esim. lisää tehtävän).
2. UI kutsuu ViewModelin funktiota.
3. ViewModel kutsuu Repositoryä.
4. Repository välittää pyynnön DAO:lle.
5. DAO suorittaa tietokantaoperaation Roomissa.
6. Room palauttaa päivitetyn datan Flow-virran kautta.
7. ViewModel vastaanottaa datan ja päivittää UI:n tilan.
8. Käyttöliittymä päivittyy automaattisesti.

Tietovirta:

UI → ViewModel → Repository → DAO → Room → DAO → Repository → ViewModel → UI

