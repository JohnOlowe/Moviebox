/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cloud.hisavana.sdk.api.view.AdChoicesView;
import com.cloud.hisavana.sdk.api.view.AdCloseView;
import com.cloud.hisavana.sdk.api.view.MediaView;
import com.cloud.hisavana.sdk.api.view.StoreMarkView;
import com.transsion.ad.bidding.base.u;
import kotlin.jvm.internal.Intrinsics;
import vp.k;

public final class w
extends u {
    private final k b;

    public w(Context object) {
        Intrinsics.h(object, "context");
        super((Context)object);
        object = k.c(LayoutInflater.from((Context)object), null, false);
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
        return null;
    }

    public TextView e() {
        return null;
    }

    public ImageView f() {
        ImageView imageView = this.b.b;
        Intrinsics.g(imageView, "adIcon");
        return imageView;
    }

    public MediaView g() {
        return null;
    }

    public StoreMarkView h() {
        return null;
    }

    public View i() {
        ConstraintLayout constraintLayout = this.b.b();
        Intrinsics.g(constraintLayout, "getRoot(...)");
        return constraintLayout;
    }

    public TextView j() {
        AppCompatTextView appCompatTextView = this.b.c;
        Intrinsics.g(appCompatTextView, "adTitle");
        return appCompatTextView;
    }
}

