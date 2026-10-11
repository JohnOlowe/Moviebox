/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.noober.background.drawable.DrawableCreator$Builder;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.b;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.moviedetailapi.bean.DubsInfoData;
import com.transsnet.downloader.adapter.e;
import com.transsnet.downloader.dialog.DownloadAudioTrackSelectDialog$a;
import com.transsnet.downloader.dialog.c;
import com.transsnet.downloader.dialog.d;
import com.transsnet.downloader.fragment.DownloadReDetectorBaseFragment;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import py.u;

public final class DownloadAudioTrackSelectDialog
extends DownloadReDetectorBaseFragment {
    public static final DownloadAudioTrackSelectDialog$a q;
    private DubsInfoData l;
    private e m;
    private long n;
    private String o;
    private boolean p = true;

    static {
        DownloadAudioTrackSelectDialog$a downloadAudioTrackSelectDialog$a;
        q = downloadAudioTrackSelectDialog$a = new DownloadAudioTrackSelectDialog$a(null);
    }

    public static /* synthetic */ void H0(DownloadAudioTrackSelectDialog downloadAudioTrackSelectDialog, View view) {
        DownloadAudioTrackSelectDialog.K0(downloadAudioTrackSelectDialog, view);
    }

    public static /* synthetic */ void I0(DownloadAudioTrackSelectDialog downloadAudioTrackSelectDialog, e e9, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        DownloadAudioTrackSelectDialog.L0(downloadAudioTrackSelectDialog, e9, baseQuickAdapter, view, n8);
    }

    private static final void K0(DownloadAudioTrackSelectDialog downloadAudioTrackSelectDialog, View view) {
        downloadAudioTrackSelectDialog.M0();
    }

    private static final void L0(DownloadAudioTrackSelectDialog downloadAudioTrackSelectDialog, e object, BaseQuickAdapter object2, View view, int n8) {
        block13: {
            long l8;
            long l9;
            String string2;
            block12: {
                string2 = "<unused var>";
                Intrinsics.h(object2, string2);
                Intrinsics.h(view, string2);
                l9 = downloadAudioTrackSelectDialog.n;
                long l10 = 0L;
                l8 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
                if (l8 == false) break block12;
                l9 = System.currentTimeMillis();
                l10 = downloadAudioTrackSelectDialog.n;
                long l11 = (l9 -= l10) - (l10 = 1000L);
                l8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                if (l8 <= 0) break block13;
            }
            downloadAudioTrackSelectDialog.n = l9 = System.currentTimeMillis();
            object2 = downloadAudioTrackSelectDialog.m;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                int n9;
                block11: {
                    boolean bl;
                    object2 = object2.iterator();
                    view = null;
                    n9 = 0;
                    string2 = null;
                    while (bl = object2.hasNext()) {
                        Object object3 = (DubsInfo)object2.next();
                        String string3 = downloadAudioTrackSelectDialog.o;
                        bl = Intrinsics.c(string3, object3 = ((DubsInfo)object3).getSubjectId());
                        if (!bl) {
                            ++n9;
                            continue;
                        }
                        break block11;
                    }
                    n9 = -1;
                }
                if (n9 >= 0) {
                    object2 = downloadAudioTrackSelectDialog.m;
                    if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (object2 = (DubsInfo)object2.get(n9)) != null) {
                        ((DubsInfo)object2).setSelected(false);
                    }
                    if ((object2 = downloadAudioTrackSelectDialog.m) != null) {
                        ((RecyclerView$Adapter)object2).notifyItemChanged(n9);
                    }
                }
            }
            object = (DubsInfo)((BaseQuickAdapter)object).getItem(n8);
            downloadAudioTrackSelectDialog.o = object2 = ((DubsInfo)object).getSubjectId();
            l8 = 1;
            ((DubsInfo)object).setSelected((boolean)l8);
            object2 = downloadAudioTrackSelectDialog.m;
            if (object2 != null) {
                ((RecyclerView$Adapter)object2).notifyItemChanged(n8);
            }
            if ((object2 = downloadAudioTrackSelectDialog.s0()) != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).o()) != null) {
                ((b0)object2).q(object);
            }
            if ((object2 = downloadAudioTrackSelectDialog.s0()) != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).g()) != null) {
                object = ((DubsInfo)object).getSubjectId();
                ((b0)object2).q(object);
            }
            downloadAudioTrackSelectDialog.M0();
        }
    }

    private final void M0() {
        Object object = this.s0();
        if (object != null && (object = ((DownloadResourcesDetectorViewModel)object).p()) != null) {
            int n8 = 2;
            Integer n9 = n8;
            ((b0)object).q(n9);
        }
    }

    public u J0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = u.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public final void N0(DubsInfoData dubsInfoData) {
        this.l = dubsInfoData;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        Object object;
        Object object2 = a.a;
        int bl = 4;
        Object object3 = "premium_d";
        Object object4 = "DownloadAudioTrackSelectDialog --> initViewData()";
        int n8 = 0;
        Object object5 = null;
        a$a.f((a$a)object2, (String)object3, (String)object4, false, bl, null);
        object2 = (u)this.getMViewBinding();
        if (object2 != null) {
            int n9;
            boolean bl2 = this.p;
            if (!bl2) {
                object3 = ((u)object2).b;
                object4 = new DrawableCreator$Builder();
                object5 = ((Context)this.requireActivity()).getResources();
                int n10 = R$color.gray_dark_00;
                n8 = ((Resources)object5).getColor(n10);
                object4 = ((DrawableCreator$Builder)object4).setSolidColor(n8).build();
                ((View)object3).setBackground((Drawable)object4);
            }
            object3 = ((u)object2).b.getLayoutParams();
            ((ViewGroup.LayoutParams)object3).height = n9 = this.o0();
            object3 = ((u)object2).d;
            object4 = new c(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object4);
            object3 = ((u)object2).e;
            object4 = this.getContext();
            n8 = 1;
            if (object4 != null && (n9 = (int)(b.a(object4) ? 1 : 0)) == n8) {
                object5 = this.requireContext();
                int n11 = 2;
                object4 = new NpaGridLayoutManager((Context)object5, n11);
            } else {
                object = this.requireContext();
                object4 = new NpaLinearLayoutManager((Context)object, n8, false);
            }
            ((RecyclerView)object3).setLayoutManager((RecyclerView$m)object4);
            object2 = ((u)object2).e;
            this.m = object3 = new e();
            object4 = new d(this, (e)object3);
            ((BaseQuickAdapter)object3).w1((p6.d)object4);
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object3);
        }
        object2 = (object2 = this.s0()) != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).g()) != null ? (String)((LiveData)object2).f() : null;
        this.o = object2;
        object3 = this.l;
        if (object3 != null && (object3 = ((DubsInfoData)object3).getDubs()) != null) {
            object3 = (Iterable)object3;
            n8 = CollectionsKt.v((Iterable)object3, 10);
            object4 = new ArrayList(n8);
            object3 = object3.iterator();
            while ((n8 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                object5 = (DubsInfo)object3.next();
                object = ((DubsInfo)object5).getSubjectId();
                boolean bl3 = Intrinsics.c(object, object2);
                ((DubsInfo)object5).setSelected(bl3);
                object4.add(object5);
            }
            object2 = this.m;
            if (object2 != null) {
                ((BaseQuickAdapter)object2).n1((Collection)object4);
            }
        }
    }

    public void initViewModel() {
    }

    public void onCreate(Bundle bundle) {
        boolean bl;
        super.onCreate(bundle);
        bundle = this.getArguments();
        if (bundle != null) {
            String string2 = "extra_dialog_style";
            bl = bundle.getBoolean(string2);
        } else {
            bl = true;
        }
        this.p = bl;
    }

    public void retryLoadData() {
    }
}

