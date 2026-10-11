/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.c;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.fragment.DownloadTabBaseFragment$a;
import com.transsnet.downloader.fragment.DownloadTabBaseFragment$b;
import com.transsnet.downloader.fragment.DownloadTabBaseFragment$c;
import com.transsnet.downloader.fragment.DownloadTabBaseFragment$d;
import com.transsnet.downloader.fragment.DownloadTabBaseFragment$special$$inlined$activityViewModels$default$2;
import com.transsnet.downloader.fragment.FileManagerFragment;
import com.transsnet.downloader.fragment.a5;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel;
import com.transsnet.downloader.widget.FileManagerTabTitleView;
import ik.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;

public abstract class DownloadTabBaseFragment
extends BaseFragment {
    private final String a;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private final List e;
    private FragmentStateAdapter f;
    private ORCommonNavigator g;
    private DownloadTabBaseFragment$a h;
    private int i;
    private FileManagerTabTitleView j;

    public DownloadTabBaseFragment() {
        ArrayList arrayList = this.getClass().getSimpleName();
        Serializable serializable = new StringBuilder();
        serializable.append("DownloadTab_");
        serializable.append((String)((Object)arrayList));
        arrayList = serializable.toString();
        this.a = arrayList;
        arrayList = Reflection.b(HistoricalPlayRecordViewModel.class);
        super(this);
        Lambda lambda = new DownloadTabBaseFragment$special$$inlined$activityViewModels$default$2(this);
        arrayList = FragmentViewModelLazyKt.a(this, (KClass)((Object)arrayList), (Function0)((Object)serializable), lambda);
        this.b = arrayList;
        arrayList = Reflection.b(DownloadViewModel.class);
        super(this);
        super(this);
        arrayList = FragmentViewModelLazyKt.a(this, (KClass)((Object)arrayList), (Function0)((Object)serializable), lambda);
        this.c = arrayList;
        arrayList = new ArrayList(this);
        arrayList = LazyKt.b((Function0)((Object)arrayList));
        this.d = arrayList;
        this.e = arrayList = new ArrayList();
    }

    public static /* synthetic */ Unit a0(DownloadTabBaseFragment downloadTabBaseFragment, Boolean bl) {
        return DownloadTabBaseFragment.p0(downloadTabBaseFragment, bl);
    }

    public static /* synthetic */ List b0(DownloadTabBaseFragment downloadTabBaseFragment) {
        return DownloadTabBaseFragment.e0(downloadTabBaseFragment);
    }

    private final void c0() {
        ViewPager2 viewPager2 = this.z0();
        if (viewPager2 != null) {
            DownloadTabBaseFragment$b downloadTabBaseFragment$b = new DownloadTabBaseFragment$b(this);
            viewPager2.registerOnPageChangeCallback(downloadTabBaseFragment$b);
        }
        if ((viewPager2 = this.z0()) != null) {
            int n8 = this.i;
            viewPager2.setCurrentItem(n8, false);
        }
    }

    private static final List e0(DownloadTabBaseFragment object) {
        String string2 = com.blankj.utilcode.util.c.c();
        Object object2 = ((Fragment)object).requireContext();
        int n8 = R$string.downloading_Local_files;
        object2 = ((Context)object2).getString(n8);
        object = ((Fragment)object).requireContext();
        n8 = R$string.download_transfer_tab_received;
        object = ((Context)object).getString(n8);
        return CollectionsKt.q(string2, object2, object);
    }

    private final void initViewModel() {
        boolean bl = this instanceof FileManagerFragment;
        if (bl) {
            Object object = this;
            object = ((FileManagerFragment)this).j0().d0();
            a5 a52 = new a5(this);
            DownloadTabBaseFragment$d downloadTabBaseFragment$d = new DownloadTabBaseFragment$d(a52);
            ((LiveData)object).j(this, downloadTabBaseFragment$d);
        }
    }

    private final void n0(List object) {
        Object object2 = this.requireContext();
        ORCommonNavigator oRCommonNavigator = new ORCommonNavigator((Context)object2);
        boolean bl = true;
        oRCommonNavigator.setFollowTouch(bl);
        Object object3 = lg.a.a;
        String string2 = this.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("init tabList\uff1a");
        ((StringBuilder)object2).append(object);
        String string3 = ((StringBuilder)object2).toString();
        int n8 = 4;
        a$a.f((a$a)object3, string2, string3, false, n8, null);
        object3 = this.z0();
        this.h = object2 = new DownloadTabBaseFragment$a(this, (ViewPager2)object3, (List)object);
        oRCommonNavigator.setAdapter((a)object2);
        this.g = oRCommonNavigator;
        object = this.r0();
        if (object != null) {
            oRCommonNavigator = this.g;
            ((MagicIndicator)object).setNavigator(oRCommonNavigator);
        }
    }

    private static final Unit p0(DownloadTabBaseFragment object, Boolean bl) {
        boolean bl2 = bl;
        if (bl2 && (object = ((FileManagerFragment)object).l0()) != null) {
            bl2 = true;
            ((FileManagerTabTitleView)object).setDotVisibility(bl2);
        }
        return Unit.a;
    }

    private final void q0(List object) {
        FragmentStateAdapter fragmentStateAdapter = new DownloadTabBaseFragment$c(this, (List)object);
        this.f = fragmentStateAdapter;
        object = this.z0();
        if (object != null) {
            fragmentStateAdapter = this.f;
            ((ViewPager2)object).setAdapter(fragmentStateAdapter);
        }
        this.c0();
    }

    public abstract Fragment d0(int var1);

    public abstract List f0();

    protected final ORCommonNavigator g0() {
        return this.g;
    }

    protected final String getTAG() {
        return this.a;
    }

    protected final DownloadTabBaseFragment$a h0() {
        return this.h;
    }

    protected final List i0() {
        return (List)this.d.getValue();
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.initData(view, bundle);
        this.initViewModel();
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        this.o0();
    }

    protected final DownloadViewModel j0() {
        return (DownloadViewModel)this.c.getValue();
    }

    protected final HistoricalPlayRecordViewModel k0() {
        return (HistoricalPlayRecordViewModel)this.b.getValue();
    }

    protected final FileManagerTabTitleView l0() {
        return this.j;
    }

    protected final int m0() {
        return this.i;
    }

    /*
     * Unable to fully structure code
     */
    public void o0() {
        var1_1 = this.f0();
        if (var1_1 == null) ** GOTO lbl-1000
        var1_1 = var1_1;
        var2_2 = var1_1.isEmpty();
        var3_3 = true;
        if ((var2_2 ^= var3_3) == var3_3) {
            var1_1 = this.f0();
            Intrinsics.e(var1_1);
        } else lbl-1000:
        // 2 sources

        {
            var1_1 = this.i0();
            this.u0((List)var1_1);
            var1_1 = this.i0();
        }
        this.q0((List)var1_1);
        this.n0((List)var1_1);
    }

    public abstract MagicIndicator r0();

    public abstract void s0(int var1);

    public abstract void t0(int var1);

    public abstract void u0(List var1);

    protected final void v0(ORCommonNavigator oRCommonNavigator) {
        this.g = oRCommonNavigator;
    }

    protected final void w0(DownloadTabBaseFragment$a downloadTabBaseFragment$a) {
        this.h = downloadTabBaseFragment$a;
    }

    protected final void x0(FileManagerTabTitleView fileManagerTabTitleView) {
        this.j = fileManagerTabTitleView;
    }

    protected final void y0(int n8) {
        this.i = n8;
    }

    public abstract ViewPager2 z0();
}

