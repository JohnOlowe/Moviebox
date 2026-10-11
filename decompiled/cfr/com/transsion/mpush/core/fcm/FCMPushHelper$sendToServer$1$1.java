/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.fcm;

import android.content.Context;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.mpush.core.config.PushSdkConfig;
import com.transsion.mpush.core.fcm.FCMPushHelper;
import com.transsion.mpush.core.utils.PushPreference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import ln.a;
import okhttp3.RequestBody;
import org.json.JSONObject;

final class FCMPushHelper$sendToServer$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ JSONObject $json;
    final /* synthetic */ String $regHash;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ FCMPushHelper this$0;

    FCMPushHelper$sendToServer$1$1(FCMPushHelper fCMPushHelper, JSONObject jSONObject, String string2, Continuation continuation) {
        this.this$0 = fCMPushHelper;
        this.$json = jSONObject;
        this.$regHash = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        FCMPushHelper fCMPushHelper = this.this$0;
        JSONObject jSONObject = this.$json;
        String string2 = this.$regHash;
        FCMPushHelper$sendToServer$1$1 fCMPushHelper$sendToServer$1$1 = new FCMPushHelper$sendToServer$1$1(fCMPushHelper, jSONObject, string2, continuation);
        fCMPushHelper$sendToServer$1$1.L$0 = object;
        return fCMPushHelper$sendToServer$1$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (FCMPushHelper$sendToServer$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((FCMPushHelper$sendToServer$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        int n8;
        Object object2;
        Throwable throwable2;
        String string2;
        Object object3;
        Object object4;
        Object object5;
        String string3;
        Object object6;
        String string4;
        Object object7;
        block11: {
            int n9;
            block10: {
                block12: {
                    object7 = IntrinsicsKt.f();
                    int n10 = this.label;
                    string4 = " retry:";
                    n9 = 1;
                    if (n10 != 0) {
                        if (n10 != n9) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        object7 = (String)this.L$1;
                        object6 = (FCMPushHelper)this.L$0;
                        try {
                            ResultKt.b(object);
                            break block10;
                        }
                        finally {
                            break block11;
                        }
                    }
                    ResultKt.b(object);
                    object = (n0)this.L$0;
                    object6 = this.this$0;
                    object = this.$json;
                    string3 = this.$regHash;
                    try {
                        object5 = Result.Companion;
                        object5 = FCMPushHelper.i((FCMPushHelper)object6);
                        object4 = a.a;
                        object4 = ((a)object4).i();
                        object4 = ((PushSdkConfig)object4).getApiPathPrefix();
                        object3 = vg.a.a;
                        object3 = ((vg.a$a)object3).a();
                        object = ((JSONObject)object).toString();
                        string2 = "toString(...)";
                        Intrinsics.g(object, string2);
                        object = FCMPushHelper.j((FCMPushHelper)object6, (String)object);
                        this.L$0 = object6;
                        this.L$1 = string3;
                        this.label = n9;
                        object = object5.pushRegister((String)object4, (String)object3, (RequestBody)object, this);
                        if (object != object7) break block12;
                        return object7;
                    }
                    catch (Throwable throwable2) {}
                }
                object7 = string3;
            }
            object = (BaseDto)object;
            object2 = ((BaseDto)object).getCode();
            string3 = "0";
            n9 = Intrinsics.c(object2, string3) ? 1 : 0;
            if (n9 != 0) {
                object = FCMPushHelper.h((FCMPushHelper)object6);
                if (object != null) {
                    object2 = PushPreference.a;
                    ((PushPreference)object2).r((Context)object, (String)object7);
                }
                object2 = lg.a.a;
                string3 = FCMPushHelper.l((FCMPushHelper)object6);
                boolean bl = FCMPushHelper.k((FCMPushHelper)object6);
                object7 = new StringBuilder();
                object6 = "onSuccess, retry:";
                ((StringBuilder)object7).append((String)object6);
                ((StringBuilder)object7).append(bl);
                object5 = ((StringBuilder)object7).toString();
                n8 = 4;
                string2 = null;
                object4 = null;
                a$a.f((a$a)object2, string3, (String)object5, false, n8, null);
            } else {
                object2 = lg.a.a;
                string3 = FCMPushHelper.l((FCMPushHelper)object6);
                object = ((BaseDto)object).getCode();
                boolean bl = FCMPushHelper.k((FCMPushHelper)object6);
                object5 = new StringBuilder();
                object4 = "onFailure code ";
                ((StringBuilder)object5).append((String)object4);
                ((StringBuilder)object5).append((String)object);
                ((StringBuilder)object5).append(string4);
                ((StringBuilder)object5).append(bl);
                object5 = ((StringBuilder)object5).toString();
                n8 = 4;
                string2 = null;
                object4 = null;
                a$a.f((a$a)object2, string3, (String)object5, false, n8, null);
                FCMPushHelper.m((FCMPushHelper)object6);
            }
            object = Unit.a;
            return Result.constructor-impl(object);
        }
        object7 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object7 = this.this$0;
        object6 = this.$regHash;
        object = Result.exceptionOrNull-impl(object);
        if (object == null) return Unit.a;
        object2 = lg.a.a;
        string3 = FCMPushHelper.l((FCMPushHelper)object7);
        object = ((Throwable)object).getMessage();
        boolean bl = FCMPushHelper.k((FCMPushHelper)object7);
        object4 = new StringBuilder();
        object3 = "send error: ";
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append((String)object);
        ((StringBuilder)object4).append(string4);
        ((StringBuilder)object4).append(bl);
        object = ",refresh:";
        ((StringBuilder)object4).append((String)object);
        ((StringBuilder)object4).append((String)object6);
        object5 = ((StringBuilder)object4).toString();
        n8 = 4;
        string2 = null;
        object4 = null;
        a$a.f((a$a)object2, string3, (String)object5, false, n8, null);
        FCMPushHelper.m((FCMPushHelper)object7);
        return Unit.a;
    }
}

