/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.adapter.provider;

import android.content.Context;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsnet.downloader.ugc.adapter.provider.UGCForYouStaggeredProvider$convert$1$1$1;
import com.transsnet.downloader.ugc.adapter.provider.UGCForYouStaggeredProvider$convert$1$1$2;
import com.transsnet.downloader.ugc.adapter.provider.UGCForYouStaggeredProvider$convert$1$1$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class UGCForYouStaggeredProvider$convert$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ ShapeableImageView $this_apply;
    final /* synthetic */ UGCVideo $video;
    int label;

    UGCForYouStaggeredProvider$convert$1$1(UGCVideo uGCVideo, Context context, ShapeableImageView shapeableImageView, Continuation continuation) {
        this.$video = uGCVideo;
        this.$context = context;
        this.$this_apply = shapeableImageView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCVideo uGCVideo = this.$video;
        Context context = this.$context;
        ShapeableImageView shapeableImageView = this.$this_apply;
        object = new UGCForYouStaggeredProvider$convert$1$1(uGCVideo, context, shapeableImageView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCForYouStaggeredProvider$convert$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCForYouStaggeredProvider$convert$1$1)object).invokeSuspend(object2);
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
            Object object3 = this.$video;
            Object object4 = this.$context;
            object = new UGCForYouStaggeredProvider$convert$1$1$1((UGCVideo)object3, (Context)object4, null);
            object = d.s((Function2)object);
            object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            object3 = new UGCForYouStaggeredProvider$convert$1$1$2(null);
            object = d.f((b)object, (Function3)object3);
            object4 = this.$this_apply;
            object3 = new UGCForYouStaggeredProvider$convert$1$1$a((ShapeableImageView)object4);
            this.label = n9;
            object = object.a((c)object3, this);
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

