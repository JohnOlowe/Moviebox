/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.DisplayMeta;
import com.transsion.home.bean.TrendingRespItem$a;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class TrendingRespItem
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private UGCContent content;
    private DisplayMeta displayMeta;
    private Subject subject;
    private Integer type;

    static {
        TrendingRespItem$a trendingRespItem$a = new TrendingRespItem$a();
        CREATOR = trendingRespItem$a;
        $stable = 8;
    }

    public TrendingRespItem(Integer n8, Subject subject, DisplayMeta displayMeta, UGCContent uGCContent) {
        this.type = n8;
        this.subject = subject;
        this.displayMeta = displayMeta;
        this.content = uGCContent;
    }

    public /* synthetic */ TrendingRespItem(Integer n8, Subject subject, DisplayMeta displayMeta, UGCContent uGCContent, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 8) != 0) {
            uGCContent = null;
        }
        this(n8, subject, displayMeta, uGCContent);
    }

    public static /* synthetic */ TrendingRespItem copy$default(TrendingRespItem trendingRespItem, Integer n8, Subject subject, DisplayMeta displayMeta, UGCContent uGCContent, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = trendingRespItem.type;
        }
        if ((n10 = n9 & 2) != 0) {
            subject = trendingRespItem.subject;
        }
        if ((n10 = n9 & 4) != 0) {
            displayMeta = trendingRespItem.displayMeta;
        }
        if ((n9 &= 8) != 0) {
            uGCContent = trendingRespItem.content;
        }
        return trendingRespItem.copy(n8, subject, displayMeta, uGCContent);
    }

    public final Integer component1() {
        return this.type;
    }

    public final Subject component2() {
        return this.subject;
    }

    public final DisplayMeta component3() {
        return this.displayMeta;
    }

    public final UGCContent component4() {
        return this.content;
    }

    public final TrendingRespItem copy(Integer n8, Subject subject, DisplayMeta displayMeta, UGCContent uGCContent) {
        TrendingRespItem trendingRespItem = new TrendingRespItem(n8, subject, displayMeta, uGCContent);
        return trendingRespItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof TrendingRespItem;
        if (!bl2) {
            return false;
        }
        object = (TrendingRespItem)object;
        Object object2 = this.type;
        Object object3 = ((TrendingRespItem)object).type;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subject;
        object3 = ((TrendingRespItem)object).subject;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.displayMeta;
        object3 = ((TrendingRespItem)object).displayMeta;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.content;
        object = ((TrendingRespItem)object).content;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final UGCContent getContent() {
        return this.content;
    }

    public final DisplayMeta getDisplayMeta() {
        return this.displayMeta;
    }

    public final Subject getSubject() {
        return this.subject;
    }

    public final Integer getType() {
        return this.type;
    }

    public int hashCode() {
        int n8;
        int n9;
        Integer n10 = this.type;
        int n11 = 0;
        if (n10 == null) {
            n9 = 0;
            n10 = null;
        } else {
            n9 = ((Object)n10).hashCode();
        }
        n9 *= 31;
        Object object = this.subject;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.displayMeta;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((DisplayMeta)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.content;
        if (object != null) {
            n11 = ((UGCContent)object).hashCode();
        }
        return n9 + n11;
    }

    public final void setContent(UGCContent uGCContent) {
        this.content = uGCContent;
    }

    public final void setDisplayMeta(DisplayMeta displayMeta) {
        this.displayMeta = displayMeta;
    }

    public final void setSubject(Subject subject) {
        this.subject = subject;
    }

    public final void setType(Integer n8) {
        this.type = n8;
    }

    public String toString() {
        Integer n8 = this.type;
        Subject subject = this.subject;
        DisplayMeta displayMeta = this.displayMeta;
        UGCContent uGCContent = this.content;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TrendingRespItem(type=");
        stringBuilder.append(n8);
        stringBuilder.append(", subject=");
        stringBuilder.append(subject);
        stringBuilder.append(", displayMeta=");
        stringBuilder.append(displayMeta);
        stringBuilder.append(", content=");
        stringBuilder.append(uGCContent);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.type;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = (Integer)object;
            parcel.writeInt(n10);
        }
        object = this.subject;
        parcel.writeSerializable((Serializable)object);
        object = this.displayMeta;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((DisplayMeta)object).writeToParcel(parcel, n8);
        }
        object = this.content;
        parcel.writeParcelable((Parcelable)object, n8);
    }
}

