/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.HotSearchKeyWord$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HotSearchKeyWord
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private String title;

    static {
        HotSearchKeyWord$a hotSearchKeyWord$a = new HotSearchKeyWord$a();
        CREATOR = hotSearchKeyWord$a;
        $stable = 8;
    }

    public HotSearchKeyWord() {
        this(null, 1, null);
    }

    public HotSearchKeyWord(String string2) {
        this.title = string2;
    }

    public /* synthetic */ HotSearchKeyWord(String string2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            string2 = null;
        }
        this(string2);
    }

    public static /* synthetic */ HotSearchKeyWord copy$default(HotSearchKeyWord hotSearchKeyWord, String string2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = hotSearchKeyWord.title;
        }
        return hotSearchKeyWord.copy(string2);
    }

    public final String component1() {
        return this.title;
    }

    public final HotSearchKeyWord copy(String string2) {
        HotSearchKeyWord hotSearchKeyWord = new HotSearchKeyWord(string2);
        return hotSearchKeyWord;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof HotSearchKeyWord;
        if (!bl2) {
            return false;
        }
        object = (HotSearchKeyWord)object;
        String string2 = this.title;
        object = ((HotSearchKeyWord)object).title;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        String string2 = this.title;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        return n8;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        String string2 = this.title;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HotSearchKeyWord(title=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.title;
        parcel.writeString(string2);
    }
}

