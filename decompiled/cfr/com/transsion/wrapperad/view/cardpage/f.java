/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.cardpage;

import androidx.compose.foundation.e;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class f {
    private final NativeWrapperAdView a;
    private final BiddingIntermediateMaterialBean b;
    private NativeCardPageAdHelper c;
    private boolean d;
    private boolean e;

    public f(NativeWrapperAdView nativeWrapperAdView, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, NativeCardPageAdHelper nativeCardPageAdHelper, boolean bl, boolean bl2) {
        Intrinsics.h(nativeWrapperAdView, "nativeView");
        Intrinsics.h(biddingIntermediateMaterialBean, "adBean");
        this.a = nativeWrapperAdView;
        this.b = biddingIntermediateMaterialBean;
        this.c = nativeCardPageAdHelper;
        this.d = bl;
        this.e = bl2;
    }

    public /* synthetic */ f(NativeWrapperAdView nativeWrapperAdView, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, NativeCardPageAdHelper nativeCardPageAdHelper, boolean bl, boolean bl2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9;
        int n10 = n8 & 4;
        if (n10 != 0) {
            n9 = 0;
            nativeCardPageAdHelper = null;
        }
        NativeCardPageAdHelper nativeCardPageAdHelper2 = nativeCardPageAdHelper;
        n9 = n8 & 8;
        if (n9 != 0) {
            bl = false;
        }
        boolean bl3 = bl;
        n9 = n8 & 0x10;
        if (n9 != 0) {
            bl2 = true;
        }
        this(nativeWrapperAdView, biddingIntermediateMaterialBean, nativeCardPageAdHelper2, bl3, bl2);
    }

    public final BiddingIntermediateMaterialBean a() {
        return this.b;
    }

    public final boolean b() {
        return this.d;
    }

    public final NativeCardPageAdHelper c() {
        return this.c;
    }

    public final NativeWrapperAdView d() {
        return this.a;
    }

    public final boolean e() {
        return this.e;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof f;
        if (!bl2) {
            return false;
        }
        object = (f)object;
        Object object2 = this.a;
        Object object3 = ((f)object).a;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.b;
        object3 = ((f)object).b;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.c;
        object3 = ((f)object).c;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.d;
        boolean bl3 = ((f)object).d;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.e;
        boolean bl4 = ((f)object).e;
        if (bl2 != bl4) {
            return false;
        }
        return bl;
    }

    public final void f(boolean bl) {
        this.d = bl;
    }

    public final void g(NativeCardPageAdHelper nativeCardPageAdHelper) {
        this.c = nativeCardPageAdHelper;
    }

    public final void h(boolean bl) {
        this.e = bl;
    }

    public int hashCode() {
        NativeWrapperAdView nativeWrapperAdView = this.a;
        int n8 = nativeWrapperAdView.hashCode() * 31;
        int n9 = this.b.hashCode();
        n8 = (n8 + n9) * 31;
        NativeCardPageAdHelper nativeCardPageAdHelper = this.c;
        if (nativeCardPageAdHelper == null) {
            n9 = 0;
            nativeCardPageAdHelper = null;
        } else {
            n9 = nativeCardPageAdHelper.hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = androidx.compose.foundation.e.a(this.d);
        n8 = (n8 + n9) * 31;
        n9 = androidx.compose.foundation.e.a(this.e);
        return n8 + n9;
    }

    public String toString() {
        NativeWrapperAdView nativeWrapperAdView = this.a;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.b;
        NativeCardPageAdHelper nativeCardPageAdHelper = this.c;
        boolean bl = this.d;
        boolean bl2 = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NativeCardPageData(nativeView=");
        stringBuilder.append(nativeWrapperAdView);
        stringBuilder.append(", adBean=");
        stringBuilder.append(biddingIntermediateMaterialBean);
        stringBuilder.append(", helper=");
        stringBuilder.append(nativeCardPageAdHelper);
        stringBuilder.append(", bind=");
        stringBuilder.append(bl);
        stringBuilder.append(", showGuide=");
        stringBuilder.append(bl2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

