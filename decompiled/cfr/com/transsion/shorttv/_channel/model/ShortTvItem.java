/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.model;

import com.transsion.shorttv._channel.model.ShortTvRangeValue;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvItem
implements Serializable {
    private final String filterType;
    private final List filterValsV2;
    private final ShortTvRangeValue rangeVals;
    private final String showOut;
    private final String title;

    public ShortTvItem(String string2, String string3, String string4, List list2, ShortTvRangeValue shortTvRangeValue) {
        Intrinsics.h(string2, "filterType");
        Intrinsics.h(string3, "title");
        Intrinsics.h(string4, "showOut");
        Intrinsics.h(list2, "filterValsV2");
        this.filterType = string2;
        this.title = string3;
        this.showOut = string4;
        this.filterValsV2 = list2;
        this.rangeVals = shortTvRangeValue;
    }

    public static /* synthetic */ ShortTvItem copy$default(ShortTvItem shortTvItem, String string2, String object, String string3, List object2, ShortTvRangeValue object3, int n8, Object object4) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = shortTvItem.filterType;
        }
        if ((n9 = n8 & 2) != 0) {
            object = shortTvItem.title;
        }
        object4 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = shortTvItem.showOut;
        }
        String string4 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = shortTvItem.filterValsV2;
        }
        List list2 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object3 = shortTvItem.rangeVals;
        }
        ShortTvRangeValue shortTvRangeValue = object3;
        object = shortTvItem;
        string3 = string2;
        object2 = object4;
        object3 = string4;
        object4 = shortTvRangeValue;
        return shortTvItem.copy(string2, (String)object2, string4, list2, shortTvRangeValue);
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

    public final List component4() {
        return this.filterValsV2;
    }

    public final ShortTvRangeValue component5() {
        return this.rangeVals;
    }

    public final ShortTvItem copy(String string2, String string3, String string4, List list2, ShortTvRangeValue shortTvRangeValue) {
        Intrinsics.h(string2, "filterType");
        Intrinsics.h(string3, "title");
        Intrinsics.h(string4, "showOut");
        Intrinsics.h(list2, "filterValsV2");
        ShortTvItem shortTvItem = new ShortTvItem(string2, string3, string4, list2, shortTvRangeValue);
        return shortTvItem;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ShortTvItem;
        if (!bl2) {
            return false;
        }
        object = (ShortTvItem)object;
        Object object2 = this.filterType;
        Object object3 = ((ShortTvItem)object).filterType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((ShortTvItem)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.showOut;
        object3 = ((ShortTvItem)object).showOut;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.filterValsV2;
        object3 = ((ShortTvItem)object).filterValsV2;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.rangeVals;
        object = ((ShortTvItem)object).rangeVals;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getFilterType() {
        return this.filterType;
    }

    public final List getFilterValsV2() {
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
        String string2 = this.filterType;
        int n8 = string2.hashCode() * 31;
        int n9 = this.title.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.showOut.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = ((Object)this.filterValsV2).hashCode();
        n8 = (n8 + n9) * 31;
        ShortTvRangeValue shortTvRangeValue = this.rangeVals;
        if (shortTvRangeValue == null) {
            n9 = 0;
            shortTvRangeValue = null;
        } else {
            n9 = shortTvRangeValue.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.filterType;
        String string3 = this.title;
        String string4 = this.showOut;
        List list2 = this.filterValsV2;
        ShortTvRangeValue shortTvRangeValue = this.rangeVals;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShortTvItem(filterType=");
        stringBuilder.append(string2);
        stringBuilder.append(", title=");
        stringBuilder.append(string3);
        stringBuilder.append(", showOut=");
        stringBuilder.append(string4);
        stringBuilder.append(", filterValsV2=");
        stringBuilder.append(list2);
        stringBuilder.append(", rangeVals=");
        stringBuilder.append(shortTvRangeValue);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

