/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import com.google.gson.Gson;
import com.transsion.shorttv.bean.Media;
import com.transsion.shorttv.bean.PreVideoAddress;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.bean.Trailer;
import com.transsion.shorttv.bean.Video;
import js.b;
import js.e;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class ShortTvViewModel$getTrailerItem$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Subject $subject;
    final /* synthetic */ String $subjectId;
    int label;

    ShortTvViewModel$getTrailerItem$2(Subject subject, String string2, Continuation continuation) {
        this.$subject = subject;
        this.$subjectId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Subject subject = this.$subject;
        String string2 = this.$subjectId;
        object = new ShortTvViewModel$getTrailerItem$2(subject, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$getTrailerItem$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$getTrailerItem$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            e e9;
            ResultKt.b(object);
            object = this.$subject;
            n8 = 0;
            object = object != null ? ((Subject)object).getTrailer() : null;
            String string2 = this.$subjectId;
            int n9 = 12;
            Class<ShortTVItem> clazz = null;
            Object object2 = e9;
            e9 = new e(string2, 0, null, 0, n9, null);
            object2 = this.$subject;
            string2 = null;
            e9.g(0);
            Object object3 = new Gson();
            object2 = object2 != null ? ((Subject)object2).getShortTVFirstEp() : null;
            object2 = ((Gson)object3).toJson(object2);
            object3 = new Gson();
            clazz = ShortTVItem.class;
            object2 = (ShortTVItem)((Gson)object3).fromJson((String)object2, clazz);
            if (object2 != null) {
                object3 = "0";
                ((ShortTVItem)object2).setId((String)object3);
            }
            if (object2 != null) {
                ((ShortTVItem)object2).setVideoId(null);
            }
            Intrinsics.e(object);
            object = ((Trailer)object).getVideoAddress();
            object = object != null ? b.a((PreVideoAddress)object) : null;
            if (object2 != null && (object3 = ((ShortTVItem)object2).getVideo()) != null) {
                ((Media)object3).setVideoAddress((Video)object);
            }
            if (object2 != null && (object = ((ShortTVItem)object2).getVideo()) != null) {
                ((Media)object).setAddressList(null);
            }
            if (object2 != null) {
                ((ShortTVItem)object2).setEp(0);
            }
            e9.h((ShortTVItem)object2);
            return e9;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

