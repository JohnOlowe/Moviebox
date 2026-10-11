/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.videodetail.music.ui.MusicDetailFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kx.a;

final class MusicDetailFragment$playDownloadMusic$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $subjectId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MusicDetailFragment this$0;

    MusicDetailFragment$playDownloadMusic$1(MusicDetailFragment musicDetailFragment, String string2, Continuation continuation) {
        this.this$0 = musicDetailFragment;
        this.$subjectId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MusicDetailFragment musicDetailFragment = this.this$0;
        String string2 = this.$subjectId;
        MusicDetailFragment$playDownloadMusic$1 musicDetailFragment$playDownloadMusic$1 = new MusicDetailFragment$playDownloadMusic$1(musicDetailFragment, string2, continuation);
        musicDetailFragment$playDownloadMusic$1.L$0 = object;
        return musicDetailFragment$playDownloadMusic$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MusicDetailFragment$playDownloadMusic$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MusicDetailFragment$playDownloadMusic$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            object3 = (n0)this.L$0;
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = (n0)this.L$0;
            object2 = MusicDetailFragment.Q0(this.this$0);
            String string2 = this.$subjectId;
            if (string2 == null) {
                string2 = "";
            }
            this.L$0 = object;
            this.label = n9;
            object = object2.E(string2, this);
            if (object == object3) {
                return object3;
            }
        }
        object = (DownloadBean)object;
        if (object != null) {
            object3 = this.this$0;
            MusicDetailFragment.Z0((MusicDetailFragment)object3, (DownloadBean)object);
            return Unit.a;
        }
        object = this.this$0;
        object3 = a.a;
        object = ((PageStatusFragment)object).getClassTag();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append(" --> loadData() --> \u65e0\u7f51\u7edc \u65e0\u4e0b\u8f7d");
        object = ((StringBuilder)object2).toString();
        ((a)object3).b((String)object);
        return Unit.a;
    }
}

