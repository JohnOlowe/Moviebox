/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.deeplink;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class ILaunchApi$UrlBean
implements Serializable {
    private String url;

    public ILaunchApi$UrlBean(String string2) {
        this.url = string2;
    }

    public static /* synthetic */ ILaunchApi$UrlBean copy$default(ILaunchApi$UrlBean iLaunchApi$UrlBean, String string2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = iLaunchApi$UrlBean.url;
        }
        return iLaunchApi$UrlBean.copy(string2);
    }

    public final String component1() {
        return this.url;
    }

    public final ILaunchApi$UrlBean copy(String string2) {
        ILaunchApi$UrlBean iLaunchApi$UrlBean = new ILaunchApi$UrlBean(string2);
        return iLaunchApi$UrlBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ILaunchApi$UrlBean;
        if (!bl2) {
            return false;
        }
        object = (ILaunchApi$UrlBean)object;
        String string2 = this.url;
        object = ((ILaunchApi$UrlBean)object).url;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int n8;
        String string2 = this.url;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        return n8;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public String toString() {
        String string2 = this.url;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UrlBean(url=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

