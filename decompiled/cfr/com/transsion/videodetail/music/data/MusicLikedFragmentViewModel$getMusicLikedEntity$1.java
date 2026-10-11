/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.data;

import com.transsion.baselib.db.music.MusicLikedDbBean;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MusicLikedFragmentViewModel$getMusicLikedEntity$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ String $subjectId;
    int label;
    final /* synthetic */ MusicLikedFragmentViewModel this$0;

    MusicLikedFragmentViewModel$getMusicLikedEntity$1(MusicLikedFragmentViewModel musicLikedFragmentViewModel, String string2, Function1 function1, Continuation continuation) {
        this.this$0 = musicLikedFragmentViewModel;
        this.$subjectId = string2;
        this.$callback = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MusicLikedFragmentViewModel musicLikedFragmentViewModel = this.this$0;
        String string2 = this.$subjectId;
        Function1 function1 = this.$callback;
        object = new MusicLikedFragmentViewModel$getMusicLikedEntity$1(musicLikedFragmentViewModel, string2, function1, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MusicLikedFragmentViewModel$getMusicLikedEntity$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MusicLikedFragmentViewModel$getMusicLikedEntity$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = MusicLikedFragmentViewModel.k(this.this$0);
            String string2 = this.$subjectId;
            if (string2 == null) {
                string2 = "";
            }
            this.label = n9;
            if ((object = object.e(string2, this)) == object2) {
                return object2;
            }
        }
        object = (MusicLikedDbBean)object;
        this.$callback.invoke(object);
        return Unit.a;
    }
}

