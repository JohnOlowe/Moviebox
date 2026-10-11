/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.devicemanagement.fragment;

import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.base.report.athena.BrowseType;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.devicemanagement.fragment.DeviceManagementFragment$a;
import com.transsion.usercenter.devicemanagement.fragment.DeviceManagementFragment$b;
import com.transsion.usercenter.devicemanagement.fragment.DeviceManagementFragment$special$$inlined$viewModels$default$1;
import com.transsion.usercenter.devicemanagement.fragment.DeviceManagementFragment$special$$inlined$viewModels$default$2;
import com.transsion.usercenter.devicemanagement.fragment.DeviceManagementFragment$special$$inlined$viewModels$default$3;
import com.transsion.usercenter.devicemanagement.fragment.a;
import com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel;
import fw.i0;
import fw.y0;
import hj.i;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jw.a$a;
import jw.a$b;
import jw.a$c;
import jw.a$d;
import jw.a$e;
import jw.b;
import jw.c;
import jw.c$a;
import jw.c$b;
import jw.c$c;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

public final class DeviceManagementFragment
extends PageStatusFragment {
    public static final DeviceManagementFragment$a e;
    private final Lazy a;
    private long b;
    private boolean c;
    private final com.transsion.usercenter.devicemanagement.adapter.a d;

    static {
        DeviceManagementFragment$a deviceManagementFragment$a;
        e = deviceManagementFragment$a = new DeviceManagementFragment$a(null);
    }

    public DeviceManagementFragment() {
        Object object = new DeviceManagementFragment$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(DeviceManagementViewModel.class);
        DeviceManagementFragment$special$$inlined$viewModels$default$2 deviceManagementFragment$special$$inlined$viewModels$default$2 = new DeviceManagementFragment$special$$inlined$viewModels$default$2((Function0)object);
        DeviceManagementFragment$special$$inlined$viewModels$default$3 deviceManagementFragment$special$$inlined$viewModels$default$3 = new DeviceManagementFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.a = object = FragmentViewModelLazyKt.a(this, kClass, deviceManagementFragment$special$$inlined$viewModels$default$2, deviceManagementFragment$special$$inlined$viewModels$default$3);
        this.d = object = new com.transsion.usercenter.devicemanagement.adapter.a();
    }

    public static /* synthetic */ Unit j0(DeviceManagementFragment deviceManagementFragment, c c9) {
        return DeviceManagementFragment.n0(deviceManagementFragment, c9);
    }

    private final void k0(boolean bl) {
        Object object;
        long l8 = this.b;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            l8 = SystemClock.elapsedRealtime();
            long l12 = this.b;
            l8 -= l12;
        } else {
            l8 = l9;
        }
        if (bl && (object = this.getLogViewConfig()) != null) {
            boolean bl2 = true;
            ((hj.b)object).k(bl2);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            String string2 = "load_duration";
            String string3 = String.valueOf(l8);
            object = ((HashMap)object).put(string2, string3);
        }
        this.b = l9;
    }

    private final DeviceManagementViewModel m0() {
        return (DeviceManagementViewModel)this.a.getValue();
    }

    private static final Unit n0(DeviceManagementFragment object, c object2) {
        block7: {
            block5: {
                boolean bl;
                boolean bl2;
                Object object3;
                block6: {
                    block4: {
                        object3 = ((DeviceManagementFragment)object).r0();
                        if (object3 == null) {
                            return Unit.a;
                        }
                        object3 = c$b.a;
                        bl2 = Intrinsics.c(object2, object3);
                        if (!bl2) break block4;
                        ((PageStatusFragment)object).showLoadingView();
                        break block5;
                    }
                    object3 = c$a.a;
                    bl2 = Intrinsics.c(object2, object3);
                    bl = true;
                    if (!bl2) break block6;
                    boolean bl3 = false;
                    object2 = null;
                    ((DeviceManagementFragment)object).k0(false);
                    bl2 = false;
                    object3 = null;
                    PageStatusFragment.showErrorView$default((PageStatusFragment)object, false, bl ? 1 : 0, null);
                    break block5;
                }
                bl2 = object2 instanceof c$c;
                if (!bl2) break block7;
                object2 = (c$c)object2;
                object3 = ((c$c)object2).a();
                super.o0((b)object3);
                super.k0(bl);
                object2 = ((c$c)object2).a();
                boolean bl4 = ((b)object2).i();
                super.p0(bl4);
                ((PageStatusFragment)object).showContentView();
            }
            return Unit.a;
        }
        object = new NoWhenBranchMatchedException();
        throw object;
    }

    private final void o0(b object) {
        Object object2 = CollectionsKt.c();
        jw.a a9 = new a$e((b)object);
        object2.add(a9);
        boolean bl = ((b)object).i();
        if (bl) {
            a9 = a$d.a;
            object2.add(a9);
        } else {
            a9 = new a$a((b)object);
            object2.add(a9);
        }
        List list2 = ((b)object).d();
        a9 = new a$c(list2);
        object2.add(a9);
        object = ((b)object).c();
        if (object == null) {
            object = "";
        }
        a9 = new a$b((String)object);
        object2.add(a9);
        object = CollectionsKt.a((List)object2);
        object2 = this.d;
        object = (Collection)object;
        ((BaseQuickAdapter)object2).n1((Collection)object);
    }

    private final void p0(boolean bl) {
        boolean bl2 = this.c;
        if (bl2) {
            return;
        }
        this.c = bl2 = true;
        String string2 = bl ? "pro" : "basic";
        this.q0("link_device", string2);
    }

    private final void q0(String object, String object2) {
        i i8 = i.a;
        object = TuplesKt.a("module_name", object);
        object2 = TuplesKt.a("type", object2);
        Pair[] pairArray = new Pair[]{object, object2};
        object = MapsKt.j(pairArray);
        object2 = BrowseType.FEATURE;
        i8.E("/profile/device_management", (Map)object, (BrowseType)((Object)object2));
    }

    private final FragmentActivity r0() {
        boolean bl;
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity == null || (bl = fragmentActivity.isDestroyed()) || (bl = fragmentActivity.isFinishing())) {
            fragmentActivity = null;
        }
        return fragmentActivity;
    }

    private final void s0() {
        long l8;
        this.b = l8 = SystemClock.elapsedRealtime();
        Object object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            String string2 = "load_duration";
            object = (String)((HashMap)object).remove(string2);
        }
    }

    public View getLoadingView() {
        Object object = this.getLayoutInflater();
        FrameLayout frameLayout = this.getFlStateView();
        object = y0.c((LayoutInflater)object, frameLayout, false).b();
        Intrinsics.g(object, "getRoot(...)");
        return object;
    }

    public String getPageStateLayoutTitle() {
        int n8 = R$string.user_center_device_management_title;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return string2;
    }

    public void initListener() {
    }

    public void initViewData() {
        Object object = (i0)this.getMViewBinding();
        if (object != null && (object = ((i0)object).b) != null) {
            Context context = this.requireContext();
            Object object2 = new LinearLayoutManager(context);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            object2 = this.d;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            int n8 = 2;
            ((View)object).setOverScrollMode(n8);
        }
        this.showLoadingView();
    }

    public void initViewModel() {
        LiveData liveData = this.m0().k();
        u u8 = this.getViewLifecycleOwner();
        a a9 = new a(this);
        DeviceManagementFragment$b deviceManagementFragment$b = new DeviceManagementFragment$b(a9);
        liveData.j(u8, deviceManagementFragment$b);
    }

    public i0 l0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = i0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void loadDefaultData() {
        this.retryLoadData();
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("/profile/device_management", false, 2, null);
        return b9;
    }

    public final void refresh() {
        this.retryLoadData();
    }

    public void retryLoadData() {
        this.s0();
        this.showLoadingView();
        this.m0().l();
    }
}

