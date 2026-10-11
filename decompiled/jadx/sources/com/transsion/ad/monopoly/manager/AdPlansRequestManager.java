package com.transsion.ad.monopoly.manager;

import android.text.TextUtils;
import com.cloud.hisavana.sdk.common.util.a0;
import com.transsion.ad.a;
import com.transsion.ad.db.pslink.PsLinkAdPlan;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.model.MbAdImage;
import com.transsion.ad.monopoly.model.MbAdVideo;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.ps.model.RecommendInfo;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ti.h;
import zg.c;

/* compiled from: source */
public final class AdPlansRequestManager {

    /* renamed from: a  reason: collision with root package name */
    public static final AdPlansRequestManager f51508a = new AdPlansRequestManager();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f51509b = LazyKt.b(new a());

    /* renamed from: c  reason: collision with root package name */
    private static AtomicBoolean f51510c = new AtomicBoolean(false);

    private AdPlansRequestManager() {
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object h(java.util.List r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.transsion.ad.monopoly.manager.AdPlansRequestManager$checkDownloadMaterial$1
            if (r0 == 0) goto L_0x0013
            r0 = r12
            com.transsion.ad.monopoly.manager.AdPlansRequestManager$checkDownloadMaterial$1 r0 = (com.transsion.ad.monopoly.manager.AdPlansRequestManager$checkDownloadMaterial$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.monopoly.manager.AdPlansRequestManager$checkDownloadMaterial$1 r0 = new com.transsion.ad.monopoly.manager.AdPlansRequestManager$checkDownloadMaterial$1
            r0.<init>(r10, r12)
        L_0x0018:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003d
            if (r2 != r3) goto L_0x0035
            java.lang.Object r11 = r0.L$2
            com.transsion.ad.monopoly.model.AdPlans r11 = (com.transsion.ad.monopoly.model.AdPlans) r11
            java.lang.Object r2 = r0.L$1
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r4 = r0.L$0
            kotlin.jvm.internal.Ref$BooleanRef r4 = (kotlin.jvm.internal.Ref.BooleanRef) r4
            kotlin.ResultKt.b(r12)
            goto L_0x0070
        L_0x0035:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x003d:
            kotlin.ResultKt.b(r12)
            kotlin.jvm.internal.Ref$BooleanRef r12 = new kotlin.jvm.internal.Ref$BooleanRef
            r12.<init>()
            r12.element = r3
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
            r2 = r11
            r4 = r12
        L_0x004f:
            boolean r11 = r2.hasNext()
            if (r11 == 0) goto L_0x00f4
            java.lang.Object r11 = r2.next()
            com.transsion.ad.monopoly.model.AdPlans r11 = (com.transsion.ad.monopoly.model.AdPlans) r11
            com.transsion.ad.monopoly.manager.AdPlansStorageManager r12 = com.transsion.ad.monopoly.manager.AdPlansStorageManager.f51511a
            java.lang.String r5 = r11.getId()
            r0.L$0 = r4
            r0.L$1 = r2
            r0.L$2 = r11
            r0.label = r3
            java.lang.Object r12 = r12.n(r5, r0)
            if (r12 != r1) goto L_0x0070
            return r1
        L_0x0070:
            com.transsion.ad.db.plan.MbAdDbPlans r12 = (com.transsion.ad.db.plan.MbAdDbPlans) r12
            r5 = 0
            if (r12 == 0) goto L_0x00f0
            com.transsion.ad.monopoly.plan.AdPlansTransform r6 = com.transsion.ad.monopoly.plan.AdPlansTransform.f51526a
            com.transsion.ad.monopoly.model.AdPlans r12 = r6.b(r12)
            if (r12 == 0) goto L_0x00ec
            java.util.List r6 = r12.getAdMaterialList()
            if (r6 == 0) goto L_0x00ec
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            r6 = r6 ^ r3
            if (r6 != r3) goto L_0x00ec
            java.util.List r6 = r12.getAdMaterialList()
            if (r6 == 0) goto L_0x00b7
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
            r7 = r5
        L_0x0099:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L_0x00b7
            java.lang.Object r8 = r6.next()
            int r9 = r7 + 1
            if (r7 >= 0) goto L_0x00aa
            kotlin.collections.CollectionsKt.u()
        L_0x00aa:
            com.transsion.ad.monopoly.model.AdMaterialList r8 = (com.transsion.ad.monopoly.model.AdMaterialList) r8
            boolean r7 = r8.getDownloadMaterialSuccess()
            if (r7 != 0) goto L_0x00b5
            r4.element = r5
            goto L_0x004f
        L_0x00b5:
            r7 = r9
            goto L_0x0099
        L_0x00b7:
            com.transsion.ad.monopoly.plan.AdPlanSourceManager r6 = com.transsion.ad.monopoly.plan.AdPlanSourceManager.f51524a
            boolean r11 = r6.b(r11)
            if (r11 == 0) goto L_0x004f
            com.transsion.ad.monopoly.model.MbAdImage r11 = r12.getExtImage()
            if (r11 == 0) goto L_0x004f
            com.transsion.ad.monopoly.model.MbAdImage r11 = r12.getExtImage()
            r6 = 0
            if (r11 == 0) goto L_0x00d1
            java.lang.String r11 = r11.getUrl()
            goto L_0x00d2
        L_0x00d1:
            r11 = r6
        L_0x00d2:
            boolean r11 = android.text.TextUtils.isEmpty(r11)
            if (r11 != 0) goto L_0x004f
            com.transsion.ad.monopoly.model.MbAdImage r11 = r12.getExtImage()
            if (r11 == 0) goto L_0x00e2
            java.lang.String r6 = r11.getPath()
        L_0x00e2:
            boolean r11 = android.text.TextUtils.isEmpty(r6)
            if (r11 == 0) goto L_0x004f
            r4.element = r5
            goto L_0x004f
        L_0x00ec:
            r4.element = r5
            goto L_0x004f
        L_0x00f0:
            r4.element = r5
            goto L_0x004f
        L_0x00f4:
            boolean r11 = r4.element
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.a(r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.manager.AdPlansRequestManager.h(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v12, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v8, resolved type: java.lang.String} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00e6 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object i(com.transsion.ad.monopoly.model.MbAdPlansDto r13, java.lang.String r14, kotlin.coroutines.Continuation r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof com.transsion.ad.monopoly.manager.AdPlansRequestManager$checkResult$1
            if (r0 == 0) goto L_0x0013
            r0 = r15
            com.transsion.ad.monopoly.manager.AdPlansRequestManager$checkResult$1 r0 = (com.transsion.ad.monopoly.manager.AdPlansRequestManager$checkResult$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.monopoly.manager.AdPlansRequestManager$checkResult$1 r0 = new com.transsion.ad.monopoly.manager.AdPlansRequestManager$checkResult$1
            r0.<init>(r12, r15)
        L_0x0018:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0066
            if (r2 == r5) goto L_0x0059
            if (r2 == r4) goto L_0x0049
            if (r2 != r3) goto L_0x0041
            java.lang.Object r13 = r0.L$3
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r14 = r0.L$2
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r1 = r0.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.L$0
            oi.a r0 = (oi.a) r0
            kotlin.ResultKt.b(r15)
            r6 = r0
            goto L_0x00ea
        L_0x0041:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x0049:
            java.lang.Object r13 = r0.L$2
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r14 = r0.L$1
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r2 = r0.L$0
            com.transsion.ad.monopoly.model.MbAdPlansDto r2 = (com.transsion.ad.monopoly.model.MbAdPlansDto) r2
            kotlin.ResultKt.b(r15)
            goto L_0x00c3
        L_0x0059:
            java.lang.Object r13 = r0.L$1
            r14 = r13
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r13 = r0.L$0
            com.transsion.ad.monopoly.model.MbAdPlansDto r13 = (com.transsion.ad.monopoly.model.MbAdPlansDto) r13
            kotlin.ResultKt.b(r15)
            goto L_0x008e
        L_0x0066:
            kotlin.ResultKt.b(r15)
            if (r13 == 0) goto L_0x0076
            com.transsion.ad.monopoly.model.MbAdPlansBean r15 = r13.getData()
            if (r15 == 0) goto L_0x0076
            java.util.List r15 = r15.getAdPlans()
            goto L_0x0077
        L_0x0076:
            r15 = 0
        L_0x0077:
            if (r15 == 0) goto L_0x0159
            com.transsion.ad.monopoly.model.MbAdPlansBean r15 = r13.getData()
            java.util.List r15 = r15.getAdPlans()
            r0.L$0 = r13
            r0.L$1 = r14
            r0.label = r5
            java.lang.Object r15 = r12.h(r15, r0)
            if (r15 != r1) goto L_0x008e
            return r1
        L_0x008e:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto L_0x0159
            com.transsion.ad.monopoly.model.MbAdPlansBean r15 = r13.getData()
            java.lang.String r15 = r15.getVersion()
            java.lang.String r15 = java.lang.String.valueOf(r15)
            ri.c r2 = ri.c.f63032a
            r2.j(r14, r15)
            com.transsion.ad.strategy.f r2 = com.transsion.ad.strategy.f.f51590a
            com.tencent.mmkv.MMKV r2 = r2.c()
            java.lang.String r6 = "non_ad_plan_version"
            r2.putString(r6, r15)
            r0.L$0 = r13
            r0.L$1 = r14
            r0.L$2 = r15
            r0.label = r4
            java.lang.Object r2 = r12.j(r15, r14, r0)
            if (r2 != r1) goto L_0x00c1
            return r1
        L_0x00c1:
            r2 = r13
            r13 = r15
        L_0x00c3:
            com.transsion.ad.monopoly.model.MbAdPlansBean r15 = r2.getData()
            java.util.List r15 = r15.getAdPlans()
            r12.k(r15)
            oi.a r15 = oi.a.f62864a
            java.lang.String r2 = r12.p()
            com.transsion.ad.monopoly.manager.AdPlansStorageManager r4 = com.transsion.ad.monopoly.manager.AdPlansStorageManager.f51511a
            r0.L$0 = r15
            r0.L$1 = r2
            r0.L$2 = r14
            r0.L$3 = r13
            r0.label = r3
            java.lang.Object r0 = r4.j(r0)
            if (r0 != r1) goto L_0x00e7
            return r1
        L_0x00e7:
            r6 = r15
            r15 = r0
            r1 = r2
        L_0x00ea:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = " --> checkResult() --> 更新完计划且下载完素材,新计划可用 --> lastVersion = "
            r0.append(r1)
            r0.append(r14)
            java.lang.String r14 = " --> newVersion = "
            r0.append(r14)
            r0.append(r13)
            java.lang.String r13 = " --> size = "
            r0.append(r13)
            r0.append(r15)
            java.lang.String r7 = r0.toString()
            r10 = 6
            r11 = 0
            r8 = 0
            r9 = 0
            oi.a.c(r6, r7, r8, r9, r10, r11)
            com.transsion.ad.MBAd r13 = com.transsion.ad.MBAd.f51109a
            com.transsion.ad.MBAd$a r13 = r13.c()
            if (r13 == 0) goto L_0x0159
            boolean r13 = r13.l()
            if (r13 != r5) goto L_0x0159
            ti.h r13 = ti.h.f63660a
            com.transsion.ad.a r14 = com.transsion.ad.a.f51138a
            java.lang.String r15 = r14.b()
            java.util.Map r15 = r13.e(r15)
            java.lang.String r14 = r14.b()
            java.lang.String r13 = r13.g(r14)
            oi.a r0 = oi.a.f62864a
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r1 = "fileSizeMap = "
            r14.append(r1)
            r14.append(r15)
            java.lang.String r15 = " --> folderSizeFormatted = "
            r14.append(r15)
            r14.append(r13)
            java.lang.String r1 = r14.toString()
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            oi.a.c(r0, r1, r2, r3, r4, r5)
        L_0x0159:
            kotlin.Unit r13 = kotlin.Unit.f74408a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.manager.AdPlansRequestManager.i(com.transsion.ad.monopoly.model.MbAdPlansDto, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: java.lang.String} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object j(java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.transsion.ad.monopoly.manager.AdPlansRequestManager$deleteExpireAdPlan$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.transsion.ad.monopoly.manager.AdPlansRequestManager$deleteExpireAdPlan$1 r0 = (com.transsion.ad.monopoly.manager.AdPlansRequestManager$deleteExpireAdPlan$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.monopoly.manager.AdPlansRequestManager$deleteExpireAdPlan$1 r0 = new com.transsion.ad.monopoly.manager.AdPlansRequestManager$deleteExpireAdPlan$1
            r0.<init>(r6, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 != r3) goto L_0x0032
            java.lang.Object r7 = r0.L$1
            r8 = r7
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r0.L$0
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.b(r9)
            goto L_0x0055
        L_0x0032:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003a:
            kotlin.ResultKt.b(r9)
            boolean r9 = android.text.TextUtils.isEmpty(r7)
            if (r9 == 0) goto L_0x0046
            kotlin.Unit r7 = kotlin.Unit.f74408a
            return r7
        L_0x0046:
            com.transsion.ad.monopoly.manager.AdPlansStorageManager r9 = com.transsion.ad.monopoly.manager.AdPlansStorageManager.f51511a
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r3
            java.lang.Object r9 = r9.f(r7, r0)
            if (r9 != r1) goto L_0x0055
            return r1
        L_0x0055:
            oi.a r0 = oi.a.f62864a
            java.lang.String r9 = r6.p()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r9)
            java.lang.String r9 = " --> deleteExpireAdPlan() --> newVersion = "
            r1.append(r9)
            r1.append(r7)
            java.lang.String r7 = " -- lastVersion = "
            r1.append(r7)
            r1.append(r8)
            java.lang.String r7 = " --> 删除过期计划 -- success"
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            oi.a.c(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r7 = kotlin.Unit.f74408a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.manager.AdPlansRequestManager.j(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void k(List list) {
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AdPlans adPlans = (AdPlans) it.next();
            List<AdMaterialList> adMaterialList = adPlans.getAdMaterialList();
            if (adMaterialList != null) {
                for (AdMaterialList adMaterialList2 : adMaterialList) {
                    String str = null;
                    if (Intrinsics.c(AdMaterialList.NON_AD_TYPE_TEXT, adMaterialList2.getType())) {
                        MbAdImage image = adMaterialList2.getImage();
                        if (image != null) {
                            str = image.getPath();
                        }
                        hashSet.add(str);
                    } else {
                        MbAdVideo video = adMaterialList2.getVideo();
                        if (video != null) {
                            str = video.getPath();
                        }
                        hashSet.add(str);
                    }
                }
            }
            if (!TextUtils.isEmpty(adPlans.getAdvertiserAvatarPath())) {
                hashSet.add(adPlans.getAdvertiserAvatarPath());
            }
        }
        String b11 = a.f51138a.b();
        char c11 = File.separatorChar;
        h.f63660a.c(new File(b11 + c11), hashSet);
        oi.a aVar = oi.a.f62864a;
        String p11 = p();
        oi.a.c(aVar, p11 + " --> deleteExpireMaterial() --> 删除过期资源 -- success", 0, false, 6, (Object) null);
    }

    private final boolean l(AdPlans adPlans) {
        String str;
        MbAdImage mbAdImage;
        List<AdMaterialList> adMaterialList;
        int i11;
        Integer size;
        String str2 = null;
        if (adPlans != null) {
            str = adPlans.getAdvertiserAvatar();
        } else {
            str = null;
        }
        String m11 = m(str);
        if (adPlans != null) {
            adPlans.setAdvertiserAvatarPath(m11);
        }
        if (adPlans != null) {
            mbAdImage = adPlans.getExtImage();
        } else {
            mbAdImage = null;
        }
        n(mbAdImage);
        if (!(adPlans == null || (adMaterialList = adPlans.getAdMaterialList()) == null)) {
            Iterator it = adMaterialList.iterator();
            if (it.hasNext()) {
                AdMaterialList adMaterialList2 = (AdMaterialList) it.next();
                if (Intrinsics.c(adMaterialList2.getType(), AdMaterialList.NON_AD_TYPE_TEXT)) {
                    MbAdImage image = adMaterialList2.getImage();
                    if (image != null) {
                        str2 = image.getUrl();
                    }
                } else {
                    MbAdVideo video = adMaterialList2.getVideo();
                    if (video != null) {
                        str2 = video.getUrl();
                    }
                }
                String c11 = a0.c(str2);
                String str3 = a.f51138a.b() + File.separatorChar + c11 + "." + "mineType";
                File file = new File(str3);
                if (Intrinsics.c(adMaterialList2.getType(), AdMaterialList.NON_AD_TYPE_VIDEO)) {
                    MbAdVideo video2 = adMaterialList2.getVideo();
                    if (video2 == null || (size = video2.getSize()) == null) {
                        i11 = 1;
                    } else {
                        i11 = size.intValue();
                    }
                    if (!file.isFile() || !file.exists() || file.length() <= 0) {
                        boolean a11 = com.transsion.ad.strategy.h.f51592a.a(str2, str3);
                        long length = file.length();
                        if (!a11 || length < ((long) i11)) {
                            oi.a.c(oi.a.f62864a, f51508a.p() + " --> downloadAdPlan() --> 视频素材下载失败 -- adPlans.id = " + adPlans.getId() + " downloadFileSuccess = " + a11 + " -- localFileSize = " + length + " -- remoteFileSize = " + i11 + " destination = " + str3, 6, false, 4, (Object) null);
                            return false;
                        }
                        MbAdVideo video3 = adMaterialList2.getVideo();
                        if (video3 != null) {
                            video3.setPath(str3);
                        }
                        adMaterialList2.setDownloadMaterialSuccess(true);
                        return true;
                    }
                    MbAdVideo video4 = adMaterialList2.getVideo();
                    if (video4 != null) {
                        video4.setPath(str3);
                    }
                    adMaterialList2.setDownloadMaterialSuccess(true);
                    return true;
                } else if (!file.isFile() || !file.exists() || file.length() <= 0) {
                    boolean a12 = com.transsion.ad.strategy.h.f51592a.a(str2, str3);
                    long length2 = file.length();
                    if (!a12 || length2 <= 0) {
                        oi.a.c(oi.a.f62864a, f51508a.p() + " --> downloadAdPlan() --> 图片素材下载失败 -- adPlans.id = " + adPlans.getId() + " downloadFileSuccess = " + a12 + " -- localFileSize = " + length2 + " -- destination = " + str3, 6, false, 4, (Object) null);
                    } else {
                        MbAdImage image2 = adMaterialList2.getImage();
                        if (image2 != null) {
                            image2.setPath(str3);
                        }
                        adMaterialList2.setDownloadMaterialSuccess(true);
                        return true;
                    }
                } else {
                    MbAdImage image3 = adMaterialList2.getImage();
                    if (image3 != null) {
                        image3.setPath(str3);
                    }
                    adMaterialList2.setDownloadMaterialSuccess(true);
                    return true;
                }
            }
        }
        return false;
    }

    private final String m(String str) {
        String c11 = a0.c(str);
        String str2 = a.f51138a.b() + File.separatorChar + c11 + "." + "mineType";
        if (!h.f63660a.h(str2) && !com.transsion.ad.strategy.h.f51592a.a(str, str2)) {
            return "";
        }
        return str2;
    }

    private final void n(MbAdImage mbAdImage) {
        if (mbAdImage != null && !TextUtils.isEmpty(mbAdImage.getUrl())) {
            String url = mbAdImage.getUrl();
            String c11 = a0.c(url);
            String str = a.f51138a.b() + File.separatorChar + c11 + "." + "mineType";
            if (h.f63660a.h(str)) {
                mbAdImage.setPath(str);
            } else if (com.transsion.ad.strategy.h.f51592a.a(url, str)) {
                mbAdImage.setPath(str);
            }
        }
    }

    private final Object o(AdPlans adPlans, Continuation continuation) {
        AdPlans adPlans2 = adPlans;
        AdPlanSourceManager adPlanSourceManager = AdPlanSourceManager.f51524a;
        if (adPlanSourceManager.j(adPlans2) || adPlanSourceManager.e(adPlans2) || adPlanSourceManager.g(adPlans2) || adPlanSourceManager.l(adPlans2)) {
            oi.a aVar = oi.a.f62864a;
            String p11 = p();
            String adSource = adPlans.getAdSource();
            String name = adPlans.getName();
            String id2 = adPlans.getId();
            oi.a.c(aVar, p11 + " --> downloadMaterialAndSaveAdPlans() --> PS虚拟计划和、Hi虚拟计划 --> 不需要下载素材的 --> " + adSource + " --> adPlan.name = " + name + " --> adPlan.id = " + id2, 0, false, 6, (Object) null);
            AdMaterialList adMaterialList = new AdMaterialList((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (MbAdImage) null, (MbAdVideo) null, false, (RecommendInfo) null, (PsLinkAdPlan) null, (String) null, 8191, (DefaultConstructorMarker) null);
            adMaterialList.setDownloadMaterialSuccess(true);
            adPlans2.setAdMaterialList(CollectionsKt.e(adMaterialList));
            Object w11 = w(adPlans, continuation);
            if (w11 == IntrinsicsKt.f()) {
                return w11;
            }
            return Unit.f74408a;
        } else if (!l(adPlans)) {
            return Unit.f74408a;
        } else {
            Object w12 = w(adPlans, continuation);
            if (w12 == IntrinsicsKt.f()) {
                return w12;
            }
            return Unit.f74408a;
        }
    }

    private final String p() {
        String simpleName = AdPlansRequestManager.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final pi.a q() {
        return (pi.a) f51509b.getValue();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x01af A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x01b0  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x01c1 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object r(com.transsion.ad.monopoly.model.MbAdPlansDto r22, java.lang.String r23, kotlin.coroutines.Continuation r24) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = r23
            r3 = r24
            boolean r4 = r3 instanceof com.transsion.ad.monopoly.manager.AdPlansRequestManager$handleResponse$1
            if (r4 == 0) goto L_0x001b
            r4 = r3
            com.transsion.ad.monopoly.manager.AdPlansRequestManager$handleResponse$1 r4 = (com.transsion.ad.monopoly.manager.AdPlansRequestManager$handleResponse$1) r4
            int r5 = r4.label
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L_0x001b
            int r5 = r5 - r6
            r4.label = r5
            goto L_0x0020
        L_0x001b:
            com.transsion.ad.monopoly.manager.AdPlansRequestManager$handleResponse$1 r4 = new com.transsion.ad.monopoly.manager.AdPlansRequestManager$handleResponse$1
            r4.<init>(r0, r3)
        L_0x0020:
            java.lang.Object r3 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r6 = r4.label
            r7 = 3
            r8 = 2
            r9 = 0
            r10 = 1
            if (r6 == 0) goto L_0x0060
            if (r6 == r10) goto L_0x004e
            if (r6 == r8) goto L_0x0041
            if (r6 != r7) goto L_0x0039
            kotlin.ResultKt.b(r3)
            goto L_0x01c2
        L_0x0039:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0041:
            java.lang.Object r1 = r4.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r4.L$0
            com.transsion.ad.monopoly.model.MbAdPlansDto r2 = (com.transsion.ad.monopoly.model.MbAdPlansDto) r2
            kotlin.ResultKt.b(r3)
            goto L_0x01b5
        L_0x004e:
            java.lang.Object r1 = r4.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r4.L$0
            com.transsion.ad.monopoly.model.MbAdPlansDto r2 = (com.transsion.ad.monopoly.model.MbAdPlansDto) r2
            kotlin.ResultKt.b(r3)
            r20 = r2
            r2 = r1
            r1 = r20
            goto L_0x01a3
        L_0x0060:
            kotlin.ResultKt.b(r3)
            r3 = 0
            if (r1 != 0) goto L_0x008d
            oi.a r11 = oi.a.f62864a
            java.lang.String r1 = r21.p()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r1)
            java.lang.String r1 = " --> handleResponse() --> mbAdConfig == null --> lastVersion = "
            r4.append(r1)
            r4.append(r2)
            java.lang.String r12 = r4.toString()
            r15 = 4
            r16 = 0
            r13 = 6
            r14 = 0
            oi.a.c(r11, r12, r13, r14, r15, r16)
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.a(r3)
            return r1
        L_0x008d:
            com.transsion.ad.monopoly.model.MbAdPlansBean r6 = r22.getData()
            if (r6 == 0) goto L_0x0098
            java.lang.String r6 = r6.getVersion()
            goto L_0x0099
        L_0x0098:
            r6 = r9
        L_0x0099:
            java.lang.String r6 = java.lang.String.valueOf(r6)
            com.transsion.ad.monopoly.model.MbAdPlansBean r11 = r22.getData()
            if (r11 == 0) goto L_0x00b2
            java.util.List r11 = r11.getAdPlans()
            if (r11 == 0) goto L_0x00b2
            int r11 = r11.size()
            java.lang.Integer r11 = kotlin.coroutines.jvm.internal.Boxing.d(r11)
            goto L_0x00b3
        L_0x00b2:
            r11 = r9
        L_0x00b3:
            java.lang.String r12 = r22.getCode()
            java.lang.String r13 = "0"
            boolean r12 = kotlin.jvm.internal.Intrinsics.c(r12, r13)
            java.lang.String r13 = " --> newVersion = "
            if (r12 != 0) goto L_0x00f1
            oi.a r14 = oi.a.f62864a
            java.lang.String r1 = r21.p()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r1)
            java.lang.String r1 = " --> handleResponse() --> mbAdConfig.code != 0 --> lastVersion = "
            r4.append(r1)
            r4.append(r2)
            r4.append(r13)
            r4.append(r6)
            java.lang.String r15 = r4.toString()
            r18 = 4
            r19 = 0
            r16 = 6
            r17 = 0
            oi.a.c(r14, r15, r16, r17, r18, r19)
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.a(r3)
            return r1
        L_0x00f1:
            com.transsion.ad.strategy.s r12 = com.transsion.ad.strategy.s.f51602a
            com.transsion.ad.monopoly.model.MbAdPlansBean r14 = r22.getData()
            r12.d(r14)
            com.transsion.ad.strategy.d r12 = com.transsion.ad.strategy.d.f51589a
            com.transsion.ad.monopoly.model.MbAdPlansBean r14 = r22.getData()
            r12.e(r14)
            com.transsion.ad.scene.d r12 = com.transsion.ad.scene.d.f51562a
            r12.g(r1)
            boolean r12 = android.text.TextUtils.equals(r2, r6)
            if (r12 == 0) goto L_0x013e
            oi.a r14 = oi.a.f62864a
            java.lang.String r1 = r21.p()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            java.lang.String r1 = " --> handleResponse() --> 版本号一致，服务端不会下发list 省流量 --> lastVersion = "
            r3.append(r1)
            r3.append(r2)
            r3.append(r13)
            r3.append(r6)
            java.lang.String r15 = r3.toString()
            r18 = 6
            r19 = 0
            r16 = 0
            r17 = 0
            oi.a.c(r14, r15, r16, r17, r18, r19)
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.a(r10)
            return r1
        L_0x013e:
            ri.c r12 = ri.c.f63032a
            r12.i(r2, r6)
            oi.a r12 = oi.a.f62864a
            java.lang.String r14 = r21.p()
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r14)
            java.lang.String r14 = " --> handleResponse() --> lastVersion = "
            r15.append(r14)
            r15.append(r2)
            r15.append(r13)
            r15.append(r6)
            java.lang.String r13 = " --> size = "
            r15.append(r13)
            r15.append(r11)
            java.lang.String r11 = " --> 开始增量更新"
            r15.append(r11)
            java.lang.String r15 = r15.toString()
            r18 = 6
            r19 = 0
            r16 = 0
            r17 = 0
            r14 = r12
            oi.a.c(r14, r15, r16, r17, r18, r19)
            java.lang.String r11 = r21.p()
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r11)
            java.lang.String r11 = " --> handleResponse() --> 保证计划关闭的及时性，将不是最新版本的计划标记为不可用 --> isValid = false"
            r13.append(r11)
            java.lang.String r15 = r13.toString()
            oi.a.c(r14, r15, r16, r17, r18, r19)
            com.transsion.ad.monopoly.manager.AdPlansStorageManager r11 = com.transsion.ad.monopoly.manager.AdPlansStorageManager.f51511a
            r4.L$0 = r1
            r4.L$1 = r2
            r4.label = r10
            java.lang.Object r3 = r11.u(r3, r6, r4)
            if (r3 != r5) goto L_0x01a3
            return r5
        L_0x01a3:
            r4.L$0 = r1
            r4.L$1 = r2
            r4.label = r8
            java.lang.Object r3 = r0.v(r1, r4)
            if (r3 != r5) goto L_0x01b0
            return r5
        L_0x01b0:
            r20 = r2
            r2 = r1
            r1 = r20
        L_0x01b5:
            r4.L$0 = r9
            r4.L$1 = r9
            r4.label = r7
            java.lang.Object r1 = r0.i(r2, r1, r4)
            if (r1 != r5) goto L_0x01c2
            return r5
        L_0x01c2:
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.a(r10)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.manager.AdPlansRequestManager.r(com.transsion.ad.monopoly.model.MbAdPlansDto, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public static final pi.a s() {
        return (pi.a) c.f2522e.a().h(pi.a.class);
    }

    public static /* synthetic */ Object u(AdPlansRequestManager adPlansRequestManager, String str, Function1 function1, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            function1 = null;
        }
        return adPlansRequestManager.t(str, function1, continuation);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00ff  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0136  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x013b  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0158  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x01c3  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0208 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0209  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object v(com.transsion.ad.monopoly.model.MbAdPlansDto r26, kotlin.coroutines.Continuation r27) {
        /*
            r25 = this;
            r0 = r27
            boolean r1 = r0 instanceof com.transsion.ad.monopoly.manager.AdPlansRequestManager$saveAndDownload$1
            if (r1 == 0) goto L_0x0017
            r1 = r0
            com.transsion.ad.monopoly.manager.AdPlansRequestManager$saveAndDownload$1 r1 = (com.transsion.ad.monopoly.manager.AdPlansRequestManager$saveAndDownload$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0017
            int r2 = r2 - r3
            r1.label = r2
            r2 = r25
            goto L_0x001e
        L_0x0017:
            com.transsion.ad.monopoly.manager.AdPlansRequestManager$saveAndDownload$1 r1 = new com.transsion.ad.monopoly.manager.AdPlansRequestManager$saveAndDownload$1
            r2 = r25
            r1.<init>(r2, r0)
        L_0x001e:
            java.lang.Object r0 = r1.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r4 = r1.label
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = 1
            r9 = 0
            if (r4 == 0) goto L_0x0073
            if (r4 == r8) goto L_0x005f
            if (r4 == r7) goto L_0x004e
            if (r4 == r6) goto L_0x004e
            if (r4 != r5) goto L_0x0046
            java.lang.Object r4 = r1.L$2
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r10 = r1.L$1
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r11 = r1.L$0
            com.transsion.ad.monopoly.model.MbAdPlansDto r11 = (com.transsion.ad.monopoly.model.MbAdPlansDto) r11
            kotlin.ResultKt.b(r0)
            goto L_0x0253
        L_0x0046:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x004e:
            java.lang.Object r4 = r1.L$2
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r10 = r1.L$1
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r11 = r1.L$0
            com.transsion.ad.monopoly.model.MbAdPlansDto r11 = (com.transsion.ad.monopoly.model.MbAdPlansDto) r11
            kotlin.ResultKt.b(r0)
            goto L_0x01b9
        L_0x005f:
            java.lang.Object r4 = r1.L$3
            com.transsion.ad.monopoly.model.AdPlans r4 = (com.transsion.ad.monopoly.model.AdPlans) r4
            java.lang.Object r10 = r1.L$2
            java.util.Iterator r10 = (java.util.Iterator) r10
            java.lang.Object r11 = r1.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r1.L$0
            com.transsion.ad.monopoly.model.MbAdPlansDto r12 = (com.transsion.ad.monopoly.model.MbAdPlansDto) r12
            kotlin.ResultKt.b(r0)
            goto L_0x00cf
        L_0x0073:
            kotlin.ResultKt.b(r0)
            if (r26 == 0) goto L_0x0083
            com.transsion.ad.monopoly.model.MbAdPlansBean r0 = r26.getData()
            if (r0 == 0) goto L_0x0083
            java.lang.String r0 = r0.getVersion()
            goto L_0x0084
        L_0x0083:
            r0 = r9
        L_0x0084:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            if (r26 == 0) goto L_0x0259
            com.transsion.ad.monopoly.model.MbAdPlansBean r4 = r26.getData()
            if (r4 == 0) goto L_0x0259
            java.util.List r4 = r4.getAdPlans()
            if (r4 == 0) goto L_0x0259
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
            r10 = r4
            r4 = r1
            r1 = r0
            r0 = r26
        L_0x00a1:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L_0x0259
            java.lang.Object r11 = r10.next()
            com.transsion.ad.monopoly.model.AdPlans r11 = (com.transsion.ad.monopoly.model.AdPlans) r11
            com.transsion.ad.monopoly.manager.AdPlansStorageManager r12 = com.transsion.ad.monopoly.manager.AdPlansStorageManager.f51511a
            java.lang.String r13 = r11.getId()
            r4.L$0 = r0
            r4.L$1 = r1
            r4.L$2 = r10
            r4.L$3 = r11
            r4.label = r8
            java.lang.Object r12 = r12.n(r13, r4)
            if (r12 != r3) goto L_0x00c4
            return r3
        L_0x00c4:
            r23 = r12
            r12 = r0
            r0 = r23
            r24 = r11
            r11 = r1
            r1 = r4
            r4 = r24
        L_0x00cf:
            com.transsion.ad.db.plan.MbAdDbPlans r0 = (com.transsion.ad.db.plan.MbAdDbPlans) r0
            r4.setVersion(r11)
            r4.setValid(r8)
            com.transsion.ad.monopoly.model.MbAdPlansBean r13 = r12.getData()
            com.transsion.ad.monopoly.model.CtxAttributeConfig r13 = r13.getCtxAttributeConfig()
            r4.setCtxAttributeConfig(r13)
            com.transsion.ad.monopoly.model.MbAdPlansBean r13 = r12.getData()
            java.lang.String r13 = r13.getCountryCode()
            r4.setCountryCode(r13)
            java.lang.String r13 = " --> adPlan.id = "
            if (r0 == 0) goto L_0x0209
            com.transsion.ad.monopoly.plan.AdPlansTransform r14 = com.transsion.ad.monopoly.plan.AdPlansTransform.f51526a
            com.transsion.ad.monopoly.model.AdPlans r14 = r14.b(r0)
            if (r14 == 0) goto L_0x0106
            java.util.List r15 = r14.getAdMaterialList()
            if (r15 == 0) goto L_0x0106
            java.lang.Object r15 = kotlin.collections.CollectionsKt.u0(r15)
            com.transsion.ad.monopoly.model.AdMaterialList r15 = (com.transsion.ad.monopoly.model.AdMaterialList) r15
            goto L_0x0107
        L_0x0106:
            r15 = r9
        L_0x0107:
            if (r15 == 0) goto L_0x010e
            boolean r15 = r15.getDownloadMaterialSuccess()
            goto L_0x010f
        L_0x010e:
            r15 = 0
        L_0x010f:
            if (r14 == 0) goto L_0x0118
            com.transsion.ad.monopoly.model.CtxAttributeConfig r8 = r4.getCtxAttributeConfig()
            r14.setCtxAttributeConfig(r8)
        L_0x0118:
            java.lang.String r8 = r4.getVersion()
            r0.setVersion(r8)
            boolean r8 = r4.isValid()
            r0.setValid(r8)
            java.lang.String r8 = r0.getShowDate()
            ti.p r16 = ti.p.f63667a
            java.lang.String r5 = r16.c()
            boolean r5 = android.text.TextUtils.equals(r8, r5)
            if (r5 == 0) goto L_0x013b
            java.lang.Integer r5 = r0.getShowedTimes()
            goto L_0x013c
        L_0x013b:
            r5 = r9
        L_0x013c:
            java.lang.String r8 = r0.getShowDate()
            r4.setShowDate(r8)
            r4.setShowedTimes(r5)
            if (r15 == 0) goto L_0x01c3
            java.lang.String r5 = r0.getAdPlanUpdateTime()
            java.lang.String r8 = r4.getAdPlanUpdateTime()
            boolean r5 = android.text.TextUtils.equals(r5, r8)
            if (r5 != 0) goto L_0x0158
            goto L_0x01c3
        L_0x0158:
            if (r14 == 0) goto L_0x015f
            java.util.List r5 = r14.getAdMaterialList()
            goto L_0x0160
        L_0x015f:
            r5 = r9
        L_0x0160:
            r4.setAdMaterialList(r5)
            if (r14 == 0) goto L_0x016a
            java.lang.String r5 = r14.getAdvertiserAvatarPath()
            goto L_0x016b
        L_0x016a:
            r5 = r9
        L_0x016b:
            r4.setAdvertiserAvatarPath(r5)
            oi.a r17 = oi.a.f62864a
            com.transsion.ad.monopoly.manager.AdPlansRequestManager r5 = f51508a
            java.lang.String r5 = r5.p()
            java.lang.String r8 = r4.getName()
            java.lang.String r4 = r4.getId()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r5)
            java.lang.String r5 = " --> saveAndDownload() --> 广告计划已存在数据库 --> 内容 无无无 变化 --> 将DB数据赋值给DataBean --> adPlan.name = "
            r14.append(r5)
            r14.append(r8)
            r14.append(r13)
            r14.append(r4)
            java.lang.String r18 = r14.toString()
            r21 = 2
            r22 = 0
            r19 = 0
            r20 = 0
            oi.a.c(r17, r18, r19, r20, r21, r22)
            com.transsion.ad.monopoly.manager.AdPlansStorageManager r4 = com.transsion.ad.monopoly.manager.AdPlansStorageManager.f51511a
            r1.L$0 = r12
            r1.L$1 = r11
            r1.L$2 = r10
            r1.L$3 = r9
            r1.label = r6
            java.lang.Object r0 = r4.p(r0, r1)
            if (r0 != r3) goto L_0x01b6
            return r3
        L_0x01b6:
            r4 = r10
            r10 = r11
            r11 = r12
        L_0x01b9:
            r0 = r11
            r5 = 4
        L_0x01bb:
            r23 = r4
            r4 = r1
            r1 = r10
            r10 = r23
            goto L_0x0256
        L_0x01c3:
            oi.a r17 = oi.a.f62864a
            com.transsion.ad.monopoly.manager.AdPlansRequestManager r0 = f51508a
            java.lang.String r5 = r0.p()
            java.lang.String r8 = r4.getName()
            java.lang.String r14 = r4.getId()
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r5)
            java.lang.String r5 = " --> saveAndDownload() --> 广告计划已存在数据库 --> 内容 有有有 变化 --> 下载素材、更新数据库 --> adPlan.name = "
            r15.append(r5)
            r15.append(r8)
            r15.append(r13)
            r15.append(r14)
            java.lang.String r18 = r15.toString()
            r21 = 2
            r22 = 0
            r19 = 0
            r20 = 0
            oi.a.c(r17, r18, r19, r20, r21, r22)
            r1.L$0 = r12
            r1.L$1 = r11
            r1.L$2 = r10
            r1.L$3 = r9
            r1.label = r7
            java.lang.Object r0 = r0.o(r4, r1)
            if (r0 != r3) goto L_0x01b6
            return r3
        L_0x0209:
            oi.a r17 = oi.a.f62864a
            com.transsion.ad.monopoly.manager.AdPlansRequestManager r0 = f51508a
            java.lang.String r5 = r0.p()
            java.lang.String r8 = r4.getName()
            java.lang.String r14 = r4.getId()
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r5)
            java.lang.String r5 = " --> saveAndDownload() --> 广告计划不存在数据库 --> 下载素材、保存数据库 --> adPlan.name = "
            r15.append(r5)
            r15.append(r8)
            r15.append(r13)
            r15.append(r14)
            java.lang.String r18 = r15.toString()
            r21 = 6
            r22 = 0
            r19 = 0
            r20 = 0
            oi.a.c(r17, r18, r19, r20, r21, r22)
            r1.L$0 = r12
            r1.L$1 = r11
            r1.L$2 = r10
            r1.L$3 = r9
            r5 = 4
            r1.label = r5
            java.lang.Object r0 = r0.o(r4, r1)
            if (r0 != r3) goto L_0x0250
            return r3
        L_0x0250:
            r4 = r10
            r10 = r11
            r11 = r12
        L_0x0253:
            r0 = r11
            goto L_0x01bb
        L_0x0256:
            r8 = 1
            goto L_0x00a1
        L_0x0259:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.manager.AdPlansRequestManager.v(com.transsion.ad.monopoly.model.MbAdPlansDto, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object w(com.transsion.ad.monopoly.model.AdPlans r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.transsion.ad.monopoly.manager.AdPlansRequestManager$updateAdPlanToDatabase$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.transsion.ad.monopoly.manager.AdPlansRequestManager$updateAdPlanToDatabase$1 r0 = (com.transsion.ad.monopoly.manager.AdPlansRequestManager$updateAdPlanToDatabase$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.monopoly.manager.AdPlansRequestManager$updateAdPlanToDatabase$1 r0 = new com.transsion.ad.monopoly.manager.AdPlansRequestManager$updateAdPlanToDatabase$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            kotlin.ResultKt.b(r6)
            goto L_0x0045
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0031:
            kotlin.ResultKt.b(r6)
            com.transsion.ad.monopoly.plan.AdPlansTransform r6 = com.transsion.ad.monopoly.plan.AdPlansTransform.f51526a
            com.transsion.ad.db.plan.MbAdDbPlans r5 = r6.a(r5)
            com.transsion.ad.monopoly.manager.AdPlansStorageManager r6 = com.transsion.ad.monopoly.manager.AdPlansStorageManager.f51511a
            r0.label = r3
            java.lang.Object r5 = r6.p(r5, r0)
            if (r5 != r1) goto L_0x0045
            return r1
        L_0x0045:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.a(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.manager.AdPlansRequestManager.w(com.transsion.ad.monopoly.model.AdPlans, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x012e A[Catch:{ all -> 0x00f8 }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x012f A[Catch:{ all -> 0x00f8 }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0159 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x015a  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x016e A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x016f  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0178 A[Catch:{ all -> 0x003e }] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x018f A[Catch:{ all -> 0x003e }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01ae  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object t(java.lang.String r23, kotlin.jvm.functions.Function1 r24, kotlin.coroutines.Continuation r25) {
        /*
            r22 = this;
            r0 = r25
            java.lang.String r1 = ""
            boolean r2 = r0 instanceof com.transsion.ad.monopoly.manager.AdPlansRequestManager$requestNonAdPlanList$1
            if (r2 == 0) goto L_0x0019
            r2 = r0
            com.transsion.ad.monopoly.manager.AdPlansRequestManager$requestNonAdPlanList$1 r2 = (com.transsion.ad.monopoly.manager.AdPlansRequestManager$requestNonAdPlanList$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0019
            int r3 = r3 - r4
            r2.label = r3
            r3 = r22
            goto L_0x0020
        L_0x0019:
            com.transsion.ad.monopoly.manager.AdPlansRequestManager$requestNonAdPlanList$1 r2 = new com.transsion.ad.monopoly.manager.AdPlansRequestManager$requestNonAdPlanList$1
            r3 = r22
            r2.<init>(r3, r0)
        L_0x0020:
            java.lang.Object r0 = r2.result
            java.lang.Object r14 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r4 = r2.label
            r15 = 0
            r13 = 3
            r12 = 2
            r11 = 0
            r5 = 1
            if (r4 == 0) goto L_0x0065
            if (r4 == r5) goto L_0x0052
            if (r4 == r12) goto L_0x0049
            if (r4 != r13) goto L_0x0041
            java.lang.Object r1 = r2.L$0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            kotlin.ResultKt.b(r0)     // Catch:{ all -> 0x003e }
            goto L_0x0190
        L_0x003e:
            r0 = move-exception
            goto L_0x019d
        L_0x0041:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0049:
            java.lang.Object r1 = r2.L$0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            kotlin.ResultKt.b(r0)     // Catch:{ all -> 0x003e }
            goto L_0x0170
        L_0x0052:
            java.lang.Object r1 = r2.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r4 = r2.L$0
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            kotlin.ResultKt.b(r0)     // Catch:{ all -> 0x0061 }
            r5 = r1
            r1 = r12
            goto L_0x015e
        L_0x0061:
            r0 = move-exception
            r1 = r4
            goto L_0x019d
        L_0x0065:
            kotlin.ResultKt.b(r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = f51510c
            boolean r0 = r0.get()
            if (r0 == 0) goto L_0x0095
            oi.a r16 = oi.a.f62864a
            java.lang.String r0 = r22.p()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " --> requestNonAdPlanList() --> 正在请求中.... 稍后再试"
            r1.append(r0)
            java.lang.String r17 = r1.toString()
            r20 = 4
            r21 = 0
            r18 = 5
            r19 = 0
            oi.a.c(r16, r17, r18, r19, r20, r21)
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x0095:
            java.util.concurrent.atomic.AtomicBoolean r0 = f51510c
            r0.set(r5)
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x00f8 }
            com.transsion.ad.strategy.f r0 = com.transsion.ad.strategy.f.f51590a     // Catch:{ all -> 0x00f8 }
            com.tencent.mmkv.MMKV r4 = r0.c()     // Catch:{ all -> 0x00f8 }
            java.lang.String r6 = "non_ad_plan_version"
            java.lang.String r10 = r4.getString(r6, r1)     // Catch:{ all -> 0x00f8 }
            com.tencent.mmkv.MMKV r0 = r0.c()     // Catch:{ all -> 0x00f8 }
            java.lang.String r4 = "non_ad_scene_version"
            java.lang.String r8 = r0.getString(r4, r1)     // Catch:{ all -> 0x00f8 }
            oi.a r16 = oi.a.f62864a     // Catch:{ all -> 0x00f8 }
            com.transsion.ad.monopoly.manager.AdPlansRequestManager r0 = f51508a     // Catch:{ all -> 0x00f8 }
            java.lang.String r4 = r0.p()     // Catch:{ all -> 0x00f8 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x00f8 }
            r6.<init>()     // Catch:{ all -> 0x00f8 }
            r6.append(r4)     // Catch:{ all -> 0x00f8 }
            java.lang.String r4 = " --> requestNonAdPlanList() --> 开始请求广告配置接口 --> lastVersion = "
            r6.append(r4)     // Catch:{ all -> 0x00f8 }
            r6.append(r10)     // Catch:{ all -> 0x00f8 }
            java.lang.String r4 = " --> lastSceneVersion = "
            r6.append(r4)     // Catch:{ all -> 0x00f8 }
            r6.append(r8)     // Catch:{ all -> 0x00f8 }
            java.lang.String r4 = " --> url = "
            r6.append(r4)     // Catch:{ all -> 0x00f8 }
            r4 = r23
            r6.append(r4)     // Catch:{ all -> 0x00f8 }
            java.lang.String r17 = r6.toString()     // Catch:{ all -> 0x00f8 }
            r20 = 6
            r21 = 0
            r18 = 0
            r19 = 0
            oi.a.c(r16, r17, r18, r19, r20, r21)     // Catch:{ all -> 0x00f8 }
            com.transsion.ad.MBAd r4 = com.transsion.ad.MBAd.f51109a     // Catch:{ all -> 0x00f8 }
            com.transsion.ad.MBAd$a r6 = r4.c()     // Catch:{ all -> 0x00f8 }
            if (r6 == 0) goto L_0x00fd
            java.lang.String r6 = r6.a()     // Catch:{ all -> 0x00f8 }
            goto L_0x00fe
        L_0x00f8:
            r0 = move-exception
            r1 = r24
            goto L_0x019d
        L_0x00fd:
            r6 = r15
        L_0x00fe:
            boolean r6 = android.text.TextUtils.isEmpty(r6)     // Catch:{ all -> 0x00f8 }
            if (r6 == 0) goto L_0x010b
            vg.a$a r6 = vg.a.f27554a     // Catch:{ all -> 0x00f8 }
            java.lang.String r6 = r6.a()     // Catch:{ all -> 0x00f8 }
            goto L_0x0118
        L_0x010b:
            com.transsion.ad.MBAd$a r6 = r4.c()     // Catch:{ all -> 0x00f8 }
            if (r6 == 0) goto L_0x0117
            java.lang.String r6 = r6.a()     // Catch:{ all -> 0x00f8 }
            if (r6 != 0) goto L_0x0118
        L_0x0117:
            r6 = r1
        L_0x0118:
            pi.a r0 = r0.q()     // Catch:{ all -> 0x00f8 }
            com.transsion.ad.MBAd$a r4 = r4.c()     // Catch:{ all -> 0x00f8 }
            if (r4 == 0) goto L_0x012b
            java.lang.String r4 = r4.b()     // Catch:{ all -> 0x00f8 }
            if (r4 != 0) goto L_0x0129
            goto L_0x012b
        L_0x0129:
            r7 = r4
            goto L_0x012c
        L_0x012b:
            r7 = r1
        L_0x012c:
            if (r10 != 0) goto L_0x012f
            goto L_0x0130
        L_0x012f:
            r1 = r10
        L_0x0130:
            com.transsion.ad.strategy.AppManager r4 = com.transsion.ad.strategy.AppManager.f51575a     // Catch:{ all -> 0x00f8 }
            java.lang.String r16 = r4.a()     // Catch:{ all -> 0x00f8 }
            r9 = r24
            r2.L$0 = r9     // Catch:{ all -> 0x00f8 }
            r2.L$1 = r10     // Catch:{ all -> 0x00f8 }
            r2.label = r5     // Catch:{ all -> 0x00f8 }
            r17 = 0
            r18 = 16
            r19 = 0
            r4 = r0
            r5 = r7
            r7 = r1
            r9 = r17
            r0 = r10
            r10 = r16
            r1 = r11
            r11 = r2
            r1 = r12
            r12 = r18
            r13 = r19
            java.lang.Object r4 = pi.a.C0718a.a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)     // Catch:{ all -> 0x00f8 }
            if (r4 != r14) goto L_0x015a
            return r14
        L_0x015a:
            r5 = r0
            r0 = r4
            r4 = r24
        L_0x015e:
            com.transsion.ad.monopoly.model.MbAdPlansDto r0 = (com.transsion.ad.monopoly.model.MbAdPlansDto) r0     // Catch:{ all -> 0x0061 }
            com.transsion.ad.monopoly.manager.AdPlansRequestManager r6 = f51508a     // Catch:{ all -> 0x0061 }
            r2.L$0 = r4     // Catch:{ all -> 0x0061 }
            r2.L$1 = r15     // Catch:{ all -> 0x0061 }
            r2.label = r1     // Catch:{ all -> 0x0061 }
            java.lang.Object r0 = r6.r(r0, r5, r2)     // Catch:{ all -> 0x0061 }
            if (r0 != r14) goto L_0x016f
            return r14
        L_0x016f:
            r1 = r4
        L_0x0170:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x003e }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x003e }
            if (r1 == 0) goto L_0x0182
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.a(r0)     // Catch:{ all -> 0x003e }
            java.lang.Object r0 = r1.invoke(r0)     // Catch:{ all -> 0x003e }
            kotlin.Unit r0 = (kotlin.Unit) r0     // Catch:{ all -> 0x003e }
        L_0x0182:
            com.transsion.ad.ps.distribute.PSAdPlanRequestManager r0 = com.transsion.ad.ps.distribute.PSAdPlanRequestManager.f51542a     // Catch:{ all -> 0x003e }
            r2.L$0 = r1     // Catch:{ all -> 0x003e }
            r4 = 3
            r2.label = r4     // Catch:{ all -> 0x003e }
            java.lang.Object r0 = r0.b(r2)     // Catch:{ all -> 0x003e }
            if (r0 != r14) goto L_0x0190
            return r14
        L_0x0190:
            java.util.concurrent.atomic.AtomicBoolean r0 = f51510c     // Catch:{ all -> 0x003e }
            r2 = 0
            r0.set(r2)     // Catch:{ all -> 0x003e }
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x003e }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x003e }
            goto L_0x01a7
        L_0x019d:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x01a7:
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r0 != 0) goto L_0x01ae
            goto L_0x01e3
        L_0x01ae:
            java.util.concurrent.atomic.AtomicBoolean r2 = f51510c
            r4 = 0
            r2.set(r4)
            if (r1 == 0) goto L_0x01c0
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
            java.lang.Object r1 = r1.invoke(r2)
            kotlin.Unit r1 = (kotlin.Unit) r1
        L_0x01c0:
            oi.a r4 = oi.a.f62864a
            com.transsion.ad.monopoly.manager.AdPlansRequestManager r1 = f51508a
            java.lang.String r1 = r1.p()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r1 = " --> requestNonAdPlanList() --> fail fail fail --> 请求非标广告计划列表失败 it = "
            r2.append(r1)
            r2.append(r0)
            java.lang.String r5 = r2.toString()
            r8 = 4
            r9 = 0
            r6 = 6
            r7 = 0
            oi.a.c(r4, r5, r6, r7, r8, r9)
        L_0x01e3:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.manager.AdPlansRequestManager.t(java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
