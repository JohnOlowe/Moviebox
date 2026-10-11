/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class EntranceInfo
implements Serializable {
    private final String description;
    private final int jumpType;
    private final String jumpUrl;
    private final String title;

    public EntranceInfo(String string2, String string3, int n8, String string4) {
        this.title = string2;
        this.description = string3;
        this.jumpType = n8;
        this.jumpUrl = string4;
    }

    public static /* synthetic */ EntranceInfo copy$default(EntranceInfo entranceInfo, String string2, String string3, int n8, String string4, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = entranceInfo.title;
        }
        if ((n10 = n9 & 2) != 0) {
            string3 = entranceInfo.description;
        }
        if ((n10 = n9 & 4) != 0) {
            n8 = entranceInfo.jumpType;
        }
        if ((n9 &= 8) != 0) {
            string4 = entranceInfo.jumpUrl;
        }
        return entranceInfo.copy(string2, string3, n8, string4);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.description;
    }

    public final int component3() {
        return this.jumpType;
    }

    public final String component4() {
        return this.jumpUrl;
    }

    public final EntranceInfo copy(String string2, String string3, int n8, String string4) {
        EntranceInfo entranceInfo = new EntranceInfo(string2, string3, n8, string4);
        return entranceInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof EntranceInfo;
        if (n8 == 0) {
            return false;
        }
        object = (EntranceInfo)object;
        String string2 = this.title;
        String string3 = ((EntranceInfo)object).title;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.description;
        string3 = ((EntranceInfo)object).description;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.jumpType;
        int n9 = ((EntranceInfo)object).jumpType;
        if (n8 != n9) {
            return false;
        }
        string2 = this.jumpUrl;
        object = ((EntranceInfo)object).jumpUrl;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getJumpType() {
        return this.jumpType;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.title;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.description;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.jumpType;
        n9 = (n9 + n8) * 31;
        string3 = this.jumpUrl;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.title;
        String string3 = this.description;
        int n8 = this.jumpType;
        String string4 = this.jumpUrl;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("EntranceInfo(title=");
        stringBuilder.append(string2);
        stringBuilder.append(", description=");
        stringBuilder.append(string3);
        stringBuilder.append(", jumpType=");
        stringBuilder.append(n8);
        stringBuilder.append(", jumpUrl=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

