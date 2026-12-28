package appeng.block.occult;

import appeng.blockentity.occult.EtherealCableBlockEntity;

import com.klikli_dev.occultism.common.item.armor.OtherworldGogglesItem;
import com.klikli_dev.occultism.registry.OccultismEffects;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.AxisDirection;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class EtherealCableBlock extends BaseEntityBlock {
   public static final MapCodec<EtherealCableBlock> CODEC = RecordCodecBuilder.mapCodec(
      instance -> instance.group(propertiesCodec(), Codec.BOOL.optionalFieldOf("dense", false).forGetter(EtherealCableBlock::dense))
         .apply(instance, EtherealCableBlock::new)
   );
   private final boolean dense;
   private static final Map<Integer, VoxelShape> SHAPES = new ConcurrentHashMap<>();

   public EtherealCableBlock(Properties properties, boolean dense) {
      super(properties);
      this.dense = dense;
   }

   public boolean dense() {
      return this.dense;
   }

   protected MapCodec<? extends BaseEntityBlock> codec() {
      return CODEC;
   }

   @Nullable
   public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
      return new EtherealCableBlockEntity(pos, state);
   }

   protected RenderShape getRenderShape(BlockState state) {
      return RenderShape.INVISIBLE;
   }

   protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
      return Shapes.empty();
   }

   protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
      if (context instanceof EntityCollisionContext entityContext && hasThirdEye(entityContext.getEntity())) {
         int[] masks = EtherealCableBlockEntity.neighborMasks(level, pos);
         int cables = masks[0];
         int devices = masks[1];
         return shapeFor(this.dense, cables, devices);
      } else {
         return Shapes.empty();
      }
   }

   private static VoxelShape shapeFor(boolean dense, int cables, int devices) {
      int key = (dense ? 4096 : 0) | cables << 6 | devices;
      return SHAPES.computeIfAbsent(key, k -> {
         double coreLo = dense ? 4.0 : 5.0;
         double coreHi = 16.0 - coreLo;
         double deviceLo = dense ? 5.0 : 6.0;
         VoxelShape shape = box(coreLo, coreLo, coreLo, coreHi, coreHi, coreHi);

         for (Direction side : Direction.values()) {
            int bit = 1 << side.ordinal();
            if ((cables & bit) != 0) {
               shape = Shapes.or(shape, arm(side, coreLo, coreLo));
            } else if ((devices & bit) != 0) {
               shape = Shapes.or(shape, arm(side, deviceLo, coreLo));
            }
         }

         return shape.optimize();
      });
   }

   private static VoxelShape arm(Direction side, double lo, double coreLo) {
      double hi = 16.0 - lo;
      double near = side.getAxisDirection() == AxisDirection.POSITIVE ? 16.0 - coreLo : 0.0;
      double far = side.getAxisDirection() == AxisDirection.POSITIVE ? 16.0 : coreLo;

      return switch (side.getAxis()) {
         case X -> box(near, lo, lo, far, hi, hi);
         case Y -> box(lo, near, lo, hi, far, hi);
         case Z -> box(lo, lo, near, hi, hi, far);
         default -> throw new MatchException(null, null);
      };
   }

   protected VoxelShape getOcclusionShape(BlockState state, BlockGetter level, BlockPos pos) {
      return Shapes.empty();
   }

   protected boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) {
      return true;
   }

   protected float getShadeBrightness(BlockState state, BlockGetter level, BlockPos pos) {
      return 1.0F;
   }

   public static boolean hasThirdEye(@Nullable Entity entity) {
      return !(entity instanceof LivingEntity living)
         ? false
         : living.hasEffect(OccultismEffects.THIRD_EYE) || living.getItemBySlot(EquipmentSlot.HEAD).getItem() instanceof OtherworldGogglesItem;
   }
}
