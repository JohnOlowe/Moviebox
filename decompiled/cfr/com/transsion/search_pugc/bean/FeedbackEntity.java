/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.FeedbackEntity$a;
import kotlin.jvm.internal.Intrinsics;

public final class FeedbackEntity
implements Parcelable {
    public static final FeedbackEntity$a CREATOR;
    private boolean result;

    static {
        FeedbackEntity$a feedbackEntity$a;
        CREATOR = feedbackEntity$a = new FeedbackEntity$a(null);
    }

    public FeedbackEntity() {
    }

    public FeedbackEntity(Parcel parcel) {
        String string2 = "parcel";
        Intrinsics.h(parcel, string2);
        this();
        byte by = parcel.readByte();
        if (by != 0) {
            by = 1;
        } else {
            by = 0;
            parcel = null;
        }
        this.result = by;
    }

    public int describeContents() {
        return 0;
    }

    public final boolean getResult() {
        return this.result;
    }

    public final void setResult(boolean bl) {
        this.result = bl;
    }

    public void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "parcel");
        n8 = this.result ? 1 : 0;
        parcel.writeByte((byte)n8);
    }
}

