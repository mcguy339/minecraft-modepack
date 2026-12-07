package com.starfleettech;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.server.level.ServerLevel;
import net.minecraftforge.fml.ModList;
import org.joml.Quaterniondc;
import org.joml.Vector3d;
import org.joml.Vector3dc;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/**
 * Talks to Valkyrien Skies and Vtil through reflection, so this mod has no
 * compile-time dependency on either. Class and method names were read from the
 * Valkyrien Skies 2.4.11 and Vtil 0.5.8 jars for Forge 1.20.1.
 */
public final class ShipBridge {
    private static final String VS_UTILS = "org.valkyrienskies.mod.common.VSGameUtilsKt";
    private static final String SHIP = "org.valkyrienskies.core.api.ships.Ship";
    private static final String LOADED_SERVER_SHIP = "org.valkyrienskies.core.api.ships.LoadedServerShip";
    private static final String SHIP_TRANSFORM = "org.valkyrienskies.core.api.ships.properties.ShipTransform";
    private static final String TELEPORT_UTIL = "com.github.litermc.vtil.api.teleport.TeleportUtil";
    private static final String TELEPORT_DATA = TELEPORT_UTIL + "$TeleportData";

    private ShipBridge() {}

    /** True when both Valkyrien Skies and Vtil are installed. */
    public static boolean isAvailable() {
        return ModList.get().isLoaded("valkyrienskies") && ModList.get().isLoaded("vtil");
    }

    /** Returns the loaded ship that contains this block position, or null if the block is not on a ship. */
    public static Object getShipAt(ServerLevel level, BlockPos pos) throws ReflectiveOperationException {
        Class<?> utils = Class.forName(VS_UTILS);
        Method method = utils.getMethod("getLoadedShipManagingPos", ServerLevel.class, Vec3i.class);
        return method.invoke(null, level, pos);
    }

    /**
     * Moves the whole ship to the target dimension, keeping its x/z and rotation,
     * at the given height. The ship arrives at rest.
     */
    public static void warp(Object ship, ServerLevel target, double arrivalY) throws ReflectiveOperationException {
        Class<?> shipClass = Class.forName(SHIP);
        Class<?> transformClass = Class.forName(SHIP_TRANSFORM);

        Object transform = shipClass.getMethod("getTransform").invoke(ship);
        Vector3dc position = (Vector3dc) transformClass.getMethod("getPositionInWorld").invoke(transform);
        Quaterniondc rotation = (Quaterniondc) transformClass.getMethod("getShipToWorldRotation").invoke(transform);

        Vector3dc newPosition = new Vector3d(position.x(), arrivalY, position.z());
        Vector3dc still = new Vector3d();

        Class<?> dataClass = Class.forName(TELEPORT_DATA);
        Constructor<?> dataConstructor = dataClass.getConstructor(
                ServerLevel.class, Vector3dc.class, Quaterniondc.class, Vector3dc.class, Vector3dc.class);
        Object data = dataConstructor.newInstance(target, newPosition, rotation, still, still);

        Class<?> utilClass = Class.forName(TELEPORT_UTIL);
        Class<?> loadedShipClass = Class.forName(LOADED_SERVER_SHIP);
        utilClass.getMethod("teleportShip", loadedShipClass, dataClass).invoke(null, ship, data);
    }
}
