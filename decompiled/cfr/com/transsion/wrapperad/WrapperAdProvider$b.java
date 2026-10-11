/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad;

import ak.k;
import android.app.Activity;
import android.os.Build;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.ad.strategy.AdOverridePendingTransitionManager;
import com.transsion.ad.strategy.AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum;
import com.transsion.baselib.report.l;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberSource;
import hi.a;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

public final class WrapperAdProvider$b
implements a {
    WrapperAdProvider$b() {
    }

    public void a(String object, AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum object2) {
        int n8;
        object2 = AdOverridePendingTransitionManager.a.a((AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum)((Object)object2));
        Activity activity = l.a.o();
        object = TheRouter.c("/web/web").K("url", (String)object);
        Object object3 = "page_from";
        String string2 = "MB_AD";
        object = ((Navigator)object).K((String)object3, string2);
        if (activity != null && (n8 = activity.isFinishing()) == 0 && (n8 = activity.isDestroyed()) == 0) {
            int n9;
            if (object2 != null) {
                object3 = (Number)((Pair)object2).getFirst();
                n8 = ((Number)object3).intValue();
                object2 = (Number)((Pair)object2).getSecond();
                n9 = ((Number)object2).intValue();
                activity.overridePendingTransition(n8, n9);
            }
            n9 = 2;
            n8 = 0;
            object3 = null;
            Navigator.x((Navigator)object, activity, null, n9, null);
        } else {
            k.p((Navigator)object);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(String object) {
        block4: {
            block5: {
                Throwable throwable2;
                block3: {
                    block2: {
                        if (object == null) break block4;
                        try {
                            Object object2 = Result.Companion;
                            int n8 = Build.VERSION.SDK_INT;
                            int n9 = 36;
                            if (n8 >= n9) break block2;
                            object2 = com.transsion.lib_web.cache.a.a;
                            ((com.transsion.lib_web.cache.a)object2).f((String)object);
                        }
                        catch (Throwable throwable2) {
                            break block3;
                        }
                    }
                    object = Unit.a;
                    object = Result.constructor-impl(object);
                    break block5;
                }
                Result$Companion result$Companion = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable2));
            }
            Result.box-impl(object);
        }
    }

    public void c(String string2) {
        Object object = "sceneId";
        Intrinsics.h(string2, (String)object);
        Activity activity = com.blankj.utilcode.util.a.b();
        if (activity != null) {
            object = new Object[]{};
            object = TheRouter.d(IMemberApi.class, object);
            Object object2 = object;
            object2 = (IMemberApi)object;
            if (object2 != null) {
                MemberSource memberSource = MemberSource.SOURCE_AD;
                object2.a(activity, memberSource, null, false, string2);
            }
        }
    }
}

