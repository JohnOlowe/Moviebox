/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.HotWord;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import kotlin.jvm.internal.Intrinsics;

public final class HotWord$a
implements Parcelable.Creator {
    public final HotWord a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        ClassLoader classLoader = HotWord.class.getClassLoader();
        object = (UGCVideoHashTag)((Parcel)object).readParcelable(classLoader);
        HotWord hotWord = new HotWord(string2, string3, (UGCVideoHashTag)object);
        return hotWord;
    }

    public final HotWord[] b(int n8) {
        return new HotWord[n8];
    }
}

