package net.MrGise.bricked.util;

import net.minecraft.text.Text;

public class TranslationKeyUtil {
    private String modid;

    private static final String keyTemplate = "%type%.%mod_id%.%name%";

    public TranslationKeyUtil(String modid) {
        this.modid = modid;
    }

    public Text withTemplate(String type, String modid, String name) {
        return Text.translatable(keyTemplate.replace("%type%", type).replace("%mod_id%", modid).replace("%name%", name));
    }

    public Text defaultCMTTitle(String name) {
        return withId("creative_mode_tab", name);
    }

    public Text withId(String type, String name) {
        return withTemplate(type, this.modid, name);
    }
}
