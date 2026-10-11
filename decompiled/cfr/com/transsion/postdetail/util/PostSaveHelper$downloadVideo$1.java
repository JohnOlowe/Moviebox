/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import android.app.Application;
import android.net.Uri;
import com.blankj.utilcode.util.Utils;
import com.transsion.baseui.R$string;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.postdetail.util.VideoSaver;
import com.transsion.postdetail.util.u;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import nh.m;
import uh.b;
import uh.b$a;

final class PostSaveHelper$downloadVideo$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ PostSubjectItem $item;
    int label;

    PostSaveHelper$downloadVideo$1(PostSubjectItem postSubjectItem, Continuation continuation) {
        this.$item = postSubjectItem;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PostSubjectItem postSubjectItem = this.$item;
        object = new PostSaveHelper$downloadVideo$1(postSubjectItem, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PostSaveHelper$downloadVideo$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PostSaveHelper$downloadVideo$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = m.a;
            boolean bl = ((m)object).e();
            if (!bl) {
                object = b.a;
                int n10 = com.tn.lib.widget.R$string.no_network_toast;
                ((b$a)object).d(n10);
                return Unit.a;
            }
            object = b.a;
            n8 = R$string.post_start_saving;
            ((b$a)object).d(n8);
            object = this.$item;
            if (object != null && (object = ((PostSubjectItem)object).getMedia()) != null) {
                object = ((Media)object).getVideo();
            } else {
                bl = false;
                object = null;
            }
            object = u.a((List)object);
            if (object == null || (object = ((Video)object).getUrl()) == null) {
                object = "";
            }
            long l8 = System.currentTimeMillis();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("MB_");
            stringBuilder.append(l8);
            stringBuilder.append(".mp4");
            String string2 = stringBuilder.toString();
            VideoSaver videoSaver = VideoSaver.a;
            Application application = Utils.a();
            String string3 = "getApp(...)";
            Intrinsics.g(application, string3);
            this.label = n9;
            object = videoSaver.c(application, (String)object, string2, this);
            if (object == object2) {
                return object2;
            }
        }
        object = (Uri)object;
        if (object != null) {
            object = b.a;
            int n11 = R$string.post_saved_to_gallery;
            ((b$a)object).d(n11);
        }
        return Unit.a;
    }
}

