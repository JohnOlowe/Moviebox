package com.transsion.rewardscenter.redeem;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.rewardscenterapi.LotteryPrize;
import com.transsion.rewardscenterapi.SkuPoint;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public abstract class e {

    /* compiled from: source */
    public static final class a extends e {

        /* renamed from: a  reason: collision with root package name */
        private final LotteryPrize f59874a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f59875b;

        /* renamed from: c  reason: collision with root package name */
        private final SkuPoint f59876c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(LotteryPrize lotteryPrize, boolean z10, SkuPoint skuPoint) {
            super((DefaultConstructorMarker) null);
            Intrinsics.h(lotteryPrize, "lotteryPrize");
            this.f59874a = lotteryPrize;
            this.f59875b = z10;
            this.f59876c = skuPoint;
        }

        public final boolean a() {
            return this.f59875b;
        }

        public final LotteryPrize b() {
            return this.f59874a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.c(this.f59874a, aVar.f59874a) && this.f59875b == aVar.f59875b && Intrinsics.c(this.f59876c, aVar.f59876c)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i11;
            int hashCode = ((this.f59874a.hashCode() * 31) + androidx.compose.foundation.e.a(this.f59875b)) * 31;
            SkuPoint skuPoint = this.f59876c;
            if (skuPoint == null) {
                i11 = 0;
            } else {
                i11 = skuPoint.hashCode();
            }
            return hashCode + i11;
        }

        public String toString() {
            LotteryPrize lotteryPrize = this.f59874a;
            boolean z10 = this.f59875b;
            SkuPoint skuPoint = this.f59876c;
            return "LotteryItem(lotteryPrize=" + lotteryPrize + ", hasPaid=" + z10 + ", skuPoint=" + skuPoint + ")";
        }
    }

    /* compiled from: source */
    public static final class b extends e {

        /* renamed from: a  reason: collision with root package name */
        private final SkuPoint f59877a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f59878b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(SkuPoint skuPoint, boolean z10) {
            super((DefaultConstructorMarker) null);
            Intrinsics.h(skuPoint, "skuPoint");
            this.f59877a = skuPoint;
            this.f59878b = z10;
        }

        public final boolean a() {
            return this.f59878b;
        }

        public final SkuPoint b() {
            return this.f59877a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.c(this.f59877a, bVar.f59877a) && this.f59878b == bVar.f59878b) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (this.f59877a.hashCode() * 31) + androidx.compose.foundation.e.a(this.f59878b);
        }

        public String toString() {
            SkuPoint skuPoint = this.f59877a;
            boolean z10 = this.f59878b;
            return "SkuItem(skuPoint=" + skuPoint + ", hasPaid=" + z10 + ")";
        }
    }

    /* compiled from: source */
    public static final class c extends e {

        /* renamed from: a  reason: collision with root package name */
        private final String f59879a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super((DefaultConstructorMarker) null);
            Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
            this.f59879a = str;
        }

        public final String a() {
            return this.f59879a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && Intrinsics.c(this.f59879a, ((c) obj).f59879a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f59879a.hashCode();
        }

        public String toString() {
            String str = this.f59879a;
            return "TitleItem(title=" + str + ")";
        }
    }

    public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private e() {
    }
}
