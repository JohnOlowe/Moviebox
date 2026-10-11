/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.view;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IAudioApi$a;
import com.transsnet.downloader.view.DownloadingTipsDialogFragment;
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

final class DownloadingTipsDialogFragment$opnAudio$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ DownloadingTipsDialogFragment this$0;

    DownloadingTipsDialogFragment$opnAudio$1(DownloadingTipsDialogFragment downloadingTipsDialogFragment, Continuation continuation) {
        this.this$0 = downloadingTipsDialogFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadingTipsDialogFragment downloadingTipsDialogFragment = this.this$0;
        object = new DownloadingTipsDialogFragment$opnAudio$1(downloadingTipsDialogFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadingTipsDialogFragment$opnAudio$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadingTipsDialogFragment$opnAudio$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        int n8;
        Context context;
        Object object4;
        DownloadingTipsDialogFragment$opnAudio$1 downloadingTipsDialogFragment$opnAudio$1 = this;
        Object object5 = IntrinsicsKt.f();
        int n9 = this.label;
        int n10 = 1;
        if (n9 != 0) {
            if (n9 != n10) {
                object5 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object5;
            }
            object5 = (AppCompatActivity)this.L$0;
            ResultKt.b(object);
            object4 = object;
        } else {
            ResultKt.b(object);
            context = this.this$0.getContext();
            n8 = context instanceof AppCompatActivity;
            if (n8 != 0) {
                context = (AppCompatActivity)context;
            } else {
                n9 = 0;
                context = null;
            }
            if (context == null) {
                return Unit.a;
            }
            object3 = DownloadingTipsDialogFragment.x0(downloadingTipsDialogFragment$opnAudio$1.this$0);
            object2 = DownloadingTipsDialogFragment.w0(downloadingTipsDialogFragment$opnAudio$1.this$0);
            Intrinsics.e(object2);
            object3.k((DownloadBean)object2);
            object3 = DownloadingTipsDialogFragment.v0(downloadingTipsDialogFragment$opnAudio$1.this$0);
            object2 = DownloadingTipsDialogFragment.w0(downloadingTipsDialogFragment$opnAudio$1.this$0);
            Intrinsics.e(object2);
            object2 = ((DownloadBean)object2).getUrl();
            downloadingTipsDialogFragment$opnAudio$1.L$0 = context;
            downloadingTipsDialogFragment$opnAudio$1.label = n10;
            object4 = object3.c((String)object2, downloadingTipsDialogFragment$opnAudio$1);
            if (object4 == object5) {
                return object5;
            }
            object5 = context;
        }
        object4 = (AudioBean)object4;
        n9 = 0;
        context = null;
        if (object4 == null) {
            object4 = DownloadingTipsDialogFragment.w0(downloadingTipsDialogFragment$opnAudio$1.this$0);
            Intrinsics.e(object4);
            object2 = ((DownloadBean)object4).getUrl();
            object4 = DownloadingTipsDialogFragment.w0(downloadingTipsDialogFragment$opnAudio$1.this$0);
            Intrinsics.e(object4);
            String string2 = ((DownloadBean)object4).getCover();
            object4 = DownloadingTipsDialogFragment.w0(downloadingTipsDialogFragment$opnAudio$1.this$0);
            Intrinsics.e(object4);
            Long l8 = ((DownloadBean)object4).getSize();
            object4 = DownloadingTipsDialogFragment.w0(downloadingTipsDialogFragment$opnAudio$1.this$0);
            Intrinsics.e(object4);
            String string3 = ((DownloadBean)object4).getUrl();
            object4 = DownloadingTipsDialogFragment.w0(downloadingTipsDialogFragment$opnAudio$1.this$0);
            Intrinsics.e(object4);
            String string4 = ((DownloadBean)object4).getName();
            object4 = DownloadingTipsDialogFragment.w0(downloadingTipsDialogFragment$opnAudio$1.this$0);
            Object object6 = object4 != null ? (object4 = ((DownloadBean)object4).getSubjectId()) : null;
            object4 = DownloadingTipsDialogFragment.w0(downloadingTipsDialogFragment$opnAudio$1.this$0);
            Object object7 = object4 != null ? (object4 = ((DownloadBean)object4).getPostId()) : null;
            object4 = DownloadingTipsDialogFragment.w0(downloadingTipsDialogFragment$opnAudio$1.this$0);
            int n11 = object4 != null ? (n10 = ((DownloadBean)object4).getSe()) : 0;
            object4 = DownloadingTipsDialogFragment.w0(downloadingTipsDialogFragment$opnAudio$1.this$0);
            int n12 = object4 != null ? (n10 = ((DownloadBean)object4).getEp()) : 0;
            object4 = DownloadingTipsDialogFragment.w0(downloadingTipsDialogFragment$opnAudio$1.this$0);
            Object object8 = object4 != null ? (object4 = ((DownloadBean)object4).getSubjectName()) : null;
            object3 = object4;
            long l9 = 0L;
            Long l10 = Boxing.e(l9);
            int n13 = 106432;
            object4 = new AudioBean((String)object2, string2, l10, l8, string3, string4, null, null, null, null, null, null, null, (String)object7, (String)object6, null, 0, (String)object8, n11, n12, n13, null);
            object3 = DownloadingTipsDialogFragment.w0(downloadingTipsDialogFragment$opnAudio$1.this$0);
            Intrinsics.e(object3);
            object3 = ((DownloadBean)object3).getPostId();
            ((AudioBean)object4).setPostId((String)object3);
            object3 = DownloadingTipsDialogFragment.w0(downloadingTipsDialogFragment$opnAudio$1.this$0);
            Intrinsics.e(object3);
            object3 = ((DownloadBean)object3).getResourceId();
            ((AudioBean)object4).setResourceId((String)object3);
            object3 = DownloadingTipsDialogFragment.w0(downloadingTipsDialogFragment$opnAudio$1.this$0);
            Intrinsics.e(object3);
            object3 = ((DownloadBean)object3).getSubjectId();
            ((AudioBean)object4).setSubjectId((String)object3);
            object3 = DownloadingTipsDialogFragment.w0(downloadingTipsDialogFragment$opnAudio$1.this$0);
            Intrinsics.e(object3);
            object3 = ((DownloadBean)object3).getGroupId();
            ((AudioBean)object4).setGroupId((String)object3);
        }
        if ((object3 = DownloadingTipsDialogFragment.z0(downloadingTipsDialogFragment$opnAudio$1.this$0)) != null) {
            object2 = new WeakReference(object5);
            object3.a((WeakReference)object2, (AudioBean)object4);
        }
        if ((object5 = DownloadingTipsDialogFragment.y0(downloadingTipsDialogFragment$opnAudio$1.this$0)) != null) {
            n8 = 2;
            IAudioApi$a.a((IAudioApi)object5, (AudioBean)object4, false, n8, null);
        }
        return Unit.a;
    }
}

