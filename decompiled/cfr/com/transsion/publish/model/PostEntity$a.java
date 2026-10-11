/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.publish.model.PostEntity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PostEntity$a
implements Parcelable.Creator {
    private PostEntity$a() {
    }

    public /* synthetic */ PostEntity$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public PostEntity a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        PostEntity postEntity = new PostEntity(parcel);
        return postEntity;
    }

    public PostEntity[] b(int n8) {
        return new PostEntity[n8];
    }
}

