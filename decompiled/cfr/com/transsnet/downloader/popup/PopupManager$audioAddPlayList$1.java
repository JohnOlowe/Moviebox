/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.popup;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.audio.AudioBean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class PopupManager$audioAddPlayList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ AudioBean $audioBean;
    int label;

    PopupManager$audioAddPlayList$1(AudioBean audioBean, Continuation continuation) {
        this.$audioBean = audioBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        AudioBean audioBean = this.$audioBean;
        object = new PopupManager$audioAddPlayList$1(audioBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PopupManager$audioAddPlayList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PopupManager$audioAddPlayList$1)object).invokeSuspend(object2);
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
            object = AppDatabase.p;
            Object object3 = Utils.a();
            String string2 = "getApp(...)";
            Intrinsics.g(object3, string2);
            object = ((AppDatabase$g1)object).b((Context)object3).o1();
            object3 = this.$audioBean;
            this.label = n9;
            object = object.h((AudioBean)object3, this);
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

