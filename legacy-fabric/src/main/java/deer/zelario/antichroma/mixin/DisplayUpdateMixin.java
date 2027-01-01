package deer.zelario.antichroma.mixin;

import net.minecraft.client.Minecraft;
import org.lwjgl.LWJGLUtil;
import org.lwjgl.opengl.PixelFormat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(Minecraft.class)
abstract class AntichromaMixin {
	@ModifyArg(
			method = "initializeGame()V",
			at = @At(
					value = "INVOKE",
					target = "Lorg/lwjgl/opengl/Display;create(Lorg/lwjgl/opengl/PixelFormat;)V",
					remap = false
			),
			index = 0,
			require = 1
	)
	private PixelFormat legacyMacRgb$chooseFormat(PixelFormat format) {
		if (LWJGLUtil.getPlatform() == LWJGLUtil.PLATFORM_MACOSX
				&& format.getAlphaBits() < 8) {
			return format.withAlphaBits(8);
		}
		return format;
	}
}