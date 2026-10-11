package com.transsion.ad.strategy;

import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.ad.scene.b;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public static final i f51593a = new i();

    private i() {
    }

    public final void a(View view) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (b.f51560a.m()) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }
}
