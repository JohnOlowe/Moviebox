package com.transsion.rewardscenter.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.text.u;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.cloud.tmc.integration.event.EventConstants;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baseui.dialog.BaseMemberLoadingDialog;
import com.transsion.baseui.util.o;
import com.transsion.member.MemberViewModel;
import com.transsion.member.adapter.l;
import com.transsion.memberapi.MemberTaskItem;
import com.transsion.memberapi.MemberTaskItemCheckInInfo;
import com.transsion.memberapi.MemberTaskSubmitCheckInRes;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.model.RewardsCenterModel;
import com.transsion.rewardscenter.prize.PrizeListView;
import com.transsion.rewardscenter.redeem.RedeemView;
import com.transsion.rewardscenter.utils.AppInstallBroadcastHelper;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenter.utils.q;
import com.transsion.rewardscenter.view.PrizeFlowView;
import com.transsion.rewardscenter.view.RewardsCenterTaskView;
import com.transsion.rewardscenterapi.Banner;
import com.transsion.rewardscenterapi.DrawResult;
import com.transsion.rewardscenterapi.IRewardsCenterApi;
import com.transsion.rewardscenterapi.Lottery;
import com.transsion.rewardscenterapi.PrizeFlow;
import com.transsion.rewardscenterapi.Redeem;
import com.transsion.rewardscenterapi.Rule;
import com.transsion.rewardscenterapi.SkuPoint;
import com.transsion.rewardscenterapi.Task;
import com.transsion.rewardscenterapi.TopUpType;
import com.transsion.rewardscenterapi.User;
import com.transsion.rewardscenterapi.UserPrize;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import ej.f;
import f.j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lg.a;
import vp.d;
import vp.h;

@SourceDebugExtension
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 t2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001uB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0005J\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010!\u001a\u0004\u0018\u00010\u001eH\u0014¢\u0006\u0004\b!\u0010 J\u0019\u0010$\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\u0005J\u0017\u0010+\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0012H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u0010\u0005J\u000f\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u0010\u0005J\u000f\u00104\u001a\u00020\u0006H\u0016¢\u0006\u0004\b4\u0010\u0005J\u000f\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010\u0005J\r\u00106\u001a\u00020\u0006¢\u0006\u0004\b6\u0010\u0005J\r\u00107\u001a\u00020\u0006¢\u0006\u0004\b7\u0010\u0005J\r\u00108\u001a\u00020\u0006¢\u0006\u0004\b8\u0010\u0005J\u0015\u0010;\u001a\u00020\u00062\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020\u00062\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@J!\u0010E\u001a\u00020\u00062\u0006\u0010B\u001a\u00020A2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010C¢\u0006\u0004\bE\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010HR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u001b\u0010X\u001a\u00020S8BX\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u001b\u0010]\u001a\u00020Y8BX\u0002¢\u0006\f\n\u0004\bZ\u0010U\u001a\u0004\b[\u0010\\R\u001b\u0010b\u001a\u00020^8BX\u0002¢\u0006\f\n\u0004\b_\u0010U\u001a\u0004\b`\u0010aR\u001d\u0010g\u001a\u0004\u0018\u00010c8BX\u0002¢\u0006\f\n\u0004\bd\u0010U\u001a\u0004\be\u0010fR\u0018\u0010k\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010m\u001a\u00020L8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bl\u0010NR\"\u0010s\u001a\u0010\u0012\f\u0012\n p*\u0004\u0018\u00010o0o0n8\u0002X\u0004¢\u0006\u0006\n\u0004\bq\u0010r¨\u0006v"}, d2 = {"Lcom/transsion/rewardscenter/ui/RewardsCenterFragment;", "Lcom/transsion/rewardscenter/ui/FitStatusBarFragment;", "Lvp/d;", "Ldz/a;", "<init>", "()V", "", "S0", "Lcom/transsion/rewardscenterapi/Lottery;", "lottery", "E1", "(Lcom/transsion/rewardscenterapi/Lottery;)V", "Lcom/transsion/rewardscenterapi/User;", "info", "H1", "(Lcom/transsion/rewardscenterapi/User;)V", "", "point", "", "X0", "(I)Ljava/lang/String;", "prizeId", "v1", "(Ljava/lang/String;)V", "C1", "I1", "z1", "F1", "W0", "x1", "Landroid/view/View;", "n0", "()Landroid/view/View;", "o0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroy", "Landroid/view/LayoutInflater;", "inflater", "b1", "(Landroid/view/LayoutInflater;)Lvp/d;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "initViewData", "initViewModel", "initListener", "retryLoadData", "A1", "showLoading", "V0", "Lcom/transsion/rewardscenterapi/DrawResult;", "drawResult", "u1", "(Lcom/transsion/rewardscenterapi/DrawResult;)V", "Lcom/transsnet/loginapi/bean/UserInfo;", "user", "onLogin", "(Lcom/transsnet/loginapi/bean/UserInfo;)V", "Lcom/transsion/rewardscenterapi/TopUpType;", "topUpType", "Lcom/transsion/rewardscenterapi/SkuPoint;", "skuPoint", "J1", "(Lcom/transsion/rewardscenterapi/TopUpType;Lcom/transsion/rewardscenterapi/SkuPoint;)V", "b", "Ljava/lang/String;", "source", "c", "sceneId", "", "d", "Z", "isFromAdTask", "e", "Lcom/transsion/rewardscenterapi/SkuPoint;", "bannerSkuPoint", "Lcom/transsion/rewardscenter/model/RewardsCenterModel;", "f", "Lkotlin/Lazy;", "a1", "()Lcom/transsion/rewardscenter/model/RewardsCenterModel;", "rewardsCenterModel", "Lcom/transsion/member/MemberViewModel;", "g", "Z0", "()Lcom/transsion/member/MemberViewModel;", "memberViewModel", "Lcom/transsion/baseui/dialog/BaseMemberLoadingDialog;", "h", "Y0", "()Lcom/transsion/baseui/dialog/BaseMemberLoadingDialog;", "loadingDialog", "Lcom/transsnet/loginapi/ILoginApi;", "i", "getLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "loginApi", "Lcom/transsion/member/adapter/l;", "j", "Lcom/transsion/member/adapter/l;", "taskAdapter", "k", "isFirstResume", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "l", "Landroidx/activity/result/b;", "claimRewardLauncher", "m", "a", "RewardsCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class RewardsCenterFragment extends FitStatusBarFragment<d> implements dz.a {

    /* renamed from: m  reason: collision with root package name */
    public static final a f60084m = new a((DefaultConstructorMarker) null);

    /* renamed from: n  reason: collision with root package name */
    public static final int f60085n = 8;

    /* renamed from: b  reason: collision with root package name */
    private String f60086b;

    /* renamed from: c  reason: collision with root package name */
    private String f60087c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f60088d;

    /* renamed from: e  reason: collision with root package name */
    private SkuPoint f60089e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f60090f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f60091g;

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f60092h = LazyKt.b(new t0());

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f60093i = LazyKt.b(new u0());

    /* renamed from: j  reason: collision with root package name */
    private l f60094j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f60095k = true;

    /* renamed from: l  reason: collision with root package name */
    private final androidx.activity.result.b f60096l;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60097a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60097a = function1;
        }

        public final Function a() {
            return this.f60097a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f60097a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class c implements RequestListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RewardsCenterFragment f60098a;

        c(RewardsCenterFragment rewardsCenterFragment) {
            this.f60098a = rewardsCenterFragment;
        }

        /* renamed from: a */
        public boolean onResourceReady(Drawable drawable, Object obj, Target target, DataSource dataSource, boolean z10) {
            CardView cardView;
            Intrinsics.h(drawable, "resource");
            Intrinsics.h(obj, "model");
            Intrinsics.h(dataSource, "dataSource");
            d dVar = (d) this.f60098a.getMViewBinding();
            if (!(dVar == null || (cardView = dVar.f63928h) == null)) {
                ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = -2;
                } else {
                    layoutParams = null;
                }
                cardView.setLayoutParams(layoutParams);
                q.c("banner", (Map) null, 2, (Object) null);
            }
            return false;
        }

        public boolean onLoadFailed(GlideException glideException, Object obj, Target target, boolean z10) {
            CardView cardView;
            Intrinsics.h(target, "target");
            d dVar = (d) this.f60098a.getMViewBinding();
            if (!(dVar == null || (cardView = dVar.f63928h) == null)) {
                jg.c.g(cardView);
            }
            a.C0299a.f(lg.a.f27369a, "RewardsCenter", "--> banner image load failed", false, 4, (Object) null);
            return false;
        }
    }

    public RewardsCenterFragment() {
        RewardsCenterFragment$special$$inlined$viewModels$default$1 rewardsCenterFragment$special$$inlined$viewModels$default$1 = new RewardsCenterFragment$special$$inlined$viewModels$default$1(this);
        this.f60090f = FragmentViewModelLazyKt.a(this, Reflection.b(RewardsCenterModel.class), new RewardsCenterFragment$special$$inlined$viewModels$default$2(rewardsCenterFragment$special$$inlined$viewModels$default$1), new RewardsCenterFragment$special$$inlined$viewModels$default$3(rewardsCenterFragment$special$$inlined$viewModels$default$1, this));
        RewardsCenterFragment$special$$inlined$viewModels$default$4 rewardsCenterFragment$special$$inlined$viewModels$default$4 = new RewardsCenterFragment$special$$inlined$viewModels$default$4(this);
        this.f60091g = FragmentViewModelLazyKt.a(this, Reflection.b(MemberViewModel.class), new RewardsCenterFragment$special$$inlined$viewModels$default$5(rewardsCenterFragment$special$$inlined$viewModels$default$4), new RewardsCenterFragment$special$$inlined$viewModels$default$6(rewardsCenterFragment$special$$inlined$viewModels$default$4, this));
        androidx.activity.result.b registerForActivityResult = registerForActivityResult(new j(), new w(this));
        Intrinsics.g(registerForActivityResult, "registerForActivityResult(...)");
        this.f60096l = registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public static final Unit B1(RewardsCenterFragment rewardsCenterFragment) {
        rewardsCenterFragment.V0();
        return Unit.f74408a;
    }

    private final void C1() {
        FragmentManager supportFragmentManager;
        FragmentActivity activity = getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            supportFragmentManager.G1("treasure_wheel_result_dismissed", getViewLifecycleOwner(), new k0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void D1(RewardsCenterFragment rewardsCenterFragment, String str, Bundle bundle) {
        Intrinsics.h(str, "<unused var>");
        Intrinsics.h(bundle, "<unused var>");
        a.C0299a.f(lg.a.f27369a, "RewardsCenter", "--> TreasureWheelStateDialog dismissed", false, 4, (Object) null);
        RewardsCenterModel.j(rewardsCenterFragment.a1(), (Function0) null, 1, (Object) null);
    }

    private final void E1(Lottery lottery) {
        ConstraintLayout constraintLayout;
        Collection prizeItems;
        PrizeListView prizeListView;
        String imageUrl;
        AppCompatImageView appCompatImageView;
        CardView cardView;
        PrizeFlowView prizeFlowView;
        PrizeFlowView prizeFlowView2;
        if (lottery != null) {
            List<PrizeFlow> prizeFlows = lottery.getPrizeFlows();
            if (prizeFlows != null && !prizeFlows.isEmpty()) {
                d dVar = (d) getMViewBinding();
                if (!(dVar == null || (prizeFlowView2 = dVar.f63927g) == null)) {
                    prizeFlowView2.setPrizeFlows(prizeFlows);
                }
                d dVar2 = (d) getMViewBinding();
                if (!(dVar2 == null || (prizeFlowView = dVar2.f63927g) == null)) {
                    jg.c.k(prizeFlowView);
                }
            }
            Banner banner = lottery.getBanner();
            if (banner != null && (imageUrl = banner.getImageUrl()) != null && !StringsKt.q0(imageUrl) && banner.getEnable()) {
                this.f60089e = banner.getSku();
                d dVar3 = (d) getMViewBinding();
                if (!(dVar3 == null || (cardView = dVar3.f63928h) == null)) {
                    jg.c.k(cardView);
                    ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
                    layoutParams.height = 0;
                    cardView.setLayoutParams(layoutParams);
                }
                d dVar4 = (d) getMViewBinding();
                if (!(dVar4 == null || (appCompatImageView = dVar4.f63923c) == null)) {
                    Glide.with((Fragment) this).load(banner.getImageUrl()).listener(new c(this)).into((ImageView) appCompatImageView);
                }
            }
            UserPrize userPrize = lottery.getUserPrize();
            if (userPrize != null) {
                d dVar5 = (d) getMViewBinding();
                if (!(dVar5 == null || (prizeListView = dVar5.f63930j) == null)) {
                    prizeListView.setData(userPrize);
                }
                if (userPrize.getDrawChance() != null || ((prizeItems = userPrize.getPrizeItems()) != null && !prizeItems.isEmpty())) {
                    d dVar6 = (d) getMViewBinding();
                    if (!(dVar6 == null || (constraintLayout = dVar6.f63931k) == null)) {
                        jg.c.k(constraintLayout);
                    }
                    q.c("prize_list", (Map) null, 2, (Object) null);
                }
            }
        }
    }

    private final void F1() {
        getParentFragmentManager().G1("phone_bottom_sheet_result", getViewLifecycleOwner(), new l0(this));
    }

    /* access modifiers changed from: private */
    public static final void G1(RewardsCenterFragment rewardsCenterFragment, String str, Bundle bundle) {
        Intrinsics.h(str, "<unused var>");
        Intrinsics.h(bundle, "bundle");
        rewardsCenterFragment.W0();
        TopUpType topUpType = TopUpType.BANNER;
        int i11 = bundle.getInt(EventConstants.KEY_SOURCE, topUpType.getValue());
        String string = bundle.getString("number");
        String str2 = "";
        if (string == null) {
            string = str2;
        }
        String string2 = bundle.getString("cc");
        if (string2 == null) {
            string2 = str2;
        }
        String string3 = bundle.getString("iso");
        if (string3 != null) {
            str2 = string3;
        }
        com.transsion.rewardscenter.utils.b.f60150a.g(string2, str2, string);
        if (i11 == topUpType.getValue() || i11 == TopUpType.REDEEM.getValue()) {
            RewardsCenterModel a12 = rewardsCenterFragment.a1();
            FragmentActivity activity = rewardsCenterFragment.getActivity();
            Intrinsics.f(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            a12.y((AppCompatActivity) activity, string, i11);
        } else if (i11 == TopUpType.PHONE_CREDIT.getValue()) {
            rewardsCenterFragment.a1().B(string2, string, str2);
        }
    }

    private final void H1(User user) {
        String str;
        d dVar;
        h hVar;
        ShapeableImageView shapeableImageView;
        h hVar2;
        AppCompatTextView appCompatTextView;
        h hVar3;
        AppCompatTextView appCompatTextView2;
        d dVar2 = (d) getMViewBinding();
        if (!(dVar2 == null || (hVar3 = dVar2.f63926f) == null || (appCompatTextView2 = hVar3.f63970g) == null)) {
            appCompatTextView2.setText(X0(user.getPoint()));
        }
        if (user.isLogin()) {
            str = user.getNickname();
            if (str == null) {
                str = "";
            }
        } else {
            str = "Log in";
        }
        String m11 = androidx.core.text.a.c().m(str, u.f9769a);
        d dVar3 = (d) getMViewBinding();
        if (!(dVar3 == null || (hVar2 = dVar3.f63926f) == null || (appCompatTextView = hVar2.f63969f) == null)) {
            appCompatTextView.setText(m11);
        }
        String avatar = user.getAvatar();
        if (avatar != null && (dVar = (d) getMViewBinding()) != null && (hVar = dVar.f63926f) != null && (shapeableImageView = hVar.f63966c) != null) {
            f.a aVar = f.f61182a;
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            aVar.m(requireContext).g(avatar).i(R$mipmap.profile_default_avatar).d(shapeableImageView);
        }
    }

    private final void I1() {
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            ILoginApi loginApi = getLoginApi();
            if (loginApi != null) {
                loginApi.p(this);
            }
            ILoginApi loginApi2 = getLoginApi();
            if (loginApi2 != null) {
                loginApi2.g(this);
            }
            ILoginApi loginApi3 = getLoginApi();
            if (loginApi3 != null) {
                Context requireContext = requireContext();
                Intrinsics.g(requireContext, "requireContext(...)");
                loginApi3.j(requireContext);
                unit = Unit.f74408a;
            } else {
                unit = null;
            }
            Result.m1constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public static /* synthetic */ void K1(RewardsCenterFragment rewardsCenterFragment, TopUpType topUpType, SkuPoint skuPoint, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            skuPoint = null;
        }
        rewardsCenterFragment.J1(topUpType, skuPoint);
    }

    private final void S0() {
        Intent intent;
        Intent intent2;
        RecyclerView recyclerView;
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && intent.getBooleanExtra("extra_rewards_center_scroll_bottom", false)) {
            d dVar = (d) getMViewBinding();
            if (!(dVar == null || (recyclerView = dVar.f63925e) == null)) {
                recyclerView.postDelayed(new v(this), 500);
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && (intent2 = activity2.getIntent()) != null) {
                intent2.removeExtra("extra_rewards_center_scroll_bottom");
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void T0(RewardsCenterFragment rewardsCenterFragment) {
        NestedScrollView nestedScrollView;
        d dVar = (d) rewardsCenterFragment.getMViewBinding();
        if (dVar != null && (nestedScrollView = dVar.f63937q) != null) {
            nestedScrollView.fullScroll(130);
        }
    }

    /* access modifiers changed from: private */
    public static final void U0(RewardsCenterFragment rewardsCenterFragment, ActivityResult activityResult) {
        d dVar;
        PrizeListView prizeListView;
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1) {
            String q11 = rewardsCenterFragment.a1().q();
            rewardsCenterFragment.a1().A((String) null);
            if (!(q11 == null || (dVar = (d) rewardsCenterFragment.getMViewBinding()) == null || (prizeListView = dVar.f63930j) == null)) {
                prizeListView.markClaimed(q11);
            }
            String string = rewardsCenterFragment.getString(R$string.success_claim);
            Intrinsics.g(string, "getString(...)");
            p.a(true, string);
            return;
        }
        rewardsCenterFragment.a1().A((String) null);
    }

    private final void W0() {
        PhoneBottomSheetFragment phoneBottomSheetFragment;
        Fragment k02 = getParentFragmentManager().k0("PhoneBottomSheetFragment");
        if (k02 instanceof PhoneBottomSheetFragment) {
            phoneBottomSheetFragment = (PhoneBottomSheetFragment) k02;
        } else {
            phoneBottomSheetFragment = null;
        }
        if (phoneBottomSheetFragment != null) {
            phoneBottomSheetFragment.dismissAllowingStateLoss();
        }
    }

    private final String X0(int i11) {
        if (i11 < 1000) {
            return String.valueOf(i11);
        }
        if (i11 < 10000) {
            String format = String.format("%,d", Arrays.copyOf(new Object[]{Integer.valueOf(i11)}, 1));
            Intrinsics.g(format, "format(...)");
            return format;
        } else if (i11 < 1000000) {
            return (i11 / 1000) + CampaignEx.JSON_KEY_AD_K;
        } else {
            return (i11 / 1000000) + "M";
        }
    }

    private final BaseMemberLoadingDialog Y0() {
        return (BaseMemberLoadingDialog) this.f60092h.getValue();
    }

    private final MemberViewModel Z0() {
        return (MemberViewModel) this.f60091g.getValue();
    }

    private final RewardsCenterModel a1() {
        return (RewardsCenterModel) this.f60090f.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit c1(RewardsCenterFragment rewardsCenterFragment, View view) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        Intrinsics.h(view, "it");
        rewardsCenterFragment.getParentFragmentManager().g1();
        FragmentActivity activity = rewardsCenterFragment.getActivity();
        if (!(activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null)) {
            onBackPressedDispatcher.l();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit d1(RewardsCenterFragment rewardsCenterFragment, View view) {
        Intrinsics.h(view, "it");
        rewardsCenterFragment.z1();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit e1(RewardsCenterFragment rewardsCenterFragment, View view) {
        Intrinsics.h(view, "it");
        rewardsCenterFragment.z1();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit f1(RewardsCenterFragment rewardsCenterFragment, View view) {
        Intrinsics.h(view, "it");
        rewardsCenterFragment.x1();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit g1(RewardsCenterFragment rewardsCenterFragment, View view) {
        RewardsCenterTaskView rewardsCenterTaskView;
        Intrinsics.h(view, "it");
        d dVar = (d) rewardsCenterFragment.getMViewBinding();
        if (!(dVar == null || (rewardsCenterTaskView = dVar.f63935o) == null)) {
            rewardsCenterTaskView.scrollToSelf();
        }
        return Unit.f74408a;
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi) this.f60093i.getValue();
    }

    /* access modifiers changed from: private */
    public static final void h1(RewardsCenterFragment rewardsCenterFragment, View view) {
        User w11 = rewardsCenterFragment.a1().w();
        if (w11 != null && !w11.isLogin()) {
            rewardsCenterFragment.I1();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit i1(RewardsCenterFragment rewardsCenterFragment, Redeem redeem) {
        CardView cardView;
        Collection skuPointList;
        RedeemView redeemView;
        if (redeem != null) {
            d dVar = (d) rewardsCenterFragment.getMViewBinding();
            if (!(dVar == null || (redeemView = dVar.f63933m) == null)) {
                redeemView.setRedeemData(redeem);
            }
            if (redeem.getLotteryPrize() != null || ((skuPointList = redeem.getSkuPointList()) != null && !skuPointList.isEmpty())) {
                d dVar2 = (d) rewardsCenterFragment.getMViewBinding();
                if (!(dVar2 == null || (cardView = dVar2.f63932l) == null)) {
                    jg.c.k(cardView);
                }
                q.c("redeem_rewards", (Map) null, 2, (Object) null);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit j1(RewardsCenterFragment rewardsCenterFragment, Task task) {
        d dVar;
        RewardsCenterTaskView rewardsCenterTaskView;
        CardView cardView;
        RewardsCenterTaskView rewardsCenterTaskView2;
        if (task != null) {
            d dVar2 = (d) rewardsCenterFragment.getMViewBinding();
            if (!(dVar2 == null || (rewardsCenterTaskView2 = dVar2.f63935o) == null)) {
                rewardsCenterTaskView2.setTaskData(task);
            }
            d dVar3 = (d) rewardsCenterFragment.getMViewBinding();
            if (!(dVar3 == null || (cardView = dVar3.f63934n) == null)) {
                jg.c.k(cardView);
            }
            q.c("earn_points", (Map) null, 2, (Object) null);
            if (!(!rewardsCenterFragment.f60088d || (dVar = (d) rewardsCenterFragment.getMViewBinding()) == null || (rewardsCenterTaskView = dVar.f63935o) == null)) {
                rewardsCenterTaskView.postDelayed(new m0(rewardsCenterFragment), 500);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void k1(RewardsCenterFragment rewardsCenterFragment) {
        RewardsCenterTaskView rewardsCenterTaskView;
        d dVar = (d) rewardsCenterFragment.getMViewBinding();
        if (dVar != null && (rewardsCenterTaskView = dVar.f63935o) != null) {
            rewardsCenterTaskView.scrollToSelf();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit l1(RewardsCenterFragment rewardsCenterFragment, Rule rule) {
        ArrayList arrayList;
        String str;
        AppCompatTextView appCompatTextView;
        if (rule != null) {
            List<String> terms = rule.getTerms();
            if (terms != null) {
                arrayList = new ArrayList();
                for (Object next : terms) {
                    if (((String) next).length() > 0) {
                        arrayList.add(next);
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList == null || arrayList.size() != 0) {
                List<String> terms2 = rule.getTerms();
                if (terms2 == null || (str = CollectionsKt.s0(terms2, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)) == null) {
                    str = "";
                }
                d dVar = (d) rewardsCenterFragment.getMViewBinding();
                if (!(dVar == null || (appCompatTextView = dVar.f63940t) == null)) {
                    appCompatTextView.setText(str);
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final ILoginApi loginApi_delegate$lambda$1() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final Unit m1(RewardsCenterFragment rewardsCenterFragment, Boolean bool) {
        if (bool.booleanValue()) {
            rewardsCenterFragment.showLoading();
        } else {
            rewardsCenterFragment.V0();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit n1(RewardsCenterFragment rewardsCenterFragment, Pair pair) {
        String str;
        if (pair == null) {
            return Unit.f74408a;
        }
        rewardsCenterFragment.a1().m().n((Object) null);
        if (Intrinsics.c((String) pair.getFirst(), "400")) {
            str = (String) pair.getSecond();
            if (str == null) {
                str = rewardsCenterFragment.getString(R$string.claim_failed);
                Intrinsics.g(str, "getString(...)");
            }
        } else {
            str = rewardsCenterFragment.getString(R$string.claim_failed);
            Intrinsics.g(str, "getString(...)");
        }
        p.a(false, str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit o1(RewardsCenterFragment rewardsCenterFragment, Pair pair) {
        PrizeListView prizeListView;
        PrizeListView prizeListView2;
        if (pair == null) {
            return Unit.f74408a;
        }
        String str = (String) pair.component1();
        boolean booleanValue = ((Boolean) pair.component2()).booleanValue();
        rewardsCenterFragment.a1().n().n((Object) null);
        if (booleanValue) {
            d dVar = (d) rewardsCenterFragment.getMViewBinding();
            if (!(dVar == null || (prizeListView2 = dVar.f63930j) == null)) {
                prizeListView2.markClaimed(str);
            }
            String string = rewardsCenterFragment.getString(R$string.success_claim);
            Intrinsics.g(string, "getString(...)");
            p.a(true, string);
        } else {
            d dVar2 = (d) rewardsCenterFragment.getMViewBinding();
            if (!(dVar2 == null || (prizeListView = dVar2.f63930j) == null)) {
                prizeListView.markTopUp(str);
            }
        }
        IRewardsCenterApi iRewardsCenterApi = (IRewardsCenterApi) TheRouter.d(IRewardsCenterApi.class, new Object[0]);
        if (iRewardsCenterApi != null) {
            iRewardsCenterApi.d();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit p1(RewardsCenterFragment rewardsCenterFragment, List list) {
        l lVar = rewardsCenterFragment.f60094j;
        if (lVar != null) {
            lVar.n1(list);
        }
        rewardsCenterFragment.S0();
        return Unit.f74408a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: com.transsion.memberapi.MemberTaskItemInvite} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: com.transsion.memberapi.MemberTaskItemInvite} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: com.transsion.memberapi.MemberTaskItemInvite} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: com.transsion.memberapi.MemberTaskItemInvite} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit q1(com.transsion.rewardscenter.ui.RewardsCenterFragment r7, zm.d r8) {
        /*
            com.transsion.member.adapter.l r0 = r7.f60094j
            if (r0 == 0) goto L_0x00a3
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L_0x00a3
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0010:
            boolean r1 = r0.hasNext()
            r2 = 0
            r3 = 2
            if (r1 == 0) goto L_0x002d
            java.lang.Object r1 = r0.next()
            r4 = r1
            com.transsion.memberapi.MemberTaskItem r4 = (com.transsion.memberapi.MemberTaskItem) r4
            java.lang.Integer r4 = r4.getTaskSubType()
            if (r4 != 0) goto L_0x0026
            goto L_0x0010
        L_0x0026:
            int r4 = r4.intValue()
            if (r4 != r3) goto L_0x0010
            goto L_0x002e
        L_0x002d:
            r1 = r2
        L_0x002e:
            com.transsion.memberapi.MemberTaskItem r1 = (com.transsion.memberapi.MemberTaskItem) r1
            if (r1 == 0) goto L_0x00a3
            int r0 = r8.a()
            java.lang.String r4 = r8.d()
            com.transsion.memberapi.MemberTaskRewardInfo r8 = r8.b()
            if (r8 == 0) goto L_0x009c
            java.lang.String r5 = "0"
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r4, r5)
            if (r5 != 0) goto L_0x0076
            if (r0 < 0) goto L_0x0099
            java.util.List r0 = r1.getInviteList()
            if (r0 == 0) goto L_0x0099
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0056:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x006e
            java.lang.Object r5 = r0.next()
            r6 = r5
            com.transsion.memberapi.MemberTaskItemInvite r6 = (com.transsion.memberapi.MemberTaskItemInvite) r6
            java.lang.String r6 = r6.getRewardId()
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r4, r6)
            if (r6 == 0) goto L_0x0056
            r2 = r5
        L_0x006e:
            com.transsion.memberapi.MemberTaskItemInvite r2 = (com.transsion.memberapi.MemberTaskItemInvite) r2
            if (r2 == 0) goto L_0x0099
            r2.setStatus(r3)
            goto L_0x0099
        L_0x0076:
            java.util.List r0 = r1.getInviteList()
            if (r0 == 0) goto L_0x0099
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0082:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0099
            java.lang.Object r2 = r0.next()
            com.transsion.memberapi.MemberTaskItemInvite r2 = (com.transsion.memberapi.MemberTaskItemInvite) r2
            int r4 = r2.getStatus()
            r5 = 1
            if (r4 != r5) goto L_0x0082
            r2.setStatus(r3)
            goto L_0x0082
        L_0x0099:
            r1.setRewardInfo(r8)
        L_0x009c:
            com.transsion.member.adapter.l r7 = r7.f60094j
            if (r7 == 0) goto L_0x00a3
            r7.notifyDataSetChanged()
        L_0x00a3:
            kotlin.Unit r7 = kotlin.Unit.f74408a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenter.ui.RewardsCenterFragment.q1(com.transsion.rewardscenter.ui.RewardsCenterFragment, zm.d):kotlin.Unit");
    }

    /* access modifiers changed from: private */
    public static final Unit r1(RewardsCenterFragment rewardsCenterFragment, Pair pair) {
        List<Object> data;
        Object obj;
        int i11;
        MemberTaskItemCheckInInfo memberTaskItemCheckInInfo;
        l lVar = rewardsCenterFragment.f60094j;
        if (!(lVar == null || (data = lVar.getData()) == null)) {
            Iterator it = data.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                Integer taskSubType = ((MemberTaskItem) obj).getTaskSubType();
                if (taskSubType != null && taskSubType.intValue() == 8) {
                    break;
                }
            }
            MemberTaskItem memberTaskItem = (MemberTaskItem) obj;
            if (memberTaskItem != null) {
                int intValue = ((Number) pair.getFirst()).intValue();
                MemberTaskSubmitCheckInRes memberTaskSubmitCheckInRes = (MemberTaskSubmitCheckInRes) pair.getSecond();
                if (memberTaskSubmitCheckInRes != null) {
                    List<MemberTaskItemCheckInInfo> checkInList = memberTaskItem.getCheckInList();
                    if (!(checkInList == null || (memberTaskItemCheckInInfo = checkInList.get(intValue)) == null)) {
                        memberTaskItemCheckInInfo.setHasCheckIn(true);
                    }
                    if (memberTaskSubmitCheckInRes.getRewardType() == 2) {
                        User w11 = rewardsCenterFragment.a1().w();
                        if (w11 != null) {
                            i11 = w11.getPoint();
                        } else {
                            i11 = 0;
                        }
                        rewardsCenterFragment.a1().C(i11 + memberTaskSubmitCheckInRes.getRewardAmount());
                    }
                }
                l lVar2 = rewardsCenterFragment.f60094j;
                if (lVar2 != null) {
                    lVar2.notifyDataSetChanged();
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit s1(RewardsCenterFragment rewardsCenterFragment, Lottery lottery) {
        rewardsCenterFragment.E1(lottery);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit t1(RewardsCenterFragment rewardsCenterFragment, User user) {
        if (user != null) {
            rewardsCenterFragment.H1(user);
        }
        return Unit.f74408a;
    }

    private final void v1(String str) {
        Intent l11 = TheRouter.c("/rewards/claim_reward").l(requireContext());
        l11.putExtra("prize_id", str);
        this.f60096l.a(l11);
    }

    /* access modifiers changed from: private */
    public static final BaseMemberLoadingDialog w1() {
        return new BaseMemberLoadingDialog();
    }

    private final void x1() {
        String str;
        User w11 = a1().w();
        if (w11 != null) {
            if (w11.isLogin()) {
                J1(TopUpType.BANNER, this.f60089e);
            } else {
                I1();
            }
            HashMap hashMap = new HashMap();
            if (w11.isLogin()) {
                str = "1";
            } else {
                str = "0";
            }
            hashMap.put("is_login", str);
            q.a("banner", hashMap);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit y1(RewardsCenterFragment rewardsCenterFragment, String str) {
        RewardsCenterTaskView rewardsCenterTaskView;
        Intrinsics.h(str, "it");
        d dVar = (d) rewardsCenterFragment.getMViewBinding();
        if (!(dVar == null || (rewardsCenterTaskView = dVar.f63935o) == null)) {
            rewardsCenterTaskView.onPackageInstall(str);
        }
        return Unit.f74408a;
    }

    private final void z1() {
        Navigator.x(TheRouter.c("/member/point_history"), requireContext(), (bg.c) null, 2, (Object) null);
    }

    public final void A1() {
        showLoading();
        a1().i(new x(this));
        Z0().y();
    }

    public final void J1(TopUpType topUpType, SkuPoint skuPoint) {
        Intrinsics.h(topUpType, "topUpType");
        if (getParentFragmentManager().k0("PhoneBottomSheetFragment") == null) {
            PhoneBottomSheetFragment.f60074e.a(topUpType, skuPoint).show(getParentFragmentManager(), "PhoneBottomSheetFragment");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(EventConstants.KEY_SOURCE, String.valueOf(topUpType.getValue()));
            q.b("payment", linkedHashMap);
        }
    }

    public final void V0() {
        try {
            Result.Companion companion = Result.Companion;
            Y0().dismissAllowingStateLoss();
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* renamed from: b1 */
    public d getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        d c11 = d.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        AppCompatTextView appCompatTextView;
        h hVar;
        h hVar2;
        h hVar3;
        AppCompatTextView appCompatTextView2;
        AppCompatImageView appCompatImageView;
        h hVar4;
        AppCompatTextView appCompatTextView3;
        h hVar5;
        AppCompatImageView appCompatImageView2;
        AppCompatImageView appCompatImageView3;
        d dVar = (d) getMViewBinding();
        if (!(dVar == null || (appCompatImageView3 = dVar.f63922b) == null)) {
            jg.c.c(appCompatImageView3, 0, new n0(this), 1, (Object) null);
        }
        d dVar2 = (d) getMViewBinding();
        if (!(dVar2 == null || (hVar5 = dVar2.f63926f) == null || (appCompatImageView2 = hVar5.f63965b) == null)) {
            jg.c.c(appCompatImageView2, 0, new o0(this), 1, (Object) null);
        }
        d dVar3 = (d) getMViewBinding();
        if (!(dVar3 == null || (hVar4 = dVar3.f63926f) == null || (appCompatTextView3 = hVar4.f63970g) == null)) {
            jg.c.c(appCompatTextView3, 0, new p0(this), 1, (Object) null);
        }
        d dVar4 = (d) getMViewBinding();
        if (!(dVar4 == null || (appCompatImageView = dVar4.f63923c) == null)) {
            jg.c.c(appCompatImageView, 0, new q0(this), 1, (Object) null);
        }
        d dVar5 = (d) getMViewBinding();
        if (!(dVar5 == null || (hVar3 = dVar5.f63926f) == null || (appCompatTextView2 = hVar3.f63968e) == null)) {
            jg.c.c(appCompatTextView2, 0, new r0(this), 1, (Object) null);
        }
        o oVar = o.f52727a;
        d dVar6 = (d) getMViewBinding();
        ShapeableImageView shapeableImageView = null;
        if (dVar6 == null || (hVar2 = dVar6.f63926f) == null) {
            appCompatTextView = null;
        } else {
            appCompatTextView = hVar2.f63969f;
        }
        d dVar7 = (d) getMViewBinding();
        if (!(dVar7 == null || (hVar = dVar7.f63926f) == null)) {
            shapeableImageView = hVar.f63966c;
        }
        oVar.a(new View[]{appCompatTextView, shapeableImageView}, new s0(this));
    }

    public void initViewData() {
        RecyclerView recyclerView;
        PrizeListView prizeListView;
        RewardsCenterTaskView rewardsCenterTaskView;
        RedeemView redeemView;
        super.initViewData();
        androidx.lifecycle.u viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.g(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        RewardsCenterModel a12 = a1();
        WeakReference weakReference = new WeakReference(this);
        androidx.lifecycle.u viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.g(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        wp.a aVar = new wp.a(viewLifecycleOwner, a12, weakReference, v.a(viewLifecycleOwner2));
        d dVar = (d) getMViewBinding();
        if (!(dVar == null || (redeemView = dVar.f63933m) == null)) {
            redeemView.setCtxConfig(aVar);
        }
        d dVar2 = (d) getMViewBinding();
        if (!(dVar2 == null || (rewardsCenterTaskView = dVar2.f63935o) == null)) {
            rewardsCenterTaskView.setCtxConfig(aVar);
        }
        d dVar3 = (d) getMViewBinding();
        if (!(dVar3 == null || (prizeListView = dVar3.f63930j) == null)) {
            prizeListView.setCtxConfig(aVar);
        }
        d dVar4 = (d) getMViewBinding();
        if (dVar4 != null && (recyclerView = dVar4.f63925e) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            recyclerView.addItemDecoration(new l.a());
            androidx.lifecycle.u viewLifecycleOwner3 = getViewLifecycleOwner();
            Intrinsics.g(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
            l lVar = new l(viewLifecycleOwner3, Z0(), this);
            this.f60094j = lVar;
            recyclerView.setAdapter(lVar);
        }
    }

    public void initViewModel() {
        a1().p().j(getViewLifecycleOwner(), new b(new y(this)));
        a1().x().j(getViewLifecycleOwner(), new b(new a0(this)));
        a1().r().j(getViewLifecycleOwner(), new b(new b0(this)));
        a1().v().j(getViewLifecycleOwner(), new b(new c0(this)));
        a1().t().j(getViewLifecycleOwner(), new b(new d0(this)));
        a1().o().j(getViewLifecycleOwner(), new b(new e0(this)));
        a1().m().j(getViewLifecycleOwner(), new b(new f0(this)));
        a1().n().j(getViewLifecycleOwner(), new b(new h0(this)));
        Z0().N().j(getViewLifecycleOwner(), new b(new i0(this)));
        Z0().M().j(getViewLifecycleOwner(), new b(new j0(this)));
        Z0().L().j(getViewLifecycleOwner(), new b(new z(this)));
        F1();
        C1();
    }

    /* access modifiers changed from: protected */
    public View n0() {
        d dVar = (d) getMViewBinding();
        if (dVar != null) {
            return dVar.f63939s;
        }
        return null;
    }

    public hj.b newLogViewConfig() {
        UserInfo i11;
        String str = null;
        hj.b bVar = new hj.b("rewards_center", false, 2, (DefaultConstructorMarker) null);
        bVar.g().put("user_status", "me");
        HashMap g11 = bVar.g();
        ILoginApi loginApi = getLoginApi();
        if (!(loginApi == null || (i11 = loginApi.i()) == null)) {
            str = i11.getUserId();
        }
        g11.put("user_id", String.valueOf(str));
        return bVar;
    }

    /* access modifiers changed from: protected */
    public View o0() {
        d dVar = (d) getMViewBinding();
        if (dVar != null) {
            return dVar.f63937q;
        }
        return null;
    }

    public void onCreate(Bundle bundle) {
        HashMap g11;
        HashMap g12;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f60086b = arguments.getString(EventConstants.KEY_SOURCE);
            this.f60087c = arguments.getString("scene_id");
            this.f60088d = arguments.getBoolean("is_from_ad_task", false);
            hj.b logViewConfig = getLogViewConfig();
            if (!(logViewConfig == null || (g12 = logViewConfig.g()) == null)) {
                String str = (String) g12.put(EventConstants.KEY_SOURCE, this.f60086b);
            }
            hj.b logViewConfig2 = getLogViewConfig();
            if (!(logViewConfig2 == null || (g11 = logViewConfig2.g()) == null)) {
                String str2 = (String) g11.put("scene_id", this.f60087c);
            }
        }
        hj.b logViewConfig3 = getLogViewConfig();
        if (logViewConfig3 != null) {
            logViewConfig3.k(true);
        }
        AppInstallBroadcastHelper appInstallBroadcastHelper = AppInstallBroadcastHelper.f60143a;
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        appInstallBroadcastHelper.a(requireContext, new g0(this));
    }

    public void onDestroy() {
        Unit unit;
        RewardsCenterTaskView rewardsCenterTaskView;
        PrizeFlowView prizeFlowView;
        super.onDestroy();
        AppInstallBroadcastHelper appInstallBroadcastHelper = AppInstallBroadcastHelper.f60143a;
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        appInstallBroadcastHelper.b(requireContext);
        d dVar = (d) getMViewBinding();
        if (!(dVar == null || (prizeFlowView = dVar.f63927g) == null)) {
            prizeFlowView.destroy();
        }
        d dVar2 = (d) getMViewBinding();
        if (!(dVar2 == null || (rewardsCenterTaskView = dVar2.f63935o) == null)) {
            rewardsCenterTaskView.destroy();
        }
        try {
            Result.Companion companion = Result.Companion;
            ILoginApi loginApi = getLoginApi();
            if (loginApi != null) {
                loginApi.p(this);
                unit = Unit.f74408a;
            } else {
                unit = null;
            }
            Result.m1constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        a.C0800a.a(this, userInfo);
        RewardsCenterModel.j(a1(), (Function0) null, 1, (Object) null);
    }

    public void onLogout() {
        a.C0800a.b(this);
    }

    public void onPause() {
        RewardsCenterTaskView rewardsCenterTaskView;
        super.onPause();
        d dVar = (d) getMViewBinding();
        if (dVar != null && (rewardsCenterTaskView = dVar.f63935o) != null) {
            rewardsCenterTaskView.onPause();
        }
    }

    public void onResume() {
        RewardsCenterTaskView rewardsCenterTaskView;
        super.onResume();
        if (this.f60095k) {
            this.f60095k = false;
            A1();
        } else {
            Z0().y();
        }
        l lVar = this.f60094j;
        if (lVar != null) {
            lVar.notifyDataSetChanged();
        }
        S0();
        d dVar = (d) getMViewBinding();
        if (dVar != null && (rewardsCenterTaskView = dVar.f63935o) != null) {
            rewardsCenterTaskView.onResume();
        }
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        a.C0800a.c(this, userInfo);
    }

    public final void showLoading() {
        Y0().l0(this, "LoadingDialog");
    }

    public final void u1(DrawResult drawResult) {
        Intrinsics.h(drawResult, "drawResult");
        User w11 = a1().w();
        if (w11 == null || !w11.isLogin()) {
            I1();
            return;
        }
        String drawResultId = drawResult.getDrawResultId();
        if (drawResultId != null) {
            a1().A(drawResultId);
            String prizeType = drawResult.getPrizeType();
            if (prizeType != null) {
                int hashCode = prizeType.hashCode();
                if (hashCode != -277650678) {
                    if (hashCode != -206450473) {
                        if (hashCode == 84989 && prizeType.equals("VIP")) {
                            a1().f(drawResultId);
                        }
                    } else if (prizeType.equals("PHYSICAL")) {
                        v1(drawResultId);
                    }
                } else if (prizeType.equals("PHONE_CREDIT")) {
                    K1(this, TopUpType.PHONE_CREDIT, (SkuPoint) null, 2, (Object) null);
                }
            }
        } else {
            String string = getString(com.tn.lib.widget.R$string.common_failed);
            Intrinsics.g(string, "getString(...)");
            p.a(false, string);
        }
    }

    public void retryLoadData() {
    }
}
