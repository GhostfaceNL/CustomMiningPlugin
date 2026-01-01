# 🚀 QUICK START GUIDE - CustomMining Plugin

## Wat heb je gemaakt? ✅

Een volledig werkende Minecraft plugin met:
- ✅ Mining level systeem (1-99)
- ✅ Blokken gelockt achter levels
- ✅ Exponentiële XP curve (level 99 is lang grinden!)
- ✅ Actionbar warnings als level te laag is
- ✅ Level up particles + sounds
- ✅ YAML data opslag
- ✅ Admin commands
- ✅ Volledig configureerbaar

## 🛠️ INSTALLATIE (3 STAPPEN)

### 1. Build de Plugin
```bash
cd CustomMiningPlugin
mvn clean package
```
→ De JAR file komt in `target/CustomMining-1.0.0.jar`

### 2. Installeer op Server
- Stop je Minecraft server
- Kopieer de JAR naar `plugins/` folder
- Start je server

### 3. Klaar!
De plugin werkt direct out-of-the-box met de standaard configuratie.

## 🎮 SNEL TESTEN

1. Join je server
2. Probeer stone te minen → werkt (level 1)
3. Probeer diamond ore te minen → werkt NIET (need level 60)
4. Type `/mininglevel` → zie je level/XP
5. Geef jezelf level: `/miningadmin set <jouwname> 60`
6. Probeer diamond nu → werkt!

## ⚙️ BELANGRIJKE CONFIG

Bestand: `plugins/CustomMining/config.yml`

### Snel level requirements aanpassen:
```yaml
level-requirements:
  DIAMOND_ORE: 60    # Verander naar 30 voor makkelijker
  ANCIENT_DEBRIS: 90  # Verander naar 50 voor makkelijker
```

### XP sneller verdienen:
```yaml
xp-values:
  STONE: 5           # Was 1, nu 5x sneller!
  DIAMOND_ORE: 200   # Was 50, nu 4x meer!
```

## 📋 COMMANDS CHEAT SHEET

### Spelers:
- `/mininglevel` → Je eigen level
- `/ml` → Korte versie

### Admin (OP only):
- `/madmin set <speler> 99` → Max level geven
- `/madmin add <speler> 10000` → 10k XP geven
- `/madmin reset <speler>` → Reset naar level 1

## 🎯 LEVEL PROGRESSION (STANDAARD)

Level → Unlock
1 → Stone, Dirt (start)
10 → Coal
15 → Copper
25 → Iron
40 → Gold
50 → Redstone
60 → Diamond ⭐
70 → Emerald
90 → Ancient Debris 💎
99 → MAX LEVEL!

## 💡 TIPS & TRICKS

### Test Mode (sneller levelen):
In config.yml, verander alle XP values naar 100+
```yaml
xp-values:
  STONE: 100
  COAL_ORE: 500
```

### Geen Particles/Sounds:
```yaml
levelup:
  sound: false
  particles: false
```

### Broadcast Level Ups:
```yaml
levelup:
  broadcast: true  # Iedereen ziet als iemand level up!
```

## 🐛 PROBLEMEN?

**Plugin laadt niet?**
- Check Java versie: `java -version` (moet 17+ zijn)
- Check Spigot versie (moet 1.20+ zijn)

**Geen XP?**
- Check of je niet in creative bent
- Check console voor errors

**Data niet opgeslagen?**
- Check `plugins/CustomMining/playerdata/` folder bestaat

## 📚 VOLLEDIGE DOCUMENTATIE

Zie `README.md` voor:
- Gedetailleerde XP curve uitleg
- Code structuur
- Hoe alles werkt
- Uitbreidingsmogelijkheden

---

**VEEL PLEZIER! ⛏️💎**
