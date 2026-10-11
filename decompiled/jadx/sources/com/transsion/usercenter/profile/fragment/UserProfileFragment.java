package com.transsion.usercenter.profile.fragment;

import ab.n;
import ak.o;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.u;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.palette.graphics.a;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.cloud.tmc.integration.event.EventConstants;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.tn.lib.view.RoomJoinAnimationView;
import com.tn.lib.view.RoomJoinStatus;
import com.tn.lib.view.expand.ExpandView;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.widget.PileLayout;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsion.moviedetailapi.IMovieDetailService;
import com.transsion.publish.api.IPublishApi;
import com.transsion.publish.bean.PublishResult;
import com.transsion.publish.view.UploadView;
import com.transsion.push.PushConstants;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.usercenter.R$drawable;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$mipmap;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.profile.ProfileSubjectListViewModel;
import com.transsion.usercenter.profile.bean.BffUserProfileData;
import com.transsion.usercenter.profile.fragment.UserProfileVideoFragment;
import com.transsion.usercenter.profile.viewmodel.UserProfileViewModel;
import com.transsion.usercenter.profile.widget.UserProfileTabTitleView;
import com.transsion.web.api.WebConstants;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import ej.f;
import fw.q0;
import hj.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.y0;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;

@SourceDebugExtension
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010!\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001OB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J!\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010 \u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00050\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u001cH\u0002¢\u0006\u0004\b#\u0010$J%\u0010(\u001a\u00020\u00052\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070%2\u0006\u0010'\u001a\u00020\u001cH\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00052\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u00020\u0005H\u0002¢\u0006\u0004\b/\u0010\u0004J\u0017\u00102\u001a\u00020\u00052\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0005H\u0002¢\u0006\u0004\b4\u0010\u0004J\u0017\u00107\u001a\u00020\u00052\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u001f\u0010;\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u001c2\u0006\u0010:\u001a\u00020\u001cH\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0005H\u0002¢\u0006\u0004\b=\u0010\u0004J\u0017\u0010@\u001a\u00020\u00022\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0007H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0005H\u0016¢\u0006\u0004\bG\u0010\u0004J\u000f\u0010H\u001a\u00020\u0005H\u0016¢\u0006\u0004\bH\u0010\u0004J\u000f\u0010I\u001a\u00020\u0005H\u0016¢\u0006\u0004\bI\u0010\u0004J\u000f\u0010J\u001a\u00020\u0005H\u0016¢\u0006\u0004\bJ\u0010\u0004J\u0017\u0010M\u001a\u00020\u00052\b\u0010L\u001a\u0004\u0018\u00010K¢\u0006\u0004\bM\u0010NR\u0016\u0010Q\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001b\u0010W\u001a\u00020R8BX\u0002¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010[\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010YR\u0016\u0010]\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010PR\u0016\u0010_\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010PR\u0016\u0010b\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bc\u0010aR\u0016\u0010f\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010aR\u0016\u0010h\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bg\u0010aR\u0016\u0010j\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010aR\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020\u001c0k8\u0002X\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010p\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\bo\u0010aR\u0014\u0010r\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\bq\u0010aR\u0014\u0010t\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\bs\u0010aR\u0014\u0010v\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\bu\u0010aR\u0014\u0010x\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\bw\u0010aR\u0014\u0010z\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\by\u0010aR\u0014\u0010|\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b{\u0010aR\u0014\u0010~\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b}\u0010aR\u0015\u0010\u0001\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010aR\u0016\u0010\u0001\u001a\u00020\u001c8\u0002XD¢\u0006\u0007\n\u0005\b\u0001\u0010aR\u0018\u0010\u0001\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010PR\u001b\u0010\u0001\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\"\u0010\u0001\u001a\u0005\u0018\u00010\u00018BX\u0002¢\u0006\u000f\n\u0005\b\u0001\u0010T\u001a\u0006\b\u0001\u0010\u0001R\"\u0010\u0001\u001a\u0005\u0018\u00010\u00018BX\u0002¢\u0006\u000f\n\u0005\b\u0001\u0010T\u001a\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/transsion/usercenter/profile/fragment/UserProfileFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lfw/q0;", "<init>", "()V", "", "S0", "", "targetUserId", "Lcom/transsion/usercenter/profile/fragment/UserProfileVideoFragment;", "V0", "(Ljava/lang/String;)Lcom/transsion/usercenter/profile/fragment/UserProfileVideoFragment;", "Landroidx/fragment/app/Fragment;", "U0", "()Landroidx/fragment/app/Fragment;", "l1", "m1", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "Lnet/lucode/hackware/magicindicator/MagicIndicator;", "indicator", "T0", "(Landroidx/viewpager2/widget/ViewPager2;Lnet/lucode/hackware/magicindicator/MagicIndicator;)V", "Lcom/transsion/usercenter/profile/bean/BffUserProfileData;", "profile", "P0", "(Lcom/transsion/usercenter/profile/bean/BffUserProfileData;)V", "imageUrl", "", "fallbackColor", "Lkotlin/Function1;", "onColorReady", "W0", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V", "inputColor", "R0", "(I)I", "", "avatarUrls", "finalBfColor", "v1", "(Ljava/util/List;I)V", "", "subscribed", "x1", "(Z)V", "n1", "j1", "Landroid/content/Context;", "context", "w1", "(Landroid/content/Context;)V", "z1", "", "collapsePercentage", "O0", "(F)V", "verticalOffset", "totalScrollRange", "y1", "(II)V", "p1", "Landroid/view/LayoutInflater;", "inflater", "a1", "(Landroid/view/LayoutInflater;)Lfw/q0;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "initViewData", "initViewModel", "retryLoadData", "initListener", "Lcom/transsion/publish/bean/PublishResult;", "event", "t1", "(Lcom/transsion/publish/bean/PublishResult;)V", "a", "Z", "isSubscribed", "Lcom/transsion/usercenter/profile/viewmodel/UserProfileViewModel;", "b", "Lkotlin/Lazy;", "X0", "()Lcom/transsion/usercenter/profile/viewmodel/UserProfileViewModel;", "mViewModel", "c", "Ljava/lang/String;", "d", "fromOptId", "e", "lastSubscribeBeforeToggle", "f", "shouldShowSubscribeToast", "g", "I", "statusBarFixedHeight", "h", "titleBarFixedHeight", "i", "topContentExpandedHeight", "j", "lastAppBarOffset", "k", "lastAppBarTotalScrollRange", "", "l", "Ljava/util/List;", "tabTitleResIds", "m", "dp22", "n", "initialCoverSize", "o", "finalCoverSize", "p", "finalHeaderSize", "q", "finalMarginStart", "r", "initialMarginStart", "s", "finalMarginTop", "t", "initialMarginTop", "u", "collapsedTitlePaddingEnd", "v", "expandedTitlePaddingEnd", "w", "hasMarkLoadResult", "x", "Lcom/transsion/publish/bean/PublishResult;", "publishEventBean", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "y", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "firstUgcVideo", "Lcom/transsion/moviedetailapi/IMovieDetailService;", "z", "Y0", "()Lcom/transsion/moviedetailapi/IMovieDetailService;", "movieDetailService", "Lcom/transsion/publish/api/IPublishApi;", "A", "Z0", "()Lcom/transsion/publish/api/IPublishApi;", "publishedApi", "B", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UserProfileFragment extends PageStatusFragment<q0> {
    public static final a B = new a((DefaultConstructorMarker) null);
    private final Lazy A = LazyKt.b(new k());

    /* renamed from: a  reason: collision with root package name */
    private boolean f69248a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f69249b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public String f69250c;

    /* renamed from: d  reason: collision with root package name */
    private String f69251d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f69252e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f69253f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public int f69254g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public int f69255h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public int f69256i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public int f69257j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f69258k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public final List f69259l = new ArrayList();

    /* renamed from: m  reason: collision with root package name */
    private final int f69260m = dk.a.b(24);

    /* renamed from: n  reason: collision with root package name */
    private final int f69261n = dk.a.b(52);

    /* renamed from: o  reason: collision with root package name */
    private final int f69262o = dk.a.b(24);

    /* renamed from: p  reason: collision with root package name */
    private final int f69263p = dk.a.b(28);

    /* renamed from: q  reason: collision with root package name */
    private final int f69264q = dk.a.b(48);

    /* renamed from: r  reason: collision with root package name */
    private final int f69265r = dk.a.b(12);

    /* renamed from: s  reason: collision with root package name */
    private final int f69266s = dk.a.b(12);

    /* renamed from: t  reason: collision with root package name */
    private final int f69267t = dk.a.b(54);

    /* renamed from: u  reason: collision with root package name */
    private final int f69268u = dk.a.b(105);

    /* renamed from: v  reason: collision with root package name */
    private final int f69269v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public boolean f69270w;

    /* renamed from: x  reason: collision with root package name */
    private PublishResult f69271x;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public UGCVideo f69272y;

    /* renamed from: z  reason: collision with root package name */
    private final Lazy f69273z = LazyKt.b(new j());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UserProfileFragment a(String str, String str2) {
            Intrinsics.h(str2, "fromOptId");
            UserProfileFragment userProfileFragment = new UserProfileFragment();
            Bundle bundle = new Bundle();
            bundle.putString("userId", str);
            bundle.putString("fromOptId", str2);
            userProfileFragment.setArguments(bundle);
            return userProfileFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends FragmentStateAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UserProfileFragment f69274a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(UserProfileFragment userProfileFragment) {
            super((Fragment) userProfileFragment);
            this.f69274a = userProfileFragment;
        }

        public Fragment createFragment(int i11) {
            if (i11 != 0) {
                Fragment z02 = this.f69274a.U0();
                if (z02 != null) {
                    return z02;
                }
                UserProfileFragment userProfileFragment = this.f69274a;
                return userProfileFragment.V0(userProfileFragment.f69250c);
            } else if (this.f69274a.f69259l.size() == 1) {
                Fragment z03 = this.f69274a.U0();
                if (z03 != null) {
                    return z03;
                }
                UserProfileFragment userProfileFragment2 = this.f69274a;
                return userProfileFragment2.V0(userProfileFragment2.f69250c);
            } else {
                UserProfileFragment userProfileFragment3 = this.f69274a;
                return userProfileFragment3.V0(userProfileFragment3.f69250c);
            }
        }

        public int getItemCount() {
            return this.f69274a.f69259l.size();
        }
    }

    /* compiled from: source */
    public static final class c extends ik.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ UserProfileFragment f69275b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ViewPager2 f69276c;

        c(UserProfileFragment userProfileFragment, ViewPager2 viewPager2) {
            this.f69275b = userProfileFragment;
            this.f69276c = viewPager2;
        }

        /* access modifiers changed from: private */
        public static final void j(ViewPager2 viewPager2, int i11, View view) {
            viewPager2.setCurrentItem(i11, true);
        }

        public int a() {
            return this.f69275b.f69259l.size();
        }

        public j00.c b(Context context) {
            Intrinsics.h(context, "context");
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setMode(2);
            linePagerIndicator.setLineHeight(0.0f);
            linePagerIndicator.setStartInterpolator(new AccelerateInterpolator());
            linePagerIndicator.setEndInterpolator(new DecelerateInterpolator(2.0f));
            linePagerIndicator.setColors(Integer.valueOf(androidx.core.content.b.getColor(context, R$color.transparent)));
            return linePagerIndicator;
        }

        public j00.d c(Context context, int i11) {
            Intrinsics.h(context, "context");
            UserProfileTabTitleView userProfileTabTitleView = new UserProfileTabTitleView(context);
            UserProfileFragment userProfileFragment = this.f69275b;
            ViewPager2 viewPager2 = this.f69276c;
            userProfileTabTitleView.setTextById(((Number) userProfileFragment.f69259l.get(i11)).intValue());
            userProfileTabTitleView.setOnClickListener(new p(viewPager2, i11));
            return userProfileTabTitleView;
        }

        public LinearLayout.LayoutParams h(Context context, int i11) {
            Intrinsics.h(context, "context");
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
            int a11 = a0.a(6.0f);
            layoutParams.setMargins(a11, 0, a11, 0);
            return layoutParams;
        }
    }

    /* compiled from: source */
    public static final class d extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MagicIndicator f69277a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ UserProfileFragment f69278b;

        d(MagicIndicator magicIndicator, UserProfileFragment userProfileFragment) {
            this.f69277a = magicIndicator;
            this.f69278b = userProfileFragment;
        }

        public void onPageScrollStateChanged(int i11) {
            super.onPageScrollStateChanged(i11);
            MagicIndicator magicIndicator = this.f69277a;
            if (magicIndicator != null) {
                magicIndicator.onPageScrollStateChanged(i11);
            }
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            super.onPageScrolled(i11, f11, i12);
            MagicIndicator magicIndicator = this.f69277a;
            if (magicIndicator != null) {
                magicIndicator.onPageScrolled(i11, f11, i12);
            }
        }

        public void onPageSelected(int i11) {
            HashMap g11;
            super.onPageSelected(i11);
            MagicIndicator magicIndicator = this.f69277a;
            if (magicIndicator != null) {
                magicIndicator.onPageSelected(i11);
            }
            if (i11 < this.f69278b.f69259l.size()) {
                UserProfileFragment userProfileFragment = this.f69278b;
                String string = userProfileFragment.getString(((Number) userProfileFragment.f69259l.get(i11)).intValue());
                Intrinsics.g(string, "getString(...)");
                hj.b logViewConfig = this.f69278b.getLogViewConfig();
                if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
                    String str = (String) g11.put("page_tab_name", string);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class e implements UserProfileVideoFragment.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UserProfileFragment f69279a;

        e(UserProfileFragment userProfileFragment) {
            this.f69279a = userProfileFragment;
        }

        public void a(Long l11, String str, UGCVideo uGCVideo) {
            HashMap g11;
            HashMap g12;
            String str2;
            if (!this.f69279a.f69270w) {
                this.f69279a.f69272y = uGCVideo;
                this.f69279a.f69270w = true;
                hj.b logViewConfig = this.f69279a.getLogViewConfig();
                if (logViewConfig != null) {
                    logViewConfig.k(true);
                }
                hj.b logViewConfig2 = this.f69279a.getLogViewConfig();
                if (!(logViewConfig2 == null || (g12 = logViewConfig2.g()) == null)) {
                    if (l11 == null || (str2 = l11.toString()) == null) {
                        str2 = "";
                    }
                    String str3 = (String) g12.put("load_duration", str2);
                }
                hj.b logViewConfig3 = this.f69279a.getLogViewConfig();
                if (logViewConfig3 != null && (g11 = logViewConfig3.g()) != null) {
                    if (str == null) {
                        str = "";
                    }
                    String str4 = (String) g11.put("ops", str);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class f extends CustomTarget {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function1 f69280a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ UserProfileFragment f69281b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f69282c;

        f(Function1 function1, UserProfileFragment userProfileFragment, int i11) {
            this.f69280a = function1;
            this.f69281b = userProfileFragment;
            this.f69282c = i11;
        }

        /* access modifiers changed from: private */
        public static final void b(int i11, Function1 function1, UserProfileFragment userProfileFragment, androidx.palette.graphics.a aVar) {
            a.e eVar;
            a.e eVar2;
            a.e eVar3;
            a.e eVar4;
            a.e eVar5;
            a.e eVar6;
            if (aVar == null || (eVar = aVar.i()) == null) {
                eVar = null;
                if (aVar != null) {
                    eVar2 = aVar.o();
                } else {
                    eVar2 = null;
                }
                if (eVar2 == null) {
                    if (aVar != null) {
                        eVar6 = aVar.m();
                    } else {
                        eVar6 = null;
                    }
                    if (eVar2 == null) {
                        if (aVar != null) {
                            eVar5 = aVar.g();
                        } else {
                            eVar5 = null;
                        }
                        if (eVar2 == null) {
                            if (aVar != null) {
                                eVar4 = aVar.k();
                            } else {
                                eVar4 = null;
                            }
                            if (eVar2 == null) {
                                if (aVar != null) {
                                    eVar3 = aVar.f();
                                } else {
                                    eVar3 = null;
                                }
                                if (eVar2 == null) {
                                    if (aVar != null) {
                                        eVar = aVar.j();
                                    }
                                }
                            }
                        }
                    }
                }
                eVar = eVar2;
            }
            if (eVar != null) {
                i11 = eVar.e();
            } else if (aVar != null) {
                i11 = aVar.h(i11);
            }
            function1.invoke(Integer.valueOf(userProfileFragment.R0(i11)));
        }

        public void onLoadFailed(Drawable drawable) {
            this.f69280a.invoke(Integer.valueOf(this.f69281b.R0(this.f69282c)));
        }

        public void onResourceReady(Bitmap bitmap, Transition transition) {
            Intrinsics.h(bitmap, "resource");
            try {
                Intrinsics.e(androidx.palette.graphics.a.b(bitmap).a().b(new q(this.f69282c, this.f69280a, this.f69281b)));
            } catch (Exception unused) {
                this.f69280a.invoke(Integer.valueOf(this.f69281b.R0(this.f69282c)));
            }
        }

        public void onLoadCleared(Drawable drawable) {
        }
    }

    /* compiled from: source */
    public static final class g implements ExpandView.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UserProfileFragment f69283a;

        g(UserProfileFragment userProfileFragment) {
            this.f69283a = userProfileFragment;
        }

        /* access modifiers changed from: private */
        public static final void g(UserProfileFragment userProfileFragment) {
            userProfileFragment.z1();
        }

        /* access modifiers changed from: private */
        public static final void h(UserProfileFragment userProfileFragment) {
            userProfileFragment.y1(userProfileFragment.f69257j, userProfileFragment.f69258k);
        }

        /* access modifiers changed from: private */
        public static final void i(UserProfileFragment userProfileFragment) {
            userProfileFragment.z1();
        }

        /* access modifiers changed from: private */
        public static final void j(UserProfileFragment userProfileFragment) {
            userProfileFragment.y1(userProfileFragment.f69257j, userProfileFragment.f69258k);
        }

        public void a(ExpandView expandView) {
            ConstraintLayout b11;
            ExpandView expandView2;
            q0 q0Var = (q0) this.f69283a.getMViewBinding();
            if (!(q0Var == null || (expandView2 = q0Var.f73479d) == null)) {
                expandView2.post(new r(this.f69283a));
            }
            q0 q0Var2 = (q0) this.f69283a.getMViewBinding();
            if (q0Var2 != null && (b11 = q0Var2.getRoot()) != null) {
                b11.post(new s(this.f69283a));
            }
        }

        public void b(ExpandView expandView) {
            ConstraintLayout b11;
            ExpandView expandView2;
            q0 q0Var = (q0) this.f69283a.getMViewBinding();
            if (!(q0Var == null || (expandView2 = q0Var.f73479d) == null)) {
                expandView2.post(new t(this.f69283a));
            }
            q0 q0Var2 = (q0) this.f69283a.getMViewBinding();
            if (q0Var2 != null && (b11 = q0Var2.getRoot()) != null) {
                b11.post(new u(this.f69283a));
            }
        }
    }

    /* compiled from: source */
    public static final class h extends u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UserProfileFragment f69284a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(UserProfileFragment userProfileFragment) {
            super(true);
            this.f69284a = userProfileFragment;
        }

        public void handleOnBackPressed() {
            this.f69284a.l1();
        }
    }

    public UserProfileFragment() {
        UserProfileFragment$special$$inlined$viewModels$default$1 userProfileFragment$special$$inlined$viewModels$default$1 = new UserProfileFragment$special$$inlined$viewModels$default$1(this);
        this.f69249b = FragmentViewModelLazyKt.a(this, Reflection.b(UserProfileViewModel.class), new UserProfileFragment$special$$inlined$viewModels$default$2(userProfileFragment$special$$inlined$viewModels$default$1), new UserProfileFragment$special$$inlined$viewModels$default$3(userProfileFragment$special$$inlined$viewModels$default$1, this));
    }

    private final void O0(float f11) {
        ViewGroup.LayoutParams layoutParams;
        int i11;
        AppCompatTextView appCompatTextView;
        RoomJoinAnimationView roomJoinAnimationView;
        boolean z10;
        boolean z11;
        boolean z12;
        q0 q0Var;
        RoomJoinAnimationView roomJoinAnimationView2;
        RoomJoinAnimationView roomJoinAnimationView3;
        q0 q0Var2;
        RoomJoinAnimationView roomJoinAnimationView4;
        int i12;
        RoomJoinAnimationView roomJoinAnimationView5;
        RoomJoinAnimationView roomJoinAnimationView6;
        ExpandView expandView;
        AppCompatImageView appCompatImageView;
        ShapeableImageView shapeableImageView;
        ShapeableImageView shapeableImageView2;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        int i13 = this.f69261n;
        float f12 = ((float) i13) - (((float) (i13 - this.f69262o)) * f11);
        float f13 = ((float) i13) - (((float) (i13 - this.f69263p)) * f11);
        int i14 = this.f69265r;
        float f14 = ((float) i14) - (((float) (i14 - this.f69264q)) * f11);
        int i15 = this.f69267t;
        float f15 = ((float) i15) - (((float) (i15 - this.f69266s)) * f11);
        q0 q0Var3 = (q0) getMViewBinding();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (q0Var3 == null || (linearLayout2 = q0Var3.f73488m) == null) {
            layoutParams = null;
        } else {
            layoutParams = linearLayout2.getLayoutParams();
        }
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart((int) f14);
        marginLayoutParams.topMargin = (int) f15;
        marginLayoutParams.height = (int) f13;
        q0 q0Var4 = (q0) getMViewBinding();
        if (!(q0Var4 == null || (linearLayout = q0Var4.f73488m) == null)) {
            linearLayout.setLayoutParams(marginLayoutParams);
        }
        q0 q0Var5 = (q0) getMViewBinding();
        if (!(q0Var5 == null || (shapeableImageView2 = q0Var5.f73484i) == null)) {
            layoutParams2 = shapeableImageView2.getLayoutParams();
        }
        Intrinsics.f(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        int i16 = (int) f12;
        layoutParams2.width = i16;
        layoutParams2.height = i16;
        q0 q0Var6 = (q0) getMViewBinding();
        if (!(q0Var6 == null || (shapeableImageView = q0Var6.f73484i) == null)) {
            shapeableImageView.setLayoutParams(layoutParams2);
        }
        float f16 = ((float) 2) * f11;
        if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        q0 q0Var7 = (q0) getMViewBinding();
        boolean z13 = true;
        if (!(q0Var7 == null || (appCompatImageView = q0Var7.f73485j) == null)) {
            appCompatImageView.setAlpha(((float) 1) - f16);
        }
        q0 q0Var8 = (q0) getMViewBinding();
        if (!(q0Var8 == null || (expandView = q0Var8.f73479d) == null)) {
            expandView.setAlpha(((float) 1) - f16);
        }
        if (!Intrinsics.c(X0().q().f(), Boolean.TRUE)) {
            q0 q0Var9 = (q0) getMViewBinding();
            if (!(q0Var9 == null || (roomJoinAnimationView6 = q0Var9.f73494s) == null)) {
                roomJoinAnimationView6.setAlpha(((float) 1) - f16);
            }
            int i17 = 0;
            if (((float) 1) - f16 > 0.0f) {
                z10 = true;
            } else {
                z10 = false;
            }
            q0 q0Var10 = (q0) getMViewBinding();
            if (q0Var10 == null || (roomJoinAnimationView5 = q0Var10.f73494s) == null || roomJoinAnimationView5.getVisibility() != 0) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (!(z11 == z10 || (q0Var2 = (q0) getMViewBinding()) == null || (roomJoinAnimationView4 = q0Var2.f73494s) == null)) {
                if (!z10 || o.f50104a.i()) {
                    i12 = 8;
                } else {
                    i12 = 0;
                }
                roomJoinAnimationView4.setVisibility(i12);
            }
            if (f11 <= 0.5f || this.f69248a) {
                z12 = false;
            } else {
                z12 = true;
            }
            q0 q0Var11 = (q0) getMViewBinding();
            if (q0Var11 == null || (roomJoinAnimationView3 = q0Var11.f73495t) == null || roomJoinAnimationView3.getVisibility() != 0) {
                z13 = false;
            }
            if (!(z13 == z12 || (q0Var = (q0) getMViewBinding()) == null || (roomJoinAnimationView2 = q0Var.f73495t) == null)) {
                if (!z12 || o.f50104a.i()) {
                    i17 = 8;
                }
                roomJoinAnimationView2.setVisibility(i17);
            }
        }
        q0 q0Var12 = (q0) getMViewBinding();
        if (q0Var12 == null || (roomJoinAnimationView = q0Var12.f73495t) == null || roomJoinAnimationView.getVisibility() != 0) {
            i11 = this.f69269v;
        } else {
            i11 = this.f69268u;
        }
        q0 q0Var13 = (q0) getMViewBinding();
        if (q0Var13 != null && (appCompatTextView = q0Var13.f73493r) != null) {
            appCompatTextView.setPaddingRelative(appCompatTextView.getPaddingStart(), appCompatTextView.getPaddingTop(), i11, appCompatTextView.getPaddingBottom());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0080, code lost:
        if (r3 == null) goto L_0x0082;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void P0(com.transsion.usercenter.profile.bean.BffUserProfileData r10) {
        /*
            r9 = this;
            r0 = 0
            hj.b r1 = r9.getLogViewConfig()
            r2 = 1
            if (r1 == 0) goto L_0x000b
            r1.k(r2)
        L_0x000b:
            g4.a r1 = r9.getMViewBinding()
            fw.q0 r1 = (fw.q0) r1
            if (r1 != 0) goto L_0x0014
            return
        L_0x0014:
            com.transsion.usercenter.profile.bean.BffUserInfo r3 = r10.getUserInfo()
            if (r3 == 0) goto L_0x0028
            java.lang.Integer r3 = r3.getUserType()
            if (r3 != 0) goto L_0x0021
            goto L_0x0028
        L_0x0021:
            int r3 = r3.intValue()
            if (r3 != 0) goto L_0x0028
            goto L_0x0044
        L_0x0028:
            com.transsion.usercenter.profile.bean.BffUserInfo r3 = r10.getUserInfo()
            if (r3 == 0) goto L_0x003c
            java.lang.Integer r3 = r3.getUserType()
            if (r3 != 0) goto L_0x0035
            goto L_0x003c
        L_0x0035:
            int r3 = r3.intValue()
            if (r3 != r2) goto L_0x003c
            goto L_0x0044
        L_0x003c:
            ak.g r3 = ak.g.f50097a
            boolean r3 = r3.b()
            if (r3 != 0) goto L_0x0050
        L_0x0044:
            java.util.List r3 = r9.f69259l
            int r4 = com.transsion.usercenter.R$string.profile_post
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.add(r4)
            goto L_0x0066
        L_0x0050:
            java.util.List r3 = r9.f69259l
            int r4 = com.transsion.usercenter.R$string.profile_video
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.add(r4)
            java.util.List r3 = r9.f69259l
            int r4 = com.transsion.usercenter.R$string.profile_post
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.add(r4)
        L_0x0066:
            r9.S0()
            com.transsion.usercenter.profile.bean.BffUserInfo r3 = r10.getUserInfo()
            java.lang.String r4 = ""
            r5 = 0
            if (r3 == 0) goto L_0x0082
            java.lang.String r3 = r3.getNickname()
            if (r3 == 0) goto L_0x0082
            boolean r6 = kotlin.text.StringsKt.q0(r3)
            if (r6 != 0) goto L_0x007f
            goto L_0x0080
        L_0x007f:
            r3 = r5
        L_0x0080:
            if (r3 != 0) goto L_0x0091
        L_0x0082:
            com.transsion.usercenter.profile.bean.BffUserInfo r3 = r10.getUserInfo()
            if (r3 == 0) goto L_0x008d
            java.lang.String r3 = r3.getUsername()
            goto L_0x008e
        L_0x008d:
            r3 = r5
        L_0x008e:
            if (r3 != 0) goto L_0x0091
            r3 = r4
        L_0x0091:
            androidx.appcompat.widget.AppCompatTextView r6 = r1.f73493r
            r6.setText(r3)
            com.transsion.usercenter.profile.bean.BffUserInfo r3 = r10.getUserInfo()
            if (r3 == 0) goto L_0x00a0
            java.lang.String r5 = r3.getProfile()
        L_0x00a0:
            if (r5 != 0) goto L_0x00a3
            r5 = r4
        L_0x00a3:
            java.lang.CharSequence r3 = kotlin.text.StringsKt.n1(r5)
            java.lang.String r3 = r3.toString()
            int r5 = r3.length()
            if (r5 != 0) goto L_0x00d2
            com.tn.lib.view.expand.ExpandView r3 = r1.f73479d
            r5 = 8
            r3.setVisibility(r5)
            androidx.constraintlayout.widget.ConstraintLayout r3 = r1.f73478c
            r5 = 12
            int r6 = dk.a.b(r5)
            r7 = 55
            int r7 = dk.a.b(r7)
            int r8 = dk.a.b(r5)
            int r5 = dk.a.b(r5)
            r3.setPadding(r6, r7, r8, r5)
            goto L_0x00dc
        L_0x00d2:
            com.tn.lib.view.expand.ExpandView r5 = r1.f73479d
            r5.setVisibility(r0)
            com.tn.lib.view.expand.ExpandView r5 = r1.f73479d
            r5.m(r3)
        L_0x00dc:
            int r3 = com.transsion.usercenter.R$string.user_profile_video_count
            com.transsion.usercenter.profile.bean.BffSubscribeInfo r5 = r10.getSubscribeInfo()
            if (r5 == 0) goto L_0x00ef
            java.lang.Integer r5 = r5.getPublishCount()
            if (r5 == 0) goto L_0x00ef
            int r5 = r5.intValue()
            goto L_0x00f0
        L_0x00ef:
            r5 = r0
        L_0x00f0:
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.Object[] r6 = new java.lang.Object[r2]
            r6[r0] = r5
            java.lang.String r3 = r9.getString(r3, r6)
            java.lang.String r5 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r5)
            com.tn.lib.widget.TnTextView r5 = r1.f73498w
            r5.setText(r3)
            com.transsion.usercenter.profile.bean.BffUserInfo r3 = r10.getUserInfo()
            if (r3 == 0) goto L_0x0114
            java.lang.String r3 = r3.getAvatar()
            if (r3 != 0) goto L_0x0113
            goto L_0x0114
        L_0x0113:
            r4 = r3
        L_0x0114:
            ej.f$a r3 = ej.f.f61182a
            android.content.Context r5 = r9.requireContext()
            java.lang.String r6 = "requireContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r5, r6)
            ej.f$b r3 = r3.m(r5)
            ej.f$b r3 = r3.g(r4)
            int r5 = com.transsion.usercenter.R$mipmap.profile_visitor_avatar
            ej.f$b r3 = r3.i(r5)
            com.google.android.material.imageview.ShapeableImageView r5 = r1.f73484i
            java.lang.String r6 = "ivRoomCover"
            kotlin.jvm.internal.Intrinsics.g(r5, r6)
            r3.d(r5)
            android.content.Context r3 = r9.requireContext()
            int r5 = com.transsion.usercenter.R$color.post_detail_top_bg
            int r3 = androidx.core.content.b.getColor(r3, r5)
            com.transsion.usercenter.profile.bean.BffSubscribeInfo r5 = r10.getSubscribeInfo()
            if (r5 == 0) goto L_0x016e
            java.util.List r5 = r5.getFollowerItems()
            if (r5 == 0) goto L_0x016e
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r5.iterator()
        L_0x0158:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x0172
            java.lang.Object r7 = r5.next()
            com.transsion.usercenter.profile.bean.BffSubscribeItem r7 = (com.transsion.usercenter.profile.bean.BffSubscribeItem) r7
            java.lang.String r7 = r7.getAvatar()
            if (r7 == 0) goto L_0x0158
            r6.add(r7)
            goto L_0x0158
        L_0x016e:
            java.util.List r6 = kotlin.collections.CollectionsKt.l()
        L_0x0172:
            com.transsion.usercenter.profile.fragment.e r5 = new com.transsion.usercenter.profile.fragment.e
            r5.<init>(r9, r6, r1)
            r9.W0(r4, r3, r5)
            com.transsion.usercenter.profile.bean.BffSubscribeInfo r3 = r10.getSubscribeInfo()
            if (r3 == 0) goto L_0x018d
            java.lang.Boolean r3 = r3.isSubscribed()
            if (r3 == 0) goto L_0x018d
            boolean r3 = r3.booleanValue()
            r9.x1(r3)
        L_0x018d:
            com.transsion.usercenter.profile.bean.BffSubscribeInfo r10 = r10.getSubscribeInfo()
            if (r10 == 0) goto L_0x019e
            java.lang.Integer r10 = r10.getFollowerCount()
            if (r10 == 0) goto L_0x019e
            int r10 = r10.intValue()
            goto L_0x019f
        L_0x019e:
            r10 = r0
        L_0x019f:
            if (r10 > 0) goto L_0x01a8
            androidx.appcompat.widget.AppCompatTextView r3 = r1.f73492q
            r4 = 4
            r3.setVisibility(r4)
            goto L_0x01ad
        L_0x01a8:
            androidx.appcompat.widget.AppCompatTextView r3 = r1.f73492q
            r3.setVisibility(r0)
        L_0x01ad:
            androidx.appcompat.widget.AppCompatTextView r1 = r1.f73492q
            if (r10 != r2) goto L_0x01b8
            int r10 = com.transsion.usercenter.R$string.one_follower
            java.lang.String r10 = r9.getString(r10)
            goto L_0x01c6
        L_0x01b8:
            int r3 = com.transsion.usercenter.R$string.x_followers
            java.lang.String r10 = java.lang.String.valueOf(r10)
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r0] = r10
            java.lang.String r10 = r9.getString(r3, r2)
        L_0x01c6:
            r1.setText(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.profile.fragment.UserProfileFragment.P0(com.transsion.usercenter.profile.bean.BffUserProfileData):void");
    }

    /* access modifiers changed from: private */
    public static final Unit Q0(UserProfileFragment userProfileFragment, List list, q0 q0Var, int i11) {
        userProfileFragment.v1(list, i11);
        q0Var.getRoot().findViewById(R$id.v_top_bg_color).setBackgroundColor(i11);
        q0Var.f73481f.setBackgroundColor(i11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final int R0(int i11) {
        float[] fArr = new float[3];
        Color.colorToHSV(i11, fArr);
        return Color.HSVToColor(new float[]{fArr[0], fArr[1], RangesKt.h(fArr[2], 0.6f)});
    }

    private final void S0() {
        ViewPager2 viewPager2;
        MagicIndicator magicIndicator;
        q0 q0Var = (q0) getMViewBinding();
        if (q0Var != null && (viewPager2 = q0Var.f73499x) != null) {
            viewPager2.setAdapter(new b(this));
            q0 q0Var2 = (q0) getMViewBinding();
            if (q0Var2 != null) {
                magicIndicator = q0Var2.f73489n;
            } else {
                magicIndicator = null;
            }
            T0(viewPager2, magicIndicator);
        }
    }

    private final void T0(ViewPager2 viewPager2, MagicIndicator magicIndicator) {
        if (magicIndicator != null) {
            ORCommonNavigator oRCommonNavigator = new ORCommonNavigator(requireContext());
            oRCommonNavigator.setFollowTouch(true);
            oRCommonNavigator.setAdapter(new c(this, viewPager2));
            magicIndicator.setNavigator(oRCommonNavigator);
        }
        viewPager2.registerOnPageChangeCallback(new d(magicIndicator, this));
        if (magicIndicator != null) {
            magicIndicator.onPageSelected(0);
        }
    }

    /* access modifiers changed from: private */
    public final Fragment U0() {
        Bundle bundle = new Bundle();
        bundle.putInt(EventConstants.KEY_SOURCE, 0);
        bundle.putString("userId", this.f69250c);
        IMovieDetailService Y0 = Y0();
        if (Y0 != null) {
            return Y0.e(bundle, ProfileSubjectListViewModel.class);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final UserProfileVideoFragment V0(String str) {
        UserProfileVideoFragment a11 = UserProfileVideoFragment.f69286i.a(str);
        a11.m0(new e(this));
        return a11;
    }

    private final void W0(String str, int i11, Function1 function1) {
        if (str == null || StringsKt.q0(str)) {
            function1.invoke(Integer.valueOf(R0(i11)));
        } else {
            Glide.with(requireContext()).asBitmap().load(str).into(new f(function1, this, i11));
        }
    }

    private final UserProfileViewModel X0() {
        return (UserProfileViewModel) this.f69249b.getValue();
    }

    private final IMovieDetailService Y0() {
        return (IMovieDetailService) this.f69273z.getValue();
    }

    private final IPublishApi Z0() {
        return (IPublishApi) this.A.getValue();
    }

    /* access modifiers changed from: private */
    public static final void b1(UserProfileFragment userProfileFragment, View view) {
        userProfileFragment.m1();
    }

    /* access modifiers changed from: private */
    public static final void c1(UserProfileFragment userProfileFragment, View view) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        FragmentActivity activity = userProfileFragment.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.l();
        }
    }

    /* access modifiers changed from: private */
    public static final void e1(UserProfileFragment userProfileFragment, View view) {
        userProfileFragment.m1();
    }

    /* access modifiers changed from: private */
    public static final void f1(UserProfileFragment userProfileFragment, AppBarLayout appBarLayout, int i11) {
        userProfileFragment.f69257j = i11;
        userProfileFragment.f69258k = appBarLayout.getTotalScrollRange();
        userProfileFragment.O0(((float) Math.abs(i11)) / ((float) appBarLayout.getTotalScrollRange()));
        userProfileFragment.y1(i11, appBarLayout.getTotalScrollRange());
    }

    /* access modifiers changed from: private */
    public static final void g1(UserProfileFragment userProfileFragment, View view) {
        userProfileFragment.l1();
    }

    /* access modifiers changed from: private */
    public static final void h1(UserProfileFragment userProfileFragment, View view) {
        lg.a.f27369a.c("Userpage", "click iv_publish", false);
        userProfileFragment.n1();
    }

    /* access modifiers changed from: private */
    public static final IMovieDetailService i1() {
        return (IMovieDetailService) TheRouter.d(IMovieDetailService.class, new Object[0]);
    }

    private final void j1() {
        Context context = getContext();
        if (context instanceof ComponentActivity) {
            l lVar = new l(this);
            FlowEventBus flowEventBus = (FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            String name = PublishResult.class.getName();
            Intrinsics.g(name, "getName(...)");
            flowEventBus.observeEvent((androidx.lifecycle.u) context, name, Lifecycle.State.CREATED, y0.c().d(), false, lVar);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit k1(UserProfileFragment userProfileFragment, PublishResult publishResult) {
        Intrinsics.h(publishResult, "evt");
        userProfileFragment.t1(publishResult);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void l1() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void m1() {
        String str;
        String str2;
        String str3;
        RoomJoinAnimationView roomJoinAnimationView;
        RoomJoinAnimationView roomJoinAnimationView2;
        UserInfo i11;
        if (!com.transsion.baseui.util.c.f52699a.a(2, 2000) && (str = this.f69250c) != null && !Intrinsics.c(X0().q().f(), Boolean.TRUE)) {
            HashMap hashMap = new HashMap();
            hashMap.put("module_name", PushConstants.TOPIC_SUBSCRIBE);
            hashMap.put("page_tab_name", getString(R$string.profile_video));
            String str4 = this.f69250c;
            ILoginApi iLoginApi = (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
            if (iLoginApi == null || (i11 = iLoginApi.i()) == null) {
                str2 = null;
            } else {
                str2 = i11.getUserId();
            }
            if (Intrinsics.c(str4, str2)) {
                str3 = "me";
            } else {
                str3 = "others";
            }
            hashMap.put("uploader_type", str3);
            com.transsion.baselib.helper.a.f52514a.f("Userpage", hashMap);
            boolean z10 = this.f69248a;
            this.f69252e = z10;
            boolean z11 = !z10;
            q0 q0Var = (q0) getMViewBinding();
            if (!(q0Var == null || (roomJoinAnimationView2 = q0Var.f73494s) == null)) {
                roomJoinAnimationView2.setStatus(RoomJoinStatus.LOADING);
            }
            q0 q0Var2 = (q0) getMViewBinding();
            if (!(q0Var2 == null || (roomJoinAnimationView = q0Var2.f73495t) == null)) {
                roomJoinAnimationView.setStatus(RoomJoinStatus.LOADING);
            }
            this.f69253f = true;
            lg.a.f27369a.c("Userpage", "click subscribe toggle -> " + z11, false);
            X0().u(str, z11);
        }
    }

    private final void n1() {
        IPublishApi Z0;
        Context context = getContext();
        if (context != null && (Z0 = Z0()) != null) {
            Z0.b(context);
        }
    }

    /* access modifiers changed from: private */
    public static final IPublishApi o1() {
        return (IPublishApi) TheRouter.d(IPublishApi.class, new Object[0]);
    }

    private final void p1() {
        X0().q().j(getViewLifecycleOwner(), new v(new m(this)));
        X0().n().j(getViewLifecycleOwner(), new v(new n(this)));
        X0().o().j(getViewLifecycleOwner(), new v(new o(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit q1(UserProfileFragment userProfileFragment, Boolean bool) {
        AppCompatImageView appCompatImageView;
        RoomJoinAnimationView roomJoinAnimationView;
        int i11;
        RoomJoinAnimationView roomJoinAnimationView2;
        int i12;
        q0 q0Var = (q0) userProfileFragment.getMViewBinding();
        int i13 = 8;
        if (!(q0Var == null || (roomJoinAnimationView2 = q0Var.f73494s) == null)) {
            if (Intrinsics.c(bool, Boolean.TRUE) || o.f50104a.i()) {
                i12 = 8;
            } else {
                i12 = 0;
            }
            roomJoinAnimationView2.setVisibility(i12);
        }
        q0 q0Var2 = (q0) userProfileFragment.getMViewBinding();
        if (!(q0Var2 == null || (roomJoinAnimationView = q0Var2.f73495t) == null)) {
            if (Intrinsics.c(bool, Boolean.TRUE) || o.f50104a.i()) {
                i11 = 8;
            } else {
                i11 = 0;
            }
            roomJoinAnimationView.setVisibility(i11);
        }
        q0 q0Var3 = (q0) userProfileFragment.getMViewBinding();
        if (!(q0Var3 == null || (appCompatImageView = q0Var3.f73483h) == null)) {
            if (Intrinsics.c(bool, Boolean.TRUE)) {
                i13 = 0;
            }
            appCompatImageView.setVisibility(i13);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0041, code lost:
        if (r7 == null) goto L_0x0043;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit r1(com.transsion.usercenter.profile.fragment.UserProfileFragment r6, java.lang.Boolean r7) {
        /*
            r0 = 0
            if (r7 == 0) goto L_0x0043
            boolean r7 = r7.booleanValue()
            r6.x1(r7)
            java.lang.String r1 = r6.f69250c
            if (r1 == 0) goto L_0x0040
            ov.d r2 = new ov.d
            r2.<init>(r1, r7)
            com.transsnet.flow.event.AppScopeVMlProvider r1 = com.transsnet.flow.event.AppScopeVMlProvider.INSTANCE
            java.lang.Class<com.transsnet.flow.event.FlowEventBus> r3 = com.transsnet.flow.event.FlowEventBus.class
            androidx.lifecycle.t0 r1 = r1.getApplicationScopeViewModel(r3)
            com.transsnet.flow.event.FlowEventBus r1 = (com.transsnet.flow.event.FlowEventBus) r1
            java.lang.Class<ov.d> r3 = ov.d.class
            java.lang.String r3 = r3.getName()
            java.lang.String r4 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r4)
            r4 = 0
            r1.postEvent(r3, r2, r4)
            boolean r1 = r6.f69253f
            if (r1 == 0) goto L_0x003d
            if (r7 == 0) goto L_0x0036
            int r7 = com.transsion.baseui.R$string.ugc_video_detail_followed
            goto L_0x0038
        L_0x0036:
            int r7 = com.transsion.baseui.R$string.ugc_video_detail_unfollowed
        L_0x0038:
            com.transsion.baseui.util.m.c(r7)
            r6.f69253f = r0
        L_0x003d:
            kotlin.Unit r7 = kotlin.Unit.f74408a
            goto L_0x0041
        L_0x0040:
            r7 = 0
        L_0x0041:
            if (r7 != 0) goto L_0x004a
        L_0x0043:
            boolean r7 = r6.f69252e
            r6.x1(r7)
            r6.f69253f = r0
        L_0x004a:
            kotlin.Unit r6 = kotlin.Unit.f74408a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.profile.fragment.UserProfileFragment.r1(com.transsion.usercenter.profile.fragment.UserProfileFragment, java.lang.Boolean):kotlin.Unit");
    }

    /* access modifiers changed from: private */
    public static final Unit s1(UserProfileFragment userProfileFragment, BffUserProfileData bffUserProfileData) {
        if (bffUserProfileData != null) {
            userProfileFragment.P0(bffUserProfileData);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void u1(UserProfileFragment userProfileFragment) {
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        userProfileFragment.w1(a11);
    }

    private final void v1(List list, int i11) {
        q0 q0Var;
        if (isAdded() && !isDetached() && !isRemoving() && (q0Var = (q0) getMViewBinding()) != null) {
            PileLayout pileLayout = q0Var.f73490o;
            Intrinsics.g(pileLayout, "plMemberIc");
            pileLayout.removeAllViews();
            int i12 = this.f69260m;
            ColorStateList valueOf = ColorStateList.valueOf(i11);
            Intrinsics.g(valueOf, "valueOf(...)");
            n m11 = n.a().q(0, 10.0f).p(n.f35878m).m();
            Intrinsics.g(m11, "build(...)");
            for (String g11 : CollectionsKt.K0(list, 8)) {
                ShapeableImageView shapeableImageView = new ShapeableImageView(requireContext());
                shapeableImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                shapeableImageView.setShapeAppearanceModel(m11);
                shapeableImageView.setStrokeWidth((float) dk.a.b(2));
                shapeableImageView.setStrokeColor(valueOf);
                int b11 = dk.a.b(1);
                shapeableImageView.setPadding(b11, b11, b11, b11);
                f.a aVar = ej.f.f61182a;
                Context requireContext = requireContext();
                Intrinsics.g(requireContext, "requireContext(...)");
                aVar.m(requireContext).g(g11).i(R$mipmap.profile_visitor_avatar).m(i12).c(i12).d(shapeableImageView);
                pileLayout.addView(shapeableImageView, i12, i12);
            }
            if (list.size() > 8) {
                FrameLayout frameLayout = new FrameLayout(requireContext());
                View view = new View(requireContext());
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(1);
                gradientDrawable.setColor(valueOf.getDefaultColor());
                view.setBackground(gradientDrawable);
                ShapeableImageView shapeableImageView2 = new ShapeableImageView(requireContext());
                shapeableImageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                shapeableImageView2.setShapeAppearanceModel(m11);
                shapeableImageView2.setStrokeWidth((float) dk.a.b(2));
                shapeableImageView2.setStrokeColor(valueOf);
                int b12 = dk.a.b(1);
                shapeableImageView2.setPadding(b12, b12, b12, b12);
                shapeableImageView2.setImageResource(R$drawable.ic_member_more);
                frameLayout.addView(view, new FrameLayout.LayoutParams(i12, i12));
                frameLayout.addView(shapeableImageView2, new FrameLayout.LayoutParams(i12, i12));
                pileLayout.addView(frameLayout, i12, i12);
            }
        }
    }

    private final void w1(Context context) {
        UploadView uploadView = new UploadView(context);
        uploadView.setPageName("Userpage");
        if (!uploadView.isShow()) {
            uploadView.setVisibility(0);
            uploadView.setAlpha(1.0f);
            Activity b11 = com.blankj.utilcode.util.a.b();
            if (b11 == null || b11.isFinishing() || b11.isDestroyed()) {
                b11 = com.blankj.utilcode.util.a.b();
            }
            if (b11 != null && !b11.isFinishing() && !b11.isDestroyed()) {
                uploadView.show(b11);
            } else {
                return;
            }
        }
        uploadView.showFloatView(this.f69271x);
    }

    private final void x1(boolean z10) {
        RoomJoinStatus roomJoinStatus;
        RoomJoinAnimationView roomJoinAnimationView;
        RoomJoinAnimationView roomJoinAnimationView2;
        this.f69248a = z10;
        if (z10) {
            roomJoinStatus = RoomJoinStatus.JOINED;
        } else {
            roomJoinStatus = RoomJoinStatus.JOIN;
        }
        q0 q0Var = (q0) getMViewBinding();
        if (!(q0Var == null || (roomJoinAnimationView2 = q0Var.f73494s) == null)) {
            roomJoinAnimationView2.setStatus(roomJoinStatus);
        }
        q0 q0Var2 = (q0) getMViewBinding();
        if (q0Var2 != null && (roomJoinAnimationView = q0Var2.f73495t) != null) {
            roomJoinAnimationView.setStatus(roomJoinStatus);
        }
    }

    /* access modifiers changed from: private */
    public final void y1(int i11, int i12) {
        float f11;
        q0 q0Var = (q0) getMViewBinding();
        if (q0Var != null && i12 >= 0) {
            if (i12 == 0) {
                f11 = 0.0f;
            } else {
                f11 = ((float) Math.abs(i11)) / ((float) i12);
            }
            q0Var.f73487l.setAlpha(1.0f - f11);
            if (this.f69254g == 0 || this.f69256i == 0) {
                this.f69254g = q0Var.f73486k.getHeight();
                this.f69255h = q0Var.f73496u.getHeight();
                this.f69256i = q0Var.f73478c.getHeight();
            }
            int i13 = this.f69256i;
            if (i13 != 0) {
                int f12 = this.f69254g + this.f69255h + RangesKt.f(i13 - Math.abs(i11), 0);
                View findViewById = q0Var.getRoot().findViewById(R$id.v_top_bg_color);
                ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
                Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                if (bVar.height != f12) {
                    bVar.height = f12 + 300;
                    findViewById.setLayoutParams(bVar);
                }
                ViewGroup.LayoutParams layoutParams2 = q0Var.f73487l.getLayoutParams();
                Intrinsics.f(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
                if (bVar2.height != f12) {
                    bVar2.height = f12;
                    q0Var.f73487l.setLayoutParams(bVar2);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void z1() {
        q0 q0Var = (q0) getMViewBinding();
        if (q0Var != null) {
            q0Var.getRoot().post(new UserProfileFragment$updateTopMaskHeight$tryUpdate$1(q0Var, this));
        }
    }

    /* renamed from: a1 */
    public q0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        q0 c11 = q0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        RoomJoinAnimationView roomJoinAnimationView;
        RoomJoinAnimationView roomJoinAnimationView2;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        q0 q0Var = (q0) getMViewBinding();
        if (!(q0Var == null || (appCompatImageView2 = q0Var.f73482g) == null)) {
            appCompatImageView2.setOnClickListener(new a(this));
        }
        q0 q0Var2 = (q0) getMViewBinding();
        if (!(q0Var2 == null || (appCompatImageView = q0Var2.f73485j) == null)) {
            appCompatImageView.setOnClickListener(new g());
        }
        q0 q0Var3 = (q0) getMViewBinding();
        if (!(q0Var3 == null || (roomJoinAnimationView2 = q0Var3.f73494s) == null)) {
            roomJoinAnimationView2.setOnClickListener(new h(this));
        }
        q0 q0Var4 = (q0) getMViewBinding();
        if (q0Var4 != null && (roomJoinAnimationView = q0Var4.f73495t) != null) {
            roomJoinAnimationView.setOnClickListener(new i(this));
        }
    }

    public void initViewData() {
        AppCompatImageView appCompatImageView;
        OnBackPressedDispatcher onBackPressedDispatcher;
        AppCompatImageView appCompatImageView2;
        AppBarLayout appBarLayout;
        View view;
        ExpandView expandView;
        q0 q0Var = (q0) getMViewBinding();
        if (!(q0Var == null || (expandView = q0Var.f73479d) == null)) {
            expandView.setExpandListener(new g(this));
        }
        q0 q0Var2 = (q0) getMViewBinding();
        if (!(q0Var2 == null || (view = q0Var2.f73486k) == null)) {
            jg.c.e(view);
        }
        q0 q0Var3 = (q0) getMViewBinding();
        if (!(q0Var3 == null || (appBarLayout = q0Var3.f73477b) == null)) {
            appBarLayout.addOnOffsetChangedListener((AppBarLayout.g) new b(this));
        }
        q0 q0Var4 = (q0) getMViewBinding();
        if (!(q0Var4 == null || (appCompatImageView2 = q0Var4.f73482g) == null)) {
            appCompatImageView2.setOnClickListener(new c(this));
        }
        FragmentActivity activity = getActivity();
        if (!(activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null)) {
            androidx.lifecycle.u viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.g(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            onBackPressedDispatcher.i(viewLifecycleOwner, new h(this));
        }
        z1();
        q0 q0Var5 = (q0) getMViewBinding();
        if (q0Var5 != null && (appCompatImageView = q0Var5.f73483h) != null) {
            appCompatImageView.setOnClickListener(new d(this));
        }
    }

    public void initViewModel() {
        String str;
        String str2;
        HashMap g11;
        HashMap g12;
        String str3;
        UserInfo i11;
        HashMap g13;
        HashMap g14;
        hj.b logViewConfig;
        HashMap g15;
        UserInfo i12;
        Bundle arguments = getArguments();
        Class<ILoginApi> cls = ILoginApi.class;
        String str4 = null;
        if (arguments == null || (str = arguments.getString("userId")) == null) {
            ILoginApi iLoginApi = (ILoginApi) TheRouter.d(cls, new Object[0]);
            if (iLoginApi == null || (i12 = iLoginApi.i()) == null) {
                str = null;
            } else {
                str = i12.getUserId();
            }
        }
        this.f69250c = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("fromOptId");
        } else {
            str2 = null;
        }
        this.f69251d = str2;
        if (!(str2 == null || (logViewConfig = getLogViewConfig()) == null || (g15 = logViewConfig.g()) == null)) {
            String str5 = (String) g15.put("from_opt_id", str2);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (!(logViewConfig2 == null || (g14 = logViewConfig2.g()) == null)) {
            String str6 = (String) g14.put(WebConstants.PAGE_FROM, i.f61672a.i());
        }
        hj.b logViewConfig3 = getLogViewConfig();
        if (!(logViewConfig3 == null || (g13 = logViewConfig3.g()) == null)) {
            String str7 = (String) g13.put("uploader_id", this.f69250c);
        }
        hj.b logViewConfig4 = getLogViewConfig();
        if (!(logViewConfig4 == null || (g12 = logViewConfig4.g()) == null)) {
            String str8 = this.f69250c;
            ILoginApi iLoginApi2 = (ILoginApi) TheRouter.d(cls, new Object[0]);
            if (!(iLoginApi2 == null || (i11 = iLoginApi2.i()) == null)) {
                str4 = i11.getUserId();
            }
            if (Intrinsics.c(str8, str4)) {
                str3 = "me";
            } else {
                str3 = "others";
            }
            String str9 = (String) g12.put("uploader_type", str3);
        }
        if (!this.f69259l.isEmpty()) {
            String string = getString(((Number) this.f69259l.get(0)).intValue());
            Intrinsics.g(string, "getString(...)");
            hj.b logViewConfig5 = getLogViewConfig();
            if (!(logViewConfig5 == null || (g11 = logViewConfig5.g()) == null)) {
                String str10 = (String) g11.put("page_tab_name", string);
            }
        }
        p1();
        X0().p(this.f69250c);
        j1();
    }

    public hj.b newLogViewConfig() {
        return new hj.b("Userpage", false, 2, (DefaultConstructorMarker) null);
    }

    public void retryLoadData() {
        UserProfileViewModel X0 = X0();
        String str = this.f69250c;
        if (str == null) {
            str = "";
        }
        X0.p(str);
    }

    public final void t1(PublishResult publishResult) {
        Integer num;
        q0 q0Var;
        AppCompatImageView appCompatImageView;
        this.f69271x = publishResult;
        if (publishResult != null) {
            num = Integer.valueOf(publishResult.getState());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 0 && (q0Var = (q0) getMViewBinding()) != null && (appCompatImageView = q0Var.f73483h) != null) {
            appCompatImageView.postDelayed(new f(this), 1500);
        }
    }

    /* access modifiers changed from: private */
    public static final void d1(View view) {
    }
}
