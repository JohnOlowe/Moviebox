/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.HotWord$a;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HotWord
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final UGCVideoHashTag hashTag;
    private final String topicType;
    private final String word;

    static {
        HotWord$a hotWord$a = new HotWord$a();
        CREATOR = hotWord$a;
    }

    public HotWord() {
        this(null, null, null, 7, null);
    }

    public HotWord(String string2, String string3, UGCVideoHashTag uGCVideoHashTag) {
        Intrinsics.h(string2, "topicType");
        Intrinsics.h(string3, "word");
        this.topicType = string2;
        this.word = string3;
        this.hashTag = uGCVideoHashTag;
    }

    public /* synthetic */ HotWord(String string2, String string3, UGCVideoHashTag uGCVideoHashTag, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        String string4 = "";
        if (n9 != 0) {
            string2 = string4;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = string4;
        }
        if ((n8 &= 4) != 0) {
            uGCVideoHashTag = null;
        }
        this(string2, string3, uGCVideoHashTag);
    }

    public static /* synthetic */ HotWord copy$default(HotWord hotWord, String string2, String string3, UGCVideoHashTag uGCVideoHashTag, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = hotWord.topicType;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = hotWord.word;
        }
        if ((n8 &= 4) != 0) {
            uGCVideoHashTag = hotWord.hashTag;
        }
        return hotWord.copy(string2, string3, uGCVideoHashTag);
    }

    public final String component1() {
        return this.topicType;
    }

    public final String component2() {
        return this.word;
    }

    public final UGCVideoHashTag component3() {
        return this.hashTag;
    }

    public final HotWord copy(String string2, String string3, UGCVideoHashTag uGCVideoHashTag) {
        Intrinsics.h(string2, "topicType");
        Intrinsics.h(string3, "word");
        HotWord hotWord = new HotWord(string2, string3, uGCVideoHashTag);
        return hotWord;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof HotWord;
        if (!bl2) {
            return false;
        }
        object = (HotWord)object;
        Object object2 = this.topicType;
        String string2 = ((HotWord)object).topicType;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.word;
        string2 = ((HotWord)object).word;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.hashTag;
        object = ((HotWord)object).hashTag;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final UGCVideoHashTag getHashTag() {
        return this.hashTag;
    }

    public final String getTopicType() {
        return this.topicType;
    }

    public final String getWord() {
        return this.word;
    }

    public int hashCode() {
        String string2 = this.topicType;
        int n8 = string2.hashCode() * 31;
        int n9 = this.word.hashCode();
        n8 = (n8 + n9) * 31;
        UGCVideoHashTag uGCVideoHashTag = this.hashTag;
        if (uGCVideoHashTag == null) {
            n9 = 0;
            uGCVideoHashTag = null;
        } else {
            n9 = uGCVideoHashTag.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.topicType;
        String string3 = this.word;
        UGCVideoHashTag uGCVideoHashTag = this.hashTag;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HotWord(topicType=");
        stringBuilder.append(string2);
        stringBuilder.append(", word=");
        stringBuilder.append(string3);
        stringBuilder.append(", hashTag=");
        stringBuilder.append(uGCVideoHashTag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.topicType;
        parcel.writeString((String)object);
        object = this.word;
        parcel.writeString((String)object);
        object = this.hashTag;
        parcel.writeParcelable((Parcelable)object, n8);
    }
}

