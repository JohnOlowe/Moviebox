/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.helper;

import android.content.Context;
import com.transsion.ninegridview.helper.FileHelper;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class FileHelper$copyToAlbumAsync$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ File $file;
    final /* synthetic */ String $fileName;
    final /* synthetic */ boolean $needToast;
    final /* synthetic */ String $relativePath;
    final /* synthetic */ FileHelper $this_runCatching;
    int label;

    FileHelper$copyToAlbumAsync$1$1(FileHelper fileHelper, File file, Context context, String string2, String string3, boolean bl, Continuation continuation) {
        this.$this_runCatching = fileHelper;
        this.$file = file;
        this.$context = context;
        this.$fileName = string2;
        this.$relativePath = string3;
        this.$needToast = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        FileHelper fileHelper = this.$this_runCatching;
        File file = this.$file;
        Context context = this.$context;
        String string2 = this.$fileName;
        String string3 = this.$relativePath;
        boolean bl = this.$needToast;
        object = new FileHelper$copyToAlbumAsync$1$1(fileHelper, file, context, string2, string3, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (FileHelper$copyToAlbumAsync$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((FileHelper$copyToAlbumAsync$1$1)object).invokeSuspend(object2);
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
            FileHelper fileHelper = this.$this_runCatching;
            object = this.$file;
            Context context = this.$context;
            String string2 = this.$fileName;
            String string3 = this.$relativePath;
            boolean bl = this.$needToast;
            this.label = n9;
            object = FileHelper.b(fileHelper, (File)object, context, string2, string3, bl, this);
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

