/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment.preload;

import bh.b;
import bh.b$a;
import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.ui.fragment.preload.ShortTvVideoImmersiveDataLoader;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import okhttp3.RequestBody;
import vg.a;

final class ShortTvVideoImmersiveDataLoader$loadDataFromService$1$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortTvVideoImmersiveDataLoader this$0;

    ShortTvVideoImmersiveDataLoader$loadDataFromService$1$1(ShortTvVideoImmersiveDataLoader shortTvVideoImmersiveDataLoader, Continuation continuation) {
        this.this$0 = shortTvVideoImmersiveDataLoader;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvVideoImmersiveDataLoader shortTvVideoImmersiveDataLoader = this.this$0;
        ShortTvVideoImmersiveDataLoader$loadDataFromService$1$1 shortTvVideoImmersiveDataLoader$loadDataFromService$1$1 = new ShortTvVideoImmersiveDataLoader$loadDataFromService$1$1(shortTvVideoImmersiveDataLoader, continuation);
        shortTvVideoImmersiveDataLoader$loadDataFromService$1$1.L$0 = object;
        return shortTvVideoImmersiveDataLoader$loadDataFromService$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (ShortTvVideoImmersiveDataLoader$loadDataFromService$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvVideoImmersiveDataLoader$loadDataFromService$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        Object object4 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 4;
        int n10 = 3;
        int n11 = 2;
        int n12 = 1;
        if (n8 != 0) {
            if (n8 != n12) {
                if (n8 != n11 && n8 != n10) {
                    if (n8 != n9) {
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                } else {
                    object4 = (c)this.L$0;
                }
                ResultKt.b(object);
                return Unit.a;
            }
            object3 = (c)this.L$0;
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object3 = object = this.L$0;
            object3 = (c)object;
            object = b.a;
            String string2 = o.j(this.this$0.n());
            String string3 = "toJson(...)";
            Intrinsics.g(string2, string3);
            object = ((b$a)object).a(string2);
            if (object == null) {
                this.L$0 = null;
                this.label = n9;
                object = object3.emit(null, this);
                if (object != object4) return Unit.a;
                return object4;
            }
            object2 = ShortTvVideoImmersiveDataLoader.l(this.this$0);
            string2 = a.a.a();
            this.L$0 = object3;
            this.label = n12;
            if ((object = object2.d(string2, (RequestBody)object, this)) == object4) {
                return object4;
            }
        }
        object = (BaseDto)object;
        object2 = ((BaseDto)object).getCode();
        String string4 = "0";
        n9 = Intrinsics.c(object2, string4) ? 1 : 0;
        if (n9 == 0) {
            this.L$0 = object3;
            this.label = n11;
            object = object3.emit(null, this);
            if (object != object4) return Unit.a;
            return object4;
        }
        object = ((BaseDto)object).getData();
        this.L$0 = object3;
        this.label = n10;
        if ((object = object3.emit(object, this)) != object4) return Unit.a;
        return object4;
    }
}

