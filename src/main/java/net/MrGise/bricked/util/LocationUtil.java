package net.MrGise.bricked.util;

import net.minecraft.block.Block;
import net.minecraft.item.ItemConvertible;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class LocationUtil {
    private final String modid;
    private final Affix affix;

    public LocationUtil(String modid) {
        this.modid = modid;
        this.affix = new Affix();
    }

    public Affix affix() {return this.affix;}

    public Identifier nAp(String namespace, String path) {
        return new Identifier(namespace, path);
    }


    public Identifier withId(String path) {
        return nAp(this.modid, path);
    }
    public Identifier idWithType(Affix.LocationTypes type, String path) {
        return this.affix().typePrefix(type, withId(path));
    }

    public Identifier defaultId(String path) {
        return new Identifier(path);
    }


    public Identifier tabSection(String name) {
        return withId("textures/gui/creative_tab/fancy_tab_section/" + name + ".png");
    }


    public String blockPath(Block block) {
        return Registries.BLOCK.getId(block).getPath();
    }
    public String blockNamespace(Block block) {
        return Registries.BLOCK.getId(block).getNamespace();
    }
    public String blockId(Block block) {
        return blockPath(block).replace('/', '_');
    }
    public Identifier blockLoc(Block block) {
        return nAp(blockNamespace(block), blockPath(block));
    }
    public String itemPath(ItemConvertible item) {
        return Registries.ITEM.getId(item.asItem()).getPath();
    }
    public String itemId(ItemConvertible item) {
        return itemPath(item).replace('/', '_');
    }

    public Identifier recipeBase(ItemConvertible item) {
        return withId(itemId(item));
    }
    public Identifier recipeLoc(String prefix, ItemConvertible crafted, String suffix) {
        return affix().dirAffixes(recipeBase(crafted), prefix, suffix);
    }
    public Identifier recipeLoc(ItemConvertible crafted, String suffix) {
        return affix().addSuffix(recipeBase(crafted), suffix);
    }
    public Identifier recipeLoc(String prefix, ItemConvertible crafted) {
        return affix().addPrefix(recipeBase(crafted), prefix);
    }

    public String recipeId(ItemConvertible crafted, String recipePrefix, ItemConvertible required, String recipeSuffix) {
        return recipeId(crafted, recipePrefix, required) + "_" + recipeSuffix;
    }
    public String recipeId(ItemConvertible crafted, String recipePrefix, ItemConvertible required) {
        return this.modid + ":" + itemId(crafted) + "_" + recipePrefix + "_" + itemId(required);
    }


    public class Affix {
        private Affix() {}

        public Identifier typePrefix(LocationTypes type, Identifier location) {
            return dirPrefix(location, type.id());
        }


        public Identifier dirPrefix(Identifier location, String prefix) {
            return validatePopulation(location, prefix, nAp(location.getNamespace(), prefix + "/" + location.getPath()));
        }
        public Identifier addPrefix(Identifier location, String prefix) {
            return validatePopulation(location, prefix, nAp(location.getNamespace(), prefix + "_" + location.getPath()));
        }

        public Identifier dirSuffix(Identifier location, String suffix) {
            return validatePopulation(location, suffix, nAp(location.getNamespace(), location.getPath() + "/" + suffix));
        }
        public Identifier addSuffix(Identifier location, String suffix) {
            return validatePopulation(location, suffix, nAp(location.getNamespace(), location.getPath() + "_" + suffix));
        }


        public Identifier dirAffixes(Identifier location, String prefix, String suffix) {
            return validatePopulation(location, prefix, suffix,
                    nAp(location.getNamespace(), prefix + "/" + location.getPath() + "/" + suffix));
        }
        public Identifier addAffixes(Identifier location, String prefix, String suffix) {
            return validatePopulation(location, prefix, suffix,
                    nAp(location.getNamespace(), prefix + "_" + location.getPath() + "_" + suffix));
        }

        private Identifier validatePopulation(Identifier location, String checked, Identifier modified) {
            return !checked.isBlank() ? modified : location;
        }
        private Identifier validatePopulation(Identifier location, String checked, String alsoChecked, Identifier modified) {
            return !checked.isBlank() && !alsoChecked.isBlank() ? modified : location;
        }


        public enum LocationTypes {
            GUI("gui"), BLOCK("block"), ITEM("item"), TEXTURE("textures"),
            GUI_TEXTURE("textures/gui"), BLOCK_TEXTURE("textures/block"), ITEM_TEXTURE("textures/item");

            public final String prefix;
            LocationTypes(String prefix) {
                this.prefix = prefix;
            }

            public String id() {
                return this.prefix;
            }
        }
    }
}
