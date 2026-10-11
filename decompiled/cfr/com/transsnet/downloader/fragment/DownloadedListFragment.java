/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b0;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.StateView;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.downloader.fragment.DownloadedBaseFragment;
import com.transsnet.downloader.fragment.DownloadedListFragment$a;
import com.transsnet.downloader.fragment.DownloadedListFragment$b;
import com.transsnet.downloader.fragment.k5;
import com.transsnet.downloader.fragment.l5;
import com.transsnet.downloader.fragment.m5;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import my.a;

public final class DownloadedListFragment
extends DownloadedBaseFragment {
    public static final DownloadedListFragment$a k;

    static {
        DownloadedListFragment$a downloadedListFragment$a;
        k = downloadedListFragment$a = new DownloadedListFragment$a(null);
    }

    public static /* synthetic */ Unit i1(DownloadedListFragment downloadedListFragment, List list2) {
        return DownloadedListFragment.p1(downloadedListFragment, list2);
    }

    public static /* synthetic */ Unit j1(DownloadedListFragment downloadedListFragment) {
        return DownloadedListFragment.m1(downloadedListFragment);
    }

    public static /* synthetic */ Unit k1(DownloadedListFragment downloadedListFragment, a a9) {
        return DownloadedListFragment.o1(downloadedListFragment, a9);
    }

    private final void l1() {
        DownloadViewModel.N(this.s0(), false, 1, null);
    }

    private static final Unit m1(DownloadedListFragment object) {
        Navigator navigator = TheRouter.c("/home/movieFilter");
        int n8 = 2;
        navigator = navigator.F("tabId", n8);
        object = ((Fragment)object).requireContext();
        Navigator.x(navigator, (Context)object, null, n8, null);
        return Unit.a;
    }

    private final void n1() {
        m5 m52 = new m5(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = a.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, m52);
    }

    private static final Unit o1(DownloadedListFragment downloadedListFragment, a a9) {
        String string2 = "it";
        Intrinsics.h(a9, string2);
        try {
            downloadedListFragment.l1();
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return Unit.a;
    }

    private static final Unit p1(DownloadedListFragment downloadedListFragment, List list2) {
        downloadedListFragment.D0(list2);
        return Unit.a;
    }

    public View getEmptyView(boolean bl) {
        View view = this.R0();
        if (view == null) {
            Object object = this.requireContext();
            String string2 = "requireContext(...)";
            Intrinsics.g(object, string2);
            view = new StateView((Context)object);
            object = view.getContext();
            int n8 = R$string.download_no_historical_tips;
            String string3 = ((Context)object).getString(n8);
            String string4 = "getString(...)";
            Intrinsics.g(string3, string4);
            int n9 = 6;
            String string5 = "";
            object = view;
            ((StateView)view).showData(4, n9, false, string5, string3);
            object = view.getContext();
            n8 = R$string.download_empty_find_free_source;
            object = ((Context)object).getString(n8);
            Intrinsics.g(object, string4);
            ((StateView)view).setReTryTxt((String)object);
            object = new k5(this);
            ((StateView)view).retry((Function0)object);
            this.f1(view);
        }
        view = this.R0();
        Intrinsics.e(view);
        return view;
    }

    public String getPageName() {
        return DownloadPageType.DOWNLOAD.getPageName();
    }

    public String getPageStateLayoutTitle() {
        int n8;
        Object object = this.getContext();
        if (object == null || (object = ((Context)object).getString(n8 = R$string.download_no_historical_tips)) == null) {
            object = "";
        }
        return object;
    }

    public void initViewData() {
        super.initViewData();
        this.n1();
    }

    public void initViewModel() {
        super.initViewModel();
        b0 b02 = this.s0().O();
        l5 l52 = new l5(this);
        DownloadedListFragment$b downloadedListFragment$b = new DownloadedListFragment$b(l52);
        b02.j(this, downloadedListFragment$b);
    }
}

