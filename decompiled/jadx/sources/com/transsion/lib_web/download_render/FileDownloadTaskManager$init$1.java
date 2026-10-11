package com.transsion.lib_web.download_render;

import android.app.Application;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.transsion.lib_web.download_render.init.ConfigTask;
import com.transsion.lib_web.download_render.init.a;
import com.transsion.lib_web.download_render.init.b;
import com.transsion.lib_web.download_render.init.c;
import com.transsion.lib_web.download_render.init.d;
import com.transsion.lib_web.download_render.init.e;
import hj.i;
import hj.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(c = "com.transsion.lib_web.download_render.FileDownloadTaskManager$init$1", f = "FileDownloadTaskManager.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class FileDownloadTaskManager$init$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ j $api;
    final /* synthetic */ boolean $athenaIsDebug;
    final /* synthetic */ Application $context;
    final /* synthetic */ String $path;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    FileDownloadTaskManager$init$1(String str, Application application, boolean z10, j jVar, Continuation<? super FileDownloadTaskManager$init$1> continuation) {
        super(2, continuation);
        this.$path = str;
        this.$context = application;
        this.$athenaIsDebug = z10;
        this.$api = jVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileDownloadTaskManager$init$1(this.$path, this.$context, this.$athenaIsDebug, this.$api, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            try {
                FileRemoteDataManager.f55115a.l(this.$path);
                i iVar = i.f61672a;
                Application application = this.$context;
                boolean z10 = this.$athenaIsDebug;
                j jVar = this.$api;
                String packageName = application.getPackageName();
                Intrinsics.g(packageName, "getPackageName(...)");
                i.l(iVar, application, z10, jVar, packageName, 2337, false, (String) null, false, PsExtractor.AUDIO_STREAM, (Object) null);
                FileDownloadTaskManager.f55114k.add(new ConfigTask());
                FileDownloadTaskManager.f55114k.add(new d(this.$context));
                FileDownloadTaskManager.f55114k.add(new e());
                FileDownloadTaskManager.f55114k.add(new a());
                FileDownloadTaskManager.f55114k.add(new b());
                for (c invoke : FileDownloadTaskManager.f55114k) {
                    invoke.invoke();
                }
                FileRemoteDataManager.f55115a.m();
            } catch (Throwable th2) {
                gm.i iVar2 = gm.i.f61582a;
                iVar2.f("DR_FileDownloadTaskManager", "<init> fail:" + th2);
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((FileDownloadTaskManager$init$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
