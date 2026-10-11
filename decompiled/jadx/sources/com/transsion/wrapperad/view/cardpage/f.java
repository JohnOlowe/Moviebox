package com.transsion.wrapperad.view.cardpage;

import androidx.compose.foundation.e;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final NativeWrapperAdView f70451a;

    /* renamed from: b  reason: collision with root package name */
    private final BiddingIntermediateMaterialBean f70452b;

    /* renamed from: c  reason: collision with root package name */
    private NativeCardPageAdHelper f70453c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f70454d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f70455e;

    public f(NativeWrapperAdView nativeWrapperAdView, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, NativeCardPageAdHelper nativeCardPageAdHelper, boolean z10, boolean z11) {
        Intrinsics.h(nativeWrapperAdView, "nativeView");
        Intrinsics.h(biddingIntermediateMaterialBean, "adBean");
        this.f70451a = nativeWrapperAdView;
        this.f70452b = biddingIntermediateMaterialBean;
        this.f70453c = nativeCardPageAdHelper;
        this.f70454d = z10;
        this.f70455e = z11;
    }

    public final BiddingIntermediateMaterialBean a() {
        return this.f70452b;
    }

    public final boolean b() {
        return this.f70454d;
    }

    public final NativeCardPageAdHelper c() {
        return this.f70453c;
    }

    public final NativeWrapperAdView d() {
        return this.f70451a;
    }

    public final boolean e() {
        return this.f70455e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (Intrinsics.c(this.f70451a, fVar.f70451a) && Intrinsics.c(this.f70452b, fVar.f70452b) && Intrinsics.c(this.f70453c, fVar.f70453c) && this.f70454d == fVar.f70454d && this.f70455e == fVar.f70455e) {
            return true;
        }
        return false;
    }

    public final void f(boolean z10) {
        this.f70454d = z10;
    }

    public final void g(NativeCardPageAdHelper nativeCardPageAdHelper) {
        this.f70453c = nativeCardPageAdHelper;
    }

    public final void h(boolean z10) {
        this.f70455e = z10;
    }

    public int hashCode() {
        int i11;
        int hashCode = ((this.f70451a.hashCode() * 31) + this.f70452b.hashCode()) * 31;
        NativeCardPageAdHelper nativeCardPageAdHelper = this.f70453c;
        if (nativeCardPageAdHelper == null) {
            i11 = 0;
        } else {
            i11 = nativeCardPageAdHelper.hashCode();
        }
        return ((((hashCode + i11) * 31) + e.a(this.f70454d)) * 31) + e.a(this.f70455e);
    }

    public String toString() {
        NativeWrapperAdView nativeWrapperAdView = this.f70451a;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.f70452b;
        NativeCardPageAdHelper nativeCardPageAdHelper = this.f70453c;
        boolean z10 = this.f70454d;
        boolean z11 = this.f70455e;
        return "NativeCardPageData(nativeView=" + nativeWrapperAdView + ", adBean=" + biddingIntermediateMaterialBean + ", helper=" + nativeCardPageAdHelper + ", bind=" + z10 + ", showGuide=" + z11 + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(NativeWrapperAdView nativeWrapperAdView, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, NativeCardPageAdHelper nativeCardPageAdHelper, boolean z10, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(nativeWrapperAdView, biddingIntermediateMaterialBean, (i11 & 4) != 0 ? null : nativeCardPageAdHelper, (i11 & 8) != 0 ? false : z10, (i11 & 16) != 0 ? true : z11);
    }
}
