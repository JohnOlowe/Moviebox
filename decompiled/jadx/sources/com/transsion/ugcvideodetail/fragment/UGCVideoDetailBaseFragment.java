package com.transsion.ugcvideodetail.fragment;

import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.u;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.v;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.ad.strategy.d;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.player.orplayer.g;
import com.transsion.ugcvideodetail.hepler.e;
import com.transsion.ugcvideodetail.widget.UGCVideoDetailPlayListView;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper;
import com.transsion.wrapperad.view.cardpage.NativeCardPageView;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import ox.b;
import qv.i;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0006H$¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u0006H$¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0006H$¢\u0006\u0004\b\u0018\u0010\u0005J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0012J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u001a\u0010\u0012J\u001f\u0010\u001e\u001a\u00020\u00062\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\u0006H\u0004¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010\u0005J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u001cH\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010\u0005J\r\u0010+\u001a\u00020\u0006¢\u0006\u0004\b+\u0010\u0005J\u001b\u0010.\u001a\u00020\u00062\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,H\u0014¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u001cH\u0016¢\u0006\u0004\b1\u0010)J\u000f\u00102\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u0010\u0005J\u000f\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u0010\u0005J\u0017\u00106\u001a\u00020\u001c2\u0006\u00105\u001a\u000204H\u0014¢\u0006\u0004\b6\u00107J\u0011\u00109\u001a\u0004\u0018\u000108H$¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0006H\u0016¢\u0006\u0004\b;\u0010\u0005J\u0019\u0010=\u001a\u00020\u00062\b\u0010<\u001a\u0004\u0018\u00010\u0010H\u0004¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0006H\u0004¢\u0006\u0004\b?\u0010\u0005R$\u0010D\u001a\u0004\u0018\u00010\u00108\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010\u0012\"\u0004\bC\u0010>R$\u0010H\u001a\u0004\u0018\u00010\u00108\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bE\u0010A\u001a\u0004\bF\u0010\u0012\"\u0004\bG\u0010>R$\u0010L\u001a\u0004\u0018\u00010\u00108\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bI\u0010A\u001a\u0004\bJ\u0010\u0012\"\u0004\bK\u0010>R\"\u0010T\u001a\u00020M8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR$\u0010\\\u001a\u0004\u0018\u00010U8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R$\u0010d\u001a\u0004\u0018\u00010]8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR*\u0010j\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010\u001fR\"\u0010n\u001a\u00020\u00108\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\bk\u0010A\u001a\u0004\bl\u0010\u0012\"\u0004\bm\u0010>R$\u0010r\u001a\u0004\u0018\u00010\u00108\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\bo\u0010A\u001a\u0004\bp\u0010\u0012\"\u0004\bq\u0010>R$\u0010v\u001a\u0004\u0018\u00010\u00108\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\bs\u0010A\u001a\u0004\bt\u0010\u0012\"\u0004\bu\u0010>R\u0016\u0010z\u001a\u00020w8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u0010~\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0018\u0010\u0001\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0010\u0001R\u0016\u0010\u0001\u001a\u00020\u00108&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0001\u0010\u0012R\u0016\u0010\u0001\u001a\u00020\u00108&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0001\u0010\u0012¨\u0006\u0001"}, d2 = {"Lcom/transsion/ugcvideodetail/fragment/UGCVideoDetailBaseFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lqv/i;", "Lyn/a;", "<init>", "()V", "", "I0", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "n0", "(Landroidx/fragment/app/FragmentManager;)V", "Landroid/view/LayoutInflater;", "inflater", "E0", "(Landroid/view/LayoutInflater;)Lqv/i;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "receiveArguments", "initViewData", "initListener", "F0", "H0", "q0", "w0", "B0", "Lkotlin/Function0;", "", "callback", "R", "(Lkotlin/jvm/functions/Function0;)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "M0", "l0", "onResume", "onPause", "hidden", "onHiddenChanged", "(Z)V", "onStop", "L0", "Lgo/a;", "bean", "o0", "(Lgo/a;)V", "isInPictureInPictureMode", "onPictureInPictureModeChanged", "onHomeClick", "onRecentClick", "Lcom/transsion/videofloat/bean/FloatActionType;", "actionType", "V0", "(Lcom/transsion/videofloat/bean/FloatActionType;)Z", "Lpx/a;", "u0", "()Lpx/a;", "onDestroy", "genre", "K0", "(Ljava/lang/String;)V", "m0", "a", "Ljava/lang/String;", "v0", "setLastPageFrom", "lastPageFrom", "b", "D0", "T0", "ugcVideoId", "c", "getUgcVideoType", "U0", "ugcVideoType", "Lcom/transsion/player/longvideo/ui/LongVodUiType;", "d", "Lcom/transsion/player/longvideo/ui/LongVodUiType;", "t0", "()Lcom/transsion/player/longvideo/ui/LongVodUiType;", "O0", "(Lcom/transsion/player/longvideo/ui/LongVodUiType;)V", "curPlayerUiType", "Lfo/a;", "e", "Lfo/a;", "y0", "()Lfo/a;", "P0", "(Lfo/a;)V", "playerControl", "Lcom/transsion/ugcvideodetail/hepler/e;", "f", "Lcom/transsion/ugcvideodetail/hepler/e;", "s0", "()Lcom/transsion/ugcvideodetail/hepler/e;", "N0", "(Lcom/transsion/ugcvideodetail/hepler/e;)V", "bottomRecHelper", "g", "Lkotlin/jvm/functions/Function0;", "r0", "()Lkotlin/jvm/functions/Function0;", "setBackCallback", "backCallback", "h", "C0", "S0", "trackId", "i", "A0", "R0", "previousTrackId", "j", "z0", "Q0", "previousPageVideoId", "", "k", "J", "pageLoadStartTime", "Lcom/transsion/wrapperad/view/cardpage/NativeCardPageAdHelper;", "l", "Lcom/transsion/wrapperad/view/cardpage/NativeCardPageAdHelper;", "adHelper", "m", "Z", "isLoadedAd", "x0", "PAGE_NAME", "getTAG", "TAG", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public abstract class UGCVideoDetailBaseFragment extends PageStatusFragment<i> implements yn.a {

    /* renamed from: a  reason: collision with root package name */
    private String f68253a;

    /* renamed from: b  reason: collision with root package name */
    private String f68254b;

    /* renamed from: c  reason: collision with root package name */
    private String f68255c;

    /* renamed from: d  reason: collision with root package name */
    private LongVodUiType f68256d = LongVodUiType.MIDDLE;

    /* renamed from: e  reason: collision with root package name */
    private fo.a f68257e;

    /* renamed from: f  reason: collision with root package name */
    private e f68258f;

    /* renamed from: g  reason: collision with root package name */
    private Function0 f68259g;

    /* renamed from: h  reason: collision with root package name */
    private String f68260h;

    /* renamed from: i  reason: collision with root package name */
    private String f68261i;

    /* renamed from: j  reason: collision with root package name */
    private String f68262j;

    /* renamed from: k  reason: collision with root package name */
    private long f68263k;

    /* renamed from: l  reason: collision with root package name */
    private NativeCardPageAdHelper f68264l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f68265m;

    /* compiled from: source */
    public static final class a extends u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCVideoDetailBaseFragment f68266a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment) {
            super(true);
            this.f68266a = uGCVideoDetailBaseFragment;
        }

        public void handleOnBackPressed() {
            Function0 r02 = this.f68266a.r0();
            if (r02 != null && ((Boolean) r02.invoke()).booleanValue()) {
                return;
            }
            if (this.f68266a.y0() != null) {
                fo.a y02 = this.f68266a.y0();
                if (y02 != null) {
                    y02.onBackPressed();
                    return;
                }
                return;
            }
            FragmentActivity activity = this.f68266a.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    public UGCVideoDetailBaseFragment() {
        String uuid = UUID.randomUUID().toString();
        Intrinsics.g(uuid, "toString(...)");
        this.f68260h = uuid;
    }

    /* access modifiers changed from: private */
    public static final void G0(UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        FragmentActivity activity;
        if (uGCVideoDetailBaseFragment.f68257e == null) {
            FragmentActivity activity2 = uGCVideoDetailBaseFragment.getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        } else if (!uGCVideoDetailBaseFragment.V0(FloatActionType.BACK) && (activity = uGCVideoDetailBaseFragment.getActivity()) != null) {
            activity.finish();
        }
    }

    private final void I0() {
        ConstraintLayout b11;
        i iVar = (i) getMViewBinding();
        if (iVar != null && (b11 = iVar.getRoot()) != null) {
            b11.post(new j0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void J0(UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment) {
        FragmentActivity activity = uGCVideoDetailBaseFragment.getActivity();
        if (activity != null) {
            b.f76203a.c().e(activity, uGCVideoDetailBaseFragment.B0(), uGCVideoDetailBaseFragment.f68254b, uGCVideoDetailBaseFragment.x0(), uGCVideoDetailBaseFragment.w0());
        }
    }

    private final void n0(FragmentManager fragmentManager) {
        try {
            List<Fragment> y02 = fragmentManager.y0();
            Intrinsics.g(y02, "getFragments(...)");
            for (Fragment fragment : y02) {
                if (fragment instanceof BaseBottomDialogFragment) {
                    BaseBottomDialogFragment.m0((BaseBottomDialogFragment) fragment, false, 1, (Object) null);
                } else if ((fragment instanceof DialogFragment) && ((DialogFragment) fragment).isAdded()) {
                    ((DialogFragment) fragment).dismissAllowingStateLoss();
                }
            }
        } catch (Exception e11) {
            Exception exc = e11;
            a.C0299a aVar = lg.a.f27369a;
            String tag = getTAG();
            String message = exc.getMessage();
            a.C0299a.k(aVar, tag, "dismissDialogsInFragmentManager error: " + message, exc, false, 8, (Object) null);
        }
    }

    public static /* synthetic */ void p0(UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, go.a aVar, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                aVar = null;
            }
            uGCVideoDetailBaseFragment.o0(aVar);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: feedback");
    }

    public String A0() {
        return this.f68261i;
    }

    /* access modifiers changed from: protected */
    public String B0() {
        return null;
    }

    public String C0() {
        return this.f68260h;
    }

    /* access modifiers changed from: protected */
    public final String D0() {
        return this.f68254b;
    }

    /* renamed from: E0 */
    public i getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        i c11 = i.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    /* access modifiers changed from: protected */
    public abstract void F0();

    /* access modifiers changed from: protected */
    public abstract void H0();

    /* access modifiers changed from: protected */
    public final void K0(String str) {
        i iVar;
        NativeCardPageView nativeCardPageView;
        NativeCardPageAdHelper G;
        NativeCardPageAdHelper F;
        if (!this.f68265m && (iVar = (i) getMViewBinding()) != null && (nativeCardPageView = iVar.f76847m) != null) {
            this.f68265m = true;
            c.g(nativeCardPageView);
            NativeCardPageAdHelper nativeCardPageAdHelper = this.f68264l;
            if (nativeCardPageAdHelper != null && (G = nativeCardPageAdHelper.G("StreamingMediaContentScene")) != null && (F = G.F(d.f51589a.a(str))) != null) {
                F.u(nativeCardPageView);
            }
        }
    }

    public final void L0() {
        g gVar;
        fo.a aVar;
        ox.c cVar = ox.c.f76208a;
        fo.a aVar2 = this.f68257e;
        if (aVar2 != null) {
            gVar = aVar2.getPlayer();
        } else {
            gVar = null;
        }
        if (!cVar.c(gVar) && (aVar = this.f68257e) != null) {
            aVar.release();
        }
        fo.a aVar3 = this.f68257e;
        if (aVar3 != null) {
            aVar3.onPageDestroy();
        }
    }

    public void M0() {
        this.f68263k = System.currentTimeMillis();
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        long j11 = this.f68263k;
        a.C0299a.f(aVar, tag, "resetPageLoadStartTime: " + j11, false, 4, (Object) null);
    }

    /* access modifiers changed from: protected */
    public final void N0(e eVar) {
        this.f68258f = eVar;
    }

    /* access modifiers changed from: protected */
    public final void O0(LongVodUiType longVodUiType) {
        Intrinsics.h(longVodUiType, "<set-?>");
        this.f68256d = longVodUiType;
    }

    /* access modifiers changed from: protected */
    public final void P0(fo.a aVar) {
        this.f68257e = aVar;
    }

    public void Q0(String str) {
        this.f68262j = str;
    }

    public void R(Function0 function0) {
        this.f68259g = function0;
    }

    public void R0(String str) {
        this.f68261i = str;
    }

    public void S0(String str) {
        Intrinsics.h(str, "<set-?>");
        this.f68260h = str;
    }

    /* access modifiers changed from: protected */
    public final void T0(String str) {
        this.f68254b = str;
    }

    /* access modifiers changed from: protected */
    public final void U0(String str) {
        this.f68255c = str;
    }

    /* access modifiers changed from: protected */
    public boolean V0(FloatActionType floatActionType) {
        Intrinsics.h(floatActionType, "actionType");
        return false;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public abstract String getTAG();

    public void initListener() {
        AppCompatImageView appCompatImageView;
        i iVar = (i) getMViewBinding();
        if (iVar != null && (appCompatImageView = iVar.f76843i) != null) {
            appCompatImageView.setOnClickListener(new i0(this));
        }
    }

    public void initViewData() {
        View view;
        i iVar = (i) getMViewBinding();
        if (!(iVar == null || (view = iVar.f76852r) == null)) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                bVar.height = com.blankj.utilcode.util.d.c();
                view.setLayoutParams(bVar);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        }
        this.f68264l = new NativeCardPageAdHelper(v.a(this));
        requireActivity().getOnBackPressedDispatcher().i(this, new a(this));
        F0();
        H0();
        q0();
        I0();
    }

    /* access modifiers changed from: protected */
    public final void l0() {
        HashMap g11;
        if (this.f68263k > 0) {
            long currentTimeMillis = System.currentTimeMillis() - this.f68263k;
            hj.b logViewConfig = getLogViewConfig();
            if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
                String str = (String) g11.put("load_duration", String.valueOf(currentTimeMillis));
            }
            a.C0299a aVar = lg.a.f27369a;
            String tag = getTAG();
            a.C0299a.f(aVar, tag, "load_duration: " + currentTimeMillis + " ms", false, 4, (Object) null);
        }
    }

    /* access modifiers changed from: protected */
    public final void m0() {
        FragmentManager supportFragmentManager;
        try {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            n0(childFragmentManager);
            FragmentActivity activity = getActivity();
            if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
                n0(supportFragmentManager);
            }
        } catch (Exception e11) {
            Exception exc = e11;
            a.C0299a aVar = lg.a.f27369a;
            String tag = getTAG();
            String message = exc.getMessage();
            a.C0299a.k(aVar, tag, "dismissAllDialogs error: " + message, exc, false, 8, (Object) null);
        }
    }

    public hj.b newLogViewConfig() {
        return new hj.b(x0(), false, 2, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    public void o0(go.a aVar) {
        Navigator.x(TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_PLAY").K("ugc_video_id", this.f68254b), requireContext(), (bg.c) null, 2, (Object) null);
    }

    public void onDestroy() {
        super.onDestroy();
        setMViewBinding(null);
        NativeCardPageAdHelper nativeCardPageAdHelper = this.f68264l;
        if (nativeCardPageAdHelper != null) {
            nativeCardPageAdHelper.x();
        }
        this.f68264l = null;
    }

    public void onHiddenChanged(boolean z10) {
        i iVar;
        UGCVideoDetailPlayListView uGCVideoDetailPlayListView;
        super.onHiddenChanged(z10);
        if (z10 && (iVar = (i) getMViewBinding()) != null && (uGCVideoDetailPlayListView = iVar.f76848n) != null) {
            uGCVideoDetailPlayListView.clearExposureCache();
        }
    }

    public void onHomeClick() {
        super.onHomeClick();
        a.C0299a.f(lg.a.f27369a, "VideoFloat", "StreamDetail onHomeClick", false, 4, (Object) null);
        V0(FloatActionType.HOME);
    }

    public void onPause() {
        UGCVideoDetailPlayListView uGCVideoDetailPlayListView;
        super.onPause();
        NativeCardPageAdHelper nativeCardPageAdHelper = this.f68264l;
        if (nativeCardPageAdHelper != null) {
            nativeCardPageAdHelper.C();
        }
        i iVar = (i) getMViewBinding();
        if (iVar != null && (uGCVideoDetailPlayListView = iVar.f76848n) != null) {
            uGCVideoDetailPlayListView.clearExposureCache();
        }
    }

    public void onPictureInPictureModeChanged(boolean z10) {
        fo.a aVar;
        super.onPictureInPictureModeChanged(z10);
        if (z10) {
            FragmentActivity activity = getActivity();
            if (activity != null && !activity.isDestroyed() && !activity.isFinishing()) {
                px.a u02 = u0();
                if (u02 != null && Build.VERSION.SDK_INT >= 31) {
                    a.C0299a.f(lg.a.f27369a, "VideoFloat-pip", "onPictureInPictureModeChanged stream--- updateData==2", false, 4, (Object) null);
                    ox.e.f76209a.b().h(activity, u02);
                }
            } else {
                return;
            }
        }
        ox.e.f76209a.b().onPipModeChanged(z10);
        fo.a aVar2 = this.f68257e;
        if (aVar2 != null) {
            aVar2.onPipModeChanged(z10);
        }
        if (!z10 && (aVar = this.f68257e) != null) {
            aVar.exitFullScreen();
        }
    }

    public void onRecentClick() {
        super.onRecentClick();
        a.C0299a.f(lg.a.f27369a, "VideoFloat", "StreamDetail onRecentClick", false, 4, (Object) null);
        V0(FloatActionType.HOME);
    }

    public void onResume() {
        super.onResume();
        fo.a aVar = this.f68257e;
        if (aVar != null) {
            aVar.onViewResume();
        }
    }

    public void onStop() {
        g gVar;
        fo.a aVar;
        super.onStop();
        fo.a aVar2 = this.f68257e;
        if (aVar2 != null) {
            aVar2.onSaveHistory();
        }
        ox.c cVar = ox.c.f76208a;
        fo.a aVar3 = this.f68257e;
        if (aVar3 != null) {
            gVar = aVar3.getPlayer();
        } else {
            gVar = null;
        }
        if (!cVar.c(gVar) && (aVar = this.f68257e) != null) {
            aVar.onViewPause();
        }
    }

    /* access modifiers changed from: protected */
    public abstract void q0();

    /* access modifiers changed from: protected */
    public final Function0 r0() {
        return this.f68259g;
    }

    public void receiveArguments() {
        String str;
        hj.b logViewConfig;
        HashMap g11;
        HashMap g12;
        super.receiveArguments();
        this.f68263k = System.currentTimeMillis();
        this.f68253a = hj.i.f61672a.i();
        hj.b logViewConfig2 = getLogViewConfig();
        if (logViewConfig2 != null) {
            logViewConfig2.j(this.f68253a);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("parent_track_id");
        } else {
            str = null;
        }
        R0(str);
        hj.b logViewConfig3 = getLogViewConfig();
        if (!(logViewConfig3 == null || (g12 = logViewConfig3.g()) == null)) {
            String str2 = (String) g12.put("track_id", C0());
        }
        String A0 = A0();
        if (A0 != null && (logViewConfig = getLogViewConfig()) != null && (g11 = logViewConfig.g()) != null) {
            String str3 = (String) g11.put("parent_track_id", A0);
        }
    }

    /* access modifiers changed from: protected */
    public final e s0() {
        return this.f68258f;
    }

    /* access modifiers changed from: protected */
    public final LongVodUiType t0() {
        return this.f68256d;
    }

    /* access modifiers changed from: protected */
    public abstract px.a u0();

    /* access modifiers changed from: protected */
    public final String v0() {
        return this.f68253a;
    }

    public String w0() {
        return null;
    }

    public abstract String x0();

    /* access modifiers changed from: protected */
    public final fo.a y0() {
        return this.f68257e;
    }

    public String z0() {
        return this.f68262j;
    }
}
