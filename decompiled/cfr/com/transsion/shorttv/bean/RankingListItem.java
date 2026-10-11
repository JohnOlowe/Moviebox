/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv.bean.RankingListItem$a;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RankingListItem
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String ops;
    private List subjects;
    private String title;

    static {
        RankingListItem$a rankingListItem$a = new RankingListItem$a();
        CREATOR = rankingListItem$a;
    }

    public RankingListItem() {
        this(null, null, null, 7, null);
    }

    public RankingListItem(String string2, String string3, List list2) {
        this.title = string2;
        this.ops = string3;
        this.subjects = list2;
    }

    public /* synthetic */ RankingListItem(String string2, String string3, List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = null;
        }
        if ((n8 &= 4) != 0) {
            list2 = null;
        }
        this(string2, string3, list2);
    }

    public static /* synthetic */ RankingListItem copy$default(RankingListItem rankingListItem, String string2, String string3, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = rankingListItem.title;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = rankingListItem.ops;
        }
        if ((n8 &= 4) != 0) {
            list2 = rankingListItem.subjects;
        }
        return rankingListItem.copy(string2, string3, list2);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.ops;
    }

    public final List component3() {
        return this.subjects;
    }

    public final RankingListItem copy(String string2, String string3, List list2) {
        RankingListItem rankingListItem = new RankingListItem(string2, string3, list2);
        return rankingListItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof RankingListItem;
        if (!bl2) {
            return false;
        }
        object = (RankingListItem)object;
        Object object2 = this.title;
        String string2 = ((RankingListItem)object).title;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        string2 = ((RankingListItem)object).ops;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.subjects;
        object = ((RankingListItem)object).subjects;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getOps() {
        return this.ops;
    }

    public final List getSubjects() {
        return this.subjects;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.title;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.ops;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.subjects;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setSubjects(List list2) {
        this.subjects = list2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        String string2 = this.title;
        String string3 = this.ops;
        List list2 = this.subjects;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RankingListItem(title=");
        stringBuilder.append(string2);
        stringBuilder.append(", ops=");
        stringBuilder.append(string3);
        stringBuilder.append(", subjects=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.title;
        parcel.writeString((String)((Object)iterator));
        iterator = this.ops;
        parcel.writeString((String)((Object)iterator));
        iterator = this.subjects;
        if (iterator == null) {
            iterator = null;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                Serializable serializable = (Serializable)iterator.next();
                parcel.writeSerializable(serializable);
            }
        }
    }
}

