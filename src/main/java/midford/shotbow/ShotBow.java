package midford.shotbow;

import midford.shotbow.entity.ModEntities;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.block.Block;
import net.minecraft.core.block.Blocks;
import net.minecraft.core.item.Item;
import net.minecraft.core.item.ItemStack;
import net.minecraft.core.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import midford.shotbow.item.ModItems;
import turniplabs.halplibe.HalpLibe;
import turniplabs.halplibe.event.defs.CommonEvents;
import turniplabs.halplibe.helper.RecipeBuilder;
import turniplabs.halplibe.util.ConfigHandler;
import turniplabs.halplibe.util.dependency.Key;

import java.util.Properties;


public class ShotBow implements ModInitializer {
    public static final String MOD_ID = HalpLibe.registerMod("shotbow",true);
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static int blockId;
	public static int itemId;
	static {
		Properties prop = new Properties();
		prop.setProperty("starting_block_id","8300");
		prop.setProperty("starting_item_id","25700");
		ConfigHandler config = new ConfigHandler(MOD_ID,prop);

		blockId = config.getInt("starting_block_id");
		itemId = config.getInt("starting_item_id");

		config.updateConfig();
	}
    @Override
    public void onInitialize() {
        LOGGER.info("ShotBow initialized.");
		CommonEvents.AFTER_ITEM_INIT.listen(Key.of(MOD_ID),ModItems::init);
		CommonEvents.RECIPES_NAMESPACE_INIT.listen(Key.of(MOD_ID),this::initNamespaces);
		CommonEvents.RECIPES_READY.listen(Key.of(MOD_ID),this::onRecipesReady);
		ModEntities.init();

    }


	public void beforeGameStart() {

	}


	public void afterGameStart() {

	}


	public void onRecipesReady() {
		RecipeBuilder.Shaped(MOD_ID, "SDS", "SBS", "NCN")
			.addInput('S', Blocks.BLOCK_STEEL)
			.addInput('D', Items.DIAMOND)
			.addInput('B', Items.TOOL_BOW)
			.addInput('C', Items.HANDCANNON_UNLOADED)
			.addInput('N', Items.NETHERCOAL)
			.create("shotbow", new ItemStack(ModItems.ShotBow, 1));

		RecipeBuilder.Shaped(MOD_ID, "ASA", "AAA", "RXR")
			.addInput('S', Items.INGOT_STEEL)
			.addInput('A', Items.AMMO_ARROW)
			.addInput('X', Items.AMMO_CHARGE_EXPLOSIVE)
			.addInput('R', Items.DYE, 1)
			.create("steelarrow", new ItemStack(ModItems.SteelArrow, 1));
	}


	public void initNamespaces() {
		RecipeBuilder.initNameSpace("shotbow");
	}
}
