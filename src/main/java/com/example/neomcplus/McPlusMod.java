package com.example.neomcplus;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(McPlusMod.MOD_ID)
public final class McPlusMod {
    public static final String MOD_ID = "neomcplus";
    private static final Logger LOGGER = LoggerFactory.getLogger(McPlusMod.class);

    public McPlusMod() {
        if (FMLLoader.getDist() == Dist.CLIENT) {
            installBundledPack(
                    "/packs/NeoMCPlus-Resource.zip",
                    "resourcepacks",
                    "NeoMCPlus-Resource.zip"
            );
            installBundledPack(
                    "/packs/NeoMCPlus-Shader.zip",
                    "shaderpacks",
                    "NeoMCPlus-Shader.zip"
            );
        }
    }

    private static void installBundledPack(
            String resourcePath,
            String targetDirectory,
            String targetFileName
    ) {
        try (InputStream input = McPlusMod.class.getResourceAsStream(resourcePath)) {
            if (input == null) {
                LOGGER.error("Bundled pack resource not found: {}", resourcePath);
                return;
            }

            Path gameDirectory = FMLLoader.getGamePath();
            Path targetDirectoryPath = gameDirectory.resolve(targetDirectory);
            Files.createDirectories(targetDirectoryPath);
            Files.copy(
                    input,
                    targetDirectoryPath.resolve(targetFileName),
                    StandardCopyOption.REPLACE_EXISTING
            );
        } catch (IOException exception) {
            LOGGER.error(
                    "Could not install bundled pack {} into {}",
                    targetFileName,
                    targetDirectory,
                    exception
            );
        }
    }
}
