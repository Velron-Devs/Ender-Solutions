package velrondevs.endersolutions.lib.model.pipeline.transformers;

import velrondevs.endersolutions.lib.model.Quad.Vertex;
import velrondevs.endersolutions.lib.model.pipeline.IPipelineElementFactory;
import velrondevs.endersolutions.lib.model.pipeline.QuadTransformer;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.AxisDirection;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.AABB;

import static net.minecraft.core.Direction.AxisDirection.NEGATIVE;
import static net.minecraft.core.Direction.AxisDirection.POSITIVE;

public class QuadCornerKicker extends QuadTransformer {

    public static final IPipelineElementFactory<QuadCornerKicker> FACTORY = QuadCornerKicker::new;

    public static int[][] horizonals = new int[][] {
            { 2, 3, 4, 5 },
            { 2, 3, 4, 5 },

            { 0, 1, 4, 5 },
            { 0, 1, 4, 5 },

            { 0, 1, 2, 3 },
            { 0, 1, 2, 3 }
    };

    private int mySide;
    private int facadeMask;
    private AABB box;
    private double thickness;

    QuadCornerKicker() {
        super();
    }

    public void setSide(int side) {
        mySide = side;
    }

    public void setFacadeMask(int mask) {
        facadeMask = mask;
    }

    public void setBox(AABB box) {
        this.box = box;
    }

    public void setThickness(double thickness) {
        this.thickness = thickness;
    }

    @Override
    public boolean transform() {
        assert quad.orientation != null;
        int side = quad.orientation.ordinal();
        if (side != mySide && side != (mySide ^ 1)) {
            for (int hoz : horizonals[mySide]) {
                if (side != hoz && side != (hoz ^ 1)) {
                    if ((facadeMask & (1 << hoz)) != 0) {
                        Corner corner = Corner.fromSides(mySide ^ 1, side, hoz);
                        for (Vertex vertex : quad.vertices) {
                            float x = vertex.vec()[0];
                            float y = vertex.vec()[1];
                            float z = vertex.vec()[2];
                            if (epsComp(x, corner.pX(box)) && epsComp(y, corner.pY(box)) && epsComp(z, corner.pZ(box))) {
                                Vec3i vec = Direction.BY_3D_DATA[hoz].getNormal();
                                x -= vec.getX() * thickness;
                                y -= vec.getY() * thickness;
                                z -= vec.getZ() * thickness;
                                vertex.vec()[0] = x;
                                vertex.vec()[1] = y;
                                vertex.vec()[2] = z;
                            }
                        }
                    }
                }
            }
        }

        return true;
    }

    public enum Corner {

        MIN_X_MIN_Y_MIN_Z(NEGATIVE, NEGATIVE, NEGATIVE),
        MIN_X_MIN_Y_MAX_Z(NEGATIVE, NEGATIVE, POSITIVE),
        MIN_X_MAX_Y_MIN_Z(NEGATIVE, POSITIVE, NEGATIVE),
        MIN_X_MAX_Y_MAX_Z(NEGATIVE, POSITIVE, POSITIVE),

        MAX_X_MIN_Y_MIN_Z(POSITIVE, NEGATIVE, NEGATIVE),
        MAX_X_MIN_Y_MAX_Z(POSITIVE, NEGATIVE, POSITIVE),
        MAX_X_MAX_Y_MIN_Z(POSITIVE, POSITIVE, NEGATIVE),
        MAX_X_MAX_Y_MAX_Z(POSITIVE, POSITIVE, POSITIVE);

        private final AxisDirection xAxis;
        private final AxisDirection yAxis;
        private final AxisDirection zAxis;

        private static final int[] sideMask = { 0, 2, 0, 1, 0, 4 };

        Corner(AxisDirection xAxis, AxisDirection yAxis, AxisDirection zAxis) {
            this.xAxis = xAxis;
            this.yAxis = yAxis;
            this.zAxis = zAxis;
        }

        public static Corner fromSides(int sideA, int sideB, int sideC) {
            return values()[sideMask[sideA] | sideMask[sideB] | sideMask[sideC]];
        }

        public float pX(AABB box) {
            return (float) (xAxis == NEGATIVE ? box.minX : box.maxX);
        }

        public float pY(AABB box) {
            return (float) (yAxis == NEGATIVE ? box.minY : box.maxY);
        }

        public float pZ(AABB box) {
            return (float) (zAxis == NEGATIVE ? box.minZ : box.maxZ);
        }
    }
}
