/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.manager;

import android.text.TextUtils;
import com.transsion.ad.monopoly.manager.AdSceneAssetsManager;
import com.transsion.ad.scene.d;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import oi.b;
import oi.b$a;
import ti.f;

final class AdSceneAssetsManager$innerCopy$2
extends SuspendLambda
implements Function2 {
    int label;

    AdSceneAssetsManager$innerCopy$2(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new AdSceneAssetsManager$innerCopy$2(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AdSceneAssetsManager$innerCopy$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AdSceneAssetsManager$innerCopy$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        boolean bl;
        int n8;
        int n9;
        String string2;
        String string3;
        Object object2;
        int n10;
        CharSequence charSequence;
        Object object3;
        block8: {
            Throwable throwable2;
            block7: {
                IntrinsicsKt.f();
                int n11 = this.label;
                if (n11 != 0) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                try {
                    object = Result.Companion;
                    object = d.a;
                    n11 = ((d)object).e() ? 1 : 0;
                    if (n11 != 0) {
                        AdSceneAssetsManager adSceneAssetsManager = AdSceneAssetsManager.b;
                        String string4 = "innerCopy() --> \u6570\u636e\u5df2\u7ecf\u5b58\u5728";
                        int n12 = 12;
                        boolean bl2 = false;
                        int n13 = 4;
                        Object var8_13 = null;
                        boolean bl3 = false;
                        b$a.c(adSceneAssetsManager, n13, string4, null, false, n12, null);
                        return Unit.a;
                    }
                }
                catch (Throwable throwable2) {
                    break block7;
                }
                object3 = f.a;
                charSequence = "assets_scene.json";
                n10 = TextUtils.isEmpty((CharSequence)(object3 = ((f)object3).b((String)charSequence)));
                if (n10 == 0) {
                    object2 = AdSceneAssetsManager.b;
                    charSequence = new StringBuilder();
                    string3 = "innerCopy() --> readAssets = ";
                    ((StringBuilder)charSequence).append(string3);
                    ((StringBuilder)charSequence).append((String)object3);
                    string2 = ((StringBuilder)charSequence).toString();
                    int n14 = 12;
                    n9 = 4;
                    n8 = 0;
                    bl = false;
                    b$a.c((b)object2, n9, string2, null, false, n14, null);
                    ((d)object).f((String)object3);
                } else {
                    object3 = AdSceneAssetsManager.b;
                    object2 = "innerCopy() --> assets\u6570\u636e -- \u4fdd\u5b58\u6570\u636e\u5e93\u5931\u8d25 -- fail fail fail -- readAssets = null";
                    n8 = 12;
                    bl = false;
                    n10 = 6;
                    n9 = 0;
                    string3 = null;
                    string2 = null;
                    b$a.c((b)object3, n10, (String)object2, null, false, n8, null);
                }
                object = Unit.a;
                object = Result.constructor-impl(object);
                break block8;
            }
            object3 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return Unit.a;
        }
        object3 = AdSceneAssetsManager.b;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("innerCopy() --> \u4fdd\u5b58\u672c\u5730\u6570\u636e\u5f02\u5e38 -- error error error --> it = ");
        ((StringBuilder)charSequence).append(object);
        object2 = ((StringBuilder)charSequence).toString();
        n8 = 12;
        bl = false;
        n10 = 6;
        n9 = 0;
        string3 = null;
        string2 = null;
        b$a.c((b)object3, n10, (String)object2, null, false, n8, null);
        return Unit.a;
    }
}

