/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class UpgradeInfo
implements Serializable {
    private final boolean isForceUpgrade;
    private final boolean isNewVersion;
    private final boolean showUpgradeDialog;
    private final String versionName;

    public UpgradeInfo(boolean bl, boolean bl2, boolean bl3, String string2) {
        this.isNewVersion = bl;
        this.showUpgradeDialog = bl2;
        this.isForceUpgrade = bl3;
        this.versionName = string2;
    }

    public static /* synthetic */ UpgradeInfo copy$default(UpgradeInfo upgradeInfo, boolean bl, boolean bl2, boolean bl3, String string2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = upgradeInfo.isNewVersion;
        }
        if ((n9 = n8 & 2) != 0) {
            bl2 = upgradeInfo.showUpgradeDialog;
        }
        if ((n9 = n8 & 4) != 0) {
            bl3 = upgradeInfo.isForceUpgrade;
        }
        if ((n8 &= 8) != 0) {
            string2 = upgradeInfo.versionName;
        }
        return upgradeInfo.copy(bl, bl2, bl3, string2);
    }

    public final boolean component1() {
        return this.isNewVersion;
    }

    public final boolean component2() {
        return this.showUpgradeDialog;
    }

    public final boolean component3() {
        return this.isForceUpgrade;
    }

    public final String component4() {
        return this.versionName;
    }

    public final UpgradeInfo copy(boolean bl, boolean bl2, boolean bl3, String string2) {
        UpgradeInfo upgradeInfo = new UpgradeInfo(bl, bl2, bl3, string2);
        return upgradeInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UpgradeInfo;
        if (!bl2) {
            return false;
        }
        object = (UpgradeInfo)object;
        bl2 = this.isNewVersion;
        boolean bl3 = ((UpgradeInfo)object).isNewVersion;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.showUpgradeDialog;
        bl3 = ((UpgradeInfo)object).showUpgradeDialog;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.isForceUpgrade;
        bl3 = ((UpgradeInfo)object).isForceUpgrade;
        if (bl2 != bl3) {
            return false;
        }
        String string2 = this.versionName;
        object = ((UpgradeInfo)object).versionName;
        boolean bl4 = Intrinsics.c(string2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final boolean getShowUpgradeDialog() {
        return this.showUpgradeDialog;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public int hashCode() {
        int n8;
        boolean n82 = this.isNewVersion;
        int n9 = 1;
        if (n82) {
            n8 = n9;
        }
        void var1_3 = n8 * 31;
        int n10 = this.showUpgradeDialog;
        if (n10 != 0) {
            n10 = n9;
        }
        void var1_4 = (var1_3 + n10) * 31;
        n10 = this.isForceUpgrade;
        if (n10 == 0) {
            n9 = n10;
        }
        void var1_5 = (var1_4 + n9) * 31;
        String string2 = this.versionName;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        return (int)(var1_5 + n9);
    }

    public final boolean isForceUpgrade() {
        return this.isForceUpgrade;
    }

    public final boolean isNewVersion() {
        return this.isNewVersion;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("UpgradeInfo(isNewVersion=");
        boolean bl = this.isNewVersion;
        stringBuilder.append(bl);
        stringBuilder.append(", showUpgradeDialog=");
        bl = this.showUpgradeDialog;
        stringBuilder.append(bl);
        stringBuilder.append(", isForceUpgrade=");
        bl = this.isForceUpgrade;
        stringBuilder.append(bl);
        stringBuilder.append(", versionName=");
        String string2 = this.versionName;
        stringBuilder.append(string2);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}

