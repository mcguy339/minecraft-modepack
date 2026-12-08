package com.starfleettech;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public final class WarpDestinations {
    public record Destination(String name, ResourceLocation dimension) {}

    // Dimension ids read from the Ad Astra 1.15.21 jar.
    public static final List<Destination> LIST = List.of(
            new Destination("Ocean World", new ResourceLocation("minecraft", "overworld")),
            new Destination("Moon", new ResourceLocation("ad_astra", "moon")),
            new Destination("Mars", new ResourceLocation("ad_astra", "mars")),
            new Destination("Venus", new ResourceLocation("ad_astra", "venus")),
            new Destination("Mercury", new ResourceLocation("ad_astra", "mercury")),
            new Destination("Glacio", new ResourceLocation("ad_astra", "glacio"))
    );

    private static final String KEY = "starfleet_tech_warp_destination";

    private WarpDestinations() {}

    public static int getSelected(Player player) {
        return Math.floorMod(player.getPersistentData().getInt(KEY), LIST.size());
    }

    public static void setSelected(Player player, int index) {
        player.getPersistentData().putInt(KEY, index);
    }
}
