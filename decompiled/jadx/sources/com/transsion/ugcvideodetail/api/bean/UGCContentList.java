package com.transsion.ugcvideodetail.api.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.transsion.moviedetailapi.bean.Pager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0015R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR&\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\""}, d2 = {"Lcom/transsion/ugcvideodetail/api/bean/UGCContentList;", "Landroid/os/Parcelable;", "pager", "Lcom/transsion/moviedetailapi/bean/Pager;", "items", "", "Lcom/transsion/ugcvideodetail/api/bean/UGCContent;", "<init>", "(Lcom/transsion/moviedetailapi/bean/Pager;Ljava/util/List;)V", "getPager", "()Lcom/transsion/moviedetailapi/bean/Pager;", "setPager", "(Lcom/transsion/moviedetailapi/bean/Pager;)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "UGCVideoDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UGCContentList implements Parcelable {
    public static final Parcelable.Creator<UGCContentList> CREATOR = new a();
    @SerializedName("items")
    private List<UGCContent> items;
    @SerializedName("pager")
    private Pager pager;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final UGCContentList createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.h(parcel, "parcel");
            Pager pager = (Pager) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList2.add(UGCContent.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new UGCContentList(pager, arrayList);
        }

        /* renamed from: b */
        public final UGCContentList[] newArray(int i11) {
            return new UGCContentList[i11];
        }
    }

    public UGCContentList() {
        this((Pager) null, (List) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ UGCContentList copy$default(UGCContentList uGCContentList, Pager pager2, List<UGCContent> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            pager2 = uGCContentList.pager;
        }
        if ((i11 & 2) != 0) {
            list = uGCContentList.items;
        }
        return uGCContentList.copy(pager2, list);
    }

    public final Pager component1() {
        return this.pager;
    }

    public final List<UGCContent> component2() {
        return this.items;
    }

    public final UGCContentList copy(Pager pager2, List<UGCContent> list) {
        return new UGCContentList(pager2, list);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UGCContentList)) {
            return false;
        }
        UGCContentList uGCContentList = (UGCContentList) obj;
        if (Intrinsics.c(this.pager, uGCContentList.pager) && Intrinsics.c(this.items, uGCContentList.items)) {
            return true;
        }
        return false;
    }

    public final List<UGCContent> getItems() {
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
        List<UGCContent> list = this.items;
        if (list != null) {
            i12 = list.hashCode();
        }
        return i13 + i12;
    }

    public final void setItems(List<UGCContent> list) {
        this.items = list;
    }

    public final void setPager(Pager pager2) {
        this.pager = pager2;
    }

    public String toString() {
        Pager pager2 = this.pager;
        List<UGCContent> list = this.items;
        return "UGCContentList(pager=" + pager2 + ", items=" + list + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeSerializable(this.pager);
        List<UGCContent> list = this.items;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (UGCContent writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i11);
        }
    }

    public UGCContentList(Pager pager2, List<UGCContent> list) {
        this.pager = pager2;
        this.items = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UGCContentList(Pager pager2, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : pager2, (i11 & 2) != 0 ? null : list);
    }
}
