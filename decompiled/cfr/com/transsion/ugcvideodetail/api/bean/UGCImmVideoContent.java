/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import androidx.compose.foundation.e;
import com.transsion.moviedetailapi.bean.Pager;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCImmVideoContent
implements Serializable {
    private boolean isLoadDown;
    private final List list;
    private Pager pager;

    public UGCImmVideoContent(List list2, boolean bl, Pager pager) {
        Intrinsics.h(list2, "list");
        this.list = list2;
        this.isLoadDown = bl;
        this.pager = pager;
    }

    public /* synthetic */ UGCImmVideoContent(List list2, boolean bl, Pager pager, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            bl = true;
        }
        if ((n8 &= 4) != 0) {
            pager = null;
        }
        this(list2, bl, pager);
    }

    public static /* synthetic */ UGCImmVideoContent copy$default(UGCImmVideoContent uGCImmVideoContent, List list2, boolean bl, Pager pager, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = uGCImmVideoContent.list;
        }
        if ((n9 = n8 & 2) != 0) {
            bl = uGCImmVideoContent.isLoadDown;
        }
        if ((n8 &= 4) != 0) {
            pager = uGCImmVideoContent.pager;
        }
        return uGCImmVideoContent.copy(list2, bl, pager);
    }

    public final List component1() {
        return this.list;
    }

    public final boolean component2() {
        return this.isLoadDown;
    }

    public final Pager component3() {
        return this.pager;
    }

    public final UGCImmVideoContent copy(List list2, boolean bl, Pager pager) {
        Intrinsics.h(list2, "list");
        UGCImmVideoContent uGCImmVideoContent = new UGCImmVideoContent(list2, bl, pager);
        return uGCImmVideoContent;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCImmVideoContent;
        if (!bl2) {
            return false;
        }
        object = (UGCImmVideoContent)object;
        Object object2 = this.list;
        List list2 = ((UGCImmVideoContent)object).list;
        bl2 = Intrinsics.c(object2, list2);
        if (!bl2) {
            return false;
        }
        bl2 = this.isLoadDown;
        boolean bl3 = ((UGCImmVideoContent)object).isLoadDown;
        if (bl2 != bl3) {
            return false;
        }
        object2 = this.pager;
        object = ((UGCImmVideoContent)object).pager;
        boolean bl4 = Intrinsics.c(object2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final List getList() {
        return this.list;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public int hashCode() {
        List list2 = this.list;
        int n8 = ((Object)list2).hashCode() * 31;
        int n9 = e.a(this.isLoadDown);
        n8 = (n8 + n9) * 31;
        Pager pager = this.pager;
        if (pager == null) {
            n9 = 0;
            pager = null;
        } else {
            n9 = pager.hashCode();
        }
        return n8 + n9;
    }

    public final boolean isLoadDown() {
        return this.isLoadDown;
    }

    public final void setLoadDown(boolean bl) {
        this.isLoadDown = bl;
    }

    public final void setPager(Pager pager) {
        this.pager = pager;
    }

    public String toString() {
        List list2 = this.list;
        boolean bl = this.isLoadDown;
        Pager pager = this.pager;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCImmVideoContent(list=");
        stringBuilder.append(list2);
        stringBuilder.append(", isLoadDown=");
        stringBuilder.append(bl);
        stringBuilder.append(", pager=");
        stringBuilder.append(pager);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

