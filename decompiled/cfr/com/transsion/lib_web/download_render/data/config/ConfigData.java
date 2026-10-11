/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.data.config;

import kotlin.jvm.internal.DefaultConstructorMarker;

public final class ConfigData {
    private final boolean htmlUseRemote;
    private final long maxCacheSize;
    private final long maxUpgradeTime;
    private final long maxUsedTime;
    private final long requestMinInterval;

    public ConfigData() {
        this(0L, 0L, 0L, false, 0L, 31, null);
    }

    public ConfigData(long l8, long l9, long l10, boolean bl, long l11) {
        this.maxCacheSize = l8;
        this.maxUsedTime = l9;
        this.maxUpgradeTime = l10;
        this.htmlUseRemote = bl;
        this.requestMinInterval = l11;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ConfigData(long l8, long l9, long l10, boolean bl, long l11, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        void var15_15;
        int n9 = n8 & 1;
        long l12 = n9 != 0 ? 0x6400000L : l8;
        int bl2 = n8 & 2;
        long l13 = 2592000000L;
        long l14 = bl2 != 0 ? l13 : l9;
        int n10 = n8 & 4;
        if (n10 == 0) {
            l13 = l10;
        }
        int n11 = n8 & 8;
        if (n11 != 0) {
            boolean bl3 = false;
        } else {
            boolean bl4 = bl;
        }
        int n12 = n8 & 0x10;
        long l15 = n12 != 0 ? 3600000L : l11;
        this(l12, l14, l13, (boolean)var15_15, l15);
    }

    public final boolean getHtmlUseRemote() {
        return this.htmlUseRemote;
    }

    public final long getMaxCacheSize() {
        return this.maxCacheSize;
    }

    public final long getMaxUpgradeTime() {
        return this.maxUpgradeTime;
    }

    public final long getMaxUsedTime() {
        return this.maxUsedTime;
    }

    public final long getRequestMinInterval() {
        return this.requestMinInterval;
    }
}

