package com.transsion.wrapperad;

import ak.k;
import android.app.Activity;
import android.os.Build;
import android.text.TextUtils;
import bg.c;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.ad.MBAd;
import com.transsion.ad.strategy.AdOverridePendingTransitionManager;
import com.transsion.baselib.report.l;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberSource;
import com.transsion.web.api.WebConstants;
import com.transsion.web.api.WebPageIdentity;
import com.transsion.wrapperad.h5.H5InterstitialAdProvider;
import com.transsion.wrapperad.h5.H5VideoAdProvider;
import com.transsion.wrapperadapi.H5AdStateEnum;
import com.transsion.wrapperadapi.IWrapperAdApi;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: source */
public final class WrapperAdProvider implements IWrapperAdApi {

    /* renamed from: a  reason: collision with root package name */
    public static final a f2152a = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class b implements hi.a {
        b() {
        }

        public void a(String str, AdOverridePendingTransitionManager.AdOverridePendingTransitionEnum adOverridePendingTransitionEnum) {
            Pair a11 = AdOverridePendingTransitionManager.f51569a.a(adOverridePendingTransitionEnum);
            Activity o11 = l.f1671a.o();
            Navigator K = TheRouter.c(WebPageIdentity.WEB_VIEW).K("url", str).K(WebConstants.PAGE_FROM, "MB_AD");
            if (o11 == null || o11.isFinishing() || o11.isDestroyed()) {
                k.p(K);
                return;
            }
            if (a11 != null) {
                o11.overridePendingTransition(((Number) a11.getFirst()).intValue(), ((Number) a11.getSecond()).intValue());
            }
            Navigator.x(K, o11, (c) null, 2, (Object) null);
        }

        public void b(String str) {
            Object obj;
            if (str != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    if (Build.VERSION.SDK_INT < 36) {
                        com.transsion.lib_web.cache.a.f55099a.f(str);
                    }
                    obj = Result.m1constructorimpl(Unit.f74408a);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m1constructorimpl(ResultKt.a(th2));
                }
                Result.m0boximpl(obj);
            }
        }

        public void c(String str) {
            Intrinsics.h(str, "sceneId");
            Activity b11 = com.blankj.utilcode.util.a.b();
            if (b11 != null) {
                IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
                if (iMemberApi != null) {
                    iMemberApi.a(b11, MemberSource.SOURCE_AD, (zm.b) null, false, str);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00ad A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00bf A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.transsion.wrapperad.WrapperAdProvider$initAd$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.transsion.wrapperad.WrapperAdProvider$initAd$1 r0 = (com.transsion.wrapperad.WrapperAdProvider$initAd$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.wrapperad.WrapperAdProvider$initAd$1 r0 = new com.transsion.wrapperad.WrapperAdProvider$initAd$1
            r0.<init>(r8, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L_0x0041
            if (r2 == r6) goto L_0x003d
            if (r2 == r5) goto L_0x0039
            if (r2 != r4) goto L_0x0031
            kotlin.ResultKt.b(r9)
            goto L_0x00c0
        L_0x0031:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x0039:
            kotlin.ResultKt.b(r9)
            goto L_0x00ae
        L_0x003d:
            kotlin.ResultKt.b(r9)
            goto L_0x0056
        L_0x0041:
            kotlin.ResultKt.b(r9)
            kotlinx.coroutines.a2 r9 = kotlinx.coroutines.y0.c()
            com.transsion.wrapperad.WrapperAdProvider$initAd$2 r2 = new com.transsion.wrapperad.WrapperAdProvider$initAd$2
            r2.<init>(r3)
            r0.label = r6
            java.lang.Object r9 = kotlinx.coroutines.i.g(r9, r2, r0)
            if (r9 != r1) goto L_0x0056
            return r1
        L_0x0056:
            com.transsion.ad.MBAd r9 = com.transsion.ad.MBAd.f51109a
            com.transsion.ad.MBAd$b r2 = new com.transsion.ad.MBAd$b
            r2.<init>()
            java.lang.String r7 = "2301069UF9YjuO"
            com.transsion.ad.MBAd$b r2 = r2.g(r7)
            r7 = 0
            com.transsion.ad.MBAd$b r2 = r2.d(r7)
            com.transsion.ad.MBAd$b r2 = r2.i(r7)
            com.transsion.ad.strategy.AppManager$AppEnum r7 = com.transsion.ad.strategy.AppManager.AppEnum.APP_MOVIE_BOX
            com.transsion.ad.MBAd$b r2 = r2.e(r7)
            java.lang.String r7 = "HotStartScene"
            com.transsion.ad.MBAd$b r2 = r2.h(r7)
            java.lang.String r7 = "/wefeed-mobile-bff/ad/config"
            com.transsion.ad.MBAd$b r2 = r2.c(r7)
            com.tn.lib.net.dns.or.CacheIpPool r7 = com.tn.lib.net.dns.or.CacheIpPool.f1506a
            java.lang.String r7 = r7.l()
            com.transsion.ad.MBAd$b r2 = r2.b(r7)
            com.transsion.ad.MBAd$b r2 = r2.j(r6)
            com.transsion.ad.MBAd$b r2 = r2.k(r6)
            com.transsion.ad.MBAd$b r2 = r2.l(r6)
            com.transsion.ad.MBAd$b r2 = r2.m(r6)
            com.transsion.wrapperad.WrapperAdProvider$b r6 = new com.transsion.wrapperad.WrapperAdProvider$b
            r6.<init>()
            com.transsion.ad.MBAd$b r2 = r2.f(r6)
            com.transsion.ad.MBAd$a r2 = r2.a()
            r0.label = r5
            java.lang.Object r9 = r9.e(r2, r0)
            if (r9 != r1) goto L_0x00ae
            return r1
        L_0x00ae:
            kotlinx.coroutines.a2 r9 = kotlinx.coroutines.y0.c()
            com.transsion.wrapperad.WrapperAdProvider$initAd$4 r2 = new com.transsion.wrapperad.WrapperAdProvider$initAd$4
            r2.<init>(r3)
            r0.label = r4
            java.lang.Object r9 = kotlinx.coroutines.i.g(r9, r2, r0)
            if (r9 != r1) goto L_0x00c0
            return r1
        L_0x00c0:
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.wrapperad.WrapperAdProvider.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void b(String str, jy.a aVar) {
        Object obj;
        Intrinsics.h(aVar, "callback");
        if (TextUtils.isEmpty(str)) {
            aVar.onAdStateCallback(H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL.getValue(), "adConfig is empty");
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            if (str == null) {
                str = "{}";
            }
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("sceneId");
            if (TextUtils.isEmpty(optString)) {
                aVar.onAdStateCallback(H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL.getValue(), "sceneId is empty");
                return;
            }
            int optInt = jSONObject.optInt("adType");
            if (optInt == 3) {
                H5VideoAdProvider.f70275a.h(optString, aVar);
            } else if (optInt == 4) {
                H5InterstitialAdProvider.f70271a.f(optString, aVar);
            }
            obj = Result.m1constructorimpl(Unit.f74408a);
            Throwable r32 = Result.m4exceptionOrNullimpl(obj);
            if (r32 != null) {
                aVar.onAdStateCallback(H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL.getValue(), r32.getMessage());
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public Object c(Continuation continuation) {
        Object f11 = MBAd.f51109a.f("/wefeed-mobile-bff/ad/config", continuation);
        if (f11 == IntrinsicsKt.f()) {
            return f11;
        }
        return Unit.f74408a;
    }
}
