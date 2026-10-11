/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.videodetail.music.ui.MusicTabLikedFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MusicTabLikedFragment$playDownloadMusic$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $subjectId;
    int label;
    final /* synthetic */ MusicTabLikedFragment this$0;

    MusicTabLikedFragment$playDownloadMusic$1(MusicTabLikedFragment musicTabLikedFragment, String string2, Continuation continuation) {
        this.this$0 = musicTabLikedFragment;
        this.$subjectId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MusicTabLikedFragment musicTabLikedFragment = this.this$0;
        String string2 = this.$subjectId;
        object = new MusicTabLikedFragment$playDownloadMusic$1(musicTabLikedFragment, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MusicTabLikedFragment$playDownloadMusic$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MusicTabLikedFragment$playDownloadMusic$1)object).invokeSuspend(object2);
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
            object = MusicTabLikedFragment.T0(this.this$0);
            String string2 = this.$subjectId;
            if (string2 == null) {
                string2 = "";
            }
            this.label = n9;
            if ((object = object.E(string2, this)) == object2) {
                return object2;
            }
        }
        object = (DownloadBean)object;
        if (object != null) {
            object2 = this.this$0;
            MusicTabLikedFragment.U0((MusicTabLikedFragment)object2, (DownloadBean)object);
        }
        return Unit.a;
    }
}

