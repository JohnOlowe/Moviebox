/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.FeedbackEntity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class FeedbackEntity$a
implements Parcelable.Creator {
    private FeedbackEntity$a() {
    }

    public /* synthetic */ FeedbackEntity$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public FeedbackEntity a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        FeedbackEntity feedbackEntity = new FeedbackEntity(parcel);
        return feedbackEntity;
    }

    public FeedbackEntity[] b(int n8) {
        return new FeedbackEntity[n8];
    }
}

