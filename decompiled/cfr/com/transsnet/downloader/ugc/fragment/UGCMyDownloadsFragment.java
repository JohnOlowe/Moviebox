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
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.blankj.utilcode.util.Utils;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.ugc.fragment.UGCMyDownloadsFragment$a;
import com.transsnet.downloader.ugc.fragment.UGCMyDownloadsFragment$b;
import com.transsnet.downloader.ugc.fragment.UGCMyDownloadsFragment$c;
import com.transsnet.downloader.ugc.fragment.UGCMyDownloadsFragment$d;
import com.transsnet.downloader.ugc.fragment.UGCMyDownloadsFragment$special$$inlined$activityViewModels$default$1;
import com.transsnet.downloader.ugc.fragment.UGCMyDownloadsFragment$special$$inlined$activityViewModels$default$2;
import com.transsnet.downloader.ugc.fragment.n0;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.downloader.viewmodel.LocalFileViewModel;
import com.transsnet.downloader.viewmodel.TransferReceivedViewModel;
import hj.b;
import ik.a;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import py.r0;

public final class UGCMyDownloadsFragment
extends BaseFragment {
    public static final UGCMyDownloadsFragment$a k;
    private final String a;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private ORCommonNavigator e;
    private UGCMyDownloadsFragment$b f;
    private int g;
    private final List h;
    private int i;
    private String j;

    static {
        UGCMyDownloadsFragment$a uGCMyDownloadsFragment$a;
        k = uGCMyDownloadsFragment$a = new UGCMyDownloadsFragment$a(null);
    }

    public UGCMyDownloadsFragment() {
        this.a = "MyDownloadsFragment";
        Object object = Reflection.b(DownloadViewModel.class);
        Object object2 = new UGCMyDownloadsFragment$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda = new UGCMyDownloadsFragment$special$$inlined$activityViewModels$default$2(this);
        this.b = object = FragmentViewModelLazyKt.a(this, (KClass)object, (Function0)object2, lambda);
        object = Reflection.b(TransferReceivedViewModel.class);
        super(this);
        super(this);
        this.c = object = FragmentViewModelLazyKt.a(this, (KClass)object, (Function0)object2, lambda);
        object = Reflection.b(LocalFileViewModel.class);
        super(this);
        super(this);
        this.d = object = FragmentViewModelLazyKt.a(this, (KClass)object, (Function0)object2, lambda);
        object = Utils.a();
        int n8 = R$string.str_downloading_title;
        object = ((Context)object).getString(n8);
        object2 = Utils.a();
        int n9 = R$string.str_downloaded_title;
        object2 = ((Context)object2).getString(n9);
        this.h = object = CollectionsKt.q(object, object2);
    }

    public static /* synthetic */ void a0(r0 r02, UGCMyDownloadsFragment uGCMyDownloadsFragment) {
        UGCMyDownloadsFragment.l0(r02, uGCMyDownloadsFragment);
    }

    public static final /* synthetic */ String b0(UGCMyDownloadsFragment uGCMyDownloadsFragment) {
        return uGCMyDownloadsFragment.j;
    }

    public static final /* synthetic */ String c0(UGCMyDownloadsFragment uGCMyDownloadsFragment) {
        return uGCMyDownloadsFragment.a;
    }

    public static final /* synthetic */ List d0(UGCMyDownloadsFragment uGCMyDownloadsFragment) {
        return uGCMyDownloadsFragment.h;
    }

    public static final /* synthetic */ void e0(UGCMyDownloadsFragment uGCMyDownloadsFragment, int n8) {
        uGCMyDownloadsFragment.g = n8;
    }

    private final void f0() {
        this.g0().H();
        TransferReceivedViewModel transferReceivedViewModel = this.i0();
        int n8 = 1;
        TransferReceivedViewModel.i(transferReceivedViewModel, false, n8, null);
        LocalFileViewModel.k(this.h0(), false, n8, null);
    }

    private final DownloadViewModel g0() {
        return (DownloadViewModel)this.b.getValue();
    }

    private final LocalFileViewModel h0() {
        return (LocalFileViewModel)this.d.getValue();
    }

    private final TransferReceivedViewModel i0() {
        return (TransferReceivedViewModel)this.c.getValue();
    }

    private final void initViewPager() {
        r0 r02 = (r0)this.getMViewBinding();
        if (r02 != null) {
            ViewGroup viewGroup = r02.d;
            Object object = new UGCMyDownloadsFragment$c(this);
            ((ViewPager2)viewGroup).setAdapter((RecyclerView$Adapter)object);
            viewGroup = r02.d;
            object = new UGCMyDownloadsFragment$d(r02, this);
            ((ViewPager2)viewGroup).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object);
            r02.d.setUserInputEnabled(true);
            viewGroup = r02.d;
            int n8 = this.g;
            ((ViewPager2)viewGroup).setCurrentItem(n8, false);
            viewGroup = r02.b;
            object = new n0(r02, this);
            viewGroup.post((Runnable)object);
        }
    }

    private final void k0() {
        Object object = (r0)this.getMViewBinding();
        if (object != null) {
            Object object2 = this.requireContext();
            ORCommonNavigator oRCommonNavigator = new ORCommonNavigator((Context)object2);
            boolean bl = true;
            oRCommonNavigator.setFollowTouch(bl);
            Object object3 = lg.a.a;
            Object object4 = this.a;
            object2 = this.h;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("init tabList: ");
            charSequence.append(object2);
            charSequence = charSequence.toString();
            int n8 = 4;
            a$a.f((a$a)object3, (String)object4, (String)charSequence, false, n8, null);
            object3 = ((r0)object).d;
            object4 = this.h;
            this.f = object2 = new UGCMyDownloadsFragment$b(this, (ViewPager2)object3, (List)object4);
            oRCommonNavigator.setAdapter((a)object2);
            this.e = oRCommonNavigator;
            object = ((r0)object).b;
            ((MagicIndicator)object).setNavigator(oRCommonNavigator);
        }
    }

    private static final void l0(r0 object, UGCMyDownloadsFragment uGCMyDownloadsFragment) {
        object = ((r0)object).b;
        int n8 = uGCMyDownloadsFragment.g;
        ((MagicIndicator)object).onPageSelected(n8);
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        this.f0();
    }

    public void initListener() {
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        int n8 = this.i;
        int n9 = this.h.size() + -1;
        this.g = n8 = RangesKt.m(n8, 0, n9);
        this.initViewPager();
        this.k0();
    }

    public r0 j0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = r0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void lazyLoadData() {
    }

    public b newLogViewConfig() {
        b b9 = new b("/download/ugc_my_download", false, 2, null);
        return b9;
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = this.getArguments();
        if (object != null) {
            int n8;
            this.i = n8 = ((BaseBundle)object).getInt("arg_main_tab_index", 0);
            String string2 = "arg_sub_tab_title";
            this.j = object = ((BaseBundle)object).getString(string2);
        }
    }
}

