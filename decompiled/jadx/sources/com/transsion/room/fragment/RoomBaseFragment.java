package com.transsion.room.fragment;

import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import aq.h;
import com.blankj.utilcode.util.i;
import com.therouter.TheRouter;
import com.transsion.baseui.fragment.EmptyFragment;
import com.transsion.baseui.fragment.LazyFragment;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsion.moviedetailapi.bean.RoomTabItem;
import com.transsion.postdetailapi.IPostDetailApi;
import com.transsion.room.view.RoomHomeTabTitleView;
import com.transsion.room.viewmodel.RoomDetailViewModel;
import g4.a;
import j00.d;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u0004\b\u0001\u0010\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004:\u00012B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0006J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0006J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0006J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0006J\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH&¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00010\"H&¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010%\u001a\u00020\u0017H&¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0017H&¢\u0006\u0004\b)\u0010*J-\u0010/\u001a\u00020\u00072\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u00172\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00010\"H&¢\u0006\u0004\b/\u00100R\u001b\u00106\u001a\u0002018DX\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R(\u0010>\u001a\u0014\u0018\u00010;R\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\"\u0010G\u001a\u00020\u00178\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010\u0019\"\u0004\bF\u0010*R\u001d\u0010L\u001a\u0004\u0018\u00010H8DX\u0002¢\u0006\f\n\u0004\bI\u00103\u001a\u0004\bJ\u0010K¨\u0006M"}, d2 = {"Lcom/transsion/room/fragment/RoomBaseFragment;", "Lg4/a;", "T", "TabItem", "Lcom/transsion/baseui/fragment/LazyFragment;", "<init>", "()V", "", "l0", "lazyLoadData", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "", "isAudioShowNoNetworkLayout", "()Z", "isShowPageStateLayoutTitle", "initViewData", "initViewModel", "hidden", "onHiddenChanged", "(Z)V", "initViewPager", "", "o0", "()I", "n0", "s0", "Landroidx/viewpager2/widget/ViewPager2;", "z0", "()Landroidx/viewpager2/widget/ViewPager2;", "Lnet/lucode/hackware/magicindicator/MagicIndicator;", "u0", "()Lnet/lucode/hackware/magicindicator/MagicIndicator;", "", "y0", "()Ljava/util/List;", "position", "Landroidx/fragment/app/Fragment;", "m0", "(I)Landroidx/fragment/app/Fragment;", "v0", "(I)V", "Lcom/transsion/room/view/RoomHomeTabTitleView;", "tabView", "index", "tabList", "x0", "(Lcom/transsion/room/view/RoomHomeTabTitleView;ILjava/util/List;)V", "Lcom/transsion/room/viewmodel/RoomDetailViewModel;", "a", "Lkotlin/Lazy;", "p0", "()Lcom/transsion/room/viewmodel/RoomDetailViewModel;", "mDetailViewModel", "Lcom/transsion/baseui/widget/magicindicator/ORCommonNavigator;", "b", "Lcom/transsion/baseui/widget/magicindicator/ORCommonNavigator;", "mCommonNavigator", "Lcom/transsion/room/fragment/RoomBaseFragment$a;", "c", "Lcom/transsion/room/fragment/RoomBaseFragment$a;", "mCommonNavigatorAdapter", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "d", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "mFragmentStateAdapter", "e", "I", "r0", "w0", "mSelectTabIndex", "Lcom/transsion/postdetailapi/IPostDetailApi;", "f", "q0", "()Lcom/transsion/postdetailapi/IPostDetailApi;", "mPostDetailApi", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class RoomBaseFragment<T extends g4.a, TabItem> extends LazyFragment<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f60246a = FragmentViewModelLazyKt.a(this, Reflection.b(RoomDetailViewModel.class), new RoomBaseFragment$special$$inlined$activityViewModels$default$1(this), new RoomBaseFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: b  reason: collision with root package name */
    private ORCommonNavigator f60247b;

    /* renamed from: c  reason: collision with root package name */
    private a f60248c;

    /* renamed from: d  reason: collision with root package name */
    private FragmentStateAdapter f60249d;

    /* renamed from: e  reason: collision with root package name */
    private int f60250e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f60251f = LazyKt.b(new d());

    /* compiled from: source */
    public final class a extends ik.a {

        /* renamed from: b  reason: collision with root package name */
        private final ViewPager2 f60252b;

        /* renamed from: c  reason: collision with root package name */
        private final List f60253c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ RoomBaseFragment f60254d;

        public a(RoomBaseFragment roomBaseFragment, ViewPager2 viewPager2, List list) {
            Intrinsics.h(list, "tabList");
            this.f60254d = roomBaseFragment;
            this.f60252b = viewPager2;
            this.f60253c = list;
        }

        private final LinearLayout.LayoutParams j() {
            return new LinearLayout.LayoutParams(-2, -1);
        }

        /* access modifiers changed from: private */
        public static final void k(a aVar, int i11, View view) {
            ViewPager2 viewPager2 = aVar.f60252b;
            if (viewPager2 != null) {
                viewPager2.setCurrentItem(i11, true);
            }
        }

        public int a() {
            return this.f60253c.size();
        }

        public j00.c b(Context context) {
            Intrinsics.h(context, "context");
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setMode(2);
            linePagerIndicator.setLineHeight((float) i.e(2.0f));
            linePagerIndicator.setLineWidth((float) i.e(57.0f));
            linePagerIndicator.setStartInterpolator(new AccelerateInterpolator());
            linePagerIndicator.setEndInterpolator(new DecelerateInterpolator(2.0f));
            linePagerIndicator.setColors(-1, -1, -1);
            return linePagerIndicator;
        }

        public d c(Context context, int i11) {
            Intrinsics.h(context, "context");
            RoomHomeTabTitleView roomHomeTabTitleView = new RoomHomeTabTitleView(context);
            this.f60254d.x0(roomHomeTabTitleView, i11, this.f60253c);
            roomHomeTabTitleView.setOnClickListener(new e(this, i11));
            return roomHomeTabTitleView;
        }

        public LinearLayout.LayoutParams h(Context context, int i11) {
            Intrinsics.h(context, "context");
            return j();
        }
    }

    /* compiled from: source */
    public static final class b extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomBaseFragment f60255a;

        b(RoomBaseFragment roomBaseFragment) {
            this.f60255a = roomBaseFragment;
        }

        public void onPageScrollStateChanged(int i11) {
            super.onPageScrollStateChanged(i11);
            MagicIndicator u02 = this.f60255a.u0();
            if (u02 != null) {
                u02.onPageScrollStateChanged(i11);
            }
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            super.onPageScrolled(i11, f11, i12);
            MagicIndicator u02 = this.f60255a.u0();
            if (u02 != null) {
                u02.onPageScrolled(i11, f11, i12);
            }
        }

        public void onPageSelected(int i11) {
            super.onPageSelected(i11);
            MagicIndicator u02 = this.f60255a.u0();
            if (u02 != null) {
                u02.onPageSelected(i11);
            }
            this.f60255a.v0(i11);
            this.f60255a.w0(i11);
        }
    }

    /* compiled from: source */
    public static final class c extends FragmentStateAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomBaseFragment f60256a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(RoomBaseFragment roomBaseFragment) {
            super((Fragment) roomBaseFragment);
            this.f60256a = roomBaseFragment;
        }

        public Fragment createFragment(int i11) {
            Fragment m02 = this.f60256a.m0(i11);
            if (m02 == null) {
                return new EmptyFragment();
            }
            return m02;
        }

        public int getItemCount() {
            return this.f60256a.y0().size();
        }
    }

    private final void l0() {
        ViewPager2 z02 = z0();
        if (z02 != null) {
            z02.registerOnPageChangeCallback(new b(this));
        }
        h hVar = h.f50200a;
        if (hVar.f()) {
            this.f60250e = o0();
            hVar.q(false);
        }
        ViewPager2 z03 = z0();
        if (z03 != null) {
            z03.setCurrentItem(this.f60250e, false);
        }
    }

    /* access modifiers changed from: private */
    public static final IPostDetailApi t0() {
        return (IPostDetailApi) TheRouter.d(IPostDetailApi.class, new Object[0]);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        initViewPager();
        s0();
    }

    public void initViewPager() {
        this.f60249d = new c(this);
        ViewPager2 z02 = z0();
        if (z02 != null) {
            z02.setAdapter(this.f60249d);
        }
        l0();
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public abstract Fragment m0(int i11);

    public final int n0() {
        Iterator it = y0().iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            Object next = it.next();
            if ((next instanceof RoomTabItem) && Intrinsics.c(((RoomTabItem) next).getTabId(), "explore")) {
                break;
            }
            i11++;
        }
        Integer valueOf = Integer.valueOf(i11);
        if (valueOf.intValue() < 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    public final int o0() {
        for (Object next : y0()) {
            if ((next instanceof RoomTabItem) && Intrinsics.c(((RoomTabItem) next).getTabId(), "images")) {
                return y0().indexOf(next);
            }
        }
        return 0;
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (!isResumed()) {
            return;
        }
        if (z10) {
            logPause();
        } else {
            logResume();
        }
    }

    /* access modifiers changed from: protected */
    public final RoomDetailViewModel p0() {
        return (RoomDetailViewModel) this.f60246a.getValue();
    }

    /* access modifiers changed from: protected */
    public final IPostDetailApi q0() {
        return (IPostDetailApi) this.f60251f.getValue();
    }

    /* access modifiers changed from: protected */
    public final int r0() {
        return this.f60250e;
    }

    public void s0() {
        ORCommonNavigator oRCommonNavigator = new ORCommonNavigator(requireContext());
        oRCommonNavigator.setFollowTouch(true);
        a aVar = new a(this, z0(), y0());
        this.f60248c = aVar;
        oRCommonNavigator.setAdapter(aVar);
        this.f60247b = oRCommonNavigator;
        MagicIndicator u02 = u0();
        if (u02 != null) {
            u02.setNavigator(this.f60247b);
        }
        MagicIndicator u03 = u0();
        if (u03 != null) {
            u03.onPageSelected(this.f60250e);
        }
    }

    public abstract MagicIndicator u0();

    public abstract void v0(int i11);

    /* access modifiers changed from: protected */
    public final void w0(int i11) {
        this.f60250e = i11;
    }

    public abstract void x0(RoomHomeTabTitleView roomHomeTabTitleView, int i11, List list);

    public abstract List y0();

    public abstract ViewPager2 z0();

    public void initViewModel() {
    }

    public void lazyLoadData() {
    }
}
