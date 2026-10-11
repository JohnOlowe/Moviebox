/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.SubtitleBean;
import com.transsnet.downloader.y;
import java.io.File;
import k1.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;

final class DownloadManagerImpl$remove$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $downloadInfo;
    final /* synthetic */ String $path;
    int label;

    DownloadManagerImpl$remove$1$1(String string2, DownloadBean downloadBean, Continuation continuation) {
        this.$path = string2;
        this.$downloadInfo = downloadBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$path;
        DownloadBean downloadBean = this.$downloadInfo;
        object = new DownloadManagerImpl$remove$1$1(string2, downloadBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadManagerImpl$remove$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadManagerImpl$remove$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            Object object2;
            Object object3;
            ResultKt.b(object);
            object = this.$path;
            if (object != null) {
                boolean bl;
                Object object4;
                object3 = this.$downloadInfo;
                n8 = ((DownloadBean)object3).getRootPathType();
                object2 = "getApp(...)";
                int n9 = 29;
                int n10 = 2;
                if (n8 != n10) {
                    int n11 = 3;
                    if (n8 == n11 && (n8 = Build.VERSION.SDK_INT) >= n9) {
                        object3 = y.a;
                        object4 = Utils.a();
                        Intrinsics.g(object4, (String)object2);
                        ((y)object3).d((Context)object4, (String)object);
                    }
                } else {
                    n8 = Build.VERSION.SDK_INT;
                    if (n8 >= n9) {
                        object3 = y.a;
                        object4 = Utils.a();
                        Intrinsics.g(object4, (String)object2);
                        ((y)object3).e((Context)object4, (String)object);
                    }
                }
                object3 = null;
                object2 = null;
                object4 = "content";
                n8 = StringsKt.W(object, (String)object4, false, n10, null) ? 1 : 0;
                if (n8 != 0) {
                    object3 = Utils.a();
                    object = Uri.parse(object);
                    if ((object = a.g((Context)object3, (Uri)object)) != null) {
                        bl = ((a)object).d();
                        Boxing.a(bl);
                    }
                } else {
                    object3 = new File((String)object);
                    bl = ((File)object3).delete();
                    Boxing.a(bl);
                }
            }
            object = ((Iterable)this.$downloadInfo.getSubtitleList()).iterator();
            while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                object3 = (SubtitleBean)object.next();
                object2 = new File((String)(object3 = String.valueOf(((SubtitleBean)object3).getPath())));
                n8 = ((File)object2).exists() ? 1 : 0;
                if (n8 == 0) continue;
                ((File)object2).delete();
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

