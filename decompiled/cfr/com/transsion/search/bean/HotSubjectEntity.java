/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search.bean.HotRankItem;
import com.transsion.search.bean.HotSearchKeyWord;
import com.transsion.search.bean.HotSubjectEntity$a;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class HotSubjectEntity
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List everyoneSearch;
    private List hot;

    static {
        HotSubjectEntity$a hotSubjectEntity$a = new HotSubjectEntity$a();
        CREATOR = hotSubjectEntity$a;
    }

    public HotSubjectEntity(List list2, List list3) {
        this.hot = list2;
        this.everyoneSearch = list3;
    }

    public static /* synthetic */ HotSubjectEntity copy$default(HotSubjectEntity hotSubjectEntity, List list2, List list3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = hotSubjectEntity.hot;
        }
        if ((n8 &= 2) != 0) {
            list3 = hotSubjectEntity.everyoneSearch;
        }
        return hotSubjectEntity.copy(list2, list3);
    }

    public final List component1() {
        return this.hot;
    }

    public final List component2() {
        return this.everyoneSearch;
    }

    public final HotSubjectEntity copy(List list2, List list3) {
        HotSubjectEntity hotSubjectEntity = new HotSubjectEntity(list2, list3);
        return hotSubjectEntity;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof HotSubjectEntity;
        if (!bl2) {
            return false;
        }
        object = (HotSubjectEntity)object;
        List list2 = this.hot;
        List list3 = ((HotSubjectEntity)object).hot;
        bl2 = Intrinsics.c(list2, list3);
        if (!bl2) {
            return false;
        }
        list2 = this.everyoneSearch;
        object = ((HotSubjectEntity)object).everyoneSearch;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getEveryoneSearch() {
        return this.everyoneSearch;
    }

    public final List getHot() {
        return this.hot;
    }

    public int hashCode() {
        int n8;
        List list2 = this.hot;
        int n9 = 0;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        n8 *= 31;
        List list3 = this.everyoneSearch;
        if (list3 != null) {
            n9 = ((Object)list3).hashCode();
        }
        return n8 + n9;
    }

    public final void setEveryoneSearch(List list2) {
        this.everyoneSearch = list2;
    }

    public final void setHot(List list2) {
        this.hot = list2;
    }

    public String toString() {
        List list2 = this.hot;
        List list3 = this.everyoneSearch;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HotSubjectEntity(hot=");
        stringBuilder.append(list2);
        stringBuilder.append(", everyoneSearch=");
        stringBuilder.append(list3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.hot;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = iterator.size();
            parcel.writeInt(n10);
            iterator = iterator.iterator();
            while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                HotRankItem hotRankItem = (HotRankItem)iterator.next();
                hotRankItem.writeToParcel(parcel, n8);
            }
        }
        iterator = this.everyoneSearch;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                HotSearchKeyWord hotSearchKeyWord = (HotSearchKeyWord)iterator.next();
                hotSearchKeyWord.writeToParcel(parcel, n8);
            }
        }
    }
}

