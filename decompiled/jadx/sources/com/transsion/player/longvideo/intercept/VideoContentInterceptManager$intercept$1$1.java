package com.transsion.player.longvideo.intercept;

import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.moviedetailapi.bean.Subject;
import go.a;
import ho.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.player.longvideo.intercept.VideoContentInterceptManager$intercept$1$1", f = "VideoContentInterceptManager.kt", l = {53}, m = "invokeSuspend")
/* compiled from: source */
final class VideoContentInterceptManager$intercept$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ a $bean;
    final /* synthetic */ d $callback;
    final /* synthetic */ PlaybackInterceptionManager $interceptionManager;
    final /* synthetic */ a $longVdPlayerBean;
    final /* synthetic */ com.transsion.player.ui.longvideo.a $playerControl;
    final /* synthetic */ j $viewBinding;
    int label;
    final /* synthetic */ VideoContentInterceptManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VideoContentInterceptManager$intercept$1$1(VideoContentInterceptManager videoContentInterceptManager, a aVar, a aVar2, j jVar, com.transsion.player.ui.longvideo.a aVar3, PlaybackInterceptionManager playbackInterceptionManager, d dVar, Continuation<? super VideoContentInterceptManager$intercept$1$1> continuation) {
        super(2, continuation);
        this.this$0 = videoContentInterceptManager;
        this.$bean = aVar;
        this.$longVdPlayerBean = aVar2;
        this.$viewBinding = jVar;
        this.$playerControl = aVar3;
        this.$interceptionManager = playbackInterceptionManager;
        this.$callback = dVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoContentInterceptManager$intercept$1$1(this.this$0, this.$bean, this.$longVdPlayerBean, this.$viewBinding, this.$playerControl, this.$interceptionManager, this.$callback, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String subjectId;
        String str;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        String str2 = "";
        if (i11 == 0) {
            ResultKt.b(obj);
            PlaybackRecordDao f12 = this.this$0.i();
            Subject m11 = this.$bean.m();
            if (m11 == null || (str = m11.getSubjectId()) == null) {
                str = str2;
            }
            int l11 = this.$longVdPlayerBean.l();
            int e11 = this.$longVdPlayerBean.e();
            this.label = 1;
            obj = f12.a(str, l11, e11, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        PlaybackRecordTable playbackRecordTable = (PlaybackRecordTable) obj;
        a.C0299a aVar = lg.a.f27369a;
        String e12 = this.this$0.h();
        Subject m12 = this.$bean.m();
        if (!(m12 == null || (subjectId = m12.getSubjectId()) == null)) {
            str2 = subjectId;
        }
        int l12 = this.$longVdPlayerBean.l();
        int e13 = this.$longVdPlayerBean.e();
        a.C0299a.f(aVar, "premium_p", e12 + " --> intercept() --> 资源内容拦截 --> subjectId = " + str2 + " --> se = " + l12 + " --> ep = " + e13 + " --> playbackRecord = " + playbackRecordTable, false, 4, (Object) null);
        this.this$0.j(this.$bean, playbackRecordTable, this.$viewBinding, this.$playerControl, this.$interceptionManager, this.$callback);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((VideoContentInterceptManager$intercept$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
