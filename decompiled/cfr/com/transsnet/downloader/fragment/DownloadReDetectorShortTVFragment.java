/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.blankj.utilcode.util.NetworkUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.c0;
import com.blankj.utilcode.util.y;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.DefaultView;
import com.tn.lib.view.DefaultView$DefaultViewStyle;
import com.tn.lib.view.DefaultView$ModelStyle;
import com.tn.lib.widget.R$color;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager$Companion;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.ad.bidding.video.BiddingVideoManager$Companion;
import com.transsion.ad.strategy.d;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.ShortTVPlayDao;
import com.transsion.baselib.report.e;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.ShareDialogFragment$a;
import com.transsion.share.share.a;
import com.transsion.usercenterapi.ReportType;
import com.transsnet.downloader.R$drawable;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.DownloadShortTvEpListAdapter;
import com.transsnet.downloader.adapter.t;
import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.fragment.DownloadReDetectorBaseFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment$a;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment$b;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment$c;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment$d;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment$e;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment$initHistory$1;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment$onDownload$3;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1;
import com.transsnet.downloader.fragment.a4;
import com.transsnet.downloader.fragment.b4;
import com.transsnet.downloader.fragment.c4;
import com.transsnet.downloader.fragment.d4;
import com.transsnet.downloader.fragment.e4;
import com.transsnet.downloader.fragment.f4;
import com.transsnet.downloader.fragment.g4;
import com.transsnet.downloader.fragment.h4;
import com.transsnet.downloader.fragment.i4;
import com.transsnet.downloader.fragment.j4;
import com.transsnet.downloader.fragment.k4;
import com.transsnet.downloader.fragment.l4;
import com.transsnet.downloader.fragment.m4;
import com.transsnet.downloader.fragment.n4;
import com.transsnet.downloader.fragment.o4;
import com.transsnet.downloader.fragment.p4;
import com.transsnet.downloader.fragment.q4;
import com.transsnet.downloader.fragment.v3;
import com.transsnet.downloader.fragment.w3;
import com.transsnet.downloader.fragment.x3;
import com.transsnet.downloader.fragment.y3;
import com.transsnet.downloader.fragment.z3;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.StartDownloadHelper;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.util.d0;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.DownloadListManager$a;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import com.transsnet.downloader.widget.DownloadInfoExtendView;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a$a;
import nh.m;
import py.f0;
import uh.b$a;

public class DownloadReDetectorShortTVFragment
extends DownloadReDetectorBaseFragment {
    public static final DownloadReDetectorShortTVFragment$a N;
    private String A;
    private Subject B;
    private String C;
    private String D;
    private String E;
    private String F;
    private boolean G;
    private boolean H;
    private int I;
    private String J;
    private ShareDialogFragment K;
    private boolean L;
    private Function0 M;
    private final int l;
    private final int m;
    private final Lazy n;
    private final Lazy o;
    private final Lazy p;
    private boolean q;
    private DownloadShortTvEpListAdapter r;
    private int s;
    private int t;
    private final Map u;
    private final Map v;
    private int w;
    private int x;
    private int y;
    private String z;

    static {
        DownloadReDetectorShortTVFragment$a downloadReDetectorShortTVFragment$a;
        N = downloadReDetectorShortTVFragment$a = new DownloadReDetectorShortTVFragment$a(null);
    }

    public DownloadReDetectorShortTVFragment() {
        int n8;
        this.l = n8 = a0.a(12.0f);
        n8 = com.blankj.utilcode.util.y.e();
        int n9 = a0.a(24.0f);
        this.m = n8 = (n8 - n9) / 5;
        Object object = new z3();
        this.n = object = LazyKt.b((Function0)object);
        object = new a4();
        this.o = object = LazyKt.b((Function0)object);
        object = new b4();
        this.p = object = LazyKt.b((Function0)object);
        object = new LinkedHashMap();
        this.u = object;
        object = new LinkedHashMap();
        this.v = object;
        this.w = n8 = 1;
        this.x = n8;
        this.z = object = "";
        this.A = object;
        this.J = object;
    }

    private static final void B1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, View view) {
        downloadReDetectorShortTVFragment.m0();
    }

    private static final void C1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, View view) {
        Intrinsics.e(view);
        downloadReDetectorShortTVFragment.V1(view);
    }

    private static final void D1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, View view) {
        Intrinsics.e(view);
        downloadReDetectorShortTVFragment.T1(view);
    }

    private static final void E1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, View view) {
        Intrinsics.e(view);
        downloadReDetectorShortTVFragment.Y1(view);
    }

    private static final void F1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, View view) {
        downloadReDetectorShortTVFragment.W1();
    }

    private static final void G1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, View view) {
        downloadReDetectorShortTVFragment.W1();
    }

    public static /* synthetic */ void H0(DefaultView defaultView, View view) {
        DownloadReDetectorShortTVFragment.t1(defaultView, view);
    }

    private static final void H1(DownloadReDetectorShortTVFragment object, View object2) {
        com.transsion.baseui.util.c c9 = com.transsion.baseui.util.c.a;
        int n8 = ((View)object2).getId();
        long l8 = 500L;
        if ((n8 = (int)(c9.a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object2 = nh.m.a;
        n8 = ((m)object2).e() ? 1 : 0;
        if (n8 == 0) {
            object = uh.b.a;
            n8 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n8);
            return;
        }
        object2 = (f0)((PageStatusFragment)object).getMViewBinding();
        if (object2 != null && (object2 = ((f0)object2).g) != null && (n8 = ((View)object2).getVisibility()) == 0) {
            object = lg.a.a;
            object2 = new String[]{"DownloadReDetectorGroupMainFragment --> onDownload() --> \u5f53\u524d\u6b63\u5728\u5168\u9009\u4e2d"};
            ((a$a)object).p("download", (String[])object2, true);
            return;
        }
        object2 = ((DownloadReDetectorBaseFragment)object).s0();
        if (object2 != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).F()) != null) {
            object2 = (Map)((LiveData)object2).f();
        } else {
            n8 = 0;
            object2 = null;
        }
        if (object2 != null && (n8 = (int)(object2.isEmpty() ? 1 : 0)) == 0) {
            object2 = ((DownloadReDetectorBaseFragment)object).s0();
            long l9 = object2 != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).G()) != null && (object2 = (Long)((LiveData)object2).f()) != null ? (Long)object2 : 0L;
            super.Q1(l9);
            return;
        }
        object = uh.b.a;
        object2 = Utils.a();
        int n9 = R$string.download_short_tv_unselected_toast;
        object2 = ((Context)object2).getString(n9);
        ((b$a)object).e((CharSequence)object2);
    }

    public static /* synthetic */ void I0(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, View view) {
        DownloadReDetectorShortTVFragment.E1(downloadReDetectorShortTVFragment, view);
    }

    private static final Unit I1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, int n8) {
        downloadReDetectorShortTVFragment.U1(n8);
        return Unit.a;
    }

    public static /* synthetic */ void J0(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, View view) {
        DownloadReDetectorShortTVFragment.F1(downloadReDetectorShortTVFragment, view);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Unit J1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, DownloadListBean object) {
        int n8;
        downloadReDetectorShortTVFragment.j2();
        if (object == null) {
            int n9;
            object = downloadReDetectorShortTVFragment.r;
            if (object != null && (object = ((DownloadShortTvEpListAdapter)object).getData()) != null && (n9 = object.size()) == 0) {
                downloadReDetectorShortTVFragment.k2();
            }
            return Unit.a;
        }
        Object object2 = lg.a.a;
        Object object3 = downloadReDetectorShortTVFragment.getTAG();
        Intrinsics.g(object3, "<get-TAG>(...)");
        Object object4 = ((DownloadListBean)object).getItems();
        if (object4 != null) {
            int n10 = object4.size();
            object4 = n10;
        } else {
            boolean bl = false;
            object4 = null;
        }
        Serializable serializable = new StringBuilder();
        String string2 = "get data from  net, size = ";
        ((StringBuilder)serializable).append(string2);
        ((StringBuilder)serializable).append(object4);
        object4 = ((StringBuilder)serializable).toString();
        int n11 = 4;
        String string3 = null;
        serializable = null;
        a$a.f((a$a)object2, (String)object3, (String)object4, false, n11, null);
        object2 = ((DownloadListBean)object).getTotalEpisode();
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == 0) {
            object2 = downloadReDetectorShortTVFragment.B;
            if (object2 != null) {
                n8 = ((Subject)object2).getTotalEpisode();
            } else {
                n8 = 0;
                object2 = null;
            }
            object2 = n8;
            ((DownloadListBean)object).setTotalEpisode((Integer)object2);
        }
        downloadReDetectorShortTVFragment.n2((DownloadListBean)object);
        object3 = DownloadUtil.a;
        serializable = downloadReDetectorShortTVFragment.B;
        string2 = downloadReDetectorShortTVFragment.D;
        string3 = downloadReDetectorShortTVFragment.z;
        String string4 = downloadReDetectorShortTVFragment.A;
        String string5 = downloadReDetectorShortTVFragment.E;
        if (serializable == null || (object2 = ((Subject)serializable).getTitle()) == null) {
            object2 = "";
        }
        object4 = object;
        object2 = DownloadUtil.y((DownloadUtil)object3, (DownloadListBean)object, (Subject)serializable, string2, string3, string4, string5, (String)object2, null, 128, null);
        int n12 = ((DownloadListBean)object).getStartPosition();
        int n13 = ((DownloadListBean)object).getEndPosition();
        downloadReDetectorShortTVFragment.o2((List)object2, n12, n13);
        return Unit.a;
    }

    public static /* synthetic */ void K0(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, View view) {
        DownloadReDetectorShortTVFragment.B1(downloadReDetectorShortTVFragment, view);
    }

    private static final Unit K1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, Map map2) {
        downloadReDetectorShortTVFragment.p1();
        return Unit.a;
    }

    public static /* synthetic */ Unit L0(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, boolean bl) {
        return DownloadReDetectorShortTVFragment.d2(downloadReDetectorShortTVFragment, bl);
    }

    private static final Unit L1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, Long l8) {
        Intrinsics.e(l8);
        long l9 = l8;
        downloadReDetectorShortTVFragment.X1(l9);
        return Unit.a;
    }

    public static /* synthetic */ void M0(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, View view) {
        DownloadReDetectorShortTVFragment.C1(downloadReDetectorShortTVFragment, view);
    }

    private static final Unit M1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, String string2) {
        Intrinsics.e(string2);
        downloadReDetectorShortTVFragment.Z1(string2);
        return Unit.a;
    }

    public static /* synthetic */ void N0(List list2, DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, Ref$ObjectRef ref$ObjectRef) {
        DownloadReDetectorShortTVFragment.R1(list2, downloadReDetectorShortTVFragment, ref$ObjectRef);
    }

    private static final Unit N1(Integer n8) {
        int n9;
        int n10;
        n9 = n8 != null && (n10 = n8.intValue()) == 0 ? com.tn.lib.widget.R$string.failed_toast : (n8 != null && (n9 = n8.intValue()) == (n10 = 2) ? R$string.short_tv_favorite_remove_toast : R$string.short_tv_favorite_toast);
        uh.b.a.d(n9);
        return Unit.a;
    }

    public static /* synthetic */ Unit O0(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, Map map2) {
        return DownloadReDetectorShortTVFragment.K1(downloadReDetectorShortTVFragment, map2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit O1(DownloadReDetectorShortTVFragment object, uy.c c9) {
        Object object2 = "value";
        Intrinsics.h(c9, (String)object2);
        try {
            object2 = c9.c();
            String string2 = ((DownloadReDetectorShortTVFragment)object).C;
            boolean bl = TextUtils.equals((CharSequence)object2, string2);
            if (!bl) {
                return Unit.a;
            }
            object2 = ((DownloadReDetectorShortTVFragment)object).B;
            if (object2 != null && (object2 = ((Subject)object2).getShortTVFavInfo()) != null) {
                string2 = c9.b();
                ((ShortTVFavInfo)object2).setFavoriteNum(string2);
                boolean bl2 = c9.a();
                ((ShortTVFavInfo)object2).setHasFavorite(bl2);
            }
            object = ((PageStatusFragment)object).getMViewBinding();
            if ((object = (f0)object) == null) return Unit.a;
            object = ((f0)object).n;
            if (object == null) return Unit.a;
            boolean bl3 = c9.a();
            ((View)object).setSelected(bl3);
            return Unit.a;
        }
        catch (Exception exception) {
            object = lg.a.a;
            int n8 = 2;
            boolean bl = false;
            object2 = null;
            String string3 = " callback change data fail";
            a$a.g((a$a)object, string3, false, n8, null);
        }
        return Unit.a;
    }

    public static /* synthetic */ ry.f P0() {
        return DownloadReDetectorShortTVFragment.i2();
    }

    private final boolean P1() {
        int n8 = this.I;
        int n9 = this.s;
        n8 = n8 < n9 ? 1 : 0;
        return n8 != 0;
    }

    public static /* synthetic */ Unit Q0(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, DownloadListBean downloadListBean) {
        return DownloadReDetectorShortTVFragment.J1(downloadReDetectorShortTVFragment, downloadListBean);
    }

    private final void Q1(long l8) {
        boolean bl;
        boolean bl2;
        Object object;
        Object object2;
        Object object3;
        int n8;
        boolean bl3 = this.u0(l8);
        if (bl3) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Object object4 = this.s0();
        if (object4 != null && (object4 = ((DownloadResourcesDetectorViewModel)object4).F()) != null && (object4 = (Map)((LiveData)object4).f()) != null) {
            object4 = object4.entrySet().iterator();
            while ((n8 = object4.hasNext()) != 0) {
                object3 = this.u;
                object2 = object4.next();
                object = object2.getKey();
                bl2 = object3.containsKey(object);
                if (!bl2) continue;
                object3 = this.u;
                object2 = object2.getKey();
                if ((object2 = (DownloadBean)object3.get(object2)) == null) continue;
                arrayList.add(object2);
            }
        }
        object3 = lg.a.a;
        object = this.getTAG();
        Intrinsics.g(object, "<get-TAG>(...)");
        int n9 = 4;
        boolean bl4 = false;
        String string2 = null;
        String[] stringArray = "onDownload ";
        int n10 = 0;
        DownloadReDetectorShortTVFragment$onDownload$3 downloadReDetectorShortTVFragment$onDownload$3 = null;
        a$a.f((a$a)object3, (String)object, (String)stringArray, false, n9, null);
        object4 = (f0)this.getMViewBinding();
        if (object4 != null && (object4 = ((f0)object4).F) != null) {
            c.k((View)object4);
        }
        if ((object4 = (f0)this.getMViewBinding()) != null && (object4 = ((f0)object4).j) != null) {
            c.g((View)object4);
        }
        if ((object4 = (f0)this.getMViewBinding()) != null && (object4 = ((f0)object4).v) != null) {
            c.g((View)object4);
        }
        if ((object4 = (f0)this.getMViewBinding()) != null && (object4 = ((f0)object4).p) != null) {
            c.k((View)object4);
        }
        if ((object4 = (f0)this.getMViewBinding()) != null && (object4 = ((f0)object4).f) != null) {
            c.k((View)object4);
        }
        object4 = new Ref$ObjectRef();
        object2 = arrayList.iterator();
        bl2 = false;
        object3 = null;
        int n11 = 0;
        object = null;
        while (bl = object2.hasNext()) {
            Object object5;
            String string3;
            block17: {
                block16: {
                    stringArray = object2.next();
                    n10 = n11 + 1;
                    if (n11 < 0) {
                        CollectionsKt.u();
                    }
                    stringArray = (DownloadBean)stringArray;
                    string3 = UUID.randomUUID().toString();
                    Intrinsics.g(string3, "toString(...)");
                    stringArray.setTaskId(string3);
                    object = ((Ref$ObjectRef)object4).element;
                    if (object == null) break block16;
                    n11 = stringArray.getEp();
                    object5 = (DownloadBean)((Ref$ObjectRef)object4).element;
                    if (object5 != null) {
                        n9 = ((DownloadBean)object5).getEp();
                    } else {
                        n9 = 0;
                        object5 = null;
                    }
                    if (n11 >= n9) break block17;
                }
                ((Ref$ObjectRef)object4).element = stringArray;
            }
            string2 = this.z;
            CharSequence charSequence = this.A;
            String string4 = stringArray.getSubjectId();
            String string5 = stringArray.getPostId();
            String string6 = this.E;
            String string7 = stringArray.getResourceId();
            object5 = this;
            this.q1(string2, (String)charSequence, string4, string5, string6, string7, string3);
            object = lg.a.a;
            object5 = stringArray.getSubjectId();
            string2 = stringArray.getResourceId();
            stringArray = stringArray.getTotalTitleName();
            charSequence = new StringBuilder();
            string4 = "\u5267\u96c6\u591a\u8d44\u6e90\uff0c\u4e0b\u8f7d\u70b9\u51fb\uff0c\u5f00\u59cb\u4e0b\u8f7d: subjectId = ";
            ((StringBuilder)charSequence).append(string4);
            ((StringBuilder)charSequence).append((String)object5);
            ((StringBuilder)charSequence).append(",resourceId = ");
            ((StringBuilder)charSequence).append(string2);
            ((StringBuilder)charSequence).append(", name = ");
            ((StringBuilder)charSequence).append((String)stringArray);
            stringArray = ((StringBuilder)charSequence).toString();
            stringArray = new String[]{stringArray};
            object5 = "download";
            bl4 = true;
            ((a$a)object).p((String)object5, stringArray, bl4);
            n11 = n10;
        }
        this.p0().D(arrayList);
        this.z1().f(arrayList);
        object3 = androidx.lifecycle.v.a(this);
        object2 = null;
        downloadReDetectorShortTVFragment$onDownload$3 = new DownloadReDetectorShortTVFragment$onDownload$3(this, null);
        n9 = 3;
        bl4 = false;
        string2 = null;
        n11 = 0;
        bl = false;
        stringArray = null;
        i.d((n0)object3, null, null, downloadReDetectorShortTVFragment$onDownload$3, n9, null);
        n8 = arrayList.size() / 20 * 100;
        long l9 = n8;
        long l10 = 300L;
        l9 += l10;
        object = (f0)this.getMViewBinding();
        if (object != null && (object = ((f0)object).p) != null) {
            stringArray = new d4(arrayList, this, (Ref$ObjectRef)object4);
            ((View)object).postDelayed((Runnable)stringArray, l9);
        }
    }

    public static /* synthetic */ void R0(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, View view) {
        DownloadReDetectorShortTVFragment.G1(downloadReDetectorShortTVFragment, view);
    }

    private static final void R1(List list2, DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, Ref$ObjectRef object) {
        Object object2;
        boolean bl = list2.isEmpty();
        if (bl) {
            return;
        }
        Object object3 = downloadReDetectorShortTVFragment.s0();
        if (object3 != null && (object3 = ((DownloadResourcesDetectorViewModel)object3).m()) != null) {
            object2 = Boolean.TRUE;
            ((b0)object3).q(object2);
        }
        if ((object3 = downloadReDetectorShortTVFragment.s0()) != null && (object3 = ((DownloadResourcesDetectorViewModel)object3).i()) != null) {
            int n8 = list2.size();
            String string2 = downloadReDetectorShortTVFragment.J;
            object = ((Ref$ObjectRef)object).element;
            if (object != null) {
                Intrinsics.e(object);
                object = (DownloadBean)object;
            } else {
                list2 = list2.get(0);
                object = list2;
                object = (DownloadBean)((Object)list2);
            }
            object2 = new com.transsnet.downloader.viewmodel.b(n8, string2, (DownloadBean)object, false);
            ((b0)object3).q(object2);
        }
        downloadReDetectorShortTVFragment.m0();
    }

    public static /* synthetic */ void S0(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, DefaultView defaultView, View view) {
        DownloadReDetectorShortTVFragment.u1(downloadReDetectorShortTVFragment, defaultView, view);
    }

    private final void S1(TabLayout$Tab tabLayout$Tab) {
        int n8;
        int n9;
        if (tabLayout$Tab != null && (n9 = tabLayout$Tab.isSelected()) == (n8 = 1)) {
            this.y = n9 = tabLayout$Tab.getPosition();
            int n10 = tabLayout$Tab.getPosition() * 25;
            Object object = (f0)this.getMViewBinding();
            Object object2 = null;
            if (object != null && (object = ((f0)object).r) != null) {
                object = ((RecyclerView)object).getLayoutManager();
            } else {
                n9 = 0;
                object = null;
            }
            boolean bl = object instanceof GridLayoutManager;
            if (bl) {
                object2 = object;
                object2 = (GridLayoutManager)object;
            }
            if (object2 != null) {
                n9 = ((LinearLayoutManager)object2).findFirstCompletelyVisibleItemPosition();
                n10 = (n10 - n9) / 5;
                n9 = this.m;
                n10 *= n9;
                object = (f0)this.getMViewBinding();
                if (object != null && (object = ((f0)object).r) != null && (n9 = (int)(((View)object).canScrollVertically(n10) ? 1 : 0)) == n8 && (object = (f0)this.getMViewBinding()) != null && (object = ((f0)object).r) != null) {
                    n8 = 0;
                    ((RecyclerView)object).scrollBy(0, n10);
                }
            }
        }
    }

    public static /* synthetic */ void T0(String string2) {
        DownloadReDetectorShortTVFragment.a2(string2);
    }

    private final void T1(View object) {
        boolean bl;
        Object object2 = com.transsion.baseui.util.c.a;
        int n8 = ((View)object).getId();
        long l8 = 500L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = nh.m.a;
        n8 = ((m)object).e() ? 1 : 0;
        if (n8 == 0) {
            object = uh.b.a;
            int n9 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n9);
            return;
        }
        object = this.y1();
        object2 = this.C;
        Serializable serializable = this.B;
        if (serializable != null && (serializable = ((Subject)serializable).getShortTVFavInfo()) != null) {
            bl = ((ShortTVFavInfo)serializable).getHasFavorite();
        } else {
            bl = false;
            serializable = null;
        }
        String string2 = "minitv_download";
        String string3 = "";
        ((ry.f)object).e((String)object2, string3, bl, string2);
        object = this.s0();
        if (object != null) {
            object2 = this.B;
            ((DownloadResourcesDetectorViewModel)object).f((Subject)object2);
        }
    }

    public static /* synthetic */ void U0(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, View view) {
        DownloadReDetectorShortTVFragment.H1(downloadReDetectorShortTVFragment, view);
    }

    private final void U1(int n8) {
        Object object = this.r;
        Intrinsics.e(object);
        object = ((DownloadShortTvEpListAdapter)object).getData();
        int n9 = object.size();
        if (n8 >= n9) {
            return;
        }
        n9 = ((my.c)(object = (my.c)object.get(n8))).b() ? 1 : 0;
        if (n9) {
            return;
        }
        n9 = ((my.c)object).c() ? 1 : 0;
        if (n9) {
            Object object2 = this.s0();
            if (object2 != null) {
                ((DownloadResourcesDetectorViewModel)object2).L((my.c)object);
            }
            object2 = this.u;
            Number number = n8;
            object2 = (DownloadBean)object2.get(number);
            long l8 = 0L;
            long l9 = object2 != null && (object2 = ((DownloadBean)object2).getSize()) != null ? (Long)object2 : l8;
            object2 = this.s0();
            if (object2 != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).G()) != null && (object2 = (Long)((LiveData)object2).f()) != null) {
                l8 = (Long)object2;
            }
            if (n9 = (int)(((my.c)object).d() ? 1 : 0)) {
                n9 = 0;
                ((my.c)object).g(false);
                object2 = this.s0();
                if (object2 != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).G()) != null) {
                    number = l8 -= l9;
                    ((b0)object2).q(number);
                }
            } else {
                n9 = 1;
                ((my.c)object).g(n9 != 0);
                object2 = this.s0();
                if (object2 != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).G()) != null) {
                    number = l8 += l9;
                    ((b0)object2).q(number);
                }
            }
            if ((object2 = this.r) != null) {
                ((RecyclerView$Adapter)object2).notifyItemChanged(n8, object);
            }
        } else {
            int n10 = this.s;
            if (n8 == n10) {
                this.l2();
            } else {
                b$a b$a = uh.b.a;
                n10 = R$string.unlock_in_order;
                b$a.d(n10);
            }
        }
    }

    public static /* synthetic */ Unit V0(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, uy.c c9) {
        return DownloadReDetectorShortTVFragment.O1(downloadReDetectorShortTVFragment, c9);
    }

    private final void V1(View object) {
        Object object2 = com.transsion.baseui.util.c.a;
        int n8 = ((View)object).getId();
        long l8 = 500L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = TheRouter.c(ls.a.a.b());
        object2 = this.B;
        object2 = object2 != null ? ((Subject)object2).getSubjectId() : null;
        object = ((Navigator)object).K("id", (String)object2);
        object2 = this.requireContext();
        Navigator.x((Navigator)object, (Context)object2, null, 2, null);
        this.m0();
    }

    public static /* synthetic */ void W0(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, View view) {
        DownloadReDetectorShortTVFragment.D1(downloadReDetectorShortTVFragment, view);
    }

    private final void W1() {
        Object object = com.transsion.baseui.util.c.a;
        int n8 = -912345;
        long l8 = 1000L;
        boolean bl = ((com.transsion.baseui.util.c)object).a(n8, l8);
        if (bl) {
            return;
        }
        bl = this.P1();
        if (!bl) {
            object = uh.b.a;
            n8 = R$string.download_no_options_toast;
            ((b$a)object).d(n8);
            return;
        }
        object = (f0)this.getMViewBinding();
        if (object != null && (object = ((f0)object).k) != null) {
            this.H = bl = ((View)object).isSelected() ^ true;
            this.c2(bl);
        }
    }

    public static /* synthetic */ Unit X0(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, String string2) {
        return DownloadReDetectorShortTVFragment.M1(downloadReDetectorShortTVFragment, string2);
    }

    private final void X1(long l8) {
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 <= 0) {
            Object object = (f0)this.getMViewBinding();
            if (object != null && (object = ((f0)object).v) != null) {
                Object object2 = Utils.a();
                l11 = R$string.str_download;
                object2 = ((Context)object2).getString((int)l11);
                ((TextView)object).setText((CharSequence)object2);
            }
            return;
        }
        Object object = lg.a.a;
        String string2 = this.getTAG();
        Intrinsics.g(string2, "<get-TAG>(...)");
        CharSequence charSequence = new StringBuilder();
        charSequence.append("observe totalSize:");
        charSequence.append(l8);
        charSequence = charSequence.toString();
        int n8 = 4;
        a$a.v((a$a)object, string2, (String)charSequence, false, n8, null);
        l11 = 1;
        Object object3 = oh.b.a(l8, (int)l11);
        this.J = object3;
        object3 = (f0)this.getMViewBinding();
        if (object3 != null && (object3 = ((f0)object3).v) != null) {
            CharSequence charSequence2 = new StringBuilder();
            object = Utils.a();
            int n9 = R$string.str_download;
            object = ((Context)object).getString(n9);
            charSequence2.append((String)object);
            charSequence2.append(" \u00b7 ");
            object = this.J;
            charSequence2.append((String)object);
            charSequence2 = charSequence2.toString();
            ((TextView)object3).setText(charSequence2);
        }
    }

    public static /* synthetic */ Unit Y0(Integer n8) {
        return DownloadReDetectorShortTVFragment.N1(n8);
    }

    private final void Y1(View view) {
        block9: {
            long l8;
            DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment = this;
            Object object = com.transsion.baseui.util.c.a;
            int n8 = view.getId();
            boolean bl = ((com.transsion.baseui.util.c)object).a(n8, l8 = 500L);
            if (bl) {
                return;
            }
            object = this.y1();
            Object object2 = this.C;
            int n9 = 2;
            String string2 = null;
            ry.f.g((ry.f)object, (String)object2, null, n9, null);
            object = this.K;
            if (object == null) {
                ShareDialogFragment$a shareDialogFragment$a = ShareDialogFragment.s;
                PostType postType = PostType.SHORT_TV_TYPE;
                String string3 = this.C;
                String string4 = ReportType.SUBJECT.getValue();
                object = this.B;
                if (object != null) {
                    string2 = ((Subject)object).getTitle();
                }
                int n10 = 3072;
                String string5 = "";
                String string6 = "subjectdetail";
                downloadReDetectorShortTVFragment.K = object = ShareDialogFragment$a.b(shareDialogFragment$a, postType, string3, string5, string4, string2, null, false, false, false, string6, null, null, n10, null);
                if (object != null) {
                    object2 = new DownloadReDetectorShortTVFragment$d();
                    ((ShareDialogFragment)object).G0((a)object2);
                }
            }
            bl = this.isAdded();
            if (!bl) break block9;
            object = this.getContext();
            this.m0();
            object2 = downloadReDetectorShortTVFragment.K;
            if (object2 == null) break block9;
            String string7 = "share";
            try {
                ((ShareDialogFragment)object2).K0((Context)object, string7);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public static /* synthetic */ StartDownloadHelper Z0() {
        return DownloadReDetectorShortTVFragment.m2();
    }

    private final void Z1(String linkedHashMap) {
        block34: {
            int n8;
            Object object;
            int n9;
            int n10;
            block35: {
                block32: {
                    block33: {
                        n10 = ((String)((Object)linkedHashMap)).hashCode();
                        if (n10 == (n9 = -1747705881)) break block32;
                        n9 = 229859771;
                        if (n10 == n9) break block33;
                        n9 = 298697238;
                        if (n10 == n9) {
                            String string2 = "ad_cancel";
                            ((String)((Object)linkedHashMap)).equals(string2);
                        }
                        break block34;
                    }
                    object = "ad_load_fail";
                    n10 = ((String)((Object)linkedHashMap)).equals(object) ? 1 : 0;
                    if (n10 != 0) break block35;
                    break block34;
                }
                object = "ad_success";
                n10 = ((String)((Object)linkedHashMap)).equals(object) ? 1 : 0;
                if (n10 == 0) break block34;
            }
            n10 = this.x;
            this.w = n9 = n10 + 1;
            n9 = this.t;
            this.x = n10 += n9;
            Object object2 = this.r;
            if (object2 != null && (object2 = ((DownloadShortTvEpListAdapter)object2).getData()) != null) {
                n9 = object2.size();
            } else {
                n9 = 0;
                object2 = null;
            }
            if (n10 > n9) {
                object = this.r;
                if (object != null && (object = ((DownloadShortTvEpListAdapter)object).getData()) != null) {
                    n10 = object.size();
                } else {
                    n10 = 0;
                    object = null;
                }
                this.x = n10;
            }
            a$a a$a = lg.a.a;
            Object object3 = this.getTAG();
            Intrinsics.g(object3, "<get-TAG>(...)");
            n10 = this.w;
            n9 = this.x;
            Object object4 = new StringBuilder();
            ((StringBuilder)object4).append("\u5e7f\u544a\u89e3\u9501\u6210\u529f , \u8bf7\u6c42\u65b0\u6570\u636e\uff0c start\uff1a");
            ((StringBuilder)object4).append(n10);
            ((StringBuilder)object4).append(", end:");
            ((StringBuilder)object4).append(n9);
            object4 = ((StringBuilder)object4).toString();
            int n11 = 4;
            String string3 = null;
            boolean bl = false;
            Object object5 = null;
            a$a.f(a$a, (String)object3, (String)object4, false, n11, null);
            object = d0.a;
            object2 = this.C;
            if (object2 == null) {
                object2 = "";
            }
            int n12 = this.x;
            ((d0)object).g((String)object2, n12);
            object = this.r;
            if (object != null && (object = ((DownloadShortTvEpListAdapter)object).getData()) != null) {
                n10 = object.size();
            } else {
                n10 = 0;
                object = null;
            }
            n9 = this.s;
            n10 -= n9;
            n9 = this.t;
            n12 = 1;
            if (n10 <= n9) {
                object = Utils.a();
                n9 = R$string.download_short_tv_watch_ad_all;
                object = ((Context)object).getString(n9);
            } else {
                n10 = this.x;
                n9 = this.w;
                n10 = n10 - n9 + n12;
                object = String.valueOf(n10);
            }
            Intrinsics.e(object);
            object2 = new Handler();
            object3 = new e4((String)object);
            long l8 = 400L;
            ((Handler)object2).postDelayed((Runnable)object3, l8);
            object = new StringBuilder();
            n9 = this.w;
            int n13 = this.x;
            if (n9 <= n13) {
                while (true) {
                    if ((n8 = object.length()) > 0) {
                        object4 = ",";
                        ((StringBuilder)object).append((String)object4);
                    }
                    ((StringBuilder)object).append(n9);
                    if (n9 == n13) break;
                    ++n9;
                }
            }
            object4 = this.y1();
            object5 = this.B;
            string3 = ((StringBuilder)object).toString();
            object = "toString(...)";
            Intrinsics.g(string3, (String)object);
            int n14 = 8;
            ry.f.i((ry.f)object4, (Subject)object5, (String)((Object)linkedHashMap), string3, null, n14, null);
            int n15 = this.s;
            n10 = this.x;
            if (n15 < n10) {
                this.s = n10;
                linkedHashMap = this.s0();
                n10 = 0;
                object = null;
                if (linkedHashMap != null && (linkedHashMap = ((DownloadResourcesDetectorViewModel)((Object)linkedHashMap)).F()) != null) {
                    linkedHashMap = (Map)((LiveData)((Object)linkedHashMap)).f();
                } else {
                    n15 = 0;
                    linkedHashMap = null;
                }
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<Object, Object>();
                }
                if ((object2 = this.r) != null && (object2 = ((DownloadShortTvEpListAdapter)object2).getData()) != null) {
                    n9 = object2.size();
                } else {
                    n9 = 0;
                    object2 = null;
                }
                n13 = this.x;
                if (n9 >= n13) {
                    for (n9 = this.w - n12; n9 < n13; ++n9) {
                        object4 = this.r;
                        if (object4 != null && (object4 = ((DownloadShortTvEpListAdapter)object4).getData()) != null) {
                            n8 = object4.size();
                        } else {
                            n8 = 0;
                            object4 = null;
                        }
                        if (n9 >= n8) continue;
                        object4 = this.r;
                        if (object4 != null && (object4 = ((DownloadShortTvEpListAdapter)object4).getData()) != null) {
                            object4 = (my.c)object4.get(n9);
                        } else {
                            n8 = 0;
                            object4 = null;
                        }
                        if (object4 == null) continue;
                        bl = this.H;
                        if (bl) {
                            ((my.c)object4).g(n12 != 0);
                            object5 = n9;
                            linkedHashMap.put(object5, object4);
                        }
                        ((my.c)object4).f(n12 != 0);
                        object5 = this.r;
                        if (object5 == null) continue;
                        ((RecyclerView$Adapter)object5).notifyItemChanged(n9, object4);
                    }
                }
                if ((object = this.s0()) != null && (object = ((DownloadResourcesDetectorViewModel)object).F()) != null) {
                    ((b0)object).q(linkedHashMap);
                }
            }
            this.loadData();
        }
    }

    public static /* synthetic */ Unit a1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, int n8) {
        return DownloadReDetectorShortTVFragment.I1(downloadReDetectorShortTVFragment, n8);
    }

    private static final void a2(String string2) {
        b$a b$a = uh.b.a;
        Application application = Utils.a();
        int n8 = R$string.download_short_tv_unlock_success_toast;
        Object[] objectArray = new Object[]{string2};
        string2 = application.getString(n8, objectArray);
        b$a.e(string2);
    }

    public static /* synthetic */ ShortTVPlayDao b1() {
        return DownloadReDetectorShortTVFragment.h2();
    }

    private final void b2() {
        Object object = BiddingInterstitialManager.w;
        Object object2 = d.a;
        Object object3 = this.B;
        String string2 = null;
        object3 = object3 != null ? ((Subject)object3).getGenre() : null;
        object3 = ((d)object2).a((String)object3);
        String string3 = "ShortTvInterstitialScene";
        ((BiddingInterstitialManager$Companion)object).a(string3, (Map)object3);
        object = BiddingVideoManager.w;
        object3 = this.B;
        if (object3 != null) {
            string2 = ((Subject)object3).getGenre();
        }
        object2 = ((d)object2).a(string2);
        ((BiddingVideoManager$Companion)object).a("ShortTvVideoScene", (Map)object2);
    }

    public static /* synthetic */ Unit c1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, Long l8) {
        return DownloadReDetectorShortTVFragment.L1(downloadReDetectorShortTVFragment, l8);
    }

    private final void c2(boolean bl) {
        Object object = lg.a.a;
        String string2 = this.getTAG();
        Intrinsics.g(string2, "<get-TAG>(...)");
        CharSequence charSequence = new StringBuilder();
        charSequence.append("selectAll click, selectAll = ");
        charSequence.append(bl);
        charSequence.append(" ");
        charSequence = charSequence.toString();
        int n8 = 4;
        a$a.f((a$a)object, string2, (String)charSequence, false, n8, null);
        this.H = bl;
        boolean bl2 = this.L;
        if (bl2) {
            object = (f0)this.getMViewBinding();
            if (object != null && (object = ((f0)object).g) != null) {
                c.k((View)object);
            }
            this.M = object = new f4(this, bl);
        } else {
            this.e2(bl);
        }
    }

    public static final /* synthetic */ int d1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment) {
        return downloadReDetectorShortTVFragment.y;
    }

    private static final Unit d2(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, boolean bl) {
        downloadReDetectorShortTVFragment.e2(bl);
        downloadReDetectorShortTVFragment.M = null;
        return Unit.a;
    }

    public static final /* synthetic */ int e1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment) {
        return downloadReDetectorShortTVFragment.s;
    }

    private final void e2(boolean bl) {
        int n8 = this.s;
        int n9 = 30;
        if (n8 > n9) {
            this.g2(bl);
        } else {
            this.f2(bl);
        }
    }

    public static final /* synthetic */ String f1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment) {
        return downloadReDetectorShortTVFragment.z;
    }

    private final void f2(boolean bl) {
        int n8;
        Object object = this.s0();
        if (object != null && (object = ((DownloadResourcesDetectorViewModel)object).F()) != null) {
            object = (Map)((LiveData)object).f();
        } else {
            n8 = 0;
            object = null;
        }
        if (object == null) {
            object = new LinkedHashMap();
        }
        object.clear();
        int n9 = this.s;
        long l8 = 0L;
        long l9 = l8;
        for (int i8 = 0; i8 < n9; ++i8) {
            boolean bl2;
            boolean bl3;
            int n10;
            Object object2 = this.r;
            if (object2 != null && (object2 = ((DownloadShortTvEpListAdapter)object2).getData()) != null) {
                n10 = object2.size();
            } else {
                n10 = 0;
                object2 = null;
            }
            if (i8 >= n10) continue;
            object2 = this.r;
            if (object2 != null && (object2 = ((DownloadShortTvEpListAdapter)object2).getData()) != null) {
                object2 = (my.c)object2.get(i8);
            } else {
                n10 = 0;
                object2 = null;
            }
            Object object3 = this.u;
            Integer n11 = i8;
            boolean bl4 = object3.containsKey(n11);
            if (!bl4) continue;
            object3 = this.u;
            n11 = i8;
            if ((object3 = (DownloadBean)object3.get(n11)) != null && (bl3 = ((DownloadBean)object3).isUnable()) == (bl2 = true) || object2 == null) continue;
            ((my.c)object2).g(bl);
            if (bl) {
                long l10 = object3 != null && (object3 = ((DownloadBean)object3).getSize()) != null ? (Long)object3 : l8;
                l9 += l10;
                object3 = i8;
                object.put(object3, object2);
                continue;
            }
            object2 = i8;
            object.remove(object2);
        }
        Object object4 = this.s0();
        if (object4 != null && (object4 = ((DownloadResourcesDetectorViewModel)object4).F()) != null) {
            ((b0)object4).q(object);
        }
        if ((object4 = this.s0()) != null && (object4 = ((DownloadResourcesDetectorViewModel)object4).G()) != null) {
            object = l9;
            ((b0)object4).q(object);
        }
        if ((object4 = this.r) != null) {
            n8 = this.s;
            ((RecyclerView$Adapter)object4).notifyItemRangeChanged(0, n8);
        }
    }

    public static final /* synthetic */ DownloadShortTvEpListAdapter g1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment) {
        return downloadReDetectorShortTVFragment.r;
    }

    private final void g2(boolean bl) {
        Object object = (f0)this.getMViewBinding();
        if (object != null && (object = ((f0)object).g) != null) {
            c.k((View)object);
        }
        object = new Ref$ObjectRef();
        Object object2 = this.s0();
        object2 = object2 != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).F()) != null ? (Map)((LiveData)object2).f() : null;
        ((Ref$ObjectRef)object).element = object2;
        if (object2 == null) {
            ((Ref$ObjectRef)object).element = object2 = new Object();
        }
        ((Map)((Ref$ObjectRef)object).element).clear();
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1 downloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1 = new DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1(this, bl, (Ref$ObjectRef)object, null);
        i.d(lifecycleCoroutineScope, null, null, downloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1, 3, null);
    }

    public static final /* synthetic */ ShortTVPlayDao h1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment) {
        return downloadReDetectorShortTVFragment.x1();
    }

    private static final ShortTVPlayDao h2() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).x1();
    }

    public static final /* synthetic */ Subject i1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment) {
        return downloadReDetectorShortTVFragment.B;
    }

    private static final ry.f i2() {
        ry.f f9 = new ry.f();
        return f9;
    }

    private final void initHistory() {
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        DownloadReDetectorShortTVFragment$initHistory$1 downloadReDetectorShortTVFragment$initHistory$1 = new DownloadReDetectorShortTVFragment$initHistory$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, downloadReDetectorShortTVFragment$initHistory$1, 3, null);
    }

    private final void initView() {
        int n8;
        int n9;
        Object object;
        Object object2 = (f0)this.getMViewBinding();
        if (object2 != null && (object2 = ((f0)object2).C) != null) {
            object = this.B;
            if (object != null) {
                object = ((Subject)object).getTitle();
            } else {
                n9 = 0;
                object = null;
            }
            ((TextView)object2).setText((CharSequence)object);
        }
        object2 = (f0)this.getMViewBinding();
        n9 = 1;
        if (object2 != null && (object2 = ((f0)object2).b) != null) {
            n8 = this.G ^ n9;
            ((AppBarLayout)object2).setExpanded(n8 != 0);
        }
        if ((object2 = (f0)this.getMViewBinding()) != null && (object2 = ((f0)object2).r) != null) {
            n8 = this.l;
            ((View)object2).setPadding(n8, 0, n8, 0);
            Context context = ((View)object2).getContext();
            int n10 = 5;
            GridLayoutManager gridLayoutManager = new GridLayoutManager(context, n10, n9, false);
            ((RecyclerView)object2).setLayoutManager(gridLayoutManager);
            object = new DownloadReDetectorShortTVFragment$c(this);
            ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object);
        }
        object2 = new DownloadShortTvEpListAdapter();
        object = new c4(this);
        ((DownloadShortTvEpListAdapter)object2).l((Function1)object);
        this.r = object2;
        object2 = (f0)this.getMViewBinding();
        if (object2 != null && (object2 = ((f0)object2).r) != null) {
            object = this.r;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
    }

    public static final /* synthetic */ String j1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment) {
        return downloadReDetectorShortTVFragment.C;
    }

    private final void j2() {
        Object object = (f0)this.getMViewBinding();
        if (object != null && (object = ((f0)object).h) != null) {
            ((ViewGroup)object).removeAllViews();
            int n8 = 8;
            ((View)object).setVisibility(n8);
        }
    }

    public static final /* synthetic */ Map k1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment) {
        return downloadReDetectorShortTVFragment.u;
    }

    private final void k2() {
        Object object = (f0)this.getMViewBinding();
        if (object != null && (object = ((f0)object).h) != null) {
            ((ViewGroup)object).removeAllViews();
            ((View)object).setVisibility(0);
            View view = this.v1();
            ((ViewGroup)object).addView(view);
        }
    }

    public static final /* synthetic */ void l1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, TabLayout$Tab tabLayout$Tab) {
        downloadReDetectorShortTVFragment.S1(tabLayout$Tab);
    }

    /*
     * WARNING - void declaration
     */
    private final void l2() {
        void var2_5;
        Object object = nh.m.a;
        boolean n8 = ((m)object).e();
        if (!n8) {
            object = uh.b.a;
            int n9 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n9);
            return;
        }
        Object object2 = lg.a.a;
        String string2 = this.getTAG();
        Intrinsics.g(string2, "<get-TAG>(...)");
        int n10 = 4;
        String string3 = "showWatchAd";
        a$a.f((a$a)object2, string2, string3, false, n10, null);
        object = this.r;
        if (object != null && (object = ((DownloadShortTvEpListAdapter)object).getData()) != null) {
            int n11 = object.size();
        } else {
            boolean bl = false;
            object = null;
        }
        int n12 = this.s;
        void var2_6 = var2_5 - n12;
        n12 = this.t;
        if (var2_6 <= n12) {
            object = Utils.a();
            n12 = R$string.download_short_tv_watch_ad_all;
            object = ((Context)object).getString(n12);
        } else {
            object = String.valueOf(n12);
        }
        Intrinsics.e(object);
        Object object3 = this.s0();
        if (object3 != null && (object3 = ((DownloadResourcesDetectorViewModel)object3).D()) != null) {
            ((b0)object3).q(object);
        }
        if ((object = this.s0()) != null && (object = ((DownloadResourcesDetectorViewModel)object).H()) != null) {
            object3 = this.C;
            ((b0)object).q(object3);
        }
        if ((object = this.s0()) != null && (object = ((DownloadResourcesDetectorViewModel)object).p()) != null) {
            n12 = 6;
            object3 = n12;
            ((b0)object).q(object3);
        }
        object2 = this.y1();
        string2 = this.C;
        ry.f.d((ry.f)object2, string2, "dialog_minitv_download_unlock", null, 4, null);
    }

    private final void loadData() {
        Object object = nh.m.a;
        boolean n8 = ((m)object).e();
        if (n8) {
            boolean bl;
            Object object2 = lg.a.a;
            Object object3 = this.getTAG();
            Intrinsics.g(object3, "<get-TAG>(...)");
            int n9 = this.w;
            int n10 = this.x;
            StringBuilder stringBuilder = new StringBuilder();
            Object object4 = "loadData ,  startPosition:";
            stringBuilder.append((String)object4);
            stringBuilder.append(n9);
            stringBuilder.append(", endPosition:");
            stringBuilder.append(n10);
            String string2 = stringBuilder.toString();
            int n11 = 4;
            int n12 = 0;
            stringBuilder = null;
            a$a.f((a$a)object2, (String)object3, string2, false, n11, null);
            this.L = bl = true;
            object2 = DownloadListManager.m.a();
            object = this.B;
            object3 = null;
            if (object != null) {
                object = ((Subject)object).getSubjectId();
            } else {
                boolean bl2 = false;
                object = null;
            }
            n10 = this.w;
            n12 = this.x;
            object4 = this.B;
            if (object4 != null) {
                object3 = ((Subject)object4).getTitle();
            }
            object4 = object3;
            int n13 = 16;
            object3 = object;
            DownloadListManager.N((DownloadListManager)object2, (String)object, n10, n12, (String)object4, 0, n13, null);
        } else {
            this.showNotNetError();
        }
    }

    private final void m1(int n8) {
        int n9 = (n8 + 24) / 25;
        int n10 = 1;
        if (n9 <= n10) {
            Object object = (f0)this.getMViewBinding();
            if (object != null && (object = ((f0)object).t) != null) {
                c.g((View)object);
            }
        } else {
            Object object;
            Object object2 = (f0)this.getMViewBinding();
            if (object2 != null && (object2 = ((f0)object2).t) != null) {
                ((TabLayout)object2).removeAllTabs();
                object = new DownloadReDetectorShortTVFragment$b(this);
                ((TabLayout)object2).addOnTabSelectedListener((TabLayout$OnTabSelectedListener)object);
            }
            object2 = null;
            for (n10 = 0; n10 < n9; ++n10) {
                int n11 = n10 * 25;
                int n12 = n11 + 1;
                n11 = RangesKt.i(n11 + 25, n8);
                Object object3 = (f0)this.getMViewBinding();
                if (object3 == null || (object3 = ((f0)object3).t) == null) continue;
                TabLayout$Tab tabLayout$Tab = ((TabLayout)object3).newTab();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(n12);
                String string2 = "-";
                stringBuilder.append(string2);
                stringBuilder.append(n11);
                object = stringBuilder.toString();
                object = tabLayout$Tab.setText((CharSequence)object);
                ((TabLayout)object3).addTab((TabLayout$Tab)object);
            }
        }
    }

    private static final StartDownloadHelper m2() {
        StartDownloadHelper startDownloadHelper = new StartDownloadHelper();
        return startDownloadHelper;
    }

    private final void n1(DownloadListBean object) {
        boolean bl;
        Object object2 = ((DownloadListBean)object).getTags();
        if (object2 != null && !(bl = object2.isEmpty())) {
            object = ((DownloadListBean)object).getTags();
            Intrinsics.e(object);
            object2 = new t((List)object);
            object = (f0)this.getMViewBinding();
            if (object != null && (object = ((f0)object).s) != null) {
                Object object3 = ((View)object).getContext();
                Object object4 = new FlexboxLayoutManager((Context)object3);
                ((FlexboxLayoutManager)object4).c0(0);
                ((FlexboxLayoutManager)object4).d0(1);
                ((FlexboxLayoutManager)object4).e0(0);
                ((RecyclerView)object).setLayoutManager((RecyclerView$m)object4);
                object3 = ((View)object).getContext();
                object4 = new com.google.android.flexbox.d((Context)object3);
                int n8 = 3;
                ((com.google.android.flexbox.d)object4).l(n8);
                object3 = Utils.a();
                int n9 = R$drawable.space_short_tv_tag_decoration;
                object3 = androidx.core.content.b.getDrawable((Context)object3, n9);
                ((com.google.android.flexbox.d)object4).i((Drawable)object3);
                ((RecyclerView)object).addItemDecoration((RecyclerView$l)object4);
                ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            }
            return;
        }
        object = (f0)this.getMViewBinding();
        if (object != null && (object = ((f0)object).s) != null) {
            c.g((View)object);
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void n2(DownloadListBean downloadListBean) {
        Object object;
        DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment = this;
        int n8 = this.q;
        if (n8 == 0 && ((object = downloadListBean.getTotalEpisode()) == null || (n8 = ((Integer)object).intValue()) != 0)) {
            boolean bl;
            int n10;
            my.c c9;
            List list2;
            int n11;
            String string2;
            String string3;
            int n12;
            Object object2;
            Object object3;
            String string4;
            Object object4;
            Object object5;
            n8 = downloadReDetectorShortTVFragment.s;
            Object object6 = downloadListBean.getTotalEpisode();
            int n13 = 1;
            int n14 = object6 != null ? (Integer)object6 : n13;
            if (n8 > n14) {
                object = downloadListBean.getTotalEpisode();
                n8 = object != null ? (Integer)object : n13;
                downloadReDetectorShortTVFragment.s = n8;
            }
            if ((object = downloadReDetectorShortTVFragment.B) == null) {
                object5 = downloadListBean.getSubjectId();
                object4 = downloadListBean.getSubjectTitle();
                string4 = downloadListBean.getDescription();
                n8 = downloadListBean.getSubjectType();
                object3 = n8;
                int n15 = -1 >>> 5;
                object2 = null;
                n12 = 0;
                string3 = null;
                string2 = null;
                n11 = 0;
                list2 = null;
                c9 = null;
                long l8 = 0L;
                long l9 = 0L;
                int n16 = -72;
                downloadReDetectorShortTVFragment.B = object6 = new Subject((String)object5, (Integer)object3, (String)object4, null, null, null, string4, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, l8, null, null, l9, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, n16, n15, null);
            }
            object = downloadReDetectorShortTVFragment.B;
            n14 = 0;
            object6 = null;
            if (object != null) {
                object = ((Subject)object).getShortTVFavInfo();
            } else {
                n8 = 0;
                object = null;
            }
            if (object == null && (object = downloadReDetectorShortTVFragment.B) != null) {
                void var26_26;
                object3 = downloadListBean.getShortTVFavInfo();
                if (object3 != null) {
                    object3 = ((ShortTVFavInfo)object3).getFavoriteNum();
                } else {
                    n10 = 0;
                    object3 = null;
                }
                object4 = downloadListBean.getShortTVFavInfo();
                if (object4 != null) {
                    boolean n9 = ((ShortTVFavInfo)object4).getHasFavorite();
                } else {
                    boolean bl2 = false;
                    object4 = null;
                }
                object2 = downloadListBean.getShortTVFavInfo();
                object2 = object2 != null ? ((ShortTVFavInfo)object2).getFavoriteTime() : null;
                object5 = new ShortTVFavInfo((String)object3, (boolean)var26_26, (String)object2);
                ((Subject)object).setShortTVFavInfo((ShortTVFavInfo)object5);
            }
            downloadReDetectorShortTVFragment.q = n13;
            object = (f0)this.getMViewBinding();
            if (object != null && (object = ((f0)object).D) != null) {
                object5 = downloadListBean.getSubjectTitle();
                ((TextView)object).setText((CharSequence)object5);
            }
            if ((object = (f0)this.getMViewBinding()) != null && (object = ((f0)object).C) != null) {
                object5 = downloadListBean.getSubjectTitle();
                ((TextView)object).setText((CharSequence)object5);
            }
            object = (f0)this.getMViewBinding();
            object5 = "";
            if (object != null && (object = ((f0)object).m) != null) {
                object3 = f.a;
                object4 = this.requireContext();
                object2 = "requireContext(...)";
                Intrinsics.g(object4, (String)object2);
                object3 = ((f$a)object3).m((Context)object4);
                object4 = downloadListBean.getCover();
                if (object4 == null || (object4 = ((Cover)object4).getUrl()) == null) {
                    object4 = object5;
                }
                object3 = ((f$b)object3).g((String)object4);
                int n9 = R$color.module_04;
                object3 = ((f$b)object3).i(n9);
                int n15 = ((View)object).getWidth();
                object3 = ((f$b)object3).m(n15);
                int n16 = ((View)object).getHeight();
                object3 = ((f$b)object3).c(n16);
                object4 = downloadListBean.getCover();
                if (object4 == null || (object4 = ((Cover)object4).getThumbnail()) == null) {
                    object4 = object5;
                }
                object3 = ((f$b)object3).l((String)object4);
                ((f$b)object3).d((ImageView)object);
            }
            this.n1(downloadListBean);
            object = downloadListBean.getGenre();
            if (object != null && (n8 = object.length()) != 0) {
                object = new StringBuffer();
                object3 = downloadListBean.getReleaseDate();
                if (object3 != null && (n10 = object3.length()) > 0) {
                    object3 = c0.l(downloadListBean.getReleaseDate(), "yyyy-MM-dd");
                    object4 = Calendar.getInstance();
                    ((Calendar)object4).setTime((Date)object3);
                    n10 = ((Calendar)object4).get(n13);
                    object3 = String.valueOf(n10);
                    ((StringBuffer)object).append((String)object3);
                }
                object3 = downloadListBean.getGenre();
                object4 = " \u2022 ";
                if (object3 != null && (n10 = object3.length()) > 0) {
                    n10 = object.length();
                    if (n10 > 0) {
                        ((StringBuffer)object).append((String)object4);
                    }
                    if ((object2 = downloadListBean.getGenre()) != null) {
                        n11 = 4;
                        string3 = "\uff0c";
                        string2 = " \u2022 ";
                        bl = false;
                        string4 = null;
                        object6 = StringsKt.Q((String)object2, string3, string2, false, n11, null);
                    }
                    ((StringBuffer)object).append((String)object6);
                }
                if ((object6 = downloadListBean.getCountryName()) != null && (n14 = object6.length()) > 0) {
                    n14 = object.length();
                    if (n14 > 0) {
                        ((StringBuffer)object).append((String)object4);
                    }
                    object6 = downloadListBean.getCountryName();
                    ((StringBuffer)object).append((String)object6);
                }
                if ((object6 = (f0)this.getMViewBinding()) != null && (object6 = ((f0)object6).y) != null) {
                    ((TextView)object6).setText((CharSequence)object);
                }
            }
            if ((object = (f0)this.getMViewBinding()) != null && (object = ((f0)object).n) != null) {
                object6 = downloadListBean.getShortTVFavInfo();
                if (object6 != null) {
                    n14 = ((ShortTVFavInfo)object6).getHasFavorite() ? 1 : 0;
                } else {
                    n14 = 0;
                    object6 = null;
                }
                ((View)object).setSelected(n14 != 0);
            }
            if ((object = (f0)this.getMViewBinding()) != null && (object = ((f0)object).i) != null) {
                object6 = downloadListBean.getDescription();
                if (object6 == null) {
                    object6 = object5;
                }
                ((DownloadInfoExtendView)object).showData((String)object6);
            }
            if ((object = downloadReDetectorShortTVFragment.B) != null) {
                n8 = ((Subject)object).getTotalEpisode();
            } else {
                n8 = 0;
                object = null;
            }
            object6 = downloadListBean.getTotalEpisode();
            if (object6 != null) {
                n14 = (Integer)object6;
            } else {
                n14 = 0;
                object6 = null;
            }
            n8 = Math.max(n8, n14);
            if (n8 > 0) {
                downloadReDetectorShortTVFragment.m1(n8);
                object6 = null;
                for (n14 = 0; n14 < n8; n14 += 1) {
                    object3 = downloadReDetectorShortTVFragment.r;
                    if (object3 == null || (list2 = ((DownloadShortTvEpListAdapter)object3).getData()) == null) continue;
                    object3 = downloadReDetectorShortTVFragment.B;
                    object4 = object3 != null && (object3 = ((Subject)object3).getSubjectId()) != null ? object3 : object5;
                    n10 = downloadReDetectorShortTVFragment.s;
                    if (n14 < n10) {
                        n12 = n13;
                    } else {
                        n12 = 0;
                        string3 = null;
                    }
                    object3 = downloadReDetectorShortTVFragment.v;
                    object2 = n14;
                    bl = object3.containsKey(object2);
                    n11 = 8;
                    string2 = null;
                    object3 = c9;
                    c9 = new my.c((String)object4, n14, n12 != 0, false, bl, n11, null);
                    list2.add(c9);
                }
                object6 = downloadReDetectorShortTVFragment.r;
                if (object6 != null) {
                    ((RecyclerView$Adapter)object6).notifyItemRangeChanged(0, n8);
                }
            }
        }
    }

    private final void o1(int n8) {
        int n9 = this.s;
        if (n8 >= n9) {
            n8 = 0;
            this.L = false;
            Function0 function0 = this.M;
            if (function0 != null) {
                function0.invoke();
            }
            return;
        }
        int n10 = 20;
        if ((n9 -= n8) > n10) {
            this.w = n9 = n8 + 1;
            this.x = n8 += n10;
        } else {
            this.w = ++n8;
            this.x = n8 = n8 + n9 + -1;
        }
        this.loadData();
    }

    private final void o2(List list2, int n8, int n9) {
        Object object;
        int n10;
        DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment = this;
        Object object2 = list2;
        a$a a$a = lg.a.a;
        String string2 = this.getTAG();
        String string3 = "<get-TAG>(...)";
        Intrinsics.g(string2, string3);
        if (list2 != null) {
            n10 = list2.size();
            object = n10;
        } else {
            n10 = 0;
            object = null;
        }
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("updateList ,  size = ");
        ((StringBuilder)object3).append(object);
        object3 = ((StringBuilder)object3).toString();
        int n11 = 4;
        int n12 = 0;
        Object object4 = null;
        object = a$a;
        a$a.f(a$a, string2, (String)object3, false, n11, null);
        Object object5 = object2;
        object5 = (Collection)object2;
        if (object5 != null && (n10 = (int)(object5.isEmpty() ? 1 : 0)) == 0) {
            int n13;
            Object object6;
            String string4;
            long l8;
            ArrayList<Object> arrayList = new ArrayList<Object>();
            object = this.s0();
            long l9 = object != null && (object = ((DownloadResourcesDetectorViewModel)object).G()) != null && (object = (Long)((LiveData)object).f()) != null ? (l8 = ((Long)object).longValue()) : 0L;
            string2 = this.getTAG();
            Intrinsics.g(string2, string3);
            object = new StringBuilder();
            ((StringBuilder)object).append("before curTotalSize:");
            ((StringBuilder)object).append(l9);
            object3 = ((StringBuilder)object).toString();
            int n14 = 4;
            n12 = 0;
            object4 = null;
            object = a$a;
            n11 = n14;
            a$a.f(a$a, string2, (String)object3, false, n14, null);
            n10 = object5.size();
            int n15 = 0;
            string2 = null;
            int n16 = 0;
            object3 = null;
            while (true) {
                int n17;
                int n18;
                String string5;
                Object object7;
                a$a a$a2;
                n12 = 1;
                if (n15 >= n10) break;
                int n19 = n8 + n15 - n12;
                object5 = (DownloadBean)object2.get(n15);
                Object object8 = DownloadEsHelper.m.a();
                string4 = ((DownloadBean)object5).getResourceId();
                if (string4 == null) {
                    string4 = ((DownloadBean)object5).getUrl();
                }
                object6 = string4;
                object8 = ((DownloadEsHelper)object8).q(string4);
                int n20 = downloadReDetectorShortTVFragment.H;
                if (n20 != 0) {
                    if (object8 != null) {
                        ((DownloadBean)object8).setCheck(n12 != 0);
                    }
                    ((DownloadBean)object5).setCheck(n12 != 0);
                    object6 = ((DownloadBean)object5).getSize();
                    long l10 = object6 != null ? (Long)object6 : 0L;
                    l9 += l10;
                }
                if (object8 != null) {
                    object5 = ((DownloadBean)object5).getUploadBy();
                    ((DownloadBean)object8).setUploadBy((String)object5);
                    arrayList.add(object8);
                    ((DownloadBean)object8).setPosition(n19);
                    object5 = n19;
                    object6 = downloadReDetectorShortTVFragment.u;
                    object6.put(object5, object8);
                    a$a2 = lg.a.a;
                    object5 = this.getTAG();
                    Intrinsics.g(object5, string3);
                    n20 = ((DownloadBean)object8).getEp();
                    int n21 = ((DownloadBean)object8).getStatus();
                    object7 = new StringBuilder();
                    ((StringBuilder)object7).append("in download ep:");
                    ((StringBuilder)object7).append(n20);
                    object4 = ", status:";
                    ((StringBuilder)object7).append((String)object4);
                    ((StringBuilder)object7).append(n21);
                    string5 = ((StringBuilder)object7).toString();
                    n18 = 4;
                    a$a.f(a$a2, (String)object5, string5, false, n18, null);
                } else {
                    ((DownloadBean)object5).setPosition(n19);
                    arrayList.add(object5);
                    object4 = n19;
                    object7 = downloadReDetectorShortTVFragment.u;
                    object7.put(object4, object5);
                }
                if (object8 != null && (n12 = ((DownloadBean)object8).isUnable()) == (n17 = 1)) {
                    downloadReDetectorShortTVFragment.I = n12 = downloadReDetectorShortTVFragment.I + n17;
                    object4 = n19;
                    downloadReDetectorShortTVFragment.v.put(object4, object8);
                    a$a2 = lg.a.a;
                    object4 = this.getTAG();
                    Intrinsics.g(object4, string3);
                    int n22 = downloadReDetectorShortTVFragment.I;
                    object5 = new StringBuilder();
                    ((StringBuilder)object5).append("unable index:");
                    ((StringBuilder)object5).append(n19);
                    object7 = "\uff0c plus size = ";
                    ((StringBuilder)object5).append((String)object7);
                    ((StringBuilder)object5).append(n22);
                    string5 = ((StringBuilder)object5).toString();
                    n18 = 4;
                    a$a.v(a$a2, (String)object4, string5, false, n18, null);
                    object4 = downloadReDetectorShortTVFragment.r;
                    if (object4 != null && (object4 = ((DownloadShortTvEpListAdapter)object4).getData()) != null) {
                        n12 = object4.size();
                    } else {
                        n12 = 0;
                        object4 = null;
                    }
                    if (n19 < n12) {
                        object3 = downloadReDetectorShortTVFragment.r;
                        if (object3 != null && (object3 = ((DownloadShortTvEpListAdapter)object3).getData()) != null) {
                            object3 = (my.c)CollectionsKt.l0((List)object3, n19);
                        } else {
                            n16 = 0;
                            object3 = null;
                        }
                        if (object3 != null) {
                            n12 = 1;
                            ((my.c)object3).e(n12 != 0);
                        }
                        n16 = 1;
                    }
                }
                ++n15;
            }
            if (n16 != 0 && (object = downloadReDetectorShortTVFragment.r) != null) {
                n15 = 1;
                n16 = n8 + -1;
                n13 = list2.size();
                ((RecyclerView$Adapter)object).notifyItemRangeChanged(n16, n13);
            }
            object6 = lg.a.a;
            String string6 = this.getTAG();
            Intrinsics.g(string6, string3);
            object2 = new StringBuilder();
            object = "update data curTotalSize:";
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(l9);
            string4 = ((StringBuilder)object2).toString();
            int n23 = 4;
            a$a.v((a$a)object6, string6, string4, false, n23, null);
            object2 = this.s0();
            if (object2 != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).G()) != null) {
                object = l9;
                ((b0)object2).q(object);
            }
            if ((object2 = this.getLogViewConfig()) != null) {
                n10 = 1;
                ((hj.b)object2).k(n10 != 0);
            }
            if ((object2 = this.getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
                n10 = arrayList.size();
                object = String.valueOf(n10);
                string2 = "size";
                object2.put(string2, object);
            }
            n13 = n9;
            downloadReDetectorShortTVFragment.o1(n9);
            return;
        }
        boolean bl = false;
        object2 = null;
        downloadReDetectorShortTVFragment.L = false;
        object2 = downloadReDetectorShortTVFragment.M;
        if (object2 != null) {
            object2.invoke();
        }
    }

    private final void p1() {
        int n8;
        int n9 = 1;
        Object object = this.s0();
        if (object != null && (object = ((DownloadResourcesDetectorViewModel)object).F()) != null && (object = (Map)((LiveData)object).f()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        Object object2 = lg.a.a;
        Object object3 = this.getTAG();
        Intrinsics.g(object3, "<get-TAG>(...)");
        int n10 = this.s;
        int n11 = this.v.size();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("checkSelectAll, selectedCount: ");
        stringBuilder.append(n8);
        stringBuilder.append(", curUnlockCount:");
        stringBuilder.append(n10);
        stringBuilder.append(", downloadize:");
        stringBuilder.append(n11);
        String string2 = stringBuilder.toString();
        int n12 = 4;
        n11 = 0;
        a$a.f((a$a)object2, (String)object3, string2, false, n12, null);
        int n13 = this.s;
        object3 = this.v;
        int n14 = object3.size();
        if (n8 == (n13 -= n14)) {
            n13 = n9;
        } else {
            n13 = 0;
            object2 = null;
        }
        this.H = n13;
        object2 = (f0)this.getMViewBinding();
        if (object2 != null && (object2 = ((f0)object2).k) != null) {
            n14 = this.H ? 1 : 0;
            ((View)object2).setSelected(n14 != 0);
        }
        if ((object2 = (f0)this.getMViewBinding()) != null && (object2 = ((f0)object2).w) != null) {
            if (n8 > 0) {
                n14 = n9;
            } else {
                n14 = 0;
                object3 = null;
            }
            if (n14 != 0) {
                n14 = 0;
                object3 = null;
            } else {
                n14 = 8;
            }
            ((View)object2).setVisibility(n14);
            object3 = Utils.a();
            n10 = R$string.download_ep_selected_count;
            object = String.valueOf(n8);
            Object object4 = new Object[n9];
            object4[0] = object;
            object4 = ((Context)object3).getString(n10, object4);
            ((TextView)object2).setText((CharSequence)object4);
        }
    }

    private final void q1(String object, String object2, String object3, String string2, String object4, String string3, String string4) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("page_from", (String)object2);
        object2 = "subject_id";
        hashMap.put((String)object2, (String)object3);
        String string5 = "post_id";
        hashMap.put(string5, string2);
        hashMap.put("ops", (String)object4);
        string2 = "resource_id";
        hashMap.put(string2, string3);
        hashMap.put("task_id", string4);
        string4 = this.F;
        hashMap.put("module_name", string4);
        object4 = hj.i.a;
        string4 = "download_click";
        if (object == null) {
            object = string4;
        }
        ((hj.i)object4).p((String)object, hashMap);
        object = new Bundle();
        ((BaseBundle)object).putString(string2, string3);
        ((BaseBundle)object).putString((String)object2, (String)object3);
        object2 = e.a;
        object3 = this.getContext();
        ((e)object2).l(string4, (Bundle)object, (Context)object3);
    }

    private final View r1() {
        LayoutInflater layoutInflater = LayoutInflater.from(this.requireContext());
        int n8 = R$layout.layout_download_short_tv_loading;
        Object object = (f0)this.getMViewBinding();
        object = object != null ? ((f0)object).h : null;
        return layoutInflater.inflate(n8, (ViewGroup)object, false);
    }

    /*
     * WARNING - void declaration
     */
    private final View s1(Context object, String string2, boolean bl) {
        void var3_6;
        Object object2;
        Enum enum_ = DefaultView$ModelStyle.MODEL_STYLE_NIGHT;
        DefaultView defaultView = new DefaultView((Context)object, (DefaultView$ModelStyle)enum_);
        enum_ = DefaultView$DefaultViewStyle.STYLE_DES_BTN;
        defaultView.setStyle((DefaultView$DefaultViewStyle)enum_);
        defaultView.setDescText(string2);
        int n8 = -1;
        defaultView.setDescTextColor(n8);
        enum_ = DefaultView$DefaultViewStyle.STYLE_NO_IMAGE;
        defaultView.setStyle((DefaultView$DefaultViewStyle)enum_);
        int n9 = 8;
        if (bl) {
            boolean bl2 = false;
            object2 = null;
        } else {
            int n10 = n9;
        }
        defaultView.setBtnVisibility((int)var3_6);
        int n11 = com.tn.lib.widget.R$string.go_to_setting;
        object2 = ((Context)object).getString(n11);
        String string3 = "getString(...)";
        Intrinsics.g(object2, string3);
        defaultView.setBtnText((CharSequence)object2);
        defaultView.setTipOperationVisibility(n9);
        object2 = Utils.a();
        int n12 = R$drawable.download_empty_btn_bg;
        object2 = androidx.core.content.b.getDrawable((Context)object2, n12);
        defaultView.setBtnBg((Drawable)object2);
        defaultView.setBtnTextColor(n8);
        defaultView.setBackgroundColor(0);
        object2 = new h4(defaultView);
        defaultView.setBtnClickListener((View.OnClickListener)object2);
        defaultView.setLeftBtnVisibility(0);
        int n13 = com.transsion.baseui.R$string.retry_text;
        object = ((Context)object).getString(n13);
        Intrinsics.g(object, string3);
        defaultView.setLeftBtnText((CharSequence)object);
        object = Utils.a();
        int n14 = R$drawable.download_empty_btn_bg;
        object = androidx.core.content.b.getDrawable((Context)object, n14);
        defaultView.setLeftBtnBg((Drawable)object);
        defaultView.setLeftBtnTextColor(n8);
        object = new i4(this, defaultView);
        defaultView.setLeftBtnClickListener((View.OnClickListener)object);
        defaultView.setTitleViewVisibility(n9);
        int n15 = a0.a(16.0f);
        n8 = a0.a(110.0f);
        defaultView.setPadding(n15, n8, n15, 0);
        defaultView.setVisibility(0);
        return defaultView;
    }

    private final void showLoading() {
        Object object = (f0)this.getMViewBinding();
        if (object != null && (object = ((f0)object).h) != null) {
            ((ViewGroup)object).removeAllViews();
            ((View)object).setVisibility(0);
            View view = this.r1();
            ((ViewGroup)object).addView(view);
        }
    }

    private final void showNotNetError() {
        Object object = (f0)this.getMViewBinding();
        if (object != null && (object = ((f0)object).h) != null) {
            ((ViewGroup)object).removeAllViews();
            ((View)object).setVisibility(0);
            View view = this.w1();
            ((ViewGroup)object).addView(view);
        }
    }

    private static final void t1(DefaultView object, View view) {
        object = Result.Companion;
        NetworkUtils.v();
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            Object object2 = ResultKt.a(throwable);
            Result.constructor-impl(object2);
        }
    }

    private static final void u1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, DefaultView defaultView, View view) {
        downloadReDetectorShortTVFragment.showLoading();
        downloadReDetectorShortTVFragment.loadData();
        defaultView.setVisibility(8);
    }

    private final View v1() {
        Context context = this.requireContext();
        Intrinsics.g(context, "requireContext(...)");
        Object object = Utils.a();
        int n8 = com.tn.lib.widget.R$string.error_load_failed;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        return this.s1(context, (String)object, false);
    }

    private final View w1() {
        Context context = this.requireContext();
        Intrinsics.g(context, "requireContext(...)");
        Object object = Utils.a();
        int n8 = com.tn.lib.widget.R$string.no_network_title;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        return this.s1(context, (String)object, true);
    }

    private final ShortTVPlayDao x1() {
        return (ShortTVPlayDao)this.o.getValue();
    }

    private final ry.f y1() {
        return (ry.f)this.p.getValue();
    }

    private final StartDownloadHelper z1() {
        return (StartDownloadHelper)this.n.getValue();
    }

    public f0 A1(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = f0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        View.OnClickListener onClickListener;
        Object object = (f0)this.getMViewBinding();
        if (object != null && (object = ((f0)object).l) != null) {
            onClickListener = new v3(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (f0)this.getMViewBinding()) != null && (object = ((f0)object).G) != null) {
            onClickListener = new g4(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (f0)this.getMViewBinding()) != null && (object = ((f0)object).n) != null) {
            onClickListener = new j4(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (f0)this.getMViewBinding()) != null && (object = ((f0)object).o) != null) {
            onClickListener = new k4(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (f0)this.getMViewBinding()) != null && (object = ((f0)object).A) != null) {
            onClickListener = new l4(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (f0)this.getMViewBinding()) != null && (object = ((f0)object).k) != null) {
            onClickListener = new m4(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (f0)this.getMViewBinding()) != null && (object = ((f0)object).d) != null) {
            onClickListener = new n4(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    public void initViewData() {
        this.initView();
        this.b2();
    }

    public void initViewModel() {
        Object object;
        Object object2;
        Object object3;
        Object object4 = this.getParentFragment();
        if (object4 != null) {
            object3 = this.s0();
            if (object3 != null && (object3 = ((DownloadResourcesDetectorViewModel)object3).F()) != null) {
                object2 = new o4(this);
                object = new DownloadReDetectorShortTVFragment$e((Function1)object2);
                ((LiveData)object3).j((u)object4, (androidx.lifecycle.c0)object);
            }
            if ((object3 = this.s0()) != null && (object3 = ((DownloadResourcesDetectorViewModel)object3).G()) != null) {
                object2 = new p4(this);
                object = new DownloadReDetectorShortTVFragment$e((Function1)object2);
                ((LiveData)object3).j((u)object4, (androidx.lifecycle.c0)object);
            }
            if ((object3 = this.s0()) != null && (object3 = ((DownloadResourcesDetectorViewModel)object3).I()) != null) {
                object2 = new q4(this);
                object = new DownloadReDetectorShortTVFragment$e((Function1)object2);
                ((LiveData)object3).j((u)object4, (androidx.lifecycle.c0)object);
            }
            if ((object3 = this.s0()) != null && (object3 = ((DownloadResourcesDetectorViewModel)object3).E()) != null) {
                object2 = new w3();
                object = new DownloadReDetectorShortTVFragment$e((Function1)object2);
                ((LiveData)object3).j((u)object4, (androidx.lifecycle.c0)object);
            }
        }
        object4 = this.getContext();
        Intrinsics.f(object4, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        object = object4;
        object = (AppCompatActivity)object4;
        x3 x32 = new x3(this);
        object4 = AppScopeVMlProvider.INSTANCE;
        object3 = FlowEventBus.class;
        object2 = object4 = ((AppScopeVMlProvider)object4).getApplicationScopeViewModel((Class)object3);
        object2 = (FlowEventBus)object4;
        Object object5 = uy.c.class.getName();
        Intrinsics.g(object5, "getName(...)");
        Object object6 = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        ((FlowEventBus)object2).observeEvent((u)object, (String)object5, (Lifecycle$State)((Object)object6), a22, false, x32);
        object4 = this.getParentFragment();
        if (object4 != null) {
            int n8 = b.a.b().getInt("download_last_resolution", 0);
            object2 = DownloadListManager.m;
            object = ((DownloadListManager$a)object2).a();
            ((DownloadListManager)object).r(n8);
            object2 = ((DownloadListManager$a)object2).a().A();
            object3 = n8;
            object3 = (b0)((ConcurrentHashMap)object2).get(object3);
            if (object3 != null) {
                object2 = new y3(this);
                object = new DownloadReDetectorShortTVFragment$e((Function1)object2);
                ((LiveData)object3).j((u)object4, (androidx.lifecycle.c0)object);
            }
        }
        object5 = lg.a.a;
        object6 = this.getTAG();
        Intrinsics.g(object6, "<get-TAG>(...)");
        a$a.f((a$a)object5, (String)object6, "initViewModel ,loadData", false, 4, null);
        this.showLoading();
        this.loadData();
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public void onCreate(Bundle object) {
        int n8;
        int n9;
        int n10;
        void var5_8;
        Object object2;
        String string2;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        Object object3 = "";
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "extra_page_from")) == null) {
            object = object3;
        }
        this.z = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "extra_last_page_from")) == null) {
            object = object3;
        }
        this.A = object;
        object = this.getArguments();
        string2 = null;
        if (object != null) {
            object2 = "extra_subject";
            object = ((Bundle)object).getSerializable((String)object2);
        } else {
            boolean n92 = false;
            object = null;
        }
        this.B = object = (Subject)object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "extra_subject_id"))) == null) {
            object = object3;
        }
        this.C = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "extra_ops"))) == null) {
            object = object3;
        }
        this.E = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "extra_module_name"))) == null) {
            object = object3;
        }
        this.F = object;
        object = this.getArguments();
        if (object != null) {
            object2 = "extra_download_scroll_to_download";
            boolean bl = ((BaseBundle)object).getBoolean((String)object2);
        } else {
            boolean bl = false;
            object = null;
        }
        this.G = var5_8;
        object = this.B;
        if (object != null) {
            if (object != null) {
                object = ((Subject)object).getSubjectId();
            } else {
                boolean bl = false;
                object = null;
            }
            this.C = object;
        }
        object = d0.a;
        object2 = this.B;
        if (object2 != null && (object2 = ((Subject)object2).getSubjectId()) != null) {
            object3 = object2;
        }
        this.s = n10 = ((d0)object).c((String)object3);
        this.t = n9 = ((d0)object).e();
        int n11 = this.s;
        n10 = 20;
        if (n11 > n10) {
            n8 = n10;
        }
        this.x = n8;
        object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            object3 = "page_from";
            object2 = this.z;
            object.put(object3, object2);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object3 = "last_page_from";
            object2 = this.A;
            object.put(object3, object2);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object3 = this.B;
            if (object3 != null) {
                string2 = ((Subject)object3).getSubjectId();
            }
            object3 = "subject_id";
            object.put(object3, string2);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object3 = "ops";
            string2 = this.E;
            object.put(object3, string2);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object3 = "type";
            string2 = "2";
            object.put(object3, string2);
        }
        object2 = this.y1();
        String string3 = this.C;
        ry.f.d((ry.f)object2, string3, "dialog_minitv_download", null, 4, null);
    }

    public void onDestroy() {
        Object object = DownloadListManager.m;
        DownloadListManager downloadListManager = ((DownloadListManager$a)object).a();
        downloadListManager.Y(null);
        object = ((DownloadListManager$a)object).a();
        object = ((DownloadListManager)object).A();
        try {
            ((ConcurrentHashMap)object).clear();
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        super.onDestroy();
    }

    public void onStart() {
        super.onStart();
        this.initHistory();
    }

    public void retryLoadData() {
        int n8;
        Object object = this.r;
        if (object != null && (object = ((DownloadShortTvEpListAdapter)object).getData()) != null && (n8 = object.size()) == 0) {
            this.showLoading();
            this.loadData();
        }
    }
}

