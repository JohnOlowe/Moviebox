/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.web;

import android.text.TextUtils;
import com.transsion.ad.web.H5AdStateEnum;
import com.transsion.ad.web.H5InterstitialAdProvider;
import com.transsion.ad.web.H5VideoAdProvider;
import com.transsion.ad.web.b;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

public final class c {
    public static final c a;

    static {
        c c9;
        a = c9 = new c();
    }

    private c() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String object, b b9) {
        Object object2;
        block10: {
            Throwable throwable2;
            block9: {
                int n8;
                block8: {
                    object2 = "callback";
                    Intrinsics.h(b9, (String)object2);
                    n8 = TextUtils.isEmpty((CharSequence)object);
                    if (n8 != 0) {
                        object = H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL.getValue();
                        b9.onAdStateCallback((String)object, "adConfig is empty");
                        return;
                    }
                    try {
                        object2 = Result.Companion;
                        if (object != null) break block8;
                        object = "{}";
                    }
                    catch (Throwable throwable2) {
                        break block9;
                    }
                }
                object2 = new JSONObject((String)object);
                object = "sceneId";
                int n9 = TextUtils.isEmpty((CharSequence)(object = ((JSONObject)object2).optString((String)object)));
                if (n9 != 0) {
                    object = H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL;
                    object = ((H5AdStateEnum)((Object)object)).getValue();
                    object2 = "sceneId is empty";
                    b9.onAdStateCallback((String)object, (String)object2);
                    return;
                }
                String string2 = "adType";
                n8 = ((JSONObject)object2).optInt(string2);
                if (n8 != (n9 = 3)) {
                    n9 = 4;
                    if (n8 == n9) {
                        object2 = H5InterstitialAdProvider.a;
                        ((H5InterstitialAdProvider)object2).f((String)object, b9);
                    }
                } else {
                    object2 = H5VideoAdProvider.a;
                    ((H5VideoAdProvider)object2).h((String)object, b9);
                }
                object = Unit.a;
                object = Result.constructor-impl(object);
                break block10;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return;
        }
        object2 = H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL.getValue();
        object = ((Throwable)object).getMessage();
        b9.onAdStateCallback((String)object2, (String)object);
    }
}

