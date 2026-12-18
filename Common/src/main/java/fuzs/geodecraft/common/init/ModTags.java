package fuzs.geodecraft.common.init;

import fuzs.geodecraft.common.Geodecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Biomes {
        //Geodes
        public static final TagKey<Biome> HAS_PRISMARINE_GEODE = register("has_prismarine_geode");
        public static final TagKey<Biome> HAS_LAPIS_LAZULI_GEODE = register("has_lapis_lazuli_geode");
        public static final TagKey<Biome> HAS_REDSTONE_GEODE = register("has_redstone_geode");
        public static final TagKey<Biome> HAS_EMERALD_GEODE = register("has_emerald_geode");
        public static final TagKey<Biome> HAS_DIAMOND_GEODE = register("has_diamond_geode");
        public static final TagKey<Biome> HAS_ECHO_GEODE = register("has_echo_geode");
        public static final TagKey<Biome> HAS_NETHER_QUARTZ_GEODE = register("has_nether_quartz_geode");
        public static final TagKey<Biome> HAS_NETHER_GLOWSTONE_GEODE = register("has_nether_glowstone_geode");
        public static final TagKey<Biome> HAS_BASALT_QUARTZ_GEODE = register("has_basalt_quartz_geode");
        public static final TagKey<Biome> HAS_BASALT_GLOWSTONE_GEODE = register("has_basalt_glowstone_geode");

        public static final TagKey<Biome> HAS_BLACKSTONE_GLOWSTONE_GEODE = register("has_blackstone_glowstone_geode");

        public static final TagKey<Biome> HAS_BLACKSTONE_QUARTZ_GEODE = register("has_blackstone_quartz_geode");

        public static final TagKey<Biome> HAS_BASALT_GOLD_NUGGET_GEODE = register("has_basalt_gold_nugget_geode");

        public static final TagKey<Biome> HAS_BLACKSTONE_GOLD_NUGGET_GEODE = register("has_blackstone_gold_nugget_geode");
        public static final TagKey<Biome> HAS_WRAPPIST_GEODE = register("has_wrappist_geode");
        public static final TagKey<Biome> HAS_NETHER_GOLD_NUGGET_GEODE = register("has_nether_gold_nugget_geode");
        public static final TagKey<Biome> HAS_NETHER_ANCIENT_DEBRIS_GEODE = register("has_nether_ancient_debris_geode");

        public static final TagKey<Biome> HAS_BASALT_ANCIENT_DEBRIS_GEODE = register("has_basalt_ancient_debris_geode");
        public static final TagKey<Biome> HAS_BLACKSTONE_ANCIENT_DEBRIS_GEODE = register(
                "has_blackstone_ancient_debris_geode");
        public static final TagKey<Biome> HAS_CELESTITE_GEODE = register("has_celestite_geode");

        public static final TagKey<Biome> HAS_PINK_TOPAZ_GEODE = register("has_pink_topaz_geode");

        //Crystals
        public static final TagKey<Biome> HAS_ECHO_CRYSTAL = register("has_echo_crystal");
        public static final TagKey<Biome> HAS_QUARTZ_CRYSTAL = register("has_quartz_crystal");
        public static final TagKey<Biome> HAS_GLOWSTONE_CRYSTAL = register("has_glowstone_crystal");
        public static final TagKey<Biome> HAS_WRAPPIST_CRYSTAL = register("has_warppist_crystal");

        public static final TagKey<Biome> HAS_PRISMARINE_CRYSTAL = register("has_prismarine_crystal");

        private static TagKey<Biome> register(String name) {
            return TagKey.create(Registries.BIOME, Geodecraft.id(name));
        }
    }

    public static class Blocks {
        public static final TagKey<Block> NETHER_QUARTZ_CRYSTAL_SPIKE_MAY_PLACE_ON = register(
                "nether_quartz_crystal_spike_may_place_on");
        public static final TagKey<Block> GLOWSTONE_CRYSTAL_SPIKE_MAY_PLACE_ON = register(
                "glowstone_crystal_spike_may_place_on");
        public static final TagKey<Block> ECHO_CRYSTAL_SPIKE_MAY_PLACE_ON = register("echo_crystal_spike_may_place_on");
        public static final TagKey<Block> WRAPPIST_CRYSTAL_SPIKE_MAY_PLACE_ON = register(
                "wrappist_crystal_spike_may_place_on");
        public static final TagKey<Block> PRISMARINE_CRYSTAL_SPIKE_MAY_PLACE_ON = register(
                "prismarine_crystal_spike_may_place_on");

        private static TagKey<Block> register(String name) {
            return TagKey.create(Registries.BLOCK, Geodecraft.id(name));
        }
    }
}
