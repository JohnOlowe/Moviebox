package com.transsion.player.longvideo.intercept;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import go.a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.player.longvideo.intercept.PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1", f = "PlaybackInterceptAdView.kt", l = {173}, m = "invokeSuspend")
/* compiled from: source */
final class PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ BiddingIntermediateMaterialBean $maxEcpmObject;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ PlaybackInterceptAdView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1(PlaybackInterceptAdView playbackInterceptAdView, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, Context context, Continuation<? super PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1> continuation) {
        super(2, continuation);
        this.this$0 = playbackInterceptAdView;
        this.$maxEcpmObject = biddingIntermediateMaterialBean;
        this.$context = context;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1(this.this$0, this.$maxEcpmObject, this.$context, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        PlaybackInterceptAdView playbackInterceptAdView;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean;
        Context context;
        a aVar;
        Object obj2;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        String str;
        String str2;
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        AppCompatActivity appCompatActivity2;
        LifecycleCoroutineScope a12;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            a access$getLongVdPlayerBean$p = this.this$0.f56931h;
            if (access$getLongVdPlayerBean$p != null) {
                PlaybackInterceptAdView playbackInterceptAdView2 = this.this$0;
                BiddingIntermediateMaterialBean biddingIntermediateMaterialBean2 = this.$maxEcpmObject;
                Context context2 = this.$context;
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                PlaybackRecordDao access$getPlaybackRecordDao = playbackInterceptAdView2.getPlaybackRecordDao();
                String o11 = access$getLongVdPlayerBean$p.o();
                int l11 = access$getLongVdPlayerBean$p.l();
                int e11 = access$getLongVdPlayerBean$p.e();
                this.L$0 = playbackInterceptAdView2;
                this.L$1 = biddingIntermediateMaterialBean2;
                this.L$2 = context2;
                this.L$3 = access$getLongVdPlayerBean$p;
                this.L$4 = objectRef3;
                this.L$5 = objectRef3;
                this.label = 1;
                obj2 = access$getPlaybackRecordDao.a(o11, l11, e11, this);
                if (obj2 == f11) {
                    return f11;
                }
                objectRef2 = objectRef3;
                playbackInterceptAdView = playbackInterceptAdView2;
                biddingIntermediateMaterialBean = biddingIntermediateMaterialBean2;
                context = context2;
                aVar = access$getLongVdPlayerBean$p;
                objectRef = objectRef2;
            }
            return Unit.f74408a;
        } else if (i11 == 1) {
            objectRef2 = (Ref.ObjectRef) this.L$5;
            objectRef = (Ref.ObjectRef) this.L$4;
            ResultKt.b(obj);
            playbackInterceptAdView = (PlaybackInterceptAdView) this.L$0;
            biddingIntermediateMaterialBean = (BiddingIntermediateMaterialBean) this.L$1;
            context = (Context) this.L$2;
            aVar = (a) this.L$3;
            obj2 = obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        objectRef2.element = obj2;
        if (objectRef.element == null) {
            objectRef.element = new PlaybackRecordTable(aVar.o(), aVar.l(), aVar.e(), 0, 0, false, 56, (DefaultConstructorMarker) null);
        }
        if (biddingIntermediateMaterialBean != null) {
            str = biddingIntermediateMaterialBean.getSceneId();
        } else {
            str = null;
        }
        if (Intrinsics.c(str, "VideoStartBidScene")) {
            if (context instanceof AppCompatActivity) {
                appCompatActivity2 = (AppCompatActivity) context;
            } else {
                appCompatActivity2 = null;
            }
            if (!(appCompatActivity2 == null || (a12 = v.a(appCompatActivity2)) == null)) {
                t1 unused = k.d(a12, (CoroutineContext) null, (CoroutineStart) null, new PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1$1$1(objectRef, playbackInterceptAdView, (Continuation<? super PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1$1$1>) null), 3, (Object) null);
            }
        } else {
            if (biddingIntermediateMaterialBean != null) {
                str2 = biddingIntermediateMaterialBean.getSceneId();
            } else {
                str2 = null;
            }
            if (Intrinsics.c(str2, "VideoEndBidScene")) {
                if (context instanceof AppCompatActivity) {
                    appCompatActivity = (AppCompatActivity) context;
                } else {
                    appCompatActivity = null;
                }
                if (!(appCompatActivity == null || (a11 = v.a(appCompatActivity)) == null)) {
                    t1 unused2 = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1$1$2(objectRef, playbackInterceptAdView, (Continuation<? super PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1$1$2>) null), 3, (Object) null);
                }
            }
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
