package velrondevs.endersolutions.client.render.tile;

import velrondevs.endersolutions.api.Frequency;
import velrondevs.endersolutions.block.BlockEnderChest;
import velrondevs.endersolutions.client.model.ButtonModelLibrary;
import velrondevs.endersolutions.client.render.RenderCustomEndPortal;
import velrondevs.endersolutions.tile.TileEnderChest;
import velrondevs.endersolutions.lib.colour.EnumColour;
import velrondevs.endersolutions.lib.math.MathHelper;
import velrondevs.endersolutions.lib.render.ESModelLibrary;
import velrondevs.endersolutions.lib.render.ESRenderState;
import velrondevs.endersolutions.lib.render.RenderUtils;
import velrondevs.endersolutions.lib.util.ClientUtils;
import velrondevs.endersolutions.lib.vec.Matrix4;
import velrondevs.endersolutions.lib.vec.Rotation;
import velrondevs.endersolutions.lib.vec.Vector3;
import velrondevs.endersolutions.lib.vec.uv.UVTranslation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.joml.Quaternionf;

import static velrondevs.endersolutions.EnderSolutions.MOD_ID;

public class RenderTileEnderChest implements BlockEntityRenderer<TileEnderChest> {

    private static final RenderType chestType = RenderType.entityCutout(ResourceLocation.fromNamespaceAndPath(MOD_ID, "textures/enderchest.png"));
    private static final RenderType buttonType = RenderType.entitySolid(ResourceLocation.fromNamespaceAndPath(MOD_ID, "textures/buttons.png"));
    private static final RenderType pearlType = ESModelLibrary.getIcos4RenderType(ResourceLocation.fromNamespaceAndPath(MOD_ID, "textures/hedronmap.png"));
    private static final RenderCustomEndPortal renderEndPortal = new RenderCustomEndPortal(0.626, 0.188, 0.812, 0.188, 0.812);

    private final ModelPart bottom;
    private final ModelPart lid;
    private final ModelPart lock;
    private final ModelPart diamondLock;

    public RenderTileEnderChest(BlockEntityRendererProvider.Context context) {
        ModelPart chestRoot = createChestLayer().bakeRoot();
        bottom = chestRoot.getChild("bottom");
        lid = chestRoot.getChild("lid");
        lock = chestRoot.getChild("lock");
        diamondLock = chestRoot.getChild("diamond_lock");
    }

    public static LayerDefinition createChestLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("bottom", CubeListBuilder.create().texOffs(0, 19).addBox(0.0F, 0.0F, 0.0F, 14, 10, 14), PartPose.offset(1.0F, 6F, 1.0F));
        root.addOrReplaceChild("lid", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, -5F, -14F, 14, 5, 14), PartPose.offset(1.0F, 7F, 15F));
        root.addOrReplaceChild("lock", CubeListBuilder.create().texOffs(0, 0).addBox(-1F, -2F, -15F, 2, 4, 1), PartPose.offset(8F, 7F, 15F));
        root.addOrReplaceChild("diamond_lock", CubeListBuilder.create().texOffs(0, 5).addBox(-1F, -2F, -15F, 2, 4, 1), PartPose.offset(8F, 7F, 15F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void render(TileEnderChest enderChest, float partialTicks, PoseStack mStack, MultiBufferSource getter, int packedLight, int packedOverlay) {
        ESRenderState ccrs = ESRenderState.instance();
        ccrs.brightness = packedLight;
        ccrs.overlay = packedOverlay;
        renderChest(ccrs, mStack, getter, enderChest.rotation, enderChest.getFrequency(), (float) enderChest.getRadianLidAngle(partialTicks), RenderUtils.getTimeOffset(enderChest.getBlockPos()));
    }

    public void renderChest(ESRenderState ccrs, PoseStack pose, MultiBufferSource source, int rotation, Frequency freq, float lidAngle, int pearlOffset) {
        Matrix4 mat = new Matrix4(pose);
        if (lidAngle != 0) {
            renderEndPortal.render(mat, source);
        }
        ccrs.reset();

        pose.pushPose();
        pose.translate(0, 1.0, 1.0);
        pose.scale(1.0F, -1.0F, -1.0F);
        pose.translate(0.5, 0.5, 0.5);
        pose.mulPose(new Quaternionf().rotateXYZ(0, (float) (rotation * 90F * MathHelper.torad), 0));
        pose.translate(-0.5, -0.5, -0.5);
        VertexConsumer chestCons = source.getBuffer(chestType);
        lid.xRot = lidAngle;
        lock.xRot = lidAngle;
        diamondLock.xRot = lidAngle;
        lid.render(pose, chestCons, ccrs.brightness, ccrs.overlay);
        bottom.render(pose, chestCons, ccrs.brightness, ccrs.overlay);
        if (freq.hasOwner()) {
            diamondLock.render(pose, chestCons, ccrs.brightness, ccrs.overlay);
        } else {
            lock.render(pose, chestCons, ccrs.brightness, ccrs.overlay);
        }
        pose.popPose();

        mat.translate(0.5, 0, 0.5);
        ccrs.bind(buttonType, source);
        Matrix4 buttonCommon = mat.copy();
        buttonCommon.rotate((-90 * (rotation)) * MathHelper.torad, Vector3.Y_POS);
        buttonCommon.apply(new Rotation(lidAngle, 1, 0, 0).at(new Vector3(-8 / 16D, 9D / 16D, -7 / 16D)));

        EnumColour[] colours = freq.toArray();
        for (int i = 0; i < 3; i++) {
            Matrix4 buttonMat = buttonCommon.copy();
            buttonMat.apply(BlockEnderChest.buttonT[i]);
            ButtonModelLibrary.button.render(ccrs, buttonMat, new UVTranslation(0.25 * (colours[i].getWoolMeta() % 4), 0.25 * (colours[i].getWoolMeta() / 4)));
        }

        if (lidAngle != 0) {
            double time = ClientUtils.getRenderTime() + pearlOffset;
            Matrix4 pearlMat = RenderUtils.getMatrix(mat.copy(), new Vector3(0, 0.2 + lidAngle * -0.5 + RenderUtils.getPearlBob(time), 0), new Rotation(time / 3, new Vector3(0, 1, 0)), 0.04);
            ccrs.brightness = 15728880;
            ccrs.bind(pearlType, source);
            ESModelLibrary.icosahedron4.render(ccrs, pearlMat);
        }
        ccrs.reset();
    }
}
