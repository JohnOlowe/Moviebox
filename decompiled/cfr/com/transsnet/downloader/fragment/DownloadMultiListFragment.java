/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.view.DefaultView;
import com.tn.lib.view.DefaultView$DefaultViewStyle;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.R$string;
import com.transsion.memberapi.IMemberApi;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.adapter.g;
import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.fragment.DownloadMultiListFragment$a;
import com.transsnet.downloader.fragment.DownloadMultiListFragment$b;
import com.transsnet.downloader.fragment.DownloadMultiListFragment$c;
import com.transsnet.downloader.fragment.DownloadMultiListFragment$selectAllWithSizeGreaterThan30$1;
import com.transsnet.downloader.fragment.DownloadReDetectorBaseFragment;
import com.transsnet.downloader.fragment.m0;
import com.transsnet.downloader.fragment.n0;
import com.transsnet.downloader.fragment.o0;
import com.transsnet.downloader.fragment.p0;
import com.transsnet.downloader.fragment.q0;
import com.transsnet.downloader.fragment.r0;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import com.transsnet.downloader.widget.DownloadResLoadMoreView;
import hj.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArrayList;
import jg.c;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;
import lg.a$a;
import nh.m;
import py.z;
import q6.a;
import r6.f;
import uh.b$a;

public class DownloadMultiListFragment
extends DownloadReDetectorBaseFragment {
    public static final DownloadMultiListFragment$a N;
    private String A;
    private int B;
    private int C;
    private int D;
    private int E;
    private int F;
    private int G;
    private boolean H;
    private long I;
    private int J;
    private final kotlinx.coroutines.n0 K;
    private ny.c L;
    private List M;
    private g l;
    private int m;
    private int n;
    private boolean o;
    private String p;
    private String q;
    private boolean r;
    private int s;
    private int t;
    private int u;
    private boolean v;
    private DownloadResourcesDetectorViewModel w;
    private Subject x;
    private String y;
    private String z;

    static {
        DownloadMultiListFragment$a downloadMultiListFragment$a;
        N = downloadMultiListFragment$a = new DownloadMultiListFragment$a(null);
    }

    public DownloadMultiListFragment() {
        kotlinx.coroutines.n0 n02;
        String string2;
        boolean bl;
        this.o = bl = true;
        this.p = string2 = "";
        this.q = string2;
        this.B = bl ? 1 : 0;
        this.C = bl ? 1 : 0;
        this.D = bl ? 1 : 0;
        this.E = bl ? 1 : 0;
        this.F = bl ? 1 : 0;
        this.G = bl ? 1 : 0;
        this.K = n02 = kotlinx.coroutines.o0.a(y0.b());
    }

    public static /* synthetic */ void H0(DownloadMultiListFragment downloadMultiListFragment, DefaultView defaultView, View view) {
        DownloadMultiListFragment.V0(downloadMultiListFragment, defaultView, view);
    }

    public static /* synthetic */ void I0(DownloadMultiListFragment downloadMultiListFragment, g g9) {
        DownloadMultiListFragment.e1(downloadMultiListFragment, g9);
    }

    public static /* synthetic */ Unit J0(DownloadMultiListFragment downloadMultiListFragment, DownloadListBean downloadListBean) {
        return DownloadMultiListFragment.g1(downloadMultiListFragment, downloadListBean);
    }

    public static /* synthetic */ Unit K0(DownloadMultiListFragment downloadMultiListFragment, long l8, boolean bl) {
        return DownloadMultiListFragment.c1(downloadMultiListFragment, l8, bl);
    }

    public static /* synthetic */ void L0(g g9) {
        DownloadMultiListFragment.f1(g9);
    }

    public static /* synthetic */ void M0(DownloadMultiListFragment downloadMultiListFragment, View view) {
        DownloadMultiListFragment.r1(downloadMultiListFragment, view);
    }

    public static /* synthetic */ boolean N0(DownloadMultiListFragment downloadMultiListFragment) {
        return DownloadMultiListFragment.d1(downloadMultiListFragment);
    }

    public static final /* synthetic */ g O0(DownloadMultiListFragment downloadMultiListFragment) {
        return downloadMultiListFragment.l;
    }

    public static final /* synthetic */ int P0(DownloadMultiListFragment downloadMultiListFragment) {
        return downloadMultiListFragment.n;
    }

    public static final /* synthetic */ ny.c Q0(DownloadMultiListFragment downloadMultiListFragment) {
        return downloadMultiListFragment.L;
    }

    public static final /* synthetic */ int R0(DownloadMultiListFragment downloadMultiListFragment) {
        return downloadMultiListFragment.J;
    }

    public static final /* synthetic */ void S0(DownloadMultiListFragment downloadMultiListFragment) {
        downloadMultiListFragment.o1();
    }

    public static final /* synthetic */ void T0(DownloadMultiListFragment downloadMultiListFragment, long l8) {
        downloadMultiListFragment.I = l8;
    }

    private final void U0(List object) {
        String string2;
        int n8;
        int n9 = 0;
        Object object2 = null;
        if (object != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            string2 = null;
        }
        int n10 = 1;
        if (n8 > n10) {
            n9 = n10;
        }
        this.v = n9;
        if (object != null) {
            int n11;
            object2 = DownloadUtil.a;
            n8 = this.s;
            n10 = this.m;
            object = ((DownloadUtil)object2).A((List)object, n8, n10);
            this.D = n9 = ((Number)((Pair)object).getFirst()).intValue();
            this.B = n9 = ((Number)((Pair)object).getSecond()).intValue();
            this.C = n9 = this.X0();
            this.F = n11 = ((Number)((Pair)object).getSecond()).intValue();
            this.G = n11 = this.W0();
            object2 = lg.a.a;
            string2 = this.getTAG();
            Intrinsics.g(string2, "<get-TAG>(...)");
            n11 = this.s;
            n10 = this.u;
            int n12 = this.m;
            int n13 = this.B;
            int n14 = this.C;
            int n15 = this.D;
            int n16 = this.F;
            int n17 = this.G;
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "initViewModel,season:";
            stringBuilder.append(string3);
            stringBuilder.append(n11);
            stringBuilder.append(", epIndex:");
            stringBuilder.append(n10);
            stringBuilder.append(", resolution:");
            stringBuilder.append(n12);
            stringBuilder.append(" start:");
            stringBuilder.append(n13);
            stringBuilder.append(", end:");
            stringBuilder.append(n14);
            stringBuilder.append(", total:");
            stringBuilder.append(n15);
            stringBuilder.append(", startEp:");
            stringBuilder.append(n16);
            stringBuilder.append(", endEp:");
            stringBuilder.append(n17);
            object = stringBuilder.toString();
            String[] stringArray = new String[]{object};
            n13 = 4;
            n14 = 0;
            n12 = 0;
            a$a.r((a$a)object2, string2, stringArray, false, n13, null);
        }
    }

    private static final void V0(DownloadMultiListFragment downloadMultiListFragment, DefaultView defaultView, View view) {
        downloadMultiListFragment.startLoading();
        downloadMultiListFragment.loadData();
        defaultView.setVisibility(8);
    }

    private final int W0() {
        int n8 = this.E;
        int n9 = this.D;
        n8 = RangesKt.i(n8, n9);
        return RangesKt.i(this.F + 19, n8);
    }

    private final int X0() {
        int n8 = this.B + 19;
        int n9 = this.D;
        return RangesKt.i(n8, n9);
    }

    private final boolean a1(DownloadListBean downloadListBean) {
        int n8 = this.C;
        int n9 = 1;
        this.B = n8 += n9;
        this.C = n8 = this.X0();
        int n10 = this.B;
        if (n10 >= n8) {
            n9 = 0;
        }
        return n9 != 0;
    }

    private static final Unit c1(DownloadMultiListFragment downloadMultiListFragment, long l8, boolean bl) {
        downloadMultiListFragment.o1();
        downloadMultiListFragment.k1();
        return Unit.a;
    }

    private static final boolean d1(DownloadMultiListFragment downloadMultiListFragment) {
        return downloadMultiListFragment.v;
    }

    private static final void e1(DownloadMultiListFragment object, g g9) {
        Object object2 = nh.m.a;
        boolean n8 = ((m)object2).e();
        if (n8) {
            super.loadData();
        } else {
            object = uh.b.a;
            int n9 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n9);
            object = g9.getRecyclerView();
            object2 = new q0(g9);
            long l8 = 500L;
            ((View)object).postDelayed((Runnable)object2, l8);
        }
    }

    private static final void f1(g g9) {
        g9.h0().v();
    }

    private static final Unit g1(DownloadMultiListFragment downloadMultiListFragment, DownloadListBean downloadListBean) {
        Object object = downloadMultiListFragment;
        downloadMultiListFragment.hideLoading();
        boolean n8 = false;
        Object object2 = null;
        if (downloadListBean == null) {
            int n9;
            Object object3 = downloadMultiListFragment.l;
            if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null && (n9 = object3.size()) == 0) {
                object2 = nh.m.a;
                boolean bl = ((m)object2).e();
                if (bl) {
                    downloadMultiListFragment.showEmpty();
                }
            } else {
                object3 = ((DownloadMultiListFragment)object).l;
                int n10 = 1;
                if (object3 != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null && (n9 = (int)(((f)object3).r() ? 1 : 0)) == n10 && (object3 = ((DownloadMultiListFragment)object).l) != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null) {
                    ((f)object3).v();
                }
                if ((object = ((DownloadMultiListFragment)object).l) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    n9 = 0;
                    object3 = null;
                    f.u((f)object, false, n10, null);
                }
            }
            return Unit.a;
        }
        boolean bl = downloadMultiListFragment.a1(downloadListBean);
        a$a a$a = lg.a.a;
        String string2 = downloadMultiListFragment.getTAG();
        Intrinsics.g(string2, "<get-TAG>(...)");
        String[] stringArray = downloadListBean.getItems();
        if (stringArray != null) {
            int n11 = stringArray.size();
            object2 = n11;
        }
        int n12 = ((DownloadMultiListFragment)object).B;
        int n13 = ((DownloadMultiListFragment)object).C;
        int n14 = ((DownloadMultiListFragment)object).F;
        int n15 = ((DownloadMultiListFragment)object).G;
        Object object4 = new StringBuilder();
        Object object5 = "get data from  net, size: ";
        ((StringBuilder)object4).append((String)object5);
        ((StringBuilder)object4).append(object2);
        ((StringBuilder)object4).append(",hasMore:");
        ((StringBuilder)object4).append(bl);
        ((StringBuilder)object4).append(",start:");
        ((StringBuilder)object4).append(n12);
        ((StringBuilder)object4).append(",end:");
        ((StringBuilder)object4).append(n13);
        ((StringBuilder)object4).append(", startEp:");
        ((StringBuilder)object4).append(n14);
        ((StringBuilder)object4).append(",endEp:");
        ((StringBuilder)object4).append(n15);
        object2 = ((StringBuilder)object4).toString();
        stringArray = new String[]{object2};
        n14 = 4;
        n15 = 0;
        n13 = 0;
        a$a.r(a$a, string2, stringArray, false, n14, null);
        object4 = DownloadUtil.a;
        Subject subject = ((DownloadMultiListFragment)object).x;
        String string3 = ((DownloadMultiListFragment)object).y;
        String string4 = ((DownloadMultiListFragment)object).p;
        String string5 = ((DownloadMultiListFragment)object).q;
        String string6 = ((DownloadMultiListFragment)object).z;
        if (subject == null || (object2 = subject.getTitle()) == null) {
            object2 = "";
        }
        object5 = downloadListBean;
        object2 = DownloadUtil.y((DownloadUtil)object4, downloadListBean, subject, string3, string4, string5, string6, (String)object2, null, 128, null);
        super.t1((List)object2, bl);
        return Unit.a;
    }

    private final View getEmptyView(Context object) {
        DefaultView defaultView = new DefaultView((Context)object);
        int n8 = -1;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(n8, n8);
        defaultView.setLayoutParams(layoutParams);
        defaultView.setGravity(17);
        defaultView.setDefaultImageViewVisibility(0);
        n8 = R$mipmap.ic_no_content;
        defaultView.setDefaultImage(n8);
        n8 = com.tn.lib.widget.R$string.no_content;
        Object object2 = ((Context)object).getString(n8);
        String string2 = "getString(...)";
        Intrinsics.g(object2, string2);
        defaultView.setDescText((CharSequence)object2);
        object2 = DefaultView$DefaultViewStyle.STYLE_IMAGE_DESC_BTN;
        defaultView.setStyle((DefaultView$DefaultViewStyle)((Object)object2));
        defaultView.setBtnVisibility(0);
        n8 = R$string.retry_text;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, string2);
        defaultView.setBtnText((CharSequence)object);
        object = new r0(this, defaultView);
        defaultView.setBtnClickListener((View.OnClickListener)object);
        defaultView.setVisibility(0);
        return defaultView;
    }

    private final boolean h1() {
        boolean bl;
        boolean bl2;
        Object object = this.l;
        boolean bl3 = false;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null && (bl2 = ((f)object).r()) == (bl = true)) {
            bl3 = bl;
        }
        return bl3;
    }

    private final void hideLoading() {
        Object object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).b) != null) {
            c.g((View)object);
        }
        if ((object = this.L) != null) {
            object.w(false);
        }
    }

    private final void initView() {
        Object object;
        Object object2;
        Object object3 = (z)this.getMViewBinding();
        if (object3 != null && (object3 = ((z)object3).d) != null) {
            object2 = this.getContext();
            object = new LinearLayoutManager((Context)object2);
            ((RecyclerView)object3).setLayoutManager((RecyclerView$m)object);
        }
        int n8 = this.s;
        ArrayList arrayList = new ArrayList();
        String string2 = this.p;
        object = this.x;
        int n9 = 0;
        object2 = null;
        Object object4 = object != null ? (object = ((Subject)object).getSubjectId()) : null;
        object = this.x;
        Object object5 = object != null ? (object = ((Subject)object).getSubjectType()) : null;
        boolean bl = this.r;
        Boolean bl2 = bl;
        m0 m02 = new m0(this);
        object3 = new g(n8, arrayList, string2, (String)object4, (Integer)object5, bl2, m02);
        object = this.x;
        if (object == null) {
            object = ((BaseQuickAdapter)object3).h0();
            n9 = 0;
            object2 = null;
            ((f)object).z(false);
            object = ((BaseQuickAdapter)object3).h0();
            ((f)object).y(false);
        } else {
            object = ((BaseQuickAdapter)object3).h0();
            object2 = new DownloadResLoadMoreView();
            ((f)object).C((a)object2);
            object = ((BaseQuickAdapter)object3).h0();
            n9 = 1;
            ((f)object).z(n9 != 0);
            ((BaseQuickAdapter)object3).h0().y(n9 != 0);
            object = ((BaseQuickAdapter)object3).h0();
            n9 = 2;
            ((f)object).E(n9);
            object = ((BaseQuickAdapter)object3).h0();
            object2 = new n0(this, (g)object3);
            ((f)object).D((p6.f)object2);
        }
        object = new DownloadMultiListFragment$b();
        ((BaseQuickAdapter)object3).R0((DiffUtil$e)object);
        this.l = object3;
        object3 = (z)this.getMViewBinding();
        if (object3 != null && (object3 = ((z)object3).d) != null) {
            object = this.l;
            ((RecyclerView)object3).setAdapter((RecyclerView$Adapter)object);
        }
        if ((object3 = this.l) != null) {
            object = new o0(this);
            ((g)object3).N1((Function2)object);
        }
        if ((object3 = (z)this.getMViewBinding()) != null && (object3 = ((z)object3).b) != null) {
            c.k((View)object3);
        }
    }

    private final void k1() {
        ny.c c9;
        Object object = this.l;
        if (object != null && (object = ((g)object).F1()) != null && (c9 = this.L) != null) {
            int n8 = this.n;
            int n9 = ((CopyOnWriteArrayList)object).size();
            int n10 = this.J;
            n9 += n10;
            Object object2 = this.l;
            Intrinsics.e(object2);
            object2 = ((BaseQuickAdapter)object2).getData();
            n10 = object2.size();
            n9 = n9 == n10 ? 1 : 0;
            c9.k(n8, (List)object, n9 != 0);
        }
    }

    private final void loadData() {
        DownloadMultiListFragment downloadMultiListFragment = this;
        Object object = nh.m.a;
        boolean n8 = ((m)object).e();
        if (n8) {
            DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel;
            int n9;
            int n10;
            object = (z)this.getMViewBinding();
            if (object != null && (object = ((z)object).c) != null) {
                n10 = 8;
                ((View)object).setVisibility(n10);
            }
            if ((n9 = downloadMultiListFragment.C) < (n10 = downloadMultiListFragment.B)) {
                downloadMultiListFragment.C = ++n10;
            }
            if ((downloadResourcesDetectorViewModel = downloadMultiListFragment.w) != null) {
                object = downloadMultiListFragment.x;
                n10 = 0;
                Object object2 = object != null ? (object = ((Subject)object).getSubjectId()) : null;
                object = downloadMultiListFragment.x;
                Object object3 = object != null ? (object = ((Subject)object).getTitle()) : null;
                int n11 = downloadMultiListFragment.B;
                int n12 = downloadMultiListFragment.C;
                int n13 = downloadMultiListFragment.m;
                int n14 = 920;
                int n15 = 1;
                DownloadResourcesDetectorViewModel.k(downloadResourcesDetectorViewModel, (String)object2, (String)object3, n15, null, 0, n11, n12, 0, 0, 0, n13, n14, null);
            }
        } else {
            this.showNotNetError();
        }
    }

    private final void m1(boolean bl) {
        Object object = this.L;
        if (object != null) {
            boolean bl2 = true;
            object.U(bl2);
        }
        ArrayList arrayList = new ArrayList();
        object = this.l;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            object = (Collection)object;
            arrayList.addAll(object);
        }
        if ((object = this.l) != null && (object = ((g)object).F1()) != null) {
            ((CopyOnWriteArrayList)object).clear();
        }
        int n8 = arrayList.size();
        object = this.K;
        DownloadMultiListFragment$selectAllWithSizeGreaterThan30$1 downloadMultiListFragment$selectAllWithSizeGreaterThan30$1 = new DownloadMultiListFragment$selectAllWithSizeGreaterThan30$1(arrayList, this, bl, n8, null);
        i.d((kotlinx.coroutines.n0)object, null, null, downloadMultiListFragment$selectAllWithSizeGreaterThan30$1, 3, null);
    }

    private final void n1(boolean bl) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        boolean bl2;
        Object object5 = this.l;
        if (object5 != null && (object5 = ((g)object5).F1()) != null) {
            ((CopyOnWriteArrayList)object5).clear();
        }
        object5 = this.l;
        long l8 = 0L;
        if (object5 != null && (object5 = ((BaseQuickAdapter)object5).getData()) != null) {
            object5 = ((Iterable)object5).iterator();
            long l9 = l8;
            while (bl2 = object5.hasNext()) {
                object4 = (DownloadBean)object5.next();
                ((DownloadBean)object4).setCheck(bl);
                boolean bl3 = this.H;
                if (!bl3 || (bl3 = ((DownloadBean)object4).isUnable())) continue;
                object3 = ((DownloadBean)object4).getSize();
                long l10 = object3 != null ? (Long)object3 : l8;
                l9 += l10;
                object3 = this.l;
                if (object3 == null || (object3 = ((g)object3).F1()) == null) continue;
                ((CopyOnWriteArrayList)object3).add(object4);
            }
            l8 = l9;
        }
        if ((object2 = this.l) != null) {
            ((RecyclerView$Adapter)object2).notifyDataSetChanged();
        }
        this.I = l8;
        object2 = this.L;
        if (object2 != null) {
            int n8 = this.n;
            object = l8;
            object2.x(n8, (Long)object);
        }
        if ((object2 = this.l) != null && (object2 = ((g)object2).F1()) != null) {
            int n9;
            object5 = lg.a.a;
            object = this.getTAG();
            Intrinsics.g(object, "<get-TAG>(...)");
            Object object6 = this.l;
            int n10 = 0;
            Object object7 = null;
            if (object6 != null && (object6 = ((g)object6).F1()) != null) {
                n9 = ((CopyOnWriteArrayList)object6).size();
                object6 = n9;
            } else {
                n9 = 0;
                object6 = null;
            }
            int n11 = this.J;
            object4 = this.l;
            if (object4 != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null) {
                n10 = object4.size();
                object7 = n10;
            }
            object4 = new StringBuilder();
            object3 = "selectAllWithSizeLessThan30,checkedSize = ";
            ((StringBuilder)object4).append((String)object3);
            ((StringBuilder)object4).append(object6);
            ((StringBuilder)object4).append(",unableSize = ");
            ((StringBuilder)object4).append(n11);
            ((StringBuilder)object4).append(", dataSize = ");
            ((StringBuilder)object4).append(object7);
            object6 = ((StringBuilder)object4).toString();
            n11 = 4;
            bl2 = false;
            object4 = null;
            n10 = 0;
            object7 = null;
            a$a.v((a$a)object5, (String)object, (String)object6, false, n11, null);
            this.o1();
            object5 = this.L;
            if (object5 != null) {
                int n12 = this.n;
                n9 = ((CopyOnWriteArrayList)object2).size();
                n10 = this.J;
                n9 += n10;
                object7 = this.l;
                Intrinsics.e(object7);
                object7 = ((BaseQuickAdapter)object7).getData();
                n10 = object7.size();
                if (n9 == n10) {
                    n9 = 1;
                } else {
                    n9 = 0;
                    object6 = null;
                }
                object5.k(n12, (List)object2, n9 != 0);
            }
        }
    }

    private final void o1() {
        Object object;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Object object2 = this.l;
        if (object2 != null && (object2 = ((g)object2).F1()) != null) {
            boolean bl;
            object2 = object2.iterator();
            while (bl = object2.hasNext()) {
                object = (DownloadBean)object2.next();
                boolean bl2 = ((DownloadBean)object).isUnable();
                if (bl2) continue;
                object = ((DownloadBean)object).getEpName();
                arrayList.add(object);
            }
        }
        a$a a$a = lg.a.a;
        String string2 = this.getTAG();
        Intrinsics.g(string2, "<get-TAG>(...)");
        int n8 = arrayList.size();
        object = new StringBuilder();
        ((StringBuilder)object).append("setCheckItem, size:");
        ((StringBuilder)object).append(n8);
        String string3 = ((StringBuilder)object).toString();
        int n9 = 4;
        a$a.f(a$a, string2, string3, false, n9, null);
        object2 = this.s0();
        if (object2 != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).A()) != null) {
            ((b0)object2).q(arrayList);
        }
    }

    private static final void r1(DownloadMultiListFragment downloadMultiListFragment, View object) {
        object = nh.m.a;
        boolean bl = ((m)object).e();
        if (bl) {
            downloadMultiListFragment.startLoading();
            downloadMultiListFragment.loadData();
        }
    }

    private final void s1(DownloadBean object) {
        Object object2 = this.l;
        if (object2 != null && (object2 = ((g)object2).F1()) != null) {
            ((CopyOnWriteArrayList)object2).add(object);
            this.o1();
            object = this.L;
            if (object != null) {
                int n8 = this.n;
                int n9 = ((CopyOnWriteArrayList)object2).size();
                int n10 = this.J;
                n9 += n10;
                Object object3 = this.l;
                Intrinsics.e(object3);
                object3 = ((BaseQuickAdapter)object3).getData();
                n10 = object3.size();
                n9 = n9 == n10 ? 1 : 0;
                object.k(n8, (List)object2, n9 != 0);
            }
        }
    }

    private final void showEmpty() {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        object = this.getEmptyView((Context)object);
        g g9 = this.l;
        if (g9 != null) {
            g9.Y0((View)object);
        }
    }

    private final void showNotNetError() {
        p0 p02;
        this.hideLoading();
        Object object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).c) != null) {
            p02 = null;
            ((View)object).setVisibility(0);
        }
        if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).g) != null) {
            p02 = new p0(this);
            ((View)object).setOnClickListener(p02);
        }
    }

    private final void startLoading() {
        ny.c c9 = this.L;
        if (c9 != null) {
            boolean bl = true;
            c9.w(bl);
        }
    }

    private final void t1(List list2, boolean bl) {
        int n8;
        Object object;
        int n9;
        DownloadMultiListFragment downloadMultiListFragment = this;
        boolean bl2 = bl;
        ArrayList<Object> arrayList = lg.a.a;
        Object object2 = this.getTAG();
        Iterator iterator = "<get-TAG>(...)";
        Intrinsics.g(object2, (String)((Object)iterator));
        int n10 = this.n;
        if (list2 != null) {
            n9 = list2.size();
            object = n9;
        } else {
            n9 = 0;
            object = null;
        }
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("updateList , TabPosition:");
        ((StringBuilder)object3).append(n10);
        ((StringBuilder)object3).append(", size:");
        ((StringBuilder)object3).append(object);
        ((StringBuilder)object3).append(", hasMore:");
        ((StringBuilder)object3).append(bl2);
        String string2 = ((StringBuilder)object3).toString();
        int n11 = 4;
        int n12 = 0;
        Object object4 = null;
        n9 = 0;
        object = null;
        a$a.f((a$a)((Object)arrayList), (String)object2, string2, false, n11, null);
        arrayList = list2;
        arrayList = list2;
        object2 = null;
        n10 = 1;
        if (arrayList != null && (n8 = arrayList.isEmpty()) == 0) {
            Object object10;
            int n13;
            boolean bl3;
            int n14;
            int n15;
            Object object6;
            Object object7;
            Object object8;
            Object object9;
            arrayList = new ArrayList<Object>();
            object = list2.iterator();
            n11 = 0;
            object3 = null;
            while (n12 = object.hasNext()) {
                String string3;
                object4 = (DownloadBean)object.next();
                object9 = DownloadEsHelper.m.a();
                object8 = ((DownloadBean)object4).getResourceId();
                if (object8 == null) {
                    object8 = ((DownloadBean)object4).getUrl();
                }
                object9 = ((DownloadEsHelper)object9).q((String)object8);
                int n17 = downloadMultiListFragment.H;
                if (n17 != 0) {
                    if (object9 != null) {
                        ((DownloadBean)object9).setCheck(n10 != 0);
                    }
                    ((DownloadBean)object4).setCheck(n10 != 0);
                    long l8 = downloadMultiListFragment.I;
                    object7 = ((DownloadBean)object4).getSize();
                    long l9 = object7 != null ? (Long)object7 : 0L;
                    downloadMultiListFragment.I = l8 += l9;
                }
                n17 = (object8 = downloadMultiListFragment.A) != null && (object8 = StringsKt.v((String)object8)) != null ? (Integer)object8 : -2;
                object6 = object9 == null ? object4 : object9;
                int n16 = ((DownloadBean)object6).isSeries();
                if (n16 == 0 ? n11 == 0 && (n17 = ((DownloadBean)object6).getResolution()) == (n16 = ((MMKV)(object7 = com.transsion.baselib.report.launch.b.a.b())).getInt(string3 = "download_last_resolution", n15 = 360)) : (n16 = Intrinsics.c(object7 = ((DownloadBean)object6).getResourceId(), string3 = downloadMultiListFragment.A)) != 0 || (n16 = ((DownloadBean)object6).getEp()) == n17 && n17 > 0 && (n17 = ((DownloadBean)object6).getSe()) == (n16 = downloadMultiListFragment.t)) {
                    downloadMultiListFragment.s1((DownloadBean)object4);
                    ((DownloadBean)object6).setCheck(n10 != 0);
                    n11 = n10;
                }
                object4 = ((DownloadBean)object4).getUploadBy();
                ((DownloadBean)object6).setUploadBy((String)object4);
                n12 = downloadMultiListFragment.m;
                if (n12 > 0) {
                    ((DownloadBean)object6).setResolution(n12);
                }
                arrayList.add(object6);
                if (object9 == null || (n12 = (int)(((DownloadBean)object9).isUnable() ? 1 : 0)) != n10) continue;
                n12 = downloadMultiListFragment.J + n10;
                downloadMultiListFragment.J = n12;
                object9 = lg.a.a;
                object8 = this.getTAG();
                Intrinsics.g(object8, (String)((Object)iterator));
                n12 = downloadMultiListFragment.n;
                int n18 = downloadMultiListFragment.J;
                object7 = new StringBuilder();
                string3 = "tabPosition = ";
                ((StringBuilder)object7).append(string3);
                ((StringBuilder)object7).append(n12);
                object4 = ", unableSize plus = ";
                ((StringBuilder)object7).append((String)object4);
                ((StringBuilder)object7).append(n18);
                object6 = ((StringBuilder)object7).toString();
                n14 = 4;
                n15 = 0;
                n16 = 0;
                object7 = null;
                a$a.v((a$a)object9, (String)object8, (String)object6, false, n14, null);
            }
            object = (DownloadBean)CollectionsKt.k0(arrayList);
            if (object != null && !(n12 = ((DownloadBean)object).isSeries()) && !n11) {
                downloadMultiListFragment.s1((DownloadBean)object);
                ((DownloadBean)object).setCheck(n10 != 0);
            }
            object9 = lg.a.a;
            object8 = this.getTAG();
            Intrinsics.g(object8, (String)((Object)iterator));
            object = this.s0();
            if (object != null && (object = ((DownloadResourcesDetectorViewModel)object).A()) != null && (object = (List)((LiveData)object).f()) != null) {
                n9 = object.size();
                object = n9;
            } else {
                n9 = 0;
                object = null;
            }
            n11 = arrayList.size();
            object4 = new StringBuilder();
            iterator = "--updateList, size:";
            ((StringBuilder)object4).append((String)((Object)iterator));
            ((StringBuilder)object4).append(object);
            ((StringBuilder)object4).append("\uff0c newList size:");
            ((StringBuilder)object4).append(n11);
            object6 = ((StringBuilder)object4).toString();
            n14 = 4;
            n15 = 0;
            boolean bl4 = false;
            object7 = null;
            a$a.f((a$a)object9, (String)object8, (String)object6, false, n14, null);
            object = this.s0();
            if (object != null && (object = ((DownloadResourcesDetectorViewModel)object).A()) != null) {
                object = (List)((LiveData)object).f();
            } else {
                n9 = 0;
                object = null;
            }
            object = (Collection)object;
            if (object != null && (n9 = (int)(object.isEmpty() ? 1 : 0)) == 0) {
                object = arrayList.iterator();
                n11 = 0;
                object3 = null;
                while (n12 = (int)(object.hasNext() ? 1 : 0)) {
                    object4 = (DownloadBean)object.next();
                    bl3 = ((DownloadBean)object4).isSeries();
                    if (!bl3 || (iterator = this.s0()) == null || (iterator = ((DownloadResourcesDetectorViewModel)((Object)iterator)).A()) == null || (iterator = (List)((LiveData)((Object)iterator)).f()) == null) continue;
                    iterator = ((Iterable)((Object)iterator)).iterator();
                    while (n13 = (int)(iterator.hasNext() ? 1 : 0)) {
                        object9 = (String)iterator.next();
                        object8 = ((DownloadBean)object4).getEpName();
                        n13 = Intrinsics.c(object8, object9) ? 1 : 0;
                        if (!n13) continue;
                        ((DownloadBean)object4).setCheck(n10 != 0);
                        object3 = downloadMultiListFragment.l;
                        if (object3 != null) {
                            ((g)object3).C1((DownloadBean)object4, n10 != 0);
                        }
                        n11 = n10;
                    }
                }
            } else {
                n11 = 0;
                object3 = null;
            }
            if ((object = downloadMultiListFragment.l) != null) {
                ((BaseQuickAdapter)object).q(arrayList);
            }
            if ((object = downloadMultiListFragment.l) != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                object = ((Iterable)object).iterator();
                n12 = 0;
                object4 = null;
                while (bl3 = object.hasNext()) {
                    iterator = object.next();
                    n13 = n12 + 1;
                    if (n12 < 0) {
                        CollectionsKt.u();
                    }
                    iterator = (DownloadBean)((Object)iterator);
                    ((DownloadBean)((Object)iterator)).setIndex(n12);
                    ((DownloadBean)((Object)iterator)).setResourcePosition(n13);
                    n12 = n13;
                }
            }
            if ((object = this.getLogViewConfig()) != null) {
                ((b)object).k(n10 != 0);
            }
            if ((object = this.getLogViewConfig()) != null && (object = ((b)object).g()) != null) {
                n12 = arrayList.size();
                object4 = String.valueOf(n12);
                iterator = "size";
                object.put(iterator, object4);
            }
            if ((object = downloadMultiListFragment.l) != null && (object = ((BaseQuickAdapter)object).h0()) != null && (n9 = (int)(((f)object).r() ? 1 : 0)) == n10 && (object = downloadMultiListFragment.l) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((f)object).s();
            }
            if (!bl2 && (object10 = downloadMultiListFragment.l) != null && (object10 = ((BaseQuickAdapter)object10).h0()) != null) {
                f.u((f)object10, false, n10, null);
            }
            if (bl2 = downloadMultiListFragment.H) {
                object10 = downloadMultiListFragment.l;
                if (object10 != null && (object10 = ((g)object10).F1()) != null) {
                    ((CopyOnWriteArrayList)object10).addAll(arrayList);
                }
                if ((object10 = downloadMultiListFragment.L) != null) {
                    n8 = downloadMultiListFragment.n;
                    long l8 = downloadMultiListFragment.I;
                    object2 = l8;
                    object10.x(n8, (Long)object2);
                }
            }
            if (n11) {
                this.k1();
            }
            return;
        }
        Object object5 = downloadMultiListFragment.l;
        if (object5 != null && (object5 = ((BaseQuickAdapter)object5).h0()) != null) {
            f.u((f)object5, false, n10, null);
        }
    }

    public final Integer Y0() {
        Object object;
        block4: {
            block2: {
                block3: {
                    object = this.l;
                    if (object == null || (object = ((BaseQuickAdapter)object).getData()) == null) break block2;
                    boolean bl = (object = ((Iterable)object).iterator()).hasNext();
                    if (!bl) break block3;
                    Object object2 = object.next();
                    int n8 = object.hasNext();
                    if (n8 != 0) {
                        boolean bl2;
                        Object object3 = object2;
                        object3 = (DownloadBean)object2;
                        n8 = ((DownloadBean)object3).getResolution();
                        do {
                            Object e9 = object.next();
                            Object object4 = e9;
                            object4 = (DownloadBean)e9;
                            int n9 = ((DownloadBean)object4).getResolution();
                            if (n8 >= n9) continue;
                            object2 = e9;
                            n8 = n9;
                        } while (bl2 = object.hasNext());
                    }
                    object2 = (DownloadBean)object2;
                    if (object2 == null) break block2;
                    int n10 = ((DownloadBean)object2).getResolution();
                    object = n10;
                    break block4;
                }
                object = new NoSuchElementException();
                throw object;
            }
            boolean bl = false;
            object = null;
        }
        return object;
    }

    public z Z0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = py.z.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public final boolean b1() {
        boolean bl;
        Object object = new Object[]{};
        Object object2 = IMemberApi.class;
        if ((object = (IMemberApi)TheRouter.d(object2, (Object[])object)) != null) {
            bl = object.B();
        } else {
            bl = false;
            object = null;
        }
        object2 = this.l;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            boolean bl2;
            object2 = ((Iterable)object2).iterator();
            while (bl2 = object2.hasNext()) {
                boolean bl3;
                Object object3 = (DownloadBean)object2.next();
                if (!bl || (object3 = ((DownloadBean)object3).getRequireMemberType()) == null || (bl2 = ((Integer)object3).intValue()) != (bl3 = true)) continue;
                return bl3;
            }
        }
        return false;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public final boolean i1() {
        return this.H;
    }

    public void initListener() {
    }

    public void initViewData() {
        this.initView();
    }

    public void initViewModel() {
        ArrayList arrayList;
        boolean bl = this.o;
        if (bl) {
            this.startLoading();
        }
        Object object = this.getParentFragment();
        Object object2 = DownloadResourcesDetectorViewModel.class;
        if (object != null) {
            arrayList = new ArrayList((androidx.lifecycle.y0)object);
            object = (DownloadResourcesDetectorViewModel)((v0)((Object)arrayList)).a((Class)object2);
            if ((arrayList = (ResourcesSeasonList)((DownloadResourcesDetectorViewModel)object).y().f()) != null) {
                arrayList = ((ResourcesSeasonList)((Object)arrayList)).getSeasons();
                this.U0(arrayList);
            }
            this.E0((DownloadResourcesDetectorViewModel)object);
        } else {
            object = this.M;
            this.U0((List)object);
        }
        object = new v0(this);
        object = (DownloadResourcesDetectorViewModel)((v0)object).a((Class)object2);
        object2 = ((DownloadResourcesDetectorViewModel)object).s();
        arrayList = new ArrayList(this);
        DownloadMultiListFragment$c downloadMultiListFragment$c = new DownloadMultiListFragment$c((Function1)((Object)arrayList));
        ((LiveData)object2).j(this, downloadMultiListFragment$c);
        this.w = object;
        this.loadData();
        object = this.L;
        if (object != null) {
            int n8 = this.n;
            arrayList = new ArrayList();
            downloadMultiListFragment$c = null;
            object.k(n8, arrayList, false);
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return true;
    }

    public final boolean j1() {
        int n8;
        int n9 = this.J;
        Object object = this.l;
        boolean bl = false;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        if (n9 < n8 && (n9 = (int)(this.h1() ? 1 : 0)) == 0) {
            bl = true;
        }
        return bl;
    }

    public final void l1(boolean bl) {
        int n8;
        int n9 = this.J;
        Object object = this.l;
        int n10 = 0;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        if (n9 >= n8) {
            return;
        }
        a$a a$a = lg.a.a;
        String string2 = this.getTAG();
        Intrinsics.g(string2, "<get-TAG>(...)");
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("selectAll click, selectAll = ");
        ((StringBuilder)object2).append(bl);
        object = " ";
        ((StringBuilder)object2).append((String)object);
        String string3 = ((StringBuilder)object2).toString();
        int n11 = 4;
        a$a.f(a$a, string2, string3, false, n11, null);
        this.H = bl;
        object2 = this.l;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            n10 = object2.size();
        }
        if (n10 > (n9 = 30)) {
            this.m1(bl);
        } else {
            this.n1(bl);
        }
    }

    public void onCreate(Bundle object) {
        String string2;
        String string3;
        Object object2;
        int n8;
        String string4;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        int n9 = 0;
        Object object3 = null;
        if (object != null) {
            string4 = "extra_resolution";
            n8 = ((BaseBundle)object).getInt(string4);
        } else {
            n8 = 0;
            object = null;
        }
        this.m = n8;
        object = this.getArguments();
        if (object != null) {
            string4 = "extra_resolution_position";
            n8 = ((BaseBundle)object).getInt(string4);
        } else {
            n8 = 0;
            object = null;
        }
        this.n = n8;
        object = this.getArguments();
        int n10 = 1;
        if (object != null) {
            object2 = "extra_resolution_is_show_loading";
            n8 = ((BaseBundle)object).getBoolean((String)object2) ? 1 : 0;
        } else {
            n8 = n10;
        }
        this.o = n8;
        object = this.getArguments();
        object2 = "";
        if (object == null || (object = ((BaseBundle)object).getString(string3 = "extra_page_from")) == null) {
            object = object2;
        }
        this.p = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string3 = "extra_last_page_from")) == null) {
            object = object2;
        }
        this.q = object;
        object = this.getArguments();
        string3 = null;
        if (object != null) {
            string2 = "extra_subject";
            object = ((Bundle)object).getSerializable(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.x = object = (Subject)object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "extra_ops")) == null) {
            object = object2;
        }
        this.z = object;
        object = this.getArguments();
        if (object != null && (object = ((BaseBundle)object).getString(string2 = "extra_target_resource_id")) != null) {
            object2 = object;
        }
        this.A = object2;
        object = this.getArguments();
        if (object != null) {
            object2 = "extra_show_premium_if_need";
            n8 = ((BaseBundle)object).getBoolean((String)object2) ? 1 : 0;
        } else {
            n8 = 0;
            object = null;
        }
        this.r = n8;
        object = this.getArguments();
        if (object != null) {
            object2 = "extra_season";
            n8 = ((BaseBundle)object).getInt((String)object2);
        } else {
            n8 = 0;
            object = null;
        }
        this.s = n8;
        object = this.getArguments();
        if (object != null) {
            object2 = "extra_series_position";
            n8 = ((BaseBundle)object).getInt((String)object2);
        } else {
            n8 = 0;
            object = null;
        }
        this.t = n8;
        object = this.getArguments();
        if (object != null) {
            object3 = "extra_ep_index";
            n9 = ((BaseBundle)object).getInt((String)object3);
        }
        this.u = n9;
        this.E = n9 = (n9 + n10) * 50;
        object = this.getLogViewConfig();
        if (object != null && (object = ((b)object).g()) != null) {
            object3 = "page_from";
            string4 = this.p;
            object.put(object3, string4);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((b)object).g()) != null) {
            object3 = "last_page_from";
            string4 = this.q;
            object.put(object3, string4);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((b)object).g()) != null) {
            object3 = this.x;
            if (object3 != null) {
                string3 = ((Subject)object3).getSubjectId();
            }
            object3 = "subject_id";
            object.put(object3, string3);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((b)object).g()) != null) {
            object3 = "ops";
            string4 = this.z;
            object.put(object3, string4);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((b)object).g()) != null) {
            object3 = "type";
            string4 = "2";
            object.put(object3, string4);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.L = null;
        kotlinx.coroutines.o0.d(this.K, null, 1, null);
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        if (!bl) {
            Object object;
            boolean bl2;
            int n8;
            Iterator iterator = lg.a.a;
            String string2 = this.getTAG();
            Object object2 = "<get-TAG>(...)";
            Intrinsics.g(string2, (String)object2);
            Object object3 = this.s0();
            Integer n9 = null;
            if (object3 != null && (object3 = ((DownloadResourcesDetectorViewModel)object3).A()) != null && (object3 = (List)((LiveData)object3).f()) != null) {
                n8 = object3.size();
                object3 = n8;
            } else {
                n8 = 0;
                object3 = null;
            }
            Object object4 = new StringBuilder();
            Object object5 = "--onHiddenChanged, size:";
            ((StringBuilder)object4).append((String)object5);
            ((StringBuilder)object4).append(object3);
            object3 = ((StringBuilder)object4).toString();
            int n10 = 4;
            boolean bl3 = false;
            Object object6 = null;
            int n11 = 0;
            object4 = null;
            a$a.f((a$a)((Object)iterator), string2, (String)object3, false, n10, null);
            iterator = this.s0();
            if (iterator != null && (iterator = ((DownloadResourcesDetectorViewModel)((Object)iterator)).A()) != null) {
                iterator = (List)((LiveData)((Object)iterator)).f();
            } else {
                bl2 = false;
                iterator = null;
            }
            iterator = (Collection)((Object)iterator);
            boolean bl4 = true;
            n8 = 0;
            object3 = null;
            if (iterator != null && !(bl2 = iterator.isEmpty()) && (iterator = this.l) != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
                iterator = ((Iterable)((Object)iterator)).iterator();
                while ((n11 = iterator.hasNext()) != 0) {
                    boolean bl5;
                    block17: {
                        boolean bl6;
                        object4 = (DownloadBean)iterator.next();
                        object5 = this.s0();
                        if (object5 != null && (object5 = ((DownloadResourcesDetectorViewModel)object5).A()) != null) {
                            object5 = (List)((LiveData)object5).f();
                        } else {
                            bl5 = false;
                            object5 = null;
                        }
                        Intrinsics.e(object5);
                        object5 = object5.iterator();
                        while (bl6 = object5.hasNext()) {
                            object6 = (String)object5.next();
                            object = ((DownloadBean)object4).getEpName();
                            bl6 = Intrinsics.c(object, object6);
                            if (!bl6) continue;
                            bl5 = bl4;
                            break block17;
                        }
                        bl5 = false;
                        object5 = null;
                    }
                    ((DownloadBean)object4).setCheck(bl5);
                    object6 = this.l;
                    if (object6 == null) continue;
                    ((g)object6).C1((DownloadBean)object4, bl5);
                }
            }
            if ((iterator = this.l) != null) {
                ((RecyclerView$Adapter)((Object)iterator)).notifyDataSetChanged();
            }
            this.k1();
            iterator = this.l;
            if (iterator != null && (iterator = ((g)((Object)iterator)).F1()) != null) {
                object = lg.a.a;
                String string3 = this.getTAG();
                Intrinsics.g(string3, (String)object2);
                int n12 = this.n;
                object4 = this.l;
                if (object4 != null && (object4 = ((g)object4).F1()) != null) {
                    n11 = ((CopyOnWriteArrayList)object4).size();
                    object4 = n11;
                } else {
                    n11 = 0;
                    object4 = null;
                }
                int n13 = this.J;
                object6 = this.l;
                if (object6 != null && (object6 = ((BaseQuickAdapter)object6).getData()) != null) {
                    int n14 = object6.size();
                    n9 = n14;
                }
                object6 = new StringBuilder();
                ((StringBuilder)object6).append("onHiddenChanged, resolutionTabPosition = ");
                ((StringBuilder)object6).append(n12);
                ((StringBuilder)object6).append(",checkedSize = ");
                ((StringBuilder)object6).append(object4);
                ((StringBuilder)object6).append(",unableSize = ");
                ((StringBuilder)object6).append(n13);
                ((StringBuilder)object6).append(", dataSize = ");
                ((StringBuilder)object6).append(n9);
                String string4 = ((StringBuilder)object6).toString();
                int n15 = 4;
                a$a.v((a$a)object, string3, string4, false, n15, null);
                object2 = this.L;
                if (object2 != null) {
                    n11 = this.n;
                    int n16 = ((CopyOnWriteArrayList)((Object)iterator)).size();
                    int n17 = this.J;
                    int n18 = n16 + n17;
                    object6 = this.l;
                    Intrinsics.e(object6);
                    object6 = ((BaseQuickAdapter)object6).getData();
                    int n19 = object6.size();
                    if (n18 != n19) {
                        bl4 = false;
                        string2 = null;
                    }
                    object2.k(n11, (List)((Object)iterator), bl4);
                }
            }
        }
    }

    public final void p1(List list2) {
        this.M = list2;
    }

    public final void q1(ny.c c9) {
        Intrinsics.h(c9, "control");
        this.L = c9;
    }

    public void retryLoadData() {
        int n8;
        Object object = this.l;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (n8 = object.size()) == 0) {
            this.startLoading();
            this.loadData();
        }
    }
}

