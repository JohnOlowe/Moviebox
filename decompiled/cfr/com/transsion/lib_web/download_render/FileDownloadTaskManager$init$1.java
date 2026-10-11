/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render;

import android.app.Application;
import android.content.Context;
import com.transsion.lib_web.download_render.FileDownloadTaskManager;
import com.transsion.lib_web.download_render.FileRemoteDataManager;
import com.transsion.lib_web.download_render.init.ConfigTask;
import com.transsion.lib_web.download_render.init.a;
import com.transsion.lib_web.download_render.init.b;
import com.transsion.lib_web.download_render.init.c;
import com.transsion.lib_web.download_render.init.d;
import com.transsion.lib_web.download_render.init.e;
import hj.i;
import hj.j;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class FileDownloadTaskManager$init$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ j $api;
    final /* synthetic */ boolean $athenaIsDebug;
    final /* synthetic */ Application $context;
    final /* synthetic */ String $path;
    int label;

    FileDownloadTaskManager$init$1(String string2, Application application, boolean bl, j j8, Continuation continuation) {
        this.$path = string2;
        this.$context = application;
        this.$athenaIsDebug = bl;
        this.$api = j8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$path;
        Application application = this.$context;
        boolean bl = this.$athenaIsDebug;
        j j8 = this.$api;
        object = new FileDownloadTaskManager$init$1(string2, application, bl, j8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (FileDownloadTaskManager$init$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((FileDownloadTaskManager$init$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 != 0) {
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        try {
            object = FileRemoteDataManager.a;
            Object object2 = this.$path;
            ((FileRemoteDataManager)object).l((String)object2);
            Object object3 = i.a;
            Application application = this.$context;
            boolean bl = this.$athenaIsDebug;
            j j8 = this.$api;
            String string2 = ((Context)application).getPackageName();
            object = "getPackageName(...)";
            Intrinsics.g(string2, (String)object);
            int n9 = 192;
            int n10 = 2337;
            i.l((i)object3, application, bl, j8, string2, n10, false, null, false, n9, null);
            object = FileDownloadTaskManager.b();
            object2 = new ConfigTask();
            object.add(object2);
            object = FileDownloadTaskManager.b();
            object3 = this.$context;
            object2 = new d((Context)object3);
            object.add(object2);
            object = FileDownloadTaskManager.b();
            object2 = new e();
            object.add(object2);
            object = FileDownloadTaskManager.b();
            object2 = new a();
            object.add(object2);
            object = FileDownloadTaskManager.b();
            object2 = new b();
            object.add(object2);
            object = FileDownloadTaskManager.b();
            object = (Iterable)object;
            object = object.iterator();
            while (true) {
                if ((n8 = (int)(object.hasNext() ? 1 : 0)) == 0) {
                    object = FileRemoteDataManager.a;
                    ((FileRemoteDataManager)object).m();
                    return Unit.a;
                }
                object2 = object.next();
                object2 = (c)object2;
                object2.invoke();
            }
        }
        catch (Throwable throwable) {}
        gm.i i8 = gm.i.a;
        CharSequence charSequence = new StringBuilder();
        String string3 = "<init> fail:";
        charSequence.append(string3);
        charSequence.append(throwable);
        String string4 = charSequence.toString();
        charSequence = "DR_FileDownloadTaskManager";
        i8.f((String)charSequence, string4);
        return Unit.a;
    }
}

