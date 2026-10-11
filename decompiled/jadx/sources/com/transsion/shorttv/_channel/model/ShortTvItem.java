package com.transsion.shorttv._channel.model;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003JC\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/transsion/shorttv/_channel/model/ShortTvItem;", "Ljava/io/Serializable;", "filterType", "", "title", "showOut", "filterValsV2", "", "Lcom/transsion/shorttv/_channel/model/ShortTvFilterVal;", "rangeVals", "Lcom/transsion/shorttv/_channel/model/ShortTvRangeValue;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/transsion/shorttv/_channel/model/ShortTvRangeValue;)V", "getFilterType", "()Ljava/lang/String;", "getTitle", "getShowOut", "getFilterValsV2", "()Ljava/util/List;", "getRangeVals", "()Lcom/transsion/shorttv/_channel/model/ShortTvRangeValue;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvItem implements Serializable {
    @SerializedName("filterType")
    private final String filterType;
    @SerializedName("filterValsV2")
    private final List<ShortTvFilterVal> filterValsV2;
    @SerializedName("rangeVals")
    private final ShortTvRangeValue rangeVals;
    @SerializedName("showOut")
    private final String showOut;
    @SerializedName("title")
    private final String title;

    public ShortTvItem(String str, String str2, String str3, List<ShortTvFilterVal> list, ShortTvRangeValue shortTvRangeValue) {
        Intrinsics.h(str, "filterType");
        Intrinsics.h(str2, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.h(str3, "showOut");
        Intrinsics.h(list, "filterValsV2");
        this.filterType = str;
        this.title = str2;
        this.showOut = str3;
        this.filterValsV2 = list;
        this.rangeVals = shortTvRangeValue;
    }

    public static /* synthetic */ ShortTvItem copy$default(ShortTvItem shortTvItem, String str, String str2, String str3, List<ShortTvFilterVal> list, ShortTvRangeValue shortTvRangeValue, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = shortTvItem.filterType;
        }
        if ((i11 & 2) != 0) {
            str2 = shortTvItem.title;
        }
        String str4 = str2;
        if ((i11 & 4) != 0) {
            str3 = shortTvItem.showOut;
        }
        String str5 = str3;
        if ((i11 & 8) != 0) {
            list = shortTvItem.filterValsV2;
        }
        List<ShortTvFilterVal> list2 = list;
        if ((i11 & 16) != 0) {
            shortTvRangeValue = shortTvItem.rangeVals;
        }
        return shortTvItem.copy(str, str4, str5, list2, shortTvRangeValue);
    }

    public final String component1() {
        return this.filterType;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.showOut;
    }

    public final List<ShortTvFilterVal> component4() {
        return this.filterValsV2;
    }

    public final ShortTvRangeValue component5() {
        return this.rangeVals;
    }

    public final ShortTvItem copy(String str, String str2, String str3, List<ShortTvFilterVal> list, ShortTvRangeValue shortTvRangeValue) {
        Intrinsics.h(str, "filterType");
        Intrinsics.h(str2, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.h(str3, "showOut");
        Intrinsics.h(list, "filterValsV2");
        return new ShortTvItem(str, str2, str3, list, shortTvRangeValue);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortTvItem)) {
            return false;
        }
        ShortTvItem shortTvItem = (ShortTvItem) obj;
        if (Intrinsics.c(this.filterType, shortTvItem.filterType) && Intrinsics.c(this.title, shortTvItem.title) && Intrinsics.c(this.showOut, shortTvItem.showOut) && Intrinsics.c(this.filterValsV2, shortTvItem.filterValsV2) && Intrinsics.c(this.rangeVals, shortTvItem.rangeVals)) {
            return true;
        }
        return false;
    }

    public final String getFilterType() {
        return this.filterType;
    }

    public final List<ShortTvFilterVal> getFilterValsV2() {
        return this.filterValsV2;
    }

    public final ShortTvRangeValue getRangeVals() {
        return this.rangeVals;
    }

    public final String getShowOut() {
        return this.showOut;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i11;
        int hashCode = ((((((this.filterType.hashCode() * 31) + this.title.hashCode()) * 31) + this.showOut.hashCode()) * 31) + this.filterValsV2.hashCode()) * 31;
        ShortTvRangeValue shortTvRangeValue = this.rangeVals;
        if (shortTvRangeValue == null) {
            i11 = 0;
        } else {
            i11 = shortTvRangeValue.hashCode();
        }
        return hashCode + i11;
    }

    public String toString() {
        String str = this.filterType;
        String str2 = this.title;
        String str3 = this.showOut;
        List<ShortTvFilterVal> list = this.filterValsV2;
        ShortTvRangeValue shortTvRangeValue = this.rangeVals;
        return "ShortTvItem(filterType=" + str + ", title=" + str2 + ", showOut=" + str3 + ", filterValsV2=" + list + ", rangeVals=" + shortTvRangeValue + ")";
    }
}
