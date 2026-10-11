package com.transsion.mpush.core.fcm;

import android.app.Application;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.mpush.core.net.PushNetworkApi;
import com.transsion.mpush.core.utils.PushPreference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import lg.a;
import ln.a;
import okhttp3.RequestBody;
import org.json.JSONObject;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.mpush.core.fcm.FCMPushHelper$sendToServer$1$1", f = "FCMPushHelper.kt", l = {92}, m = "invokeSuspend")
/* compiled from: source */
final class FCMPushHelper$sendToServer$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ JSONObject $json;
    final /* synthetic */ String $regHash;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ FCMPushHelper this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    FCMPushHelper$sendToServer$1$1(FCMPushHelper fCMPushHelper, JSONObject jSONObject, String str, Continuation<? super FCMPushHelper$sendToServer$1$1> continuation) {
        super(2, continuation);
        this.this$0 = fCMPushHelper;
        this.$json = jSONObject;
        this.$regHash = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FCMPushHelper$sendToServer$1$1 fCMPushHelper$sendToServer$1$1 = new FCMPushHelper$sendToServer$1$1(this.this$0, this.$json, this.$regHash, continuation);
        fCMPushHelper$sendToServer$1$1.L$0 = obj;
        return fCMPushHelper$sendToServer$1$1;
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        FCMPushHelper fCMPushHelper;
        String str;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            fCMPushHelper = this.this$0;
            JSONObject jSONObject = this.$json;
            String str2 = this.$regHash;
            Result.Companion companion = Result.Companion;
            PushNetworkApi i12 = fCMPushHelper.r();
            String apiPathPrefix = a.f62636a.i().getApiPathPrefix();
            String a11 = vg.a.f27554a.a();
            String jSONObject2 = jSONObject.toString();
            Intrinsics.g(jSONObject2, "toString(...)");
            RequestBody j11 = fCMPushHelper.s(jSONObject2);
            this.L$0 = fCMPushHelper;
            this.L$1 = str2;
            this.label = 1;
            obj = i12.pushRegister(apiPathPrefix, a11, j11, this);
            if (obj == f11) {
                return f11;
            }
            str = str2;
        } else if (i11 == 1) {
            str = (String) this.L$1;
            fCMPushHelper = (FCMPushHelper) this.L$0;
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BaseDto baseDto = (BaseDto) obj;
        if (Intrinsics.c(baseDto.getCode(), "0")) {
            Application h11 = fCMPushHelper.f56382h;
            if (h11 != null) {
                PushPreference.f56497a.r(h11, str);
            }
            a.C0299a aVar = lg.a.f27369a;
            String l11 = fCMPushHelper.f56375a;
            boolean k11 = fCMPushHelper.f56385k;
            a.C0299a.f(aVar, l11, "onSuccess, retry:" + k11, false, 4, (Object) null);
        } else {
            a.C0299a aVar2 = lg.a.f27369a;
            String l12 = fCMPushHelper.f56375a;
            String code = baseDto.getCode();
            boolean k12 = fCMPushHelper.f56385k;
            a.C0299a.f(aVar2, l12, "onFailure code " + code + " retry:" + k12, false, 4, (Object) null);
            fCMPushHelper.C();
        }
        obj2 = Result.m1constructorimpl(Unit.f74408a);
        FCMPushHelper fCMPushHelper2 = this.this$0;
        String str3 = this.$regHash;
        Throwable r102 = Result.m4exceptionOrNullimpl(obj2);
        if (r102 != null) {
            a.C0299a aVar3 = lg.a.f27369a;
            String l13 = fCMPushHelper2.f56375a;
            String message = r102.getMessage();
            boolean k13 = fCMPushHelper2.f56385k;
            a.C0299a.f(aVar3, l13, "send error: " + message + " retry:" + k13 + ",refresh:" + str3, false, 4, (Object) null);
            fCMPushHelper2.C();
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((FCMPushHelper$sendToServer$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
