package com.transsnet.downloader.manager;

import android.app.Application;
import android.net.Uri;
import android.os.Build;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.SubtitleBean;
import com.transsnet.downloader.y;
import java.io.File;
import k1.a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.manager.DownloadManagerImpl$removeDownload$1$1", f = "DownloadManagerImpl.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadManagerImpl$removeDownload$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ DownloadBean $bean;
    final /* synthetic */ String $path;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadManagerImpl$removeDownload$1$1(String str, DownloadBean downloadBean, Continuation<? super DownloadManagerImpl$removeDownload$1$1> continuation) {
        super(2, continuation);
        this.$path = str;
        this.$bean = downloadBean;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadManagerImpl$removeDownload$1$1(this.$path, this.$bean, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            String str = this.$path;
            if (str != null) {
                int rootPathType = this.$bean.getRootPathType();
                if (rootPathType != 2) {
                    if (rootPathType == 3 && Build.VERSION.SDK_INT >= 29) {
                        y yVar = y.f72193a;
                        Application a11 = Utils.a();
                        Intrinsics.g(a11, "getApp(...)");
                        yVar.d(a11, str);
                    }
                } else if (Build.VERSION.SDK_INT >= 29) {
                    y yVar2 = y.f72193a;
                    Application a12 = Utils.a();
                    Intrinsics.g(a12, "getApp(...)");
                    yVar2.e(a12, str);
                }
                if (StringsKt.W(str, "content", false, 2, (Object) null)) {
                    a g11 = a.g(Utils.a(), Uri.parse(str));
                    if (g11 != null) {
                        Boxing.a(g11.d());
                    }
                } else {
                    Boxing.a(new File(str).delete());
                }
            }
            for (SubtitleBean path : this.$bean.getSubtitleList()) {
                File file = new File(String.valueOf(path.getPath()));
                if (file.exists()) {
                    file.delete();
                }
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadManagerImpl$removeDownload$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
