/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import com.cloud.hisavana.sdk.api.view.AdChoicesView;
import com.cloud.hisavana.sdk.api.view.AdCloseView;
import com.cloud.hisavana.sdk.api.view.MediaView;
import com.cloud.hisavana.sdk.api.view.StoreMarkView;
import com.transsion.ad.bidding.base.u;
import ji.e0;
import kotlin.jvm.internal.Intrinsics;

public final class g0
extends u {
    private final e0 b;

    public g0(Context object) {
        Intrinsics.h(object, "context");
        super((Context)object);
        object = e0.c(LayoutInflater.from((Context)object), null, false);
        Intrinsics.g(object, "inflate(...)");
        this.b = object;
    }

    public AdChoicesView a() {
        return null;
    }

    public AdCloseView b() {
        return null;
    }

    public TextView c() {
        return this.b.c;
    }

    public TextView e() {
        return this.b.e;
    }

    public ImageView f() {
        AppCompatImageView appCompatImageView = this.b.f;
        Intrinsics.g(appCompatImageView, "nativeAdIcon");
        return appCompatImageView;
    }

    public MediaView g() {
        MediaView mediaView = this.b.g;
        Intrinsics.g(mediaView, "nativeAdMedia");
        return mediaView;
    }

    public StoreMarkView h() {
        return null;
    }

    public View i() {
        CardView cardView = this.b.b();
        Intrinsics.g(cardView, "getRoot(...)");
        return cardView;
    }

    public TextView j() {
        return this.b.i;
    }
}

