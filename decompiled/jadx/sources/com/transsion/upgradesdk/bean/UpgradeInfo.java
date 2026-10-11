package com.transsion.upgradesdk.bean;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/transsion/upgradesdk/bean/UpgradeInfo;", "Ljava/io/Serializable;", "isNewVersion", "", "showUpgradeDialog", "isForceUpgrade", "versionName", "", "(ZZZLjava/lang/String;)V", "()Z", "getShowUpgradeDialog", "getVersionName", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "upgradesdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* compiled from: source */
public final class UpgradeInfo implements Serializable {
    private final boolean isForceUpgrade;
    private final boolean isNewVersion;
    private final boolean showUpgradeDialog;
    private final String versionName;

    public UpgradeInfo(boolean z10, boolean z11, boolean z12, String str) {
        this.isNewVersion = z10;
        this.showUpgradeDialog = z11;
        this.isForceUpgrade = z12;
        this.versionName = str;
    }

    public static /* synthetic */ UpgradeInfo copy$default(UpgradeInfo upgradeInfo, boolean z10, boolean z11, boolean z12, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = upgradeInfo.isNewVersion;
        }
        if ((i11 & 2) != 0) {
            z11 = upgradeInfo.showUpgradeDialog;
        }
        if ((i11 & 4) != 0) {
            z12 = upgradeInfo.isForceUpgrade;
        }
        if ((i11 & 8) != 0) {
            str = upgradeInfo.versionName;
        }
        return upgradeInfo.copy(z10, z11, z12, str);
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

    public final UpgradeInfo copy(boolean z10, boolean z11, boolean z12, String str) {
        return new UpgradeInfo(z10, z11, z12, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpgradeInfo)) {
            return false;
        }
        UpgradeInfo upgradeInfo = (UpgradeInfo) obj;
        if (this.isNewVersion == upgradeInfo.isNewVersion && this.showUpgradeDialog == upgradeInfo.showUpgradeDialog && this.isForceUpgrade == upgradeInfo.isForceUpgrade && Intrinsics.c(this.versionName, upgradeInfo.versionName)) {
            return true;
        }
        return false;
    }

    public final boolean getShowUpgradeDialog() {
        return this.showUpgradeDialog;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public int hashCode() {
        int i11;
        boolean z10 = this.isNewVersion;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i12 = (z10 ? 1 : 0) * true;
        boolean z12 = this.showUpgradeDialog;
        if (z12) {
            z12 = true;
        }
        int i13 = (i12 + (z12 ? 1 : 0)) * 31;
        boolean z13 = this.isForceUpgrade;
        if (!z13) {
            z11 = z13;
        }
        int i14 = (i13 + (z11 ? 1 : 0)) * 31;
        String str = this.versionName;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        return i14 + i11;
    }

    public final boolean isForceUpgrade() {
        return this.isForceUpgrade;
    }

    public final boolean isNewVersion() {
        return this.isNewVersion;
    }

    public String toString() {
        return "UpgradeInfo(isNewVersion=" + this.isNewVersion + ", showUpgradeDialog=" + this.showUpgradeDialog + ", isForceUpgrade=" + this.isForceUpgrade + ", versionName=" + this.versionName + ')';
    }
}
