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
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.tn.lib.view.DefaultView;
import com.tn.lib.view.DefaultView$DefaultViewStyle;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.R$string;
import com.transsion.memberapi.IMemberApi;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.adapter.g;
import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.fragment.DownloadReDetectorBaseFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment$a;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment$b;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment$c;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1;
import com.transsnet.downloader.fragment.a2;
import com.transsnet.downloader.fragment.u1;
import com.transsnet.downloader.fragment.v1;
import com.transsnet.downloader.fragment.w1;
import com.transsnet.downloader.fragment.x1;
import com.transsnet.downloader.fragment.y1;
import com.transsnet.downloader.fragment.z1;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import com.transsnet.downloader.widget.DownloadResLoadMoreView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import nh.m;
import oh.b;
import py.z;
import q6.a;
import r6.f;
import uh.b$a;

public class DownloadReDetectorGroupFragment
extends DownloadReDetectorBaseFragment {
    public static final DownloadReDetectorGroupFragment$a T;
    private String A;
    private int B;
    private int C;
    private int D;
    private int E;
    private int F;
    private int G;
    private String H;
    private String I;
    private int J;
    private boolean K;
    private long L;
    private String M;
    private int N;
    private final n0 O;
    private Function2 P;
    private Function1 Q;
    private Function1 R;
    private Function1 S;
    private g l;
    private int m;
    private int n;
    private boolean o;
    private String p;
    private String q;
    private boolean r;
    private int s;
    private int t;
    private boolean u;
    private DownloadResourcesDetectorViewModel v;
    private Subject w;
    private String x;
    private String y;
    private String z;

    static {
        DownloadReDetectorGroupFragment$a downloadReDetectorGroupFragment$a;
        T = downloadReDetectorGroupFragment$a = new DownloadReDetectorGroupFragment$a(null);
    }

    public DownloadReDetectorGroupFragment() {
        n0 n02;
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
        this.H = "PAGE";
        this.I = "1";
        this.J = 20;
        this.M = string2;
        this.O = n02 = o0.a(y0.b());
    }

    public static /* synthetic */ void H0(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, DefaultView defaultView, View view) {
        DownloadReDetectorGroupFragment.X0(downloadReDetectorGroupFragment, defaultView, view);
    }

    public static /* synthetic */ boolean I0(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment) {
        return DownloadReDetectorGroupFragment.f1(downloadReDetectorGroupFragment);
    }

    public static /* synthetic */ Unit J0(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, DownloadListBean downloadListBean) {
        return DownloadReDetectorGroupFragment.i1(downloadReDetectorGroupFragment, downloadListBean);
    }

    public static /* synthetic */ void K0(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, View view) {
        DownloadReDetectorGroupFragment.w1(downloadReDetectorGroupFragment, view);
    }

    public static /* synthetic */ void L0(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, g g9) {
        DownloadReDetectorGroupFragment.g1(downloadReDetectorGroupFragment, g9);
    }

    public static /* synthetic */ Unit M0(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, long l8, boolean bl) {
        return DownloadReDetectorGroupFragment.e1(downloadReDetectorGroupFragment, l8, bl);
    }

    public static /* synthetic */ void N0(g g9) {
        DownloadReDetectorGroupFragment.h1(g9);
    }

    public static final /* synthetic */ Function2 O0(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment) {
        return downloadReDetectorGroupFragment.P;
    }

    public static final /* synthetic */ String P0(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment) {
        return downloadReDetectorGroupFragment.M;
    }

    public static final /* synthetic */ Function1 Q0(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment) {
        return downloadReDetectorGroupFragment.Q;
    }

    public static final /* synthetic */ g R0(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment) {
        return downloadReDetectorGroupFragment.l;
    }

    public static final /* synthetic */ Function1 S0(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment) {
        return downloadReDetectorGroupFragment.S;
    }

    public static final /* synthetic */ int T0(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment) {
        return downloadReDetectorGroupFragment.N;
    }

    public static final /* synthetic */ void U0(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment) {
        downloadReDetectorGroupFragment.q1();
    }

    public static final /* synthetic */ void V0(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, String string2) {
        downloadReDetectorGroupFragment.M = string2;
    }

    public static final /* synthetic */ void W0(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, long l8) {
        downloadReDetectorGroupFragment.L = l8;
    }

    private static final void X0(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, DefaultView defaultView, View view) {
        downloadReDetectorGroupFragment.startLoading();
        downloadReDetectorGroupFragment.loadData();
        defaultView.setVisibility(8);
    }

    private final int Y0() {
        int n8 = this.E;
        int n9 = this.D;
        n8 = RangesKt.i(n8, n9);
        return RangesKt.i(this.F + 19, n8);
    }

    private final int Z0() {
        int n8 = this.E;
        int n9 = this.D;
        n8 = RangesKt.i(n8, n9);
        return RangesKt.i(this.B + 19, n8);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean c1(DownloadListBean serializable) {
        Object object = this.H;
        String string2 = "POSITION";
        boolean bl = Intrinsics.c(object, string2);
        int n8 = 0;
        int n9 = 1;
        if (bl) {
            int n10;
            this.B = n10 = this.C + n9;
            this.C = n10 = this.Z0();
            int n11 = this.B;
            if (n11 >= n10) return n8 != 0;
            return n9 != 0;
        }
        string2 = "EPISODE";
        int n12 = Intrinsics.c(object, string2);
        if (n12 != 0) {
            int n13;
            this.F = n12 = this.G + n9;
            this.G = n12 = this.Y0();
            if ((serializable = ((DownloadListBean)serializable).getPager()) != null && (serializable = ((Pager)serializable).getHasMore()) != null) {
                n13 = ((Boolean)serializable).booleanValue();
            } else {
                n13 = 0;
                serializable = null;
            }
            if (n13 == 0) return n8 != 0;
            n13 = this.F;
            n12 = this.G;
            if (n13 >= n12) return n8 != 0;
            return n9 != 0;
        }
        object = ((DownloadListBean)serializable).getPager();
        if (object == null || (object = ((Pager)object).getNextPage()) == null) {
            object = "1";
        }
        this.I = object;
        if ((serializable = ((DownloadListBean)serializable).getPager()) == null) return n8 != 0;
        if ((serializable = ((Pager)serializable).getHasMore()) == null) return n8 != 0;
        return (boolean)((Boolean)serializable).booleanValue();
    }

    private static final Unit e1(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, long l8, boolean bl) {
        downloadReDetectorGroupFragment.q1();
        downloadReDetectorGroupFragment.m1();
        return Unit.a;
    }

    private static final boolean f1(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment) {
        return downloadReDetectorGroupFragment.u;
    }

    private static final void g1(DownloadReDetectorGroupFragment object, g g9) {
        Object object2 = nh.m.a;
        boolean n8 = ((m)object2).e();
        if (n8) {
            super.loadData();
        } else {
            object = uh.b.a;
            int n9 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n9);
            object = g9.getRecyclerView();
            object2 = new z1(g9);
            long l8 = 500L;
            ((View)object).postDelayed((Runnable)object2, l8);
        }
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
        object = new a2(this, defaultView);
        defaultView.setBtnClickListener((View.OnClickListener)object);
        defaultView.setVisibility(0);
        return defaultView;
    }

    private static final void h1(g g9) {
        g9.h0().v();
    }

    private final void hideLoading() {
        Function1 function1 = this.R;
        if (function1 != null) {
            Boolean bl = Boolean.FALSE;
            function1.invoke(bl);
        }
    }

    private static final Unit i1(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, DownloadListBean downloadListBean) {
        Object object;
        Object object2 = downloadReDetectorGroupFragment;
        downloadReDetectorGroupFragment.hideLoading();
        boolean bl = false;
        Object object3 = null;
        if (downloadListBean == null) {
            int n8;
            Object object4 = downloadReDetectorGroupFragment.l;
            if (object4 != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null && (n8 = object4.size()) == 0) {
                object3 = nh.m.a;
                bl = ((m)object3).e();
                if (bl) {
                    downloadReDetectorGroupFragment.showEmpty();
                }
            } else {
                object4 = ((DownloadReDetectorGroupFragment)object2).l;
                int n9 = 1;
                if (object4 != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null && (n8 = (int)(((f)object4).r() ? 1 : 0)) == n9 && (object4 = ((DownloadReDetectorGroupFragment)object2).l) != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null) {
                    ((f)object4).v();
                }
                if ((object2 = ((DownloadReDetectorGroupFragment)object2).l) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                    n8 = 0;
                    object4 = null;
                    f.u((f)object2, false, n9, null);
                }
            }
            return Unit.a;
        }
        boolean bl2 = downloadReDetectorGroupFragment.c1(downloadListBean);
        Object object5 = lg.a.a;
        CharSequence charSequence = downloadReDetectorGroupFragment.getTAG();
        Intrinsics.g(charSequence, "<get-TAG>(...)");
        Object object6 = downloadListBean.getItems();
        if (object6 != null) {
            int n10 = object6.size();
            object6 = n10;
        } else {
            boolean bl3 = false;
            object6 = null;
        }
        Object object7 = ((DownloadReDetectorGroupFragment)object2).H;
        int n11 = ((DownloadReDetectorGroupFragment)object2).B;
        int n12 = ((DownloadReDetectorGroupFragment)object2).C;
        int n13 = ((DownloadReDetectorGroupFragment)object2).F;
        int n14 = ((DownloadReDetectorGroupFragment)object2).G;
        CharSequence charSequence2 = new StringBuilder();
        charSequence2.append("get data from  net, size: ");
        charSequence2.append(object6);
        charSequence2.append(",loadType:");
        charSequence2.append((String)object7);
        charSequence2.append(",hasMore:");
        charSequence2.append(bl2);
        charSequence2.append(",start:");
        charSequence2.append(n11);
        charSequence2.append(",end:");
        charSequence2.append(n12);
        charSequence2.append(", startEp:");
        charSequence2.append(n13);
        charSequence2.append(",endEp:");
        charSequence2.append(n14);
        object6 = charSequence2.toString();
        object6 = new String[]{object6};
        n11 = 4;
        n12 = 0;
        a$a.r((a$a)object5, (String)charSequence, object6, false, n11, null);
        object5 = downloadListBean.getSubjectId();
        charSequence = new StringBuilder();
        object6 = "initViewModel#resDataLiveData: subjectId:";
        ((StringBuilder)charSequence).append((String)object6);
        ((StringBuilder)charSequence).append((String)object5);
        object7 = DownloadUtil.a;
        Subject subject = ((DownloadReDetectorGroupFragment)object2).w;
        String string2 = ((DownloadReDetectorGroupFragment)object2).y;
        String string3 = ((DownloadReDetectorGroupFragment)object2).p;
        charSequence2 = ((DownloadReDetectorGroupFragment)object2).q;
        String string4 = ((DownloadReDetectorGroupFragment)object2).z;
        object5 = downloadListBean.getSubjectTitle();
        if (object5 == null) {
            object5 = ((DownloadReDetectorGroupFragment)object2).w;
            if (object5 != null) {
                object3 = ((Subject)object5).getTitle();
            }
            if (object3 == null) {
                object3 = "";
            }
            object = object3;
        } else {
            object = object5;
        }
        object3 = DownloadUtil.y((DownloadUtil)object7, downloadListBean, subject, string2, string3, (String)charSequence2, string4, (String)object, null, 128, null);
        super.y1((List)object3, bl2);
        return Unit.a;
    }

    private final void initView() {
        boolean bl;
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
        String string3 = this.x;
        object = this.w;
        if (object != null) {
            object = ((Subject)object).getSubjectType();
        } else {
            bl = false;
            object = null;
        }
        bl = this.r;
        Boolean bl2 = bl;
        u1 u12 = new u1(this);
        object3 = new g(n8, arrayList, string2, string3, (Integer)object, bl2, u12);
        object = this.w;
        if (object == null) {
            object = ((BaseQuickAdapter)object3).h0();
            boolean bl3 = false;
            object2 = null;
            ((f)object).z(false);
            object = ((BaseQuickAdapter)object3).h0();
            ((f)object).y(false);
        } else {
            object = ((BaseQuickAdapter)object3).h0();
            object2 = new DownloadResLoadMoreView();
            ((f)object).C((a)object2);
            object = ((BaseQuickAdapter)object3).h0();
            int n9 = 1;
            ((f)object).z(n9 != 0);
            ((BaseQuickAdapter)object3).h0().y(n9 != 0);
            object = ((BaseQuickAdapter)object3).h0();
            n9 = 2;
            ((f)object).E(n9);
            object = ((BaseQuickAdapter)object3).h0();
            object2 = new v1(this, (g)object3);
            ((f)object).D((p6.f)object2);
        }
        object = new DownloadReDetectorGroupFragment$b();
        ((BaseQuickAdapter)object3).R0((DiffUtil$e)object);
        this.l = object3;
        object3 = (z)this.getMViewBinding();
        if (object3 != null && (object3 = ((z)object3).d) != null) {
            object = this.l;
            ((RecyclerView)object3).setAdapter((RecyclerView$Adapter)object);
        }
        if ((object3 = this.l) != null) {
            object = new w1(this);
            ((g)object3).N1((Function2)object);
        }
    }

    private final boolean j1() {
        boolean bl;
        boolean bl2;
        Object object = this.l;
        boolean bl3 = false;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null && (bl2 = ((f)object).r()) == (bl = true)) {
            bl3 = bl;
        }
        return bl3;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void loadData() {
        Object object;
        Object object2;
        Object object3;
        DownloadReDetectorGroupFragment downloadReDetectorGroupFragment;
        block13: {
            int n8;
            int n9;
            block15: {
                block14: {
                    int n10;
                    downloadReDetectorGroupFragment = this;
                    object3 = nh.m.a;
                    n9 = ((m)object3).e();
                    if (n9 == 0) {
                        this.showNotNetError();
                        return;
                    }
                    object3 = (z)this.getMViewBinding();
                    if (object3 != null && (object3 = ((z)object3).c) != null) {
                        n10 = 8;
                        ((View)object3).setVisibility(n10);
                    }
                    n9 = downloadReDetectorGroupFragment.s;
                    n10 = 0;
                    object2 = null;
                    if (n9 == 0) break block13;
                    object3 = downloadReDetectorGroupFragment.w;
                    if (object3 == null) break block14;
                    object3 = ((Subject)object3).getSubjectType();
                    object = SubjectType.TV;
                    n8 = ((SubjectType)((Object)object)).getValue();
                    if (object3 != null && (n9 = ((Integer)object3).intValue()) == n8) break block15;
                }
                if ((object3 = downloadReDetectorGroupFragment.w) == null) break block13;
                object3 = ((Subject)object3).getSubjectType();
                object = SubjectType.EDUCATION;
                n8 = ((SubjectType)((Object)object)).getValue();
                if (object3 == null || (n9 = ((Integer)object3).intValue()) != n8) break block13;
            }
            if ((n9 = downloadReDetectorGroupFragment.C) < (n8 = downloadReDetectorGroupFragment.B)) {
                downloadReDetectorGroupFragment.C = ++n8;
            }
            if ((n9 = downloadReDetectorGroupFragment.D) > (n8 = 50)) {
                DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel = downloadReDetectorGroupFragment.v;
                if (downloadResourcesDetectorViewModel != null) {
                    String string2 = downloadReDetectorGroupFragment.x;
                    object3 = downloadReDetectorGroupFragment.w;
                    if (object3 != null) {
                        object2 = ((Subject)object3).getTitle();
                    }
                    int n11 = downloadReDetectorGroupFragment.s;
                    int n12 = downloadReDetectorGroupFragment.F;
                    int n13 = downloadReDetectorGroupFragment.G;
                    int n14 = downloadReDetectorGroupFragment.m;
                    int n15 = 120;
                    int n16 = 2;
                    boolean bl = false;
                    boolean bl2 = false;
                    DownloadResourcesDetectorViewModel.k(downloadResourcesDetectorViewModel, string2, (String)object2, n16, null, 0, 0, 0, n11, n12, n13, n14, n15, null);
                }
                object3 = "EPISODE";
            } else {
                object3 = downloadReDetectorGroupFragment.v;
                if (object3 != null) {
                    object = downloadReDetectorGroupFragment.x;
                    Object object4 = downloadReDetectorGroupFragment.w;
                    if (object4 != null) {
                        object2 = ((Subject)object4).getTitle();
                    }
                    object4 = object2;
                    int n17 = downloadReDetectorGroupFragment.B;
                    int n18 = downloadReDetectorGroupFragment.C;
                    int n19 = downloadReDetectorGroupFragment.m;
                    int n20 = 920;
                    boolean bl = false;
                    int n21 = 1;
                    boolean bl3 = false;
                    Object var19_36 = null;
                    boolean bl4 = false;
                    object2 = object3;
                    DownloadResourcesDetectorViewModel.k((DownloadResourcesDetectorViewModel)object3, (String)object, (String)object4, n21, null, 0, n17, n18, 0, 0, 0, n19, n20, null);
                }
                object3 = "POSITION";
            }
            downloadReDetectorGroupFragment.H = object3;
            return;
        }
        downloadReDetectorGroupFragment.H = object3 = "PAGE";
        object = downloadReDetectorGroupFragment.v;
        if (object == null) return;
        String string3 = downloadReDetectorGroupFragment.x;
        object3 = downloadReDetectorGroupFragment.w;
        if (object3 != null) {
            object2 = ((Subject)object3).getTitle();
        }
        String string4 = object2;
        String string5 = downloadReDetectorGroupFragment.I;
        int n22 = downloadReDetectorGroupFragment.J;
        int n23 = downloadReDetectorGroupFragment.m;
        int n24 = 992;
        boolean bl = false;
        boolean bl5 = false;
        boolean bl6 = false;
        boolean bl7 = false;
        DownloadResourcesDetectorViewModel.k((DownloadResourcesDetectorViewModel)object, string3, (String)object2, 0, string5, n22, 0, 0, 0, 0, 0, n23, n24, null);
    }

    private final void m1() {
        Function2 function2;
        Object object = this.l;
        if (object != null && (object = ((g)object).F1()) != null && (function2 = this.P) != null) {
            Boolean bl;
            int n8 = ((CopyOnWriteArrayList)object).size();
            int n9 = this.N;
            n8 += n9;
            Object object2 = this.l;
            Intrinsics.e(object2);
            object2 = ((BaseQuickAdapter)object2).getData();
            n9 = object2.size();
            if (n8 == n9) {
                n8 = 1;
            } else {
                n8 = 0;
                bl = null;
            }
            bl = n8 != 0;
            function2.invoke(object, bl);
        }
    }

    private final void o1(boolean bl) {
        Object object = this.S;
        if (object != null) {
            Boolean bl2 = Boolean.TRUE;
            object.invoke(bl2);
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
        object = this.O;
        DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1 downloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1 = new DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1(arrayList, this, bl, n8, null);
        i.d((n0)object, null, null, downloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1, 3, null);
    }

    private final void p1(boolean bl) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Object object5 = this.l;
        if (object5 != null && (object5 = ((g)object5).F1()) != null) {
            ((CopyOnWriteArrayList)object5).clear();
        }
        object5 = this.l;
        long l8 = 0L;
        if (object5 != null && (object5 = ((BaseQuickAdapter)object5).getData()) != null) {
            boolean bl2;
            object5 = ((Iterable)object5).iterator();
            long l9 = l8;
            while (bl2 = object5.hasNext()) {
                object4 = (DownloadBean)object5.next();
                ((DownloadBean)object4).setCheck(bl);
                boolean bl3 = this.K;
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
        if ((object5 = this.l) != null) {
            ((RecyclerView$Adapter)object5).notifyDataSetChanged();
        }
        this.L = l8;
        boolean bl4 = true;
        int n8 = 0;
        Object object6 = null;
        if (bl) {
            this.M = object2 = b.a(l8, bl4 ? 1 : 0);
            object = this.Q;
            if (object != null) {
                object.invoke(object2);
            }
        } else {
            object2 = this.Q;
            if (object2 != null) {
                object2.invoke(null);
            }
        }
        if ((object2 = this.l) != null && (object2 = ((g)object2).F1()) != null) {
            a$a a$a = lg.a.a;
            object4 = this.getTAG();
            Intrinsics.g(object4, "<get-TAG>(...)");
            object = this.l;
            if (object != null && (object = ((g)object).F1()) != null) {
                int n9 = ((CopyOnWriteArrayList)object).size();
                object = n9;
            } else {
                boolean bl5 = false;
                object = null;
            }
            int n10 = this.N;
            object3 = this.l;
            if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
                n8 = object3.size();
                object6 = n8;
            }
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("selectAllWithSizeLessThan30,checkedSize = ");
            ((StringBuilder)object3).append(object);
            ((StringBuilder)object3).append(",unableSize = ");
            ((StringBuilder)object3).append(n10);
            ((StringBuilder)object3).append(", dataSize = ");
            ((StringBuilder)object3).append(object6);
            object3 = ((StringBuilder)object3).toString();
            int n11 = 4;
            a$a.v(a$a, (String)object4, (String)object3, false, n11, null);
            this.q1();
            object = this.P;
            if (object != null) {
                n10 = ((CopyOnWriteArrayList)object2).size();
                n8 = this.N;
                n10 += n8;
                object6 = this.l;
                Intrinsics.e(object6);
                object6 = ((BaseQuickAdapter)object6).getData();
                n8 = object6.size();
                if (n10 != n8) {
                    bl4 = false;
                    object5 = null;
                }
                object5 = bl4;
                object.invoke(object2, object5);
            }
        }
    }

    private final void q1() {
        Object object;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Object object2 = this.l;
        if (object2 != null && (object2 = ((g)object2).F1()) != null) {
            boolean bl;
            object2 = object2.iterator();
            while (bl = object2.hasNext()) {
                object = (DownloadBean)object2.next();
                boolean bl2 = ((DownloadBean)object).isUnable();
                if (bl2 || !(bl2 = ((DownloadBean)object).isSeries())) continue;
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
        x1 x12;
        this.hideLoading();
        Object object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).c) != null) {
            x12 = null;
            ((View)object).setVisibility(0);
        }
        if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).g) != null) {
            x12 = new x1(this);
            ((View)object).setOnClickListener(x12);
        }
    }

    private final void startLoading() {
        Function1 function1 = this.R;
        if (function1 != null) {
            Boolean bl = Boolean.TRUE;
            function1.invoke(bl);
        }
    }

    private static final void w1(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, View object) {
        object = nh.m.a;
        boolean bl = ((m)object).e();
        if (bl) {
            downloadReDetectorGroupFragment.startLoading();
            downloadReDetectorGroupFragment.loadData();
        }
    }

    private final void x1(DownloadBean object) {
        Object object2 = this.l;
        if (object2 != null && (object2 = ((g)object2).F1()) != null) {
            ((CopyOnWriteArrayList)object2).add(object);
            this.q1();
            object = this.P;
            if (object != null) {
                Boolean bl;
                int n8 = ((CopyOnWriteArrayList)object2).size();
                int n9 = this.N;
                n8 += n9;
                Object object3 = this.l;
                Intrinsics.e(object3);
                object3 = ((BaseQuickAdapter)object3).getData();
                n9 = object3.size();
                if (n8 == n9) {
                    n8 = 1;
                } else {
                    n8 = 0;
                    bl = null;
                }
                bl = n8 != 0;
                object.invoke(object2, bl);
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void y1(List var1_1, boolean var2_2) {
        block48: {
            var3_3 = this;
            var4_4 = var2_2;
            var5_5 = lg.a.a;
            var6_6 = this.getTAG();
            var7_7 = "<get-TAG>(...)";
            Intrinsics.g(var6_6, (String)var7_7);
            var8_8 = this.n;
            if (var1_1 != null) {
                var9_9 = var1_1.size();
                var10_10 = (int)var9_9;
            } else {
                var9_9 = false;
                var10_10 = null;
            }
            var11_11 = new StringBuilder();
            var11_11.append("updateList , TabPosition:");
            var11_11.append((int)var8_8);
            var11_11.append(", size:");
            var11_11.append(var10_10);
            var11_11.append(", hasMore:");
            var11_11.append(var4_4);
            var12_12 = var11_11.toString();
            var13_13 = 4 != 0;
            var14_14 = false;
            var15_15 = null;
            var9_9 = false;
            var10_10 = null;
            a$a.f((a$a)var5_5, var6_6, var12_12, false, (int)var13_13, null);
            var5_5 = var1_1;
            var5_5 = var1_1;
            var6_6 = null;
            var8_8 = true;
            if (var5_5 == null || (var16_16 = var5_5.isEmpty())) break block48;
            var5_5 = new ArrayList();
            var10_10 = var1_1.iterator();
            var13_13 = false;
            var11_11 = null;
            while (var14_14 = var10_10.hasNext()) {
                block47: {
                    var15_15 = (DownloadBean)var10_10.next();
                    var17_17 = DownloadEsHelper.m.a();
                    var18_18 = var15_15.getResourceId();
                    if (var18_18 == null) {
                        var18_18 = var15_15.getUrl();
                    }
                    var17_17 = var17_17.q((String)var18_18);
                    var19_19 = var3_3.K;
                    if (var19_19) {
                        if (var17_17 != null) {
                            var17_17.setCheck(var8_8);
                        }
                        var15_15.setCheck(var8_8);
                        var20_20 = var3_3.L;
                        var22_21 = var15_15.getSize();
                        var23_22 = var22_21 != null ? var22_21.longValue() : 0L;
                        var3_3.L = var20_20 += var23_22;
                    }
                    var19_19 = (var18_18 = var3_3.A) != null && (var18_18 = StringsKt.v((String)var18_18)) != null ? var18_18.intValue() : -2 != 0;
                    var25_23 = var17_17 == null ? var15_15 : var17_17;
                    var26_24 = var25_23.isSeries();
                    if (var26_24) ** GOTO lbl79
                    if (var13_13 || (var19_19 = (boolean)var25_23.isUnable())) ** GOTO lbl75
                    var18_18 = var3_3.A;
                    if (var18_18 != null && (var19_19 = var18_18.length())) {
                        var18_18 = var25_23.getResourceId();
                        var22_21 = var3_3.A;
                        var19_19 = Intrinsics.c(var18_18, var22_21);
                    } else {
                        var19_19 = var25_23.getResolution();
                        if (var19_19 == (var26_24 = (var22_21 = com.transsion.baselib.report.launch.b.a.b()).getInt(var27_25 = "download_last_resolution", var28_26 = 360))) lbl-1000:
                        // 2 sources

                        {
                            while (true) {
                                var19_19 = var8_8;
                                break block47;
                                break;
                            }
                        }
lbl75:
                        // 4 sources

                        while (true) {
                            var19_19 = false;
                            var18_18 = null;
                            break block47;
                            break;
                        }
lbl79:
                        // 1 sources

                        if ((var26_24 = var25_23.isUnable()) || !(var26_24 = Intrinsics.c(var22_21 = var25_23.getResourceId(), var27_25 = var3_3.A)) && ((var26_24 = var25_23.getEp()) != var19_19 || var19_19 <= false)) ** continue;
                        ** continue;
                    }
                }
                if (var19_19) {
                    var3_3.x1((DownloadBean)var15_15);
                    var25_23.setCheck(var8_8);
                    var13_13 = var8_8;
                }
                var15_15 = var15_15.getUploadBy();
                var25_23.setUploadBy((String)var15_15);
                var14_14 = var3_3.m;
                if (var14_14 > false) {
                    var25_23.setResolution((int)var14_14);
                }
                var5_5.add(var25_23);
                if (var17_17 != null && (var14_14 = (boolean)var17_17.isUnable()) == var8_8) {
                    var14_14 = var8_8;
                } else {
                    var14_14 = false;
                    var15_15 = null;
                }
                if (!var14_14) continue;
                var3_3.N = var14_14 = var3_3.N + var8_8;
                var17_17 = lg.a.a;
                var18_18 = this.getTAG();
                Intrinsics.g(var18_18, (String)var7_7);
                var14_14 = var3_3.n;
                var29_27 = var3_3.N;
                var22_21 = new StringBuilder();
                var27_25 = "tabPosition = ";
                var22_21.append(var27_25);
                var22_21.append((int)var14_14);
                var15_15 = ", unableSize plus = ";
                var22_21.append((String)var15_15);
                var22_21.append(var29_27);
                var25_23 = var22_21.toString();
                var30_28 = 4;
                var28_26 = 0;
                var26_24 = false;
                var22_21 = null;
                a$a.v((a$a)var17_17, (String)var18_18, (String)var25_23, false, var30_28, null);
            }
            var10_10 = (DownloadBean)CollectionsKt.k0((List)var5_5);
            if (!(var10_10 == null || (var14_14 = var10_10.isSeries()) || var13_13 || (var13_13 = (boolean)var10_10.isUnable()))) {
                var3_3.x1((DownloadBean)var10_10);
                var10_10.setCheck(var8_8);
            }
            var17_17 = lg.a.a;
            var18_18 = this.getTAG();
            Intrinsics.g(var18_18, (String)var7_7);
            var10_10 = this.s0();
            if (var10_10 != null && (var10_10 = var10_10.A()) != null && (var10_10 = (List)var10_10.f()) != null) {
                var9_9 = var10_10.size();
                var10_10 = (int)var9_9;
            } else {
                var9_9 = false;
                var10_10 = null;
            }
            var13_13 = var5_5.size();
            var15_15 = new StringBuilder();
            var7_7 = "--updateList, size:";
            var15_15.append((String)var7_7);
            var15_15.append(var10_10);
            var15_15.append("\uff0c newList size:");
            var15_15.append((int)var13_13);
            var25_23 = var15_15.toString();
            var30_28 = 4;
            var28_26 = 0;
            var26_24 = false;
            var22_21 = null;
            a$a.f((a$a)var17_17, (String)var18_18, (String)var25_23, false, var30_28, null);
            var10_10 = this.s0();
            if (var10_10 != null && (var10_10 = var10_10.A()) != null) {
                var10_10 = (List)var10_10.f();
            } else {
                var9_9 = false;
                var10_10 = null;
            }
            var10_10 = (Collection)var10_10;
            if (var10_10 != null && !(var9_9 = (boolean)var10_10.isEmpty())) {
                var9_9 = false;
                var10_10 = null;
            } else {
                var9_9 = var8_8;
            }
            if (!var9_9) {
                var10_10 = var5_5.iterator();
                var13_13 = false;
                var11_11 = null;
                while (var14_14 = (boolean)var10_10.hasNext()) {
                    var15_15 = (DownloadBean)var10_10.next();
                    var31_29 = var15_15.isSeries();
                    if (!var31_29 || (var7_7 = this.s0()) == null || (var7_7 = var7_7.A()) == null || (var7_7 = (List)var7_7.f()) == null) continue;
                    var7_7 = ((Iterable)var7_7).iterator();
                    while (var32_30 = (boolean)var7_7.hasNext()) {
                        var17_17 = (String)var7_7.next();
                        var18_18 = var15_15.getEpName();
                        var32_30 = Intrinsics.c(var18_18, var17_17);
                        if (!var32_30 || (var32_30 = (boolean)var15_15.isUnable())) continue;
                        var15_15.setCheck(var8_8);
                        var11_11 = var3_3.l;
                        if (var11_11 != null) {
                            var11_11.C1((DownloadBean)var15_15, var8_8);
                        }
                        var13_13 = var8_8;
                    }
                }
            } else {
                var13_13 = false;
                var11_11 = null;
            }
            if ((var10_10 = var3_3.l) != null) {
                var10_10.q((Collection)var5_5);
            }
            if ((var10_10 = var3_3.l) != null && (var10_10 = var10_10.getData()) != null) {
                var10_10 = ((Iterable)var10_10).iterator();
                var14_14 = false;
                var15_15 = null;
                while (var31_29 = var10_10.hasNext()) {
                    var7_7 = var10_10.next();
                    var32_30 = var14_14 + 1;
                    if (var14_14 < false) {
                        CollectionsKt.u();
                    }
                    var7_7 = (DownloadBean)var7_7;
                    var7_7.setIndex((int)var14_14);
                    var7_7.setResourcePosition((int)var32_30);
                    var14_14 = var32_30;
                }
            }
            if ((var10_10 = this.getLogViewConfig()) != null) {
                var10_10.k(var8_8);
            }
            if ((var10_10 = this.getLogViewConfig()) != null && (var10_10 = var10_10.g()) != null) {
                var14_14 = var5_5.size();
                var15_15 = String.valueOf((int)var14_14);
                var7_7 = "size";
                var10_10.put(var7_7, var15_15);
            }
            if ((var10_10 = var3_3.l) != null && (var10_10 = var10_10.h0()) != null && (var9_9 = (boolean)var10_10.r()) == var8_8) {
                var9_9 = var8_8;
            } else {
                var9_9 = false;
                var10_10 = null;
            }
            if (var9_9 && (var10_10 = var3_3.l) != null && (var10_10 = var10_10.h0()) != null) {
                var10_10.s();
            }
            if (!var4_4 && (var33_31 = var3_3.l) != null && (var33_31 = var33_31.h0()) != null) {
                f.u((f)var33_31, false, (int)var8_8, null);
            }
            if (var4_4 = var3_3.K) {
                var33_31 = var3_3.l;
                if (var33_31 != null && (var33_31 = var33_31.F1()) != null) {
                    var33_31.addAll(var5_5);
                }
                var34_35 = var3_3.L;
                var3_3.M = var33_31 = b.a(var34_35, (int)var8_8);
                var5_5 = var3_3.Q;
                if (var5_5 != null) {
                    var5_5.invoke(var33_31);
                }
            }
            if (var13_13) {
                this.m1();
            }
            return;
        }
        var5_5 = var3_3.H;
        var10_10 = "EPISODE";
        var16_16 = Intrinsics.c(var5_5, var10_10);
        if (var16_16) {
            if (var4_4 && (var5_5 = var3_3.l) != null && (var5_5 = var5_5.h0()) != null && (var16_16 = var5_5.r()) == var8_8) {
                var33_32 = var3_3.l;
                if (var33_32 != null && (var33_32 = var33_32.h0()) != null) {
                    var33_32.s();
                }
            } else if (!var4_4 && (var33_33 = var3_3.l) != null && (var33_33 = var33_33.h0()) != null) {
                f.u((f)var33_33, false, (int)var8_8, null);
            }
            return;
        }
        var33_34 = var3_3.l;
        if (var33_34 != null && (var33_34 = var33_34.h0()) != null) {
            f.u((f)var33_34, false, (int)var8_8, null);
        }
    }

    public final Integer a1() {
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

    public z b1(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = py.z.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public final boolean d1() {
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

    public void initListener() {
    }

    public void initViewData() {
        this.initView();
    }

    public void initViewModel() {
        Object object;
        Object object2;
        boolean bl = this.o;
        if (bl) {
            this.startLoading();
        }
        Object object3 = this.getParentFragment();
        ArrayList arrayList = DownloadResourcesDetectorViewModel.class;
        if (object3 != null && (object3 = ((Fragment)object3).getParentFragment()) != null) {
            object2 = new v0((androidx.lifecycle.y0)object3);
            object3 = (DownloadResourcesDetectorViewModel)((v0)object2).a((Class)((Object)arrayList));
            if ((object2 = (ResourcesSeasonList)((DownloadResourcesDetectorViewModel)object3).y().f()) != null) {
                int n8;
                object = ((ResourcesSeasonList)object2).getSeasons();
                int n9 = 0;
                String string2 = null;
                if (object != null) {
                    n8 = object.size();
                } else {
                    n8 = 0;
                    object = null;
                }
                int n10 = 1;
                if (n8 > n10) {
                    n9 = n10;
                }
                this.u = n9;
                if ((object2 = ((ResourcesSeasonList)object2).getSeasons()) != null) {
                    object = DownloadUtil.a;
                    n9 = this.s;
                    int n11 = this.m;
                    object2 = ((DownloadUtil)object).A((List)object2, n9, n11);
                    this.D = n8 = ((Number)((Pair)object2).getFirst()).intValue();
                    int n12 = ((Number)((Pair)object2).getSecond()).intValue();
                    n8 = this.t * 50;
                    this.B = n12 += n8;
                    this.C = n12 = this.Z0();
                    this.F = n12 = this.t * 50 + n10;
                    this.G = n12 = this.Y0();
                    object = lg.a.a;
                    string2 = this.getTAG();
                    Intrinsics.g(string2, "<get-TAG>(...)");
                    n12 = this.s;
                    n10 = this.t;
                    n11 = this.m;
                    int n13 = this.B;
                    int n14 = this.C;
                    int n15 = this.D;
                    int n16 = this.F;
                    int n17 = this.G;
                    StringBuilder stringBuilder = new StringBuilder();
                    String string3 = "initViewModel,season:";
                    stringBuilder.append(string3);
                    stringBuilder.append(n12);
                    stringBuilder.append(", epIndex:");
                    stringBuilder.append(n10);
                    stringBuilder.append(", resolution:");
                    stringBuilder.append(n11);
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
                    object2 = stringBuilder.toString();
                    String[] stringArray = new String[]{object2};
                    n13 = 4;
                    n14 = 0;
                    n11 = 0;
                    a$a.r((a$a)object, string2, stringArray, false, n13, null);
                }
            }
            this.E0((DownloadResourcesDetectorViewModel)object3);
        }
        object3 = new v0(this);
        object3 = (DownloadResourcesDetectorViewModel)((v0)object3).a((Class)((Object)arrayList));
        arrayList = ((DownloadResourcesDetectorViewModel)object3).s();
        object2 = new y1(this);
        object = new DownloadReDetectorGroupFragment$c((Function1)object2);
        ((LiveData)((Object)arrayList)).j(this, (c0)object);
        this.v = object3;
        this.loadData();
        object3 = this.P;
        if (object3 != null) {
            arrayList = new ArrayList();
            object2 = Boolean.FALSE;
            object3.invoke(arrayList, object2);
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return true;
    }

    public final boolean k1() {
        return this.K;
    }

    public final boolean l1() {
        int n8;
        int n9 = this.N;
        Object object = this.l;
        boolean bl = false;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        if (n9 < n8 && (n9 = (int)(this.j1() ? 1 : 0)) == 0) {
            bl = true;
        }
        return bl;
    }

    public final void n1(boolean bl) {
        int n8;
        int n9 = this.N;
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
        this.K = bl;
        object2 = this.l;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            n10 = object2.size();
        }
        if (n10 > (n9 = 30)) {
            this.o1(bl);
        } else {
            this.p1(bl);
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
        this.w = object = (Subject)object;
        object = this.getArguments();
        if (object != null) {
            string2 = "extra_subject_id";
            object = ((BaseBundle)object).getString(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.x = object;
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
            object3 = "extra_ep_index";
            n9 = ((BaseBundle)object).getInt((String)object3);
        }
        this.t = n9;
        this.E = n9 = (n9 + n10) * 50;
        object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            object3 = "page_from";
            string4 = this.p;
            object.put(object3, string4);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object3 = "last_page_from";
            string4 = this.q;
            object.put(object3, string4);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object3 = this.w;
            if (object3 != null) {
                string3 = ((Subject)object3).getSubjectId();
            }
            object3 = "subject_id";
            object.put(object3, string3);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object3 = "ops";
            string4 = this.z;
            object.put(object3, string4);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object3 = "type";
            string4 = "2";
            object.put(object3, string4);
        }
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        if (!bl) {
            Object object;
            boolean bl2;
            int n8;
            Iterator iterator = lg.a.a;
            Object object2 = this.getTAG();
            Object object3 = "<get-TAG>(...)";
            Intrinsics.g(object2, (String)object3);
            Object object4 = this.s0();
            Integer n9 = null;
            if (object4 != null && (object4 = ((DownloadResourcesDetectorViewModel)object4).A()) != null && (object4 = (List)((LiveData)object4).f()) != null) {
                n8 = object4.size();
                object4 = n8;
            } else {
                n8 = 0;
                object4 = null;
            }
            Object object5 = new StringBuilder();
            Object object6 = "--onHiddenChanged, size:";
            ((StringBuilder)object5).append((String)object6);
            ((StringBuilder)object5).append(object4);
            object4 = ((StringBuilder)object5).toString();
            int n10 = 4;
            int n11 = 0;
            Object object7 = null;
            boolean bl3 = false;
            object5 = null;
            a$a.f((a$a)((Object)iterator), (String)object2, (String)object4, false, n10, null);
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
            object4 = null;
            if (iterator != null && !(bl2 = iterator.isEmpty()) && (iterator = this.l) != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
                boolean bl5;
                iterator = ((Iterable)((Object)iterator)).iterator();
                while (bl5 = iterator.hasNext()) {
                    boolean bl6;
                    block17: {
                        object5 = (DownloadBean)iterator.next();
                        object6 = this.s0();
                        if (object6 != null && (object6 = ((DownloadResourcesDetectorViewModel)object6).A()) != null) {
                            object6 = (List)((LiveData)object6).f();
                        } else {
                            bl6 = false;
                            object6 = null;
                        }
                        Intrinsics.e(object6);
                        object6 = object6.iterator();
                        while ((n11 = object6.hasNext()) != 0) {
                            object7 = (String)object6.next();
                            object = ((DownloadBean)object5).getEpName();
                            n11 = Intrinsics.c(object, object7) ? 1 : 0;
                            if (n11 == 0 || (n11 = (int)(((DownloadBean)object5).isUnable() ? 1 : 0)) != 0) continue;
                            bl6 = bl4;
                            break block17;
                        }
                        bl6 = false;
                        object6 = null;
                    }
                    ((DownloadBean)object5).setCheck(bl6);
                    object7 = this.l;
                    if (object7 == null) continue;
                    ((g)object7).C1((DownloadBean)object5, bl6);
                }
            }
            if ((iterator = this.l) != null) {
                ((RecyclerView$Adapter)((Object)iterator)).notifyDataSetChanged();
            }
            this.m1();
            iterator = this.l;
            if (iterator != null && (iterator = ((g)((Object)iterator)).F1()) != null) {
                object = lg.a.a;
                String string2 = this.getTAG();
                Intrinsics.g(string2, (String)object3);
                int n12 = this.n;
                object5 = this.l;
                if (object5 != null && (object5 = ((g)object5).F1()) != null) {
                    int n13 = ((CopyOnWriteArrayList)object5).size();
                    object5 = n13;
                } else {
                    boolean bl7 = false;
                    object5 = null;
                }
                int n14 = this.N;
                object7 = this.l;
                if (object7 != null && (object7 = ((BaseQuickAdapter)object7).getData()) != null) {
                    n11 = object7.size();
                    n9 = n11;
                }
                object7 = new StringBuilder();
                ((StringBuilder)object7).append("onHiddenChanged, resolutionTabPosition = ");
                ((StringBuilder)object7).append(n12);
                ((StringBuilder)object7).append(",checkedSize = ");
                ((StringBuilder)object7).append(object5);
                ((StringBuilder)object7).append(",unableSize = ");
                ((StringBuilder)object7).append(n14);
                ((StringBuilder)object7).append(", dataSize = ");
                ((StringBuilder)object7).append(n9);
                String string3 = ((StringBuilder)object7).toString();
                int n15 = 4;
                a$a.v((a$a)object, string2, string3, false, n15, null);
                object3 = this.P;
                if (object3 != null) {
                    int n16 = ((CopyOnWriteArrayList)((Object)iterator)).size();
                    int n17 = this.N;
                    int n18 = n16 + n17;
                    object6 = this.l;
                    Intrinsics.e(object6);
                    object6 = ((BaseQuickAdapter)object6).getData();
                    int n19 = object6.size();
                    if (n18 != n19) {
                        bl4 = false;
                        object2 = null;
                    }
                    object2 = bl4;
                    object3.invoke(iterator, object2);
                }
            }
        }
    }

    public final void r1(Function2 function2) {
        Intrinsics.h(function2, "listener");
        this.P = function2;
    }

    public void retryLoadData() {
        int n8;
        Object object = this.l;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (n8 = object.size()) == 0) {
            this.startLoading();
            this.loadData();
        }
    }

    public final void s1(Function1 function1) {
        Intrinsics.h(function1, "listener");
        this.Q = function1;
    }

    public final void t1(boolean bl) {
        this.K = bl;
    }

    public final void u1(Function1 function1) {
        Intrinsics.h(function1, "listener");
        this.S = function1;
    }

    public final void v1(Function1 function1) {
        Intrinsics.h(function1, "listener");
        this.R = function1;
    }
}

