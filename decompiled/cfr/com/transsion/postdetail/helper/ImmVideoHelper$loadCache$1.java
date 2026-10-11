/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.helper;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.helper.ImmVideoHelper;
import dx.d;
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

final class ImmVideoHelper$loadCache$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ ImmVideoHelper this$0;

    ImmVideoHelper$loadCache$1(ImmVideoHelper immVideoHelper, Continuation continuation) {
        this.this$0 = immVideoHelper;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ImmVideoHelper immVideoHelper = this.this$0;
        object = new ImmVideoHelper$loadCache$1(immVideoHelper, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ImmVideoHelper$loadCache$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ImmVideoHelper$loadCache$1)object).invokeSuspend(object2);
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
                object3 = PostSubjectItem.class;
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
                object2 = d.a;
                object2 = ((d)object2).d();
                object2 = ((LiveData)object2).f();
                object2 = (List)object2;
            }
            if (object2 != null) {
                object3 = object2;
                object3 = (Collection)object2;
                n9 = object3.isEmpty() ? 1 : 0;
                int n10 = 1;
                if ((n9 ^= n10) == n10) {
                    object3 = this.this$0;
                    object3 = ((ImmVideoHelper)object3).i();
                    ((b0)object3).n(object2);
                    return Unit.a;
                }
            }
            object2 = this.this$0;
            object2 = ((ImmVideoHelper)object2).i();
            ((b0)object2).n(null);
            return Unit.a;
        }
        catch (Exception exception) {
            object2 = this.this$0.i();
            ((b0)object2).n(null);
        }
        return Unit.a;
    }
}

