package fi.dy.masa.litematica.compat.iris;

import net.irisshaders.iris.api.v0.IrisApi;
import net.irisshaders.iris.api.v0.IrisProgram;

import fi.dy.masa.malilib.MaLiLibFabricData;
import fi.dy.masa.malilib.compat.ModIds;
import fi.dy.masa.litematica.Litematica;
import fi.dy.masa.litematica.render.LitematicaPipelines;

public class IrisCompat
{
	private static boolean isIrisLoaded = false;
	private static String irisVersion = "";

	public static void register()
	{
		if (MaLiLibFabricData.ALL_MOD_VERSIONS.containsKey(ModIds.iris))
		{
			irisVersion = MaLiLibFabricData.ALL_MOD_VERSIONS.get(ModIds.iris);
			isIrisLoaded = true;
		}

		Litematica.LOGGER.info("Iris: [{}]", isIrisLoaded ? irisVersion : "N/F");
	}

	public static boolean hasIris()
	{
		return isIrisLoaded;
	}

	public static boolean isShaderActive()
	{
		if (hasIris())
		{
			return IrisApi.getInstance().isShaderPackInUse();
		}

		return false;
	}

	public static boolean isShadowPassActive()
	{
		if (hasIris())
		{
			return IrisApi.getInstance().isRenderingShadowPass();
		}

		return false;
	}

	public static void registerPipelines()
	{
		if (hasIris())
		{
			// 26.4-snapshot-10 port: no Iris build exists for this snapshot, and the 26.3 Iris API
			// references the removed com.mojang.renderpearl.api.pipeline.RenderPipeline class.
			Litematica.LOGGER.warn("Iris pipeline assignment is disabled in the 26.4-snapshot-10 port");



		}
	}
}