/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.PlayListDeepLink;
import kotlin.jvm.internal.Intrinsics;

public final class PlayListDeepLink$b
implements Parcelable.Creator {
    public final PlayListDeepLink a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        PlayListDeepLink playListDeepLink = new PlayListDeepLink(string2, string3, string4, (String)object);
        return playListDeepLink;
    }

    public final PlayListDeepLink[] b(int n8) {
        return new PlayListDeepLink[n8];
    }
}

