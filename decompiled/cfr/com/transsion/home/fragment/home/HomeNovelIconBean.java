/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HomeNovelIconBean {
    public static final int $stable;
    private final String deeplink;
    private final String icUrl;

    public HomeNovelIconBean() {
        this(null, null, 3, null);
    }

    public HomeNovelIconBean(String string2, String string3) {
        this.icUrl = string2;
        this.deeplink = string3;
    }

    public /* synthetic */ HomeNovelIconBean(String string2, String string3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n8 &= 2) != 0) {
            string3 = null;
        }
        this(string2, string3);
    }

    public static /* synthetic */ HomeNovelIconBean copy$default(HomeNovelIconBean homeNovelIconBean, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = homeNovelIconBean.icUrl;
        }
        if ((n8 &= 2) != 0) {
            string3 = homeNovelIconBean.deeplink;
        }
        return homeNovelIconBean.copy(string2, string3);
    }

    public final String component1() {
        return this.icUrl;
    }

    public final String component2() {
        return this.deeplink;
    }

    public final HomeNovelIconBean copy(String string2, String string3) {
        HomeNovelIconBean homeNovelIconBean = new HomeNovelIconBean(string2, string3);
        return homeNovelIconBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof HomeNovelIconBean;
        if (!bl2) {
            return false;
        }
        object = (HomeNovelIconBean)object;
        String string2 = this.icUrl;
        String string3 = ((HomeNovelIconBean)object).icUrl;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.deeplink;
        object = ((HomeNovelIconBean)object).deeplink;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getIcUrl() {
        return this.icUrl;
    }

    public int hashCode() {
        int n8;
        String string2 = this.icUrl;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        String string3 = this.deeplink;
        if (string3 != null) {
            n9 = string3.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.icUrl;
        String string3 = this.deeplink;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HomeNovelIconBean(icUrl=");
        stringBuilder.append(string2);
        stringBuilder.append(", deeplink=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

