package com.gamearoosdevelopment.extrastuff.proxy;

import java.io.File;
import java.nio.channels.CompletionHandler;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

import com.gamearoosdevelopment.extrastuff.Config;
import com.gamearoosdevelopment.extrastuff.ModBlocks;
import com.gamearoosdevelopment.extrastuff.ModSounds;
import com.gamearoosdevelopment.extrastuff.Modextrastuff;
import com.gamearoosdevelopment.extrastuff.blocks.BlockSign;
import com.gamearoosdevelopment.extrastuff.gui.GuiProxy;

import com.gamearoosdevelopment.extrastuff.network.PacketHandler;
import com.gamearoosdevelopment.extrastuff.signs.SignRepository;

import com.gamearoosdevelopment.extrastuff.tileentity.SignTileEntity;





import net.minecraft.block.Block;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.ProgressManager;
import net.minecraftforge.fml.common.ProgressManager.ProgressBar;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;


@EventBusSubscriber
public class CommonProxy {
	public static Configuration config;
	@SubscribeEvent
	public static void registerBlocks(RegistryEvent.Register<Block> e)
	{
	
			
		
		e.getRegistry().register(new BlockSign());
		
		

		
		
		GameRegistry.registerTileEntity(SignTileEntity.class, Modextrastuff.MODID + "_sign");
		
	
	}

	@SubscribeEvent
	public static void registerItems(RegistryEvent.Register<Item> e)
	{
	
		

		
	
		e.getRegistry().register(new ItemBlock(ModBlocks.sign).setRegistryName(ModBlocks.sign.getRegistryName()));
		

	}

	@SubscribeEvent
	public static void registerSounds(RegistryEvent.Register<SoundEvent> e)
	{
	
	}

	public void preInit(FMLPreInitializationEvent e)
	{
		File directory = e.getModConfigurationDirectory();
		config = new Configuration(new File(directory.getPath(), "extrastuff.cfg"));
		 Config.readConfig();
		 
		

		ModSounds.initSounds();
		PacketHandler.registerMessages("extrastuff");
	}

	public void init(FMLInitializationEvent e)
	{
		NetworkRegistry.INSTANCE.registerGuiHandler(Modextrastuff.instance, new GuiProxy());

		Consumer<String> signRepoSplashUpdate;
		IntConsumer signRepoSplashStepsUpdate;

		if (FMLCommonHandler.instance().getSide() == Side.CLIENT)
		{
			signRepoSplashUpdate = getClientSplashUpdate();
			signRepoSplashStepsUpdate = getClientStepsUpdate();
		}
		else
		{
			signRepoSplashUpdate = getServerSplashUpdate();
			signRepoSplashStepsUpdate = getServerStepsUpdate();
		}

		Modextrastuff.instance.signRepo = new SignRepository();
		Modextrastuff.instance.signRepo.init(signRepoSplashUpdate, signRepoSplashStepsUpdate);

		if (FMLCommonHandler.instance().getSide() == Side.CLIENT)
		{
			endSignInit();
		}

		if (Modextrastuff.OC_INSTALLED)
		{
			
		}
	}

	@SideOnly(Side.CLIENT)
	ProgressBar signLoadProgress;

	@SideOnly(Side.CLIENT)
	private Consumer<String> getClientSplashUpdate()
	{
		return splash ->
		{
			if (signLoadProgress == null)
			{
				return;
			}

			if (signLoadProgress.getStep() >= signLoadProgress.getSteps())
			{
				return;
			}

			signLoadProgress.step(splash);
		};
	}

	@SideOnly(Side.SERVER)
	private Consumer<String> getServerSplashUpdate()
	{
		return splash ->
		{
			Modextrastuff.logger.info(splash);
		};
	}

	@SideOnly(Side.CLIENT)
	private IntConsumer getClientStepsUpdate()
	{
		return steps ->
		{
			if (signLoadProgress != null)
			{
				while(signLoadProgress.getStep() < signLoadProgress.getSteps()) // Finish out progress bar
				{
					signLoadProgress.step("");
				}
				
				ProgressManager.pop(signLoadProgress);
			}

			signLoadProgress = ProgressManager.push("Loading Signs", steps);
		};
	}

	@SideOnly(Side.SERVER)
	private IntConsumer getServerStepsUpdate()
	{
		return steps -> {};
	}

	@SideOnly(Side.CLIENT)
	private void endSignInit()
	{
		if (signLoadProgress != null)
		{
			ProgressManager.pop(signLoadProgress);
		}
	}


	public void postInit(FMLPostInitializationEvent e)
	{

	}
}
