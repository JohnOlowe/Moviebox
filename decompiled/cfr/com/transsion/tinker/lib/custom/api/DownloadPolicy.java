/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.tinker.lib.custom.api;

public final class DownloadPolicy
extends Enum {
    private static final /* synthetic */ DownloadPolicy[] $VALUES;
    public static final /* enum */ DownloadPolicy ANY;
    public static final /* enum */ DownloadPolicy WIFI_ONLY;

    private static /* synthetic */ DownloadPolicy[] $values() {
        DownloadPolicy downloadPolicy = ANY;
        downloadPolicy = WIFI_ONLY;
        DownloadPolicy[] downloadPolicyArray = new DownloadPolicy[]{downloadPolicy, downloadPolicy};
        return downloadPolicyArray;
    }

    static {
        DownloadPolicy downloadPolicy;
        ANY = downloadPolicy = new DownloadPolicy("ANY", 0);
        WIFI_ONLY = downloadPolicy = new DownloadPolicy("WIFI_ONLY", 1);
        $VALUES = DownloadPolicy.$values();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private DownloadPolicy() {
        void var2_-1;
        void var1_-1;
    }

    public static DownloadPolicy valueOf(String string2) {
        return Enum.valueOf(DownloadPolicy.class, string2);
    }

    public static DownloadPolicy[] values() {
        return (DownloadPolicy[])$VALUES.clone();
    }
}

