package com.gamearoosdevelopment.extrastuff;

import org.apache.logging.log4j.Logger;

import com.gamearoosdevelopment.extrastuff.proxy.CommonProxy;
import com.gamearoosdevelopment.extrastuff.signs.SignRepository;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod(modid = "extrastuff", version = Modextrastuff.VERSION, name = "Extra Stuff", useMetadata = true)
public class Modextrastuff {
	public static final String MODID = "extrastuff";
	public static final String VERSION = "1.0.0";
	public static final String MODNAME = "Extra Stuff";
	public static boolean IR_INSTALLED = false;
	public static boolean OC_INSTALLED = false;
	public static boolean TC_INSTALLED = false;
	public static CreativeTabs CREATIVE_TAB = new CreativeTabs("Extra Stuff") {

		@Override
		public ItemStack getTabIconItem() {
			// TODO Auto-generated method stub
			return new ItemStack(ModBlocks.sign);
		}
	};
	public static final double MAX_RENDER_DISTANCE = 262144; // Optifine's max render distance is 32 chunks.  (32 x 16) ^ 2 = 262144

	@SidedProxy(clientSide = "com.gamearoosdevelopment.extrastuff.proxy.ClientProxy", serverSide = "com.gamearoosdevelopment.extrastuff.proxy.ServerProxy")
	public static CommonProxy proxy;

	@Mod.Instance
	public static Modextrastuff instance;

	public static Logger logger;
	
	public SignRepository signRepo;

	@Mod.EventHandler
	public void preInit(FMLPreInitializationEvent e)
	{
		
		TC_INSTALLED = Loader.isModLoaded("trafficcontrol");
		if(!TC_INSTALLED) {
			TC_INSTALLED = Loader.isModLoaded("realistictrafficcontrol");
			
		}
		logger = e.getModLog();
		proxy.preInit(e);
	}

	@Mod.EventHandler
	public void init(FMLInitializationEvent e)
	{
		proxy.init(e);
	}

	@Mod.EventHandler
	public void postInit(FMLPostInitializationEvent e)
	{
		proxy.postInit(e);

		IR_INSTALLED = false;
	}
	
	
	
}
