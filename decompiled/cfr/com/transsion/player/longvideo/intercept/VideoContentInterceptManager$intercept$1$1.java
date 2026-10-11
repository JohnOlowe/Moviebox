/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.VideoContentInterceptManager;
import com.transsion.player.longvideo.intercept.d;
import com.transsion.player.ui.longvideo.a;
import ho.j;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a$a;

final class VideoContentInterceptManager$intercept$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ go.a $bean;
    final /* synthetic */ d $callback;
    final /* synthetic */ PlaybackInterceptionManager $interceptionManager;
    final /* synthetic */ go.a $longVdPlayerBean;
    final /* synthetic */ a $playerControl;
    final /* synthetic */ j $viewBinding;
    int label;
    final /* synthetic */ VideoContentInterceptManager this$0;

    VideoContentInterceptManager$intercept$1$1(VideoContentInterceptManager videoContentInterceptManager, go.a a9, go.a a10, j j8, a a11, PlaybackInterceptionManager playbackInterceptionManager, d d9, Continuation continuation) {
        this.this$0 = videoContentInterceptManager;
        this.$bean = a9;
        this.$longVdPlayerBean = a10;
        this.$viewBinding = j8;
        this.$playerControl = a11;
        this.$interceptionManager = playbackInterceptionManager;
        this.$callback = d9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        VideoContentInterceptManager videoContentInterceptManager = this.this$0;
        go.a a9 = this.$bean;
        go.a a10 = this.$longVdPlayerBean;
        j j8 = this.$viewBinding;
        a a11 = this.$playerControl;
        PlaybackInterceptionManager playbackInterceptionManager = this.$interceptionManager;
        d d9 = this.$callback;
        object = new VideoContentInterceptManager$intercept$1$1(videoContentInterceptManager, a9, a10, j8, a11, playbackInterceptionManager, d9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (VideoContentInterceptManager$intercept$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((VideoContentInterceptManager$intercept$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        go.a a9;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        Object object4 = "";
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = VideoContentInterceptManager.f(this.this$0);
            Object object5 = this.$bean.m();
            if (object5 == null || (object5 = ((Subject)object5).getSubjectId()) == null) {
                object5 = object4;
            }
            a9 = this.$longVdPlayerBean;
            int n10 = a9.l();
            object2 = this.$longVdPlayerBean;
            int n11 = ((go.a)object2).e();
            this.label = n9;
            if ((object = object.a((String)object5, n10, n11, this)) == object3) {
                return object3;
            }
        }
        object2 = object;
        object2 = (PlaybackRecordTable)object;
        Object object6 = lg.a.a;
        object = VideoContentInterceptManager.e(this.this$0);
        object3 = this.$bean.m();
        if (object3 != null && (object3 = ((Subject)object3).getSubjectId()) != null) {
            object4 = object3;
        }
        int n12 = this.$longVdPlayerBean.l();
        n8 = this.$longVdPlayerBean.e();
        Object object7 = new StringBuilder();
        ((StringBuilder)object7).append((String)object);
        ((StringBuilder)object7).append(" --> intercept() --> \u8d44\u6e90\u5185\u5bb9\u62e6\u622a --> subjectId = ");
        ((StringBuilder)object7).append((String)object4);
        ((StringBuilder)object7).append(" --> se = ");
        ((StringBuilder)object7).append(n12);
        ((StringBuilder)object7).append(" --> ep = ");
        ((StringBuilder)object7).append(n8);
        ((StringBuilder)object7).append(" --> playbackRecord = ");
        ((StringBuilder)object7).append(object2);
        Object object8 = ((StringBuilder)object7).toString();
        a$a.f((a$a)object6, "premium_p", (String)object8, false, 4, null);
        object7 = this.this$0;
        a9 = this.$bean;
        object6 = this.$viewBinding;
        a a10 = this.$playerControl;
        object8 = this.$interceptionManager;
        d d9 = this.$callback;
        VideoContentInterceptManager.g((VideoContentInterceptManager)object7, a9, (PlaybackRecordTable)object2, (j)object6, a10, (PlaybackInterceptionManager)object8, d9);
        return Unit.a;
    }
}

