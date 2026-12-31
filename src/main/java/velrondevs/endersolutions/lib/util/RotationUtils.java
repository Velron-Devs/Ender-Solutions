package velrondevs.endersolutions.lib.util;

import velrondevs.endersolutions.lib.math.MathHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.LivingEntity;

public class RotationUtils {

    public static Direction getPlacedRotationHorizontal(LivingEntity entity) {
        int facing = MathHelper.floor((entity.getYRot() * 4F) / 360F + 0.5D) & 3;
        return entityRotationToSide(facing).getOpposite();
    }

    public static Direction getPlacedRotation(BlockPos pos, LivingEntity entity) {
        int entityRotation = (int) Math.floor(entity.getYRot() * 4.0F / 360.0F + 0.5D) & 3;
        if (Math.abs(entity.getX() - pos.getX()) < 2.0D && Math.abs(entity.getZ() - pos.getZ()) < 2.0D) {

            double eyeDistance = entity.getY() + 1.82D - pos.getY();

            if (eyeDistance > 2.0D) {
                return Direction.DOWN;
            }

            if (eyeDistance < 0.0D) {
                return Direction.UP;
            }
        }

        return entityRotationToSide(entityRotation);
    }

    public static Direction getPlacedRotation(BlockPos pos, LivingEntity entity, boolean onlyHorizon) {
        if (onlyHorizon) {
            return getPlacedRotationHorizontal(entity);
        }
        return getPlacedRotation(pos, entity);
    }

    public static Direction rotateCounterClockwise(Direction facing) {
        return switch (facing) {
            case NORTH -> Direction.WEST;
            case EAST -> Direction.NORTH;
            case SOUTH -> Direction.EAST;
            case WEST -> Direction.SOUTH;
            default -> throw new IllegalStateException("Unable to get CCW facing of " + facing);
        };
    }

    public static Direction rotateClockwise(Direction facing) {
        return switch (facing) {
            case NORTH -> Direction.EAST;
            case EAST -> Direction.SOUTH;
            case SOUTH -> Direction.WEST;
            case WEST -> Direction.NORTH;
            default -> throw new IllegalStateException("Unable to get CW facing of " + facing);
        };
    }

    public static Direction rotateForward(Direction facing) {
        return switch (facing) {
            case NORTH -> Direction.DOWN;
            case DOWN -> Direction.UP;
            case UP -> Direction.WEST;
            case WEST -> Direction.EAST;
            case EAST -> Direction.SOUTH;
            case SOUTH -> Direction.NORTH;
        };
    }

    public static Direction rotateBackwards(Direction facing) {
        return switch (facing) {
            case NORTH -> Direction.SOUTH;
            case SOUTH -> Direction.EAST;
            case EAST -> Direction.WEST;
            case WEST -> Direction.UP;
            case UP -> Direction.DOWN;
            case DOWN -> Direction.NORTH;
        };
    }

    public static Direction entityRotationToSide(int rotation) {
        return switch (rotation) {
            case 0 -> Direction.SOUTH;
            case 1 -> Direction.WEST;
            case 2 -> Direction.NORTH;
            default -> Direction.EAST;
        };
    }

}
