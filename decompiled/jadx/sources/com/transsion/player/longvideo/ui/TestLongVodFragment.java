package com.transsion.player.longvideo.ui;

import android.app.Application;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.activity.u;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baseui.fragment.BaseFragment;
import ho.o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0004R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/transsion/player/longvideo/ui/TestLongVodFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lho/o;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "c0", "(Landroid/view/LayoutInflater;)Lho/o;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "onPause", "onResume", "onStop", "Lfo/a;", "a", "Lfo/a;", "playerControl", "Lcom/transsion/baselib/db/video/VideoDetailPlayDao;", "b", "Lkotlin/Lazy;", "getVideoDetailPlayDao", "()Lcom/transsion/baselib/db/video/VideoDetailPlayDao;", "videoDetailPlayDao", "LongVideo_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TestLongVodFragment extends BaseFragment<o> {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public fo.a f57197a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f57198b = LazyKt.b(new u0());

    /* compiled from: source */
    public static final class a extends u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TestLongVodFragment f57199a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(TestLongVodFragment testLongVodFragment) {
            super(true);
            this.f57199a = testLongVodFragment;
        }

        public void handleOnBackPressed() {
            fo.a b02 = this.f57199a.f57197a;
            if (b02 != null) {
                b02.onBackPressed();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final VideoDetailPlayDao d0() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).D1();
    }

    /* renamed from: c0 */
    public o getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        o c11 = o.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(View view, Bundle bundle) {
        LongVodPlayerView longVodPlayerView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        o oVar = (o) getMViewBinding();
        if (oVar != null) {
            longVodPlayerView = oVar.f61858e;
        } else {
            longVodPlayerView = null;
        }
        this.f57197a = longVodPlayerView;
        o oVar2 = (o) getMViewBinding();
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new TestLongVodFragment$initView$2((Continuation<? super TestLongVodFragment$initView$2>) null), 3, (Object) null);
        requireActivity().getOnBackPressedDispatcher().i(this, new a(this));
    }

    public void onPause() {
        super.onPause();
        fo.a aVar = this.f57197a;
        if (aVar != null) {
            aVar.onViewPause();
        }
    }

    public void onResume() {
        super.onResume();
        fo.a aVar = this.f57197a;
        if (aVar != null) {
            aVar.onViewResume();
        }
    }

    public void onStop() {
        super.onStop();
        fo.a aVar = this.f57197a;
        if (aVar != null) {
            aVar.onSaveHistory();
        }
    }

    public void lazyLoadData() {
    }
}
