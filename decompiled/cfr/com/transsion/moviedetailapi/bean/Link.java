/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class Link
implements Serializable {
    private String btn;
    private String deeplink;
    private String icon;
    private String image;
    private String title;
    private String url;

    public Link(String string2, String string3, String string4, String string5, String string6, String string7) {
        this.url = string2;
        this.deeplink = string3;
        this.icon = string4;
        this.title = string5;
        this.btn = string6;
        this.image = string7;
    }

    public static /* synthetic */ Link copy$default(Link link, String string2, String object, String string3, String object2, String string4, String string5, int n8, Object object3) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = link.url;
        }
        if ((n9 = n8 & 2) != 0) {
            object = link.deeplink;
        }
        object3 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = link.icon;
        }
        String string6 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = link.title;
        }
        String string7 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string4 = link.btn;
        }
        String string8 = string4;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            string5 = link.image;
        }
        String string9 = string5;
        object = link;
        string3 = string2;
        object2 = object3;
        string4 = string6;
        string5 = string7;
        object3 = string9;
        return link.copy(string2, (String)object2, string6, string7, string8, string9);
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.deeplink;
    }

    public final String component3() {
        return this.icon;
    }

    public final String component4() {
        return this.title;
    }

    public final String component5() {
        return this.btn;
    }

    public final String component6() {
        return this.image;
    }

    public final Link copy(String string2, String string3, String string4, String string5, String string6, String string7) {
        Link link = new Link(string2, string3, string4, string5, string6, string7);
        return link;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof Link;
        if (!bl2) {
            return false;
        }
        object = (Link)object;
        String string2 = this.url;
        String string3 = ((Link)object).url;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.deeplink;
        string3 = ((Link)object).deeplink;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.icon;
        string3 = ((Link)object).icon;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.title;
        string3 = ((Link)object).title;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.btn;
        string3 = ((Link)object).btn;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.image;
        object = ((Link)object).image;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getBtn() {
        return this.btn;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.url;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.deeplink;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.icon;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.title;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.btn;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.image;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public final void setBtn(String string2) {
        this.btn = string2;
    }

    public final void setDeeplink(String string2) {
        this.deeplink = string2;
    }

    public final void setIcon(String string2) {
        this.icon = string2;
    }

    public final void setImage(String string2) {
        this.image = string2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public String toString() {
        String string2 = this.url;
        String string3 = this.deeplink;
        String string4 = this.icon;
        String string5 = this.title;
        String string6 = this.btn;
        String string7 = this.image;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Link(url=");
        stringBuilder.append(string2);
        stringBuilder.append(", deeplink=");
        stringBuilder.append(string3);
        stringBuilder.append(", icon=");
        stringBuilder.append(string4);
        stringBuilder.append(", title=");
        stringBuilder.append(string5);
        stringBuilder.append(", btn=");
        stringBuilder.append(string6);
        stringBuilder.append(", image=");
        stringBuilder.append(string7);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

