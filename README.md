# CustomMining Plugin

Een custom Minecraft plugin die een RPG-achtig mining level systeem toevoegt, vergelijkbaar met mcMMO maar volledig naar jouw wensen!

## 🎮 Features

### Mining Level Systeem
- **99 Levels** - Exponentiële XP curve die het lang laat duren om level 99 te bereiken
- **Blok Requirements** - Bepaalde blokken kunnen alleen gemined worden bij specifieke levels
- **XP Gain** - Verdien XP door blokken te minen (ores geven meer XP)
- **Level Up Effects** - Particles, sounds en messages bij level up

### Level Requirements (Standaard)
- Level 1: Stone, Dirt, Gravel (basis blokken)
- Level 5: Deepslate
- Level 10: Coal Ore
- Level 15: Copper Ore
- Level 25: Iron Ore
- Level 35: Lapis Ore
- Level 40: Gold Ore
- Level 50: Redstone Ore
- Level 60: Diamond Ore
- Level 70: Emerald Ore
- Level 75: Obsidian
- Level 80: Nether Quartz Ore
- Level 90: Ancient Debris

### XP Values (Standaard)
- Stone/Cobblestone: 1 XP
- Coal Ore: 5 XP
- Iron Ore: 10 XP
- Gold Ore: 15 XP
- Diamond Ore: 50 XP
- Emerald Ore: 75 XP
- Ancient Debris: 150 XP

## 📦 Installatie

### Vereisten
- Minecraft Server 1.20.x (Spigot/Paper)
- Java 17 of hoger

### Plugin Builden
1. Zorg dat je Maven hebt geïnstalleerd
2. Open een terminal in de plugin folder
3. Run: `mvn clean package`
4. De .jar file staat nu in de `target/` folder

### Installatie op Server
1. Stop je Minecraft server
2. Kopieer `CustomMining-1.0.0.jar` naar de `plugins/` folder
3. Start je server
4. De plugin genereert automatisch de `config.yml` en `playerdata/` folder

## 🎯 Commands

### Speler Commands
- `/mininglevel` of `/mlvl` - Bekijk je eigen mining level en XP
- `/mininglevel <speler>` - Bekijk het level van een andere speler

### Admin Commands
Vereist permission: `custommining.admin`

- `/miningadmin set <speler> <level>` - Zet het level van een speler (1-99)
- `/miningadmin add <speler> <xp>` - Voeg XP toe aan een speler
- `/miningadmin reset <speler>` - Reset het level van een speler naar 1

## ⚙️ Configuratie

De `config.yml` is volledig aanpasbaar:

### XP Values Aanpassen
```yaml
xp-values:
  STONE: 1
  DIAMOND_ORE: 50
  ANCIENT_DEBRIS: 150
```

### Level Requirements Aanpassen
```yaml
level-requirements:
  STONE: 1
  COAL_ORE: 10
  DIAMOND_ORE: 60
```

### Messages Aanpassen
```yaml
messages:
  level-up: "&6&lMINING LEVEL UP! &e%level%"
  insufficient-level: "&cYou need Mining Level %required% to mine this block!"
```

### Level Up Effecten
```yaml
levelup:
  sound: true
  sound-type: ENTITY_PLAYER_LEVELUP
  particles: true
  particle-type: VILLAGER_HAPPY
  broadcast: false  # Broadcast naar alle spelers?
```

### Actionbar Settings
```yaml
actionbar:
  enabled: true
  show-xp-gain: true  # Laat +X XP zien in actionbar
```

## 📊 XP Curve

De plugin gebruikt een exponentiële curve: `XP = 100 * level^2.5`

Voorbeelden van totale XP nodig:
- Level 10: ~3,162 XP
- Level 25: ~31,623 XP
- Level 50: ~353,553 XP
- Level 75: ~1,294,095 XP
- Level 99: ~3,090,295 XP

Dit maakt level 99 een serieuze grind! 💪

## 🎨 Hoe het Werkt

1. **Block Break Event** - Als je een blok probeert te minen:
   - Plugin checkt of je het vereiste level hebt
   - Als je level te laag is → blok breekt NIET + actionbar waarschuwing
   - Als je level hoog genoeg is → blok breekt + je krijgt XP

2. **XP Gain** - Bij het minen van een blok:
   - Je krijgt XP op basis van het blok type
   - XP wordt opgeteld bij je totaal
   - Plugin checkt of je bent geleveled

3. **Level Up** - Als je genoeg XP hebt:
   - Je level gaat omhoog
   - Particles spawnen rond je
   - Level up sound speelt af
   - Je krijgt een message

## 💾 Data Opslag

Player data wordt opgeslagen in YAML files:
- Locatie: `plugins/CustomMining/playerdata/`
- Bestand per speler: `<UUID>.yml`
- Bevat: level en totale XP

Data wordt automatisch:
- Geladen bij join
- Gesaved bij quit
- Gesaved bij server stop

## 🔧 Aanpassingen

Je kunt de plugin makkelijk aanpassen:

### Nieuwe Blokken Toevoegen
Voeg gewoon toe aan `config.yml`:
```yaml
xp-values:
  NETHERRACK: 2
  
level-requirements:
  NETHERRACK: 15
```

### Max Level Verhogen
In `PlayerData.java`, verander:
```java
this.level = Math.min(level, 99); // Verander 99 naar gewenst max
```

En in `LevelManager.java`:
```java
while (level < 99) { // Verander ook hier
```

### XP Curve Aanpassen
In `LevelManager.java`, verander de formule:
```java
return (long) (100 * Math.pow(level, 2.5)); // Pas aan naar wens
```

## 📝 Permissions

- `custommining.admin` - Toegang tot alle admin commands (default: OP)

## 🐛 Troubleshooting

### Plugin laadt niet
- Check of je Java 17+ gebruikt
- Check console voor errors
- Zorg dat je Spigot/Paper 1.20+ gebruikt

### Data wordt niet opgeslagen
- Check of `plugins/CustomMining/playerdata/` bestaat en writable is
- Check console voor errors bij server stop

### XP wordt niet gegeven
- Check of het blok in de `xp-values` config staat
- Gebruik creative mode niet (geeft geen XP)

## 🎯 Toekomstige Features (Ideeën)

Wil je de plugin uitbreiden? Hier zijn ideeën:
- [ ] Prestige systeem (reset naar level 1 voor bonussen)
- [ ] Daily/weekly leaderboards
- [ ] Mining abilities (2x XP, faster mining, etc.)
- [ ] Skill trees met keuzes
- [ ] Team/party XP bonussen
- [ ] Achievements voor bepaalde levels
- [ ] GUI menu voor stats
- [ ] MySQL database support
- [ ] PlaceholderAPI integration

## 📜 Licentie

Vrij te gebruiken en aanpassen!

---

**Veel plezier met minen! ⛏️**
