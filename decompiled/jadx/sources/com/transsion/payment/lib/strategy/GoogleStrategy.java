package com.transsion.payment.lib.strategy;

import android.app.Activity;
import android.app.Application;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.b0;
import com.android.billingclient.api.h;
import com.android.billingclient.api.m;
import com.android.billingclient.api.r;
import com.android.billingclient.api.v;
import com.android.billingclient.api.w;
import com.android.billingclient.api.x;
import com.blankj.utilcode.util.Utils;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.payment.lib.PaymentService;
import com.transsion.payment.lib.b;
import com.transsion.payment.lib.bean.CreateOrderReq;
import com.transsion.payment.lib.d;
import com.transsion.payment.lib.strategy.g;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import nh.l;
import nh.n;
import retrofit2.HttpException;
import retrofit2.j0;

/* compiled from: source */
public final class GoogleStrategy implements g, n {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final b0 f56686a = new b0();

    /* renamed from: b  reason: collision with root package name */
    private final HashSet f56687b;

    /* renamed from: c  reason: collision with root package name */
    private final HashSet f56688c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final int f56689d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f56690e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f56691f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f56692g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public boolean f56693h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public n0 f56694i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public b f56695j;

    /* renamed from: k  reason: collision with root package name */
    private final v f56696k;

    /* renamed from: l  reason: collision with root package name */
    private final h f56697l;

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f56698m;

    /* renamed from: n  reason: collision with root package name */
    private long f56699n;

    public GoogleStrategy() {
        HashSet hashSet = new HashSet();
        this.f56687b = hashSet;
        HashSet hashSet2 = new HashSet();
        this.f56688c = hashSet2;
        l.f2474g.a().F(this);
        hashSet.add(3);
        hashSet.add(5);
        hashSet.add(-2);
        hashSet.add(7);
        hashSet2.add(4);
        hashSet2.add(-3);
        hashSet2.add(6);
        hashSet2.add(-1);
        hashSet2.add(2);
        hashSet2.add(12);
        this.f56689d = 3;
        this.f56691f = 2000;
        this.f56694i = o0.a(y0.b());
        a aVar = new a(this);
        this.f56696k = aVar;
        h a11 = h.c(Utils.a()).c(aVar).b().a();
        Intrinsics.g(a11, "build(...)");
        this.f56697l = a11;
        this.f56698m = LazyKt.b(new b());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: com.transsion.payment.lib.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v2, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: com.transsion.payment.lib.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: com.transsion.payment.lib.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: com.transsion.payment.lib.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: com.transsion.payment.lib.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: com.transsion.payment.lib.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v9, resolved type: com.transsion.payment.lib.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v10, resolved type: com.transsion.payment.lib.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v11, resolved type: com.transsion.payment.lib.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v7, resolved type: java.lang.Integer} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Can't wrap try/catch for region: R(17:0|(2:2|(9:4|5|7|(1:(4:10|11|12|13)(2:20|21))(9:22|23|24|(1:26)(1:27)|(1:32)(1:31)|(1:37)(1:36)|(1:39)(1:40)|41|(3:67|(2:(1:70)(1:71)|72)|73)(7:50|51|52|53|54|55|(1:57)))|74|76|(3:78|(2:80|(5:82|(1:84)(1:85)|86|(1:88)(1:89)|90))(2:91|(1:93))|94)|95|96))|6|5|7|(0)(0)|59|60|(1:62)|63|(1:65)|66|74|76|(0)|95|96) */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00f4, code lost:
        r0 = th;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:59:0x00f6 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00fa A[Catch:{ all -> 0x00f4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0101 A[Catch:{ all -> 0x00f4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0149  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object B(com.android.billingclient.api.Purchase r24, kotlin.coroutines.Continuation r25) {
        /*
            r23 = this;
            r8 = r23
            r0 = r25
            boolean r1 = r0 instanceof com.transsion.payment.lib.strategy.GoogleStrategy$handlePurchase$1
            if (r1 == 0) goto L_0x0018
            r1 = r0
            com.transsion.payment.lib.strategy.GoogleStrategy$handlePurchase$1 r1 = (com.transsion.payment.lib.strategy.GoogleStrategy$handlePurchase$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0018
            int r2 = r2 - r3
            r1.label = r2
        L_0x0016:
            r14 = r1
            goto L_0x001e
        L_0x0018:
            com.transsion.payment.lib.strategy.GoogleStrategy$handlePurchase$1 r1 = new com.transsion.payment.lib.strategy.GoogleStrategy$handlePurchase$1
            r1.<init>(r8, r0)
            goto L_0x0016
        L_0x001e:
            java.lang.Object r0 = r14.result
            java.lang.Object r15 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r14.label
            java.lang.String r13 = ""
            r17 = -30
            r9 = 1
            r12 = 0
            r10 = 0
            if (r1 == 0) goto L_0x004d
            if (r1 != r9) goto L_0x0045
            java.lang.Object r1 = r14.L$0
            java.lang.String r1 = (java.lang.String) r1
            kotlin.ResultKt.b(r0)     // Catch:{ Exception -> 0x003f }
            r6 = r10
            goto L_0x0131
        L_0x003b:
            r0 = move-exception
            r6 = r10
            goto L_0x0138
        L_0x003f:
            r0 = r1
        L_0x0040:
            r6 = r10
            r1 = r12
            r2 = r13
            goto L_0x00f6
        L_0x0045:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x004d:
            kotlin.ResultKt.b(r0)
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x003b }
            if (r24 == 0) goto L_0x005a
            java.lang.String r0 = r24.g()     // Catch:{ all -> 0x003b }
            r4 = r0
            goto L_0x005b
        L_0x005a:
            r4 = r10
        L_0x005b:
            if (r24 == 0) goto L_0x006b
            java.util.List r0 = r24.d()     // Catch:{ all -> 0x003b }
            if (r0 == 0) goto L_0x006b
            java.lang.Object r0 = r0.get(r12)     // Catch:{ all -> 0x003b }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x003b }
            r3 = r0
            goto L_0x006c
        L_0x006b:
            r3 = r10
        L_0x006c:
            if (r24 == 0) goto L_0x0079
            com.android.billingclient.api.a r0 = r24.a()     // Catch:{ all -> 0x003b }
            if (r0 == 0) goto L_0x0079
            java.lang.String r0 = r0.a()     // Catch:{ all -> 0x003b }
            goto L_0x007a
        L_0x0079:
            r0 = r10
        L_0x007a:
            if (r24 == 0) goto L_0x0082
            java.lang.String r1 = r24.b()     // Catch:{ all -> 0x003b }
            r6 = r1
            goto L_0x0083
        L_0x0082:
            r6 = r10
        L_0x0083:
            boolean r1 = android.text.TextUtils.isEmpty(r4)     // Catch:{ all -> 0x003b }
            if (r1 != 0) goto L_0x0112
            boolean r1 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x003b }
            if (r1 != 0) goto L_0x0112
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x003b }
            if (r1 != 0) goto L_0x0112
            if (r24 == 0) goto L_0x0112
            int r1 = r24.e()     // Catch:{ all -> 0x003b }
            if (r1 != r9) goto L_0x0112
            com.transsion.payment.lib.d r1 = com.transsion.payment.lib.d.f56668a     // Catch:{ all -> 0x003b }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x003b }
            r2.<init>()     // Catch:{ all -> 0x003b }
            java.lang.String r5 = "handlePurchase 支付结果 orderId:"
            r2.append(r5)     // Catch:{ all -> 0x003b }
            r2.append(r0)     // Catch:{ all -> 0x003b }
            java.lang.String r5 = " purchaseToken "
            r2.append(r5)     // Catch:{ all -> 0x003b }
            r2.append(r4)     // Catch:{ all -> 0x003b }
            java.lang.String r5 = " productId "
            r2.append(r5)     // Catch:{ all -> 0x003b }
            r2.append(r3)     // Catch:{ all -> 0x003b }
            java.lang.String r5 = " gpOrderId "
            r2.append(r5)     // Catch:{ all -> 0x003b }
            r2.append(r6)     // Catch:{ all -> 0x003b }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x003b }
            r1.a(r2)     // Catch:{ all -> 0x003b }
            com.transsion.payment.lib.PayUtils r11 = com.transsion.payment.lib.PayUtils.f56657a     // Catch:{ Exception -> 0x0040 }
            com.transsion.payment.lib.strategy.GoogleStrategy$handlePurchase$2$1 r16 = new com.transsion.payment.lib.strategy.GoogleStrategy$handlePurchase$2$1     // Catch:{ Exception -> 0x0040 }
            r7 = 0
            r1 = r16
            r2 = r23
            r5 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x0040 }
            r14.L$0 = r0     // Catch:{ Exception -> 0x0040 }
            r14.label = r9     // Catch:{ Exception -> 0x0040 }
            r1 = 0
            r3 = 0
            r4 = 3
            r5 = 0
            r9 = r11
            r6 = r10
            r10 = r1
            r1 = r12
            r12 = r3
            r2 = r13
            r13 = r16
            r3 = r15
            r15 = r4
            r16 = r5
            java.lang.Object r0 = com.transsion.payment.lib.PayUtils.b(r9, r10, r12, r13, r14, r15, r16)     // Catch:{ Exception -> 0x00f6 }
            if (r0 != r3) goto L_0x0131
            return r3
        L_0x00f4:
            r0 = move-exception
            goto L_0x0138
        L_0x00f6:
            com.transsion.payment.lib.b r3 = r8.f56695j     // Catch:{ all -> 0x00f4 }
            if (r3 == 0) goto L_0x00fd
            r3.b(r1)     // Catch:{ all -> 0x00f4 }
        L_0x00fd:
            com.transsion.payment.lib.b r3 = r8.f56695j     // Catch:{ all -> 0x00f4 }
            if (r3 == 0) goto L_0x0108
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.d(r17)     // Catch:{ all -> 0x00f4 }
            r3.a(r4, r2, r1, r0)     // Catch:{ all -> 0x00f4 }
        L_0x0108:
            r8.f56695j = r6     // Catch:{ all -> 0x00f4 }
            com.transsion.payment.lib.d r0 = com.transsion.payment.lib.d.f56668a     // Catch:{ all -> 0x00f4 }
            java.lang.String r1 = "handlePurchase 发货进行中ing"
            r0.b(r1)     // Catch:{ all -> 0x00f4 }
            goto L_0x0131
        L_0x0112:
            r6 = r10
            r1 = r12
            r2 = r13
            com.transsion.payment.lib.d r3 = com.transsion.payment.lib.d.f56668a     // Catch:{ all -> 0x00f4 }
            java.lang.String r4 = "handlePurchase 失败"
            r3.b(r4)     // Catch:{ all -> 0x00f4 }
            com.transsion.payment.lib.b r3 = r8.f56695j     // Catch:{ all -> 0x00f4 }
            if (r3 == 0) goto L_0x012f
            if (r24 == 0) goto L_0x012b
            int r4 = r24.e()     // Catch:{ all -> 0x00f4 }
            java.lang.Integer r10 = kotlin.coroutines.jvm.internal.Boxing.d(r4)     // Catch:{ all -> 0x00f4 }
            goto L_0x012c
        L_0x012b:
            r10 = r6
        L_0x012c:
            r3.a(r10, r2, r1, r0)     // Catch:{ all -> 0x00f4 }
        L_0x012f:
            r8.f56695j = r6     // Catch:{ all -> 0x00f4 }
        L_0x0131:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x00f4 }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x00f4 }
            goto L_0x0142
        L_0x0138:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x0142:
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r0 != 0) goto L_0x0149
            goto L_0x01ab
        L_0x0149:
            boolean r1 = r0 instanceof retrofit2.HttpException
            if (r1 == 0) goto L_0x017a
            com.transsion.payment.lib.b r9 = r8.f56695j
            if (r9 == 0) goto L_0x0193
            r1 = r0
            retrofit2.HttpException r1 = (retrofit2.HttpException) r1
            retrofit2.j0 r2 = r1.response()
            if (r2 == 0) goto L_0x0163
            int r2 = r2.b()
            java.lang.Integer r10 = kotlin.coroutines.jvm.internal.Boxing.d(r2)
            goto L_0x0164
        L_0x0163:
            r10 = r6
        L_0x0164:
            retrofit2.j0 r1 = r1.response()
            if (r1 == 0) goto L_0x0170
            java.lang.String r1 = r1.f()
            r11 = r1
            goto L_0x0171
        L_0x0170:
            r11 = r6
        L_0x0171:
            r14 = 8
            r15 = 0
            r12 = 0
            r13 = 0
            com.transsion.payment.lib.b.a.a(r9, r10, r11, r12, r13, r14, r15)
            goto L_0x0193
        L_0x017a:
            com.transsion.payment.lib.b r1 = r8.f56695j
            if (r1 == 0) goto L_0x0193
            java.lang.Integer r17 = kotlin.coroutines.jvm.internal.Boxing.d(r17)
            java.lang.String r18 = r0.getMessage()
            r21 = 8
            r22 = 0
            r19 = 0
            r20 = 0
            r16 = r1
            com.transsion.payment.lib.b.a.a(r16, r17, r18, r19, r20, r21, r22)
        L_0x0193:
            com.transsion.payment.lib.d r1 = com.transsion.payment.lib.d.f56668a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "throwable "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.b(r0)
            r8.f56695j = r6
        L_0x01ab:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.payment.lib.strategy.GoogleStrategy.B(com.android.billingclient.api.Purchase, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public static final void D(GoogleStrategy googleStrategy, com.android.billingclient.api.n nVar, List list) {
        Intrinsics.h(nVar, "billingResult");
        Intrinsics.h(list, "purchaseList");
        t1 unused = k.d(googleStrategy.f56694i, (CoroutineContext) null, (CoroutineStart) null, new GoogleStrategy$orderCheck$1$1(list, googleStrategy, (Continuation<? super GoogleStrategy$orderCheck$1$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final PaymentService E() {
        return new PaymentService();
    }

    /* access modifiers changed from: private */
    public static final void F(GoogleStrategy googleStrategy, com.android.billingclient.api.n nVar, List list) {
        Integer num;
        GoogleStrategy googleStrategy2 = googleStrategy;
        List list2 = list;
        Intrinsics.h(nVar, "billingResult");
        d dVar = d.f56668a;
        int b11 = nVar.b();
        if (list2 != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        dVar.a("PurchasesUpdatedListener responseCode:" + b11 + " " + num);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("purchases: ");
        sb2.append(list2);
        dVar.a(sb2.toString());
        if (nVar.b() == 0 && list2 != null) {
            googleStrategy2.f56690e = 0;
            b bVar = googleStrategy2.f56695j;
            if (bVar != null) {
                bVar.b(true);
            }
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new GoogleStrategy$purchasesUpdatedListener$1$1(list2, googleStrategy2, (Continuation<? super GoogleStrategy$purchasesUpdatedListener$1$1>) null), 3, (Object) null);
        } else if (nVar.b() == 1) {
            dVar.a("PurchasesUpdatedListener USER_CANCELED");
            b bVar2 = googleStrategy2.f56695j;
            if (bVar2 != null) {
                b.a.a(bVar2, 1, "User Cancelled", false, (String) null, 8, (Object) null);
            }
            googleStrategy2.f56695j = null;
        } else {
            b bVar3 = googleStrategy2.f56695j;
            if (bVar3 != null) {
                b.a.a(bVar3, Integer.valueOf(nVar.b()), nVar.a(), false, (String) null, 8, (Object) null);
            }
            googleStrategy2.f56695j = null;
        }
    }

    /* access modifiers changed from: private */
    public final void G(Activity activity, String str, String str2, boolean z10, b bVar) {
        String str3;
        if (z10) {
            str3 = "subs";
        } else {
            str3 = "inapp";
        }
        w.b a11 = w.b.a().b(str).c(str3).a();
        Intrinsics.g(a11, "build(...)");
        w a12 = w.a().b(CollectionsKt.q(a11)).a();
        Intrinsics.g(a12, "build(...)");
        this.f56697l.d(a12, new f(z10, str2, this, bVar, activity));
    }

    /* access modifiers changed from: private */
    public static final void H(boolean z10, String str, GoogleStrategy googleStrategy, b bVar, Activity activity, com.android.billingclient.api.n nVar, List list) {
        String str2;
        r.d dVar;
        Intrinsics.h(nVar, "billingResult");
        Intrinsics.h(list, "productDetailsList");
        d dVar2 = d.f56668a;
        int b11 = nVar.b();
        int size = list.size();
        dVar2.a("queryProductDetailsAsync resultCode: " + b11 + " result size: " + size);
        if (list.size() > 0) {
            r rVar = (r) list.get(0);
            if (rVar != null) {
                ArrayList arrayList = new ArrayList();
                dVar2.a("productDetail is " + rVar);
                m.b.a c11 = m.b.a().c(rVar);
                Intrinsics.g(c11, "setProductDetails(...)");
                if (z10) {
                    List d11 = rVar.d();
                    if (d11 == null || (dVar = (r.d) CollectionsKt.i0(d11)) == null || (str2 = dVar.a()) == null) {
                        str2 = "";
                    }
                    c11.b(str2);
                }
                m.b a11 = c11.a();
                Intrinsics.g(a11, "build(...)");
                arrayList.add(a11);
                m a12 = m.a().c(arrayList).b(str).a();
                Intrinsics.g(a12, "build(...)");
                googleStrategy.f56695j = bVar;
                dVar2.a("Launch billing flow");
                googleStrategy.f56697l.b(activity, a12);
                return;
            }
            dVar2.b("billingFlowParams productDetail null");
            bVar.a(Integer.valueOf(nVar.b()), nVar.a(), false, str);
            return;
        }
        bVar.a(Integer.valueOf(nVar.b()), nVar.a(), false, str);
        int b12 = nVar.b();
        String a13 = nVar.a();
        dVar2.b("queryProductDetailsAsync failed list: " + list + ", code: " + b12 + ", message: " + a13);
    }

    /* access modifiers changed from: private */
    public static final Unit I(GoogleStrategy googleStrategy, AppCompatActivity appCompatActivity, CreateOrderReq createOrderReq, boolean z10, b bVar, Function1 function1) {
        googleStrategy.b(appCompatActivity, createOrderReq, z10, bVar, function1);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0071 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object J(long r8, kotlin.jvm.functions.Function1 r10, kotlin.coroutines.Continuation r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.transsion.payment.lib.strategy.GoogleStrategy$retryCheck$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.transsion.payment.lib.strategy.GoogleStrategy$retryCheck$1 r0 = (com.transsion.payment.lib.strategy.GoogleStrategy$retryCheck$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.payment.lib.strategy.GoogleStrategy$retryCheck$1 r0 = new com.transsion.payment.lib.strategy.GoogleStrategy$retryCheck$1
            r0.<init>(r7, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0041
            if (r2 == r4) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            long r8 = r0.J$0
            java.lang.Object r10 = r0.L$0
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            goto L_0x0041
        L_0x002f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0037:
            long r8 = r0.J$0
            java.lang.Object r10 = r0.L$0
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            kotlin.ResultKt.b(r11)
            goto L_0x0065
        L_0x0041:
            kotlin.ResultKt.b(r11)
        L_0x0044:
            int r11 = r7.f56690e
            int r2 = r11 + 1
            r7.f56690e = r2
            int r2 = r7.f56689d
            if (r11 >= r2) goto L_0x0072
            boolean r11 = r7.f56693h
            if (r11 != 0) goto L_0x0072
            r5 = 0
            int r11 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r11 <= 0) goto L_0x0065
            r0.L$0 = r10
            r0.J$0 = r8
            r0.label = r4
            java.lang.Object r11 = kotlinx.coroutines.u0.a(r8, r0)
            if (r11 != r1) goto L_0x0065
            return r1
        L_0x0065:
            r0.L$0 = r10
            r0.J$0 = r8
            r0.label = r3
            java.lang.Object r11 = r10.invoke(r0)
            if (r11 != r1) goto L_0x0044
            return r1
        L_0x0072:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.payment.lib.strategy.GoogleStrategy.J(long, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void K() {
        h hVar = this.f56697l;
        if (hVar != null && !hVar.a()) {
            g.a.b(this, (Boolean) null, (b) null, new c(this), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit L(GoogleStrategy googleStrategy) {
        List list;
        if (googleStrategy.f56686a.f() == null || ((list = (List) googleStrategy.f56686a.f()) != null && list.isEmpty())) {
            googleStrategy.w();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final PaymentService z() {
        return (PaymentService) this.f56698m.getValue();
    }

    public final long A() {
        return this.f56699n;
    }

    public void C() {
        x.a b11 = x.a().b("inapp");
        Intrinsics.g(b11, "setProductType(...)");
        this.f56697l.e(b11.a(), new e(this));
    }

    public void a(Boolean bool, b bVar, Function0 function0) {
        if (!this.f56692g) {
            this.f56692g = true;
            d.f56668a.a("startBillingConnection start");
            this.f56699n = SystemClock.elapsedRealtime();
            this.f56697l.f(new GoogleStrategy$startConnectPlatform$1(this, function0, bool, bVar));
        }
    }

    public void b(AppCompatActivity appCompatActivity, CreateOrderReq createOrderReq, boolean z10, b bVar, Function1 function1) {
        Object obj;
        Integer num;
        Intrinsics.h(appCompatActivity, "activity");
        Intrinsics.h(createOrderReq, "createOrderReq");
        Intrinsics.h(bVar, "payCallback");
        d.f56668a.a(x() + " --> requestPay() --> 请求接口创建订单....");
        bVar.b(true);
        try {
            Result.Companion companion = Result.Companion;
            if (!this.f56697l.a()) {
                a(Boolean.FALSE, bVar, new d(this, appCompatActivity, createOrderReq, z10, bVar, function1));
                return;
            }
            obj = Result.m1constructorimpl(k.d(this.f56694i, (CoroutineContext) null, (CoroutineStart) null, new GoogleStrategy$requestPay$1$2(this, createOrderReq, appCompatActivity, z10, bVar, function1, (Continuation<? super GoogleStrategy$requestPay$1$2>) null), 3, (Object) null));
            Throwable r11 = Result.m4exceptionOrNullimpl(obj);
            if (r11 != null) {
                if (r11 instanceof HttpException) {
                    HttpException httpException = (HttpException) r11;
                    j0<?> response = httpException.response();
                    String str = null;
                    if (response != null) {
                        num = Integer.valueOf(response.b());
                    } else {
                        num = null;
                    }
                    j0<?> response2 = httpException.response();
                    if (response2 != null) {
                        str = response2.f();
                    }
                    b.a.a(bVar, num, str, false, (String) null, 8, (Object) null);
                    return;
                }
                b.a.a(bVar, -10, r11.getMessage(), false, (String) null, 8, (Object) null);
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public void init(Application application) {
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
        l.f2474g.a().F(this);
    }

    public void onConnected() {
        n.a.a(this);
    }

    public void w() {
        t1 unused = k.d(this.f56694i, (CoroutineContext) null, (CoroutineStart) null, new GoogleStrategy$fetchSkuList$1(this, (Continuation<? super GoogleStrategy$fetchSkuList$1>) null), 3, (Object) null);
    }

    public String x() {
        return g.a.a(this);
    }

    public final HashSet y() {
        return this.f56688c;
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        K();
    }

    public void onDisconnected() {
    }
}
