/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class ExplainBean
implements Serializable {
    private final String color;
    private final String deeplink;
    private final String text;
    private final String type;

    public ExplainBean(String string2, String string3, String string4, String string5) {
        this.text = string2;
        this.color = string3;
        this.type = string4;
        this.deeplink = string5;
    }

    public static /* synthetic */ ExplainBean copy$default(ExplainBean explainBean, String string2, String string3, String string4, String string5, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = explainBean.text;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = explainBean.color;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = explainBean.type;
        }
        if ((n8 &= 8) != 0) {
            string5 = explainBean.deeplink;
        }
        return explainBean.copy(string2, string3, string4, string5);
    }

    public final String component1() {
        return this.text;
    }

    public final String component2() {
        return this.color;
    }

    public final String component3() {
        return this.type;
    }

    public final String component4() {
        return this.deeplink;
    }

    public final ExplainBean copy(String string2, String string3, String string4, String string5) {
        ExplainBean explainBean = new ExplainBean(string2, string3, string4, string5);
        return explainBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ExplainBean;
        if (!bl2) {
            return false;
        }
        object = (ExplainBean)object;
        String string2 = this.text;
        String string3 = ((ExplainBean)object).text;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.color;
        string3 = ((ExplainBean)object).color;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.type;
        string3 = ((ExplainBean)object).type;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.deeplink;
        object = ((ExplainBean)object).deeplink;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getColor() {
        return this.color;
    }

    public final String getDeeplink() {
        return this.deeplink;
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
        String string2 = this.text;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.color;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.type;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.deeplink;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.text;
        String string3 = this.color;
        String string4 = this.type;
        String string5 = this.deeplink;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ExplainBean(text=");
        stringBuilder.append(string2);
        stringBuilder.append(", color=");
        stringBuilder.append(string3);
        stringBuilder.append(", type=");
        stringBuilder.append(string4);
        stringBuilder.append(", deeplink=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

