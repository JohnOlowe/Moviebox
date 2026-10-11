/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.a;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsnet.downloader.dialog.TransferGuideDialog;
import com.transsnet.downloader.dialog.TransferGuideDialog$a;
import com.transsnet.downloader.fragment.DownloadTabBaseFragment;
import com.transsnet.downloader.fragment.DownloadTabBaseFragment$a;
import com.transsnet.downloader.fragment.TransferMainFragment$a;
import com.transsnet.downloader.fragment.TransferMainFragment$b;
import com.transsnet.downloader.fragment.TransferSelectListFragment;
import com.transsnet.downloader.fragment.TransferSelectListFragment$a;
import com.transsnet.downloader.fragment.k7;
import com.transsnet.downloader.fragment.l7;
import com.transsnet.downloader.fragment.m7;
import com.transsnet.downloader.fragment.n7;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.downloader.widget.TransferBottomToolsView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import py.l0;
import vl.b;

public class TransferMainFragment
extends DownloadTabBaseFragment {
    public static final TransferMainFragment$a k;

    static {
        TransferMainFragment$a transferMainFragment$a;
        k = transferMainFragment$a = new TransferMainFragment$a(null);
    }

    public static /* synthetic */ Unit A0(TransferMainFragment transferMainFragment, String string2) {
        return TransferMainFragment.G0(transferMainFragment, string2);
    }

    public static /* synthetic */ void B0() {
        TransferMainFragment.F0();
    }

    public static /* synthetic */ Unit C0(TransferMainFragment transferMainFragment, Boolean bl) {
        return TransferMainFragment.I0(transferMainFragment, bl);
    }

    public static /* synthetic */ Unit D0(TransferMainFragment transferMainFragment, Integer n8) {
        return TransferMainFragment.H0(transferMainFragment, n8);
    }

    private static final void F0() {
        TransferGuideDialog$a transferGuideDialog$a = TransferGuideDialog.f;
        boolean bl = transferGuideDialog$a.a();
        if (!bl) {
            TransferGuideDialog transferGuideDialog = transferGuideDialog$a.b();
            Activity activity = a.b();
            String string2 = "TransferGuideDialog";
            transferGuideDialog.k0(activity, string2);
            transferGuideDialog$a.c();
        }
    }

    private static final Unit G0(TransferMainFragment object, String object2) {
        boolean bl;
        Object object3 = (l0)((BaseFragment)object).getMViewBinding();
        if (object3 != null && (object3 = ((l0)object3).d) != null) {
            Intrinsics.e(object2);
            ((TransferBottomToolsView)object3).changeStatus((String)object2);
        }
        if (bl = Intrinsics.c(object2, object3 = "status_default")) {
            object = ((DownloadTabBaseFragment)object).j0().h0();
            bl = false;
            object2 = 0;
            ((b0)object).q(object2);
        }
        return Unit.a;
    }

    private static final Unit H0(TransferMainFragment object, Integer n8) {
        int n9;
        Object object2 = ((TransferMainFragment)object).z0();
        if (object2 != null && (object2 = ((ViewPager2)object2).getAdapter()) != null) {
            n9 = ((RecyclerView$Adapter)object2).getItemCount();
        } else {
            n9 = 0;
            object2 = null;
        }
        int n10 = n8;
        if (n9 > n10 && (n9 = n8.intValue()) >= 0 && (object = ((TransferMainFragment)object).z0()) != null) {
            Intrinsics.e(n8);
            int n11 = n8;
            ((ViewPager2)object).setCurrentItem(n11);
        }
        return Unit.a;
    }

    private static final Unit I0(TransferMainFragment object, Boolean bl) {
        if ((object = (l0)((BaseFragment)object).getMViewBinding()) != null && (object = ((l0)object).e) != null) {
            Intrinsics.e(bl);
            int n8 = bl.booleanValue();
            if (n8 != 0) {
                n8 = 0;
                bl = null;
            } else {
                n8 = 8;
            }
            ((View)object).setVisibility(n8);
        }
        return Unit.a;
    }

    private final void initViewModel() {
        b0 b02 = this.j0().a0();
        Function1 function1 = new k7(this);
        TransferMainFragment$b transferMainFragment$b = new TransferMainFragment$b(function1);
        b02.j(this, transferMainFragment$b);
        b02 = this.j0().j0();
        function1 = new l7(this);
        transferMainFragment$b = new TransferMainFragment$b(function1);
        b02.j(this, transferMainFragment$b);
        b02 = this.j0().c0();
        function1 = new m7(this);
        transferMainFragment$b = new TransferMainFragment$b(function1);
        b02.j(this, transferMainFragment$b);
    }

    public l0 E0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = l0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public Fragment d0(int n8) {
        TransferSelectListFragment$a transferSelectListFragment$a = TransferSelectListFragment.j;
        Object object = this.h0();
        if (object == null || (object = ((DownloadTabBaseFragment$a)object).k()) == null || (object = (String)object.get(n8)) == null) {
            object = "";
        }
        return transferSelectListFragment$a.a(n8, (String)object);
    }

    public List f0() {
        return (List)this.j0().l0().f();
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.initData(view, bundle);
        this.initViewModel();
    }

    /*
     * Enabled aggressive block sorting
     */
    public void initView(View object, Bundle object2) {
        boolean bl;
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.initView((View)object, (Bundle)object2);
        object = (l0)this.getMViewBinding();
        if (object != null && (object = ((l0)object).d) != null) {
            bl = true;
            ((TransferBottomToolsView)object).setPageStatus(bl);
        }
        if ((object = (l0)this.getMViewBinding()) != null && (object = ((l0)object).d) != null) {
            ((TransferBottomToolsView)object).setParentFragment(this);
        }
        if ((object = (l0)this.getMViewBinding()) != null && (object = ((l0)object).b()) != null) {
            object2 = new n7();
            ((View)object).post((Runnable)object2);
        }
        if (bl = (object = this.getActivity()) instanceof b) {
            object2 = (l0)this.getMViewBinding();
            if (object2 != null && (object2 = ((l0)object2).d) != null) {
                object2 = ((View)object2).getLayoutParams();
            } else {
                bl = false;
                object2 = null;
            }
            string2 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams";
            Intrinsics.f(object2, string2);
            object2 = (ViewGroup.MarginLayoutParams)object2;
            object = (b)object;
            int n8 = object.i();
            n8 = n8 != 0 ? 80 : 56;
            n8 = dk.a.b(n8);
            ((ViewGroup.MarginLayoutParams)object2).bottomMargin = n8;
            object = (l0)this.getMViewBinding();
            if (object != null && (object = ((l0)object).d) != null) {
                ((View)object).setLayoutParams((ViewGroup.LayoutParams)object2);
            }
        }
    }

    public void lazyLoadData() {
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        Object object = (l0)this.getMViewBinding();
        if (object != null && (object = ((l0)object).d) != null) {
            ((TransferBottomToolsView)object).onPageNotVisible();
        }
    }

    public void onStop() {
        super.onStop();
        Object object = (l0)this.getMViewBinding();
        if (object != null && (object = ((l0)object).d) != null) {
            ((TransferBottomToolsView)object).onPageNotVisible();
        }
    }

    public MagicIndicator r0() {
        Object object = (l0)this.getMViewBinding();
        object = object != null ? ((l0)object).b : null;
        return object;
    }

    public void s0(int n8) {
    }

    public void t0(int n8) {
        Object object = this.j0().k0();
        Integer n9 = n8;
        ((b0)object).q(n9);
        object = this.j0();
        Object object2 = ((DownloadViewModel)object).f0(n8);
        if (object2 != null) {
            object2 = (List)((LiveData)object2).f();
        } else {
            n8 = 0;
            object2 = null;
        }
        object = this.j0().h0();
        object2 = DownloadUtil.a.w((List)object2);
        ((b0)object).q(object2);
    }

    public void u0(List list2) {
        this.j0().l0().q(list2);
    }

    public ViewPager2 z0() {
        Object object = (l0)this.getMViewBinding();
        object = object != null ? ((l0)object).g : null;
        return object;
    }
}

