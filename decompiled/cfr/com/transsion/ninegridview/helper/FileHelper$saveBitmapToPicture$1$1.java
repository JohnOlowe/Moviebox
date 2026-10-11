/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.helper;

import android.graphics.Bitmap;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.ninegridview.helper.FileHelper;
import com.transsion.ninegridview.helper.FileHelper$saveBitmapToPicture$1$1$1;
import com.transsion.ninegridview.helper.FileHelper$saveBitmapToPicture$1$1$2;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class FileHelper$saveBitmapToPicture$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ AppCompatActivity $activity;
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ Function2 $callback;
    final /* synthetic */ String $fileName;
    int label;

    FileHelper$saveBitmapToPicture$1$1(String string2, Bitmap bitmap2, AppCompatActivity appCompatActivity, Function2 function2, Continuation continuation) {
        this.$fileName = string2;
        this.$bitmap = bitmap2;
        this.$activity = appCompatActivity;
        this.$callback = function2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$fileName;
        Bitmap bitmap2 = this.$bitmap;
        AppCompatActivity appCompatActivity = this.$activity;
        Function2 function2 = this.$callback;
        object = new FileHelper$saveBitmapToPicture$1$1(string2, bitmap2, appCompatActivity, function2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (FileHelper$saveBitmapToPicture$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((FileHelper$saveBitmapToPicture$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 2;
        int n10 = 1;
        if (n8 != 0) {
            if (n8 != n10) {
                if (n8 == n9) {
                    ResultKt.b(object);
                    return Unit.a;
                }
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
            return Unit.a;
        }
        ResultKt.b(object);
        object = FileHelper.a;
        Object object3 = this.$fileName;
        object3 = ((FileHelper)object).m((String)object3);
        boolean bl = ((File)object3).exists();
        if (bl) {
            object = y0.c();
            Function2 function2 = this.$callback;
            FileHelper$saveBitmapToPicture$1$1$1 fileHelper$saveBitmapToPicture$1$1$1 = new FileHelper$saveBitmapToPicture$1$1$1(function2, (File)object3, null);
            this.label = n10;
            if ((object = i.g((CoroutineContext)object, fileHelper$saveBitmapToPicture$1$1$1, this)) != object2) return Unit.a;
            return object2;
        }
        Object object4 = this.$bitmap;
        AppCompatActivity appCompatActivity = this.$activity;
        String string2 = this.$fileName;
        int n11 = 12;
        Object object5 = object;
        FileHelper.v((FileHelper)object, (Bitmap)object4, appCompatActivity, string2, null, 0, n11, null);
        object = y0.c();
        object4 = this.$callback;
        object5 = new FileHelper$saveBitmapToPicture$1$1$2((Function2)object4, (File)object3, null);
        this.label = n9;
        object = i.g((CoroutineContext)object, (Function2)object5, this);
        if (object != object2) return Unit.a;
        return object2;
    }
}

