/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.search.bean.SuggestEntity$a;
import com.transsion.search.bean.VerticalRank;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class SuggestEntity
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private Staff staff;
    private Subject subject;
    private Integer type;
    private VerticalRank verticalRank;
    private String word;

    static {
        SuggestEntity$a suggestEntity$a = new SuggestEntity$a();
        CREATOR = suggestEntity$a;
    }

    public SuggestEntity(Integer n8, String string2, VerticalRank verticalRank, Subject subject, Staff staff) {
        this.type = n8;
        this.word = string2;
        this.verticalRank = verticalRank;
        this.subject = subject;
        this.staff = staff;
    }

    public static /* synthetic */ SuggestEntity copy$default(SuggestEntity suggestEntity, Integer n8, String object, VerticalRank serializable, Subject object2, Staff serializable2, int n9, Object object3) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = suggestEntity.type;
        }
        if ((n10 = n9 & 2) != 0) {
            object = suggestEntity.word;
        }
        object3 = object;
        int n11 = n9 & 4;
        if (n11 != 0) {
            serializable = suggestEntity.verticalRank;
        }
        VerticalRank verticalRank = serializable;
        n11 = n9 & 8;
        if (n11 != 0) {
            object2 = suggestEntity.subject;
        }
        Subject subject = object2;
        n11 = n9 & 0x10;
        if (n11 != 0) {
            serializable2 = suggestEntity.staff;
        }
        Staff staff = serializable2;
        object = suggestEntity;
        serializable = n8;
        object2 = object3;
        serializable2 = verticalRank;
        object3 = staff;
        return suggestEntity.copy(n8, (String)object2, verticalRank, subject, staff);
    }

    public final Integer component1() {
        return this.type;
    }

    public final String component2() {
        return this.word;
    }

    public final VerticalRank component3() {
        return this.verticalRank;
    }

    public final Subject component4() {
        return this.subject;
    }

    public final Staff component5() {
        return this.staff;
    }

    public final SuggestEntity copy(Integer n8, String string2, VerticalRank verticalRank, Subject subject, Staff staff) {
        SuggestEntity suggestEntity = new SuggestEntity(n8, string2, verticalRank, subject, staff);
        return suggestEntity;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SuggestEntity;
        if (!bl2) {
            return false;
        }
        object = (SuggestEntity)object;
        Object object2 = this.type;
        Object object3 = ((SuggestEntity)object).type;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.word;
        object3 = ((SuggestEntity)object).word;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.verticalRank;
        object3 = ((SuggestEntity)object).verticalRank;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subject;
        object3 = ((SuggestEntity)object).subject;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.staff;
        object = ((SuggestEntity)object).staff;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Staff getStaff() {
        return this.staff;
    }

    public final Subject getSubject() {
        return this.subject;
    }

    public final Integer getType() {
        return this.type;
    }

    public final VerticalRank getVerticalRank() {
        return this.verticalRank;
    }

    public final String getWord() {
        return this.word;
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
        Object object = this.word;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.verticalRank;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((VerticalRank)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.subject;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.staff;
        if (object != null) {
            n11 = object.hashCode();
        }
        return n9 + n11;
    }

    public final void setStaff(Staff staff) {
        this.staff = staff;
    }

    public final void setSubject(Subject subject) {
        this.subject = subject;
    }

    public final void setType(Integer n8) {
        this.type = n8;
    }

    public final void setVerticalRank(VerticalRank verticalRank) {
        this.verticalRank = verticalRank;
    }

    public final void setWord(String string2) {
        this.word = string2;
    }

    public String toString() {
        Integer n8 = this.type;
        String string2 = this.word;
        VerticalRank verticalRank = this.verticalRank;
        Subject subject = this.subject;
        Staff staff = this.staff;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SuggestEntity(type=");
        stringBuilder.append(n8);
        stringBuilder.append(", word=");
        stringBuilder.append(string2);
        stringBuilder.append(", verticalRank=");
        stringBuilder.append(verticalRank);
        stringBuilder.append(", subject=");
        stringBuilder.append(subject);
        stringBuilder.append(", staff=");
        stringBuilder.append(staff);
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
        object = this.word;
        parcel.writeString((String)object);
        object = this.verticalRank;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((VerticalRank)object).writeToParcel(parcel, n8);
        }
        Serializable serializable = this.subject;
        parcel.writeSerializable(serializable);
        serializable = this.staff;
        parcel.writeSerializable(serializable);
    }
}

