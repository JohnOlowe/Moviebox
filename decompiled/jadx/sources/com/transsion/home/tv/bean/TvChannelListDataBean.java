package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0013\u0010\u001d\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u001cHÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001cR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0011\u001a\u00020\u0012X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006("}, d2 = {"Lcom/transsion/home/tv/bean/TvChannelListDataBean;", "Landroid/os/Parcelable;", "pager", "Lcom/transsion/home/tv/bean/Pager;", "items", "", "Lcom/transsion/home/tv/bean/TvChannelItem;", "<init>", "(Lcom/transsion/home/tv/bean/Pager;Ljava/util/List;)V", "getPager", "()Lcom/transsion/home/tv/bean/Pager;", "setPager", "(Lcom/transsion/home/tv/bean/Pager;)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "isRefresh", "", "isRefresh$annotations", "()V", "()Z", "setRefresh", "(Z)V", "component1", "component2", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TvChannelListDataBean implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<TvChannelListDataBean> CREATOR = new a();
    private transient boolean isRefresh;
    private List<TvChannelItem> items;
    private Pager pager;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final TvChannelListDataBean createFromParcel(Parcel parcel) {
            Pager pager;
            Intrinsics.h(parcel, "parcel");
            ArrayList arrayList = null;
            if (parcel.readInt() == 0) {
                pager = null;
            } else {
                pager = Pager.CREATOR.createFromParcel(parcel);
            }
            Pager pager2 = pager;
            if (parcel.readInt() != 0) {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList2.add(TvChannelItem.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new TvChannelListDataBean(pager2, arrayList);
        }

        /* renamed from: b */
        public final TvChannelListDataBean[] newArray(int i11) {
            return new TvChannelListDataBean[i11];
        }
    }

    public TvChannelListDataBean(Pager pager2, List<TvChannelItem> list) {
        this.pager = pager2;
        this.items = list;
    }

    public static /* synthetic */ TvChannelListDataBean copy$default(TvChannelListDataBean tvChannelListDataBean, Pager pager2, List<TvChannelItem> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            pager2 = tvChannelListDataBean.pager;
        }
        if ((i11 & 2) != 0) {
            list = tvChannelListDataBean.items;
        }
        return tvChannelListDataBean.copy(pager2, list);
    }

    public final Pager component1() {
        return this.pager;
    }

    public final List<TvChannelItem> component2() {
        return this.items;
    }

    public final TvChannelListDataBean copy(Pager pager2, List<TvChannelItem> list) {
        return new TvChannelListDataBean(pager2, list);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TvChannelListDataBean)) {
            return false;
        }
        TvChannelListDataBean tvChannelListDataBean = (TvChannelListDataBean) obj;
        if (Intrinsics.c(this.pager, tvChannelListDataBean.pager) && Intrinsics.c(this.items, tvChannelListDataBean.items)) {
            return true;
        }
        return false;
    }

    public final List<TvChannelItem> getItems() {
        return this.items;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public int hashCode() {
        int i11;
        Pager pager2 = this.pager;
        int i12 = 0;
        if (pager2 == null) {
            i11 = 0;
        } else {
            i11 = pager2.hashCode();
        }
        int i13 = i11 * 31;
        List<TvChannelItem> list = this.items;
        if (list != null) {
            i12 = list.hashCode();
        }
        return i13 + i12;
    }

    public final boolean isRefresh() {
        return this.isRefresh;
    }

    public final void setItems(List<TvChannelItem> list) {
        this.items = list;
    }

    public final void setPager(Pager pager2) {
        this.pager = pager2;
    }

    public final void setRefresh(boolean z10) {
        this.isRefresh = z10;
    }

    public String toString() {
        Pager pager2 = this.pager;
        List<TvChannelItem> list = this.items;
        return "TvChannelListDataBean(pager=" + pager2 + ", items=" + list + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        Pager pager2 = this.pager;
        if (pager2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            pager2.writeToParcel(parcel, i11);
        }
        List<TvChannelItem> list = this.items;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (TvChannelItem writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i11);
        }
    }

    public static /* synthetic */ void isRefresh$annotations() {
    }
}
