package com.transsion.ad.ps.distribute;

import android.text.TextUtils;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import qi.a;
import zg.c;

/* compiled from: source */
public final class PSDistributionRequestManager {

    /* renamed from: a  reason: collision with root package name */
    public static final PSDistributionRequestManager f51543a = new PSDistributionRequestManager();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f51544b = LazyKt.b(new a());

    private PSDistributionRequestManager() {
    }

    private final String b() {
        String simpleName = PSDistributionRequestManager.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final JSONObject c(int i11, int i12, String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bu", "mb");
        jSONObject.put("pageIndex", i11);
        jSONObject.put("pageSize", i12);
        jSONObject.put("recommendCode", "mb_apps");
        if (!TextUtils.isEmpty(str)) {
            jSONObject.put("pushModel", str);
        }
        for (Map.Entry entry : a.f62985a.a(System.currentTimeMillis()).entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    private final a e() {
        return (a) f51544b.getValue();
    }

    /* access modifiers changed from: private */
    public static final a f() {
        return (a) c.f2522e.a().h(a.class);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v21, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v13, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00e0 A[Catch:{ all -> 0x003c }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00e9 A[Catch:{ all -> 0x003c }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0116 A[Catch:{ all -> 0x003c }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0135 A[Catch:{ all -> 0x003c }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x013b A[Catch:{ all -> 0x003c }] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x015a  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d(int r21, int r22, java.lang.String r23, java.lang.String r24, di.a r25, kotlin.coroutines.Continuation r26) {
        /*
            r20 = this;
            r1 = r20
            r8 = r23
            r0 = r26
            boolean r2 = r0 instanceof com.transsion.ad.ps.distribute.PSDistributionRequestManager$getPsLinkListV2$1
            if (r2 == 0) goto L_0x001a
            r2 = r0
            com.transsion.ad.ps.distribute.PSDistributionRequestManager$getPsLinkListV2$1 r2 = (com.transsion.ad.ps.distribute.PSDistributionRequestManager$getPsLinkListV2$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x001a
            int r3 = r3 - r4
            r2.label = r3
        L_0x0018:
            r0 = r2
            goto L_0x0020
        L_0x001a:
            com.transsion.ad.ps.distribute.PSDistributionRequestManager$getPsLinkListV2$1 r2 = new com.transsion.ad.ps.distribute.PSDistributionRequestManager$getPsLinkListV2$1
            r2.<init>(r1, r0)
            goto L_0x0018
        L_0x0020:
            java.lang.Object r2 = r0.result
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r3 = r0.label
            r10 = 1
            r11 = 0
            if (r3 == 0) goto L_0x0047
            if (r3 != r10) goto L_0x003f
            java.lang.Object r3 = r0.L$1
            di.a r3 = (di.a) r3
            java.lang.Object r0 = r0.L$0
            r4 = r0
            java.lang.String r4 = (java.lang.String) r4
            kotlin.ResultKt.b(r2)     // Catch:{ all -> 0x003c }
            goto L_0x00d2
        L_0x003c:
            r0 = move-exception
            goto L_0x0149
        L_0x003f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0047:
            kotlin.ResultKt.b(r2)
            r2 = r21
            r3 = r22
            r4 = r24
            org.json.JSONObject r12 = r1.c(r2, r3, r4)
            hi.f r2 = hi.f.f61639a
            boolean r3 = r2.e()
            if (r3 == 0) goto L_0x0060
            java.lang.String r3 = "https://feature-api.palmplaystore.com"
        L_0x005e:
            r13 = r3
            goto L_0x0063
        L_0x0060:
            java.lang.String r3 = "https://test-feature-api.palmplaystore.com"
            goto L_0x005e
        L_0x0063:
            boolean r2 = r2.b()
            if (r2 == 0) goto L_0x009e
            oi.a r14 = oi.a.f62864a
            java.lang.String r2 = r20.b()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = " --> getPsLinkListBySlot() --> scene = "
            r3.append(r2)
            r3.append(r8)
            java.lang.String r2 = " --> url = "
            r3.append(r2)
            r3.append(r13)
            java.lang.String r2 = " --> jsonObject = "
            r3.append(r2)
            r3.append(r12)
            java.lang.String r15 = r3.toString()
            r18 = 6
            r19 = 0
            r16 = 0
            r17 = 0
            oi.a.i(r14, r15, r16, r17, r18, r19)
        L_0x009e:
            com.transsion.ad.ps.PSReportUtil r2 = com.transsion.ad.ps.PSReportUtil.f51528a
            com.transsion.ad.ps.PSReportUtil$PSRequestState r3 = com.transsion.ad.ps.PSReportUtil.PSRequestState.REQUEST_TRIGGER
            java.lang.String r5 = ""
            java.lang.String r6 = ""
            r4 = 0
            r7 = r23
            r2.d(r3, r4, r5, r6, r7)
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch:{ all -> 0x0145 }
            qi.a r2 = r20.e()     // Catch:{ all -> 0x0145 }
            bh.b$a r3 = bh.b.f21719a     // Catch:{ all -> 0x0145 }
            java.lang.String r4 = r12.toString()     // Catch:{ all -> 0x0145 }
            java.lang.String r5 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.g(r4, r5)     // Catch:{ all -> 0x0145 }
            okhttp3.RequestBody r3 = r3.a(r4)     // Catch:{ all -> 0x0145 }
            r0.L$0 = r8     // Catch:{ all -> 0x0145 }
            r4 = r25
            r0.L$1 = r4     // Catch:{ all -> 0x0141 }
            r0.label = r10     // Catch:{ all -> 0x0141 }
            java.lang.Object r2 = r2.b(r3, r13, r0)     // Catch:{ all -> 0x0141 }
            if (r2 != r9) goto L_0x00d0
            return r9
        L_0x00d0:
            r3 = r4
            r4 = r8
        L_0x00d2:
            com.transsion.ad.ps.model.PsLinkDto r2 = (com.transsion.ad.ps.model.PsLinkDto) r2     // Catch:{ all -> 0x003c }
            com.transsion.ad.ps.PSReportUtil r0 = com.transsion.ad.ps.PSReportUtil.f51528a     // Catch:{ all -> 0x003c }
            com.transsion.ad.ps.PSReportUtil$PSRequestState r5 = com.transsion.ad.ps.PSReportUtil.PSRequestState.REQUEST_SUCCESS     // Catch:{ all -> 0x003c }
            if (r2 == 0) goto L_0x00e9
            java.util.List r6 = r2.getData()     // Catch:{ all -> 0x003c }
            if (r6 == 0) goto L_0x00e9
            int r6 = r6.size()     // Catch:{ all -> 0x003c }
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.d(r6)     // Catch:{ all -> 0x003c }
            goto L_0x00ea
        L_0x00e9:
            r6 = r11
        L_0x00ea:
            java.lang.String r7 = ""
            java.lang.String r8 = ""
            r21 = r0
            r22 = r5
            r23 = r6
            r24 = r7
            r25 = r8
            r26 = r4
            r21.d(r22, r23, r24, r25, r26)     // Catch:{ all -> 0x003c }
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ all -> 0x003c }
            r0.<init>()     // Catch:{ all -> 0x003c }
            if (r2 == 0) goto L_0x0133
            java.util.List r2 = r2.getData()     // Catch:{ all -> 0x003c }
            if (r2 == 0) goto L_0x0133
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch:{ all -> 0x003c }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x003c }
        L_0x0110:
            boolean r5 = r2.hasNext()     // Catch:{ all -> 0x003c }
            if (r5 == 0) goto L_0x0133
            java.lang.Object r5 = r2.next()     // Catch:{ all -> 0x003c }
            com.transsion.ad.ps.model.RecommendInfo r5 = (com.transsion.ad.ps.model.RecommendInfo) r5     // Catch:{ all -> 0x003c }
            qi.b r6 = qi.b.f62987a     // Catch:{ all -> 0x003c }
            boolean r6 = r6.n()     // Catch:{ all -> 0x003c }
            if (r6 != 0) goto L_0x012f
            java.lang.String r6 = r5.getGpLink()     // Catch:{ all -> 0x003c }
            boolean r6 = android.text.TextUtils.isEmpty(r6)     // Catch:{ all -> 0x003c }
            if (r6 == 0) goto L_0x012f
            goto L_0x0110
        L_0x012f:
            r0.add(r5)     // Catch:{ all -> 0x003c }
            goto L_0x0110
        L_0x0133:
            if (r3 == 0) goto L_0x013b
            r3.v(r0)     // Catch:{ all -> 0x003c }
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x003c }
            goto L_0x013c
        L_0x013b:
            r0 = r11
        L_0x013c:
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x003c }
            goto L_0x0153
        L_0x0141:
            r0 = move-exception
        L_0x0142:
            r3 = r4
            r4 = r8
            goto L_0x0149
        L_0x0145:
            r0 = move-exception
            r4 = r25
            goto L_0x0142
        L_0x0149:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x0153:
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r0 != 0) goto L_0x015a
            goto L_0x0187
        L_0x015a:
            com.transsion.ad.ps.PSReportUtil r2 = com.transsion.ad.ps.PSReportUtil.f51528a
            com.transsion.ad.ps.PSReportUtil$PSRequestState r5 = com.transsion.ad.ps.PSReportUtil.PSRequestState.REQUEST_FAIL
            java.lang.String r6 = r0.getMessage()
            java.lang.String r7 = ""
            r8 = 0
            r21 = r2
            r22 = r5
            r23 = r8
            r24 = r6
            r25 = r7
            r26 = r4
            r21.d(r22, r23, r24, r25, r26)
            if (r3 == 0) goto L_0x0187
            com.hisavana.common.bean.TAdErrorCode r2 = new com.hisavana.common.bean.TAdErrorCode
            java.lang.String r0 = r0.getMessage()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r4 = 0
            r2.<init>(r4, r0)
            r3.e(r2, r11)
        L_0x0187:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.ps.distribute.PSDistributionRequestManager.d(int, int, java.lang.String, java.lang.String, di.a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
