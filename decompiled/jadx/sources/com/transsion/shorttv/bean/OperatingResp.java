package com.transsion.shorttv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B;\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J=\u0010#\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0006\u0010$\u001a\u00020%J\u0013\u0010&\u001a\u00020\u00182\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020%HÖ\u0001J\t\u0010*\u001a\u00020\u0006HÖ\u0001J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020%R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\b\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001a\u0010\u0017\u001a\u00020\u0018X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\f¨\u00060"}, d2 = {"Lcom/transsion/shorttv/bean/OperatingResp;", "Landroid/os/Parcelable;", "items", "", "Lcom/transsion/shorttv/bean/OperateItem;", "version", "", "ops", "sourceFrom", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getVersion", "()Ljava/lang/String;", "setVersion", "(Ljava/lang/String;)V", "getOps", "setOps", "getSourceFrom", "setSourceFrom", "isCache", "", "()Z", "setCache", "(Z)V", "banners", "Lcom/transsion/shorttv/bean/BannerData;", "getBanners", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class OperatingResp implements Parcelable {
    public static final Parcelable.Creator<OperatingResp> CREATOR = new a();
    private transient boolean isCache;
    @SerializedName("items")
    private List<OperateItem> items;
    private String ops;
    private transient String sourceFrom;
    private String version;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final OperatingResp createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.h(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList2.add(OperateItem.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new OperatingResp(arrayList, parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final OperatingResp[] newArray(int i11) {
            return new OperatingResp[i11];
        }
    }

    public OperatingResp() {
        this((List) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ OperatingResp copy$default(OperatingResp operatingResp, List<OperateItem> list, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = operatingResp.items;
        }
        if ((i11 & 2) != 0) {
            str = operatingResp.version;
        }
        if ((i11 & 4) != 0) {
            str2 = operatingResp.ops;
        }
        if ((i11 & 8) != 0) {
            str3 = operatingResp.sourceFrom;
        }
        return operatingResp.copy(list, str, str2, str3);
    }

    public final List<OperateItem> component1() {
        return this.items;
    }

    public final String component2() {
        return this.version;
    }

    public final String component3() {
        return this.ops;
    }

    public final String component4() {
        return this.sourceFrom;
    }

    public final OperatingResp copy(List<OperateItem> list, String str, String str2, String str3) {
        Intrinsics.h(str3, "sourceFrom");
        return new OperatingResp(list, str, str2, str3);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OperatingResp)) {
            return false;
        }
        OperatingResp operatingResp = (OperatingResp) obj;
        if (Intrinsics.c(this.items, operatingResp.items) && Intrinsics.c(this.version, operatingResp.version) && Intrinsics.c(this.ops, operatingResp.ops) && Intrinsics.c(this.sourceFrom, operatingResp.sourceFrom)) {
            return true;
        }
        return false;
    }

    public final List<BannerData> getBanners() {
        Object obj;
        List<BannerData> list;
        OperateItem operateItem;
        BannerBean banner;
        List<BannerData> list2 = null;
        try {
            Result.Companion companion = Result.Companion;
            List<OperateItem> list3 = this.items;
            if (list3 == null || (operateItem = list3.get(0)) == null || (banner = operateItem.getBanner()) == null) {
                list = null;
            } else {
                list = banner.getBanners();
            }
            obj = Result.m1constructorimpl(list);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (!Result.m7isFailureimpl(obj)) {
            list2 = obj;
        }
        return list2;
    }

    public final List<OperateItem> getItems() {
        return this.items;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getSourceFrom() {
        return this.sourceFrom;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int i11;
        int i12;
        List<OperateItem> list = this.items;
        int i13 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i14 = i11 * 31;
        String str = this.version;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i15 = (i14 + i12) * 31;
        String str2 = this.ops;
        if (str2 != null) {
            i13 = str2.hashCode();
        }
        return ((i15 + i13) * 31) + this.sourceFrom.hashCode();
    }

    public final boolean isCache() {
        return this.isCache;
    }

    public final void setCache(boolean z10) {
        this.isCache = z10;
    }

    public final void setItems(List<OperateItem> list) {
        this.items = list;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setSourceFrom(String str) {
        Intrinsics.h(str, "<set-?>");
        this.sourceFrom = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        List<OperateItem> list = this.items;
        String str = this.version;
        String str2 = this.ops;
        String str3 = this.sourceFrom;
        return "OperatingResp(items=" + list + ", version=" + str + ", ops=" + str2 + ", sourceFrom=" + str3 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        List<OperateItem> list = this.items;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (OperateItem writeToParcel : list) {
                writeToParcel.writeToParcel(parcel, i11);
            }
        }
        parcel.writeString(this.version);
        parcel.writeString(this.ops);
        parcel.writeString(this.sourceFrom);
    }

    public OperatingResp(List<OperateItem> list, String str, String str2, String str3) {
        Intrinsics.h(str3, "sourceFrom");
        this.items = list;
        this.version = str;
        this.ops = str2;
        this.sourceFrom = str3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OperatingResp(List list, String str, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? "" : str3);
    }
}
