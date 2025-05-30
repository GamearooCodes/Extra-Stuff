package com.gamearoosdevelopment.extrastuff.event;

import java.util.HashMap;

import com.gamearoosdevelopment.extrastuff.Modextrastuff;
import com.gamearoosdevelopment.extrastuff.network.PacketHandler;
import com.gamearoosdevelopment.extrastuff.network.PacketSignPackCheck;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerLoggedInEvent;

@EventBusSubscriber
public class JoinEventHandler {
	@SubscribeEvent
	public static void join(PlayerLoggedInEvent e)
	{
		PacketSignPackCheck packCheck = new PacketSignPackCheck();
		packCheck.signPacks = new HashMap<>(Modextrastuff.instance.signRepo.getPacksByID());
		PacketHandler.INSTANCE.sendTo(packCheck, (EntityPlayerMP)e.player);
	}
}
