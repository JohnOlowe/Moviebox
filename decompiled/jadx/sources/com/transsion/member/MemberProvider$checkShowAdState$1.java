package com.transsion.member;

import bh.a;
import com.tencent.mmkv.MMKV;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.memberapi.MemberSceneType;
import hi.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.member.MemberProvider$checkShowAdState$1", f = "MemberProvider.kt", l = {216}, m = "invokeSuspend")
/* compiled from: source */
final class MemberProvider$checkShowAdState$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $callback;
    int label;
    final /* synthetic */ MemberProvider this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MemberProvider$checkShowAdState$1(MemberProvider memberProvider, Function0<Unit> function0, Continuation<? super MemberProvider$checkShowAdState$1> continuation) {
        super(2, continuation);
        this.this$0 = memberProvider;
        this.$callback = function0;
    }

    /* access modifiers changed from: private */
    public static final Unit d(MemberProvider memberProvider, Function0 function0, MemberCheckResult memberCheckResult) {
        List<String> vipAdScenes;
        String pointUrl;
        Integer multiDownloadLimit;
        String inviteH5Url;
        String inviteRewardDays;
        Boolean vipPayEnable;
        Boolean vipEnable;
        Boolean isPassed;
        String string;
        a aVar = a.f55325a;
        String K = memberProvider.V();
        MMKV c11 = a.f21717a.c();
        String str = "";
        if (!(c11 == null || (string = c11.getString("sp_code", str)) == null)) {
            str = string;
        }
        aVar.a(K + " --> checkShowAdState() --> SP_CODE = " + str + " --> it = " + memberCheckResult);
        if (!(memberCheckResult == null || (isPassed = memberCheckResult.isPassed()) == null)) {
            boolean booleanValue = isPassed.booleanValue();
            c0.f1968a.b().putBoolean("kv_is_skip_ad", booleanValue);
            b.f61634a.c(booleanValue);
        }
        if (!(memberCheckResult == null || (vipEnable = memberCheckResult.getVipEnable()) == null)) {
            c0.f1968a.b().putBoolean("kv_is_enable_member", vipEnable.booleanValue());
        }
        if (!(memberCheckResult == null || (vipPayEnable = memberCheckResult.getVipPayEnable()) == null)) {
            c0.f1968a.b().putBoolean("kv_is_pay_enable_member", vipPayEnable.booleanValue());
        }
        if (!(memberCheckResult == null || (inviteRewardDays = memberCheckResult.getInviteRewardDays()) == null)) {
            c0.f1968a.b().putString("kv_invite_Reward_Days", inviteRewardDays);
        }
        if (!(memberCheckResult == null || (inviteH5Url = memberCheckResult.getInviteH5Url()) == null)) {
            c0.f1968a.b().putString("kv_invite_H5_Url", inviteH5Url);
        }
        if (!(memberCheckResult == null || (multiDownloadLimit = memberCheckResult.getMultiDownloadLimit()) == null)) {
            c0.f1968a.b().putInt("kv_parallel_download_task_num", multiDownloadLimit.intValue());
        }
        if (!(memberCheckResult == null || (pointUrl = memberCheckResult.getPointUrl()) == null)) {
            c0.f1968a.b().putString("kv_point_url", pointUrl);
        }
        if (!(memberCheckResult == null || (vipAdScenes = memberCheckResult.getVipAdScenes()) == null)) {
            b.f61634a.a(vipAdScenes);
        }
        if (function0 != null) {
            Unit unit = (Unit) function0.invoke();
        }
        return Unit.f74408a;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemberProvider$checkShowAdState$1(this.this$0, this.$callback, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            MemberProvider memberProvider = this.this$0;
            MemberSceneType memberSceneType = MemberSceneType.SCENE_AD;
            Integer d11 = Boxing.d(0);
            r0 r0Var = new r0(this.this$0, this.$callback);
            this.label = 1;
            if (memberProvider.e(memberSceneType, d11, r0Var, this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((MemberProvider$checkShowAdState$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
