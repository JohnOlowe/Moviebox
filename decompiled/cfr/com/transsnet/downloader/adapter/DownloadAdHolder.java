/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.content.Context;
import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.adapter.u0;
import com.transsnet.downloader.adapter.u0$a;
import com.transsnet.downloader.adapter.u0$b;
import cy.b;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

public final class DownloadAdHolder
extends BaseViewHolder
implements u0 {
    private final View a;

    public DownloadAdHolder(View view) {
        Intrinsics.h(view, "view");
        super(view);
        this.a = view;
    }

    public void a(u0$b u0$b) {
        u0$a.b(this, u0$b);
    }

    public void b(int n8, a a9) {
        u0$a.a(this, n8, a9);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(int n8, a object) {
        Throwable throwable2;
        block7: {
            Object object2;
            n8 = object instanceof DownloadBean;
            if (n8 == 0) return;
            try {
                object2 = Result.Companion;
                object = (DownloadBean)object;
                object2 = ((DownloadBean)object).getWrapNativeManager();
            }
            catch (Throwable throwable2) {
                break block7;
            }
            boolean bl = object2 instanceof BiddingNativeManager;
            Object object3 = null;
            if (bl) {
                object2 = (BiddingNativeManager)object2;
            } else {
                n8 = 0;
                object2 = null;
            }
            if (object2 != null) {
                object = this.a;
                int n9 = R$id.flRoot;
                object = ((View)object).findViewById(n9);
                if ((object = (NativeWrapperAdView)object) != null) {
                    object3 = b.a;
                    Object object4 = ((View)object).getContext();
                    String string2 = "getContext(...)";
                    Intrinsics.g(object4, string2);
                    string2 = ((AbsAdBidding)object2).getSceneId();
                    object3 = ((b)object3).a((Context)object4, string2);
                    object4 = ((AbsAdBidding)object2).n0();
                    ((NativeWrapperAdView)object).bindNativeView((BiddingNativeManager)object2, (r)object3, (BiddingIntermediateMaterialBean)object4);
                    object3 = Unit.a;
                }
            }
            Result.constructor-impl(object3);
            return;
        }
        object = Result.Companion;
        Object object5 = ResultKt.a(throwable2);
        Result.constructor-impl(object5);
    }
}

