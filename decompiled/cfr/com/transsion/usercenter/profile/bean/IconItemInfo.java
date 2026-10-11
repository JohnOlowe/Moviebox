/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class IconItemInfo
implements Serializable {
    private int bgRes;
    private boolean checkLogin;
    private String deepLink;
    private String des;
    private boolean divider;
    private int iconRes;
    private String moduleName;
    private boolean showNewBadge;
    private String title;
    private int top;

    public IconItemInfo(String string2, String string3, String string4, int n8, int n9, boolean bl, int n10, boolean bl2, String string5, boolean bl3) {
        this.title = string2;
        this.des = string3;
        this.deepLink = string4;
        this.iconRes = n8;
        this.bgRes = n9;
        this.divider = bl;
        this.top = n10;
        this.checkLogin = bl2;
        this.moduleName = string5;
        this.showNewBadge = bl3;
    }

    public /* synthetic */ IconItemInfo(String string2, String string3, String string4, int n8, int n9, boolean bl, int n10, boolean bl2, String string5, boolean bl3, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        String string6;
        int n12 = n11;
        int n13 = n11 & 8;
        int n14 = n13 != 0 ? 0 : n8;
        n13 = n12 & 0x10;
        int n15 = n13 != 0 ? 0 : n9;
        n13 = n12 & 0x20;
        boolean bl4 = n13 != 0 ? false : bl;
        n13 = n12 & 0x40;
        int n16 = n13 != 0 ? 0 : n10;
        n13 = n12 & 0x80;
        boolean bl5 = n13 != 0 ? false : bl2;
        n13 = n12 & 0x100;
        if (n13 != 0) {
            n13 = 0;
            string6 = null;
        } else {
            string6 = string5;
        }
        boolean bl6 = (n12 &= 0x200) != 0 ? false : bl3;
        this(string2, string3, string4, n14, n15, bl4, n16, bl5, string6, bl6);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ IconItemInfo copy$default(IconItemInfo iconItemInfo, String string2, String string3, String string4, int n8, int n9, boolean bl, int n10, boolean bl2, String string5, boolean bl3, int n11, Object object) {
        void var25_32;
        void var23_27;
        void var11_12;
        IconItemInfo iconItemInfo2 = iconItemInfo;
        int bl4 = var11_12;
        int n12 = var11_12 & 1;
        String string6 = n12 != 0 ? iconItemInfo.title : string2;
        int n13 = bl4 & 2;
        String string7 = n13 != 0 ? iconItemInfo2.des : string3;
        int n14 = bl4 & 4;
        String string8 = n14 != 0 ? iconItemInfo2.deepLink : string4;
        int n15 = bl4 & 8;
        n15 = n15 != 0 ? iconItemInfo2.iconRes : n8;
        int n16 = bl4 & 0x10;
        n16 = n16 != 0 ? iconItemInfo2.bgRes : n9;
        int n17 = bl4 & 0x20;
        if (n17 != 0) {
            boolean bl5 = iconItemInfo2.divider;
        } else {
            boolean bl6 = bl;
        }
        int n18 = bl4 & 0x40;
        n18 = n18 != 0 ? iconItemInfo2.top : n10;
        int n19 = bl4 & 0x80;
        if (n19 != 0) {
            boolean bl7 = iconItemInfo2.checkLogin;
        } else {
            boolean bl8 = bl2;
        }
        int n20 = bl4 & 0x100;
        String string9 = n20 != 0 ? iconItemInfo2.moduleName : string5;
        bl4 = (bl4 &= 0x200) ? (int)iconItemInfo2.showNewBadge : (int)bl3;
        string2 = string6;
        string3 = string7;
        string4 = string8;
        n8 = n15;
        n9 = n16;
        bl = var23_27;
        n10 = n18;
        bl2 = var25_32;
        string5 = string9;
        int bl9 = bl4;
        return iconItemInfo.copy(string6, string7, string8, n15, n16, (boolean)var23_27, n18, (boolean)var25_32, string9, (boolean)bl4);
    }

    public final String component1() {
        return this.title;
    }

    public final boolean component10() {
        return this.showNewBadge;
    }

    public final String component2() {
        return this.des;
    }

    public final String component3() {
        return this.deepLink;
    }

    public final int component4() {
        return this.iconRes;
    }

    public final int component5() {
        return this.bgRes;
    }

    public final boolean component6() {
        return this.divider;
    }

    public final int component7() {
        return this.top;
    }

    public final boolean component8() {
        return this.checkLogin;
    }

    public final String component9() {
        return this.moduleName;
    }

    public final IconItemInfo copy(String string2, String string3, String string4, int n8, int n9, boolean bl, int n10, boolean bl2, String string5, boolean bl3) {
        IconItemInfo iconItemInfo = new IconItemInfo(string2, string3, string4, n8, n9, bl, n10, bl2, string5, bl3);
        return iconItemInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof IconItemInfo;
        if (n8 == 0) {
            return false;
        }
        object = (IconItemInfo)object;
        String string2 = this.title;
        String string3 = ((IconItemInfo)object).title;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.des;
        string3 = ((IconItemInfo)object).des;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.deepLink;
        string3 = ((IconItemInfo)object).deepLink;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.iconRes;
        int n9 = ((IconItemInfo)object).iconRes;
        if (n8 != n9) {
            return false;
        }
        n8 = this.bgRes;
        n9 = ((IconItemInfo)object).bgRes;
        if (n8 != n9) {
            return false;
        }
        n8 = this.divider ? 1 : 0;
        n9 = ((IconItemInfo)object).divider ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        n8 = this.top;
        n9 = ((IconItemInfo)object).top;
        if (n8 != n9) {
            return false;
        }
        n8 = this.checkLogin ? 1 : 0;
        n9 = ((IconItemInfo)object).checkLogin ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        string2 = this.moduleName;
        string3 = ((IconItemInfo)object).moduleName;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.showNewBadge ? 1 : 0;
        int n10 = ((IconItemInfo)object).showNewBadge;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final int getBgRes() {
        return this.bgRes;
    }

    public final boolean getCheckLogin() {
        return this.checkLogin;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final String getDes() {
        return this.des;
    }

    public final boolean getDivider() {
        return this.divider;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final String getModuleName() {
        return this.moduleName;
    }

    public final boolean getShowNewBadge() {
        return this.showNewBadge;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTop() {
        return this.top;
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
        String string3 = this.des;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.deepLink;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.iconRes;
        n9 = (n9 + n8) * 31;
        n8 = this.bgRes;
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.divider);
        n9 = (n9 + n8) * 31;
        n8 = this.top;
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.checkLogin);
        n9 = (n9 + n8) * 31;
        string3 = this.moduleName;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        n9 = (n9 + n10) * 31;
        n10 = e.a(this.showNewBadge);
        return n9 + n10;
    }

    public final void setBgRes(int n8) {
        this.bgRes = n8;
    }

    public final void setCheckLogin(boolean bl) {
        this.checkLogin = bl;
    }

    public final void setDeepLink(String string2) {
        this.deepLink = string2;
    }

    public final void setDes(String string2) {
        this.des = string2;
    }

    public final void setDivider(boolean bl) {
        this.divider = bl;
    }

    public final void setIconRes(int n8) {
        this.iconRes = n8;
    }

    public final void setModuleName(String string2) {
        this.moduleName = string2;
    }

    public final void setShowNewBadge(boolean bl) {
        this.showNewBadge = bl;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public final void setTop(int n8) {
        this.top = n8;
    }

    public String toString() {
        String string2 = this.title;
        String string3 = this.des;
        String string4 = this.deepLink;
        int n8 = this.iconRes;
        int n9 = this.bgRes;
        boolean bl = this.divider;
        int n10 = this.top;
        boolean bl2 = this.checkLogin;
        String string5 = this.moduleName;
        boolean bl3 = this.showNewBadge;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("IconItemInfo(title=");
        stringBuilder.append(string2);
        stringBuilder.append(", des=");
        stringBuilder.append(string3);
        stringBuilder.append(", deepLink=");
        stringBuilder.append(string4);
        stringBuilder.append(", iconRes=");
        stringBuilder.append(n8);
        stringBuilder.append(", bgRes=");
        stringBuilder.append(n9);
        stringBuilder.append(", divider=");
        stringBuilder.append(bl);
        stringBuilder.append(", top=");
        stringBuilder.append(n10);
        stringBuilder.append(", checkLogin=");
        stringBuilder.append(bl2);
        stringBuilder.append(", moduleName=");
        stringBuilder.append(string5);
        stringBuilder.append(", showNewBadge=");
        stringBuilder.append(bl3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

