/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.data;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MusicLikedFragmentViewModel$isDownload$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ String $subjectId;
    int label;
    final /* synthetic */ MusicLikedFragmentViewModel this$0;

    MusicLikedFragmentViewModel$isDownload$1(MusicLikedFragmentViewModel musicLikedFragmentViewModel, String string2, Function1 function1, Continuation continuation) {
        this.this$0 = musicLikedFragmentViewModel;
        this.$subjectId = string2;
        this.$callback = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MusicLikedFragmentViewModel musicLikedFragmentViewModel = this.this$0;
        String string2 = this.$subjectId;
        Function1 function1 = this.$callback;
        object = new MusicLikedFragmentViewModel$isDownload$1(musicLikedFragmentViewModel, string2, function1, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MusicLikedFragmentViewModel$isDownload$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MusicLikedFragmentViewModel$isDownload$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        int n8;
        Object object2 = IntrinsicsKt.f();
        int n9 = this.label;
        Object object3 = "";
        int n10 = 1;
        if (n9 != 0) {
            if (n9 != n10) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = MusicLikedFragmentViewModel.g(this.this$0);
            String string2 = this.$subjectId;
            if (string2 == null) {
                string2 = object3;
            }
            this.label = n10;
            if ((object = object.E(string2, this)) == object2) {
                return object2;
            }
        }
        object = (DownloadBean)object;
        if (object != null && (n8 = ((DownloadBean)object).isCompleted()) == n10) {
            object2 = this.$callback;
            if ((object = ((DownloadBean)object).getPath()) != null) {
                object3 = object;
            }
            object2.invoke(object3);
            return Unit.a;
        }
        object = this.$callback;
        object.invoke(object3);
        return Unit.a;
    }
}

