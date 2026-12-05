package net.hearthian.branchedTrees.blocks.enums;

import net.minecraft.util.StringRepresentable;
import org.jspecify.annotations.NonNull;

public enum LeafType implements StringRepresentable {
    OAK("oak"),
    AZALEA("azalea"),
    FLOWER_AZALEA("flower_azalea"),
    BIRCH("birch"),
    SPRUCE("spruce"),
    JUNGLE("jungle"),
    ACACIA("acacia"),
    MANGROVE("mangrove"),
    CHERRY("cherry"),
    DARK_OAK("dark_oak"),
    PALE_OAK("pale_oak"),
    YELLOW_POPLAR("yellow_poplar"),
    ORANGE_POPLAR("orange_poplar"),
    RED_POPLAR("red_poplar"),
    NONE("none");

    private final String name;

    LeafType(String name) {
        this.name = name;
    }

    public String toString() {
        return this.name;
    }

    public @NonNull String getSerializedName() {
        return this.name;
    }
}