/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment.ad;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.hisavana.common.bean.TAdNativeInfo;
import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.bidding.icon.BiddingWrapperIconBean;
import com.transsion.baseui.fragment.LazyFragment;
import com.transsnet.downloader.fragment.ad.AppDownloadAdFragment$a;
import com.transsnet.downloader.fragment.ad.AppDownloadAdFragment$b;
import com.transsnet.downloader.fragment.ad.AppDownloadAdFragment$loadDefaultData$1;
import com.transsnet.downloader.fragment.ad.a;
import hj.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import py.t;

public final class AppDownloadAdFragment
extends LazyFragment {
    private BiddingIconAdManager a;
    private final List b;
    private a c;
    private final di.a d;

    public AppDownloadAdFragment() {
        Object object = new BiddingIconAdManager();
        this.a = object;
        object = new ArrayList();
        this.b = object;
        this.d = object = new AppDownloadAdFragment$b(this);
    }

    public static final /* synthetic */ BiddingIconAdManager k0(AppDownloadAdFragment appDownloadAdFragment) {
        return appDownloadAdFragment.a;
    }

    public static final /* synthetic */ List l0(AppDownloadAdFragment appDownloadAdFragment) {
        return appDownloadAdFragment.b;
    }

    public static final /* synthetic */ di.a m0(AppDownloadAdFragment appDownloadAdFragment) {
        return appDownloadAdFragment.d;
    }

    public static final /* synthetic */ a n0(AppDownloadAdFragment appDownloadAdFragment) {
        return appDownloadAdFragment.c;
    }

    private final void q0() {
        Object object = (t)this.getMViewBinding();
        if (object != null && (object = ((t)object).b) != null) {
            Object object2 = this.a;
            Object object3 = new a((BiddingIconAdManager)object2);
            this.c = object3;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
            object2 = this.getActivity();
            boolean bl = false;
            object3 = new LinearLayoutManager((Context)object2, 0, false);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
            object3 = Locale.getDefault();
            boolean bl2 = TextUtils.getLayoutDirectionFromLocale((Locale)object3);
            boolean bl3 = true;
            if (bl2 == bl3) {
                bl = bl3;
            }
            object3 = new AppDownloadAdFragment$a(bl);
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object3);
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        this.q0();
    }

    public void initViewModel() {
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public void lazyLoadData() {
    }

    public void loadDefaultData() {
        super.loadDefaultData();
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        AppDownloadAdFragment$loadDefaultData$1 appDownloadAdFragment$loadDefaultData$1 = new AppDownloadAdFragment$loadDefaultData$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, appDownloadAdFragment$loadDefaultData$1, 3, null);
    }

    public b newLogViewConfig() {
        b b9 = new b("AppDownloadAdFragment", false, 2, null);
        return b9;
    }

    public final void o0() {
        Collection collection = this.b;
        boolean bl = collection.isEmpty();
        if (!bl) {
            return;
        }
        this.loadDefaultData();
    }

    public void onDestroy() {
        super.onDestroy();
        this.a.I();
        Iterator iterator = this.c;
        if (iterator != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            while (bl = iterator.hasNext()) {
                int n8;
                Object object = (BiddingWrapperIconBean)iterator.next();
                int n9 = ((BiddingWrapperIconBean)object).getType();
                if (n9 != (n8 = 2) || (object = ((BiddingWrapperIconBean)object).getNativeInfo()) == null) continue;
                ((TAdNativeInfo)object).release();
            }
        }
    }

    public t p0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = t.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void retryLoadData() {
    }
}

