package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0015R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\""}, d2 = {"Lcom/transsion/room/sub/bean/subscription/UgcTrendingHomeBean;", "Landroid/os/Parcelable;", "pager", "Lcom/transsion/room/sub/bean/subscription/PagerTrending;", "items", "", "Lcom/transsion/room/sub/bean/subscription/ItemTrending;", "<init>", "(Lcom/transsion/room/sub/bean/subscription/PagerTrending;Ljava/util/List;)V", "getPager", "()Lcom/transsion/room/sub/bean/subscription/PagerTrending;", "setPager", "(Lcom/transsion/room/sub/bean/subscription/PagerTrending;)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UgcTrendingHomeBean implements Parcelable {
    public static final Parcelable.Creator<UgcTrendingHomeBean> CREATOR = new a();
    private List<ItemTrending> items;
    private PagerTrending pager;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final UgcTrendingHomeBean createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.h(parcel, "parcel");
            PagerTrending createFromParcel = PagerTrending.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList2.add(ItemTrending.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new UgcTrendingHomeBean(createFromParcel, arrayList);
        }

        /* renamed from: b */
        public final UgcTrendingHomeBean[] newArray(int i11) {
            return new UgcTrendingHomeBean[i11];
        }
    }

    public UgcTrendingHomeBean(PagerTrending pagerTrending, List<ItemTrending> list) {
        Intrinsics.h(pagerTrending, "pager");
        this.pager = pagerTrending;
        this.items = list;
    }

    public static /* synthetic */ UgcTrendingHomeBean copy$default(UgcTrendingHomeBean ugcTrendingHomeBean, PagerTrending pagerTrending, List<ItemTrending> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            pagerTrending = ugcTrendingHomeBean.pager;
        }
        if ((i11 & 2) != 0) {
            list = ugcTrendingHomeBean.items;
        }
        return ugcTrendingHomeBean.copy(pagerTrending, list);
    }

    public final PagerTrending component1() {
        return this.pager;
    }

    public final List<ItemTrending> component2() {
        return this.items;
    }

    public final UgcTrendingHomeBean copy(PagerTrending pagerTrending, List<ItemTrending> list) {
        Intrinsics.h(pagerTrending, "pager");
        return new UgcTrendingHomeBean(pagerTrending, list);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UgcTrendingHomeBean)) {
            return false;
        }
        UgcTrendingHomeBean ugcTrendingHomeBean = (UgcTrendingHomeBean) obj;
        if (Intrinsics.c(this.pager, ugcTrendingHomeBean.pager) && Intrinsics.c(this.items, ugcTrendingHomeBean.items)) {
            return true;
        }
        return false;
    }

    public final List<ItemTrending> getItems() {
        return this.items;
    }

    public final PagerTrending getPager() {
        return this.pager;
    }

    public int hashCode() {
        int i11;
        int hashCode = this.pager.hashCode() * 31;
        List<ItemTrending> list = this.items;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        return hashCode + i11;
    }

    public final void setItems(List<ItemTrending> list) {
        this.items = list;
    }

    public final void setPager(PagerTrending pagerTrending) {
        Intrinsics.h(pagerTrending, "<set-?>");
        this.pager = pagerTrending;
    }

    public String toString() {
        PagerTrending pagerTrending = this.pager;
        List<ItemTrending> list = this.items;
        return "UgcTrendingHomeBean(pager=" + pagerTrending + ", items=" + list + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        this.pager.writeToParcel(parcel, i11);
        List<ItemTrending> list = this.items;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (ItemTrending writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i11);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UgcTrendingHomeBean(PagerTrending pagerTrending, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new PagerTrending(false, (String) null, (String) null, 0, 0, 31, (DefaultConstructorMarker) null) : pagerTrending, list);
    }
}
