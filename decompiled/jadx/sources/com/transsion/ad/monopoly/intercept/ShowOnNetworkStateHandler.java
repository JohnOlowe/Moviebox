package com.transsion.ad.monopoly.intercept;

import android.os.SystemClock;
import androidx.collection.s;
import androidx.compose.foundation.e;
import com.transsion.ad.db.plan.MbAdDbPlans;
import java.util.Locale;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import org.json.JSONObject;

/* compiled from: source */
public final class ShowOnNetworkStateHandler extends a {

    /* renamed from: b  reason: collision with root package name */
    public static final a f51494b = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static volatile a.C0657a f51495c;

    /* compiled from: source */
    public static final class a {

        /* renamed from: com.transsion.ad.monopoly.intercept.ShowOnNetworkStateHandler$a$a  reason: collision with other inner class name */
        /* compiled from: source */
        private static final class C0657a {

            /* renamed from: a  reason: collision with root package name */
            private final boolean f51496a;

            /* renamed from: b  reason: collision with root package name */
            private final long f51497b;

            public C0657a(boolean z10, long j11) {
                this.f51496a = z10;
                this.f51497b = j11;
            }

            public final boolean a() {
                return this.f51496a;
            }

            public final long b() {
                return this.f51497b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0657a)) {
                    return false;
                }
                C0657a aVar = (C0657a) obj;
                if (this.f51496a == aVar.f51496a && this.f51497b == aVar.f51497b) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return (e.a(this.f51496a) * 31) + s.a(this.f51497b);
            }

            public String toString() {
                boolean z10 = this.f51496a;
                long j11 = this.f51497b;
                return "NetworkCache(status=" + z10 + ", timestamp=" + j11 + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final Object b(Continuation continuation) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            C0657a g11 = ShowOnNetworkStateHandler.f51495c;
            if (g11 != null) {
                if (elapsedRealtime - g11.b() >= 1000) {
                    g11 = null;
                }
                if (g11 != null) {
                    return Boxing.a(g11.a());
                }
            }
            boolean e11 = m.f34545a.e();
            ShowOnNetworkStateHandler.f51495c = new C0657a(e11, elapsedRealtime);
            return Boxing.a(e11);
        }

        private a() {
        }
    }

    private final Boolean i(MbAdDbPlans mbAdDbPlans) {
        String extraConfig;
        if (!(mbAdDbPlans == null || (extraConfig = mbAdDbPlans.getExtraConfig()) == null)) {
            try {
                String string = new JSONObject(extraConfig).getString("network");
                Intrinsics.e(string);
                String lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.g(lowerCase, "toLowerCase(...)");
                return Boolean.valueOf(Intrinsics.c(lowerCase, "on"));
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v3, resolved type: java.util.Map} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(java.lang.String r8, com.transsion.ad.db.plan.MbAdDbPlans r9, java.util.Map r10, kotlin.coroutines.Continuation r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.transsion.ad.monopoly.intercept.ShowOnNetworkStateHandler$doHandle$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.transsion.ad.monopoly.intercept.ShowOnNetworkStateHandler$doHandle$1 r0 = (com.transsion.ad.monopoly.intercept.ShowOnNetworkStateHandler$doHandle$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.monopoly.intercept.ShowOnNetworkStateHandler$doHandle$1 r0 = new com.transsion.ad.monopoly.intercept.ShowOnNetworkStateHandler$doHandle$1
            r0.<init>(r7, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x004a
            if (r2 == r4) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            kotlin.ResultKt.b(r11)
            goto L_0x00c2
        L_0x002d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0035:
            java.lang.Object r8 = r0.L$3
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            java.lang.Object r9 = r0.L$2
            r10 = r9
            java.util.Map r10 = (java.util.Map) r10
            java.lang.Object r9 = r0.L$1
            com.transsion.ad.db.plan.MbAdDbPlans r9 = (com.transsion.ad.db.plan.MbAdDbPlans) r9
            java.lang.Object r2 = r0.L$0
            java.lang.String r2 = (java.lang.String) r2
            kotlin.ResultKt.b(r11)
            goto L_0x0068
        L_0x004a:
            kotlin.ResultKt.b(r11)
            java.lang.Boolean r11 = r7.i(r9)
            com.transsion.ad.monopoly.intercept.ShowOnNetworkStateHandler$a r2 = f51494b
            r0.L$0 = r8
            r0.L$1 = r9
            r0.L$2 = r10
            r0.L$3 = r11
            r0.label = r4
            java.lang.Object r2 = r2.b(r0)
            if (r2 != r1) goto L_0x0064
            return r1
        L_0x0064:
            r6 = r2
            r2 = r8
            r8 = r11
            r11 = r6
        L_0x0068:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            r5 = 0
            if (r11 == 0) goto L_0x007e
            if (r8 == 0) goto L_0x00aa
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r8, r4)
            if (r4 == 0) goto L_0x008b
            goto L_0x00aa
        L_0x007e:
            if (r8 == 0) goto L_0x00aa
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r8, r4)
            if (r4 == 0) goto L_0x008b
            goto L_0x00aa
        L_0x008b:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r9 = new com.transsion.ad.monopoly.model.AdPlansHitResponse
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r0 = "当前网络状态 = "
            r10.append(r0)
            r10.append(r11)
            java.lang.String r11 = " -- isShowOnNetwork = "
            r10.append(r11)
            r10.append(r8)
            java.lang.String r8 = r10.toString()
            r9.<init>(r5, r8)
            goto L_0x00cb
        L_0x00aa:
            com.transsion.ad.monopoly.intercept.a r8 = r7.c()
            if (r8 == 0) goto L_0x00c7
            r11 = 0
            r0.L$0 = r11
            r0.L$1 = r11
            r0.L$2 = r11
            r0.L$3 = r11
            r0.label = r3
            java.lang.Object r11 = r8.b(r2, r9, r10, r0)
            if (r11 != r1) goto L_0x00c2
            return r1
        L_0x00c2:
            r9 = r11
            com.transsion.ad.monopoly.model.AdPlansHitResponse r9 = (com.transsion.ad.monopoly.model.AdPlansHitResponse) r9
            if (r9 != 0) goto L_0x00cb
        L_0x00c7:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r9 = r7.e()
        L_0x00cb:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.intercept.ShowOnNetworkStateHandler.b(java.lang.String, com.transsion.ad.db.plan.MbAdDbPlans, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
