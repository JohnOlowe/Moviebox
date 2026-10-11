/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.viewmodel;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv._channel.ui.viewmodel.ShortTvMovieViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import vg.a;
import vg.a$a;

final class ShortTvMovieViewModel$getFilterItems$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $version;
    int label;
    final /* synthetic */ ShortTvMovieViewModel this$0;

    ShortTvMovieViewModel$getFilterItems$1(ShortTvMovieViewModel shortTvMovieViewModel, String string2, Continuation continuation) {
        this.this$0 = shortTvMovieViewModel;
        this.$version = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvMovieViewModel shortTvMovieViewModel = this.this$0;
        String string2 = this.$version;
        object = new ShortTvMovieViewModel$getFilterItems$1(shortTvMovieViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvMovieViewModel$getFilterItems$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvMovieViewModel$getFilterItems$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Exception exception2;
        Object object2;
        block6: {
            object2 = IntrinsicsKt.f();
            int n8 = this.label;
            int n9 = 1;
            if (n8 != 0) {
                if (n8 != n9) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                break block6;
            }
            ResultKt.b(object);
            try {
                object = this.this$0;
                object = ShortTvMovieViewModel.f((ShortTvMovieViewModel)object);
                Object object3 = a.a;
                object3 = ((a$a)object3).a();
                String string2 = this.$version;
                this.label = n9;
                n9 = 7;
                object = object.b((String)object3, n9, string2, this);
                if (object != object2) break block6;
                return object2;
            }
            catch (Exception exception2) {}
        }
        object = (BaseDto)object;
        object2 = this.this$0;
        object2 = ((ShortTvMovieViewModel)object2).j();
        ((b0)object2).n(object);
        return Unit.a;
        exception2.printStackTrace();
        b0 b02 = this.this$0.j();
        object2 = new BaseDto();
        b02.n(object2);
        return Unit.a;
    }
}

