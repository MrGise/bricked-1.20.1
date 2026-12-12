package net.MrGise.bricked.util;

public class UtilCollection {
    private final TranslationKeyUtil transKeyUtil;
    private final LocationUtil resLocUtil;
    private final ItemUtil itemUtil;

    public UtilCollection(String modid) {
        this.transKeyUtil = new TranslationKeyUtil(modid);
        this.resLocUtil = new LocationUtil(modid);
        this.itemUtil = new ItemUtil(modid);
    }

    public ItemUtil item() {
        return this.itemUtil;
    }

    public LocationUtil loc() {
        return this.resLocUtil;
    }
    public LocationUtil.Affix affix() {
        return this.resLocUtil.affix();
    }

    public TranslationKeyUtil key() {
        return this.transKeyUtil;
    }

}
