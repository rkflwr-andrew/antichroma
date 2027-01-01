package deer.zelario.antichroma.mixin;

import deer.zelario.antichroma.Antichroma;
import net.minecraft.client.Minecraft;
import net.minecraft.client.render.LoadingScreenRenderer;
import org.lwjgl.opengl.Display;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({Minecraft.class, LoadingScreenRenderer.class})
public class DisplayUpdateMixin {
	@Redirect(method = "*", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/Display;update()V"), remap = false)
	private void antichroma$update() {
		Antichroma.beforeDisplayUpdate();
		Display.update();
	}
}