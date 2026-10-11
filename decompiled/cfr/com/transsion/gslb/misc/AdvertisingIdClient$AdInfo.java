/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.gslb.misc;

public final class AdvertisingIdClient$AdInfo {
    public final String advertisingId;
    public final boolean limitAdTrackingEnabled;

    public AdvertisingIdClient$AdInfo(String string2, boolean bl) {
        this.advertisingId = string2;
        this.limitAdTrackingEnabled = bl;
    }

    public String getId() {
        return this.advertisingId;
    }

    public boolean isLimitAdTrackingEnabled() {
        return this.limitAdTrackingEnabled;
    }
}

