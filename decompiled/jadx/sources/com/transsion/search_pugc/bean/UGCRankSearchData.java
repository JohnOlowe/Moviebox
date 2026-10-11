package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\fHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fR\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/transsion/search_pugc/bean/UGCRankSearchData;", "Landroid/os/Parcelable;", "hotRanks", "", "Lcom/transsion/search_pugc/bean/HotRank;", "<init>", "(Ljava/util/List;)V", "getHotRanks", "()Ljava/util/List;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UGCRankSearchData implements Parcelable {
    public static final Parcelable.Creator<UGCRankSearchData> CREATOR = new a();
    @SerializedName("hotRanks")
    private final List<HotRank> hotRanks;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final UGCRankSearchData createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i11 = 0; i11 != readInt; i11++) {
                arrayList.add(HotRank.CREATOR.createFromParcel(parcel));
            }
            return new UGCRankSearchData(arrayList);
        }

        /* renamed from: b */
        public final UGCRankSearchData[] newArray(int i11) {
            return new UGCRankSearchData[i11];
        }
    }

    public UGCRankSearchData() {
        this((List) null, 1, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ UGCRankSearchData copy$default(UGCRankSearchData uGCRankSearchData, List<HotRank> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = uGCRankSearchData.hotRanks;
        }
        return uGCRankSearchData.copy(list);
    }

    public final List<HotRank> component1() {
        return this.hotRanks;
    }

    public final UGCRankSearchData copy(List<HotRank> list) {
        Intrinsics.h(list, "hotRanks");
        return new UGCRankSearchData(list);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof UGCRankSearchData) && Intrinsics.c(this.hotRanks, ((UGCRankSearchData) obj).hotRanks)) {
            return true;
        }
        return false;
    }

    public final List<HotRank> getHotRanks() {
        return this.hotRanks;
    }

    public int hashCode() {
        return this.hotRanks.hashCode();
    }

    public String toString() {
        List<HotRank> list = this.hotRanks;
        return "UGCRankSearchData(hotRanks=" + list + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        List<HotRank> list = this.hotRanks;
        parcel.writeInt(list.size());
        for (HotRank writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i11);
        }
    }

    public UGCRankSearchData(List<HotRank> list) {
        Intrinsics.h(list, "hotRanks");
        this.hotRanks = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UGCRankSearchData(List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? CollectionsKt.l() : list);
    }
}
