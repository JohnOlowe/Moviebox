/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class ExtCaption
implements Serializable {
    private final int delay;
    private final String id;
    private final String lan;
    private final String lanName;
    private final String size;
    private final String url;

    public ExtCaption(String string2, String string3, String string4, String string5, String string6, int n8) {
        Intrinsics.h(string2, "id");
        Intrinsics.h(string3, "lan");
        Intrinsics.h(string4, "lanName");
        Intrinsics.h(string5, "url");
        Intrinsics.h(string6, "size");
        this.id = string2;
        this.lan = string3;
        this.lanName = string4;
        this.url = string5;
        this.size = string6;
        this.delay = n8;
    }

    public static /* synthetic */ ExtCaption copy$default(ExtCaption extCaption, String string2, String object, String string3, String object2, String string4, int n8, int n9, Object object3) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = extCaption.id;
        }
        if ((n10 = n9 & 2) != 0) {
            object = extCaption.lan;
        }
        object3 = object;
        int n11 = n9 & 4;
        if (n11 != 0) {
            string3 = extCaption.lanName;
        }
        String string5 = string3;
        n11 = n9 & 8;
        if (n11 != 0) {
            object2 = extCaption.url;
        }
        String string6 = object2;
        n11 = n9 & 0x10;
        if (n11 != 0) {
            string4 = extCaption.size;
        }
        String string7 = string4;
        n11 = n9 & 0x20;
        if (n11 != 0) {
            n8 = extCaption.delay;
        }
        object = extCaption;
        string3 = string2;
        object2 = object3;
        string4 = string5;
        n10 = n8;
        return extCaption.copy(string2, (String)object3, string5, string6, string7, n8);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.lan;
    }

    public final String component3() {
        return this.lanName;
    }

    public final String component4() {
        return this.url;
    }

    public final String component5() {
        return this.size;
    }

    public final int component6() {
        return this.delay;
    }

    public final ExtCaption copy(String string2, String string3, String string4, String string5, String string6, int n8) {
        Intrinsics.h(string2, "id");
        Intrinsics.h(string3, "lan");
        Intrinsics.h(string4, "lanName");
        Intrinsics.h(string5, "url");
        Intrinsics.h(string6, "size");
        ExtCaption extCaption = new ExtCaption(string2, string3, string4, string5, string6, n8);
        return extCaption;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof ExtCaption;
        if (n8 == 0) {
            return false;
        }
        object = (ExtCaption)object;
        String string2 = this.id;
        String string3 = ((ExtCaption)object).id;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.lan;
        string3 = ((ExtCaption)object).lan;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.lanName;
        string3 = ((ExtCaption)object).lanName;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.url;
        string3 = ((ExtCaption)object).url;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.size;
        string3 = ((ExtCaption)object).size;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.delay;
        int n9 = ((ExtCaption)object).delay;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public final int getDelay() {
        return this.delay;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLan() {
        return this.lan;
    }

    public final String getLanName() {
        return this.lanName;
    }

    public final String getSize() {
        return this.size;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int n8 = this.id.hashCode() * 31;
        int n9 = this.lan.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.lanName.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.url.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.size.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.delay;
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.id;
        String string3 = this.lan;
        String string4 = this.lanName;
        String string5 = this.url;
        String string6 = this.size;
        int n8 = this.delay;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ExtCaption(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", lan=");
        stringBuilder.append(string3);
        stringBuilder.append(", lanName=");
        stringBuilder.append(string4);
        stringBuilder.append(", url=");
        stringBuilder.append(string5);
        stringBuilder.append(", size=");
        stringBuilder.append(string6);
        stringBuilder.append(", delay=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

