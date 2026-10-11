/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.Gif$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class Gif
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String firstFrameUrl;
    private final String videoUrl;

    static {
        Gif$a gif$a = new Gif$a();
        CREATOR = gif$a;
    }

    public Gif() {
        this(null, null, 3, null);
    }

    public Gif(String string2, String string3) {
        Intrinsics.h(string2, "videoUrl");
        Intrinsics.h(string3, "firstFrameUrl");
        this.videoUrl = string2;
        this.firstFrameUrl = string3;
    }

    public /* synthetic */ Gif(String string2, String string3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        String string4 = "";
        if (n9 != 0) {
            string2 = string4;
        }
        if ((n8 &= 2) != 0) {
            string3 = string4;
        }
        this(string2, string3);
    }

    public static /* synthetic */ Gif copy$default(Gif gif, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = gif.videoUrl;
        }
        if ((n8 &= 2) != 0) {
            string3 = gif.firstFrameUrl;
        }
        return gif.copy(string2, string3);
    }

    public final String component1() {
        return this.videoUrl;
    }

    public final String component2() {
        return this.firstFrameUrl;
    }

    public final Gif copy(String string2, String string3) {
        Intrinsics.h(string2, "videoUrl");
        Intrinsics.h(string3, "firstFrameUrl");
        Gif gif = new Gif(string2, string3);
        return gif;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof Gif;
        if (!bl2) {
            return false;
        }
        object = (Gif)object;
        String string2 = this.videoUrl;
        String string3 = ((Gif)object).videoUrl;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.firstFrameUrl;
        object = ((Gif)object).firstFrameUrl;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getFirstFrameUrl() {
        return this.firstFrameUrl;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        int n8 = this.videoUrl.hashCode() * 31;
        int n9 = this.firstFrameUrl.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.videoUrl;
        String string3 = this.firstFrameUrl;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Gif(videoUrl=");
        stringBuilder.append(string2);
        stringBuilder.append(", firstFrameUrl=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.videoUrl;
        parcel.writeString(string2);
        string2 = this.firstFrameUrl;
        parcel.writeString(string2);
    }
}

