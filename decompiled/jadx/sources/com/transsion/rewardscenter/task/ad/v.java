package com.transsion.rewardscenter.task.ad;

import androidx.collection.s;
import androidx.compose.foundation.e;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.base.u;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public abstract class v {

    /* compiled from: source */
    public static final class b extends v {

        /* renamed from: a  reason: collision with root package name */
        private final AdTaskState f59997a;

        public b() {
            this((AdTaskState) null, 1, (DefaultConstructorMarker) null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f59997a == ((b) obj).f59997a) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f59997a.hashCode();
        }

        public String toString() {
            AdTaskState adTaskState = this.f59997a;
            return "RewardItem(adTaskState=" + adTaskState + ")";
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ b(AdTaskState adTaskState, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? AdTaskState.NORMAL : adTaskState);
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(AdTaskState adTaskState) {
            super((DefaultConstructorMarker) null);
            Intrinsics.h(adTaskState, "adTaskState");
            this.f59997a = adTaskState;
        }
    }

    public /* synthetic */ v(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private v() {
    }

    /* compiled from: source */
    public static final class a extends v {

        /* renamed from: a  reason: collision with root package name */
        private final BiddingIntermediateMaterialBean f59988a;

        /* renamed from: b  reason: collision with root package name */
        private NativeWrapperAdView f59989b;

        /* renamed from: c  reason: collision with root package name */
        private r f59990c;

        /* renamed from: d  reason: collision with root package name */
        private u f59991d;

        /* renamed from: e  reason: collision with root package name */
        private AdTaskState f59992e;

        /* renamed from: f  reason: collision with root package name */
        private String f59993f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f59994g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f59995h;

        /* renamed from: i  reason: collision with root package name */
        private long f59996i;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ a(com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r11, com.transsion.ad.view.native_ad.NativeWrapperAdView r12, com.transsion.ad.bidding.base.r r13, com.transsion.ad.bidding.base.u r14, com.transsion.rewardscenter.task.ad.AdTaskState r15, java.lang.String r16, boolean r17, boolean r18, long r19, int r21, kotlin.jvm.internal.DefaultConstructorMarker r22) {
            /*
                r10 = this;
                r0 = r21
                r1 = r0 & 2
                r2 = 0
                if (r1 == 0) goto L_0x0009
                r1 = r2
                goto L_0x000a
            L_0x0009:
                r1 = r12
            L_0x000a:
                r3 = r0 & 4
                if (r3 == 0) goto L_0x0010
                r3 = r2
                goto L_0x0011
            L_0x0010:
                r3 = r13
            L_0x0011:
                r4 = r0 & 8
                if (r4 == 0) goto L_0x0016
                goto L_0x0017
            L_0x0016:
                r2 = r14
            L_0x0017:
                r4 = r0 & 16
                if (r4 == 0) goto L_0x001e
                com.transsion.rewardscenter.task.ad.AdTaskState r4 = com.transsion.rewardscenter.task.ad.AdTaskState.NORMAL
                goto L_0x001f
            L_0x001e:
                r4 = r15
            L_0x001f:
                r5 = r0 & 32
                if (r5 == 0) goto L_0x0026
                java.lang.String r5 = ""
                goto L_0x0028
            L_0x0026:
                r5 = r16
            L_0x0028:
                r6 = r0 & 64
                r7 = 0
                if (r6 == 0) goto L_0x002f
                r6 = r7
                goto L_0x0031
            L_0x002f:
                r6 = r17
            L_0x0031:
                r8 = r0 & 128(0x80, float:1.8E-43)
                if (r8 == 0) goto L_0x0036
                goto L_0x0038
            L_0x0036:
                r7 = r18
            L_0x0038:
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto L_0x003f
                r8 = 0
                goto L_0x0041
            L_0x003f:
                r8 = r19
            L_0x0041:
                r12 = r10
                r13 = r11
                r14 = r1
                r15 = r3
                r16 = r2
                r17 = r4
                r18 = r5
                r19 = r6
                r20 = r7
                r21 = r8
                r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenter.task.ad.v.a.<init>(com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean, com.transsion.ad.view.native_ad.NativeWrapperAdView, com.transsion.ad.bidding.base.r, com.transsion.ad.bidding.base.u, com.transsion.rewardscenter.task.ad.AdTaskState, java.lang.String, boolean, boolean, long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        public static /* synthetic */ a b(a aVar, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, NativeWrapperAdView nativeWrapperAdView, r rVar, u uVar, AdTaskState adTaskState, String str, boolean z10, boolean z11, long j11, int i11, Object obj) {
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean2;
            NativeWrapperAdView nativeWrapperAdView2;
            r rVar2;
            u uVar2;
            AdTaskState adTaskState2;
            String str2;
            boolean z12;
            boolean z13;
            long j12;
            a aVar2 = aVar;
            int i12 = i11;
            if ((i12 & 1) != 0) {
                biddingIntermediateMaterialBean2 = aVar2.f59988a;
            } else {
                biddingIntermediateMaterialBean2 = biddingIntermediateMaterialBean;
            }
            if ((i12 & 2) != 0) {
                nativeWrapperAdView2 = aVar2.f59989b;
            } else {
                nativeWrapperAdView2 = nativeWrapperAdView;
            }
            if ((i12 & 4) != 0) {
                rVar2 = aVar2.f59990c;
            } else {
                rVar2 = rVar;
            }
            if ((i12 & 8) != 0) {
                uVar2 = aVar2.f59991d;
            } else {
                uVar2 = uVar;
            }
            if ((i12 & 16) != 0) {
                adTaskState2 = aVar2.f59992e;
            } else {
                adTaskState2 = adTaskState;
            }
            if ((i12 & 32) != 0) {
                str2 = aVar2.f59993f;
            } else {
                str2 = str;
            }
            if ((i12 & 64) != 0) {
                z12 = aVar2.f59994g;
            } else {
                z12 = z10;
            }
            if ((i12 & 128) != 0) {
                z13 = aVar2.f59995h;
            } else {
                z13 = z11;
            }
            if ((i12 & 256) != 0) {
                j12 = aVar2.f59996i;
            } else {
                j12 = j11;
            }
            return aVar.a(biddingIntermediateMaterialBean2, nativeWrapperAdView2, rVar2, uVar2, adTaskState2, str2, z12, z13, j12);
        }

        public final a a(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, NativeWrapperAdView nativeWrapperAdView, r rVar, u uVar, AdTaskState adTaskState, String str, boolean z10, boolean z11, long j11) {
            Intrinsics.h(biddingIntermediateMaterialBean, "adBean");
            AdTaskState adTaskState2 = adTaskState;
            Intrinsics.h(adTaskState2, "adTaskState");
            String str2 = str;
            Intrinsics.h(str2, "packageName");
            return new a(biddingIntermediateMaterialBean, nativeWrapperAdView, rVar, uVar, adTaskState2, str2, z10, z11, j11);
        }

        public final BiddingIntermediateMaterialBean c() {
            return this.f59988a;
        }

        public final r d() {
            return this.f59990c;
        }

        public final AdTaskState e() {
            return this.f59992e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.c(this.f59988a, aVar.f59988a) && Intrinsics.c(this.f59989b, aVar.f59989b) && Intrinsics.c(this.f59990c, aVar.f59990c) && Intrinsics.c(this.f59991d, aVar.f59991d) && this.f59992e == aVar.f59992e && Intrinsics.c(this.f59993f, aVar.f59993f) && this.f59994g == aVar.f59994g && this.f59995h == aVar.f59995h && this.f59996i == aVar.f59996i) {
                return true;
            }
            return false;
        }

        public final boolean f() {
            return this.f59995h;
        }

        public final long g() {
            return this.f59996i;
        }

        public final NativeWrapperAdView h() {
            return this.f59989b;
        }

        public int hashCode() {
            int i11;
            int i12;
            int hashCode = this.f59988a.hashCode() * 31;
            NativeWrapperAdView nativeWrapperAdView = this.f59989b;
            int i13 = 0;
            if (nativeWrapperAdView == null) {
                i11 = 0;
            } else {
                i11 = nativeWrapperAdView.hashCode();
            }
            int i14 = (hashCode + i11) * 31;
            r rVar = this.f59990c;
            if (rVar == null) {
                i12 = 0;
            } else {
                i12 = rVar.hashCode();
            }
            int i15 = (i14 + i12) * 31;
            u uVar = this.f59991d;
            if (uVar != null) {
                i13 = uVar.hashCode();
            }
            return ((((((((((i15 + i13) * 31) + this.f59992e.hashCode()) * 31) + this.f59993f.hashCode()) * 31) + e.a(this.f59994g)) * 31) + e.a(this.f59995h)) * 31) + s.a(this.f59996i);
        }

        public final String i() {
            return this.f59993f;
        }

        public final u j() {
            return this.f59991d;
        }

        public final boolean k() {
            return this.f59994g;
        }

        public final void l(r rVar) {
            this.f59990c = rVar;
        }

        public final void m(AdTaskState adTaskState) {
            Intrinsics.h(adTaskState, "<set-?>");
            this.f59992e = adTaskState;
        }

        public final void n(boolean z10) {
            this.f59995h = z10;
        }

        public final void o(long j11) {
            this.f59996i = j11;
        }

        public final void p(NativeWrapperAdView nativeWrapperAdView) {
            this.f59989b = nativeWrapperAdView;
        }

        public final void q(u uVar) {
            this.f59991d = uVar;
        }

        public String toString() {
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.f59988a;
            NativeWrapperAdView nativeWrapperAdView = this.f59989b;
            r rVar = this.f59990c;
            u uVar = this.f59991d;
            AdTaskState adTaskState = this.f59992e;
            String str = this.f59993f;
            boolean z10 = this.f59994g;
            boolean z11 = this.f59995h;
            long j11 = this.f59996i;
            return "RegularItem(adBean=" + biddingIntermediateMaterialBean + ", nativeAdView=" + nativeWrapperAdView + ", adLayoutProvider=" + rVar + ", sspLayoutProvider=" + uVar + ", adTaskState=" + adTaskState + ", packageName=" + str + ", isPullNewAd=" + z10 + ", bind=" + z11 + ", downloadStartTime=" + j11 + ")";
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, NativeWrapperAdView nativeWrapperAdView, r rVar, u uVar, AdTaskState adTaskState, String str, boolean z10, boolean z11, long j11) {
            super((DefaultConstructorMarker) null);
            Intrinsics.h(biddingIntermediateMaterialBean, "adBean");
            Intrinsics.h(adTaskState, "adTaskState");
            Intrinsics.h(str, "packageName");
            this.f59988a = biddingIntermediateMaterialBean;
            this.f59989b = nativeWrapperAdView;
            this.f59990c = rVar;
            this.f59991d = uVar;
            this.f59992e = adTaskState;
            this.f59993f = str;
            this.f59994g = z10;
            this.f59995h = z11;
            this.f59996i = j11;
        }
    }

    /* compiled from: source */
    public static final class c extends v {

        /* renamed from: a  reason: collision with root package name */
        private final BiddingIntermediateMaterialBean f59998a;

        /* renamed from: b  reason: collision with root package name */
        private NativeWrapperAdView f59999b;

        /* renamed from: c  reason: collision with root package name */
        private r f60000c;

        /* renamed from: d  reason: collision with root package name */
        private u f60001d;

        /* renamed from: e  reason: collision with root package name */
        private AdTaskState f60002e;

        /* renamed from: f  reason: collision with root package name */
        private String f60003f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f60004g;

        /* renamed from: h  reason: collision with root package name */
        private long f60005h;

        /* renamed from: i  reason: collision with root package name */
        private long f60006i;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ c(com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r13, com.transsion.ad.view.native_ad.NativeWrapperAdView r14, com.transsion.ad.bidding.base.r r15, com.transsion.ad.bidding.base.u r16, com.transsion.rewardscenter.task.ad.AdTaskState r17, java.lang.String r18, boolean r19, long r20, long r22, int r24, kotlin.jvm.internal.DefaultConstructorMarker r25) {
            /*
                r12 = this;
                r0 = r24
                r1 = r0 & 2
                r2 = 0
                if (r1 == 0) goto L_0x0009
                r1 = r2
                goto L_0x000a
            L_0x0009:
                r1 = r14
            L_0x000a:
                r3 = r0 & 4
                if (r3 == 0) goto L_0x0010
                r3 = r2
                goto L_0x0011
            L_0x0010:
                r3 = r15
            L_0x0011:
                r4 = r0 & 8
                if (r4 == 0) goto L_0x0016
                goto L_0x0018
            L_0x0016:
                r2 = r16
            L_0x0018:
                r4 = r0 & 16
                if (r4 == 0) goto L_0x001f
                com.transsion.rewardscenter.task.ad.AdTaskState r4 = com.transsion.rewardscenter.task.ad.AdTaskState.NORMAL
                goto L_0x0021
            L_0x001f:
                r4 = r17
            L_0x0021:
                r5 = r0 & 32
                if (r5 == 0) goto L_0x0028
                java.lang.String r5 = ""
                goto L_0x002a
            L_0x0028:
                r5 = r18
            L_0x002a:
                r6 = r0 & 64
                if (r6 == 0) goto L_0x0030
                r6 = 0
                goto L_0x0032
            L_0x0030:
                r6 = r19
            L_0x0032:
                r7 = r0 & 128(0x80, float:1.8E-43)
                r8 = 0
                if (r7 == 0) goto L_0x003a
                r10 = r8
                goto L_0x003c
            L_0x003a:
                r10 = r20
            L_0x003c:
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto L_0x0041
                goto L_0x0043
            L_0x0041:
                r8 = r22
            L_0x0043:
                r14 = r12
                r15 = r13
                r16 = r1
                r17 = r3
                r18 = r2
                r19 = r4
                r20 = r5
                r21 = r6
                r22 = r10
                r24 = r8
                r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r24)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenter.task.ad.v.c.<init>(com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean, com.transsion.ad.view.native_ad.NativeWrapperAdView, com.transsion.ad.bidding.base.r, com.transsion.ad.bidding.base.u, com.transsion.rewardscenter.task.ad.AdTaskState, java.lang.String, boolean, long, long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        public static /* synthetic */ c b(c cVar, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, NativeWrapperAdView nativeWrapperAdView, r rVar, u uVar, AdTaskState adTaskState, String str, boolean z10, long j11, long j12, int i11, Object obj) {
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean2;
            NativeWrapperAdView nativeWrapperAdView2;
            r rVar2;
            u uVar2;
            AdTaskState adTaskState2;
            String str2;
            boolean z11;
            long j13;
            long j14;
            c cVar2 = cVar;
            int i12 = i11;
            if ((i12 & 1) != 0) {
                biddingIntermediateMaterialBean2 = cVar2.f59998a;
            } else {
                biddingIntermediateMaterialBean2 = biddingIntermediateMaterialBean;
            }
            if ((i12 & 2) != 0) {
                nativeWrapperAdView2 = cVar2.f59999b;
            } else {
                nativeWrapperAdView2 = nativeWrapperAdView;
            }
            if ((i12 & 4) != 0) {
                rVar2 = cVar2.f60000c;
            } else {
                rVar2 = rVar;
            }
            if ((i12 & 8) != 0) {
                uVar2 = cVar2.f60001d;
            } else {
                uVar2 = uVar;
            }
            if ((i12 & 16) != 0) {
                adTaskState2 = cVar2.f60002e;
            } else {
                adTaskState2 = adTaskState;
            }
            if ((i12 & 32) != 0) {
                str2 = cVar2.f60003f;
            } else {
                str2 = str;
            }
            if ((i12 & 64) != 0) {
                z11 = cVar2.f60004g;
            } else {
                z11 = z10;
            }
            if ((i12 & 128) != 0) {
                j13 = cVar2.f60005h;
            } else {
                j13 = j11;
            }
            if ((i12 & 256) != 0) {
                j14 = cVar2.f60006i;
            } else {
                j14 = j12;
            }
            return cVar.a(biddingIntermediateMaterialBean2, nativeWrapperAdView2, rVar2, uVar2, adTaskState2, str2, z11, j13, j14);
        }

        public final c a(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, NativeWrapperAdView nativeWrapperAdView, r rVar, u uVar, AdTaskState adTaskState, String str, boolean z10, long j11, long j12) {
            Intrinsics.h(biddingIntermediateMaterialBean, "adBean");
            AdTaskState adTaskState2 = adTaskState;
            Intrinsics.h(adTaskState2, "adTaskState");
            String str2 = str;
            Intrinsics.h(str2, "packageName");
            return new c(biddingIntermediateMaterialBean, nativeWrapperAdView, rVar, uVar, adTaskState2, str2, z10, j11, j12);
        }

        public final BiddingIntermediateMaterialBean c() {
            return this.f59998a;
        }

        public final r d() {
            return this.f60000c;
        }

        public final AdTaskState e() {
            return this.f60002e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.c(this.f59998a, cVar.f59998a) && Intrinsics.c(this.f59999b, cVar.f59999b) && Intrinsics.c(this.f60000c, cVar.f60000c) && Intrinsics.c(this.f60001d, cVar.f60001d) && this.f60002e == cVar.f60002e && Intrinsics.c(this.f60003f, cVar.f60003f) && this.f60004g == cVar.f60004g && this.f60005h == cVar.f60005h && this.f60006i == cVar.f60006i) {
                return true;
            }
            return false;
        }

        public final boolean f() {
            return this.f60004g;
        }

        public final long g() {
            return this.f60006i;
        }

        public final NativeWrapperAdView h() {
            return this.f59999b;
        }

        public int hashCode() {
            int i11;
            int i12;
            int hashCode = this.f59998a.hashCode() * 31;
            NativeWrapperAdView nativeWrapperAdView = this.f59999b;
            int i13 = 0;
            if (nativeWrapperAdView == null) {
                i11 = 0;
            } else {
                i11 = nativeWrapperAdView.hashCode();
            }
            int i14 = (hashCode + i11) * 31;
            r rVar = this.f60000c;
            if (rVar == null) {
                i12 = 0;
            } else {
                i12 = rVar.hashCode();
            }
            int i15 = (i14 + i12) * 31;
            u uVar = this.f60001d;
            if (uVar != null) {
                i13 = uVar.hashCode();
            }
            return ((((((((((i15 + i13) * 31) + this.f60002e.hashCode()) * 31) + this.f60003f.hashCode()) * 31) + e.a(this.f60004g)) * 31) + s.a(this.f60005h)) * 31) + s.a(this.f60006i);
        }

        public final String i() {
            return this.f60003f;
        }

        public final long j() {
            return this.f60005h;
        }

        public final u k() {
            return this.f60001d;
        }

        public final void l(r rVar) {
            this.f60000c = rVar;
        }

        public final void m(AdTaskState adTaskState) {
            Intrinsics.h(adTaskState, "<set-?>");
            this.f60002e = adTaskState;
        }

        public final void n(boolean z10) {
            this.f60004g = z10;
        }

        public final void o(long j11) {
            this.f60006i = j11;
        }

        public final void p(NativeWrapperAdView nativeWrapperAdView) {
            this.f59999b = nativeWrapperAdView;
        }

        public final void q(long j11) {
            this.f60005h = j11;
        }

        public final void r(u uVar) {
            this.f60001d = uVar;
        }

        public String toString() {
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.f59998a;
            NativeWrapperAdView nativeWrapperAdView = this.f59999b;
            r rVar = this.f60000c;
            u uVar = this.f60001d;
            AdTaskState adTaskState = this.f60002e;
            String str = this.f60003f;
            boolean z10 = this.f60004g;
            long j11 = this.f60005h;
            long j12 = this.f60006i;
            return "StageItem(adBean=" + biddingIntermediateMaterialBean + ", nativeAdView=" + nativeWrapperAdView + ", adLayoutProvider=" + rVar + ", sspLayoutProvider=" + uVar + ", adTaskState=" + adTaskState + ", packageName=" + str + ", bind=" + z10 + ", playedTime=" + j11 + ", downloadStartTime=" + j12 + ")";
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, NativeWrapperAdView nativeWrapperAdView, r rVar, u uVar, AdTaskState adTaskState, String str, boolean z10, long j11, long j12) {
            super((DefaultConstructorMarker) null);
            Intrinsics.h(biddingIntermediateMaterialBean, "adBean");
            Intrinsics.h(adTaskState, "adTaskState");
            Intrinsics.h(str, "packageName");
            this.f59998a = biddingIntermediateMaterialBean;
            this.f59999b = nativeWrapperAdView;
            this.f60000c = rVar;
            this.f60001d = uVar;
            this.f60002e = adTaskState;
            this.f60003f = str;
            this.f60004g = z10;
            this.f60005h = j11;
            this.f60006i = j12;
        }
    }
}
