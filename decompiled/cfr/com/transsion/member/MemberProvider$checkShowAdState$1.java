/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.tencent.mmkv.MMKV;
import com.transsion.member.MemberProvider;
import com.transsion.member.a;
import com.transsion.member.c0;
import com.transsion.member.r0;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.memberapi.MemberSceneType;
import hi.b;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MemberProvider$checkShowAdState$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function0 $callback;
    int label;
    final /* synthetic */ MemberProvider this$0;

    MemberProvider$checkShowAdState$1(MemberProvider memberProvider, Function0 function0, Continuation continuation) {
        this.this$0 = memberProvider;
        this.$callback = function0;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(MemberProvider memberProvider, Function0 function0, MemberCheckResult memberCheckResult) {
        return MemberProvider$checkShowAdState$1.d(memberProvider, function0, memberCheckResult);
    }

    private static final Unit d(MemberProvider object, Function0 function0, MemberCheckResult object2) {
        String string2;
        Object object3 = a.a;
        object = MemberProvider.K((MemberProvider)object);
        Object object4 = bh.a.a.c();
        Object object5 = "";
        if (object4 != null && (object4 = ((MMKV)object4).getString(string2 = "sp_code", (String)object5)) != null) {
            object5 = object4;
        }
        object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object);
        ((StringBuilder)object4).append(" --> checkShowAdState() --> SP_CODE = ");
        ((StringBuilder)object4).append((String)object5);
        ((StringBuilder)object4).append(" --> it = ");
        ((StringBuilder)object4).append(object2);
        object = ((StringBuilder)object4).toString();
        ((a)object3).a((String)object);
        if (object2 != null && (object = ((MemberCheckResult)object2).isPassed()) != null) {
            boolean n8 = (Boolean)object;
            object3 = c0.a.b();
            object4 = "kv_is_skip_ad";
            ((MMKV)object3).putBoolean((String)object4, n8);
            object3 = b.a;
            ((b)object3).c(n8);
        }
        if (object2 != null && (object = ((MemberCheckResult)object2).getVipEnable()) != null) {
            boolean bl = (Boolean)object;
            object3 = c0.a.b();
            object4 = "kv_is_enable_member";
            ((MMKV)object3).putBoolean((String)object4, bl);
        }
        if (object2 != null && (object = ((MemberCheckResult)object2).getVipPayEnable()) != null) {
            boolean bl = (Boolean)object;
            object3 = c0.a.b();
            object4 = "kv_is_pay_enable_member";
            ((MMKV)object3).putBoolean((String)object4, bl);
        }
        if (object2 != null && (object = ((MemberCheckResult)object2).getInviteRewardDays()) != null) {
            object3 = c0.a.b();
            object4 = "kv_invite_Reward_Days";
            ((MMKV)object3).putString((String)object4, (String)object);
        }
        if (object2 != null && (object = ((MemberCheckResult)object2).getInviteH5Url()) != null) {
            object3 = c0.a.b();
            object4 = "kv_invite_H5_Url";
            ((MMKV)object3).putString((String)object4, (String)object);
        }
        if (object2 != null && (object = ((MemberCheckResult)object2).getMultiDownloadLimit()) != null) {
            int n8 = ((Number)object).intValue();
            object3 = c0.a.b();
            object4 = "kv_parallel_download_task_num";
            ((MMKV)object3).putInt((String)object4, n8);
        }
        if (object2 != null && (object = ((MemberCheckResult)object2).getPointUrl()) != null) {
            object3 = c0.a.b();
            object4 = "kv_point_url";
            ((MMKV)object3).putString((String)object4, (String)object);
        }
        if (object2 != null && (object = ((MemberCheckResult)object2).getVipAdScenes()) != null) {
            object2 = b.a;
            ((b)object2).a((List)object);
        }
        if (function0 != null) {
            object = (Unit)function0.invoke();
        }
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        MemberProvider memberProvider = this.this$0;
        Function0 function0 = this.$callback;
        object = new MemberProvider$checkShowAdState$1(memberProvider, function0, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MemberProvider$checkShowAdState$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MemberProvider$checkShowAdState$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            MemberSceneType memberSceneType = MemberSceneType.SCENE_AD;
            Integer n10 = Boxing.d(0);
            MemberProvider memberProvider = this.this$0;
            Function0 function0 = this.$callback;
            r0 r02 = new r0(memberProvider, function0);
            this.label = n9;
            object = ((MemberProvider)object).e(memberSceneType, n10, r02, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

