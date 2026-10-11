/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.data;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PageListData {
    private List h5Pages;
    private Map localH5Pages;
    private String version;

    public PageListData() {
        this(null, null, null, 7, null);
    }

    public PageListData(String string2, List list2, Map map2) {
        Intrinsics.h(map2, "localH5Pages");
        this.version = string2;
        this.h5Pages = list2;
        this.localH5Pages = map2;
    }

    public /* synthetic */ PageListData(String string2, List list2, Map map2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            list2 = null;
        }
        if ((n8 &= 4) != 0) {
        }
        this(string2, list2, map2);
    }

    public static /* synthetic */ PageListData copy$default(PageListData pageListData, String string2, List list2, Map map2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = pageListData.version;
        }
        if ((n9 = n8 & 2) != 0) {
            list2 = pageListData.h5Pages;
        }
        if ((n8 &= 4) != 0) {
            map2 = pageListData.localH5Pages;
        }
        return pageListData.copy(string2, list2, map2);
    }

    public final String component1() {
        return this.version;
    }

    public final List component2() {
        return this.h5Pages;
    }

    public final Map component3() {
        return this.localH5Pages;
    }

    public final PageListData copy(String string2, List list2, Map map2) {
        Intrinsics.h(map2, "localH5Pages");
        PageListData pageListData = new PageListData(string2, list2, map2);
        return pageListData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PageListData;
        if (!bl2) {
            return false;
        }
        object = (PageListData)object;
        Object object2 = this.version;
        Object object3 = ((PageListData)object).version;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.h5Pages;
        object3 = ((PageListData)object).h5Pages;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.localH5Pages;
        object = ((PageListData)object).localH5Pages;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getH5Pages() {
        return this.h5Pages;
    }

    public final Map getLocalH5Pages() {
        return this.localH5Pages;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int n8;
        String string2 = this.version;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        List list2 = this.h5Pages;
        if (list2 != null) {
            n9 = ((Object)list2).hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = ((Object)this.localH5Pages).hashCode();
        return n8 + n9;
    }

    public final void setH5Pages(List list2) {
        this.h5Pages = list2;
    }

    public final void setLocalH5Pages(Map map2) {
        Intrinsics.h(map2, "<set-?>");
        this.localH5Pages = map2;
    }

    public final void setVersion(String string2) {
        this.version = string2;
    }

    public String toString() {
        String string2 = this.version;
        List list2 = this.h5Pages;
        Map map2 = this.localH5Pages;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PageListData(version=");
        stringBuilder.append(string2);
        stringBuilder.append(", h5Pages=");
        stringBuilder.append(list2);
        stringBuilder.append(", localH5Pages=");
        stringBuilder.append(map2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

