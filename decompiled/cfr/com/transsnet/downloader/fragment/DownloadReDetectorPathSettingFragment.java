/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tencent.mmkv.MMKV;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsnet.downloader.adapter.n;
import com.transsnet.downloader.fragment.DownloadReDetectorBaseFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorPathSettingFragment$a;
import com.transsnet.downloader.fragment.DownloadReDetectorPathSettingFragment$b;
import com.transsnet.downloader.fragment.o3;
import com.transsnet.downloader.fragment.p3;
import com.transsnet.downloader.fragment.q3;
import com.transsnet.downloader.fragment.r3;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.DownloadEsHelper$a;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;
import my.b;
import p6.d;
import py.d0;
import py.z0;

public final class DownloadReDetectorPathSettingFragment
extends DownloadReDetectorBaseFragment {
    public static final DownloadReDetectorPathSettingFragment$a q;
    private n l;
    private int m = 1;
    private int n;
    private int o;
    private b p;

    static {
        DownloadReDetectorPathSettingFragment$a downloadReDetectorPathSettingFragment$a;
        q = downloadReDetectorPathSettingFragment$a = new DownloadReDetectorPathSettingFragment$a(null);
    }

    public DownloadReDetectorPathSettingFragment() {
        int n8;
        this.n = n8 = -1;
        this.o = n8;
    }

    public static /* synthetic */ void H0(DownloadReDetectorPathSettingFragment downloadReDetectorPathSettingFragment, View view) {
        DownloadReDetectorPathSettingFragment.N0(downloadReDetectorPathSettingFragment, view);
    }

    public static /* synthetic */ void I0(DownloadReDetectorPathSettingFragment downloadReDetectorPathSettingFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        DownloadReDetectorPathSettingFragment.Q0(downloadReDetectorPathSettingFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit J0(DownloadReDetectorPathSettingFragment downloadReDetectorPathSettingFragment, List list2) {
        return DownloadReDetectorPathSettingFragment.R0(downloadReDetectorPathSettingFragment, list2);
    }

    public static /* synthetic */ void K0(DownloadReDetectorPathSettingFragment downloadReDetectorPathSettingFragment, View view) {
        DownloadReDetectorPathSettingFragment.O0(downloadReDetectorPathSettingFragment, view);
    }

    private final void M0(b b9, int n8) {
        int n9;
        String string2;
        Object object = a.a;
        Object object2 = this.getTAG();
        Object object3 = "<get-TAG>(...)";
        Intrinsics.g(object2, (String)object3);
        int n10 = this.o;
        Object object4 = null;
        String string3 = b9 != null ? b9.d() : null;
        if (b9 != null) {
            string2 = b9.b();
        } else {
            n9 = 0;
            string2 = null;
        }
        String string4 = b9 != null ? b9.c() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n            path\uff0c handleItemClick, position = ");
        stringBuilder.append(n8);
        String string5 = ", selectedPosition = ";
        stringBuilder.append(string5);
        stringBuilder.append(n10);
        stringBuilder.append(" \n                pathName =  ");
        stringBuilder.append(string3);
        stringBuilder.append(" ,downloadPath =  ");
        stringBuilder.append(string2);
        stringBuilder.append(" ,downloadShowPath =  ");
        stringBuilder.append(string4);
        stringBuilder.append("\n        ");
        object3 = StringsKt.n(stringBuilder.toString());
        n9 = 4;
        string4 = null;
        string3 = null;
        a$a.f((a$a)object, (String)object2, (String)object3, false, n9, null);
        int n11 = this.o;
        if (n11 == n8) {
            return;
        }
        if (n11 >= 0) {
            object2 = this.l;
            if (object2 != null) {
                object4 = object = ((BaseQuickAdapter)object2).getItem(n11);
                object4 = (b)object;
            }
            if (object4 != null) {
                n11 = 0;
                object = null;
                ((b)object4).g(false);
            }
            if ((object = this.l) != null) {
                int n12 = this.o;
                object3 = Boolean.FALSE;
                ((RecyclerView$Adapter)object).notifyItemChanged(n12, object3);
            }
        }
        this.o = n8;
        if (b9 != null) {
            n11 = 1;
            b9.g(n11 != 0);
        }
        if ((object = this.l) != null) {
            object2 = Boolean.TRUE;
            ((RecyclerView$Adapter)object).notifyItemChanged(n8, object2);
        }
        this.p = b9;
    }

    private static final void N0(DownloadReDetectorPathSettingFragment object, View object2) {
        int n8;
        object2 = ((DownloadReDetectorPathSettingFragment)object).l;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            n8 = object2.size();
        } else {
            n8 = 0;
            object2 = null;
        }
        int n9 = ((DownloadReDetectorPathSettingFragment)object).n;
        if (n8 > n9) {
            object2 = ((DownloadReDetectorPathSettingFragment)object).l;
            if (object2 != null) {
                object2 = (b)((BaseQuickAdapter)object2).getItem(n9);
            } else {
                n8 = 0;
                object2 = null;
            }
            n9 = ((DownloadReDetectorPathSettingFragment)object).n;
            ((DownloadReDetectorPathSettingFragment)object).M0((b)object2, n9);
        }
        if ((n8 = ((DownloadReDetectorPathSettingFragment)object).m) != (n9 = 4)) {
            object2 = ((DownloadReDetectorBaseFragment)object).s0();
            if (object2 != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).p()) != null) {
                int n10 = ((DownloadReDetectorPathSettingFragment)object).m;
                object = n10;
                ((b0)object2).q(object);
            }
        } else {
            ((DownloadReDetectorBaseFragment)object).m0();
        }
    }

    private static final void O0(DownloadReDetectorPathSettingFragment object, View object2) {
        int n8;
        Object object3 = a.a;
        object2 = ((DownloadReDetectorPathSettingFragment)object).p;
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("Confirm click ----selectedInfo = ");
        ((StringBuilder)object4).append(object2);
        String string2 = ((StringBuilder)object4).toString();
        int n9 = 4;
        object4 = "DownloadReDetector";
        String string3 = null;
        a$a.f((a$a)object3, (String)object4, string2, false, n9, null);
        object2 = ((DownloadReDetectorPathSettingFragment)object).p;
        if (object2 != null) {
            object3 = com.transsion.baselib.report.launch.b.a;
            object4 = ((com.transsion.baselib.report.launch.b)object3).b();
            string3 = ((b)object2).b();
            ((MMKV)object4).putString("download_root_path", string3);
            object4 = ((com.transsion.baselib.report.launch.b)object3).b();
            string3 = ((b)object2).d();
            ((MMKV)object4).putString("download_root_path_name", string3);
            object3 = ((com.transsion.baselib.report.launch.b)object3).b();
            int n10 = ((b)object2).e();
            ((MMKV)object3).putInt("download_root_path_type", n10);
            object3 = DownloadEsHelper.m;
            object4 = ((DownloadEsHelper$a)object3).a();
            string2 = ((b)object2).b();
            ((DownloadEsHelper)object4).X(string2);
            object4 = ((DownloadEsHelper$a)object3).a();
            string2 = ((b)object2).d();
            ((DownloadEsHelper)object4).Y(string2);
            object3 = ((DownloadEsHelper$a)object3).a();
            n8 = ((b)object2).e();
            ((DownloadEsHelper)object3).Z(n8);
        }
        if ((object2 = ((DownloadReDetectorBaseFragment)object).s0()) != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).B()) != null) {
            object3 = ((DownloadReDetectorPathSettingFragment)object).p;
            ((b0)object2).q(object3);
        }
        ((DownloadReDetectorPathSettingFragment)object).n = n8 = ((DownloadReDetectorPathSettingFragment)object).o;
        n8 = ((DownloadReDetectorPathSettingFragment)object).m;
        int n11 = 4;
        if (n8 != n11) {
            object2 = ((DownloadReDetectorBaseFragment)object).s0();
            if (object2 != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).p()) != null) {
                int n12 = ((DownloadReDetectorPathSettingFragment)object).m;
                object = n12;
                ((b0)object2).q(object);
            }
        } else {
            ((DownloadReDetectorBaseFragment)object).m0();
        }
    }

    private final void P0() {
        Object object = new ArrayList();
        int n8 = 0;
        Context context = null;
        Object object2 = new n(false, (List)object);
        object = new o3(this);
        ((BaseQuickAdapter)object2).w1((d)object);
        this.l = object2;
        object2 = (d0)this.getMViewBinding();
        if (object2 != null && (object2 = ((d0)object2).b) != null && (object2 = ((z0)object2).g) != null) {
            object = ((View)object2).getLayoutParams();
            if (object != null) {
                ((ViewGroup.LayoutParams)object).height = n8 = this.q0();
            }
            context = ((View)object2).getContext();
            object = new NpaLinearLayoutManager(context);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
            object = this.l;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
    }

    private static final void Q0(DownloadReDetectorPathSettingFragment downloadReDetectorPathSettingFragment, BaseQuickAdapter object, View view, int n8) {
        int n9;
        Intrinsics.h(object, "adapter");
        String string2 = "<unused var>";
        Intrinsics.h(view, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        int n10 = object instanceof b;
        object = n10 != 0 ? (b)object : null;
        if (object != null && (n10 = ((b)object).getItemType()) == (n9 = 4)) {
            return;
        }
        downloadReDetectorPathSettingFragment.M0((b)object, n8);
    }

    private static final Unit R0(DownloadReDetectorPathSettingFragment object, List collection) {
        Iterator iterator = a.a;
        String string2 = ((DownloadReDetectorBaseFragment)object).getTAG();
        Intrinsics.g(string2, "<get-TAG>(...)");
        int n8 = collection.size();
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "path setting size = ";
        stringBuilder.append(string3);
        stringBuilder.append(n8);
        stringBuilder.append(" ");
        Object object2 = stringBuilder.toString();
        object2 = new String[]{object2};
        int n9 = 4;
        int n10 = 0;
        stringBuilder = null;
        a$a.r((a$a)((Object)iterator), string2, (String[])object2, false, n9, null);
        Intrinsics.e(collection);
        iterator = collection;
        iterator = ((Iterable)collection).iterator();
        int n11 = 0;
        string2 = null;
        while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
            object2 = iterator.next();
            n10 = n11 + 1;
            if (n11 < 0) {
                CollectionsKt.u();
            }
            if ((n9 = (int)(((b)(object2 = (b)object2)).f() ? 1 : 0)) != 0) {
                ((DownloadReDetectorPathSettingFragment)object).n = n11;
                ((DownloadReDetectorPathSettingFragment)object).o = n11;
                ((DownloadReDetectorPathSettingFragment)object).p = object2;
            }
            n11 = n10;
        }
        object = ((DownloadReDetectorPathSettingFragment)object).l;
        if (object != null) {
            collection = collection;
            ((BaseQuickAdapter)object).n1(collection);
        }
        return Unit.a;
    }

    public d0 L0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = d0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        View.OnClickListener onClickListener;
        Object object = (d0)this.getMViewBinding();
        if (object != null && (object = ((d0)object).b) != null && (object = ((z0)object).c) != null) {
            onClickListener = new p3(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (d0)this.getMViewBinding()) != null && (object = ((d0)object).b) != null && (object = ((z0)object).h) != null) {
            onClickListener = new q3(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    public void initViewData() {
        int n8;
        Object object = a.a;
        int n9 = 4;
        String string2 = "premium_d";
        String string3 = "DownloadReDetectorPathSettingFragment --> initViewData()";
        a$a.f((a$a)object, string2, string3, false, n9, null);
        object = this.getArguments();
        if (object != null) {
            string2 = "extra_download_page_type";
            n8 = ((BaseBundle)object).getInt(string2);
        } else {
            n8 = 1;
        }
        this.m = n8;
        this.P0();
    }

    public void initViewModel() {
        Object object = this.getParentFragment();
        if (object != null) {
            Object object2 = a.a;
            Object object3 = this.getTAG();
            Intrinsics.g(object3, "<get-TAG>(...)");
            Object object4 = new String[]{"initViewModel "};
            int n8 = 4;
            a$a.r((a$a)object2, (String)object3, object4, false, n8, null);
            object2 = this.s0();
            if (object2 != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).r()) != null) {
                object3 = new r3(this);
                object4 = new DownloadReDetectorPathSettingFragment$b((Function1)object3);
                ((LiveData)object2).j((u)object, (c0)object4);
            }
        }
        if ((object = this.s0()) != null) {
            ((DownloadResourcesDetectorViewModel)object).v();
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public void retryLoadData() {
    }
}

