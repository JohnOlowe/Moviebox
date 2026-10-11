/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MineNoticeConfig
implements Serializable {
    private String bottomContent;
    private String link;
    private String noticeContent;
    private String noticeDeepLink;
    private boolean noticeEnable;

    public MineNoticeConfig(boolean bl, String string2, String string3, String string4, String string5) {
        this.noticeEnable = bl;
        this.noticeContent = string2;
        this.bottomContent = string3;
        this.noticeDeepLink = string4;
        this.link = string5;
    }

    public /* synthetic */ MineNoticeConfig(boolean bl, String string2, String string3, String string4, String string5, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        this(bl, string2, string3, string4, string5);
    }

    public static /* synthetic */ MineNoticeConfig copy$default(MineNoticeConfig mineNoticeConfig, boolean bl, String object, String string2, String object2, String string3, int n8, Object object3) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = mineNoticeConfig.noticeEnable;
        }
        if ((n9 = n8 & 2) != 0) {
            object = mineNoticeConfig.noticeContent;
        }
        object3 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string2 = mineNoticeConfig.bottomContent;
        }
        String string4 = string2;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = mineNoticeConfig.noticeDeepLink;
        }
        String string5 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string3 = mineNoticeConfig.link;
        }
        String string6 = string3;
        object = mineNoticeConfig;
        object2 = object3;
        string3 = string4;
        object3 = string6;
        return mineNoticeConfig.copy(bl, (String)object2, string4, string5, string6);
    }

    public final boolean component1() {
        return this.noticeEnable;
    }

    public final String component2() {
        return this.noticeContent;
    }

    public final String component3() {
        return this.bottomContent;
    }

    public final String component4() {
        return this.noticeDeepLink;
    }

    public final String component5() {
        return this.link;
    }

    public final MineNoticeConfig copy(boolean bl, String string2, String string3, String string4, String string5) {
        MineNoticeConfig mineNoticeConfig = new MineNoticeConfig(bl, string2, string3, string4, string5);
        return mineNoticeConfig;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MineNoticeConfig;
        if (!bl2) {
            return false;
        }
        object = (MineNoticeConfig)object;
        bl2 = this.noticeEnable;
        boolean bl3 = ((MineNoticeConfig)object).noticeEnable;
        if (bl2 != bl3) {
            return false;
        }
        String string2 = this.noticeContent;
        String string3 = ((MineNoticeConfig)object).noticeContent;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.bottomContent;
        string3 = ((MineNoticeConfig)object).bottomContent;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.noticeDeepLink;
        string3 = ((MineNoticeConfig)object).noticeDeepLink;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.link;
        object = ((MineNoticeConfig)object).link;
        boolean bl4 = Intrinsics.c(string2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final String getBottomContent() {
        return this.bottomContent;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getNoticeContent() {
        return this.noticeContent;
    }

    public final String getNoticeDeepLink() {
        return this.noticeDeepLink;
    }

    public final boolean getNoticeEnable() {
        return this.noticeEnable;
    }

    public int hashCode() {
        int n8;
        int n9 = e.a(this.noticeEnable) * 31;
        String string2 = this.noticeContent;
        int n10 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.bottomContent;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.noticeDeepLink;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.link;
        if (string2 != null) {
            n10 = string2.hashCode();
        }
        return n9 + n10;
    }

    public final void setBottomContent(String string2) {
        this.bottomContent = string2;
    }

    public final void setLink(String string2) {
        this.link = string2;
    }

    public final void setNoticeContent(String string2) {
        this.noticeContent = string2;
    }

    public final void setNoticeDeepLink(String string2) {
        this.noticeDeepLink = string2;
    }

    public final void setNoticeEnable(boolean bl) {
        this.noticeEnable = bl;
    }

    public String toString() {
        boolean bl = this.noticeEnable;
        String string2 = this.noticeContent;
        String string3 = this.bottomContent;
        String string4 = this.noticeDeepLink;
        String string5 = this.link;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MineNoticeConfig(noticeEnable=");
        stringBuilder.append(bl);
        stringBuilder.append(", noticeContent=");
        stringBuilder.append(string2);
        stringBuilder.append(", bottomContent=");
        stringBuilder.append(string3);
        stringBuilder.append(", noticeDeepLink=");
        stringBuilder.append(string4);
        stringBuilder.append(", link=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

