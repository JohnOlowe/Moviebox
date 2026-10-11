/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.c;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.fragment.DownloadTabBaseFragment;
import com.transsnet.downloader.fragment.DownloadTabBaseFragment$a;
import com.transsnet.downloader.ugc.activity.UGCMyDownloadsActivity;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment$a;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedTabFragment$a;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedTabFragment$b;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedTabFragment$c;
import com.transsnet.downloader.ugc.fragment.UGCLocalFileListFragment;
import com.transsnet.downloader.ugc.fragment.UGCTransferReceivedFragment;
import com.transsnet.downloader.ugc.fragment.z;
import ik.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import py.q0;

public final class UGCDownloadedTabFragment
extends DownloadTabBaseFragment {
    public static final UGCDownloadedTabFragment$a n;
    private final List k;
    private String l;
    private String m;

    static {
        UGCDownloadedTabFragment$a uGCDownloadedTabFragment$a;
        n = uGCDownloadedTabFragment$a = new UGCDownloadedTabFragment$a(null);
    }

    public UGCDownloadedTabFragment() {
        ArrayList arrayList;
        this.k = arrayList = new ArrayList();
        this.m = "ugc_home";
    }

    public static /* synthetic */ void A0(UGCDownloadedTabFragment uGCDownloadedTabFragment) {
        UGCDownloadedTabFragment.G0(uGCDownloadedTabFragment);
    }

    public static final /* synthetic */ List B0(UGCDownloadedTabFragment uGCDownloadedTabFragment) {
        return uGCDownloadedTabFragment.k;
    }

    public static final /* synthetic */ void C0(UGCDownloadedTabFragment uGCDownloadedTabFragment, int n8) {
        uGCDownloadedTabFragment.y0(n8);
    }

    private final void F0() {
        Object object = lg.a.a;
        Object object2 = this.getTAG();
        int n8 = this.m0();
        List list2 = this.k;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("updateTabs - selectTabIndex:");
        stringBuilder.append(n8);
        stringBuilder.append(", mainTabList: ");
        stringBuilder.append(list2);
        Object object3 = stringBuilder.toString();
        int n9 = 4;
        list2 = null;
        a$a.f((a$a)object, (String)object2, (String)object3, false, n9, null);
        object = this.k;
        this.u0((List)object);
        object = new UGCDownloadedTabFragment$c(this);
        object2 = this.z0();
        if (object2 != null) {
            ((ViewPager2)object2).setAdapter((RecyclerView$Adapter)object);
            int n10 = this.m0();
            object3 = this.k;
            n8 = object3.size() + -1;
            list2 = null;
            n10 = RangesKt.m(n10, 0, n8);
            n8 = this.m0();
            if (n10 != n8) {
                this.y0(n10);
            }
            object = new UGCDownloadedTabFragment$b(this);
            ((ViewPager2)object2).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object);
            n10 = this.m0();
            ((ViewPager2)object2).setCurrentItem(n10, false);
        }
        if ((object = this.r0()) != null) {
            object2 = new z(this);
            ((View)object).post((Runnable)object2);
        }
        object = this.k;
        this.n0((List)object);
    }

    private static final void G0(UGCDownloadedTabFragment uGCDownloadedTabFragment) {
        MagicIndicator magicIndicator = uGCDownloadedTabFragment.r0();
        if (magicIndicator != null) {
            int n8 = uGCDownloadedTabFragment.m0();
            magicIndicator.onPageSelected(n8);
        }
    }

    private final void n0(List object) {
        Object object2 = this.requireContext();
        ORCommonNavigator oRCommonNavigator = new ORCommonNavigator((Context)object2);
        boolean bl = true;
        oRCommonNavigator.setFollowTouch(bl);
        Object object3 = lg.a.a;
        String string2 = this.getTAG();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("init tabList\uff1a");
        ((StringBuilder)object2).append(object);
        String string3 = ((StringBuilder)object2).toString();
        int n8 = 4;
        a$a.f((a$a)object3, string2, string3, false, n8, null);
        object3 = this.z0();
        object2 = new DownloadTabBaseFragment$a(this, (ViewPager2)object3, (List)object);
        this.w0((DownloadTabBaseFragment$a)object2);
        object = this.h0();
        oRCommonNavigator.setAdapter((a)object);
        this.v0(oRCommonNavigator);
        object = this.r0();
        if (object != null) {
            oRCommonNavigator = this.g0();
            ((MagicIndicator)object).setNavigator(oRCommonNavigator);
        }
    }

    public final String D0() {
        List list2 = this.k;
        int n8 = this.m0();
        return (String)CollectionsKt.l0(list2, n8);
    }

    public q0 E0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = q0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public Fragment d0(int n8) {
        Object object;
        int n9 = 1;
        if (n8 != n9) {
            n9 = 2;
            if (n8 != n9) {
                object = UGCDownloadedAppFragment.o;
                String string2 = this.l;
                object = ((UGCDownloadedAppFragment$a)object).a(string2);
            } else {
                object = UGCTransferReceivedFragment.n.a();
            }
        } else {
            object = UGCLocalFileListFragment.q.a();
        }
        return object;
    }

    public List f0() {
        return (List)this.j0().K().f();
    }

    public void initView(View object, Bundle object2) {
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.initView((View)object, (Bundle)object2);
        object = (q0)this.getMViewBinding();
        if (object != null && (object = ((q0)object).b) != null) {
            object2 = this.m;
            string2 = "ugc_sub";
            int n8 = Intrinsics.c(object2, string2);
            n8 = n8 != 0 ? dk.a.b(12) : dk.a.b(8);
            object = ((View)object).getLayoutParams();
            boolean bl = object instanceof ViewGroup.MarginLayoutParams;
            if ((object = bl ? (ViewGroup.MarginLayoutParams)object : null) != null) {
                ((ViewGroup.MarginLayoutParams)object).topMargin = n8;
            }
        }
    }

    public void lazyLoadData() {
    }

    public void o0() {
        this.k.clear();
        List list2 = this.k;
        Object object = c.c();
        Intrinsics.g(object, "getAppName(...)");
        list2.add(object);
        list2 = this.k;
        object = Utils.a();
        int n8 = R$string.downloading_Local_files;
        object = ((Context)object).getString(n8);
        String string2 = "getString(...)";
        Intrinsics.g(object, string2);
        list2.add(object);
        list2 = this.k;
        object = Utils.a();
        int n9 = R$string.download_transfer_tab_received;
        object = ((Context)object).getString(n9);
        Intrinsics.g(object, string2);
        list2.add(object);
        this.F0();
    }

    public void onCreate(Bundle object) {
        boolean bl;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        if (object != null) {
            String string2 = "arg_sub_tab_title";
            this.l = object = ((BaseBundle)object).getString(string2);
        }
        object = (bl = (object = this.getActivity()) instanceof UGCMyDownloadsActivity) ? "ugc_sub" : "ugc_home";
        this.m = object;
    }

    public MagicIndicator r0() {
        Object object = (q0)this.getMViewBinding();
        object = object != null ? ((q0)object).b : null;
        return object;
    }

    public void s0(int n8) {
    }

    public void t0(int n8) {
        a$a a$a = lg.a.a;
        String string2 = this.getTAG();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("onViewPageSelected: ");
        charSequence.append(n8);
        charSequence = charSequence.toString();
        a$a.f(a$a, string2, (String)charSequence, false, 4, null);
    }

    public void u0(List list2) {
        this.j0().K().q(list2);
    }

    public ViewPager2 z0() {
        Object object = (q0)this.getMViewBinding();
        object = object != null ? ((q0)object).c : null;
        return object;
    }
}

