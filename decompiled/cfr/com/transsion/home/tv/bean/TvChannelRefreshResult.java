/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.tv.bean.TvChannelRefreshResult$a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class TvChannelRefreshResult
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private final boolean hasMore;
    private final List list;

    static {
        TvChannelRefreshResult$a tvChannelRefreshResult$a = new TvChannelRefreshResult$a();
        CREATOR = tvChannelRefreshResult$a;
        $stable = 8;
    }

    public TvChannelRefreshResult(List list2, boolean bl) {
        Intrinsics.h(list2, "list");
        this.list = list2;
        this.hasMore = bl;
    }

    public static /* synthetic */ TvChannelRefreshResult copy$default(TvChannelRefreshResult tvChannelRefreshResult, List list2, boolean bl, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = tvChannelRefreshResult.list;
        }
        if ((n8 &= 2) != 0) {
            bl = tvChannelRefreshResult.hasMore;
        }
        return tvChannelRefreshResult.copy(list2, bl);
    }

    public final List component1() {
        return this.list;
    }

    public final boolean component2() {
        return this.hasMore;
    }

    public final TvChannelRefreshResult copy(List list2, boolean bl) {
        Intrinsics.h(list2, "list");
        TvChannelRefreshResult tvChannelRefreshResult = new TvChannelRefreshResult(list2, bl);
        return tvChannelRefreshResult;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof TvChannelRefreshResult;
        if (!bl2) {
            return false;
        }
        object = (TvChannelRefreshResult)object;
        List list2 = this.list;
        List list3 = ((TvChannelRefreshResult)object).list;
        bl2 = Intrinsics.c(list2, list3);
        if (!bl2) {
            return false;
        }
        bl2 = this.hasMore;
        boolean bl3 = ((TvChannelRefreshResult)object).hasMore;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List getList() {
        return this.list;
    }

    public int hashCode() {
        int n8 = ((Object)this.list).hashCode() * 31;
        int n9 = e.a(this.hasMore);
        return n8 + n9;
    }

    public String toString() {
        List list2 = this.list;
        boolean bl = this.hasMore;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TvChannelRefreshResult(list=");
        stringBuilder.append(list2);
        stringBuilder.append(", hasMore=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.list;
        int n9 = object.size();
        parcel.writeInt(n9);
        object = object.iterator();
        while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            OperateItem operateItem = (OperateItem)object.next();
            operateItem.writeToParcel(parcel, n8);
        }
        n8 = this.hasMore ? 1 : 0;
        parcel.writeInt(n8);
    }
}

