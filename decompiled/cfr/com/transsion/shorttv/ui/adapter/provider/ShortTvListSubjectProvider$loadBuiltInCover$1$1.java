/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter.provider;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.shorttv.bean.Cover;
import com.transsion.shorttv.bean.Subject;
import java.io.InputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;

final class ShortTvListSubjectProvider$loadBuiltInCover$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Subject $item;
    final /* synthetic */ AppCompatImageView $this_loadBuiltInCover;
    private /* synthetic */ Object L$0;
    int label;

    ShortTvListSubjectProvider$loadBuiltInCover$1$1(Subject subject, AppCompatImageView appCompatImageView, Continuation continuation) {
        this.$item = subject;
        this.$this_loadBuiltInCover = appCompatImageView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Subject subject = this.$item;
        AppCompatImageView appCompatImageView = this.$this_loadBuiltInCover;
        ShortTvListSubjectProvider$loadBuiltInCover$1$1 shortTvListSubjectProvider$loadBuiltInCover$1$1 = new ShortTvListSubjectProvider$loadBuiltInCover$1$1(subject, appCompatImageView, continuation);
        shortTvListSubjectProvider$loadBuiltInCover$1$1.L$0 = object;
        return shortTvListSubjectProvider$loadBuiltInCover$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (ShortTvListSubjectProvider$loadBuiltInCover$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvListSubjectProvider$loadBuiltInCover$1$1)object).invokeSuspend(object2);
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
            object = (c)this.L$0;
            Object object3 = this.$item.getCover();
            if (object3 == null) return Unit.a;
            if ((object3 = ((Cover)object3).getUrl()) == null) return Unit.a;
            object3 = this.$this_loadBuiltInCover.getContext().getAssets().open((String)object3);
            Bitmap bitmap2 = BitmapFactory.decodeStream((InputStream)object3);
            this.L$0 = object3;
            this.label = n9;
            if ((object = object.emit(bitmap2, this)) != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            object2 = (InputStream)this.L$0;
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

