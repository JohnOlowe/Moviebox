package com.transsnet.downloader.view;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsnet.downloader.manager.g;
import java.lang.ref.WeakReference;
import jj.a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.view.DownloadingTipsDialogFragment$opnAudio$1", f = "DownloadingTipsDialogFragment.kt", l = {302}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadingTipsDialogFragment$opnAudio$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ DownloadingTipsDialogFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadingTipsDialogFragment$opnAudio$1(DownloadingTipsDialogFragment downloadingTipsDialogFragment, Continuation<? super DownloadingTipsDialogFragment$opnAudio$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadingTipsDialogFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadingTipsDialogFragment$opnAudio$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        AppCompatActivity appCompatActivity;
        String str;
        String str2;
        int i11;
        int i12;
        String str3;
        AppCompatActivity appCompatActivity2;
        Object f11 = IntrinsicsKt.f();
        int i13 = this.label;
        if (i13 == 0) {
            ResultKt.b(obj);
            Context context = this.this$0.getContext();
            if (context instanceof AppCompatActivity) {
                appCompatActivity2 = (AppCompatActivity) context;
            } else {
                appCompatActivity2 = null;
            }
            if (appCompatActivity2 == null) {
                return Unit.f74408a;
            }
            g x02 = this.this$0.G0();
            DownloadBean w02 = this.this$0.f71960j;
            Intrinsics.e(w02);
            x02.k(w02);
            a v02 = this.this$0.F0();
            DownloadBean w03 = this.this$0.f71960j;
            Intrinsics.e(w03);
            String url = w03.getUrl();
            this.L$0 = appCompatActivity2;
            this.label = 1;
            obj2 = v02.c(url, this);
            if (obj2 == f11) {
                return f11;
            }
            appCompatActivity = appCompatActivity2;
        } else if (i13 == 1) {
            appCompatActivity = (AppCompatActivity) this.L$0;
            ResultKt.b(obj);
            obj2 = obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AudioBean audioBean = (AudioBean) obj2;
        if (audioBean == null) {
            DownloadBean w04 = this.this$0.f71960j;
            Intrinsics.e(w04);
            String url2 = w04.getUrl();
            DownloadBean w05 = this.this$0.f71960j;
            Intrinsics.e(w05);
            String cover = w05.getCover();
            DownloadBean w06 = this.this$0.f71960j;
            Intrinsics.e(w06);
            Long size = w06.getSize();
            DownloadBean w07 = this.this$0.f71960j;
            Intrinsics.e(w07);
            String url3 = w07.getUrl();
            DownloadBean w08 = this.this$0.f71960j;
            Intrinsics.e(w08);
            String name = w08.getName();
            DownloadBean w09 = this.this$0.f71960j;
            if (w09 != null) {
                str = w09.getSubjectId();
            } else {
                str = null;
            }
            DownloadBean w010 = this.this$0.f71960j;
            if (w010 != null) {
                str2 = w010.getPostId();
            } else {
                str2 = null;
            }
            DownloadBean w011 = this.this$0.f71960j;
            if (w011 != null) {
                i11 = w011.getSe();
            } else {
                i11 = 0;
            }
            DownloadBean w012 = this.this$0.f71960j;
            if (w012 != null) {
                i12 = w012.getEp();
            } else {
                i12 = 0;
            }
            DownloadBean w013 = this.this$0.f71960j;
            if (w013 != null) {
                str3 = w013.getSubjectName();
            } else {
                str3 = null;
            }
            audioBean = new AudioBean(url2, cover, Boxing.e(0), size, url3, name, (String) null, (Integer) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, str2, str, (String) null, 0, str3, i11, i12, 106432, (DefaultConstructorMarker) null);
            DownloadBean w014 = this.this$0.f71960j;
            Intrinsics.e(w014);
            audioBean.setPostId(w014.getPostId());
            DownloadBean w015 = this.this$0.f71960j;
            Intrinsics.e(w015);
            audioBean.setResourceId(w015.getResourceId());
            DownloadBean w016 = this.this$0.f71960j;
            Intrinsics.e(w016);
            audioBean.setSubjectId(w016.getSubjectId());
            DownloadBean w017 = this.this$0.f71960j;
            Intrinsics.e(w017);
            audioBean.setGroupId(w017.getGroupId());
        }
        IFloatingApi z02 = this.this$0.getMFloatApi();
        if (z02 != null) {
            z02.a(new WeakReference(appCompatActivity), audioBean);
        }
        IAudioApi y02 = this.this$0.getMAudioApi();
        if (y02 != null) {
            IAudioApi.a.a(y02, audioBean, false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadingTipsDialogFragment$opnAudio$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
