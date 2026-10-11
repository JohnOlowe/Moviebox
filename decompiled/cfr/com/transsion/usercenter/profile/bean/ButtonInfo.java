/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class ButtonInfo
implements Serializable {
    private String link;
    private String text;
    private String type;

    public ButtonInfo(String string2, String string3, String string4) {
        this.type = string2;
        this.text = string3;
        this.link = string4;
    }

    public static /* synthetic */ ButtonInfo copy$default(ButtonInfo buttonInfo, String string2, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = buttonInfo.type;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = buttonInfo.text;
        }
        if ((n8 &= 4) != 0) {
            string4 = buttonInfo.link;
        }
        return buttonInfo.copy(string2, string3, string4);
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.text;
    }

    public final String component3() {
        return this.link;
    }

    public final ButtonInfo copy(String string2, String string3, String string4) {
        ButtonInfo buttonInfo = new ButtonInfo(string2, string3, string4);
        return buttonInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ButtonInfo;
        if (!bl2) {
            return false;
        }
        object = (ButtonInfo)object;
        String string2 = this.type;
        String string3 = ((ButtonInfo)object).type;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.text;
        string3 = ((ButtonInfo)object).text;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.link;
        object = ((ButtonInfo)object).link;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getText() {
        return this.text;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.type;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.text;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.link;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public final void setLink(String string2) {
        this.link = string2;
    }

    public final void setText(String string2) {
        this.text = string2;
    }

    public final void setType(String string2) {
        this.type = string2;
    }

    public String toString() {
        String string2 = this.type;
        String string3 = this.text;
        String string4 = this.link;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ButtonInfo(type=");
        stringBuilder.append(string2);
        stringBuilder.append(", text=");
        stringBuilder.append(string3);
        stringBuilder.append(", link=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

