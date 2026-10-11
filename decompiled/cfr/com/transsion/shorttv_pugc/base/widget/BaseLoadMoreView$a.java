/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.base.widget.BaseLoadMoreView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import q6.a;

public final class BaseLoadMoreView$a
implements Parcelable.Creator {
    private BaseLoadMoreView$a() {
    }

    public /* synthetic */ BaseLoadMoreView$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public a a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        BaseLoadMoreView baseLoadMoreView = new BaseLoadMoreView(parcel);
        return baseLoadMoreView;
    }

    public a[] b(int n8) {
        return new a[n8];
    }
}

