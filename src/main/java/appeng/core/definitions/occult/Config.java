package appeng.core.definitions.occult;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.ModConfigSpec.BooleanValue;
import net.neoforged.neoforge.common.ModConfigSpec.Builder;
import net.neoforged.neoforge.common.ModConfigSpec.ConfigValue;
import net.neoforged.neoforge.common.ModConfigSpec.DoubleValue;
import net.neoforged.neoforge.common.ModConfigSpec.IntValue;

public final class Config {
   private static final Builder BUILDER = new Builder();
   public static final BooleanValue CANONICAL_SPIRIT_NAMES = BUILDER.comment(
         new String[]{
            "Dá a todo livro/lâmpada recém-criado um nome fixo por tipo de espírito,", "para que os itens empilhem e os padrões do AE2 reconheçam o resultado."
         }
      )
      .define("canonicalSpiritNames", true);
   public static final ConfigValue<String> FOLIOT_NAME = BUILDER.define("names.foliot", "Aziel");
   public static final ConfigValue<String> DJINNI_NAME = BUILDER.define("names.djinni", "Orobas");
   public static final ConfigValue<String> AFRIT_NAME = BUILDER.define("names.afrit", "Hagenti");
   public static final ConfigValue<String> MARID_NAME = BUILDER.define("names.marid", "Vepar");
   public static final IntValue PATTERN_SCAN_INTERVAL = BUILDER.comment("Ticks entre verificações da Câmara Ritual para atualizar os padrões expostos ao AE2.")
      .defineInRange("patternScanInterval", 100, 20, 1200);
   public static final DoubleValue CHAMBER_DURATION_MULTIPLIER = BUILDER.comment(
         "Multiplicador da duração dos rituais dentro da Câmara Ritual (1.0 = mesma duração do Occultism)."
      )
      .defineInRange("chamberDurationMultiplier", 1.0, 0.01, 10.0);
   public static final DoubleValue CHAMBER_POWER_PER_RITUAL = BUILDER.comment(
         new String[]{
            "Câmara Ritual: energia (AE) por ritual, multiplicada pelo espírito (Foliot 1, Djinni 2, Afrit 4,",
            "Marid 8). O mesmo custo dos rituais do Invocador."
         }
      )
      .defineInRange("chamberPowerPerRitual", 1000.0, 0.0, 1000000.0);
   public static final IntValue CHAMBER_PARALLEL_BASE = BUILDER.comment(
         new String[]{
            "Câmara Ritual: rituais simultâneos por Câmara no tier Foliot; dobra a cada tier (2 → Foliot 2,",
            "Djinni 4, Afrit 8, Marid 16). Vale junto com o limite de co-processadores. 0 = só os co-processadores."
         }
      )
      .defineInRange("chamberParallelBase", 2, 0, 1024);
   public static final BooleanValue CHAMBER_SOUL_GEM_PATTERNS = BUILDER.comment(
         new String[]{
            "Câmara Ritual: oferece ao AE2 um padrão \"encher Soul Gem\" para cada tipo de alma da rede. Desligado",
            "(padrão), o terminal não se enche de Soul Gems fabricáveis a cada mob novo colhido pelo Relicário."
         }
      )
      .define("chamberSoulGemPatterns", false);
   public static final BooleanValue CHAMBER_SPIRIT_FIRE_PATTERNS = BUILDER.comment(
         new String[]{
            "Câmara Ritual: oferece ao AE2 as receitas de Spirit Fire do Occultism (item jogado no fogo espiritual",
            "vira outro) como padrões instantâneos, a partir do tier Foliot."
         }
      )
      .define("chamberSpiritFirePatterns", true);
   public static final DoubleValue CHAMBER_SPIRIT_FIRE_POWER = BUILDER.comment("Câmara Ritual: energia (AE) por item queimado no Spirit Fire.")
      .defineInRange("chamberSpiritFirePower", 50.0, 0.0, 1000000.0);
   public static final DoubleValue SUMMONER_DURATION_MULTIPLIER = BUILDER.comment(
         "Multiplicador da duração das invocações de ritual no Invocador (1.0 = mesma duração do Occultism)."
      )
      .defineInRange("summonerDurationMultiplier", 1.0, 0.01, 10.0);
   public static final DoubleValue SUMMONER_POWER_PER_SOUL = BUILDER.comment(
         "Invocador: parte fixa da energia (AE) para invocar um mob de uma alma (mais summonerPowerPerHealth por vida)."
      )
      .defineInRange("summonerSoulPowerBase", 200.0, 0.0, 1000000.0);
   public static final DoubleValue SUMMONER_POWER_PER_HEALTH = BUILDER.comment(
         "Invocador: energia (AE) a mais por ponto de vida máxima do mob (vaca 10, golem 100, warden 500)."
      )
      .defineInRange("summonerPowerPerHealth", 10.0, 0.0, 100000.0);
   public static final DoubleValue SUMMONER_POWER_PER_RITUAL = BUILDER.comment(
         "Invocador: energia (AE) por ritual, multiplicada pelo espírito (Foliot 1, Djinni 2, Afrit 4, Marid 8)."
      )
      .defineInRange("summonerPowerPerRitual", 1000.0, 0.0, 1000000.0);
   public static final IntValue MACHINE_PULL_INTERVAL = BUILDER.comment(
         "Moinho, Fornalha e Cristalizador de Espíritos: ticks entre um pedido de itens à rede e o próximo (só com filtro)."
      )
      .defineInRange("spiritMachines.pullInterval", 10, 1, 1200);
   public static final IntValue MACHINE_PULL_BATCH = BUILDER.comment(
         "Máquinas de Espíritos: itens que tiram da rede de cada filtro, por pedido (a entrada guarda 192)."
      )
      .defineInRange("spiritMachines.pullBatch", 64, 1, 64);
   public static final DoubleValue MACHINE_SPEED_MULTIPLIER = BUILDER.comment(
         "Máquinas de Espíritos: quantas vezes são mais rápidas que o espírito do Occultism do mesmo tipo e tier (o tempo da receita e o do tier ainda valem). Os Cartões Taumatúrgicos aceleram mais (spiritMachines.celeritySpeedup e epiphanySpeedup). Com 15, o Marid moedor mói em 4 ticks e a Celeridade o deixa instantâneo."
      )
      .defineInRange("spiritMachines.speedMultiplier", 15.0, 1.0, 10000.0);
   public static final IntValue MACHINE_CELERITY_SPEEDUP = BUILDER.comment(
         "Máquinas de Espíritos: quantas vezes o Cartão de Celeridade as acelera. Os cartões se combinam (um de cada tipo): Celeridade e Epifania juntas valem o produto dos dois."
      )
      .defineInRange("spiritMachines.celeritySpeedup", 4, 1, 1024);
   public static final IntValue MACHINE_EPIPHANY_SPEEDUP = BUILDER.comment(
         "Máquinas de Espíritos: quantas vezes o Cartão de Epifania as acelera (nas Câmaras e nos Invocadores, a Epifania continua instantânea)."
      )
      .defineInRange("spiritMachines.epiphanySpeedup", 8, 1, 1024);
   public static final IntValue MACHINE_ITEMS_PER_OPERATION = BUILDER.comment(
         "Máquinas de Espíritos: itens de uma mesma pilha que processam de uma vez (vezes os itens por operação do espírito do Occultism). O rendimento do tier vale para todos."
      )
      .defineInRange("spiritMachines.itemsPerOperation", 8, 1, 64);
   public static final IntValue MACHINE_INSTANT_PER_TICK = BUILDER.comment(
         "Máquinas de Espíritos: quantas operações fazem por tick quando estão instantâneas (um tick ou menos por operação). Limita o trabalho do servidor."
      )
      .defineInRange("spiritMachines.instantPerTick", 16, 1, 1024);
   public static final DoubleValue MACHINE_POWER_PER_ITEM = BUILDER.comment(
         "Máquinas de Espíritos: energia (AE) por item processado, gasta ao começar cada operação."
      )
      .defineInRange("spiritMachines.powerPerItem", 5.0, 0.0, 1000000.0);
   public static final IntValue SUMMONER_KEEP_RADIUS = BUILDER.comment(
         "Invocador, modo manter vivos: raio horizontal (em volta do bloco) em que os mobs dele contam."
      )
      .defineInRange("summonerKeepRadius", 6, 1, 32);
   public static final IntValue SUMMONER_KEEP_INTERVAL = BUILDER.comment("Invocador, modo manter vivos: ticks entre as contagens de mobs vivos.")
      .defineInRange("summonerKeepInterval", 40, 5, 1200);
   public static final IntValue SUMMONER_SOUL_TICKS = BUILDER.comment("Invocador: ticks para invocar um mob a partir de uma alma da rede.")
      .defineInRange("summonerSoulTicks", 20, 1, 1200);
   public static final BooleanValue ALTAR_CLEAN_STUCK = BUILDER.comment(
         "Altar de Almas: limpa os mobs presos com 0 de vida na área dele (a morte foi cancelada por outro mod e o jogo não os remove). Colhe a alma deles, se o filtro aceitar, e tira o mob do mundo. Nunca mexe em jogadores, chefes nem na tag ae2:soulless."
      )
      .define("altar.cleanStuckMobs", true);
   public static final IntValue ALTAR_STUCK_TICKS = BUILDER.comment(
         "Altar de Almas: há quantos ticks um mob precisa estar com 0 de vida, sem sumir, para ser considerado preso (a animação de morte normal dura 20)."
      )
      .defineInRange("altar.stuckTicks", 100, 40, 12000);
   public static final IntValue ALTAR_RADIUS = BUILDER.comment(
         new String[]{
            "Altar de Almas: raio da área de colheita em volta do bloco (4 = cubo 9x9x9), antes dos selos de",
            "ascensão (+2 cada) e dos cartões de Alcance (+2 cada)."
         }
      )
      .defineInRange("altar.radius", 4, 1, 16);
   public static final DoubleValue ALTAR_AMPLIFIER_ENERGY = BUILDER.comment(
         new String[]{
            "Altar de Almas: por quanto cada cartão Amplificador multiplica a energia de cada colheita (cada cartão",
            "rende uma alma a mais por morte). Com 3, um cartão rende 2 almas por 3× a energia e dois rendem 3 almas por 9×.",
            "Com Glasya-Labolas no Conclave a colheita não gasta energia, e as almas a mais continuam."
         }
      )
      .defineInRange("altar.amplifierEnergyFactor", 3.0, 1.0, 10.0);
   public static final DoubleValue RELIQUARY_POWER_PER_KILL = BUILDER.comment(
         new String[]{
            "Altar de Almas: parte fixa da energia AE de cada alma colhida (mais reliquary.powerPerHealth por vida).", "A Lâmina Ceifadora paga o mesmo."
         }
      )
      .defineInRange("reliquary.strikePowerBase", 100.0, 0.0, 1000000.0);
   public static final DoubleValue RELIQUARY_POWER_PER_HEALTH = BUILDER.comment(
         "Altar de Almas: energia AE a mais por ponto de vida máxima do mob, em cada alma colhida."
      )
      .defineInRange("reliquary.powerPerHealth", 5.0, 0.0, 100000.0);
   public static final IntValue WARDEN_INTERVAL = BUILDER.comment("Zelador de Lâmpadas: ticks entre verificações dos Mineshafts vizinhos.")
      .defineInRange("warden.interval", 20, 1, 1200);
   public static final DoubleValue WARDEN_WEAR_THRESHOLD = BUILDER.comment(
         "Zelador de Lâmpadas: fração de desgaste em que a lâmpada é retirada (0.9 = 90% gasta)."
      )
      .defineInRange("warden.wearThreshold", 0.9, 0.05, 1.0);
   public static final IntValue WARDEN_SPARE_LAMPS = BUILDER.comment(
         new String[]{
            "Zelador de Lâmpadas: quantas lâmpadas prontas de cada tipo manter na rede.",
            "Ao retirar uma gasta, se houver menos que isso, pede ao AE2 uma nova (reparo na Câmara).",
            "0 desliga os pedidos automáticos."
         }
      )
      .defineInRange("warden.spareLamps", 1, 0, 64);
   public static final ConfigValue<List<? extends String>> WARDEN_RANKING = BUILDER.comment(
         new String[]{
            "Zelador de Lâmpadas: lâmpadas do melhor para o pior, usadas no modo \"melhor disponível\".",
            "Lâmpadas fora da lista só são usadas no modo \"mesmo tipo\"."
         }
      )
      .defineListAllowEmpty(
         "warden.ranking",
         List.of("occultism:miner_marid_master", "occultism:miner_afrit_deeps", "occultism:miner_djinni_ores", "occultism:miner_foliot_unspecialized"),
         () -> "",
         o -> o instanceof String
      );
   public static final IntValue INFUSION_AEGIS_SOULS = BUILDER.comment("Peitoral Anímico: almas da rede vinculada gastas para salvar o dono da morte.")
      .defineInRange("infusion.aegisSouls", 16, 1, 100000);
   public static final IntValue INFUSION_AEGIS_COOLDOWN = BUILDER.comment("Peitoral Anímico: segundos de descanso depois de salvar o dono.")
      .defineInRange("infusion.aegisCooldown", 300, 0, 86400);
   public static final IntValue CONCLAVE_TRIBUTE_INTERVAL = BUILDER.comment("Conclave: ticks entre os tributos de almas que o demônio cobra (1200 = 1 minuto).")
      .defineInRange("conclave.tributeInterval", 1200, 20, 72000);
   public static final IntValue CONCLAVE_MAX_KINGS = BUILDER.comment("Conclave: pactos com Reis (Paimon, Belial, Zagan) ativos ao mesmo tempo numa rede.")
      .defineInRange("conclave.maxKings", 1, 0, 16);
   public static final IntValue CONCLAVE_MAX_LESSER = BUILDER.comment(
         new String[]{"Conclave: pactos com Duques e Presidentes (Bune, Glasya-Labolas, Marbas) ativos ao mesmo tempo numa", "rede."}
      )
      .defineInRange("conclave.maxLesser", 2, 0, 16);
   public static final IntValue CONCLAVE_GLASYA_RADIUS = BUILDER.comment(
         "Conclave: blocos a mais no raio de colheita de cada Altar da rede com o pacto de Glasya-Labolas."
      )
      .defineInRange("conclave.glasyaRadius", 4, 0, 16);
   public static final IntValue CONCLAVE_ZAGAN_CAPACITY = BUILDER.comment(
         new String[]{
            "Conclave: lingotes que o cadinho de Zagan segura esperando para entrar na rede; cheio, o minério", "bruto passa direto para as células."
         }
      )
      .defineInRange("conclave.zaganCapacity", 4096, 64, 1000000);
   public static final Map<String, BooleanValue> FEATURES = new LinkedHashMap<>();
   public static final ModConfigSpec SPEC;

   private Config() {
   }

   static {
      BUILDER.comment(
            new String[]{
               "Liga e desliga partes do mod (reinicie o jogo ou o servidor): desligada, a parte some da aba criativa e do",
               "JEI/EMI e as receitas não carregam. O que já foi colocado num mundo continua funcionando."
            }
         )
         .push("features");

      for (Feature feature : Feature.values()) {
         FEATURES.put(feature.key(), BUILDER.comment("Liga " + feature.description() + ".").define(feature.key(), true));
      }

      BUILDER.pop();
      SPEC = BUILDER.build();
   }
}
