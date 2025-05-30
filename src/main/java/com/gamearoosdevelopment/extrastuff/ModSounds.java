package com.gamearoosdevelopment.extrastuff;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.common.registry.GameRegistry.ObjectHolder;

public class ModSounds {
	public static SoundEvent gateEvent;
	public static SoundEvent safetranType3Event;
	public static SoundEvent safetranMechanicalEvent;
	public static SoundEvent wchEvent;
	public static SoundEvent pedButton;
	
	public static void initSounds()
	{
		gateEvent = new SoundEvent(new ResourceLocation(Modextrastuff.MODID + ":gate")).setRegistryName("extrastuff:gate");
		safetranType3Event = new SoundEvent(new ResourceLocation(Modextrastuff.MODID + ":safetran_type_3")).setRegistryName("extrastuff:safetran_type_3");
		safetranMechanicalEvent = new SoundEvent(new ResourceLocation(Modextrastuff.MODID + ":safetran_mechanical")).setRegistryName("extrastuff:safetran_mechanical");
		wchEvent = new SoundEvent(new ResourceLocation(Modextrastuff.MODID + ":wch")).setRegistryName("extrastuff:wch");
		pedButton = new SoundEvent(new ResourceLocation(Modextrastuff.MODID + ":ped_button")).setRegistryName("extrastuff:ped_button");
	}
}
