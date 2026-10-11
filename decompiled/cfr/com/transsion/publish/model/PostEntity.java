/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.publish.model.PostEntity$a;
import kotlin.jvm.internal.Intrinsics;

public final class PostEntity
implements Parcelable {
    public static final PostEntity$a CREATOR;
    private Integer count;
    private boolean success;

    static {
        PostEntity$a postEntity$a;
        CREATOR = postEntity$a = new PostEntity$a(null);
    }

    public PostEntity() {
        Integer n8;
        this.count = n8 = Integer.valueOf(0);
    }

    public PostEntity(Parcel object) {
        String string2 = "parcel";
        Intrinsics.h(object, string2);
        this();
        byte by = ((Parcel)object).readByte();
        if (by != 0) {
            by = 1;
        } else {
            by = 0;
            string2 = null;
        }
        this.success = by;
        this.count = object = Integer.valueOf(((Parcel)object).readInt());
    }

    public int describeContents() {
        return 0;
    }

    public final Integer getCount() {
        return this.count;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final void setCount(Integer n8) {
        this.count = n8;
    }

    public final void setSuccess(boolean bl) {
        this.success = bl;
    }

    public void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "parcel");
        n8 = this.success ? 1 : 0;
        parcel.writeByte((byte)n8);
    }
}

