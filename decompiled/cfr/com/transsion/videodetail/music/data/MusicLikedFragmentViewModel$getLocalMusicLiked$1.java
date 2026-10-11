/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.data;

import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MusicLikedFragmentViewModel$getLocalMusicLiked$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ MusicLikedFragmentViewModel this$0;

    MusicLikedFragmentViewModel$getLocalMusicLiked$1(MusicLikedFragmentViewModel musicLikedFragmentViewModel, Continuation continuation) {
        this.this$0 = musicLikedFragmentViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MusicLikedFragmentViewModel musicLikedFragmentViewModel = this.this$0;
        object = new MusicLikedFragmentViewModel$getLocalMusicLiked$1(musicLikedFragmentViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MusicLikedFragmentViewModel$getLocalMusicLiked$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MusicLikedFragmentViewModel$getLocalMusicLiked$1)object).invokeSuspend(object2);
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
            this.label = n9;
            object = MusicLikedFragmentViewModel.n((MusicLikedFragmentViewModel)object, this);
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

