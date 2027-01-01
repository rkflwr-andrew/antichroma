package deer.zelario.antichroma;

import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.BufferUtils;

import java.nio.IntBuffer;

public final class Antichroma {

	private static int program;
	private static int texture;

	// limits to mac, arm
	private static final boolean AFFECTED =
			System.getProperty("os.name", "").toLowerCase().contains("mac") && System.getProperty("os.arch", "").equals("aarch64");

	private Antichroma() {}

	public static void beforeDisplayUpdate() {

		if (!AFFECTED || Display.isFullscreen() || !GLContext.getCapabilities().OpenGL20) { return; }

		IntBuffer viewport = BufferUtils.createIntBuffer(16);
		GL11.glGetInteger(GL11.GL_VIEWPORT, viewport);

		int x = viewport.get(0), y = viewport.get(1);
		int width = viewport.get(2), height = viewport.get(3);
		// don't know why this would ever be the case but just in case
		if (width <= 0 || height <= 0) { return; }

		int oldProgram = GL11.glGetInteger(GL20.GL_CURRENT_PROGRAM);
		GL11.glPushAttrib(GL11.GL_ALL_ATTRIB_BITS);
		if (program == 0) { init(); }

		GL13.glActiveTexture(GL13.GL_TEXTURE0);
		GL11.glBindTexture(GL11.GL_TEXTURE_2D, texture);
		GL11.glCopyTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGB, x, y, width, height, 0);

		GL11.glDisable(GL11.GL_DEPTH_TEST);
		GL11.glDisable(GL11.GL_ALPHA_TEST);
		GL11.glDisable(GL11.GL_BLEND);
		GL11.glDisable(GL11.GL_CULL_FACE);
		GL11.glDisable(GL11.GL_SCISSOR_TEST);
		GL11.glDisable(GL11.GL_STENCIL_TEST);
		GL11.glDisable(GL11.GL_COLOR_LOGIC_OP);
		GL11.glPolygonMode(GL11.GL_FRONT_AND_BACK, GL11.GL_FILL);
		GL11.glColorMask(true, true, true, true);

		GL20.glUseProgram(program);
		GL11.glBegin(GL11.GL_QUADS);
		GL11.glTexCoord2f(0, 0);
		GL11.glVertex2f(-1, -1);
		GL11.glTexCoord2f(1, 0);
		GL11.glVertex2f(1, -1);
		GL11.glTexCoord2f(1, 1);
		GL11.glVertex2f(1, 1);
		GL11.glTexCoord2f(0, 1);
		GL11.glVertex2f(-1, 1);
		GL11.glEnd();

		GL20.glUseProgram(oldProgram);
		GL11.glPopAttrib();
	}

	private static void init() {
		int vertex = compile(GL20.GL_VERTEX_SHADER,
				"#version 110\n" + "void main() { gl_TexCoord[0] = gl_MultiTexCoord0; gl_Position = gl_Vertex; }");
		int fragment = compile(GL20.GL_FRAGMENT_SHADER,
				"#version 110\n" + "uniform sampler2D frame;\n" + "void main() { gl_FragColor = vec4(texture2D(frame, gl_TexCoord[0].st).bgr, 1.0); }");

		program = GL20.glCreateProgram();
		GL20.glAttachShader(program, vertex);
		GL20.glAttachShader(program, fragment);
		GL20.glLinkProgram(program);
		// if it fails
		if (GL20.glGetProgrami(program, GL20.GL_LINK_STATUS) == GL11.GL_FALSE) {
			throw new IllegalStateException(GL20.glGetProgramInfoLog(program, 4096));
		}

		texture = GL11.glGenTextures();
		GL11.glBindTexture(GL11.GL_TEXTURE_2D, texture);
		GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_NEAREST);
		GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_NEAREST);
	}

	private static int compile(int type, String source) {
		int shader = GL20.glCreateShader(type);
		GL20.glShaderSource(shader, source);
		GL20.glCompileShader(shader);
		// if it fails pt2
		if (GL20.glGetShaderi(shader, GL20.GL_COMPILE_STATUS) == GL11.GL_FALSE) {
			throw new IllegalStateException(GL20.glGetShaderInfoLog(shader, 4096));
		}
		return shader;
	}

}
