package com.transsion.publish.api.bean;

import androidx.annotation.Keep;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.room.api.bean.LocationPlace;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/transsion/publish/api/bean/LocationPlaceBean;", "Ljava/io/Serializable;", "items", "", "Lcom/transsion/room/api/bean/LocationPlace;", "pager", "Lcom/transsion/moviedetailapi/bean/Pager;", "<init>", "(Ljava/util/List;Lcom/transsion/moviedetailapi/bean/Pager;)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getPager", "()Lcom/transsion/moviedetailapi/bean/Pager;", "setPager", "(Lcom/transsion/moviedetailapi/bean/Pager;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "PublishApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class LocationPlaceBean implements Serializable {
    private List<LocationPlace> items;
    private Pager pager;

    public LocationPlaceBean(List<LocationPlace> list, Pager pager2) {
        this.items = list;
        this.pager = pager2;
    }

    public static /* synthetic */ LocationPlaceBean copy$default(LocationPlaceBean locationPlaceBean, List<LocationPlace> list, Pager pager2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = locationPlaceBean.items;
        }
        if ((i11 & 2) != 0) {
            pager2 = locationPlaceBean.pager;
        }
        return locationPlaceBean.copy(list, pager2);
    }

    public final List<LocationPlace> component1() {
        return this.items;
    }

    public final Pager component2() {
        return this.pager;
    }

    public final LocationPlaceBean copy(List<LocationPlace> list, Pager pager2) {
        return new LocationPlaceBean(list, pager2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationPlaceBean)) {
            return false;
        }
        LocationPlaceBean locationPlaceBean = (LocationPlaceBean) obj;
        if (Intrinsics.c(this.items, locationPlaceBean.items) && Intrinsics.c(this.pager, locationPlaceBean.pager)) {
            return true;
        }
        return false;
    }

    public final List<LocationPlace> getItems() {
        return this.items;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public int hashCode() {
        int i11;
        List<LocationPlace> list = this.items;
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
        return i13 + i12;
    }

    public final void setItems(List<LocationPlace> list) {
        this.items = list;
    }

    public final void setPager(Pager pager2) {
        this.pager = pager2;
    }

    public String toString() {
        List<LocationPlace> list = this.items;
        Pager pager2 = this.pager;
        return "LocationPlaceBean(items=" + list + ", pager=" + pager2 + ")";
    }
}
