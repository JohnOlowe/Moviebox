/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.dev;

import android.view.View;
import androidx.lifecycle.b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baseui.fragment.BaseListFragment;
import com.transsion.usercenter.setting.dev.DevFragment$a;
import com.transsion.usercenter.setting.dev.a;
import com.transsion.usercenter.setting.dev.b;
import com.transsion.usercenter.setting.dev.c;
import com.transsion.usercenter.setting.dev.d;
import com.transsion.usercenter.setting.dev.f;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

public final class DevFragment
extends BaseListFragment {
    private int b;
    private int c = 10;
    private final String d;
    private boolean e;
    private final Lazy f;

    public DevFragment() {
        this.d = "ID:001";
        Object object = new a();
        this.f = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ f O0() {
        return DevFragment.U0();
    }

    public static /* synthetic */ void P0(DevFragment devFragment) {
        DevFragment.T0(devFragment);
    }

    public static /* synthetic */ Unit Q0(DevFragment devFragment, List list2) {
        return DevFragment.S0(devFragment, list2);
    }

    private final f R0() {
        return (f)this.f.getValue();
    }

    private static final Unit S0(DevFragment devFragment, List collection) {
        BaseQuickAdapter baseQuickAdapter = null;
        devFragment.changeLoadingState(false);
        int n8 = devFragment.e;
        int n9 = 1;
        if (n8 != 0) {
            BaseListFragment.K0(devFragment, null, n9, null);
            devFragment.I0(false);
            return Unit.a;
        }
        devFragment.b = n8 = devFragment.b + n9;
        n8 = devFragment.A0() ? 1 : 0;
        if (n8 != 0) {
            if (collection == null) {
                BaseListFragment.K0(devFragment, null, n9, null);
            } else {
                BaseQuickAdapter baseQuickAdapter2 = devFragment.p0();
                if (baseQuickAdapter2 != null) {
                    collection = collection;
                    baseQuickAdapter2.n1(collection);
                }
            }
            devFragment.I0(false);
            return Unit.a;
        }
        if (collection == null) {
            devFragment.E0();
        } else {
            Object object = devFragment.p0();
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                n8 = object.size();
            } else {
                n8 = 0;
                object = null;
            }
            int n10 = 20;
            if (n8 > n10) {
                devFragment.E0();
                return Unit.a;
            }
            object = devFragment.p0();
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                n8 = object.size();
            } else {
                n8 = 0;
                object = null;
            }
            n10 = 30;
            if (n8 > n10) {
                BaseListFragment.D0(devFragment, false, n9, null);
            } else {
                baseQuickAdapter = devFragment.p0();
                if (baseQuickAdapter != null) {
                    collection = collection;
                    baseQuickAdapter.q(collection);
                }
                devFragment.B0();
            }
        }
        return Unit.a;
    }

    private static final void T0(DevFragment object) {
        f f9 = ((DevFragment)object).R0();
        int n8 = ((DevFragment)object).b;
        int n9 = ((DevFragment)object).c;
        object = ((DevFragment)object).d;
        f9.e(n8, n9, (String)object);
    }

    private static final f U0() {
        f f9 = new f();
        return f9;
    }

    public void G0() {
        this.b = 0;
        this.lazyLoadData();
    }

    public String getPageStateLayoutTitle() {
        return "\u65e0\u7f51\u7edc\u3001\u65e0\u6570\u636e\u7684\u65f6\u5019\u5c55\u793a\u7684\u6807\u9898";
    }

    public void initViewModel() {
        b0 b02 = this.R0().d();
        c c9 = new c(this);
        DevFragment$a devFragment$a = new DevFragment$a(c9);
        b02.j(this, devFragment$a);
    }

    public boolean isShowPageStateLayoutTitle() {
        return true;
    }

    public void lazyLoadData() {
        int n8 = 1;
        BaseListFragment.M0(this, null, n8, null);
        Object object = (bk.b)this.getMViewBinding();
        if (object != null && (object = ((bk.b)object).b()) != null) {
            b b9 = new b(this);
            long l8 = 3000L;
            ((View)object).postDelayed(b9, l8);
        }
    }

    public void loadMore() {
        this.lazyLoadData();
    }

    public BaseQuickAdapter m0() {
        d d9 = new d();
        return d9;
    }

    public void retryLoadData() {
        uh.b.a.e("\u8054\u7f51\u91cd\u8bd5");
        this.lazyLoadData();
    }

    public String s0() {
        return "\u6211\u662f\u6807\u9898";
    }
}

