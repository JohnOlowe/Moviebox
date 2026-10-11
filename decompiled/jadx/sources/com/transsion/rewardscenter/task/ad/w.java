package com.transsion.rewardscenter.task.ad;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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

/* compiled from: source */
public final class w extends u {

    /* renamed from: b  reason: collision with root package name */
    private final k f60007b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public w(Context context) {
        super(context);
        Intrinsics.h(context, "context");
        k c11 = k.c(LayoutInflater.from(context), (ViewGroup) null, false);
        Intrinsics.g(c11, "inflate(...)");
        this.f60007b = c11;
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
        ImageView imageView = this.f60007b.f63986b;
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
        ConstraintLayout b11 = this.f60007b.getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        return b11;
    }

    public TextView j() {
        AppCompatTextView appCompatTextView = this.f60007b.f63987c;
        Intrinsics.g(appCompatTextView, "adTitle");
        return appCompatTextView;
    }
}
