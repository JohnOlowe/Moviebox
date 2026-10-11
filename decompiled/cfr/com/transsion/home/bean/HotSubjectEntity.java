/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.HotSearchKeyWord;
import com.transsion.home.bean.HotSubjectEntity$a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class HotSubjectEntity
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private List everyoneSearch;

    static {
        HotSubjectEntity$a hotSubjectEntity$a = new HotSubjectEntity$a();
        CREATOR = hotSubjectEntity$a;
        $stable = 8;
    }

    public HotSubjectEntity(List list2) {
        this.everyoneSearch = list2;
    }

    public static /* synthetic */ HotSubjectEntity copy$default(HotSubjectEntity hotSubjectEntity, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = hotSubjectEntity.everyoneSearch;
        }
        return hotSubjectEntity.copy(list2);
    }

    public final List component1() {
        return this.everyoneSearch;
    }

    public final HotSubjectEntity copy(List list2) {
        HotSubjectEntity hotSubjectEntity = new HotSubjectEntity(list2);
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
        List list2 = this.everyoneSearch;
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

    public int hashCode() {
        int n8;
        List list2 = this.everyoneSearch;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n8;
    }

    public final void setEveryoneSearch(List list2) {
        this.everyoneSearch = list2;
    }

    public String toString() {
        List list2 = this.everyoneSearch;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HotSubjectEntity(everyoneSearch=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.everyoneSearch;
        if (object == null) {
            n8 = 0;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = object.size();
            parcel.writeInt(n9);
            object = object.iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                HotSearchKeyWord hotSearchKeyWord = (HotSearchKeyWord)object.next();
                hotSearchKeyWord.writeToParcel(parcel, n8);
            }
        }
    }
}

