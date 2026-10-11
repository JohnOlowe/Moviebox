/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import androidx.compose.foundation.e;
import com.transsion.moviedetailapi.bean.Pager;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTVRespData {
    private transient boolean isRefresh;
    private List items;
    private Pager pager;

    public ShortTVRespData() {
        this(null, null, false, 7, null);
    }

    public ShortTVRespData(List list2, Pager pager, boolean bl) {
        this.items = list2;
        this.pager = pager;
        this.isRefresh = bl;
    }

    public /* synthetic */ ShortTVRespData(List list2, Pager pager, boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            pager = null;
        }
        if ((n8 &= 4) != 0) {
            bl = false;
        }
        this(list2, pager, bl);
    }

    public static /* synthetic */ ShortTVRespData copy$default(ShortTVRespData shortTVRespData, List list2, Pager pager, boolean bl, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = shortTVRespData.items;
        }
        if ((n9 = n8 & 2) != 0) {
            pager = shortTVRespData.pager;
        }
        if ((n8 &= 4) != 0) {
            bl = shortTVRespData.isRefresh;
        }
        return shortTVRespData.copy(list2, pager, bl);
    }

    public final List component1() {
        return this.items;
    }

    public final Pager component2() {
        return this.pager;
    }

    public final boolean component3() {
        return this.isRefresh;
    }

    public final ShortTVRespData copy(List list2, Pager pager, boolean bl) {
        ShortTVRespData shortTVRespData = new ShortTVRespData(list2, pager, bl);
        return shortTVRespData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ShortTVRespData;
        if (!bl2) {
            return false;
        }
        object = (ShortTVRespData)object;
        Object object2 = this.items;
        Object object3 = ((ShortTVRespData)object).items;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.pager;
        object3 = ((ShortTVRespData)object).pager;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.isRefresh;
        boolean bl3 = ((ShortTVRespData)object).isRefresh;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public final List getItems() {
        return this.items;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public int hashCode() {
        int n8;
        List list2 = this.items;
        int n9 = 0;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        n8 *= 31;
        Pager pager = this.pager;
        if (pager != null) {
            n9 = pager.hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.isRefresh);
        return n8 + n9;
    }

    public final boolean isRefresh() {
        return this.isRefresh;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setPager(Pager pager) {
        this.pager = pager;
    }

    public final void setRefresh(boolean bl) {
        this.isRefresh = bl;
    }

    public String toString() {
        List list2 = this.items;
        Pager pager = this.pager;
        boolean bl = this.isRefresh;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShortTVRespData(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", pager=");
        stringBuilder.append(pager);
        stringBuilder.append(", isRefresh=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

