package com.gamearoosdevelopment.extrastuff;

import com.gamearoosdevelopment.extrastuff.blocks.*;

import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.common.registry.GameRegistry.ObjectHolder;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@ObjectHolder("extrastuff")
public class ModBlocks {
	
	
	@ObjectHolder("sign")

	public static BlockSign sign;
	


	
	
	
	

	@SideOnly(Side.CLIENT)
	public static void initModels(ModelRegistryEvent e)
	{
		
		
		
		
		if(Modextrastuff.TC_INSTALLED) {
		sign.initModel();
		}
		
		
	}
}
