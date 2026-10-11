/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import androidx.compose.foundation.e;
import com.transsion.usercenter.profile.bean.ButtonInfo;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ZeroInfo
implements Serializable {
    private ButtonInfo button;
    private String iconUrl;
    private boolean showButton;
    private String status;
    private String subtitle;
    private String title;

    public ZeroInfo(String string2, String string3, String string4, String string5, boolean bl, ButtonInfo buttonInfo) {
        this.title = string2;
        this.subtitle = string3;
        this.status = string4;
        this.iconUrl = string5;
        this.showButton = bl;
        this.button = buttonInfo;
    }

    public /* synthetic */ ZeroInfo(String string2, String string3, String string4, String string5, boolean bl, ButtonInfo buttonInfo, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        boolean bl2;
        int n9 = n8 & 8;
        String string6 = n9 != 0 ? null : string5;
        n9 = n8 & 0x10;
        if (n9 != 0) {
            n9 = 0;
            bl2 = false;
        } else {
            bl2 = bl;
        }
        n9 = n8 & 0x20;
        ButtonInfo buttonInfo2 = n9 != 0 ? null : buttonInfo;
        this(string2, string3, string4, string6, bl2, buttonInfo2);
    }

    public static /* synthetic */ ZeroInfo copy$default(ZeroInfo zeroInfo, String string2, String object, String string3, String object2, boolean bl, ButtonInfo object3, int n8, Object object4) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = zeroInfo.title;
        }
        if ((n9 = n8 & 2) != 0) {
            object = zeroInfo.subtitle;
        }
        object4 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = zeroInfo.status;
        }
        String string4 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = zeroInfo.iconUrl;
        }
        String string5 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            bl = zeroInfo.showButton;
        }
        boolean bl2 = bl;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            object3 = zeroInfo.button;
        }
        ButtonInfo buttonInfo = object3;
        object = zeroInfo;
        string3 = string2;
        object2 = object4;
        object3 = string5;
        n8 = bl2 ? 1 : 0;
        object4 = buttonInfo;
        return zeroInfo.copy(string2, (String)object2, string4, string5, bl2, buttonInfo);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.subtitle;
    }

    public final String component3() {
        return this.status;
    }

    public final String component4() {
        return this.iconUrl;
    }

    public final boolean component5() {
        return this.showButton;
    }

    public final ButtonInfo component6() {
        return this.button;
    }

    public final ZeroInfo copy(String string2, String string3, String string4, String string5, boolean bl, ButtonInfo buttonInfo) {
        ZeroInfo zeroInfo = new ZeroInfo(string2, string3, string4, string5, bl, buttonInfo);
        return zeroInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ZeroInfo;
        if (!bl2) {
            return false;
        }
        object = (ZeroInfo)object;
        Object object2 = this.title;
        String string2 = ((ZeroInfo)object).title;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.subtitle;
        string2 = ((ZeroInfo)object).subtitle;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.status;
        string2 = ((ZeroInfo)object).status;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.iconUrl;
        string2 = ((ZeroInfo)object).iconUrl;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        bl2 = this.showButton;
        boolean bl3 = ((ZeroInfo)object).showButton;
        if (bl2 != bl3) {
            return false;
        }
        object2 = this.button;
        object = ((ZeroInfo)object).button;
        boolean bl4 = Intrinsics.c(object2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final ButtonInfo getButton() {
        return this.button;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final boolean getShowButton() {
        return this.showButton;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getSubtitle() {
        return this.subtitle;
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
        Object object = this.subtitle;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.status;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.iconUrl;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.showButton);
        n9 = (n9 + n8) * 31;
        object = this.button;
        if (object != null) {
            n10 = ((ButtonInfo)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setButton(ButtonInfo buttonInfo) {
        this.button = buttonInfo;
    }

    public final void setIconUrl(String string2) {
        this.iconUrl = string2;
    }

    public final void setShowButton(boolean bl) {
        this.showButton = bl;
    }

    public final void setStatus(String string2) {
        this.status = string2;
    }

    public final void setSubtitle(String string2) {
        this.subtitle = string2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        String string2 = this.title;
        String string3 = this.subtitle;
        String string4 = this.status;
        String string5 = this.iconUrl;
        boolean bl = this.showButton;
        ButtonInfo buttonInfo = this.button;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ZeroInfo(title=");
        stringBuilder.append(string2);
        stringBuilder.append(", subtitle=");
        stringBuilder.append(string3);
        stringBuilder.append(", status=");
        stringBuilder.append(string4);
        stringBuilder.append(", iconUrl=");
        stringBuilder.append(string5);
        stringBuilder.append(", showButton=");
        stringBuilder.append(bl);
        stringBuilder.append(", button=");
        stringBuilder.append(buttonInfo);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

