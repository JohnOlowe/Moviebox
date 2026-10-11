package com.transsion.ad.test.ad_example;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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

/* compiled from: source */
public final class g0 extends u {

    /* renamed from: b  reason: collision with root package name */
    private final e0 f51696b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g0(Context context) {
        super(context);
        Intrinsics.h(context, "context");
        e0 c11 = e0.c(LayoutInflater.from(context), (ViewGroup) null, false);
        Intrinsics.g(c11, "inflate(...)");
        this.f51696b = c11;
    }

    public AdChoicesView a() {
        return null;
    }

    public AdCloseView b() {
        return null;
    }

    public TextView c() {
        return this.f51696b.f62087c;
    }

    public TextView e() {
        return this.f51696b.f62089e;
    }

    public ImageView f() {
        AppCompatImageView appCompatImageView = this.f51696b.f62090f;
        Intrinsics.g(appCompatImageView, "nativeAdIcon");
        return appCompatImageView;
    }

    public MediaView g() {
        MediaView mediaView = this.f51696b.f62091g;
        Intrinsics.g(mediaView, "nativeAdMedia");
        return mediaView;
    }

    public StoreMarkView h() {
        return null;
    }

    public View i() {
        CardView b11 = this.f51696b.getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        return b11;
    }

    public TextView j() {
        return this.f51696b.f62093i;
    }
}
