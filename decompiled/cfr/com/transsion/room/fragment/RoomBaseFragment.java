/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import aq.h;
import com.therouter.TheRouter;
import com.transsion.baseui.fragment.LazyFragment;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsion.moviedetailapi.bean.RoomTabItem;
import com.transsion.postdetailapi.IPostDetailApi;
import com.transsion.room.fragment.RoomBaseFragment$a;
import com.transsion.room.fragment.RoomBaseFragment$b;
import com.transsion.room.fragment.RoomBaseFragment$c;
import com.transsion.room.fragment.RoomBaseFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.room.fragment.RoomBaseFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.room.fragment.d;
import com.transsion.room.view.RoomHomeTabTitleView;
import com.transsion.room.viewmodel.RoomDetailViewModel;
import ik.a;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import net.lucode.hackware.magicindicator.MagicIndicator;

public abstract class RoomBaseFragment
extends LazyFragment {
    private final Lazy a;
    private ORCommonNavigator b;
    private RoomBaseFragment$a c;
    private FragmentStateAdapter d;
    private int e;
    private final Lazy f;

    public RoomBaseFragment() {
        Object object = Reflection.b(RoomDetailViewModel.class);
        RoomBaseFragment$special$$inlined$activityViewModels$default$1 roomBaseFragment$special$$inlined$activityViewModels$default$1 = new RoomBaseFragment$special$$inlined$activityViewModels$default$1(this);
        RoomBaseFragment$special$$inlined$activityViewModels$default$2 roomBaseFragment$special$$inlined$activityViewModels$default$2 = new RoomBaseFragment$special$$inlined$activityViewModels$default$2(this);
        this.a = object = FragmentViewModelLazyKt.a(this, (KClass)object, roomBaseFragment$special$$inlined$activityViewModels$default$1, roomBaseFragment$special$$inlined$activityViewModels$default$2);
        object = new d();
        this.f = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ IPostDetailApi k0() {
        return RoomBaseFragment.t0();
    }

    private final void l0() {
        int n8;
        Object object = this.z0();
        if (object != null) {
            RoomBaseFragment$b roomBaseFragment$b = new RoomBaseFragment$b(this);
            ((ViewPager2)object).registerOnPageChangeCallback(roomBaseFragment$b);
        }
        if ((n8 = ((h)(object = h.a)).f()) != 0) {
            this.e = n8 = this.o0();
            ((h)object).q(false);
        }
        if ((object = this.z0()) != null) {
            n8 = this.e;
            ((ViewPager2)object).setCurrentItem(n8, false);
        }
    }

    private static final IPostDetailApi t0() {
        Object[] objectArray = new Object[]{};
        return (IPostDetailApi)TheRouter.d(IPostDetailApi.class, objectArray);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        this.initViewPager();
        this.s0();
    }

    public void initViewModel() {
    }

    public void initViewPager() {
        Object object = new RoomBaseFragment$c(this);
        this.d = object;
        object = this.z0();
        if (object != null) {
            FragmentStateAdapter fragmentStateAdapter = this.d;
            ((ViewPager2)object).setAdapter(fragmentStateAdapter);
        }
        this.l0();
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public void lazyLoadData() {
    }

    public abstract Fragment m0(int var1);

    public final int n0() {
        int n8;
        int n9;
        Object object;
        block4: {
            boolean bl;
            object = this.y0().iterator();
            n9 = 0;
            n8 = 0;
            while (bl = object.hasNext()) {
                String string2;
                Object object2 = object.next();
                boolean bl2 = object2 instanceof RoomTabItem;
                if (!bl2 || !(bl = Intrinsics.c(object2 = ((RoomTabItem)object2).getTabId(), string2 = "explore"))) {
                    ++n8;
                    continue;
                }
                break block4;
            }
            n8 = -1;
        }
        object = n8;
        n8 = ((Number)object).intValue();
        if (n8 < 0) {
            object = null;
        }
        if (object != null) {
            n9 = (Integer)object;
        }
        return n9;
    }

    public final int o0() {
        boolean bl;
        Iterator iterator = ((Iterable)this.y0()).iterator();
        while (bl = iterator.hasNext()) {
            String string2;
            Object t8 = iterator.next();
            boolean bl2 = t8 instanceof RoomTabItem;
            if (!bl2) continue;
            Object object = t8;
            object = ((RoomTabItem)t8).getTabId();
            bl2 = Intrinsics.c(object, string2 = "images");
            if (!bl2) continue;
            return this.y0().indexOf(t8);
        }
        return 0;
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                this.logPause();
            } else {
                this.logResume();
            }
        }
    }

    protected final RoomDetailViewModel p0() {
        return (RoomDetailViewModel)this.a.getValue();
    }

    protected final IPostDetailApi q0() {
        return (IPostDetailApi)this.f.getValue();
    }

    protected final int r0() {
        return this.e;
    }

    public void s0() {
        Object object = this.requireContext();
        FrameLayout frameLayout = new ORCommonNavigator((Context)object);
        int n8 = 1;
        ((ORCommonNavigator)frameLayout).setFollowTouch(n8 != 0);
        ViewPager2 viewPager2 = this.z0();
        List list2 = this.y0();
        this.c = object = new RoomBaseFragment$a(this, viewPager2, list2);
        ((ORCommonNavigator)frameLayout).setAdapter((a)object);
        this.b = frameLayout;
        frameLayout = this.u0();
        if (frameLayout != null) {
            object = this.b;
            ((MagicIndicator)frameLayout).setNavigator((h00.a)object);
        }
        if ((frameLayout = this.u0()) != null) {
            n8 = this.e;
            ((MagicIndicator)frameLayout).onPageSelected(n8);
        }
    }

    public abstract MagicIndicator u0();

    public abstract void v0(int var1);

    protected final void w0(int n8) {
        this.e = n8;
    }

    public abstract void x0(RoomHomeTabTitleView var1, int var2, List var3);

    public abstract List y0();

    public abstract ViewPager2 z0();
}

