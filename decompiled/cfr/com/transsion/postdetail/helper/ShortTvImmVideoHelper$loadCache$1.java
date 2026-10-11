/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.helper;

import androidx.lifecycle.b0;
import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.helper.ShortTvImmVideoHelper;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ShortTvImmVideoHelper$loadCache$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ ShortTvImmVideoHelper this$0;

    ShortTvImmVideoHelper$loadCache$1(ShortTvImmVideoHelper shortTvImmVideoHelper, Continuation continuation) {
        this.this$0 = shortTvImmVideoHelper;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvImmVideoHelper shortTvImmVideoHelper = this.this$0;
        object = new ShortTvImmVideoHelper$loadCache$1(shortTvImmVideoHelper, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvImmVideoHelper$loadCache$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvImmVideoHelper$loadCache$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 != 0) {
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = null;
        try {
            int n9;
            object2 = b.a;
            object2 = ((b)object2).b();
            Object object3 = "k_save_video";
            String string2 = "";
            object2 = ((MMKV)object2).getString((String)object3, string2);
            if (object2 != null && (n9 = object2.length()) > 0) {
                object3 = Subject.class;
                object3 = o.g(object3);
                object2 = o.e((String)object2, (Type)object3);
                object2 = (List)object2;
            } else {
                n8 = 0;
                object2 = null;
            }
            object3 = object2;
            object3 = (Collection)object2;
            if (object3 == null || (n9 = (int)(object3.isEmpty() ? 1 : 0)) != 0) {
                object2 = this.this$0;
                object2 = ShortTvImmVideoHelper.f((ShortTvImmVideoHelper)object2);
                object3 = this.this$0;
                ShortTvImmVideoHelper.i((ShortTvImmVideoHelper)object3, null);
            }
            if (object2 != null) {
                object3 = object2;
                object3 = (Collection)object2;
                n9 = object3.isEmpty() ? 1 : 0;
                int n10 = 1;
                if ((n9 ^= n10) == n10) {
                    object3 = this.this$0;
                    object3 = ((ShortTvImmVideoHelper)object3).n();
                    ((b0)object3).n(object2);
                    return Unit.a;
                }
            }
            object2 = this.this$0;
            object2 = ((ShortTvImmVideoHelper)object2).n();
            ((b0)object2).n(null);
            return Unit.a;
        }
        catch (Exception exception) {
            object2 = this.this$0.n();
            ((b0)object2).n(null);
        }
        return Unit.a;
    }
}

