/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.tv.bean.TvChannelLoadMoreResult$a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class TvChannelLoadMoreResult
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private final List appendList;
    private final boolean hasMore;

    static {
        TvChannelLoadMoreResult$a tvChannelLoadMoreResult$a = new TvChannelLoadMoreResult$a();
        CREATOR = tvChannelLoadMoreResult$a;
        $stable = 8;
    }

    public TvChannelLoadMoreResult(List list2, boolean bl) {
        Intrinsics.h(list2, "appendList");
        this.appendList = list2;
        this.hasMore = bl;
    }

    public static /* synthetic */ TvChannelLoadMoreResult copy$default(TvChannelLoadMoreResult tvChannelLoadMoreResult, List list2, boolean bl, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = tvChannelLoadMoreResult.appendList;
        }
        if ((n8 &= 2) != 0) {
            bl = tvChannelLoadMoreResult.hasMore;
        }
        return tvChannelLoadMoreResult.copy(list2, bl);
    }

    public final List component1() {
        return this.appendList;
    }

    public final boolean component2() {
        return this.hasMore;
    }

    public final TvChannelLoadMoreResult copy(List list2, boolean bl) {
        Intrinsics.h(list2, "appendList");
        TvChannelLoadMoreResult tvChannelLoadMoreResult = new TvChannelLoadMoreResult(list2, bl);
        return tvChannelLoadMoreResult;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof TvChannelLoadMoreResult;
        if (!bl2) {
            return false;
        }
        object = (TvChannelLoadMoreResult)object;
        List list2 = this.appendList;
        List list3 = ((TvChannelLoadMoreResult)object).appendList;
        bl2 = Intrinsics.c(list2, list3);
        if (!bl2) {
            return false;
        }
        bl2 = this.hasMore;
        boolean bl3 = ((TvChannelLoadMoreResult)object).hasMore;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public final List getAppendList() {
        return this.appendList;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public int hashCode() {
        int n8 = ((Object)this.appendList).hashCode() * 31;
        int n9 = e.a(this.hasMore);
        return n8 + n9;
    }

    public String toString() {
        List list2 = this.appendList;
        boolean bl = this.hasMore;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TvChannelLoadMoreResult(appendList=");
        stringBuilder.append(list2);
        stringBuilder.append(", hasMore=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.appendList;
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

