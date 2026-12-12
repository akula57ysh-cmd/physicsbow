package dev.virion.physicsbow.mixin;

import net.minecraft.block.Blocks;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.vehicle.TntMinecartEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PersistentProjectileEntity.class)
public class PersistentProjectileEntityMixin {

    @Inject(method = "onBlockHit", at = @At("TAIL"))
    private void physicsbow$onBlockHit(BlockHitResult hit, CallbackInfo ci) {
        PersistentProjectileEntity self = (PersistentProjectileEntity) (Object) this;
        World world = self.getWorld();
        if (world.isClient()) return;
        if (!(self instanceof ArrowEntity)) return;
        if (!(self.getOwner() instanceof ServerPlayerEntity player)) return;
        if (hit.getSide() != Direction.UP) return;

        BlockPos placePos = hit.getBlockPos().up();
        if (!world.getBlockState(placePos).isAir()) return;
        if (!world.getBlockState(placePos.down()).isSolidBlock(world, placePos.down())) return;

        world.setBlockState(placePos, Blocks.RAIL.getDefaultState());

        TntMinecartEntity minecart = new TntMinecartEntity(
                world,
                placePos.getX() + 0.5,
                placePos.getY(),
                placePos.getZ() + 0.5
        );
        world.spawnEntity(minecart);

        player.giveItemStack(new ItemStack(Items.TNT_MINECART));
    }
  }
