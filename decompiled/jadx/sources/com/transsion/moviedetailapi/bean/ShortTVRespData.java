package com.transsion.moviedetailapi.bean;

import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B/\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/transsion/moviedetailapi/bean/ShortTVRespData;", "", "items", "", "Lcom/transsion/moviedetailapi/bean/Subject;", "pager", "Lcom/transsion/moviedetailapi/bean/Pager;", "isRefresh", "", "<init>", "(Ljava/util/List;Lcom/transsion/moviedetailapi/bean/Pager;Z)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getPager", "()Lcom/transsion/moviedetailapi/bean/Pager;", "setPager", "(Lcom/transsion/moviedetailapi/bean/Pager;)V", "()Z", "setRefresh", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "MovieDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ShortTVRespData {
    private transient boolean isRefresh;
    private List<Subject> items;
    private Pager pager;

    public ShortTVRespData() {
        this((List) null, (Pager) null, false, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ShortTVRespData copy$default(ShortTVRespData shortTVRespData, List<Subject> list, Pager pager2, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = shortTVRespData.items;
        }
        if ((i11 & 2) != 0) {
            pager2 = shortTVRespData.pager;
        }
        if ((i11 & 4) != 0) {
            z10 = shortTVRespData.isRefresh;
        }
        return shortTVRespData.copy(list, pager2, z10);
    }

    public final List<Subject> component1() {
        return this.items;
    }

    public final Pager component2() {
        return this.pager;
    }

    public final boolean component3() {
        return this.isRefresh;
    }

    public final ShortTVRespData copy(List<Subject> list, Pager pager2, boolean z10) {
        return new ShortTVRespData(list, pager2, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortTVRespData)) {
            return false;
        }
        ShortTVRespData shortTVRespData = (ShortTVRespData) obj;
        if (Intrinsics.c(this.items, shortTVRespData.items) && Intrinsics.c(this.pager, shortTVRespData.pager) && this.isRefresh == shortTVRespData.isRefresh) {
            return true;
        }
        return false;
    }

    public final List<Subject> getItems() {
        return this.items;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public int hashCode() {
        int i11;
        List<Subject> list = this.items;
        int i12 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i13 = i11 * 31;
        Pager pager2 = this.pager;
        if (pager2 != null) {
            i12 = pager2.hashCode();
        }
        return ((i13 + i12) * 31) + e.a(this.isRefresh);
    }

    public final boolean isRefresh() {
        return this.isRefresh;
    }

    public final void setItems(List<Subject> list) {
        this.items = list;
    }

    public final void setPager(Pager pager2) {
        this.pager = pager2;
    }

    public final void setRefresh(boolean z10) {
        this.isRefresh = z10;
    }

    public String toString() {
        List<Subject> list = this.items;
        Pager pager2 = this.pager;
        boolean z10 = this.isRefresh;
        return "ShortTVRespData(items=" + list + ", pager=" + pager2 + ", isRefresh=" + z10 + ")";
    }

    public ShortTVRespData(List<Subject> list, Pager pager2, boolean z10) {
        this.items = list;
        this.pager = pager2;
        this.isRefresh = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ShortTVRespData(List list, Pager pager2, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : pager2, (i11 & 4) != 0 ? false : z10);
    }
}
