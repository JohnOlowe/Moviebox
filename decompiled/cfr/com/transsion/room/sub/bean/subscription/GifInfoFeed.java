/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.GifInfoFeed$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class GifInfoFeed
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String firstFrameUrl;
    private String videoUrl;

    static {
        GifInfoFeed$a gifInfoFeed$a = new GifInfoFeed$a();
        CREATOR = gifInfoFeed$a;
    }

    public GifInfoFeed() {
        this(null, null, 3, null);
    }

    public GifInfoFeed(String string2, String string3) {
        this.videoUrl = string2;
        this.firstFrameUrl = string3;
    }

    public /* synthetic */ GifInfoFeed(String string2, String string3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n8 &= 2) != 0) {
            string3 = null;
        }
        this(string2, string3);
    }

    public static /* synthetic */ GifInfoFeed copy$default(GifInfoFeed gifInfoFeed, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = gifInfoFeed.videoUrl;
        }
        if ((n8 &= 2) != 0) {
            string3 = gifInfoFeed.firstFrameUrl;
        }
        return gifInfoFeed.copy(string2, string3);
    }

    public final String component1() {
        return this.videoUrl;
    }

    public final String component2() {
        return this.firstFrameUrl;
    }

    public final GifInfoFeed copy(String string2, String string3) {
        GifInfoFeed gifInfoFeed = new GifInfoFeed(string2, string3);
        return gifInfoFeed;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof GifInfoFeed;
        if (!bl2) {
            return false;
        }
        object = (GifInfoFeed)object;
        String string2 = this.videoUrl;
        String string3 = ((GifInfoFeed)object).videoUrl;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.firstFrameUrl;
        object = ((GifInfoFeed)object).firstFrameUrl;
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
        int n8;
        String string2 = this.videoUrl;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        String string3 = this.firstFrameUrl;
        if (string3 != null) {
            n9 = string3.hashCode();
        }
        return n8 + n9;
    }

    public final void setFirstFrameUrl(String string2) {
        this.firstFrameUrl = string2;
    }

    public final void setVideoUrl(String string2) {
        this.videoUrl = string2;
    }

    public String toString() {
        String string2 = this.videoUrl;
        String string3 = this.firstFrameUrl;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GifInfoFeed(videoUrl=");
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

