package com.gamearoosdevelopment.extrastuff.blocks;

import com.gamearoosdevelopment.extrastuff.Modextrastuff;
import com.gamearoosdevelopment.extrastuff.gui.GuiProxy;
import com.gamearoosdevelopment.extrastuff.signs.Sign;
import com.gamearoosdevelopment.extrastuff.tileentity.SignTileEntity;
import com.gamearoosdevelopment.extrastuff.tileentity.render.SignRenderer;
import com.gamearoosdevelopment.extrastuff.util.CustomAngleCalculator;

import net.minecraft.block.Block;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockSign extends Block implements ITileEntityProvider {

    public static final PropertyInteger ROTATION = PropertyInteger.create("rotation", 0, 15);
    public static final PropertyBool ISHALFHEIGHT = PropertyBool.create("ishalfheight");

    public BlockSign() {
        super(Material.IRON);
        setRegistryName("sign");
        setUnlocalizedName(Modextrastuff.MODID + ".sign");
        setHardness(2f);
        setCreativeTab(Modextrastuff.CREATIVE_TAB);
        setDefaultState(this.blockState.getBaseState()
                .withProperty(ROTATION, 0)
                .withProperty(ISHALFHEIGHT, false));
        setHarvestLevel("pickaxe", 1); // Safe now
    }

    @SideOnly(Side.CLIENT)
    public void initModel() {
        ModelLoader.setCustomModelResourceLocation(Item.getItemFromBlock(this), 0,
                new ModelResourceLocation(getRegistryName(), "inventory"));
        ClientRegistry.bindTileEntitySpecialRenderer(SignTileEntity.class, new SignRenderer());
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, ROTATION, ISHALFHEIGHT);
    }

    @Override
    public TileEntity createNewTileEntity(World worldIn, int meta) {
        return new SignTileEntity();
    }

    @Override
    public boolean isOpaqueCube(IBlockState state) {
        return false;
    }

    @Override
    public boolean isNormalCube(IBlockState state) {
        return false;
    }

    @Override
    public boolean causesSuffocation(IBlockState state) {
        return false;
    }

    @Override
    public BlockRenderLayer getBlockLayer() {
        return BlockRenderLayer.CUTOUT;
    }

    @Override
    public IBlockState getActualState(IBlockState state, IBlockAccess worldIn, BlockPos pos) {
        boolean isHalfHeight = false;
        TileEntity te = worldIn.getTileEntity(pos);
        if (te instanceof SignTileEntity) {
            SignTileEntity signTE = (SignTileEntity) te;
            if (signTE.getSign() != null) {
                isHalfHeight = signTE.getSign().getHalfHeight();
            }
        }
        return state.withProperty(ISHALFHEIGHT, isHalfHeight);
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return getDefaultState().withProperty(ROTATION, CustomAngleCalculator.metaToRotation(meta));
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return CustomAngleCalculator.rotationToMeta(state.getValue(ROTATION));
    }

    @Override
    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY,
                                            float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        return getDefaultState().withProperty(ROTATION, CustomAngleCalculator.getRotationForYaw(placer.rotationYaw));
    }

    @Override
    public void onBlockPlacedBy(World worldIn, BlockPos pos, IBlockState state, EntityLivingBase placer,
                                ItemStack stack) {
        super.onBlockPlacedBy(worldIn, pos, state, placer, stack);
        SignTileEntity signTE = (SignTileEntity) worldIn.getTileEntity(pos);
        if (signTE.getID() == null && signTE.getVariantLegacy() == -1 && signTE.getTypeLegacy() == -1) {
            signTE.setID(Sign.DEFAULT_BLANK_SIGN);
        }
    }

    @Override
    public boolean onBlockActivated(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn,
                                    EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        if (worldIn.isRemote) {
            playerIn.openGui(Modextrastuff.instance, GuiProxy.GUI_IDs.SIGN,
                    worldIn, pos.getX(), pos.getY(), pos.getZ());
        }
        return true;
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess source, BlockPos pos) {
        double poleHeight = 1;
        TileEntity worldTE = source.getTileEntity(pos);

        if (worldTE instanceof SignTileEntity) {
            SignTileEntity te = (SignTileEntity) worldTE;
            if (te.getSign() != null && te.getSign().getHalfHeight()) {
                poleHeight = 0.5;
            }
        }

        int rotation = state.getValue(ROTATION);
        switch (rotation) {
            case 0:
            case 8:
                return new AxisAlignedBB(0, 0, 0.43125, 1, poleHeight, 0.5625);
            case 4:
            case 12:
                return new AxisAlignedBB(0.4375, 0, 0, 0.56875, poleHeight, 1);
            case 1:
            case 15:
            case 7:
            case 9:
            case 3:
            case 5:
            case 11:
            case 13:
                return new AxisAlignedBB(0.375, 0, 0.375, 0.75, poleHeight, 0.75);
            case 2:
            case 6:
            case 10:
            case 14:
                return new AxisAlignedBB(0.2, 0, 0.2, 0.8, poleHeight, 0.8);
        }

        return FULL_BLOCK_AABB;
    }
}
