package ru.banya;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class Banya implements ModInitializer {
    public static final String MODID = "banya";

    // Кожаная броня со своими текстурами: banya_hat_layer_1.png и banya_hat_layer_1_overlay.png
    public static final Holder<ArmorMaterial> HAT_MATERIAL = Registry.registerForHolder(
            BuiltInRegistries.ARMOR_MATERIAL, id("banya_hat"),
            new ArmorMaterial(
                    Map.of(ArmorItem.Type.HELMET, 1),
                    15,
                    SoundEvents.ARMOR_EQUIP_LEATHER,
                    () -> Ingredient.of(Items.LEATHER),
                    List.of(new ArmorMaterial.Layer(id("banya_hat"), "", true),
                            new ArmorMaterial.Layer(id("banya_hat"), "_overlay", false)),
                    0.0F,
                    0.0F));

    public static final Block STOVE = Registry.register(BuiltInRegistries.BLOCK, id("banya_stove"),
            new StoveBlock(BlockBehaviour.Properties.of()
                    .strength(3.5F)
                    .sound(SoundType.STONE)
                    .lightLevel(state -> state.getValue(StoveBlock.LIT) ? 13 : 0)));

    public static final BlockEntityType<StoveBlockEntity> STOVE_ENTITY = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE, id("banya_stove"),
            BlockEntityType.Builder.of(StoveBlockEntity::new, STOVE).build(null));

    public static final Item BANYA = item("banya", new BanyaItem(new Item.Properties().stacksTo(1)));
    public static final Item STOVE_ITEM = item("banya_stove", new BlockItem(STOVE, new Item.Properties()));
    public static final Item VENIK = item("venik", new VenikItem(new Item.Properties().stacksTo(1)));
    public static final Item HAT = item("banya_hat",
            new ArmorItem(HAT_MATERIAL, ArmorItem.Type.HELMET, new Item.Properties()
                    .durability(ArmorItem.Type.HELMET.getDurability(5))
                    .component(DataComponents.DYED_COLOR, new DyedItemColor(0xFFFFFF, true))));

    public static final CreativeModeTab TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, id("banya"),
            FabricItemGroup.builder()
                    .title(Component.translatable("itemGroup.banya"))
                    .icon(() -> BANYA.getDefaultInstance())
                    .displayItems((params, output) -> {
                        output.accept(BANYA);
                        output.accept(STOVE_ITEM);
                        output.accept(VENIK);
                        output.accept(HAT.getDefaultInstance());
                    })
                    .build());

    @Override
    public void onInitialize() {
        Network.register();
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) ->
                handler.player.awardRecipesByKey(startingRecipes()));
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }

    private static Item item(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, id(name), item);
    }

    // Баня, веник и шапка всех цветов сразу видны в книге рецептов
    private static List<ResourceLocation> startingRecipes() {
        List<ResourceLocation> recipes = new ArrayList<>(List.of(id("banya"), id("venik")));
        for (DyeColor color : DyeColor.values()) {
            recipes.add(id("banya_hat_" + color.getName()));
        }
        return recipes;
    }
}
