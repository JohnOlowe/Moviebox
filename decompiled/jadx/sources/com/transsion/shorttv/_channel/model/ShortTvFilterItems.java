package com.transsion.shorttv._channel.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/transsion/shorttv/_channel/model/ShortTvFilterItems;", "Ljava/io/Serializable;", "typeList", "", "Lcom/transsion/shorttv/_channel/model/ShortTvChannel;", "<init>", "(Ljava/util/List;)V", "getTypeList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvFilterItems implements Serializable {
    @SerializedName("typeList")
    private final List<ShortTvChannel> typeList;

    public ShortTvFilterItems(List<ShortTvChannel> list) {
        Intrinsics.h(list, "typeList");
        this.typeList = list;
    }

    public static /* synthetic */ ShortTvFilterItems copy$default(ShortTvFilterItems shortTvFilterItems, List<ShortTvChannel> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = shortTvFilterItems.typeList;
        }
        return shortTvFilterItems.copy(list);
    }

    public final List<ShortTvChannel> component1() {
        return this.typeList;
    }

    public final ShortTvFilterItems copy(List<ShortTvChannel> list) {
        Intrinsics.h(list, "typeList");
        return new ShortTvFilterItems(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ShortTvFilterItems) && Intrinsics.c(this.typeList, ((ShortTvFilterItems) obj).typeList)) {
            return true;
        }
        return false;
    }

    public final List<ShortTvChannel> getTypeList() {
        return this.typeList;
    }

    public int hashCode() {
        return this.typeList.hashCode();
    }

    public String toString() {
        List<ShortTvChannel> list = this.typeList;
        return "ShortTvFilterItems(typeList=" + list + ")";
    }
}
