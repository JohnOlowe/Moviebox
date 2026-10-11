/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.n0;

final class UGCVideoDetailViewModel$toggleSubscription$1$a
implements c {
    final /* synthetic */ n0 a;
    final /* synthetic */ UGCVideoDetailViewModel b;
    final /* synthetic */ String c;

    UGCVideoDetailViewModel$toggleSubscription$1$a(n0 n02, UGCVideoDetailViewModel uGCVideoDetailViewModel, String string2) {
        this.a = n02;
        this.b = uGCVideoDetailViewModel;
        this.c = string2;
    }

    public final Object a(Boolean object, Continuation object2) {
        if (object != null) {
            object2 = this.b;
            String string2 = this.c;
            boolean bl = (Boolean)object;
            Serializable serializable = (UGCVideo)UGCVideoDetailViewModel.j((UGCVideoDetailViewModel)object2).f();
            if (serializable != null && (serializable = ((UGCVideo)serializable).getCreator()) != null) {
                Boolean bl2 = Boxing.a(bl);
                ((UGCVideoCreator)serializable).setHasSubscribe(bl2);
            }
            object2 = UGCVideoDetailViewModel.o((UGCVideoDetailViewModel)object2);
            object = Boxing.a(bl);
            serializable = new Pair(string2, object);
            ((b0)object2).q(serializable);
        } else {
            object = UGCVideoDetailViewModel.o(this.b);
            object2 = null;
            ((b0)object).q(null);
        }
        return Unit.a;
    }
}

