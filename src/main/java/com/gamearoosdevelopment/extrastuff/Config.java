package com.gamearoosdevelopment.extrastuff;

import org.apache.logging.log4j.Level;

import com.gamearoosdevelopment.extrastuff.proxy.CommonProxy;


import net.minecraftforge.common.config.Configuration;


public class Config {
	
	
	private static final String CATEGORY_GENERAL = "general";
	
	
	
	public static void readConfig()
	{
		Configuration cfg = CommonProxy.config;
		try
		{
			cfg.load();
			initGeneralConfig(cfg);
		}
		catch(Exception e)
		{
			Modextrastuff.logger.log(Level.ERROR, "Problem loading config file!", e);
		}
		finally
		{
			if (cfg.hasChanged())
			{
				cfg.save();
			}
		}
	}
	
	private static void initGeneralConfig(Configuration cfg)
	{
		cfg.addCustomCategoryComment(CATEGORY_GENERAL, "General configuration");
		
		
	}
	
	
	
	
	
	
}


