/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IAudioApi$a;
import com.transsnet.downloader.DownloadManagerApi;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class DownloadManagerApi$opnAudio$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    Object L$0;
    int label;
    final /* synthetic */ DownloadManagerApi this$0;

    DownloadManagerApi$opnAudio$1(DownloadManagerApi downloadManagerApi, Context context, Continuation continuation) {
        this.this$0 = downloadManagerApi;
        this.$context = context;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadManagerApi downloadManagerApi = this.this$0;
        Context context = this.$context;
        object = new DownloadManagerApi$opnAudio$1(downloadManagerApi, context, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadManagerApi$opnAudio$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadManagerApi$opnAudio$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        int n8;
        Object object4;
        Object object5;
        int n9;
        Object object6;
        DownloadManagerApi$opnAudio$1 downloadManagerApi$opnAudio$1;
        block18: {
            block16: {
                block17: {
                    int n10;
                    int n11;
                    block13: {
                        block14: {
                            block15: {
                                downloadManagerApi$opnAudio$1 = this;
                                object6 = IntrinsicsKt.f();
                                n11 = this.label;
                                n10 = 1;
                                n9 = 2;
                                if (n11 == 0) break block13;
                                if (n11 == n10) break block14;
                                if (n11 != n9) break block15;
                                object6 = (AppCompatActivity)this.L$0;
                                ResultKt.b(object);
                                object5 = object;
                                break block16;
                            }
                            object6 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object6;
                        }
                        object4 = (AppCompatActivity)this.L$0;
                        ResultKt.b(object);
                        object5 = object;
                        break block17;
                    }
                    ResultKt.b(object);
                    object4 = DownloadManagerApi.w(this.this$0);
                    if (object4 == null) {
                        return Unit.a;
                    }
                    object4 = this.$context;
                    n8 = object4 instanceof AppCompatActivity;
                    if (n8 != 0) {
                        object4 = (AppCompatActivity)object4;
                    } else {
                        n11 = 0;
                        object4 = null;
                    }
                    if (object4 == null) {
                        return Unit.a;
                    }
                    object3 = DownloadManagerApi.z(downloadManagerApi$opnAudio$1.this$0);
                    object2 = DownloadManagerApi.w(downloadManagerApi$opnAudio$1.this$0);
                    Intrinsics.e(object2);
                    object3.k((DownloadBean)object2);
                    object3 = DownloadManagerApi.v(downloadManagerApi$opnAudio$1.this$0);
                    object2 = DownloadManagerApi.w(downloadManagerApi$opnAudio$1.this$0);
                    Intrinsics.e(object2);
                    object2 = ((DownloadBean)object2).getResourceId();
                    if (object2 == null) {
                        object2 = DownloadManagerApi.w(downloadManagerApi$opnAudio$1.this$0);
                        Intrinsics.e(object2);
                        object2 = ((DownloadBean)object2).getUrl();
                    }
                    downloadManagerApi$opnAudio$1.L$0 = object4;
                    downloadManagerApi$opnAudio$1.label = n10;
                    object5 = object3.d((String)object2, downloadManagerApi$opnAudio$1);
                    if (object5 == object6) {
                        return object6;
                    }
                }
                object5 = (AudioBean)object5;
                if (object5 != null) break block18;
                object5 = DownloadManagerApi.v(downloadManagerApi$opnAudio$1.this$0);
                object3 = DownloadManagerApi.w(downloadManagerApi$opnAudio$1.this$0);
                Intrinsics.e(object3);
                object3 = ((DownloadBean)object3).getUrl();
                downloadManagerApi$opnAudio$1.L$0 = object4;
                downloadManagerApi$opnAudio$1.label = n9;
                object5 = object5.c((String)object3, downloadManagerApi$opnAudio$1);
                if (object5 == object6) {
                    return object6;
                }
                object6 = object4;
            }
            object5 = (AudioBean)object5;
            object4 = object6;
        }
        object6 = null;
        if (object5 == null) {
            object3 = DownloadManagerApi.w(downloadManagerApi$opnAudio$1.this$0);
            Intrinsics.e(object3);
            object2 = ((DownloadBean)object3).getUrl();
            object3 = DownloadManagerApi.w(downloadManagerApi$opnAudio$1.this$0);
            Intrinsics.e(object3);
            String string2 = ((DownloadBean)object3).getCover();
            long l8 = 0L;
            Long l9 = Boxing.e(l8);
            object3 = DownloadManagerApi.w(downloadManagerApi$opnAudio$1.this$0);
            Intrinsics.e(object3);
            Long l10 = ((DownloadBean)object3).getSize();
            object3 = DownloadManagerApi.w(downloadManagerApi$opnAudio$1.this$0);
            Intrinsics.e(object3);
            String string3 = ((DownloadBean)object3).getUrl();
            object3 = DownloadManagerApi.w(downloadManagerApi$opnAudio$1.this$0);
            Intrinsics.e(object3);
            String string4 = ((DownloadBean)object3).getName();
            object3 = DownloadManagerApi.w(downloadManagerApi$opnAudio$1.this$0);
            int n12 = object3 != null ? (n8 = ((DownloadBean)object3).getSe()) : 0;
            object3 = DownloadManagerApi.w(downloadManagerApi$opnAudio$1.this$0);
            int n13 = object3 != null ? (n8 = ((DownloadBean)object3).getEp()) : 0;
            int n14 = 262080;
            object3 = object5;
            object5 = new AudioBean((String)object2, string2, l9, l10, string3, string4, null, null, null, null, null, null, null, null, null, null, 0, null, n12, n13, n14, null);
            object3 = DownloadManagerApi.w(downloadManagerApi$opnAudio$1.this$0);
            Intrinsics.e(object3);
            object3 = ((DownloadBean)object3).getPostId();
            ((AudioBean)object5).setPostId((String)object3);
            object3 = DownloadManagerApi.w(downloadManagerApi$opnAudio$1.this$0);
            Intrinsics.e(object3);
            object3 = ((DownloadBean)object3).getResourceId();
            ((AudioBean)object5).setResourceId((String)object3);
            object3 = DownloadManagerApi.w(downloadManagerApi$opnAudio$1.this$0);
            Intrinsics.e(object3);
            object3 = ((DownloadBean)object3).getSubjectId();
            ((AudioBean)object5).setSubjectId((String)object3);
            object3 = DownloadManagerApi.w(downloadManagerApi$opnAudio$1.this$0);
            Intrinsics.e(object3);
            object3 = ((DownloadBean)object3).getGroupId();
            ((AudioBean)object5).setGroupId((String)object3);
        }
        if ((object3 = DownloadManagerApi.C(downloadManagerApi$opnAudio$1.this$0)) != null) {
            object2 = new WeakReference(object4);
            object3.a((WeakReference)object2, (AudioBean)object5);
        }
        if ((object4 = DownloadManagerApi.B(downloadManagerApi$opnAudio$1.this$0)) != null) {
            IAudioApi$a.a((IAudioApi)object4, (AudioBean)object5, false, n9, null);
        }
        return Unit.a;
    }
}

