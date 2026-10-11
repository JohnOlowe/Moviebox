package com.transsion.ad.monopoly.manager;

import android.text.TextUtils;
import com.transsion.ad.scene.d;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import oi.b;
import ti.f;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.monopoly.manager.AdSceneAssetsManager$innerCopy$2", f = "AdSceneAssetsManager.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class AdSceneAssetsManager$innerCopy$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;

    AdSceneAssetsManager$innerCopy$2(Continuation<? super AdSceneAssetsManager$innerCopy$2> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdSceneAssetsManager$innerCopy$2(continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            try {
                Result.Companion companion = Result.Companion;
                d dVar = d.f51562a;
                if (dVar.e()) {
                    b.a.c(AdSceneAssetsManager.f51516b, 4, "innerCopy() --> 数据已经存在", (String) null, false, 12, (Object) null);
                    return Unit.f74408a;
                }
                String b11 = f.f63656a.b("assets_scene.json");
                if (!TextUtils.isEmpty(b11)) {
                    AdSceneAssetsManager adSceneAssetsManager = AdSceneAssetsManager.f51516b;
                    b.a.c(adSceneAssetsManager, 4, "innerCopy() --> readAssets = " + b11, (String) null, false, 12, (Object) null);
                    dVar.f(b11);
                } else {
                    b.a.c(AdSceneAssetsManager.f51516b, 6, "innerCopy() --> assets数据 -- 保存数据库失败 -- fail fail fail -- readAssets = null", (String) null, false, 12, (Object) null);
                }
                obj2 = Result.m1constructorimpl(Unit.f74408a);
                Throwable r102 = Result.m4exceptionOrNullimpl(obj2);
                if (r102 != null) {
                    AdSceneAssetsManager adSceneAssetsManager2 = AdSceneAssetsManager.f51516b;
                    b.a.c(adSceneAssetsManager2, 6, "innerCopy() --> 保存本地数据异常 -- error error error --> it = " + r102, (String) null, false, 12, (Object) null);
                }
                return Unit.f74408a;
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((AdSceneAssetsManager$innerCopy$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
