/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import androidx.collection.s;
import androidx.compose.foundation.e;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.base.u;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.rewardscenter.task.ad.AdTaskState;
import com.transsion.rewardscenter.task.ad.v;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class v$a
extends v {
    private final BiddingIntermediateMaterialBean a;
    private NativeWrapperAdView b;
    private r c;
    private u d;
    private AdTaskState e;
    private String f;
    private boolean g;
    private boolean h;
    private long i;

    public v$a(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, NativeWrapperAdView nativeWrapperAdView, r r8, u u8, AdTaskState adTaskState, String string2, boolean bl, boolean bl2, long l8) {
        Intrinsics.h(biddingIntermediateMaterialBean, "adBean");
        Intrinsics.h((Object)adTaskState, "adTaskState");
        Intrinsics.h(string2, "packageName");
        super(null);
        this.a = biddingIntermediateMaterialBean;
        this.b = nativeWrapperAdView;
        this.c = r8;
        this.d = u8;
        this.e = adTaskState;
        this.f = string2;
        this.g = bl;
        this.h = bl2;
        this.i = l8;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ v$a(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, NativeWrapperAdView object, r object2, u object3, AdTaskState object4, String object5, boolean bl, boolean bl2, long l8, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        void var23_25;
        Object r8;
        Object nativeWrapperAdView;
        int n9 = n8;
        int n10 = n8 & 2;
        Object u8 = null;
        if (n10 != 0) {
            n10 = 0;
            nativeWrapperAdView = null;
        } else {
            nativeWrapperAdView = object;
        }
        int n11 = n9 & 4;
        if (n11 != 0) {
            n11 = 0;
            r8 = null;
        } else {
            r8 = object2;
        }
        int n12 = n9 & 8;
        if (n12 == 0) {
            u8 = object3;
        }
        n12 = n9 & 0x10;
        Object adTaskState = n12 != 0 ? AdTaskState.NORMAL : object4;
        int n13 = n9 & 0x20;
        Object object6 = n13 != 0 ? "" : object5;
        int bl3 = n9 & 0x40;
        boolean bl4 = false;
        if (bl3 != 0) {
            boolean bl5 = false;
        } else {
            boolean bl6 = bl;
        }
        int n14 = n9 & 0x80;
        if (n14 == 0) {
            bl4 = bl2;
        }
        long l9 = (n9 &= 0x100) != 0 ? 0L : l8;
        object = this;
        object2 = biddingIntermediateMaterialBean;
        object3 = nativeWrapperAdView;
        object4 = r8;
        object5 = u8;
        this(biddingIntermediateMaterialBean, (NativeWrapperAdView)nativeWrapperAdView, (r)r8, (u)u8, (AdTaskState)((Object)adTaskState), (String)object6, (boolean)var23_25, bl4, l9);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ v$a b(v$a v$a, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, NativeWrapperAdView nativeWrapperAdView, r r8, u u8, AdTaskState adTaskState, String string2, boolean bl, boolean bl2, long l8, int n8, Object object) {
        void var28_33;
        void var27_29;
        v$a v$a2 = v$a;
        int n9 = n8;
        int n10 = n8 & 1;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean2 = n10 != 0 ? v$a.a : biddingIntermediateMaterialBean;
        int n11 = n9 & 2;
        NativeWrapperAdView nativeWrapperAdView2 = n11 != 0 ? v$a2.b : nativeWrapperAdView;
        int n12 = n9 & 4;
        r r9 = n12 != 0 ? v$a2.c : r8;
        int n13 = n9 & 8;
        u u9 = n13 != 0 ? v$a2.d : u8;
        int n14 = n9 & 0x10;
        AdTaskState adTaskState2 = n14 != 0 ? v$a2.e : adTaskState;
        int n15 = n9 & 0x20;
        String string3 = n15 != 0 ? v$a2.f : string2;
        int bl3 = n9 & 0x40;
        if (bl3 != 0) {
            boolean bl4 = v$a2.g;
        } else {
            boolean bl5 = bl;
        }
        int n16 = n9 & 0x80;
        if (n16 != 0) {
            boolean bl6 = v$a2.h;
        } else {
            boolean bl7 = bl2;
        }
        long l9 = (n9 &= 0x100) != 0 ? v$a2.i : l8;
        biddingIntermediateMaterialBean = biddingIntermediateMaterialBean2;
        nativeWrapperAdView = nativeWrapperAdView2;
        r8 = r9;
        u8 = u9;
        adTaskState = adTaskState2;
        string2 = string3;
        bl = var27_29;
        bl2 = var28_33;
        l8 = l9;
        return v$a.a(biddingIntermediateMaterialBean2, nativeWrapperAdView2, r9, u9, adTaskState2, string3, (boolean)var27_29, (boolean)var28_33, l9);
    }

    public final v$a a(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, NativeWrapperAdView nativeWrapperAdView, r r8, u u8, AdTaskState adTaskState, String string2, boolean bl, boolean bl2, long l8) {
        Intrinsics.h(biddingIntermediateMaterialBean, "adBean");
        Intrinsics.h((Object)adTaskState, "adTaskState");
        Intrinsics.h(string2, "packageName");
        v$a v$a = new v$a(biddingIntermediateMaterialBean, nativeWrapperAdView, r8, u8, adTaskState, string2, bl, bl2, l8);
        return v$a;
    }

    public final BiddingIntermediateMaterialBean c() {
        return this.a;
    }

    public final r d() {
        return this.c;
    }

    public final AdTaskState e() {
        return this.e;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof v$a;
        if (!bl2) {
            return false;
        }
        object = (v$a)object;
        Object object2 = this.a;
        Object object3 = ((v$a)object).a;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.b;
        object3 = ((v$a)object).b;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.c;
        object3 = ((v$a)object).c;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.d;
        object3 = ((v$a)object).d;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.e;
        object3 = ((v$a)object).e;
        if (object2 != object3) {
            return false;
        }
        object2 = this.f;
        object3 = ((v$a)object).f;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.g;
        boolean bl3 = ((v$a)object).g;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.h;
        bl3 = ((v$a)object).h;
        if (bl2 != bl3) {
            return false;
        }
        long l8 = this.i;
        long l9 = ((v$a)object).i;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 != false) {
            return false;
        }
        return bl;
    }

    public final boolean f() {
        return this.h;
    }

    public final long g() {
        return this.i;
    }

    public final NativeWrapperAdView h() {
        return this.b;
    }

    public int hashCode() {
        int n8;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.a;
        int n9 = biddingIntermediateMaterialBean.hashCode() * 31;
        Object object = this.b;
        int n10 = 0;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.c;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.d;
        if (object != null) {
            n10 = object.hashCode();
        }
        n9 = (n9 + n10) * 31;
        n8 = ((Object)((Object)this.e)).hashCode();
        n9 = (n9 + n8) * 31;
        n8 = this.f.hashCode();
        n9 = (n9 + n8) * 31;
        n8 = androidx.compose.foundation.e.a(this.g);
        n9 = (n9 + n8) * 31;
        n8 = androidx.compose.foundation.e.a(this.h);
        n9 = (n9 + n8) * 31;
        n8 = s.a(this.i);
        return n9 + n8;
    }

    public final String i() {
        return this.f;
    }

    public final u j() {
        return this.d;
    }

    public final boolean k() {
        return this.g;
    }

    public final void l(r r8) {
        this.c = r8;
    }

    public final void m(AdTaskState adTaskState) {
        Intrinsics.h((Object)adTaskState, "<set-?>");
        this.e = adTaskState;
    }

    public final void n(boolean bl) {
        this.h = bl;
    }

    public final void o(long l8) {
        this.i = l8;
    }

    public final void p(NativeWrapperAdView nativeWrapperAdView) {
        this.b = nativeWrapperAdView;
    }

    public final void q(u u8) {
        this.d = u8;
    }

    public String toString() {
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.a;
        NativeWrapperAdView nativeWrapperAdView = this.b;
        r r8 = this.c;
        u u8 = this.d;
        AdTaskState adTaskState = this.e;
        String string2 = this.f;
        boolean bl = this.g;
        boolean bl2 = this.h;
        long l8 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RegularItem(adBean=");
        stringBuilder.append(biddingIntermediateMaterialBean);
        stringBuilder.append(", nativeAdView=");
        stringBuilder.append(nativeWrapperAdView);
        stringBuilder.append(", adLayoutProvider=");
        stringBuilder.append(r8);
        stringBuilder.append(", sspLayoutProvider=");
        stringBuilder.append(u8);
        stringBuilder.append(", adTaskState=");
        stringBuilder.append((Object)adTaskState);
        stringBuilder.append(", packageName=");
        stringBuilder.append(string2);
        stringBuilder.append(", isPullNewAd=");
        stringBuilder.append(bl);
        stringBuilder.append(", bind=");
        stringBuilder.append(bl2);
        stringBuilder.append(", downloadStartTime=");
        stringBuilder.append(l8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

