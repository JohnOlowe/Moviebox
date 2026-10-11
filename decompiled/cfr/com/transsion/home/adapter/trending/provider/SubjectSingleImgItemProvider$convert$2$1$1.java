/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import java.io.InputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;

final class SubjectSingleImgItemProvider$convert$2$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Subject $subject;
    final /* synthetic */ ShapeableImageView $this_apply;
    private /* synthetic */ Object L$0;
    int label;

    SubjectSingleImgItemProvider$convert$2$1$1(Subject subject, ShapeableImageView shapeableImageView, Continuation continuation) {
        this.$subject = subject;
        this.$this_apply = shapeableImageView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Subject subject = this.$subject;
        ShapeableImageView shapeableImageView = this.$this_apply;
        SubjectSingleImgItemProvider$convert$2$1$1 subjectSingleImgItemProvider$convert$2$1$1 = new SubjectSingleImgItemProvider$convert$2$1$1(subject, shapeableImageView, continuation);
        subjectSingleImgItemProvider$convert$2$1$1.L$0 = object;
        return subjectSingleImgItemProvider$convert$2$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (SubjectSingleImgItemProvider$convert$2$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubjectSingleImgItemProvider$convert$2$1$1)object).invokeSuspend(object2);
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
            Object object3 = this.$subject.getCover();
            if (object3 == null) return Unit.a;
            if ((object3 = ((Cover)object3).getUrl()) == null) return Unit.a;
            object3 = this.$this_apply.getContext().getAssets().open((String)object3);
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

