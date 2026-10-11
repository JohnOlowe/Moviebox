/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.ad.view.ScrollDetectFrameLayout$ScrollDirection;
import com.transsion.ad.view.ScrollDetectFrameLayout$a;
import com.transsion.wrapperad.view.BiddingFloatingIrregularAnimationView;
import com.transsion.wrapperad.view.DownloadTopIrregularView;
import com.transsnet.downloader.fragment.DownloadMainFragment;
import kotlin.jvm.internal.Intrinsics;
import py.w;

public final class DownloadMainFragment$c
implements ScrollDetectFrameLayout$a {
    final /* synthetic */ DownloadMainFragment a;

    DownloadMainFragment$c(DownloadMainFragment downloadMainFragment) {
        this.a = downloadMainFragment;
    }

    public void a() {
        Object object = (w)this.a.getMViewBinding();
        if (object != null && (object = ((w)object).b) != null) {
            ((BiddingFloatingIrregularAnimationView)object).changeState(false);
        }
    }

    public void b() {
        Object object = (w)this.a.getMViewBinding();
        if (object != null && (object = ((w)object).b) != null) {
            boolean bl = true;
            ((BiddingFloatingIrregularAnimationView)object).changeState(bl);
        }
    }

    public void c(float f9, float f10, ScrollDetectFrameLayout$ScrollDirection scrollDetectFrameLayout$ScrollDirection) {
        Intrinsics.h((Object)scrollDetectFrameLayout$ScrollDirection, "direction");
        Object object = (w)this.a.getMViewBinding();
        if (object != null && (object = ((w)object).i) != null) {
            ((DownloadTopIrregularView)object).onScroll(f9, f10, scrollDetectFrameLayout$ScrollDirection);
        }
    }
}

