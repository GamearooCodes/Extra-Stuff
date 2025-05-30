package com.gamearoosdevelopment.extrastuff.tileentity;

import com.gamearoosdevelopment.extrastuff.network.PacketHandler;
import com.gamearoosdevelopment.extrastuff.network.PacketSyncableTileEntity;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public abstract class SyncableTileEntity extends TileEntity {
	public abstract NBTTagCompound getClientToServerUpdateTag();
	public abstract void handleClientToServerUpdateTag(NBTTagCompound compound);
	public void performClientToServerSync()
	{
		PacketSyncableTileEntity syncPacket = new PacketSyncableTileEntity();
		syncPacket.tileEntityPos = getPos();
		syncPacket.data = getClientToServerUpdateTag();
		
		PacketHandler.INSTANCE.sendToServer(syncPacket);
	}
}
