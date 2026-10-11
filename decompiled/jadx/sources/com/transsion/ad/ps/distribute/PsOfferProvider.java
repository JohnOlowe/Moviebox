package com.transsion.ad.ps.distribute;

import android.text.TextUtils;
import com.blankj.utilcode.util.o;
import com.transsion.ad.db.pslink.PsLinkAdPlan;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.model.MbAdImage;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.ps.model.PsLinkAdInfo;
import com.transsion.ad.ps.model.RecommendInfo;
import java.util.ArrayList;
import java.util.Calendar;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import oi.a;
import ti.p;

/* compiled from: source */
public final class PsOfferProvider {

    /* renamed from: a  reason: collision with root package name */
    public static final PsOfferProvider f51552a = new PsOfferProvider();

    private PsOfferProvider() {
    }

    private final void b(AdPlans adPlans, AdMaterialList adMaterialList, PsLinkAdPlan psLinkAdPlan) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        AdPlans adPlans2 = adPlans;
        AdMaterialList adMaterialList2 = adMaterialList;
        if (psLinkAdPlan != null) {
            PsLinkAdInfo psLinkAdInfo = (PsLinkAdInfo) o.d(psLinkAdPlan.getPsLinkAdInfoStr(), PsLinkAdInfo.class);
            RecommendInfo recommendInfo = (RecommendInfo) o.d(psLinkAdPlan.getPsInfoJson(), RecommendInfo.class);
            adMaterialList.setPsLinkAdPlan(psLinkAdPlan);
            adMaterialList2.setDownloadMaterialSuccess(true);
            adMaterialList2.setType(AdMaterialList.NON_AD_TYPE_TEXT);
            String str8 = null;
            if (psLinkAdInfo != null) {
                str = psLinkAdInfo.getTitle();
            } else {
                str = null;
            }
            adMaterialList2.setTitle(str);
            if (psLinkAdInfo != null) {
                str2 = psLinkAdInfo.getDesc();
            } else {
                str2 = null;
            }
            adMaterialList2.setDesc(str2);
            adMaterialList2.setPsRecommendInfo(recommendInfo);
            if (psLinkAdInfo != null) {
                str3 = psLinkAdInfo.getUrl();
            } else {
                str3 = null;
            }
            if (psLinkAdInfo != null) {
                str4 = psLinkAdInfo.getPath();
            } else {
                str4 = null;
            }
            adMaterialList2.setImage(new MbAdImage((String) null, str3, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, str4, (String) null, (String) null, 3581, (DefaultConstructorMarker) null));
            if (psLinkAdInfo != null) {
                str5 = psLinkAdInfo.getButtonText();
            } else {
                str5 = null;
            }
            adMaterialList2.setButtonText(str5);
            if (adPlans2 != null) {
                if (psLinkAdInfo != null) {
                    str6 = psLinkAdInfo.getAdvertiserName();
                } else {
                    str6 = null;
                }
                adPlans2.setAdvertiserName(str6);
                if (psLinkAdInfo != null) {
                    str7 = psLinkAdInfo.getAdvertiserAvatar();
                } else {
                    str7 = null;
                }
                adPlans2.setAdvertiserAvatar(str7);
                if (psLinkAdInfo != null) {
                    str8 = psLinkAdInfo.getAdvertiserAvatarPath();
                }
                adPlans2.setAdvertiserAvatarPath(str8);
            }
            if (adPlans2 != null) {
                adPlans2.setExtImage(new MbAdImage((String) null, adPlans.getAdvertiserAvatar(), (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, adPlans.getAdvertiserAvatarPath(), (String) null, (String) null, 3581, (DefaultConstructorMarker) null));
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0143 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0144  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0163  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01cc A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(com.transsion.ad.monopoly.model.AdPlans r24, kotlin.coroutines.Continuation r25) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = r25
            boolean r3 = r2 instanceof com.transsion.ad.ps.distribute.PsOfferProvider$getAvailablePsOffer$1
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.transsion.ad.ps.distribute.PsOfferProvider$getAvailablePsOffer$1 r3 = (com.transsion.ad.ps.distribute.PsOfferProvider$getAvailablePsOffer$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.label = r4
            goto L_0x001e
        L_0x0019:
            com.transsion.ad.ps.distribute.PsOfferProvider$getAvailablePsOffer$1 r3 = new com.transsion.ad.ps.distribute.PsOfferProvider$getAvailablePsOffer$1
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r5 = r3.label
            r6 = 3
            r7 = 2
            r8 = 1
            r9 = 0
            if (r5 == 0) goto L_0x0088
            if (r5 == r8) goto L_0x0076
            if (r5 == r7) goto L_0x005f
            if (r5 != r6) goto L_0x0057
            boolean r1 = r3.Z$0
            int r5 = r3.I$2
            int r8 = r3.I$1
            int r10 = r3.I$0
            java.lang.Object r11 = r3.L$3
            com.transsion.ad.ps.model.RecommendInfo r11 = (com.transsion.ad.ps.model.RecommendInfo) r11
            java.lang.Object r12 = r3.L$2
            com.transsion.ad.db.pslink.PsLinkAdPlan r12 = (com.transsion.ad.db.pslink.PsLinkAdPlan) r12
            java.lang.Object r13 = r3.L$1
            android.app.Application r13 = (android.app.Application) r13
            java.lang.Object r14 = r3.L$0
            java.lang.String r14 = (java.lang.String) r14
            kotlin.ResultKt.b(r2)
        L_0x004d:
            r2 = r14
            r22 = r12
            r12 = r5
            r5 = r10
            r10 = r13
            r13 = r22
            goto L_0x015d
        L_0x0057:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x005f:
            boolean r1 = r3.Z$0
            int r5 = r3.I$2
            int r8 = r3.I$1
            int r10 = r3.I$0
            java.lang.Object r11 = r3.L$1
            android.app.Application r11 = (android.app.Application) r11
            java.lang.Object r12 = r3.L$0
            java.lang.String r12 = (java.lang.String) r12
            kotlin.ResultKt.b(r2)
            r13 = r11
            r14 = r12
            goto L_0x012e
        L_0x0076:
            java.lang.Object r1 = r3.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r5 = r3.L$0
            com.transsion.ad.monopoly.model.AdPlans r5 = (com.transsion.ad.monopoly.model.AdPlans) r5
            kotlin.ResultKt.b(r2)
            r22 = r2
            r2 = r1
            r1 = r5
            r5 = r22
            goto L_0x00a4
        L_0x0088:
            kotlin.ResultKt.b(r2)
            if (r1 == 0) goto L_0x01d2
            java.lang.String r2 = r24.getExtAdSlot()
            if (r2 != 0) goto L_0x0095
            goto L_0x01d2
        L_0x0095:
            com.transsion.ad.ps.distribute.PsDbManager r5 = com.transsion.ad.ps.distribute.PsDbManager.f51547a
            r3.L$0 = r1
            r3.L$1 = r2
            r3.label = r8
            java.lang.Object r5 = r5.f(r2, r3)
            if (r5 != r4) goto L_0x00a4
            return r4
        L_0x00a4:
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            if (r5 != 0) goto L_0x00b2
            com.transsion.ad.ps.distribute.PsAdPlanRetryManager r2 = com.transsion.ad.ps.distribute.PsAdPlanRetryManager.f51545a
            r2.b(r1)
            return r9
        L_0x00b2:
            int r8 = r5 * 5
            com.transsion.ad.MBAd r10 = com.transsion.ad.MBAd.f51109a
            boolean r10 = r10.g()
            if (r10 == 0) goto L_0x00de
            oi.a r11 = oi.a.f62864a
            java.lang.String r10 = r23.d()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r10)
            java.lang.String r10 = " --> getAvailableAdPlan() --> maxAttempts = "
            r12.append(r10)
            r12.append(r8)
            java.lang.String r12 = r12.toString()
            r15 = 2
            r16 = 0
            r13 = 0
            r14 = 0
            oi.a.k(r11, r12, r13, r14, r15, r16)
        L_0x00de:
            boolean r1 = r0.g(r1)
            android.app.Application r10 = com.blankj.utilcode.util.Utils.a()
            r11 = 0
        L_0x00e7:
            if (r11 >= r5) goto L_0x01d2
            int r11 = r11 + 1
            if (r11 <= r8) goto L_0x010e
            oi.a r12 = oi.a.f62864a
            java.lang.String r1 = r23.d()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r1 = " --> getAvailableAdPlan() --> 赶紧找开发，出现死循环了、赶紧找开发，出现死循环了、赶紧找开发，出现死循环了"
            r2.append(r1)
            java.lang.String r13 = r2.toString()
            r16 = 4
            r17 = 0
            r14 = 6
            r15 = 0
            oi.a.k(r12, r13, r14, r15, r16, r17)
            return r9
        L_0x010e:
            com.transsion.ad.ps.distribute.PsDbManager r12 = com.transsion.ad.ps.distribute.PsDbManager.f51547a
            r3.L$0 = r2
            r3.L$1 = r10
            r3.L$2 = r9
            r3.L$3 = r9
            r3.I$0 = r5
            r3.I$1 = r8
            r3.I$2 = r11
            r3.Z$0 = r1
            r3.label = r7
            java.lang.Object r12 = r12.h(r2, r3)
            if (r12 != r4) goto L_0x0129
            return r4
        L_0x0129:
            r14 = r2
            r13 = r10
            r2 = r12
            r10 = r5
            r5 = r11
        L_0x012e:
            r12 = r2
            com.transsion.ad.db.pslink.PsLinkAdPlan r12 = (com.transsion.ad.db.pslink.PsLinkAdPlan) r12
            if (r12 != 0) goto L_0x0134
            return r9
        L_0x0134:
            java.lang.String r2 = r12.getPsInfoJson()
            java.lang.Class<com.transsion.ad.ps.model.RecommendInfo> r11 = com.transsion.ad.ps.model.RecommendInfo.class
            java.lang.Object r2 = com.blankj.utilcode.util.o.d(r2, r11)
            r11 = r2
            com.transsion.ad.ps.model.RecommendInfo r11 = (com.transsion.ad.ps.model.RecommendInfo) r11
            if (r11 != 0) goto L_0x0144
            return r9
        L_0x0144:
            r3.L$0 = r14
            r3.L$1 = r13
            r3.L$2 = r12
            r3.L$3 = r11
            r3.I$0 = r10
            r3.I$1 = r8
            r3.I$2 = r5
            r3.Z$0 = r1
            r3.label = r6
            java.lang.Object r2 = r0.i(r12, r3)
            if (r2 != r4) goto L_0x004d
            return r4
        L_0x015d:
            boolean r14 = r0.h(r13)
            if (r14 == 0) goto L_0x01ce
            r14 = r1 ^ 1
            int r15 = r11.isOffer()
            if (r15 == r14) goto L_0x019d
            oi.a r16 = oi.a.f62864a
            java.lang.String r13 = r23.d()
            int r11 = r11.isOffer()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r13)
            java.lang.String r13 = " --> getAvailablePsOffer() --> 计划类型与Offer类型不匹配，跳过 --> isReferral="
            r14.append(r13)
            r14.append(r1)
            java.lang.String r13 = " --> isOffer="
            r14.append(r13)
            r14.append(r11)
            java.lang.String r17 = r14.toString()
            r20 = 6
            r21 = 0
            r18 = 0
            r19 = 0
            oi.a.k(r16, r17, r18, r19, r20, r21)
            goto L_0x01ce
        L_0x019d:
            java.lang.Integer r14 = r11.getAdType()
            com.transsion.ad.ps.model.PSAdTypeEnum r15 = com.transsion.ad.ps.model.PSAdTypeEnum.PS_AD_TYPE_USER_ACQUISITION_0
            int r15 = r15.getValue()
            if (r14 != 0) goto L_0x01aa
            goto L_0x01b1
        L_0x01aa:
            int r6 = r14.intValue()
            if (r6 != r15) goto L_0x01b1
            return r13
        L_0x01b1:
            com.transsion.ad.ps.model.PSAdTypeEnum r6 = com.transsion.ad.ps.model.PSAdTypeEnum.PS_AD_TYPE_USER_RETENTION_1
            int r6 = r6.getValue()
            if (r14 != 0) goto L_0x01ba
            goto L_0x01cd
        L_0x01ba:
            int r14 = r14.intValue()
            if (r14 != r6) goto L_0x01cd
            ti.e r6 = ti.e.f63655a
            java.lang.String r11 = r11.getPackageName()
            boolean r6 = r6.a(r10, r11)
            if (r6 == 0) goto L_0x01ce
            return r13
        L_0x01cd:
            return r9
        L_0x01ce:
            r11 = r12
            r6 = 3
            goto L_0x00e7
        L_0x01d2:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.ps.distribute.PsOfferProvider.c(com.transsion.ad.monopoly.model.AdPlans, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final String d() {
        String simpleName = PsOfferProvider.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final boolean f(String str) {
        try {
            Result.Companion companion = Result.Companion;
            if (str == null) {
                return true;
            }
            if (StringsKt.q0(str)) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            for (String n12 : StringsKt.S0(str, new String[]{","}, false, 0, 6, (Object) null)) {
                Integer v11 = StringsKt.v(StringsKt.n1(n12).toString());
                if (v11 != null) {
                    arrayList.add(v11);
                }
            }
            return CollectionsKt.W0(arrayList).contains(Integer.valueOf(Calendar.getInstance().get(11)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Object r82 = Result.m1constructorimpl(ResultKt.a(th2));
            if (Result.m4exceptionOrNullimpl(r82) != null) {
                r82 = Boolean.FALSE;
            }
            return ((Boolean) r82).booleanValue();
        }
    }

    private final boolean h(PsLinkAdPlan psLinkAdPlan) {
        int i11;
        int i12;
        Integer showMax = psLinkAdPlan.getShowMax();
        if (showMax == null || showMax.intValue() != 0) {
            int showedTimes = psLinkAdPlan.getShowedTimes();
            Integer showMax2 = psLinkAdPlan.getShowMax();
            if (showMax2 != null) {
                i12 = showMax2.intValue();
            } else {
                i12 = 0;
            }
            if (showedTimes >= i12) {
                a.k(a.f62864a, d() + " --> isTimesAvailable() --> 不符合展示条件 --> id = " + psLinkAdPlan.getId() + " --> showedTimes = " + psLinkAdPlan.getShowedTimes() + " --> showMax = " + psLinkAdPlan.getShowMax(), 5, false, 4, (Object) null);
                return false;
            }
        }
        Integer clickMax = psLinkAdPlan.getClickMax();
        if (clickMax == null || clickMax.intValue() != 0) {
            int clickedTimes = psLinkAdPlan.getClickedTimes();
            Integer clickMax2 = psLinkAdPlan.getClickMax();
            if (clickMax2 != null) {
                i11 = clickMax2.intValue();
            } else {
                i11 = 0;
            }
            if (clickedTimes >= i11) {
                a.k(a.f62864a, d() + " --> isTimesAvailable() --> 不符合展示条件 --> id = " + psLinkAdPlan.getId() + " --> clickedTimes = " + psLinkAdPlan.getClickedTimes() + " --> clickMax = " + psLinkAdPlan.getClickMax(), 5, false, 4, (Object) null);
                return false;
            }
        }
        if (f(psLinkAdPlan.getShowHours())) {
            return true;
        }
        int i13 = Calendar.getInstance().get(11);
        a.k(a.f62864a, d() + " --> isTimesAvailable() --> 不符合展示条件 --> id = " + psLinkAdPlan.getId() + " --> showHours = " + psLinkAdPlan.getShowHours() + " --> currentHour = " + i13, 5, false, 4, (Object) null);
        return false;
    }

    private final Object i(PsLinkAdPlan psLinkAdPlan, Continuation continuation) {
        String str;
        if (psLinkAdPlan != null) {
            str = psLinkAdPlan.getShowDate();
        } else {
            str = null;
        }
        if (!TextUtils.equals(str, p.f63667a.c())) {
            if (psLinkAdPlan != null) {
                psLinkAdPlan.setShowedTimes(0);
            }
            if (psLinkAdPlan != null) {
                psLinkAdPlan.setClickedTimes(0);
            }
        }
        if (psLinkAdPlan != null) {
            psLinkAdPlan.setUpdateTimestamp(Boxing.e(System.currentTimeMillis()));
        }
        Object n11 = PsDbManager.f51547a.n(psLinkAdPlan, continuation);
        if (n11 == IntrinsicsKt.f()) {
            return n11;
        }
        return Unit.f74408a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e(com.transsion.ad.monopoly.model.AdPlans r24, kotlin.coroutines.Continuation r25) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = r25
            boolean r3 = r2 instanceof com.transsion.ad.ps.distribute.PsOfferProvider$getPsAdPlans$1
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.transsion.ad.ps.distribute.PsOfferProvider$getPsAdPlans$1 r3 = (com.transsion.ad.ps.distribute.PsOfferProvider$getPsAdPlans$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.label = r4
            goto L_0x001e
        L_0x0019:
            com.transsion.ad.ps.distribute.PsOfferProvider$getPsAdPlans$1 r3 = new com.transsion.ad.ps.distribute.PsOfferProvider$getPsAdPlans$1
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r5 = r3.label
            r6 = 1
            if (r5 == 0) goto L_0x003b
            if (r5 != r6) goto L_0x0033
            java.lang.Object r1 = r3.L$0
            com.transsion.ad.monopoly.model.AdPlans r1 = (com.transsion.ad.monopoly.model.AdPlans) r1
            kotlin.ResultKt.b(r2)
            goto L_0x0049
        L_0x0033:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x003b:
            kotlin.ResultKt.b(r2)
            r3.L$0 = r1
            r3.label = r6
            java.lang.Object r2 = r0.c(r1, r3)
            if (r2 != r4) goto L_0x0049
            return r4
        L_0x0049:
            com.transsion.ad.db.pslink.PsLinkAdPlan r2 = (com.transsion.ad.db.pslink.PsLinkAdPlan) r2
            if (r2 != 0) goto L_0x0053
            r1 = 0
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.a(r1)
            return r1
        L_0x0053:
            com.transsion.ad.monopoly.model.AdMaterialList r3 = new com.transsion.ad.monopoly.model.AdMaterialList
            r21 = 8191(0x1fff, float:1.1478E-41)
            r22 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r7 = r3
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            if (r1 == 0) goto L_0x0078
            java.util.List r4 = kotlin.collections.CollectionsKt.e(r3)
            r1.setAdMaterialList(r4)
        L_0x0078:
            r0.b(r1, r3, r2)
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.a(r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.ps.distribute.PsOfferProvider.e(com.transsion.ad.monopoly.model.AdPlans, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean g(AdPlans adPlans) {
        String str;
        if (adPlans != null) {
            str = adPlans.getAdSource();
        } else {
            str = null;
        }
        return TextUtils.equals(str, AdPlanSourceManager.AdPlanEnum.AD_PLAN_AD_SOURCE_PS_REFERRAL.getValue());
    }
}
