package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.home.bean.OperateItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/transsion/home/tv/bean/TvChannelRefreshResult;", "Landroid/os/Parcelable;", "list", "", "Lcom/transsion/home/bean/OperateItem;", "hasMore", "", "<init>", "(Ljava/util/List;Z)V", "getList", "()Ljava/util/List;", "getHasMore", "()Z", "component1", "component2", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TvChannelRefreshResult implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<TvChannelRefreshResult> CREATOR = new a();
    private final boolean hasMore;
    private final List<OperateItem> list;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final TvChannelRefreshResult createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            boolean z10 = false;
            for (int i11 = 0; i11 != readInt; i11++) {
                arrayList.add(OperateItem.CREATOR.createFromParcel(parcel));
            }
            if (parcel.readInt() != 0) {
                z10 = true;
            }
            return new TvChannelRefreshResult(arrayList, z10);
        }

        /* renamed from: b */
        public final TvChannelRefreshResult[] newArray(int i11) {
            return new TvChannelRefreshResult[i11];
        }
    }

    public TvChannelRefreshResult(List<OperateItem> list2, boolean z10) {
        Intrinsics.h(list2, "list");
        this.list = list2;
        this.hasMore = z10;
    }

    public static /* synthetic */ TvChannelRefreshResult copy$default(TvChannelRefreshResult tvChannelRefreshResult, List<OperateItem> list2, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list2 = tvChannelRefreshResult.list;
        }
        if ((i11 & 2) != 0) {
            z10 = tvChannelRefreshResult.hasMore;
        }
        return tvChannelRefreshResult.copy(list2, z10);
    }

    public final List<OperateItem> component1() {
        return this.list;
    }

    public final boolean component2() {
        return this.hasMore;
    }

    public final TvChannelRefreshResult copy(List<OperateItem> list2, boolean z10) {
        Intrinsics.h(list2, "list");
        return new TvChannelRefreshResult(list2, z10);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TvChannelRefreshResult)) {
            return false;
        }
        TvChannelRefreshResult tvChannelRefreshResult = (TvChannelRefreshResult) obj;
        if (Intrinsics.c(this.list, tvChannelRefreshResult.list) && this.hasMore == tvChannelRefreshResult.hasMore) {
            return true;
        }
        return false;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List<OperateItem> getList() {
        return this.list;
    }

    public int hashCode() {
        return (this.list.hashCode() * 31) + e.a(this.hasMore);
    }

    public String toString() {
        List<OperateItem> list2 = this.list;
        boolean z10 = this.hasMore;
        return "TvChannelRefreshResult(list=" + list2 + ", hasMore=" + z10 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        List<OperateItem> list2 = this.list;
        parcel.writeInt(list2.size());
        for (OperateItem writeToParcel : list2) {
            writeToParcel.writeToParcel(parcel, i11);
        }
        parcel.writeInt(this.hasMore ? 1 : 0);
    }
}
