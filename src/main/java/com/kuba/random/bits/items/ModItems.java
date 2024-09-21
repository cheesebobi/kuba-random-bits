package com.kuba.random.bits.items;

import com.kuba.random.bits.KubaRandomBits;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item DIAMOND_GEAR = registerItemWithGroup("diamond_gear", new Item(new FabricItemSettings()));

    public static final Item WOOD_GEAR = registerItemWithGroup("wood_gear", new Item(new FabricItemSettings()));

    public static final Item STONE_GEAR = registerItemWithGroup("stone_gear", new Item(new FabricItemSettings()));

    public static final Item IRON_GEAR = registerItemWithGroup("iron_gear", new Item(new FabricItemSettings()));

    public static final Item GOLD_GEAR = registerItemWithGroup("gold_gear", new Item(new FabricItemSettings()));

    public static final Item URANIUM = registerItemWithGroup("uranium", new Item(new FabricItemSettings()));

    public static final Item ATOMIC_DISASSEMBLER = registerItemWithGroup("atomic_disassembler", new Item(new FabricItemSettings()));
    public static final Item MEKANISM_FREERUNNERS = registerItemWithGroup("mekanism_freerunners", new Item(new FabricItemSettings()));
    public static final Item ENDERIO_BLOCK_REINFORCED_OBSIDIAN = registerItemWithGroup("enderio_block_reinforced_obsidian", new Item(new FabricItemSettings()));
    public static final Item BOTANIA_MANATABLET = registerItemWithGroup("botania_manatablet", new Item(new FabricItemSettings()));
    public static final Item CHISEL_CONCRETE_ORANGE1 = registerItemWithGroup("chisel_concrete_orange1", new Item(new FabricItemSettings()));
    public static final Item CHISEL_FACTORY1 = registerItemWithGroup("chisel_factory1", new Item(new FabricItemSettings()));
    public static final Item CHISEL_REDSTONE = registerItemWithGroup("chisel_redstone", new Item(new FabricItemSettings()));
    public static final Item THERMALFOUNDATION_MATERIAL = registerItemWithGroup("thermalfoundation_material", new Item(new FabricItemSettings()));
    public static final Item THERMALFOUNDATION_TOOLHAMMER_PLATINUM = registerItemWithGroup("thermalfoundation_toolhammer_platinum", new Item(new FabricItemSettings()));
    public static final Item THERMALFOUNDATION_TOOLSWORD_PLATINUM = registerItemWithGroup("thermalfoundation_toolsword_platinum", new Item(new FabricItemSettings()));
    public static final Item CONDUCT_MATTER = registerItemWithGroup("conduct_matter", new Item(new FabricItemSettings()));
    public static final Item GOLD_BAND = registerItemWithGroup("gold_band", new Item(new FabricItemSettings()));
    public static final Item REFINED_GOLD = registerItemWithGroup("refined_gold", new Item(new FabricItemSettings()));
    public static final Item APPLIEDENERGISTICS2_FACADE = registerItemWithGroup("appliedenergistics2_facade", new Item(new FabricItemSettings()));
    public static final Item ARMORPLUS_DEV_TOOL = registerItemWithGroup("armorplus_dev_tool", new Item(new FabricItemSettings()));
    public static final Item BETTERBUILDERSWANDS_WANDDIAMOND = registerItemWithGroup("betterbuilderswands_wanddiamond", new Item(new FabricItemSettings()));
    public static final Item BOTANIA_COSMETIC = registerItemWithGroup("botania_cosmetic", new Item(new FabricItemSettings()));
    public static final Item CHISEL_ENERGIZEDVOIDSTONE = registerItemWithGroup("chisel_energizedvoidstone", new Item(new FabricItemSettings()));
    public static final Item CHISEL_VALENTINES = registerItemWithGroup("chisel_valentines", new Item(new FabricItemSettings()));
    public static final Item ENDERIO_ITEM_BROKEN_SPAWNER = registerItemWithGroup("enderio_item_broken_spawner", new Item(new FabricItemSettings()));
    public static final Item ENDERIO_ITEM_TRAVEL_STAFF = registerItemWithGroup("enderio_item_travel_staff", new Item(new FabricItemSettings()));
    public static final Item EXTENDEDCRAFTING_MATERIAL = registerItemWithGroup("extendedcrafting_material", new Item(new FabricItemSettings()));
    public static final Item EXTENDEDCRAFTING_SINGULARITY = registerItemWithGroup("extendedcrafting_singularity", new Item(new FabricItemSettings()));
    public static final Item EXTENDEDCRAFTING_SINGULARITY_ULTIMATE = registerItemWithGroup("extendedcrafting_singularity_ultimate", new Item(new FabricItemSettings()));
    public static final Item EXTENDEDCRAFTING_STORAGE = registerItemWithGroup("extendedcrafting_storage", new Item(new FabricItemSettings()));
    public static final Item EXTRAUTILS2_COMPRESSEDCOBBLESTONE = registerItemWithGroup("extrautils2_compressedcobblestone", new Item(new FabricItemSettings()));
    public static final Item EXTRAUTILS2_INGREDIENTS = registerItemWithGroup("extrautils2_ingredients", new Item(new FabricItemSettings()));
    public static final Item EXTRAUTILS2_TELEPORTER = registerItemWithGroup("extrautils2_teleporter", new Item(new FabricItemSettings()));
    public static final Item EYE_REDSTONE = registerItemWithGroup("eye_redstone", new Item(new FabricItemSettings()));
    public static final Item FERTILIZER = registerItemWithGroup("fertilizer", new Item(new FabricItemSettings()));
    public static final Item FORESTRY_CATERPILLAR_GE = registerItemWithGroup("forestry_caterpillar_ge", new Item(new FabricItemSettings()));
    public static final Item FTBQUESTS_BOOK = registerItemWithGroup("ftbquests_book", new Item(new FabricItemSettings()));
    public static final Item INDUSTRIALFOREGOING_FERTILIZER = registerItemWithGroup("industrialforegoing_fertilizer", new Item(new FabricItemSettings()));
    public static final Item ITEMFILTERS_MISSING = registerItemWithGroup("itemfilters_missing", new Item(new FabricItemSettings()));
    public static final Item JAOPCA_ITEM_GEARCOAL = registerItemWithGroup("jaopca_item_gearcoal", new Item(new FabricItemSettings()));
    public static final Item JAOPCA_ITEM_GEARTHORIUM = registerItemWithGroup("jaopca_item_gearthorium", new Item(new FabricItemSettings()));
    public static final Item MEKANISM_CLUMP = registerItemWithGroup("mekanism_clump", new Item(new FabricItemSettings()));
    public static final Item MEKANISM_CRYSTAL = registerItemWithGroup("mekanism_crystal", new Item(new FabricItemSettings()));
    public static final Item NUCLEARCRAFT_UPGRADE = registerItemWithGroup("nuclearcraft_upgrade", new Item(new FabricItemSettings()));
    public static final Item OMLIB_DEBUG_TOOL = registerItemWithGroup("omlib_debug_tool", new Item(new FabricItemSettings()));
    public static final Item OMPD_HARDENED = registerItemWithGroup("ompd_hardened", new Item(new FabricItemSettings()));
    public static final Item OPENBLOCKS_ELEVATOR = registerItemWithGroup("openblocks_elevator", new Item(new FabricItemSettings()));
    public static final Item OPENBLOCKS_GRAVE = registerItemWithGroup("openblocks_grave", new Item(new FabricItemSettings()));
    public static final Item OPENBLOCKS_PENCIL_GLASSES = registerItemWithGroup("openblocks_pencil_glasses", new Item(new FabricItemSettings()));
    public static final Item OPENBLOCKS_SERIOUS_GLASSES = registerItemWithGroup("openblocks_serious_glasses", new Item(new FabricItemSettings()));
    public static final Item POWERSUITS_POWERARMORCOMPONENT = registerItemWithGroup("powersuits_powerarmorcomponent", new Item(new FabricItemSettings()));
    public static final Item QMD_SEMICONDUCTOR = registerItemWithGroup("qmd_semiconductor", new Item(new FabricItemSettings()));
    public static final Item RFTOOLS_SYRINGE = registerItemWithGroup("rftools_syringe", new Item(new FabricItemSettings()));
    public static final Item SKULL_ITEM = registerItemWithGroup("skull_item", new Item(new FabricItemSettings()));
    public static final Item TCONSTRUCT_CREATIVE_MODIFIER = registerItemWithGroup("tconstruct_creative_modifier", new Item(new FabricItemSettings()));
    public static final Item TCONSTRUCT_MATERIALS = registerItemWithGroup("tconstruct_materials", new Item(new FabricItemSettings()));
    public static final Item TCONSTRUCT_PAN_HEAD = registerItemWithGroup("tconstruct_pan_head", new Item(new FabricItemSettings()));
    public static final Item TCONSTRUCT_SMELTERY_CONTROLLER = registerItemWithGroup("tconstruct_smeltery_controller", new Item(new FabricItemSettings()));
    public static final Item TCONSTRUCT_STONE_TORCH = registerItemWithGroup("tconstruct_stone_torch", new Item(new FabricItemSettings()));
    public static final Item THERMALFOUNDATION_MATERIAL2 = registerItemWithGroup("thermalfoundation_material2", new Item(new FabricItemSettings()));
    public static final Item TRINITY_BOMB_NP237 = registerItemWithGroup("trinity_bomb_np237", new Item(new FabricItemSettings()));
    public static final Item WOOT_YAHHAMMER = registerItemWithGroup("woot_yahhammer", new Item(new FabricItemSettings()));
    public static final Item XRELIQUARY_MOB_INGREDIENT = registerItemWithGroup("xreliquary_mob_ingredient", new Item(new FabricItemSettings()));

    private static Item registerItem(String name, Item item) {
        Registry.register(Registries.ITEM, new Identifier(KubaRandomBits.MOD_ID, name), item);
        return item;
    }

    private static Item registerGroup(Item item) {
        ItemGroupEvents.modifyEntriesEvent(ModItemGroups.KUBA_RANDOM_BITS).register(entries -> entries.add(item));
        return item;
    }

    private static Item registerItemWithGroup(String name, Item item) {
        registerItem(name, item);
        registerGroup(item);
        return item;
    }

    public static void registerModItems() {
        registerGroup(DIAMOND_GEAR);
    }
}
