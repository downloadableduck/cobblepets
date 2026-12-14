package com.jeff.pets.cobblepets.client;

import me.shedaniel.autoconfig.AutoConfig;
import net.minecraft.resources.Identifier;

import static com.jeff.pets.client.Central.CONFIG;
import static com.jeff.pets.cobblepets.Cobblepets.MOD_ID;
import com.jeff.pets.cobblepets.client.CobblepetsClient;
import static com.jeff.pets.cobblepets.client.Vals.*;

public class Utils extends com.jeff.pets.client.Utils {
    public static Identifier cobble(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
    public static Identifier getSkin(String base, String name) {
        if (name.endsWith(".png")) {
            throw new IllegalArgumentException(name + " ended in .png. Remove the extension; it is automatically handled for you.");
        }
        return CobblepetsClient.isShiny ? cobble(base + "shiny.png") : cobble(base + name + ".png");
    }
    public static Identifier getSkin(String skin, String base, String name) {
        if (name.endsWith(".png")) throw new IllegalArgumentException(name + " ended in .png. Remove the extension; it is automatically handled for you.");
        switch (skin) {
            case "normal" -> {
                if (CobblepetsClient.isShiny) {
                    return cobble(base + "shiny.png");
                }
                return cobble(base + name + ".png");
            }
            case "galarian" -> {
                if (CobblepetsClient.isShiny) {
                    return cobble(base + "galarian_shiny.png");
                }
                return cobble(base + "galarian.png");
            }
            case "alolan" -> {
                if (CobblepetsClient.isShiny) {
                    return cobble(base + "alolan_shiny.png");
                }
                return cobble(base + "alolan.png");
            } case "hisuian" -> {
                if (CobblepetsClient.isShiny) {
                    return cobble(base + "hisuian_shiny.png");
                }
                return cobble(base + "hisuian.png");
            }
            case null, default -> throw new IllegalArgumentException("Skin for pet " + name + " did not match any accepted skins! Skin: " + skin);
        }
    }
    public static void assignName(String name) {
        switch (CONFIG.activePet) {
            case BULBASAUR -> CobblepetsClient.bulbasaurName = name;
            case IVYSAUR -> CobblepetsClient.ivysaurName = name;
            case VENUSAUR -> CobblepetsClient.venusaurName = name;
            case CHARMANDER -> CobblepetsClient.charmanderName = name;
            case CHARMELEON -> CobblepetsClient.charmeleonName = name;
            case CHARIZARD -> CobblepetsClient.charizardName = name;
            case SQUIRTLE -> CobblepetsClient.squirtleName = name;
            case BLASTOISE -> CobblepetsClient.blastoiseName = name;
            case WARTORTLE -> CobblepetsClient.wartortleName = name;
            case CATERPIE -> CobblepetsClient.caterpieName = name;
            case METAPOD -> CobblepetsClient.metapodName = name;
            case BUTTERFREE -> CobblepetsClient.butterfreeName = name;
            case WEEDLE -> CobblepetsClient.weedleName = name;
            case KAKUNA -> CobblepetsClient.kakunaName = name;
            case BEEDRILL -> CobblepetsClient.beedrillName = name;
            case PIDGEY -> CobblepetsClient.pidgeyName = name;
            case PIDGEOTTO -> CobblepetsClient.pidgeottoName = name;
            case PIDGEOT -> CobblepetsClient.pidgeotName = name;
            case MEW -> CobblepetsClient.mewName = name;
            case MEWTWO -> CobblepetsClient.mewtwoName = name;
            case DITTO -> CobblepetsClient.dittoName = name;
            case RATTATA -> CobblepetsClient.rattataName = name;
            case RATICATE -> CobblepetsClient.raticateName = name;
            case SPEAROW -> CobblepetsClient.spearowName = name;
            case FEAROW -> CobblepetsClient.fearowName = name;
            case EKANS -> CobblepetsClient.ekansName = name;
            case ARBOK -> CobblepetsClient.arbokName = name;
            case PIKACHU -> CobblepetsClient.pikachuName = name;
            case RAICHU -> CobblepetsClient.raichuName = name;
            case SANDSHREW -> CobblepetsClient.sandshrewName = name;
            case SANDSLASH -> CobblepetsClient.sandslashName = name;
            case NIDORANF -> CobblepetsClient.nidoranfName = name;
            case NIDORINA -> CobblepetsClient.nidorinaName = name;
            case NIDOQUEEN -> CobblepetsClient.nidoqueenName = name;
            case NIDORANM -> CobblepetsClient.nidoranmName = name;
            case NIDORINO -> CobblepetsClient.nidorinoName = name;
            case NIDOKING -> CobblepetsClient.nidokingName = name;
            case CLEFAIRY -> CobblepetsClient.clefairyName = name;
            case CLEFABLE -> CobblepetsClient.clefableName = name;
            case VULPIX -> CobblepetsClient.vulpixName = name;
            case NINETALES -> CobblepetsClient.ninetalesName = name;
            case JIGGLYPUFF -> CobblepetsClient.jigglypuffName = name;
            case WIGGLYTUFF -> CobblepetsClient.wigglytuffName = name;
            case ZUBAT -> CobblepetsClient.zubatName = name;
            case GOLBAT -> CobblepetsClient.golbatName = name;
            case ODDISH -> CobblepetsClient.oddishName = name;
            case GLOOM -> CobblepetsClient.gloomName = name;
            case VILEPLUME -> CobblepetsClient.vileplumeName = name;
            case PARAS -> CobblepetsClient.parasName = name;
            case PARASECT -> CobblepetsClient.parasectName = name;
            case VENONAT -> CobblepetsClient.venonatName = name;
            case VENOMOTH -> CobblepetsClient.venomothName = name;
            case DIGLETT -> CobblepetsClient.diglettName = name;
            case DUGTRIO -> CobblepetsClient.dugtrioName = name;
            case MEOWTH -> CobblepetsClient.meowthName = name;
            case PERSIAN -> CobblepetsClient.persianName = name;
            case PSYDUCK -> CobblepetsClient.psyduckName = name;
            case GOLDUCK -> CobblepetsClient.golduckName = name;
            case MANKEY -> CobblepetsClient.mankeyName = name;
            case PRIMEAPE -> CobblepetsClient.primeapeName = name;
            case GROWLITHE -> CobblepetsClient.growlitheName = name;
            case ARCANINE -> CobblepetsClient.arcanineName = name;
            case POLIWAG -> CobblepetsClient.poliwagName = name;
            case POLIWHIRL -> CobblepetsClient.poliwhirlName = name;
            case POLIWRATH -> CobblepetsClient.poliwrathName = name;
            case ABRA -> CobblepetsClient.abraName = name;
            case KADABRA -> CobblepetsClient.kadabraName = name;
            case ALAKAZAM -> CobblepetsClient.alakazamName = name;
            case MACHOP -> CobblepetsClient.machopName = name;
            case MACHOKE -> CobblepetsClient.machokeName = name;
            case MACHAMP -> CobblepetsClient.machampName = name;
            case BELLSPROUT -> CobblepetsClient.bellsproutName = name;
            case WEEPINBELL -> CobblepetsClient.weepinbellName = name;
            case VICTREEBEL -> CobblepetsClient.victreebelName = name;
            case TENTACOOL -> CobblepetsClient.tentacoolName = name;
            case TENTACRUEL -> CobblepetsClient.tentacruelName = name;
            case GEODUDE -> CobblepetsClient.geodudeName = name;
            case GRAVELER -> CobblepetsClient.gravelerName = name;
            case GOLEM -> CobblepetsClient.golemName = name;
            case PONYTA -> CobblepetsClient.ponytaName = name;
            case RAPIDASH -> CobblepetsClient.rapidashName = name;
            case SLOWPOKE -> CobblepetsClient.slowpokeName = name;
            case SLOWBRO -> CobblepetsClient.slowbroName = name;
            case MAGNEMITE -> CobblepetsClient.magnemiteName = name;
            case MAGNETON -> CobblepetsClient.magnetonName = name;
            case FARFETCHD -> CobblepetsClient.farfetchdName = name;
            case DODUO -> CobblepetsClient.doduoName = name;
            case DODRIO -> CobblepetsClient.dodrioName = name;
            case SEEL -> CobblepetsClient.seelName = name;
            case DEWGONG -> CobblepetsClient.dewgongName = name;
            case GRIMER -> CobblepetsClient.grimerName = name;
            case MUK -> CobblepetsClient.mukName = name;
            case SHELLDER -> CobblepetsClient.shellderName = name;
            case CLOYSTER -> CobblepetsClient.cloysterName = name;
            case GASTLY -> CobblepetsClient.gastlyName = name;
            case HAUNTER -> CobblepetsClient.haunterName = name;
            case GENGAR -> CobblepetsClient.gengarName = name;
            case ONIX -> CobblepetsClient.onixName = name;
            case DROWZEE -> CobblepetsClient.drowzeeName = name;
            case HYPNO -> CobblepetsClient.hypnoName = name;
            case KRABBY -> CobblepetsClient.krabbyName = name;
            case KINGLER -> CobblepetsClient.kinglerName = name;
            case VOLTORB -> CobblepetsClient.voltorbName = name;
            case ELECTRODE -> CobblepetsClient.electrodeName = name;
            case EXEGGCUTE -> CobblepetsClient.exeggcuteName = name;
            case EXEGGUTOR -> CobblepetsClient.exeggutorName = name;
            case RIOLU -> CobblepetsClient.rioluName = name;
            case LUCARIO -> CobblepetsClient.lucarioName = name;
            case SNIVY -> CobblepetsClient.snivyName = name;
            case SERVINE -> CobblepetsClient.servineName = name;
            case SERPERIOR -> CobblepetsClient.serperiorName = name;
            case CUBONE -> CobblepetsClient.cuboneName = name;
            case MAROWAK -> CobblepetsClient.marowakName = name;

            case null, default -> {
            }
        }
    }

    public static boolean isShiny() {
        return CobblepetsClient.isShiny;
    }
}
