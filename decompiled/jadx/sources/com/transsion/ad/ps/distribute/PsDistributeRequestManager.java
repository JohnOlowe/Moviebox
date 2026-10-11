package com.transsion.ad.ps.distribute;

import com.cloud.hisavana.sdk.common.util.a0;
import com.cloud.tmc.kernel.framework.FrameworkConstants;
import com.transsion.ad.a;
import com.transsion.ad.monopoly.model.MbAdImage;
import com.transsion.ad.ps.PSReportUtil;
import hi.f;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;
import org.json.JSONObject;
import ti.h;
import zg.c;

/* compiled from: source */
public final class PsDistributeRequestManager {

    /* renamed from: a  reason: collision with root package name */
    public static final PsDistributeRequestManager f51549a = new PsDistributeRequestManager();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f51550b = LazyKt.b(new c());
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static final ConcurrentHashMap f51551c = new ConcurrentHashMap();

    private PsDistributeRequestManager() {
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0157, code lost:
        if (r10 != r3) goto L_0x015a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0159, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x015a, code lost:
        r12 = r0;
        r0 = r10;
        r11 = r15;
        r10 = r4;
     */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0163  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0180  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x01b4  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x01d3  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x01ab A[EDGE_INSN: B:65:0x01ab->B:51:0x01ab ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object h(java.lang.String r23, java.lang.String r24, com.transsion.ad.ps.model.PsLinkDto r25, kotlin.coroutines.Continuation r26) {
        /*
            r22 = this;
            r0 = r26
            boolean r1 = r0 instanceof com.transsion.ad.ps.distribute.PsDistributeRequestManager$analyzeData$1
            if (r1 == 0) goto L_0x0017
            r1 = r0
            com.transsion.ad.ps.distribute.PsDistributeRequestManager$analyzeData$1 r1 = (com.transsion.ad.ps.distribute.PsDistributeRequestManager$analyzeData$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0017
            int r2 = r2 - r3
            r1.label = r2
            r2 = r22
            goto L_0x001e
        L_0x0017:
            com.transsion.ad.ps.distribute.PsDistributeRequestManager$analyzeData$1 r1 = new com.transsion.ad.ps.distribute.PsDistributeRequestManager$analyzeData$1
            r2 = r22
            r1.<init>(r2, r0)
        L_0x001e:
            java.lang.Object r0 = r1.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r4 = r1.label
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r4 == 0) goto L_0x0075
            if (r4 == r7) goto L_0x005c
            if (r4 == r6) goto L_0x0043
            if (r4 != r5) goto L_0x003b
            java.lang.Object r1 = r1.L$0
            java.lang.String r1 = (java.lang.String) r1
            kotlin.ResultKt.b(r0)
            goto L_0x01ca
        L_0x003b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0043:
            java.lang.Object r4 = r1.L$4
            com.transsion.ad.db.pslink.PsLinkAdPlan r4 = (com.transsion.ad.db.pslink.PsLinkAdPlan) r4
            java.lang.Object r9 = r1.L$3
            java.util.Iterator r9 = (java.util.Iterator) r9
            java.lang.Object r10 = r1.L$2
            java.util.List r10 = (java.util.List) r10
            java.lang.Object r11 = r1.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r1.L$0
            java.lang.String r12 = (java.lang.String) r12
            kotlin.ResultKt.b(r0)
            goto L_0x0178
        L_0x005c:
            java.lang.Object r4 = r1.L$3
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r9 = r1.L$2
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r10 = r1.L$1
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r11 = r1.L$0
            java.lang.String r11 = (java.lang.String) r11
            kotlin.ResultKt.b(r0)
            r12 = r11
            r11 = r10
            r10 = r9
            r9 = r4
            goto L_0x015e
        L_0x0075:
            kotlin.ResultKt.b(r0)
            hi.f r0 = hi.f.f61639a
            boolean r0 = r0.b()
            if (r0 == 0) goto L_0x00cd
            oi.a r9 = oi.a.f62864a
            java.lang.String r0 = r22.k()
            if (r25 == 0) goto L_0x0097
            java.util.List r4 = r25.getData()
            if (r4 == 0) goto L_0x0097
            int r4 = r4.size()
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.d(r4)
            goto L_0x0098
        L_0x0097:
            r4 = r8
        L_0x0098:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r0)
            java.lang.String r0 = " --> analyzeData() --> PS接口返回 --> psScene = "
            r10.append(r0)
            r0 = r23
            r10.append(r0)
            java.lang.String r11 = " --> adPlanId = "
            r10.append(r11)
            r15 = r24
            r10.append(r15)
            java.lang.String r11 = " --> data.size = "
            r10.append(r11)
            r10.append(r4)
            java.lang.String r4 = " --> 开始增量更新"
            r10.append(r4)
            java.lang.String r10 = r10.toString()
            r13 = 6
            r14 = 0
            r11 = 0
            r12 = 0
            oi.a.k(r9, r10, r11, r12, r13, r14)
            goto L_0x00d1
        L_0x00cd:
            r0 = r23
            r15 = r24
        L_0x00d1:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            if (r25 == 0) goto L_0x01ab
            java.util.List r9 = r25.getData()
            if (r9 == 0) goto L_0x01ab
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        L_0x00e4:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L_0x01ab
            java.lang.Object r10 = r9.next()
            com.transsion.ad.ps.model.RecommendInfo r10 = (com.transsion.ad.ps.model.RecommendInfo) r10
            qi.b r11 = qi.b.f62987a
            boolean r11 = r11.n()
            if (r11 != 0) goto L_0x0127
            java.lang.String r11 = r10.getGpLink()
            boolean r11 = android.text.TextUtils.isEmpty(r11)
            if (r11 == 0) goto L_0x0127
            oi.a r16 = oi.a.f62864a
            com.transsion.ad.ps.distribute.PsDistributeRequestManager r10 = f51549a
            java.lang.String r10 = r10.k()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r10)
            java.lang.String r10 = " --> analyzeData() --> 如果不支持pslink 且没有gplink链接 过滤掉商单"
            r11.append(r10)
            java.lang.String r17 = r11.toString()
            r20 = 4
            r21 = 0
            r18 = 6
            r19 = 0
            oi.a.k(r16, r17, r18, r19, r20, r21)
            goto L_0x00e4
        L_0x0127:
            long r11 = r10.getId()
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r0)
            r13.append(r11)
            java.lang.String r11 = r13.toString()
            int r11 = r11.hashCode()
            java.lang.Integer r11 = kotlin.coroutines.jvm.internal.Boxing.d(r11)
            r4.add(r11)
            com.transsion.ad.ps.distribute.PsDistributeRequestManager r11 = f51549a
            r1.L$0 = r0
            r1.L$1 = r15
            r1.L$2 = r4
            r1.L$3 = r9
            r1.L$4 = r8
            r1.label = r7
            java.lang.Object r10 = r11.m(r0, r15, r10, r1)
            if (r10 != r3) goto L_0x015a
            return r3
        L_0x015a:
            r12 = r0
            r0 = r10
            r11 = r15
            r10 = r4
        L_0x015e:
            r4 = r0
            com.transsion.ad.db.pslink.PsLinkAdPlan r4 = (com.transsion.ad.db.pslink.PsLinkAdPlan) r4
            if (r4 == 0) goto L_0x01a6
            com.transsion.ad.ps.distribute.PsDbManager r0 = com.transsion.ad.ps.distribute.PsDbManager.f51547a
            r1.L$0 = r12
            r1.L$1 = r11
            r1.L$2 = r10
            r1.L$3 = r9
            r1.L$4 = r4
            r1.label = r6
            java.lang.Object r0 = r0.j(r4, r1)
            if (r0 != r3) goto L_0x0178
            return r3
        L_0x0178:
            hi.f r0 = hi.f.f61639a
            boolean r0 = r0.b()
            if (r0 == 0) goto L_0x01a6
            oi.a r13 = oi.a.f62864a
            com.transsion.ad.ps.distribute.PsDistributeRequestManager r0 = f51549a
            java.lang.String r0 = r0.k()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r0)
            java.lang.String r0 = " --> analyzeData() --> PS接口返回 --> 数据库更新 --> it = "
            r14.append(r0)
            r14.append(r4)
            java.lang.String r14 = r14.toString()
            r17 = 6
            r18 = 0
            r15 = 0
            r16 = 0
            oi.a.k(r13, r14, r15, r16, r17, r18)
        L_0x01a6:
            r4 = r10
            r15 = r11
            r0 = r12
            goto L_0x00e4
        L_0x01ab:
            r6 = r4
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L_0x01cb
            com.transsion.ad.ps.distribute.PsDbManager r6 = com.transsion.ad.ps.distribute.PsDbManager.f51547a
            r1.L$0 = r0
            r1.L$1 = r8
            r1.L$2 = r8
            r1.L$3 = r8
            r1.L$4 = r8
            r1.label = r5
            java.lang.Object r1 = r6.c(r0, r4, r1)
            if (r1 != r3) goto L_0x01c9
            return r3
        L_0x01c9:
            r1 = r0
        L_0x01ca:
            r0 = r1
        L_0x01cb:
            hi.f r1 = hi.f.f61639a
            boolean r1 = r1.b()
            if (r1 == 0) goto L_0x01f4
            oi.a r3 = oi.a.f62864a
            java.lang.String r1 = r22.k()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r1)
            java.lang.String r1 = " --> analyzeData() --> 删除数据库无效Offer --> sceneStr = "
            r4.append(r1)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            r7 = 6
            r8 = 0
            r5 = 0
            r6 = 0
            oi.a.k(r3, r4, r5, r6, r7, r8)
        L_0x01f4:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.ps.distribute.PsDistributeRequestManager.h(java.lang.String, java.lang.String, com.transsion.ad.ps.model.PsLinkDto, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final String i(String str) {
        String c11 = a0.c(str);
        String str2 = a.f51138a.a() + File.separatorChar + c11 + "." + "mineType";
        if (!h.f63660a.h(str2) && !com.transsion.ad.strategy.h.f51592a.a(str, str2)) {
            return "";
        }
        return str2;
    }

    private final boolean j(MbAdImage mbAdImage) {
        String url = mbAdImage.getUrl();
        String c11 = a0.c(url);
        String str = a.f51138a.a() + File.separatorChar + c11 + "." + "mineType";
        File file = new File(str);
        if (!file.isFile() || !file.exists() || file.length() <= 0) {
            boolean a11 = com.transsion.ad.strategy.h.f51592a.a(url, str);
            long length = file.length();
            if (!a11 || length <= 0) {
                oi.a.k(oi.a.f62864a, k() + " --> downloadAdPlan() --> 图片素材下载失败 --  downloadFileSuccess = " + a11 + " -- localFileSize = " + length + " -- destination = " + str, 6, false, 4, (Object) null);
                return false;
            }
            mbAdImage.setPath(str);
            return true;
        }
        mbAdImage.setPath(str);
        return true;
    }

    /* access modifiers changed from: private */
    public final String k() {
        String simpleName = PsDistributeRequestManager.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public final JSONObject l(int i11, int i12, Integer num) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bu", "mb");
        jSONObject.put("pageIndex", i11);
        jSONObject.put("pageSize", i12);
        jSONObject.put("media", 1);
        jSONObject.put(FrameworkConstants.GLOBAL_DATA_KEY_SCENE, num);
        for (Map.Entry entry : qi.a.f62985a.a(System.currentTimeMillis()).entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x016a  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x01a3  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0031  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m(java.lang.String r42, java.lang.String r43, com.transsion.ad.ps.model.RecommendInfo r44, kotlin.coroutines.Continuation r45) {
        /*
            r41 = this;
            r0 = r41
            r5 = r42
            r3 = r43
            r15 = r44
            r1 = r45
            boolean r2 = r1 instanceof com.transsion.ad.ps.distribute.PsDistributeRequestManager$getPsLinkAdPlan$1
            if (r2 == 0) goto L_0x001e
            r2 = r1
            com.transsion.ad.ps.distribute.PsDistributeRequestManager$getPsLinkAdPlan$1 r2 = (com.transsion.ad.ps.distribute.PsDistributeRequestManager$getPsLinkAdPlan$1) r2
            int r4 = r2.label
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r4 & r6
            if (r7 == 0) goto L_0x001e
            int r4 = r4 - r6
            r2.label = r4
        L_0x001c:
            r14 = r2
            goto L_0x0024
        L_0x001e:
            com.transsion.ad.ps.distribute.PsDistributeRequestManager$getPsLinkAdPlan$1 r2 = new com.transsion.ad.ps.distribute.PsDistributeRequestManager$getPsLinkAdPlan$1
            r2.<init>(r0, r1)
            goto L_0x001c
        L_0x0024:
            java.lang.Object r1 = r14.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r14.label
            r13 = 1
            r20 = 0
            if (r2 == 0) goto L_0x0056
            if (r2 != r13) goto L_0x004e
            java.lang.Object r2 = r14.L$3
            com.transsion.ad.db.pslink.PsLinkAdPlan r2 = (com.transsion.ad.db.pslink.PsLinkAdPlan) r2
            java.lang.Object r3 = r14.L$2
            com.transsion.ad.ps.model.RecommendInfo r3 = (com.transsion.ad.ps.model.RecommendInfo) r3
            java.lang.Object r4 = r14.L$1
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r14.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.b(r1)
            r0 = r5
            r40 = r4
            r4 = r3
            r3 = r40
            goto L_0x0164
        L_0x004e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0056:
            kotlin.ResultKt.b(r1)
            com.transsion.ad.ps.PSReportUtil r1 = com.transsion.ad.ps.PSReportUtil.f51528a
            com.transsion.ad.ps.PSReportUtil$PSRequestState r2 = com.transsion.ad.ps.PSReportUtil.PSRequestState.REQUEST_TRIGGER
            r1.c(r2, r15, r5, r3)
            com.transsion.ad.ps.model.ItemDetail r2 = r44.getDetail()
            com.transsion.ad.monopoly.model.MbAdImage r4 = new com.transsion.ad.monopoly.model.MbAdImage
            r34 = 4095(0xfff, float:5.738E-42)
            r35 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r21 = r4
            r21.<init>(r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            java.lang.String r7 = r44.getShowContent()
            if (r7 != 0) goto L_0x0096
            if (r2 == 0) goto L_0x0094
            java.lang.String r7 = r2.getImg0()
            goto L_0x0096
        L_0x0094:
            r7 = r20
        L_0x0096:
            r4.setUrl(r7)
            boolean r7 = r0.j(r4)
            if (r7 == 0) goto L_0x0219
            com.transsion.ad.ps.model.PsLinkAdInfo r8 = new com.transsion.ad.ps.model.PsLinkAdInfo
            java.lang.String r22 = r44.getName()
            java.lang.String r23 = r44.getIconUrl()
            java.lang.String r1 = r44.getIconUrl()
            java.lang.String r24 = r0.i(r1)
            if (r2 == 0) goto L_0x00ba
            java.lang.String r1 = r2.getName()
            r25 = r1
            goto L_0x00bc
        L_0x00ba:
            r25 = r20
        L_0x00bc:
            if (r2 == 0) goto L_0x00c5
            java.lang.String r1 = r2.getSimpleDescription()
            r26 = r1
            goto L_0x00c7
        L_0x00c5:
            r26 = r20
        L_0x00c7:
            java.lang.String r27 = r44.getButtonText()
            java.lang.String r28 = r4.getUrl()
            java.lang.String r29 = r4.getPath()
            r21 = r8
            r21.<init>(r22, r23, r24, r25, r26, r27, r28, r29)
            long r1 = r44.getId()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r5)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            int r12 = r1.hashCode()
            r2 = r12
            com.transsion.ad.db.pslink.PsLinkAdPlan r11 = new com.transsion.ad.db.pslink.PsLinkAdPlan
            r1 = r11
            com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum r4 = com.transsion.ad.monopoly.plan.AdPlanSourceManager.AdPlanEnum.AD_PLAN_AD_SOURCE_PS
            java.lang.String r4 = r4.getValue()
            long r9 = r44.getId()
            java.lang.String r7 = java.lang.String.valueOf(r9)
            java.lang.String r8 = com.blankj.utilcode.util.o.j(r8)
            java.lang.String r9 = com.blankj.utilcode.util.o.j(r44)
            long r16 = java.lang.System.currentTimeMillis()
            java.lang.Long r10 = kotlin.coroutines.jvm.internal.Boxing.e(r16)
            java.lang.Integer r16 = r44.getShowMax()
            r36 = r11
            r11 = r16
            java.lang.Integer r16 = r44.getClickMax()
            r37 = r12
            r12 = r16
            java.lang.String r16 = r44.getShowHours()
            r13 = r16
            int r17 = r44.isOffer()
            r18 = 28672(0x7000, float:4.0178E-41)
            r19 = 0
            r16 = 0
            r38 = r6
            r6 = r16
            r39 = r14
            r14 = r16
            r15 = r16
            r16 = 0
            r3 = r43
            r0 = r5
            r5 = r42
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            com.transsion.ad.ps.distribute.PsDbManager r1 = com.transsion.ad.ps.distribute.PsDbManager.f51547a
            r2 = r39
            r2.L$0 = r0
            r2.L$1 = r3
            r4 = r44
            r2.L$2 = r4
            r5 = r36
            r2.L$3 = r5
            r6 = 1
            r2.label = r6
            r6 = r37
            java.lang.Object r1 = r1.g(r6, r2)
            r2 = r38
            if (r1 != r2) goto L_0x0163
            return r2
        L_0x0163:
            r2 = r5
        L_0x0164:
            com.transsion.ad.db.pslink.PsLinkAdPlan r1 = (com.transsion.ad.db.pslink.PsLinkAdPlan) r1
            java.lang.String r5 = " --> getPsLinkAdPlan() --> name = "
            if (r1 != 0) goto L_0x01a3
            hi.f r1 = hi.f.f61639a
            boolean r1 = r1.b()
            if (r1 == 0) goto L_0x020f
            oi.a r6 = oi.a.f62864a
            java.lang.String r1 = r41.k()
            com.transsion.ad.ps.model.ItemDetail r7 = r4.getDetail()
            if (r7 == 0) goto L_0x0182
            java.lang.String r20 = r7.getName()
        L_0x0182:
            r7 = r20
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r1)
            r8.append(r5)
            r8.append(r7)
            java.lang.String r1 = " --> 数据库 不存在 --> 直接保存"
            r8.append(r1)
            java.lang.String r7 = r8.toString()
            r10 = 6
            r11 = 0
            r8 = 0
            r9 = 0
            oi.a.k(r6, r7, r8, r9, r10, r11)
            goto L_0x020f
        L_0x01a3:
            hi.f r6 = hi.f.f61639a
            boolean r6 = r6.b()
            if (r6 == 0) goto L_0x01fa
            oi.a r7 = oi.a.f62864a
            java.lang.String r6 = r41.k()
            com.transsion.ad.ps.model.ItemDetail r8 = r4.getDetail()
            if (r8 == 0) goto L_0x01bb
            java.lang.String r20 = r8.getName()
        L_0x01bb:
            r8 = r20
            int r9 = r1.getShowedTimes()
            int r10 = r1.getClickedTimes()
            java.lang.String r11 = r1.getShowDate()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r6)
            r12.append(r5)
            r12.append(r8)
            java.lang.String r5 = " --> 数据库 存在、替换数据再保存 --> showedTimes = "
            r12.append(r5)
            r12.append(r9)
            java.lang.String r5 = " --> clickedTimes = "
            r12.append(r5)
            r12.append(r10)
            java.lang.String r5 = " --> showDate = "
            r12.append(r5)
            r12.append(r11)
            java.lang.String r8 = r12.toString()
            r11 = 6
            r12 = 0
            r9 = 0
            r10 = 0
            oi.a.k(r7, r8, r9, r10, r11, r12)
        L_0x01fa:
            int r5 = r1.getShowedTimes()
            r2.setShowedTimes(r5)
            int r5 = r1.getClickedTimes()
            r2.setClickedTimes(r5)
            java.lang.String r1 = r1.getShowDate()
            r2.setShowDate(r1)
        L_0x020f:
            com.transsion.ad.ps.PSReportUtil r1 = com.transsion.ad.ps.PSReportUtil.f51528a
            com.transsion.ad.ps.PSReportUtil$PSRequestState r5 = com.transsion.ad.ps.PSReportUtil.PSRequestState.REQUEST_SUCCESS
            r1.c(r5, r4, r0, r3)
            r20 = r2
            goto L_0x0220
        L_0x0219:
            r0 = r5
            r4 = r15
            com.transsion.ad.ps.PSReportUtil$PSRequestState r2 = com.transsion.ad.ps.PSReportUtil.PSRequestState.REQUEST_FAIL
            r1.c(r2, r4, r0, r3)
        L_0x0220:
            return r20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.ps.distribute.PsDistributeRequestManager.m(java.lang.String, java.lang.String, com.transsion.ad.ps.model.RecommendInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final qi.a o() {
        return (qi.a) f51550b.getValue();
    }

    /* access modifiers changed from: private */
    public static final qi.a p() {
        return (qi.a) c.f2522e.a().h(qi.a.class);
    }

    public final Object n(int i11, int i12, Integer num, String str, Continuation continuation) {
        if (f51551c.putIfAbsent(num, Boxing.a(true)) != null) {
            if (f.f61639a.b()) {
                oi.a aVar = oi.a.f62864a;
                String k11 = k();
                oi.a.k(aVar, k11 + " --> getPsLinkListBySlot() --> psScene=" + num + " --> 正在请求中，已拦截", 5, false, 4, (Object) null);
            }
            return Unit.f74408a;
        }
        PSReportUtil.f51528a.d(PSReportUtil.PSRequestState.REQUEST_TRIGGER, (Integer) null, (String) null, String.valueOf(num), PSReportUtil.PsDistributeSceneEnum.PS_DISTRIBUTE_SCENE_AD_PLAN.getValue());
        Object g11 = i.g(y0.b(), new PsDistributeRequestManager$getPsLinkListBySlot$2(i11, i12, num, str, (Continuation<? super PsDistributeRequestManager$getPsLinkListBySlot$2>) null), continuation);
        if (g11 == IntrinsicsKt.f()) {
            return g11;
        }
        return Unit.f74408a;
    }
}
