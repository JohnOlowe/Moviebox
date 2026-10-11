package com.transsion.member.promotion;

import androidx.collection.s;
import com.transsion.memberapi.SkuPromotionDto;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.g;
import zg.c;

/* compiled from: source */
public final class SkuPromotionRepository {

    /* renamed from: b  reason: collision with root package name */
    private static final b f55582b = new b((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    public static final int f55583c = 8;

    /* renamed from: d  reason: collision with root package name */
    private static final kotlinx.coroutines.sync.a f55584d = g.b(false, 1, (Object) null);

    /* renamed from: e  reason: collision with root package name */
    private static volatile a f55585e;

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f55586a = LazyKt.b(new w());

    /* compiled from: source */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f55587a;

        /* renamed from: b  reason: collision with root package name */
        private final SkuPromotionDto f55588b;

        /* renamed from: c  reason: collision with root package name */
        private final long f55589c;

        public a(String str, SkuPromotionDto skuPromotionDto, long j11) {
            Intrinsics.h(str, "host");
            Intrinsics.h(skuPromotionDto, "promotion");
            this.f55587a = str;
            this.f55588b = skuPromotionDto;
            this.f55589c = j11;
        }

        public final long a() {
            return this.f55589c;
        }

        public final String b() {
            return this.f55587a;
        }

        public final SkuPromotionDto c() {
            return this.f55588b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.c(this.f55587a, aVar.f55587a) && Intrinsics.c(this.f55588b, aVar.f55588b) && this.f55589c == aVar.f55589c) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (((this.f55587a.hashCode() * 31) + this.f55588b.hashCode()) * 31) + s.a(this.f55589c);
        }

        public String toString() {
            String str = this.f55587a;
            SkuPromotionDto skuPromotionDto = this.f55588b;
            long j11 = this.f55589c;
            return "CacheEntry(host=" + str + ", promotion=" + skuPromotionDto + ", cachedAtElapsedRealtime=" + j11 + ")";
        }
    }

    /* compiled from: source */
    private static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* access modifiers changed from: private */
    public final vm.a c() {
        return (vm.a) this.f55586a.getValue();
    }

    private final SkuPromotionDto e(String str, long j11) {
        a aVar = f55585e;
        if (aVar == null) {
            return null;
        }
        long a11 = j11 - aVar.a();
        if (!Intrinsics.c(aVar.b(), str) || 0 > a11 || a11 >= 600000) {
            return null;
        }
        return aVar.c();
    }

    /* access modifiers changed from: private */
    public static final vm.a f() {
        return (vm.a) c.f2522e.a().h(vm.a.class);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x007b A[Catch:{ all -> 0x008c }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x007d A[Catch:{ all -> 0x008c }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00b0 A[Catch:{ all -> 0x0036 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d(kotlin.coroutines.Continuation r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.transsion.member.promotion.SkuPromotionRepository$getPromotion$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.transsion.member.promotion.SkuPromotionRepository$getPromotion$1 r0 = (com.transsion.member.promotion.SkuPromotionRepository$getPromotion$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.member.promotion.SkuPromotionRepository$getPromotion$1 r0 = new com.transsion.member.promotion.SkuPromotionRepository$getPromotion$1
            r0.<init>(r9, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x004e
            if (r2 == r4) goto L_0x0041
            if (r2 != r3) goto L_0x0039
            java.lang.Object r1 = r0.L$1
            kotlinx.coroutines.sync.a r1 = (kotlinx.coroutines.sync.a) r1
            java.lang.Object r0 = r0.L$0
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0036 }
            goto L_0x00aa
        L_0x0036:
            r10 = move-exception
            goto L_0x00f7
        L_0x0039:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x0041:
            java.lang.Object r2 = r0.L$1
            kotlinx.coroutines.sync.a r2 = (kotlinx.coroutines.sync.a) r2
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.b(r10)
            r10 = r6
            goto L_0x0071
        L_0x004e:
            kotlin.ResultKt.b(r10)
            vg.a$a r10 = vg.a.f27554a
            java.lang.String r10 = r10.a()
            long r6 = android.os.SystemClock.elapsedRealtime()
            com.transsion.memberapi.SkuPromotionDto r2 = r9.e(r10, r6)
            if (r2 == 0) goto L_0x0062
            return r2
        L_0x0062:
            kotlinx.coroutines.sync.a r2 = f55584d
            r0.L$0 = r10
            r0.L$1 = r2
            r0.label = r4
            java.lang.Object r6 = r2.h(r5, r0)
            if (r6 != r1) goto L_0x0071
            return r1
        L_0x0071:
            long r6 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x008c }
            com.transsion.memberapi.SkuPromotionDto r6 = r9.e(r10, r6)     // Catch:{ all -> 0x008c }
            if (r6 == 0) goto L_0x007d
            goto L_0x00f3
        L_0x007d:
            com.transsion.member.promotion.x r6 = com.transsion.member.promotion.x.f55625a     // Catch:{ all -> 0x008c }
            boolean r7 = r6.b()     // Catch:{ all -> 0x008c }
            if (r7 == 0) goto L_0x0090
            com.transsion.memberapi.SkuPromotionDto r0 = r6.a()     // Catch:{ all -> 0x008c }
            r6 = r0
            r1 = r2
            goto L_0x00ae
        L_0x008c:
            r10 = move-exception
            r1 = r2
            goto L_0x00f7
        L_0x0090:
            kotlinx.coroutines.i0 r6 = kotlinx.coroutines.y0.b()     // Catch:{ all -> 0x008c }
            com.transsion.member.promotion.SkuPromotionRepository$getPromotion$3$promotion$1 r7 = new com.transsion.member.promotion.SkuPromotionRepository$getPromotion$3$promotion$1     // Catch:{ all -> 0x008c }
            r7.<init>(r9, r10, r5)     // Catch:{ all -> 0x008c }
            r0.L$0 = r10     // Catch:{ all -> 0x008c }
            r0.L$1 = r2     // Catch:{ all -> 0x008c }
            r0.label = r3     // Catch:{ all -> 0x008c }
            java.lang.Object r0 = kotlinx.coroutines.i.g(r6, r7, r0)     // Catch:{ all -> 0x008c }
            if (r0 != r1) goto L_0x00a6
            return r1
        L_0x00a6:
            r1 = r2
            r8 = r0
            r0 = r10
            r10 = r8
        L_0x00aa:
            com.transsion.memberapi.SkuPromotionDto r10 = (com.transsion.memberapi.SkuPromotionDto) r10     // Catch:{ all -> 0x0036 }
            r6 = r10
            r10 = r0
        L_0x00ae:
            if (r6 == 0) goto L_0x00f2
            java.util.List r0 = r6.getItems()     // Catch:{ all -> 0x0036 }
            java.util.Collection r0 = (java.util.Collection) r0     // Catch:{ all -> 0x0036 }
            if (r0 == 0) goto L_0x00c0
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0036 }
            if (r0 == 0) goto L_0x00bf
            goto L_0x00c0
        L_0x00bf:
            r4 = 0
        L_0x00c0:
            if (r4 != 0) goto L_0x00c4
            r0 = r6
            goto L_0x00c5
        L_0x00c4:
            r0 = r5
        L_0x00c5:
            if (r0 == 0) goto L_0x00f2
            java.util.List r2 = r0.getItems()     // Catch:{ all -> 0x0036 }
            if (r2 == 0) goto L_0x00e7
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch:{ all -> 0x0036 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x0036 }
        L_0x00d3:
            boolean r3 = r2.hasNext()     // Catch:{ all -> 0x0036 }
            if (r3 == 0) goto L_0x00e7
            java.lang.Object r3 = r2.next()     // Catch:{ all -> 0x0036 }
            com.transsion.memberapi.SkuPromotionItem r3 = (com.transsion.memberapi.SkuPromotionItem) r3     // Catch:{ all -> 0x0036 }
            java.lang.String r4 = r0.getMarketingActivityId()     // Catch:{ all -> 0x0036 }
            r3.setMarketingActivityId(r4)     // Catch:{ all -> 0x0036 }
            goto L_0x00d3
        L_0x00e7:
            com.transsion.member.promotion.SkuPromotionRepository$a r2 = new com.transsion.member.promotion.SkuPromotionRepository$a     // Catch:{ all -> 0x0036 }
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0036 }
            r2.<init>(r10, r0, r3)     // Catch:{ all -> 0x0036 }
            f55585e = r2     // Catch:{ all -> 0x0036 }
        L_0x00f2:
            r2 = r1
        L_0x00f3:
            r2.unlock(r5)
            return r6
        L_0x00f7:
            r1.unlock(r5)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.promotion.SkuPromotionRepository.d(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
