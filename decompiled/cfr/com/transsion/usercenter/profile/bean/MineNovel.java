/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class MineNovel
implements Serializable {
    private String buttonText;
    private String deeplink;
    private String des;
    private String icUrl;
    private List subItems;
    private String title;

    public MineNovel(String string2, String string3, String string4, String string5, String string6, List list2) {
        this.title = string2;
        this.des = string3;
        this.icUrl = string4;
        this.deeplink = string5;
        this.buttonText = string6;
        this.subItems = list2;
    }

    public static /* synthetic */ MineNovel copy$default(MineNovel mineNovel, String string2, String object, String string3, String object2, String string4, List object3, int n8, Object object4) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = mineNovel.title;
        }
        if ((n9 = n8 & 2) != 0) {
            object = mineNovel.des;
        }
        object4 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = mineNovel.icUrl;
        }
        String string5 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = mineNovel.deeplink;
        }
        String string6 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string4 = mineNovel.buttonText;
        }
        String string7 = string4;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            object3 = mineNovel.subItems;
        }
        List list2 = object3;
        object = mineNovel;
        string3 = string2;
        object2 = object4;
        string4 = string5;
        object3 = string6;
        object4 = list2;
        return mineNovel.copy(string2, (String)object2, string5, string6, string7, list2);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.des;
    }

    public final String component3() {
        return this.icUrl;
    }

    public final String component4() {
        return this.deeplink;
    }

    public final String component5() {
        return this.buttonText;
    }

    public final List component6() {
        return this.subItems;
    }

    public final MineNovel copy(String string2, String string3, String string4, String string5, String string6, List list2) {
        MineNovel mineNovel = new MineNovel(string2, string3, string4, string5, string6, list2);
        return mineNovel;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MineNovel;
        if (!bl2) {
            return false;
        }
        object = (MineNovel)object;
        Object object2 = this.title;
        String string2 = ((MineNovel)object).title;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.des;
        string2 = ((MineNovel)object).des;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.icUrl;
        string2 = ((MineNovel)object).icUrl;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.deeplink;
        string2 = ((MineNovel)object).deeplink;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.buttonText;
        string2 = ((MineNovel)object).buttonText;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.subItems;
        object = ((MineNovel)object).subItems;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getDes() {
        return this.des;
    }

    public final String getIcUrl() {
        return this.icUrl;
    }

    public final List getSubItems() {
        return this.subItems;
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
        Object object = this.des;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.icUrl;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.deeplink;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.buttonText;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.subItems;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setButtonText(String string2) {
        this.buttonText = string2;
    }

    public final void setDeeplink(String string2) {
        this.deeplink = string2;
    }

    public final void setDes(String string2) {
        this.des = string2;
    }

    public final void setIcUrl(String string2) {
        this.icUrl = string2;
    }

    public final void setSubItems(List list2) {
        this.subItems = list2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        String string2 = this.title;
        String string3 = this.des;
        String string4 = this.icUrl;
        String string5 = this.deeplink;
        String string6 = this.buttonText;
        List list2 = this.subItems;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MineNovel(title=");
        stringBuilder.append(string2);
        stringBuilder.append(", des=");
        stringBuilder.append(string3);
        stringBuilder.append(", icUrl=");
        stringBuilder.append(string4);
        stringBuilder.append(", deeplink=");
        stringBuilder.append(string5);
        stringBuilder.append(", buttonText=");
        stringBuilder.append(string6);
        stringBuilder.append(", subItems=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

