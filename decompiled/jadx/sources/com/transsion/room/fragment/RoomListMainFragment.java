package com.transsion.room.fragment;

import ak.x;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import bq.s;
import com.blankj.utilcode.util.a0;
import com.gyf.immersionbar.ImmersionBar;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsion.room.R$string;
import com.transsion.room.view.RoomListMainTabTitleView;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.WrapPagerIndicator;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001d0%8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/transsion/room/fragment/RoomListMainFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lbq/s;", "<init>", "()V", "", "initViewPager", "e0", "Landroid/view/LayoutInflater;", "inflater", "f0", "(Landroid/view/LayoutInflater;)Lbq/s;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "a", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "vpAdapter", "Lcom/transsion/baseui/widget/magicindicator/ORCommonNavigator;", "b", "Lcom/transsion/baseui/widget/magicindicator/ORCommonNavigator;", "commonNavigator", "", "c", "I", "selectTabIndex", "", "d", "Z", "isSelectRoom", "", "e", "[Ljava/lang/Integer;", "tabs", "f", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class RoomListMainFragment extends BaseFragment<s> {

    /* renamed from: f  reason: collision with root package name */
    public static final a f60369f = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private FragmentStateAdapter f60370a;

    /* renamed from: b  reason: collision with root package name */
    private ORCommonNavigator f60371b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f60372c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public boolean f60373d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final Integer[] f60374e = {Integer.valueOf(R$string.Your_rooms), Integer.valueOf(R$string.Room_list)};

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RoomListMainFragment a(boolean z10, int i11) {
            RoomListMainFragment roomListMainFragment = new RoomListMainFragment();
            roomListMainFragment.setArguments(androidx.core.os.d.b(TuplesKt.a("is_select_room", Boolean.valueOf(z10)), TuplesKt.a("index", Integer.valueOf(i11))));
            return roomListMainFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends ik.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ RoomListMainFragment f60375b;

        b(RoomListMainFragment roomListMainFragment) {
            this.f60375b = roomListMainFragment;
        }

        /* access modifiers changed from: private */
        public static final void j(RoomListMainFragment roomListMainFragment, int i11, View view) {
            ViewPager2 viewPager2;
            s sVar = (s) roomListMainFragment.getMViewBinding();
            if (sVar != null && (viewPager2 = sVar.f50600f) != null) {
                viewPager2.setCurrentItem(i11, true);
            }
        }

        public int a() {
            return this.f60375b.f60374e.length;
        }

        public j00.c b(Context context) {
            Intrinsics.h(context, "context");
            WrapPagerIndicator wrapPagerIndicator = new WrapPagerIndicator(context);
            int a11 = a0.a(3.0f);
            wrapPagerIndicator.setRoundRadius(((float) a11) * 2.0f);
            int i11 = -a11;
            wrapPagerIndicator.setVerticalPadding(i11);
            wrapPagerIndicator.setHorizontalPadding(i11);
            wrapPagerIndicator.setFillColor(androidx.core.content.b.getColor(context, R$color.bg_01));
            return wrapPagerIndicator;
        }

        public j00.d c(Context context, int i11) {
            Intrinsics.h(context, "context");
            RoomListMainTabTitleView roomListMainTabTitleView = new RoomListMainTabTitleView(context);
            RoomListMainFragment roomListMainFragment = this.f60375b;
            roomListMainTabTitleView.setTextById(roomListMainFragment.f60374e[i11].intValue());
            roomListMainTabTitleView.setOnClickListener(new x1(roomListMainFragment, i11));
            return roomListMainTabTitleView;
        }
    }

    /* compiled from: source */
    public static final class c extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomListMainFragment f60376a;

        c(RoomListMainFragment roomListMainFragment) {
            this.f60376a = roomListMainFragment;
        }

        public void onPageScrollStateChanged(int i11) {
            MagicIndicator magicIndicator;
            super.onPageScrollStateChanged(i11);
            s sVar = (s) this.f60376a.getMViewBinding();
            if (sVar != null && (magicIndicator = sVar.f50599e) != null) {
                magicIndicator.onPageScrollStateChanged(i11);
            }
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            MagicIndicator magicIndicator;
            super.onPageScrolled(i11, f11, i12);
            s sVar = (s) this.f60376a.getMViewBinding();
            if (sVar != null && (magicIndicator = sVar.f50599e) != null) {
                magicIndicator.onPageScrolled(i11, f11, i12);
            }
        }

        public void onPageSelected(int i11) {
            MagicIndicator magicIndicator;
            super.onPageSelected(i11);
            s sVar = (s) this.f60376a.getMViewBinding();
            if (!(sVar == null || (magicIndicator = sVar.f50599e) == null)) {
                magicIndicator.onPageSelected(i11);
            }
            this.f60376a.f60372c = i11;
        }
    }

    /* compiled from: source */
    public static final class d extends FragmentStateAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomListMainFragment f60377a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(RoomListMainFragment roomListMainFragment) {
            super((Fragment) roomListMainFragment);
            this.f60377a = roomListMainFragment;
        }

        public Fragment createFragment(int i11) {
            if (i11 == 0) {
                return RoomMyListFragment.f60378o.a(this.f60377a.f60373d, (String) null);
            }
            return RoomFilterListFragment.f60305f.a(this.f60377a.f60373d);
        }

        public int getItemCount() {
            return this.f60377a.f60374e.length;
        }
    }

    private final void e0() {
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        MagicIndicator magicIndicator;
        ORCommonNavigator oRCommonNavigator = new ORCommonNavigator(requireContext());
        oRCommonNavigator.setAdapter(new b(this));
        this.f60371b = oRCommonNavigator;
        s sVar = (s) getMViewBinding();
        if (!(sVar == null || (magicIndicator = sVar.f50599e) == null)) {
            magicIndicator.setNavigator(this.f60371b);
        }
        s sVar2 = (s) getMViewBinding();
        if (!(sVar2 == null || (viewPager22 = sVar2.f50600f) == null)) {
            viewPager22.registerOnPageChangeCallback(new c(this));
        }
        s sVar3 = (s) getMViewBinding();
        if (sVar3 != null && (viewPager2 = sVar3.f50600f) != null) {
            viewPager2.setCurrentItem(this.f60372c, false);
        }
    }

    /* access modifiers changed from: private */
    public static final void g0(RoomListMainFragment roomListMainFragment, View view) {
        FragmentActivity activity = roomListMainFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void initViewPager() {
        ViewPager2 viewPager2;
        this.f60370a = new d(this);
        s sVar = (s) getMViewBinding();
        if (!(sVar == null || (viewPager2 = sVar.f50600f) == null)) {
            viewPager2.setAdapter(this.f60370a);
        }
        e0();
    }

    /* renamed from: f0 */
    public s getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        s c11 = s.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(View view, Bundle bundle) {
        AppCompatImageView appCompatImageView;
        ImageView imageView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        s sVar = (s) getMViewBinding();
        if (!(sVar == null || (imageView = sVar.f50598d) == null)) {
            jg.c.e(imageView);
        }
        s sVar2 = (s) getMViewBinding();
        if (!(sVar2 == null || (appCompatImageView = sVar2.f50597c) == null)) {
            appCompatImageView.setOnClickListener(new w1(this));
        }
        initViewPager();
    }

    public void onCreate(Bundle bundle) {
        int i11;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        boolean z10 = false;
        if (arguments != null) {
            i11 = arguments.getInt("index");
        } else {
            i11 = 0;
        }
        this.f60372c = i11;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            z10 = arguments2.getBoolean("is_select_room");
        }
        this.f60373d = z10;
        ImmersionBar.with((Fragment) this).statusBarDarkFont(!x.f50116a.a()).init();
    }

    public void lazyLoadData() {
    }
}
