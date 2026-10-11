package com.transsion.rewardscenter.task.ad;

import android.content.Context;
import com.cloud.hisavana.sdk.common.bean.TaNativeInfo;
import com.cloud.hisavana.sdk.data.bean.response.AdsDTO;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hisavana.common.bean.TAdNativeInfo;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingSspNativeManager;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.ad.scene.d;
import com.transsion.rewardscenter.task.ad.v;
import com.transsion.rewardscenter.utils.o;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenterapi.MemberTaskItem;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import lg.a;

/* compiled from: source */
public abstract class BaseStageTaskAdHelper {

    /* renamed from: e  reason: collision with root package name */
    public static final b f59886e = new b((DefaultConstructorMarker) null);

    /* renamed from: f  reason: collision with root package name */
    public static final int f59887f = 8;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final Context f59888a;

    /* renamed from: b  reason: collision with root package name */
    private final n0 f59889b;

    /* renamed from: c  reason: collision with root package name */
    private long f59890c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public a f59891d;

    /* compiled from: source */
    public interface a {
        void a(Integer num);

        void b();

        void start();
    }

    /* compiled from: source */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public BaseStageTaskAdHelper(Context context, n0 n0Var) {
        Intrinsics.h(context, "context");
        this.f59888a = context;
        this.f59889b = n0Var;
    }

    public static /* synthetic */ void A(BaseStageTaskAdHelper baseStageTaskAdHelper, v vVar, Function0 function0, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 2) != 0) {
                function0 = null;
            }
            baseStageTaskAdHelper.z(vVar, function0);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startClaim");
    }

    public void c(v.c cVar) {
        Intrinsics.h(cVar, "data");
    }

    public final long e(String str) {
        JsonElement jsonElement;
        JsonObject b11 = d.f51562a.b(str);
        if (b11 == null || (jsonElement = b11.get("expDuration")) == null) {
            return 30000;
        }
        return jsonElement.getAsLong();
    }

    public final void f(Function0 function0) {
        Unit unit;
        if (u.f59977a.j() != null) {
            if (function0 != null) {
                function0.invoke();
                unit = Unit.f74408a;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        n0 n0Var = this.f59889b;
        if (n0Var != null) {
            t1 unused = k.d(n0Var, (CoroutineContext) null, (CoroutineStart) null, new BaseStageTaskAdHelper$fetchMemberAdTaskInfo$2$1(function0, (Continuation<? super BaseStageTaskAdHelper$fetchMemberAdTaskInfo$2$1>) null), 3, (Object) null);
        }
    }

    public final String g(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        List<AdMaterialList> adMaterialList;
        AdMaterialList adMaterialList2;
        RecommendInfo psRecommendInfo;
        String packageName;
        AdsDTO adItem;
        Intrinsics.h(biddingIntermediateMaterialBean, "adBean");
        if (biddingIntermediateMaterialBean.getNativeInfo() != null) {
            TAdNativeInfo nativeInfo = biddingIntermediateMaterialBean.getNativeInfo();
            if (nativeInfo == null || (packageName = nativeInfo.getPackageName()) == null) {
                return "";
            }
        } else if (biddingIntermediateMaterialBean.getSspNativeInfo() != null) {
            TaNativeInfo sspNativeInfo = biddingIntermediateMaterialBean.getSspNativeInfo();
            if (sspNativeInfo == null || (adItem = sspNativeInfo.getAdItem()) == null) {
                return "";
            }
            String psPackageName = adItem.getPsPackageName();
            if (psPackageName == null || psPackageName.length() == 0) {
                packageName = adItem.getPackageName();
            } else {
                packageName = adItem.getPsPackageName();
            }
            if (packageName == null) {
                return "";
            }
        } else {
            AdPlans plans = biddingIntermediateMaterialBean.getPlans();
            if (plans == null || (adMaterialList = plans.getAdMaterialList()) == null || (adMaterialList2 = adMaterialList.get(0)) == null || (psRecommendInfo = adMaterialList2.getPsRecommendInfo()) == null || (packageName = psRecommendInfo.getPackageName()) == null) {
                return "";
            }
        }
        return packageName;
    }

    public final long h() {
        return this.f59890c;
    }

    public final boolean i(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        AdMaterialList adMaterialList;
        RecommendInfo psRecommendInfo;
        Integer adType;
        List<AdMaterialList> adMaterialList2;
        AdsDTO adItem;
        Integer pullNewestLive;
        AdsDTO adItem2;
        Integer pullNewestLive2;
        Intrinsics.h(biddingIntermediateMaterialBean, "adBean");
        if (biddingIntermediateMaterialBean.getSspNativeInfo() != null) {
            TaNativeInfo sspNativeInfo = biddingIntermediateMaterialBean.getSspNativeInfo();
            if (sspNativeInfo == null || (adItem2 = sspNativeInfo.getAdItem()) == null || (pullNewestLive2 = adItem2.getPullNewestLive()) == null || pullNewestLive2.intValue() != 1) {
                TaNativeInfo sspNativeInfo2 = biddingIntermediateMaterialBean.getSspNativeInfo();
                if (!(sspNativeInfo2 == null || (adItem = sspNativeInfo2.getAdItem()) == null || (pullNewestLive = adItem.getPullNewestLive()) == null || pullNewestLive.intValue() != 2)) {
                    return true;
                }
            } else if (!o.f60166a.a(this.f59888a, g(biddingIntermediateMaterialBean))) {
                return true;
            }
        } else {
            AdPlans plans = biddingIntermediateMaterialBean.getPlans();
            if (plans == null || (adMaterialList2 = plans.getAdMaterialList()) == null) {
                adMaterialList = null;
            } else {
                adMaterialList = (AdMaterialList) CollectionsKt.k0(adMaterialList2);
            }
            if (!(adMaterialList == null || (psRecommendInfo = adMaterialList.getPsRecommendInfo()) == null || (adType = psRecommendInfo.getAdType()) == null || adType.intValue() != 0)) {
                return true;
            }
        }
        return false;
    }

    public final boolean j(v.a aVar) {
        AdTaskState adTaskState;
        if (aVar != null) {
            adTaskState = aVar.e();
        } else {
            adTaskState = null;
        }
        if (adTaskState != AdTaskState.DOWNLOADING || aVar.g() <= 0 || System.currentTimeMillis() - aVar.g() <= 180000) {
            return false;
        }
        return true;
    }

    public final boolean k(v.c cVar) {
        AdTaskState adTaskState;
        if (cVar != null) {
            adTaskState = cVar.e();
        } else {
            adTaskState = null;
        }
        if (adTaskState != AdTaskState.DOWNLOADING || cVar.g() <= 0 || System.currentTimeMillis() - cVar.g() <= 180000) {
            return false;
        }
        return true;
    }

    public final boolean l(v.c cVar) {
        if (cVar == null || cVar.e() != AdTaskState.PLAYING) {
            return false;
        }
        cVar.q(System.currentTimeMillis() - this.f59890c);
        a.C0299a aVar = lg.a.f27369a;
        long j11 = cVar.j();
        a.C0299a.f(aVar, "StageTaskAd", "----> onResume playedTime: " + j11, false, 4, (Object) null);
        if (cVar.j() >= e(cVar.c().getSceneId())) {
            cVar.m(AdTaskState.PLAYED);
            u.f59977a.v(cVar.i(), cVar.e());
            return true;
        }
        p.a(false, "Play for 30 seconds to get the reward.");
        cVar.m(AdTaskState.CLAIMED_STAGE1);
        u.f59977a.v(cVar.i(), cVar.e());
        return true;
    }

    public final boolean m(v.a aVar) {
        boolean z10;
        boolean z11;
        if (aVar == null) {
            return false;
        }
        if (aVar.e() == AdTaskState.DOWNLOADING) {
            if (o.f60166a.a(this.f59888a, aVar.i())) {
                aVar.m(AdTaskState.INSTALLED);
                u.f59977a.v(aVar.i(), aVar.e());
                z11 = false;
                z10 = true;
            } else if (j(aVar)) {
                aVar.m(AdTaskState.NORMAL);
                aVar.o(0);
                u.f59977a.v(aVar.i(), aVar.e());
                z10 = false;
                z11 = true;
            }
            if (!z10 || z11) {
                return true;
            }
            return false;
        }
        z10 = false;
        z11 = false;
        if (!z10) {
        }
        return true;
    }

    public final boolean n(v.c cVar) {
        boolean z10;
        boolean z11;
        if (cVar == null) {
            return false;
        }
        AdTaskState e11 = cVar.e();
        AdTaskState adTaskState = AdTaskState.NORMAL;
        if (e11 == adTaskState || cVar.e() == AdTaskState.DOWNLOADING) {
            if (o.f60166a.a(this.f59888a, cVar.i())) {
                cVar.m(AdTaskState.INSTALLED);
                u.f59977a.v(cVar.i(), cVar.e());
                z11 = false;
                z10 = true;
            } else if (k(cVar)) {
                cVar.m(adTaskState);
                cVar.o(0);
                u.f59977a.v(cVar.i(), cVar.e());
                z10 = false;
                z11 = true;
            }
            if (!z10 || z11) {
                return true;
            }
            return false;
        }
        z10 = false;
        z11 = false;
        if (!z10) {
        }
        return true;
    }

    public final void o() {
        this.f59890c = System.currentTimeMillis();
    }

    public final int q(String str) {
        JsonElement jsonElement;
        JsonObject b11 = d.f51562a.b(str);
        if (b11 == null || (jsonElement = b11.get("cooldownDays")) == null) {
            return 3;
        }
        return jsonElement.getAsInt();
    }

    public final void r() {
        if (v() > 0) {
            BiddingSspNativeManager.Companion.b(BiddingSspNativeManager.A, "MemberTaskStageNativeScene", (Map) null, 2, (Object) null);
        }
        if (u() > 0 || t() > 0) {
            BiddingSspNativeManager.Companion.b(BiddingSspNativeManager.A, "MemberTaskRegularNativeScene", (Map) null, 2, (Object) null);
        }
    }

    public final int s(MemberTaskItem memberTaskItem) {
        Integer totalProgress;
        int i11 = 0;
        if (memberTaskItem == null) {
            return 0;
        }
        Integer status = memberTaskItem.getStatus();
        if ((status != null && status.intValue() == 3) || (totalProgress = memberTaskItem.getTotalProgress()) == null) {
            return 0;
        }
        int intValue = totalProgress.intValue();
        Integer progress = memberTaskItem.getProgress();
        if (progress != null) {
            i11 = progress.intValue();
        }
        return intValue - i11;
    }

    public final int t() {
        return s(u.f59977a.g());
    }

    public final int u() {
        return s(u.f59977a.h());
    }

    public final int v() {
        return s(u.f59977a.j());
    }

    public final int w() {
        return s(u.f59977a.k());
    }

    public final void x(a aVar) {
        this.f59891d = aVar;
    }

    public final void y(String str, Integer num) {
        Intrinsics.h(str, "packageName");
        u.f59977a.u(str, num);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x006d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z(com.transsion.rewardscenter.task.ad.v r11, kotlin.jvm.functions.Function0 r12) {
        /*
            r10 = this;
            com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper$a r0 = r10.f59891d
            if (r0 == 0) goto L_0x0007
            r0.start()
        L_0x0007:
            boolean r0 = r11 instanceof com.transsion.rewardscenter.task.ad.v.c
            r1 = 0
            if (r0 == 0) goto L_0x0026
            r0 = r11
            com.transsion.rewardscenter.task.ad.v$c r0 = (com.transsion.rewardscenter.task.ad.v.c) r0
            com.transsion.rewardscenter.task.ad.AdTaskState r0 = r0.e()
            com.transsion.rewardscenter.task.ad.AdTaskState r2 = com.transsion.rewardscenter.task.ad.AdTaskState.INSTALLED
            if (r0 != r2) goto L_0x001e
            com.transsion.rewardscenter.task.ad.u r0 = com.transsion.rewardscenter.task.ad.u.f59977a
            com.transsion.rewardscenterapi.MemberTaskItem r0 = r0.j()
            goto L_0x0024
        L_0x001e:
            com.transsion.rewardscenter.task.ad.u r0 = com.transsion.rewardscenter.task.ad.u.f59977a
            com.transsion.rewardscenterapi.MemberTaskItem r0 = r0.k()
        L_0x0024:
            r3 = r0
            goto L_0x004d
        L_0x0026:
            boolean r0 = r11 instanceof com.transsion.rewardscenter.task.ad.v.a
            if (r0 == 0) goto L_0x0041
            r0 = r11
            com.transsion.rewardscenter.task.ad.v$a r0 = (com.transsion.rewardscenter.task.ad.v.a) r0
            boolean r0 = r0.k()
            if (r0 == 0) goto L_0x003a
            com.transsion.rewardscenter.task.ad.u r0 = com.transsion.rewardscenter.task.ad.u.f59977a
            com.transsion.rewardscenterapi.MemberTaskItem r0 = r0.h()
            goto L_0x0024
        L_0x003a:
            com.transsion.rewardscenter.task.ad.u r0 = com.transsion.rewardscenter.task.ad.u.f59977a
            com.transsion.rewardscenterapi.MemberTaskItem r0 = r0.g()
            goto L_0x0024
        L_0x0041:
            boolean r0 = r11 instanceof com.transsion.rewardscenter.task.ad.v.b
            if (r0 == 0) goto L_0x004c
            com.transsion.rewardscenter.task.ad.u r0 = com.transsion.rewardscenter.task.ad.u.f59977a
            com.transsion.rewardscenterapi.MemberTaskItem r0 = r0.i()
            goto L_0x0024
        L_0x004c:
            r3 = r1
        L_0x004d:
            if (r3 == 0) goto L_0x0069
            kotlinx.coroutines.n0 r0 = r10.f59889b
            if (r0 == 0) goto L_0x0067
            com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper$startClaim$1$1 r1 = new com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper$startClaim$1$1
            r7 = 0
            r2 = r1
            r4 = r10
            r5 = r11
            r6 = r12
            r2.<init>(r3, r4, r5, r6, r7)
            r8 = 3
            r9 = 0
            r5 = 0
            r6 = 0
            r4 = r0
            r7 = r1
            kotlinx.coroutines.t1 r1 = kotlinx.coroutines.k.d(r4, r5, r6, r7, r8, r9)
        L_0x0067:
            if (r1 != 0) goto L_0x0078
        L_0x0069:
            com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper$a r11 = r10.f59891d
            if (r11 == 0) goto L_0x0070
            r11.b()
        L_0x0070:
            r11 = 0
            java.lang.String r12 = "Failed to claim points."
            com.transsion.rewardscenter.utils.p.a(r11, r12)
            kotlin.Unit r11 = kotlin.Unit.f74408a
        L_0x0078:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper.z(com.transsion.rewardscenter.task.ad.v, kotlin.jvm.functions.Function0):void");
    }

    public void d() {
    }

    public final void p() {
    }
}
