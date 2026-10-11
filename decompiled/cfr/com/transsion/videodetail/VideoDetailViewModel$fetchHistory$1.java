/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.videodetail.VideoDetailViewModel;
import com.transsion.videodetail.util.StreamFloatManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class VideoDetailViewModel$fetchHistory$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $subjectId;
    int label;
    final /* synthetic */ VideoDetailViewModel this$0;

    VideoDetailViewModel$fetchHistory$1(VideoDetailViewModel videoDetailViewModel, String string2, Continuation continuation) {
        this.this$0 = videoDetailViewModel;
        this.$subjectId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        VideoDetailViewModel videoDetailViewModel = this.this$0;
        String string2 = this.$subjectId;
        object = new VideoDetailViewModel$fetchHistory$1(videoDetailViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (VideoDetailViewModel$fetchHistory$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((VideoDetailViewModel$fetchHistory$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        Object object4 = IntrinsicsKt.f();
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
            object = VideoDetailViewModel.m(this.this$0);
            object3 = this.$subjectId;
            this.label = n9;
            object = object.c((String)object3, this);
            if (object == object4) {
                return object4;
            }
        }
        object = (VideoDetailPlayBean)object;
        if (object != null) {
            object4 = this.$subjectId;
            n8 = ((VideoDetailPlayBean)object).getSe();
            n9 = ((VideoDetailPlayBean)object).getEp();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object4);
            object4 = "+";
            ((StringBuilder)object2).append((String)object4);
            ((StringBuilder)object2).append(n8);
            ((StringBuilder)object2).append((String)object4);
            ((StringBuilder)object2).append(n9);
            object4 = ((StringBuilder)object2).toString();
            a$a a$a = a.a;
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("fetchHistory--key:");
            ((StringBuilder)object3).append((String)object4);
            object2 = ((StringBuilder)object3).toString();
            int n10 = 4;
            String string2 = "VideoDetail";
            object3 = a$a;
            a$a.f(a$a, string2, (String)object2, false, n10, null);
            object3 = StreamFloatManager.b.g((String)object4);
            if (object3 != null) {
                long l8;
                long l9 = ((Number)object3).longValue();
                long l10 = ((VideoDetailPlayBean)object).getProgress();
                object2 = new StringBuilder();
                ((StringBuilder)object2).append("update--key:");
                ((StringBuilder)object2).append((String)object4);
                ((StringBuilder)object2).append(", value:");
                ((StringBuilder)object2).append(l9);
                ((StringBuilder)object2).append(",last:");
                ((StringBuilder)object2).append(l10);
                object4 = ((StringBuilder)object2).toString();
                object2 = new String[]{object4};
                n10 = 4;
                String string3 = "VideoDetail";
                object3 = a$a;
                a$a.r(a$a, string3, (String[])object2, false, n10, null);
                long l11 = 0L;
                long l12 = l9 == l11 ? 0 : (l9 < l11 ? -1 : 1);
                if (l12 > 0 && (l12 = (l8 = l9 - (l11 = ((VideoDetailPlayBean)object).getProgress())) == 0L ? 0 : (l8 < 0L ? -1 : 1)) != false) {
                    ((VideoDetailPlayBean)object).setProgress(l9);
                }
            }
        }
        object3 = a.a;
        object4 = this.$subjectId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("fetchHistory  subjectId:");
        stringBuilder.append((String)object4);
        stringBuilder.append(",history:");
        stringBuilder.append(object);
        object4 = stringBuilder.toString();
        object2 = new String[]{object4};
        a$a.r((a$a)object3, "VideoDetail", (String[])object2, false, 4, null);
        VideoDetailViewModel.h(this.this$0).q(object);
        return Unit.a;
    }
}

