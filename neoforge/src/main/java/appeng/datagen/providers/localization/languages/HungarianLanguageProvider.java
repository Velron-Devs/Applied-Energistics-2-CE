package appeng.datagen.providers.localization.languages;

import net.minecraft.data.PackOutput;

import appeng.core.AppEng;
import appeng.datagen.providers.localization.AE2LanguageOrder;
import appeng.datagen.providers.localization.OrderedLanguageProvider;

public class HungarianLanguageProvider extends OrderedLanguageProvider {
    public HungarianLanguageProvider(PackOutput output) {
        super(output, AppEng.MOD_ID, "hu_hu", AE2LanguageOrder.ORDER);
    }

    @Override
    protected void addTranslations() {
        // Creative tabs
        add("gui.ae2.CreativeTabFacades", "Applied Energistics 2 - Látszatok");

        // Cable parts
        add("item.ae2.cable_energy_acceptor", "Energia Befogadó");
        add("item.ae2.cable_interface", "ME Interfész");

        add("item.ae2.import_bus", "ME Import Busz");
        add("item.ae2.export_bus", "ME Export Busz");

        add("item.ae2.level_emitter", "ME Szint Kibocsátó");

        add("item.ae2.crafting_terminal", "ME barkácsterminál");

        // Network blocks
        add("block.ae2.controller", "ME Vezérlő");
        add("block.ae2.drive", "ME Meghajtó");
        add("block.ae2.chest", "ME Láda");
        add("block.ae2.interface", "ME Interfész");
        add("block.ae2.wireless_access_point", "ME Vezetéknélküli Hozzáférési Pont");

        add("block.ae2.quantum_ring", "ME Kvantum Gyűrű");
        add("block.ae2.quantum_link", "ME Kvantum Összekötő Kamra");

        add("block.ae2.spatial_pylon", "Tér-Pylon");
        add("block.ae2.spatial_io_port", "Tér-IO Port");

        add("block.ae2.energy_acceptor", "Energia Befogadó");
        add("block.ae2.energy_cell", "Energia Cella");
        add("block.ae2.dense_energy_cell", "Sűrű Energia Cella");
        add("block.ae2.vibration_chamber", "Vibrációs Kamra");

        // Crafting CPU blocks
        add("block.ae2.crafting_monitor", "Barkácsmonitor");

        // Machines
        add("block.ae2.inscriber", "Karcoló");
        add("block.ae2.charger", "Töltő");
        add("block.ae2.molecular_assembler", "Molekuláris Összeállító");
        add("block.ae2.condenser", "Anyag Sűrítő");
        add("block.ae2.cell_workbench", "Cella Munkaasztal");

        // Upgrade cards
        add("item.ae2.crafting_card", "Barkácskártya");

        // Patterns
        add("item.ae2.crafting_pattern", "Barkácsoló Minta");
        add("item.ae2.processing_pattern", "Feldolgozó Minta");

        // Tools
        add("item.ae2.meteorite_compass", "Meteor Iránytű");
        add("item.ae2.network_tool", "Hálózati Eszköz");

        add("item.ae2.wireless_terminal", "Vezeték nélküli terminál");
        add("item.ae2.wireless_crafting_terminal", "Vezeték nélküli barkácsterminál");

        // World blocks
        add("block.ae2.quartz_cluster", "Certus kvarc-kristálycsoport");

        add("block.ae2.sky_stone_chest", "Égboltkő Láda");
        add("block.ae2.smooth_sky_stone_chest", "Égboltkő Blokk Láda");

        add("block.ae2.quartz_fixture", "Töltött Kvarc Test");
        add("block.ae2.light_detector", "Fény Észlelő test");
        add("block.ae2.tiny_tnt", "Pici TNT");

        // Building blocks
        add("block.ae2.quartz_glass", "Kvarc Üveg");
        add("block.ae2.quartz_vibrant_glass", "Vibráló Kvarc Üveg");

        add("block.ae2.fluix_block", "Fluix Blokk");

        add("block.ae2.quartz_block", "Certus Kvarc Blokk");
        add("block.ae2.quartz_slab", "Certus kvarclap");
        add("block.ae2.quartz_stairs", "Certus kvarclépcső");
        add("block.ae2.quartz_wall", "Certus kvarcfal");

        add("block.ae2.quartz_bricks", "Certus kvarctégla");
        add("block.ae2.quartz_brick_slab", "Certus kvarctégla lap");
        add("block.ae2.quartz_brick_stairs", "Certus kvarctégla lépcső");
        add("block.ae2.quartz_brick_wall", "Certus kvarcfal");

        add("block.ae2.chiseled_quartz_block", "Finom Certus Kvarc Blokk");

        add("block.ae2.quartz_pillar", "Certus Kvarc Oszlop");

        add("block.ae2.sky_stone_block", "Égboltkő");

        add("block.ae2.smooth_sky_stone_block", "Égboltkő Blokk");

        add("block.ae2.sky_stone_brick", "Égboltkő Tégla");

        add("block.ae2.sky_stone_small_brick", "Kicsi Égboltkő Tégla");

        // GUI: screen titles
        add("gui.ae2.MEChest", "ME Láda");
        add("gui.ae2.Drive", "ME Meghajtó");
        add("gui.ae2.Interface", "ME Interfész");
        add("gui.ae2.Wireless", "Vezetéknélküli Hozzáférési Pont");
        add("gui.ae2.QuantumLinkChamber", "Kvantum összekötő kamra");

        add("gui.ae2.ImportBus", "ME Import Busz");
        add("gui.ae2.ExportBus", "ME Export Busz");
        add("gui.ae2.IOBuses", "ME Import/Export Busz");
        add("gui.ae2.StorageBus", "Tároló Busz");
        add("gui.ae2.LevelEmitter", "ME Szint Kibocsátó");

        add("gui.ae2.Inscriber", "Véső");
        add("gui.ae2.MolecularAssembler", "Molekuláris Összeállító");
        add("gui.ae2.Condenser", "Anyag Sűrítő");
        add("gui.ae2.VibrationChamber", "Vibrációs Kamra");
        add("gui.ae2.CellWorkbench", "Cella Munkaasztal");
        add("gui.ae2.SkyChest", "Ékboltkő Láda");
        add("gui.ae2.SpatialIOPort", "Tér-IO Port");

        add("gui.ae2.Terminal", "Terminál");
        add("gui.ae2.CraftingTerminal", "Barkácsoló Terminál");
        add("gui.ae2.WirelessTerminal", "Vezetéknélküli terminál");
        add("gui.ae2.PortableCell", "Szállítható Cella");
        add("gui.ae2.StorageCells", "ME Tároló Cellák");

        add("gui.ae2.NetworkTool", "Hálózati Eszköz");
        add("gui.ae2.QuartzCuttingKnife", "Kvarc Vágókés");
        add("gui.ae2.Priority", "Prioritás");

        // GUI: buttons and words used in several screens
        add("gui.ae2.Next", "Következő");
        add("gui.ae2.Start", "Indítás");
        add("gui.ae2.Cancel", "Mégse");
        add("gui.ae2.Clean", "Tiszta");
        add("gui.ae2.Config", "Konfiguráció");
        add("gui.ae2.Yes", "Igen");
        add("gui.ae2.No", "Nem");

        add("gui.ae2.And", "és");
        add("gui.ae2.Of", "-ból/-ből");
        add("gui.ae2.With", "Az alábbiakkal");
        add("gui.ae2.Nothing", "Semmi");
        add("gui.ae2.Empty", "Üres");
        add("gui.ae2.Blank", "Üres");

        add("gui.ae2.Types", "Típus");
        add("gui.ae2.Stored", "Tárolva");
        add("gui.ae2.StoredItems", "Tárolt Tárgyak");
        add("gui.ae2.Stores", "Tárak");

        add("gui.ae2.SelectAmount", "Válassz mennyíséget");

        add("gui.tooltips.ae2.Clear", "Ürítés");
        add("gui.tooltips.ae2.ClearSettings", "Beállítások konfigurálása/törlése");

        add("gui.tooltips.ae2.PowerUnits", "Energia egységek");

        add("gui.ae2.Black", "Fekete");
        add("gui.ae2.Blue", "Kék");
        add("gui.ae2.Brown", "Barna");
        add("gui.ae2.Cyan", "Cián");
        add("gui.ae2.Gray", "Szürke");
        add("gui.ae2.Green", "Zöld");
        add("gui.ae2.LightBlue", "Világoskék");
        add("gui.ae2.LightGray", "Világosszürke");
        add("gui.ae2.Magenta", "Bíborvörös");
        add("gui.ae2.Orange", "Narancs");
        add("gui.ae2.Purple", "Lila");
        add("gui.ae2.Red", "Vörös");
        add("gui.ae2.White", "Fehér");
        add("gui.ae2.Yellow", "Sárga");

        // GUI: settings buttons
        add("gui.tooltips.ae2.RedstoneMode", "Vöröskő Mód");
        add("gui.tooltips.ae2.AlwaysActive", "Mindig aktív");
        add("gui.tooltips.ae2.ActiveWithoutSignal", "Jel nélkül aktív");
        add("gui.tooltips.ae2.ActiveWithSignal", "Jellel aktív");
        add("gui.tooltips.ae2.ActiveOnPulse", "Pulzusonként aktív");

        add("gui.tooltips.ae2.LevelType", "Szint Típus");
        add("gui.tooltips.ae2.LevelType_Item", "Tárgy");
        add("gui.tooltips.ae2.LevelType_Energy", "Energia");
        add("gui.tooltips.ae2.EmitLevelsBelow", "Kibocsátás ha a szint a határérték alatt van vagy azzal egyenlő.");
        add("gui.tooltips.ae2.EmitLevelAbove", "Kibocsátás ha a szint a határérték felett van vagy azzal egyenlő.");

        add("gui.tooltips.ae2.EmitterMode", "Barkács Kibocsátó Mód");
        add("gui.tooltips.ae2.CraftViaRedstone", "Jel kibocsátása barkácsoláshoz.");
        add("gui.tooltips.ae2.EmitWhenCrafting", "Jel kibocsatása barkácsoláskor.");

        add("gui.tooltips.ae2.Craft", "Barkácsoló Viselkedés");
        add("gui.tooltips.ae2.CraftOnly", "Ne használjon tárolt tárgyakat, csak export közben barkácsoljon.");
        add("gui.tooltips.ae2.CraftEither", "Használjon tárolt tárgyakat, vagy eyport közben barkácsoljon.");

        add("gui.tooltips.ae2.FuzzyMode", "Megkülönböztető összehasonlítás");
        add("gui.tooltips.ae2.FZIgnoreAll", "Akármelyikkel egyező");
        add("gui.tooltips.ae2.FZPercent_25", "25% sérülésnél való elválasztás");
        add("gui.tooltips.ae2.FZPercent_50", "50% sérülésnél való elválasztás");
        add("gui.tooltips.ae2.FZPercent_75", "75% sérülésnél való elválasztás");

        add("gui.tooltips.ae2.IOMode", "Bemenet/Kimenet Mód");
        add("gui.tooltips.ae2.Read", "Csak eltávolítás");
        add("gui.tooltips.ae2.Write", "Csak behelyezés");
        add("gui.tooltips.ae2.ReadWrite", "Két irányú");

        add("gui.tooltips.ae2.ReportInaccessibleItems", "Elérhetetlen tárgyak jelentése");
        add("gui.tooltips.ae2.ReportInaccessibleItemsYes", "Igen: Az el nem távolítható tárgyak is megjelennek.");
        add("gui.tooltips.ae2.ReportInaccessibleItemsNo", "Nem: Csak az eltávolítható tárgyak jelennek meg.");

        add("gui.tooltips.ae2.PartitionStorage", "Partició Tároló");
        add("gui.tooltips.ae2.PartitionStorageHint", "A jelenleg tárolt tárgyak szerint konfigurálja a particiót.");
        add("gui.ae2.CopyMode", "Másoló mód");
        add("gui.ae2.CopyModeDesc", "Befolyásolja hogy a beállítás ablakon lévő tárgyak megjelennek-e a terminálban.");

        add("gui.tooltips.ae2.BlockPlacement", "Blokk lehelyezés");
        add("gui.tooltips.ae2.BlockPlacementYes", "A blokkok blokk ként lesznek lehelyezve.");
        add("gui.tooltips.ae2.BlockPlacementNo", "A blokkok tárgyként lesznek eldobva.");

        add("gui.tooltips.ae2.SchedulingMode", "Ütemező Mód");
        add("gui.tooltips.ae2.SchedulingModeDefault",
                "Az első tárgy eltávolítása míg a hálózat üres, majd a következőké.");
        add("gui.tooltips.ae2.SchedulingModeRoundRobin", "Eltávolítás körkörösen.");
        add("gui.tooltips.ae2.SchedulingModeRandom", "Eltávolítás véletlenszerűen.");

        add("gui.tooltips.ae2.InterfaceBlockingMode", "Torlaszoló Mód");
        add("gui.tooltips.ae2.Blocking", "Ne helyezzen barkácsoló tárgyakat a tárolóba ha az tartalmaz tárgyakat.");
        add("gui.tooltips.ae2.NonBlocking", "A cél tároló tartalmának figyelmenkívül hagyása.");
        add("gui.tooltips.ae2.InterfaceCraftingMode", "Barkácsoló Mód");

        add("gui.tooltips.ae2.LockCraftingModeNone", "Soha");

        add("gui.tooltips.ae2.TransferDirection", "Átviteli irány");
        add("gui.tooltips.ae2.TransferToStorageCell", "Az adat Taroló Cella felé való átvitele");
        add("gui.tooltips.ae2.TransferToNetwork", "Az adat hálózat felé való átvitele");

        add("gui.tooltips.ae2.OperationMode", "Művelet Mód");
        add("gui.tooltips.ae2.MoveWhenEmpty", "Helyezze a kimenetfelé mikor üres.");
        add("gui.tooltips.ae2.MoveWhenWorkIsDone", "Helyezze a kimenetfelé mikor a feladat kész van.");
        add("gui.tooltips.ae2.MoveWhenFull", "Helyezze a kimenetfelé mikor megtelt.");

        add("gui.tooltips.ae2.CondenserOutput", "ME Sűrítő - Kimenet");
        add("gui.tooltips.ae2.Trash", "Tágyak elpusztítása");
        add("gui.tooltips.ae2.MatterBalls", "Anyaglabdává sűrítés \n%s darabonként");
        add("gui.tooltips.ae2.Singularity", "Szingularitássá sűrítés \n%s darabonként");

        add("gui.ae2.TransparentFacades", "Átlátszó Látszatok");
        add("gui.ae2.TransparentFacadesHint",
                "Irányítja a látszatok láthatóságát miközben a Hálózati Eszköz a hotbarodon van.");

        // GUI: terminals
        add("gui.tooltips.ae2.SortBy", "Rendezés");
        add("gui.tooltips.ae2.ItemName", "Tárgy neve szerint");
        add("gui.tooltips.ae2.NumberOfItems", "Tárgyak száma szerint");
        add("gui.tooltips.ae2.Mod", "Mod szerint");
        add("gui.tooltips.ae2.SortOrder", "Rendezési irány");

        add("gui.tooltips.ae2.View", "Nézett:");
        add("gui.tooltips.ae2.StoredItems", "Tárolt tárgyak");
        add("gui.tooltips.ae2.StoredCraftable", "Tárolt / Barkácsolható tárgyak");
        add("gui.tooltips.ae2.Craftable", "Barkácsolható");

        add("gui.tooltips.ae2.TerminalStyle", "Terminál Stílus");
        add("gui.tooltips.ae2.TerminalStyle_Small", "Kicsi Középreigazított Terminál");
        add("gui.tooltips.ae2.TerminalStyle_Tall", "Magas Középreigazított Terminál");

        add("gui.ae2.SearchSettingsTitle", "Keresési rublika mód");

        add("gui.tooltips.ae2.InventoryTweaks", "Inventory Tweaks szerint");
        add("gui.tooltips.ae2.TrashController", "Törlés Shift/Szóköz+Kattintással.");

        add("gui.tooltips.ae2.Stash", "Tárgyak raktározása");
        add("gui.tooltips.ae2.StashDesc", "A tárgyak barkácsfelületről való hálózatba helyezése.");

        // GUI: autocrafting
        add("gui.ae2.CraftingPlan", "Barkácsolási terv - %s");
        add("gui.ae2.CraftingStatus", "Barkácsolási Státusz");
        add("gui.ae2.SelectedCraftingCPU", "Barkácsolási CPU: %s");
        add("gui.ae2.NoCraftingCPUs", "Nincs elérhető Barkácsolási CPU");
        add("gui.ae2.NoCraftingJobs", "Nincs aktív Barkács folyamat");
        add("gui.ae2.Automatic", "Automatikus");

        add("gui.ae2.CalculatingWait", "Számítás folyamatban...");
        add("gui.ae2.BytesUsed", "%s Használt bájtok");
        add("gui.ae2.ConfirmCraftCpuStatus", "Bájt: %s : Segéd CPU: %s");
        add("gui.ae2.ConfirmCraftNoCpu", "Bájt: N/A : Segéd CPU: N/A");

        add("gui.ae2.FromStorage", "Rendelkezésre áll: %s");
        add("gui.ae2.Missing", "Hiányzik: %s");
        add("gui.ae2.ToCraft", "Hogy barkácsoljon: %s");
        add("gui.ae2.Crafting", "Barkácsolás alatt: %s");
        add("gui.ae2.Scheduled", "Ütemezett: %s");

        // GUI: patterns
        add("gui.ae2.Patterns", "Minták");
        add("gui.ae2.Encoded", "Kódolva");
        add("gui.ae2.InvalidPattern", "Érvénytelen Minta");

        add("gui.ae2.Crafts", "Barkácsol");
        add("gui.ae2.Produces", "Amít készít");

        add("gui.tooltips.ae2.Encode", "Minta kódolása");
        add("gui.tooltips.ae2.EncodeDescription",
                "A betáplált minta jelenlegi Kódolt Mintára, vagy elérhető Üres Mintára írása.");

        add("gui.tooltips.ae2.SubstitutionsOn", "Pótlékok engedélyezve.");
        add("gui.tooltips.ae2.SubstitutionsOff", "Pótlékok tiltva.");

        // GUI: storage cells and upgrades
        add("gui.ae2.Partitioned", "Particionált");
        add("gui.ae2.Included", "Tartalmazott");
        add("gui.ae2.Excluded", "Kihagyott");
        add("gui.ae2.Precise", "Precíz");
        add("gui.ae2.Fuzzy", "Megkülönböztető");

        add("gui.ae2.StoredSize", "Tárolt Méret");

        // GUI: network, energy, wireless and spatial IO
        add("gui.ae2.NetworkDetails", "Hálózati Részletek");
        add("gui.ae2.EnergyDrain", "Passzív energia igény: %s");
        add("gui.ae2.PowerInputRate", "Energia Bemenet: %s");
        add("gui.ae2.PowerUsageRate", "Energia Használat: %s");
        add("gui.ae2.StoredEnergy", "Tárolt Energia");
        add("gui.ae2.Installed", "Telepítve: %s");

        add("gui.ae2.Linked", "Összekötve");
        add("gui.ae2.Unlinked", "Nincs Összekötve");
        add("gui.ae2.WirelessRange", "Hatótáv: %s m");

        add("gui.ae2.StoredPower", "Tárolt Energia: %s");
        add("gui.ae2.MaxPower", "Maximum Energia: %s");
        add("gui.ae2.RequiredPower", "Szükséges Energia: %s");
        add("gui.ae2.Efficiency", "Hatékonyság: %s%%");

        add("gui.ae2.SpatialAnchorUsedPower", "Energia Használat: %s");

        // Item tooltips and recipe hints
        add("gui.tooltips.ae2.DoesntDespawn", "Ez a tárgy nem fog eltűnni.");

        add("gui.ae2.FacadeCrafting", "Látszat Barkácsolás");

        add("gui.ae2.PressureTunnel", "Nyomás");

        add("gui.ae2.InWorldCrafting", "AE2 Világbeli Barkácsolás");
        add("gui.ae2.inWorldSingularity",
                "A készítéséhez dobj egy Szingularitást és egy Bevégzőgyöngy Port a földre és robbantsd fel őket.");

        add("gui.ae2.OfSecondOutput", "%1$d%% Esély másodlagos termékre.");
        add("gui.ae2.NoSecondOutput", "Nincs másodlagos termék");
        add("gui.ae2.MultipleOutputs", "%1$d%% esély másodlagos, %2$d%% esély harmadlagos termékre.");

        // Chat and action bar messages
        add("chat.ae2.LoadedSettings", "Beállítások sikeresen beolvasva.");
        add("chat.ae2.SavedSettings", "Beállítások sikeresen mentve.");
        add("chat.ae2.SettingCleared", "Beállítások törölve.");

        add("exported_setting.ae2.exported_patterns", "Minták");
        add("exported_setting.ae2.exported_priority", "Prioritás");

        add("chat.ae2.ChestCannotReadStorageCell", "Az ME Láda nem tudja olvasni a tároló cellát.");
        add("chat.ae2.AmmoDepleted", "A lőszer kiürült.");
        add("chat.ae2.isNowLocked", "Monitor zárolva.");
        add("chat.ae2.isNowUnlocked", "Monitor feloldva.");

        add("chat.ae2.DeviceNotLinked", "Az eszköz nincs összekötve.");
        add("chat.ae2.OutOfRange", "A vezetéknélküli hozzáférési pont hatókörön kívül van.");
        add("chat.ae2.DeviceNotPowered", "A készülékenergia szintje alacsony.");
        add("chat.ae2.MachineNotPowered", "A gép nem kap energiát.");
        add("chat.ae2.CommunicationError", "Hiba a hálózattal való kommunikáció közben.");

        // Commands
        add("commands.ae2.usage",
                "Applied Energistics 2 által nyújtott parancsok - Használd az /ae2 list parancsot hogy kilistázza őket, és az /ae2 help _____ parancsot a segítséghez.");
        add("commands.ae2.permissions", "Nincs elegendő engedélyed hogy futtasd ezt a parancsot.");
        add("commands.ae2.ChunkLoggerOn", "Darabka naplózás bekapcsolva");
        add("commands.ae2.ChunkLoggerOff", "Darabka naplózás kikapcsolva");

        // Jade (block information)
        add("waila.ae2.DeviceOnline", "Eszköz Online");
        add("waila.ae2.DeviceOffline", "Eszköz Offline");
        add("waila.ae2.DeviceMissingChannel", "Hiányzó Csatorna");
        add("waila.ae2.ChannelsOf", "%2$d Csatornából %1$d használatban");

        add("waila.ae2.P2PUnlinked", "Nincs Összekötve");

        add("waila.ae2.Contains", "Energiaszint");
        add("waila.ae2.Crafting", "Barkácsol");
        add("waila.ae2.Showing", "Mutatott tárgy");
        add("waila.ae2.Locked", "Zárolva");
        add("waila.ae2.Unlocked", "Feloldva");

        // The One Probe (block information)
        add("theoneprobe.ae2.device_online", "Eszköz Online");
        add("theoneprobe.ae2.device_offline", "Eszköz Offline");
        add("theoneprobe.ae2.device_missing_channel", "Hiányzó Csatorna");
        add("theoneprobe.ae2.channels_of", "%2$d Csatornából %1$d használatban");

        add("theoneprobe.ae2.p2p_unlinked", "Nincs Összekötve");

        add("theoneprobe.ae2.showing", "Mutatott tárgy");
        add("theoneprobe.ae2.locked", "Zárolva");
        add("theoneprobe.ae2.unlocked", "Feloldva");

        // JEI, REI and EMI (recipe viewers)
        add("ae2.emi_integration.category_charger", "Töltő");
        add("ae2.emi_integration.category_inscriber", "Véső");

        // Advancements
        add("achievement.ae2.Root", "Applied Energistics");
        add("achievement.ae2.Compass", "Meteorit vadász");
        add("achievement.ae2.Compass.desc", "Készíts egy Meteor Iránytűt");
        add("achievement.ae2.Presses", "Ismeretlen technológia");
        add("achievement.ae2.Presses.desc", "Találj egy Processzor lenyomatot");
        add("achievement.ae2.Charger.desc", "Készíts egy Töltőt");
        add("achievement.ae2.ChargedQuartz", "Megrázó");
        add("achievement.ae2.ChargedQuartz.desc", "Találj Töltött Kvarcot");
        add("achievement.ae2.Fluix", "Természetellenes");
        add("achievement.ae2.CrystalGrowthAccelerator", "A Gyorsító egy alábecslés");
        add("achievement.ae2.CrystalGrowthAccelerator.desc", "Készíts egy Krisztály Növekedés Gyorsítót");

        add("achievement.ae2.GlassCable", "Fluix Energia Kapcsolat");
        add("achievement.ae2.GlassCable.desc", "Készíts ME Üveg Kábelt");
        add("achievement.ae2.Facade", "Hálózati esztétika");
        add("achievement.ae2.Facade.desc", "Készíts egy kábel látszatot");
        add("achievement.ae2.Controller", "Hálózati kapcsolótábla");
        add("achievement.ae2.Controller.desc", "Készíts egy Vezérlőt");
        add("achievement.ae2.Networking1", "Hálózati tanonc");
        add("achievement.ae2.Networking1.desc", "Érj el 8 csatornát egy hálózaton akármivel.");
        add("achievement.ae2.Networking2", "Hálózati Mérnök");
        add("achievement.ae2.Networking2.desc", "Érj el 128 csatornát a hálózaton akármivel.");
        add("achievement.ae2.Networking3", "Hálózat Adminisztrátor");
        add("achievement.ae2.Networking3.desc", "Érj el 2048 csatornát a hálózaton akármivel.");
        add("achievement.ae2.NetworkTool", "Hálózat diagnosztika");
        add("achievement.ae2.NetworkTool.desc", "Készíts egy Hálózati Eszközt");
        add("achievement.ae2.P2P", "Ponttol pontig hálózat");
        add("achievement.ae2.P2P.desc", "Készíts egy P2P Alagutat");
        add("achievement.ae2.QNB", "Kvantum Alagutazás");
        add("achievement.ae2.QNB.desc", "Készíts egy Kvantum Összeköttetést.");
        add("achievement.ae2.Recursive", "Rekurzív Hálózat");
        add("achievement.ae2.Recursive.desc", "Helyezz egy Interfészt egy Tároló Buszra.");

        add("achievement.ae2.StorageCell", "Jobb mint a ládák");
        add("achievement.ae2.StorageCell.desc", "Készíts egy Tároló Cellát");
        add("achievement.ae2.PortableCell", "Tárolási Nomád");
        add("achievement.ae2.PortableCell.desc", "Készíts egy Hordozható Tárolót");
        add("achievement.ae2.StorageBus", "Határtalan potenciál");
        add("achievement.ae2.StorageBus.desc", "Készíts egy Tároló Buszt");
        add("achievement.ae2.IOPort", "Tároló Cella keverés");
        add("achievement.ae2.IOPort.desc", "Készíts egy ME IO Portot");
        add("achievement.ae2.SpatialIO", "Térbeli koordináció");
        add("achievement.ae2.SpatialIO.desc", "Készíts egy Tér-IO portot");
        add("achievement.ae2.SpatialIOExplorer", "Ahol még ember nem járt");
        add("achievement.ae2.SpatialIOExplorer.desc", "Legyél tárolva egy Térbeli Tároló Cellában");

        add("achievement.ae2.CraftingTerminal", "Egy (sokkal) nagyobb asztal");
        add("achievement.ae2.CraftingTerminal.desc", "Készíts egy Barkácsoló Terminált");
        add("achievement.ae2.PatternTerminal", "Barkácsoló Maestro");
        add("achievement.ae2.PatternTerminal.desc", "Készíts egy Minta Terminált");
        add("achievement.ae2.CraftingCPU", "Next Gen Barkácsolás");
        add("achievement.ae2.CraftingCPU.desc", "Készíts egy Barkácsoló Egységet");

        // Entities, dimension, deaths and statistics
        add("stat.ae2.items_inserted", "Tárgyak hozzáadva ME tárolókhoz");
        add("stat.ae2.items_extracted", "Tárgyak eltávolítva ME tárolókból");
    }
}
