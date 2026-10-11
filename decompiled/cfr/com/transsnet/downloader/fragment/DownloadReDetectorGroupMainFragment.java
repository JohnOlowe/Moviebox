/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import com.noober.background.drawable.DrawableCreator$Builder;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager$Companion;
import com.transsion.ad.strategy.d;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baselib.helper.f;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.DownloadResolutionItem;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.moviedetailapi.bean.DubsInfoData;
import com.transsion.moviedetailapi.bean.ResolutionItem;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.wrapperad.view.DownloadMovieAdView;
import com.transsnet.downloader.R$drawable;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$mipmap;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.fragment.DownloadReDetectorBaseFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment$a;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment$a;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment$b;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment$c;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment$initView$4$2;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment$onDownload$2;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment$special$$inlined$activityViewModels$default$1;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment$special$$inlined$activityViewModels$default$2;
import com.transsnet.downloader.fragment.b2;
import com.transsnet.downloader.fragment.c2;
import com.transsnet.downloader.fragment.d2;
import com.transsnet.downloader.fragment.e2;
import com.transsnet.downloader.fragment.f2;
import com.transsnet.downloader.fragment.g2;
import com.transsnet.downloader.fragment.h2;
import com.transsnet.downloader.fragment.i2;
import com.transsnet.downloader.fragment.j2;
import com.transsnet.downloader.fragment.k2;
import com.transsnet.downloader.fragment.l2;
import com.transsnet.downloader.fragment.m2;
import com.transsnet.downloader.fragment.n2;
import com.transsnet.downloader.fragment.o2;
import com.transsnet.downloader.fragment.p2;
import com.transsnet.downloader.fragment.q2;
import com.transsnet.downloader.fragment.r2;
import com.transsnet.downloader.fragment.s2;
import com.transsnet.downloader.fragment.t2;
import com.transsnet.downloader.fragment.u2;
import com.transsnet.downloader.fragment.v2;
import com.transsnet.downloader.manager.StartDownloadHelper;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.util.b0;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.DownloadListManager$a;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import com.transsnet.downloader.viewmodel.k0;
import com.transsnet.downloader.widget.DownloadGridTabView;
import com.transsnet.downloader.widget.DownloadResolutionTabView;
import com.transsnet.downloader.widget.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import nh.m;
import py.a0;
import ti.n;
import uh.b$a;

public final class DownloadReDetectorGroupMainFragment
extends DownloadReDetectorBaseFragment {
    public static final DownloadReDetectorGroupMainFragment$a O;
    private int A;
    private ORCommonNavigator B;
    private int C;
    private int D;
    private CopyOnWriteArrayList E;
    private Integer F;
    private int G;
    private String H;
    private boolean I;
    private final Lazy J;
    private final Lazy K;
    private final Lazy L;
    private String M;
    private String N;
    private String l;
    private String m;
    private Subject n;
    private String o;
    private String p;
    private String q;
    private String r;
    private String s;
    private boolean t;
    private boolean u;
    private long v;
    private String w;
    private final n0 x;
    private DownloadReDetectorGroupFragment y;
    private int z;

    static {
        DownloadReDetectorGroupMainFragment$a downloadReDetectorGroupMainFragment$a;
        O = downloadReDetectorGroupMainFragment$a = new DownloadReDetectorGroupMainFragment$a(null);
    }

    public DownloadReDetectorGroupMainFragment() {
        boolean bl;
        String string2;
        this.l = string2 = "";
        this.m = string2;
        this.t = bl = true;
        this.w = string2;
        Object object = o0.a(y0.b());
        this.x = object;
        this.A = bl ? 1 : 0;
        Object object2 = new CopyOnWriteArrayList();
        this.E = object2;
        object2 = new t2();
        this.J = object2 = LazyKt.b((Function0)object2);
        object2 = new u2(this);
        this.K = object2 = LazyKt.b((Function0)object2);
        object2 = Reflection.b(k0.class);
        object = new DownloadReDetectorGroupMainFragment$special$$inlined$activityViewModels$default$1(this);
        DownloadReDetectorGroupMainFragment$special$$inlined$activityViewModels$default$2 downloadReDetectorGroupMainFragment$special$$inlined$activityViewModels$default$2 = new DownloadReDetectorGroupMainFragment$special$$inlined$activityViewModels$default$2(this);
        this.L = object2 = FragmentViewModelLazyKt.a(this, (KClass)object2, (Function0)object, downloadReDetectorGroupMainFragment$special$$inlined$activityViewModels$default$2);
        this.M = string2;
        this.N = string2;
    }

    private final void A1(List list2, int n8) {
        Object object;
        Object object2 = (a0)this.getMViewBinding();
        if (object2 != null && (object2 = ((a0)object2).A) != null) {
            object = new v2(this);
            ((DownloadResolutionTabView)object2).setAudioClickListener((Function0)object);
        }
        if ((object2 = this.getParentFragment()) != null && (object = this.s0()) != null && (object = ((DownloadResourcesDetectorViewModel)object).o()) != null) {
            c2 c22 = new c2(this);
            DownloadReDetectorGroupMainFragment$c downloadReDetectorGroupMainFragment$c = new DownloadReDetectorGroupMainFragment$c(c22);
            ((LiveData)object).j((u)object2, downloadReDetectorGroupMainFragment$c);
        }
        if ((object2 = (a0)this.getMViewBinding()) != null && (object2 = ((a0)object2).A) != null) {
            object = new d2(this);
            ((DownloadResolutionTabView)object2).setAudioItemClickListener((Function2)object);
        }
        if ((object2 = (a0)this.getMViewBinding()) != null && (object2 = ((a0)object2).A) != null) {
            ((DownloadResolutionTabView)object2).setAudioContentData(list2, n8);
        }
    }

    private static final Unit B1(DownloadReDetectorGroupMainFragment object) {
        if ((object = ((DownloadReDetectorBaseFragment)object).s0()) != null && (object = ((DownloadResourcesDetectorViewModel)object).p()) != null) {
            int n8 = 9;
            Integer n9 = n8;
            ((androidx.lifecycle.b0)object).q(n9);
        }
        return Unit.a;
    }

    private static final Unit C1(DownloadReDetectorGroupMainFragment object, DubsInfo object2) {
        String string2 = ((DubsInfo)object2).getSubjectId();
        if (string2 != null) {
            Object object3 = (a0)((PageStatusFragment)object).getMViewBinding();
            if (object3 != null && (object3 = ((a0)object3).f) != null) {
                c.k((View)object3);
            }
            ((DownloadReDetectorGroupMainFragment)object).o = string2;
            object3 = ((DownloadReDetectorBaseFragment)object).s0();
            if (object3 != null && (object3 = ((DownloadResourcesDetectorViewModel)object3).g()) != null) {
                ((androidx.lifecycle.b0)object3).q(string2);
            }
            if ((object3 = ((DownloadReDetectorBaseFragment)object).s0()) != null) {
                ((DownloadResourcesDetectorViewModel)object3).u(string2);
            }
            if ((object = (a0)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((a0)object).A) != null) {
                object2 = ((DubsInfo)object2).getLanName();
                ((DownloadResolutionTabView)object).updateAudioTrack((String)object2);
            }
        }
        return Unit.a;
    }

    private static final Unit D1(DownloadReDetectorGroupMainFragment object, int n8, DubsInfo dubsInfo) {
        Intrinsics.h(dubsInfo, "item");
        String string2 = dubsInfo.getSubjectId();
        if (string2 != null) {
            String string3;
            Object object2 = (a0)((PageStatusFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((a0)object2).f) != null) {
                c.k((View)object2);
            }
            ((DownloadReDetectorGroupMainFragment)object).o = string2;
            object2 = ((DownloadReDetectorBaseFragment)object).s0();
            if (object2 != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).g()) != null) {
                string3 = ((DownloadReDetectorGroupMainFragment)object).o;
                ((androidx.lifecycle.b0)object2).q(string3);
            }
            ((DownloadReDetectorBaseFragment)object).getTAG();
            object2 = new StringBuilder();
            string3 = "initAudioTab: \u5207\u6362\u97f3\u8f68\u5230:";
            ((StringBuilder)object2).append(string3);
            ((StringBuilder)object2).append(dubsInfo);
            object = ((DownloadReDetectorBaseFragment)object).s0();
            if (object != null) {
                ((DownloadResourcesDetectorViewModel)object).u(string2);
            }
        }
        return Unit.a;
    }

    private final void E1(List list2) {
        Object object = (a0)this.getMViewBinding();
        if (object != null && (object = ((a0)object).z) != null) {
            n2 n22 = new n2(this, list2);
            ((DownloadGridTabView)object).setItemClickCallback(n22);
            ((DownloadGridTabView)object).setDataList(list2);
        }
    }

    private static final Unit F1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, List object, int n8, e object2) {
        Intrinsics.h(object2, "item");
        a$a a$a = a.a;
        String string2 = downloadReDetectorGroupMainFragment.getTAG();
        Intrinsics.g(string2, "<get-TAG>(...)");
        object2 = downloadReDetectorGroupMainFragment.F;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("ep tab click, resolution:");
        ((StringBuilder)object3).append(object2);
        object2 = ", index:";
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(n8);
        String string3 = ((StringBuilder)object3).toString();
        int n9 = 4;
        a$a.f(a$a, string2, string3, false, n9, null);
        object = ((e)object.get(n8)).a();
        downloadReDetectorGroupMainFragment.Z1((String)object);
        object = downloadReDetectorGroupMainFragment.F;
        if (object != null) {
            int n10 = ((Number)object).intValue();
            int n11 = downloadReDetectorGroupMainFragment.G;
            string3 = downloadReDetectorGroupMainFragment.o;
            int n12 = 40;
            object3 = downloadReDetectorGroupMainFragment;
            n9 = n8;
            DownloadReDetectorGroupMainFragment.e2(downloadReDetectorGroupMainFragment, n10, n11, string3, null, n8, false, n12, null);
        }
        return Unit.a;
    }

    private final void G1(List list2, int n8) {
        Object object = (a0)this.getMViewBinding();
        if (object != null && (object = ((a0)object).A) != null) {
            e2 e22 = new e2(this);
            ((DownloadResolutionTabView)object).setResolutionItemClickListener(e22);
        }
        if ((object = (a0)this.getMViewBinding()) != null && (object = ((a0)object).A) != null) {
            ((DownloadResolutionTabView)object).setResolutionContentData(list2, n8);
        }
    }

    public static /* synthetic */ Unit H0(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, DubsInfoData dubsInfoData) {
        return DownloadReDetectorGroupMainFragment.P1(downloadReDetectorGroupMainFragment, dubsInfoData);
    }

    private static final Unit H1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, int n8, DownloadResolutionItem downloadResolutionItem) {
        Intrinsics.h(downloadResolutionItem, "item");
        int n9 = downloadResolutionItem.getResolution();
        downloadReDetectorGroupMainFragment.b2(n9);
        int n10 = downloadResolutionItem.getResolution();
        String string2 = downloadReDetectorGroupMainFragment.o;
        DownloadReDetectorGroupMainFragment.e2(downloadReDetectorGroupMainFragment, n10, n8, string2, null, 0, false, 24, null);
        return Unit.a;
    }

    public static /* synthetic */ void I0(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, View view) {
        DownloadReDetectorGroupMainFragment.N1(downloadReDetectorGroupMainFragment, view);
    }

    private final void I1() {
        Object object;
        Object object2 = this.getParentFragment();
        if (object2 != null && (object = this.s0()) != null && (object = ((DownloadResourcesDetectorViewModel)object).z()) != null) {
            f2 f22 = new f2(this);
            DownloadReDetectorGroupMainFragment$c downloadReDetectorGroupMainFragment$c = new DownloadReDetectorGroupMainFragment$c(f22);
            ((LiveData)object).j((u)object2, downloadReDetectorGroupMainFragment$c);
        }
        if ((object2 = (a0)this.getMViewBinding()) != null && (object2 = ((a0)object2).A) != null) {
            object = new g2(this);
            ((DownloadResolutionTabView)object2).setSeasonClickListener((Function0)object);
        }
    }

    public static /* synthetic */ void J0(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, View view) {
        DownloadReDetectorGroupMainFragment.L1(downloadReDetectorGroupMainFragment, view);
    }

    private static final Unit J1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, Integer object) {
        int n8;
        int n9;
        Object object2 = (a0)downloadReDetectorGroupMainFragment.getMViewBinding();
        if (object2 != null && (object2 = ((a0)object2).A) != null) {
            Intrinsics.e(object);
            n9 = (Integer)object;
            ((DownloadResolutionTabView)object2).setSeason(n9);
        }
        int n10 = (object2 = downloadReDetectorGroupMainFragment.F) != null ? (Integer)object2 : 360;
        int n11 = downloadReDetectorGroupMainFragment.G;
        String string2 = downloadReDetectorGroupMainFragment.o;
        int n12 = 16;
        DownloadReDetectorGroupMainFragment.e2(downloadReDetectorGroupMainFragment, n10, n11, string2, (Integer)object, 0, false, n12, null);
        downloadReDetectorGroupMainFragment.m1();
        object = (DownloadListBean)downloadReDetectorGroupMainFragment.v1().s().f();
        if (object != null && (object = ((DownloadListBean)object).getResolution()) != null) {
            n8 = (Integer)object;
        } else {
            object = b.a.b();
            object2 = "download_last_resolution";
            n9 = 0;
            n8 = ((MMKV)object).getInt((String)object2, 0);
        }
        downloadReDetectorGroupMainFragment.b2(n8);
        return Unit.a;
    }

    public static /* synthetic */ Unit K0(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, int n8, DownloadResolutionItem downloadResolutionItem) {
        return DownloadReDetectorGroupMainFragment.H1(downloadReDetectorGroupMainFragment, n8, downloadResolutionItem);
    }

    private static final Unit K1(DownloadReDetectorGroupMainFragment object) {
        if ((object = ((DownloadReDetectorBaseFragment)object).s0()) != null && (object = ((DownloadResourcesDetectorViewModel)object).p()) != null) {
            int n8 = 8;
            Integer n9 = n8;
            ((androidx.lifecycle.b0)object).q(n9);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit L0(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, DubsInfo dubsInfo) {
        return DownloadReDetectorGroupMainFragment.C1(downloadReDetectorGroupMainFragment, dubsInfo);
    }

    private static final void L1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, View view) {
        downloadReDetectorGroupMainFragment.m0();
    }

    public static /* synthetic */ Unit M0(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, int n8, ResourcesSeasonList resourcesSeasonList) {
        return DownloadReDetectorGroupMainFragment.R1(downloadReDetectorGroupMainFragment, n8, resourcesSeasonList);
    }

    private static final void M1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, View view) {
        downloadReDetectorGroupMainFragment.X1();
    }

    public static /* synthetic */ Unit N0(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, int n8, DubsInfo dubsInfo) {
        return DownloadReDetectorGroupMainFragment.D1(downloadReDetectorGroupMainFragment, n8, dubsInfo);
    }

    private static final void N1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, View view) {
        downloadReDetectorGroupMainFragment.X1();
    }

    public static /* synthetic */ Unit O0(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, Integer n8) {
        return DownloadReDetectorGroupMainFragment.J1(downloadReDetectorGroupMainFragment, n8);
    }

    private static final void O1(DownloadReDetectorGroupMainFragment object, View object2) {
        Object object3;
        Object object4;
        object2 = nh.m.a;
        boolean n8 = ((m)object2).e();
        if (!n8) {
            object = uh.b.a;
            int n9 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n9);
            return;
        }
        object2 = ((DownloadReDetectorGroupMainFragment)object).E;
        boolean bl = ((CopyOnWriteArrayList)object2).isEmpty();
        if (bl) {
            object = uh.b.a;
            int n10 = R$string.download_unselected_tips;
            ((b$a)object).d(n10);
            return;
        }
        object2 = (DownloadBean)CollectionsKt.k0(((DownloadReDetectorGroupMainFragment)object).E);
        if (object2 != null) {
            object4 = b.a.b();
            object3 = "download_last_resolution";
            int n11 = ((DownloadBean)object2).getResolution();
            ((MMKV)object4).putInt((String)object3, n11);
        }
        if ((object2 = (a0)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((a0)object2).B) != null) {
            ((DownloadMovieAdView)object2).download();
        }
        a$a.f(a.a, "premium_d", "DownloadReDetectorGroupMainFragment --> btnDownload{} --> \u70b9\u8fdb\u4e0b\u8f7d\u6309\u94ae", false, 4, null);
        object2 = super.u1().b();
        object4 = Boolean.TRUE;
        ((androidx.lifecycle.b0)object2).q(object4);
        object3 = androidx.lifecycle.v.a((u)object);
        DownloadReDetectorGroupMainFragment$initView$4$2 downloadReDetectorGroupMainFragment$initView$4$2 = new DownloadReDetectorGroupMainFragment$initView$4$2((DownloadReDetectorGroupMainFragment)object, null);
        i.d((n0)object3, null, null, downloadReDetectorGroupMainFragment$initView$4$2, 3, null);
    }

    public static /* synthetic */ void P0(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        DownloadReDetectorGroupMainFragment.U1(downloadReDetectorGroupMainFragment);
    }

    private static final Unit P1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, DubsInfoData object) {
        if (object != null && (object = ((DubsInfoData)object).getDubs()) != null) {
            boolean bl = object.isEmpty();
            int n8 = 0;
            if (bl) {
                DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel;
                String string2 = downloadReDetectorGroupMainFragment.o;
                if (string2 != null && (downloadResourcesDetectorViewModel = downloadReDetectorGroupMainFragment.s0()) != null) {
                    downloadResourcesDetectorViewModel.u(string2);
                }
            } else {
                boolean bl2;
                String string3;
                Object object2 = downloadReDetectorGroupMainFragment.n;
                Object object3 = null;
                if (object2 != null) {
                    object2 = ((Subject)object2).getSubjectId();
                } else {
                    bl = false;
                    object2 = null;
                }
                downloadReDetectorGroupMainFragment.o = object2;
                object2 = downloadReDetectorGroupMainFragment.s0();
                if (object2 != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).g()) != null) {
                    string3 = downloadReDetectorGroupMainFragment.o;
                    ((androidx.lifecycle.b0)object2).q(string3);
                }
                object2 = object;
                object2 = ((Iterable)object).iterator();
                while (bl2 = object2.hasNext()) {
                    Object object4;
                    String string4 = string3 = object2.next();
                    string4 = ((DubsInfo)((Object)string3)).getSubjectId();
                    boolean bl3 = Intrinsics.c(string4, object4 = (object4 = downloadReDetectorGroupMainFragment.n) != null ? ((Subject)object4).getSubjectId() : null);
                    if (!bl3) continue;
                    object3 = string3;
                    break;
                }
                if ((object3 = (DubsInfo)object3) != null) {
                    bl = true;
                    ((DubsInfo)object3).setSelected(bl);
                    n8 = object.indexOf(object3);
                }
                if ((object2 = downloadReDetectorGroupMainFragment.n) != null && (object2 = ((Subject)object2).getSubjectId()) != null && (object3 = downloadReDetectorGroupMainFragment.s0()) != null) {
                    ((DownloadResourcesDetectorViewModel)object3).u((String)object2);
                }
            }
            object = CollectionsKt.U0((Collection)object);
            downloadReDetectorGroupMainFragment.A1((List)object, n8);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit Q0(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, boolean bl) {
        return DownloadReDetectorGroupMainFragment.r1(downloadReDetectorGroupMainFragment, bl);
    }

    private static final Unit Q1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, DownloadListBean downloadListBean) {
        downloadReDetectorGroupMainFragment.V1(downloadListBean);
        return Unit.a;
    }

    public static /* synthetic */ StartDownloadHelper R0() {
        return DownloadReDetectorGroupMainFragment.g2();
    }

    /*
     * Unable to fully structure code
     */
    private static final Unit R1(DownloadReDetectorGroupMainFragment var0, int var1_1, ResourcesSeasonList var2_2) {
        block20: {
            block21: {
                block19: {
                    var3_3 = var0;
                    var4_4 = var1_1;
                    var5_5 = a.a;
                    var6_6 = var0.getTAG();
                    var7_7 = "<get-TAG>(...)";
                    Intrinsics.g(var6_6, var7_7);
                    var8_8 = var0.A;
                    var9_9 = new StringBuilder();
                    var9_9.append("\u83b7\u53d6\u5f53\u524d\u5b63\u8ddf\u5206\u8fa8\u7387\u7684\u4fe1\u606f,resolution:");
                    var9_9.append(var1_1);
                    var10_10 = "\uff0c , curSeason:";
                    var9_9.append((String)var10_10);
                    var9_9.append(var8_8);
                    var11_11 = var9_9.toString();
                    var12_12 = 4;
                    var13_13 = 0;
                    var14_14 = null;
                    var15_15 = 0;
                    var9_9 = null;
                    a$a.f((a$a)var5_5, var6_6, (String)var11_11, false, var12_12, null);
                    var5_5 = var0.n;
                    var6_6 = null;
                    if (var5_5 != null) {
                        if (var2_2 != null) {
                            var11_11 = var2_2.getSubjectType();
                        } else {
                            var8_8 = 0;
                            var11_11 = null;
                        }
                        var5_5.setSubjectType((Integer)var11_11);
                    }
                    if ((var5_5 = (a0)var0.getMViewBinding()) != null && (var5_5 = var5_5.f) != null) {
                        c.g((View)var5_5);
                    }
                    if (var2_2 == null || (var16_16 = var2_2.getSeasons()) == null) break block20;
                    var5_5 = var16_16;
                    var5_5 = var16_16;
                    var11_11 = var5_5.iterator();
                    while ((var15_15 = var11_11.hasNext()) != 0) {
                        var10_10 = var9_9 = var11_11.next();
                        var10_10 = (ResourcesSeason)var9_9;
                        var12_12 = var10_10.getSe();
                        if (var12_12 != (var13_13 = var3_3.A)) continue;
                        break block19;
                    }
                    var15_15 = 0;
                    var9_9 = null;
                }
                var9_9 = (ResourcesSeason)var9_9;
                if (var9_9 != null) {
                    var17_17 = var9_9.getSe();
                } else {
                    var8_8 = (int)(var5_5 = var5_5.iterator()).hasNext();
                    if (var8_8 == 0) {
                        var8_8 = 0;
                        var11_11 = null;
                    } else {
                        var11_11 = var5_5.next();
                        var15_15 = var5_5.hasNext();
                        if (var15_15 != 0) {
                            var9_9 = var11_11;
                            var9_9 = (ResourcesSeason)var11_11;
                            var15_15 = var9_9.getSe();
                            do {
                                var14_14 = var10_10 = var5_5.next();
                                var14_14 = (ResourcesSeason)var10_10;
                                var13_13 = var14_14.getSe();
                                if (var15_15 <= var13_13) continue;
                                var11_11 = var10_10;
                                var15_15 = var13_13;
                            } while ((var12_12 = (int)var5_5.hasNext()) != 0);
                        }
                    }
                    var11_11 = (ResourcesSeason)var11_11;
                    var17_17 = var11_11 != null ? var11_11.getSe() : var3_3.A;
                }
                var3_3.A = var17_17;
                var5_5 = DownloadUtil.a.A(var16_16, var17_17, var4_4);
                var11_11 = (Number)var5_5.getFirst();
                var8_8 = var11_11.intValue();
                var17_17 = ((Number)var5_5.getSecond()).intValue();
                var15_15 = RangesKt.i(var17_17 + 19, var8_8);
                var18_18 = a.a;
                var19_19 = var0.getTAG();
                Intrinsics.g(var19_19, var7_7);
                var12_12 = var3_3.A;
                var14_14 = new StringBuilder();
                var7_7 = "\u52a0\u8f7d\u7b2c\u4e00\u5237\u6570\u636e\uff0ccurSeason:";
                var14_14.append(var7_7);
                var14_14.append(var12_12);
                var10_10 = ", start:";
                var14_14.append((String)var10_10);
                var14_14.append(var17_17);
                var14_14.append(", end:");
                var14_14.append(var15_15);
                var14_14.append(", total:");
                var14_14.append(var8_8);
                var14_14.append(", resolution:");
                var14_14.append(var4_4);
                var14_14.append("\uff0c audioChannel");
                var20_20 = var14_14.toString();
                var21_21 = 4;
                var22_22 = 0;
                a$a.f((a$a)var18_18, (String)var19_19, (String)var20_20, false, var21_21, null);
                var5_5 = var3_3.n;
                if (var5_5 == null) break block21;
                var5_5 = var5_5.getSubjectType();
                var11_11 = SubjectType.TV;
                var8_8 = var11_11.getValue();
                if (var5_5 != null && (var17_17 = var5_5.intValue()) == var8_8) ** GOTO lbl-1000
            }
            if ((var5_5 = var3_3.n) != null) {
                var5_5 = var5_5.getSubjectType();
                var11_11 = SubjectType.EDUCATION;
                var8_8 = var11_11.getValue();
                ** if (var5_5 == null || (var17_17 = var5_5.intValue()) != var8_8) goto lbl-1000
            }
            ** GOTO lbl-1000
lbl-1000:
            // 2 sources

            {
                if ((var17_17 = var3_3.z) <= 0) {
                    var3_3.z = var17_17 = var3_3.A;
                }
                if ((var5_5 = var0.s0()) != null && (var5_5 = var5_5.h()) != null) {
                    var8_8 = var3_3.z;
                    var11_11 = var8_8;
                    var5_5.q(var11_11);
                }
                var18_18 = var0.v1();
                var19_19 = var3_3.o;
                var5_5 = var3_3.n;
                var20_20 = var5_5 != null ? (var5_5 = var5_5.getTitle()) : null;
                var23_23 = 1000;
                var21_21 = 0;
                var22_22 = 1;
                DownloadResourcesDetectorViewModel.k((DownloadResourcesDetectorViewModel)var18_18, (String)var19_19, (String)var20_20, 0, null, var22_22, 0, 0, 0, 0, 0, var1_1, var23_23, null);
                var19_19 = var16_16;
                ** GOTO lbl167
            }
lbl-1000:
            // 2 sources

            {
                var4_4 = 0;
                var24_24 = null;
                var3_3.A = 0;
                var5_5 = var0.s0();
                if (var5_5 != null && (var5_5 = var5_5.h()) != null) {
                    var24_24 = 0;
                    var5_5.q(var24_24);
                }
                var4_4 = 1;
                var3_3.I = var4_4;
                var11_11 = var3_3.o;
                var25_25 = 56;
                var18_18 = null;
                var17_17 = 0;
                var5_5 = null;
                var6_6 = null;
                var15_15 = 0;
                var9_9 = null;
                var12_12 = 0;
                var10_10 = null;
                var13_13 = 0;
                var14_14 = null;
                var24_24 = var0;
                var19_19 = var16_16;
                var16_16 = null;
                DownloadReDetectorGroupMainFragment.e2(var0, 0, 0, (String)var11_11, null, 0, false, var25_25, null);
            }
lbl167:
            // 2 sources

            var24_24 = (a0)var0.getMViewBinding();
            if (var24_24 != null && (var24_24 = var24_24.A) != null) {
                var17_17 = var19_19.size();
                var24_24.setSeasons(var17_17);
            }
            if ((var24_24 = (a0)var0.getMViewBinding()) != null && (var24_24 = var24_24.A) != null) {
                var17_17 = var3_3.A;
                var24_24.setSeason(var17_17);
            }
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit S0(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        return DownloadReDetectorGroupMainFragment.K1(downloadReDetectorGroupMainFragment);
    }

    private final void S1() {
        Object object;
        Object object2 = this.E;
        boolean bl = ((CopyOnWriteArrayList)object2).isEmpty();
        if (bl) {
            return;
        }
        object2 = this.s0();
        if (object2 != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).i()) != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.E;
            int n8 = copyOnWriteArrayList.size();
            String string2 = this.w;
            Object object3 = this.E.get(0);
            String string3 = "get(...)";
            Intrinsics.g(object3, string3);
            object3 = (DownloadBean)object3;
            object = new com.transsnet.downloader.viewmodel.b(n8, string2, (DownloadBean)object3, false);
            ((androidx.lifecycle.b0)object2).q(object);
        }
        if ((object2 = this.s0()) != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).p()) != null) {
            int n9 = 3;
            object = n9;
            ((androidx.lifecycle.b0)object2).q(object);
        }
    }

    public static /* synthetic */ Unit T0(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, boolean bl) {
        return DownloadReDetectorGroupMainFragment.q1(downloadReDetectorGroupMainFragment, bl);
    }

    private final void T1() {
        boolean bl;
        Object object = this.u1().b();
        Object object2 = Boolean.FALSE;
        ((androidx.lifecycle.b0)object).q(object2);
        long l8 = this.v;
        int n8 = this.u0(l8);
        if (n8 != 0) {
            return;
        }
        object = (a0)this.getMViewBinding();
        object2 = "download";
        boolean bl2 = true;
        if (object != null && (object = ((a0)object).h) != null && (n8 = ((View)object).getVisibility()) == 0) {
            object = a.a;
            String[] stringArray = new String[]{"DownloadReDetectorGroupMainFragment --> onDownload() --> \u5f53\u524d\u6b63\u5728\u5168\u9009\u4e2d"};
            ((a$a)object).p((String)object2, stringArray, bl2);
            return;
        }
        String[] stringArray = a.a;
        Object object3 = this.getTAG();
        Intrinsics.g(object3, "<get-TAG>(...)");
        int n9 = 4;
        String string2 = null;
        Object object4 = "onDownload ";
        String string3 = null;
        a$a.f((a$a)stringArray, (String)object3, (String)object4, false, n9, null);
        object = (a0)this.getMViewBinding();
        if (object != null && (object = ((a0)object).y) != null) {
            c.k((View)object);
        }
        if ((object = (a0)this.getMViewBinding()) != null && (object = ((a0)object).i) != null) {
            c.g((View)object);
        }
        if ((object = (a0)this.getMViewBinding()) != null && (object = ((a0)object).q) != null) {
            c.g((View)object);
        }
        if ((object = (a0)this.getMViewBinding()) != null && (object = ((a0)object).o) != null) {
            c.k(object);
        }
        object = this.E.iterator();
        int n10 = 0;
        Object object5 = null;
        while (bl = object.hasNext()) {
            stringArray = object.next();
            int n11 = n10 + 1;
            if (n10 < 0) {
                CollectionsKt.u();
            }
            stringArray = (DownloadBean)stringArray;
            String string4 = UUID.randomUUID().toString();
            Intrinsics.g(string4, "toString(...)");
            stringArray.setTaskId(string4);
            string3 = this.l;
            CharSequence charSequence = this.m;
            string2 = stringArray.getSubjectId();
            String string5 = stringArray.getPostId();
            String string6 = this.q;
            String string7 = stringArray.getResourceId();
            object4 = this;
            this.t1(string3, (String)charSequence, string2, string5, string6, string7, string4);
            object5 = a.a;
            object4 = stringArray.getSubjectId();
            string3 = stringArray.getResourceId();
            stringArray = stringArray.getTotalTitleName();
            charSequence = new StringBuilder();
            string2 = "\u5267\u96c6\u591a\u8d44\u6e90\uff0c\u4e0b\u8f7d\u70b9\u51fb\uff0c\u5f00\u59cb\u4e0b\u8f7d: subjectId = ";
            ((StringBuilder)charSequence).append(string2);
            ((StringBuilder)charSequence).append((String)object4);
            ((StringBuilder)charSequence).append(",resourceId = ");
            ((StringBuilder)charSequence).append(string3);
            object4 = ", name = ";
            ((StringBuilder)charSequence).append((String)object4);
            ((StringBuilder)charSequence).append((String)stringArray);
            stringArray = ((StringBuilder)charSequence).toString();
            stringArray = new String[]{stringArray};
            ((a$a)object5).p((String)object2, stringArray, bl2);
            n10 = n11;
        }
        object = this.p0();
        object2 = this.E;
        object.D((List)object2);
        object = this.w1();
        object2 = this.E;
        ((StartDownloadHelper)object).f((List)object2);
        Object object6 = this.x;
        n8 = 0;
        object = null;
        object3 = new DownloadReDetectorGroupMainFragment$onDownload$2(this, null);
        int n12 = 3;
        string3 = null;
        n10 = 0;
        bl = false;
        stringArray = null;
        i.d((n0)object6, null, null, (Function2)object3, n12, null);
        object2 = this.E;
        int n13 = ((CopyOnWriteArrayList)object2).size() / 20 * 100;
        long l9 = n13;
        long l10 = 300L;
        l9 += l10;
        object5 = (a0)this.getMViewBinding();
        if (object5 != null && (object5 = ((a0)object5).o) != null) {
            stringArray = new h2(this);
            ((View)object5).postDelayed((Runnable)stringArray, l9);
        }
        object2 = BiddingNativeManager.y;
        object6 = d.a;
        object5 = this.n;
        if (object5 != null) {
            object = ((Subject)object5).getGenre();
        }
        object = ((d)object6).a((String)object);
        ((BiddingNativeManager$Companion)object2).a("DownloadPopupScene", (Map)object);
    }

    public static /* synthetic */ void U0(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, View view) {
        DownloadReDetectorGroupMainFragment.M1(downloadReDetectorGroupMainFragment, view);
    }

    private static final void U1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        downloadReDetectorGroupMainFragment.S1();
    }

    public static /* synthetic */ Unit V0(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, List list2, int n8, e e9) {
        return DownloadReDetectorGroupMainFragment.F1(downloadReDetectorGroupMainFragment, list2, n8, e9);
    }

    private final void V1(DownloadListBean downloadListBean) {
        Object object;
        DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment = this;
        if (downloadListBean != null && (object = downloadListBean.getResolutionList()) != null) {
            int n8;
            Object object2;
            Iterator iterator;
            int n9;
            Object object3 = downloadListBean.getResolutionList();
            if (object3 != null) {
                object3 = ((Iterable)object3).iterator();
                while ((n9 = object3.hasNext()) != 0) {
                    iterator = (DownloadResolutionItem)object3.next();
                    object2 = downloadListBean.getVipInfo();
                    ((DownloadResolutionItem)((Object)iterator)).setVipInfo((VipInfo)object2);
                }
            }
            object3 = downloadReDetectorGroupMainFragment.B;
            iterator = "download_last_resolution";
            object2 = null;
            if (object3 == null) {
                object3 = downloadListBean.getResolution();
                if (object3 != null) {
                    n8 = (Integer)object3;
                } else {
                    object3 = b.a.b();
                    n8 = ((MMKV)object3).getInt((String)((Object)iterator), 0);
                }
                downloadReDetectorGroupMainFragment.b2(n8);
            }
            a$a a$a = a.a;
            String string2 = this.getTAG();
            Intrinsics.g(string2, "<get-TAG>(...)");
            n8 = downloadReDetectorGroupMainFragment.A;
            StringBuilder stringBuilder = new StringBuilder();
            Iterator iterator2 = "onGetDefResolutionData \u9996\u6b21\uff0ccurSeason:";
            stringBuilder.append((String)((Object)iterator2));
            stringBuilder.append(n8);
            object3 = ",resolutionList: :";
            stringBuilder.append((String)object3);
            stringBuilder.append(object);
            String string3 = stringBuilder.toString();
            int n10 = 4;
            a$a.f(a$a, string2, string3, false, n10, null);
            object = downloadReDetectorGroupMainFragment.a2((List)object);
            this.I1();
            n8 = object.size();
            int n11 = 1;
            if (n8 > n11) {
                int n12;
                DownloadResolutionItem downloadResolutionItem;
                int n13;
                DownloadResolutionItem downloadResolutionItem2;
                int n14;
                int n15;
                block23: {
                    downloadReDetectorGroupMainFragment.I = false;
                    object3 = downloadListBean.getResolution();
                    if (object3 != null) {
                        n8 = (Integer)object3;
                    } else {
                        n8 = 0;
                        object3 = null;
                    }
                    iterator2 = b.a.b();
                    n15 = -1;
                    n9 = ((MMKV)((Object)iterator2)).getInt((String)((Object)iterator), n15);
                    iterator2 = object.iterator();
                    n14 = 0;
                    downloadResolutionItem2 = null;
                    while ((n13 = iterator2.hasNext()) != 0) {
                        downloadResolutionItem = (DownloadResolutionItem)iterator2.next();
                        n13 = downloadResolutionItem.getResolution();
                        if (n13 != n9) {
                            ++n14;
                            continue;
                        }
                        break block23;
                    }
                    n14 = n15;
                }
                if (n14 < 0 && n8 > 0) {
                    iterator = object.iterator();
                    n12 = 0;
                    iterator2 = null;
                    while ((n14 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                        downloadResolutionItem2 = (DownloadResolutionItem)iterator.next();
                        n14 = downloadResolutionItem2.getResolution();
                        if (n14 == n8) {
                            n15 = n12;
                            break;
                        }
                        ++n12;
                    }
                    n14 = n15;
                }
                if (n14 < 0) {
                    n9 = 0;
                    iterator = null;
                } else {
                    n9 = n14;
                }
                object3 = object;
                object3 = ((Iterable)object).iterator();
                n12 = 0;
                iterator2 = null;
                n15 = 0;
                while ((n14 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                    downloadResolutionItem2 = object3.next();
                    n13 = n15 + 1;
                    if (n15 < 0) {
                        CollectionsKt.u();
                    }
                    if (n15 == n9) {
                        n12 = downloadResolutionItem2.getResolution();
                        downloadResolutionItem2.setSelected(n11 != 0);
                    } else {
                        downloadResolutionItem2.setSelected(false);
                    }
                    n15 = n13;
                }
                downloadReDetectorGroupMainFragment.G1((List)object, n9);
                object2 = downloadReDetectorGroupMainFragment.o;
                n14 = 56;
                n13 = 0;
                downloadResolutionItem = null;
                n11 = 0;
                stringBuilder = null;
                a$a = null;
                object = this;
                n8 = n12;
                n12 = 0;
                iterator2 = null;
                n15 = 0;
                DownloadReDetectorGroupMainFragment.e2(this, n8, n9, (String)object2, null, 0, false, n14, null);
            } else {
                downloadReDetectorGroupMainFragment.G1((List)object, 0);
                downloadReDetectorGroupMainFragment.I = n11;
                object = downloadListBean.getResolution();
                if (object != null) {
                    int n16;
                    n8 = n16 = ((Integer)object).intValue();
                } else {
                    n8 = 0;
                    object3 = null;
                }
                object2 = downloadReDetectorGroupMainFragment.o;
                int n17 = 56;
                boolean bl = false;
                Object var20_24 = null;
                n9 = 0;
                iterator = null;
                n11 = 0;
                stringBuilder = null;
                boolean bl2 = false;
                iterator2 = null;
                boolean bl3 = false;
                object = this;
                DownloadReDetectorGroupMainFragment.e2(this, n8, 0, (String)object2, null, 0, false, n17, null);
            }
        }
    }

    public static /* synthetic */ Unit W0(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        return DownloadReDetectorGroupMainFragment.B1(downloadReDetectorGroupMainFragment);
    }

    private final void W1() {
        boolean bl;
        Object object = this.y;
        if (object != null && !(bl = ((DownloadReDetectorGroupFragment)object).l1())) {
            return;
        }
        object = (a0)this.getMViewBinding();
        if (object != null && (object = ((a0)object).j) != null) {
            boolean bl2 = ((View)object).isSelected() ^ true;
            ((View)object).setSelected(bl2);
            this.u = bl = ((View)object).isSelected();
            DownloadReDetectorGroupFragment downloadReDetectorGroupFragment = this.y;
            if (downloadReDetectorGroupFragment != null) {
                downloadReDetectorGroupFragment.n1(bl);
            }
        }
    }

    public static /* synthetic */ DownloadResourcesDetectorViewModel X0(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        return DownloadReDetectorGroupMainFragment.y1(downloadReDetectorGroupMainFragment);
    }

    private final void X1() {
        boolean bl;
        Object object;
        boolean bl2 = this.u;
        if (!bl2 && (object = this.y) != null && (bl2 = ((DownloadReDetectorGroupFragment)object).d1()) == (bl = true)) {
            bl2 = false;
            object = new Object[]{};
            Object object2 = IMemberApi.class;
            if ((object = (IMemberApi)TheRouter.d(object2, (Object[])object)) != null) {
                object2 = this.y;
                if (object2 != null) {
                    object2 = ((DownloadReDetectorGroupFragment)object2).a1();
                } else {
                    bl = false;
                    object2 = null;
                }
                DownloadReDetectorGroupMainFragment$b downloadReDetectorGroupMainFragment$b = new DownloadReDetectorGroupMainFragment$b(this);
                object.o((Integer)object2, downloadReDetectorGroupMainFragment$b);
            }
        } else {
            this.W1();
        }
    }

    public static /* synthetic */ Unit Y0(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, List list2, boolean bl) {
        return DownloadReDetectorGroupMainFragment.o1(downloadReDetectorGroupMainFragment, list2, bl);
    }

    private final void Y1(List object, boolean bl) {
        block33: {
            Object collection;
            block35: {
                int n8;
                int n9;
                int n10;
                block34: {
                    Object object2;
                    int n11;
                    long l8;
                    int n12 = this.isAdded();
                    if (n12 == 0 || (n12 = this.isDetached()) != 0 || (n12 = this.isRemoving()) != 0) break block33;
                    this.E.clear();
                    Object object3 = this.E;
                    collection = object;
                    collection = (Collection)object;
                    ((CopyOnWriteArrayList)object3).addAll(collection);
                    Object object4 = a.a;
                    n12 = this.E.size();
                    CharSequence charSequence = new StringBuilder();
                    ((StringBuilder)charSequence).append("DownloadReDetectorGroupMainFragment --> onSelectData() --> checkedList.size = ");
                    ((StringBuilder)charSequence).append(n12);
                    String string2 = ((StringBuilder)charSequence).toString();
                    int n13 = 4;
                    n10 = 0;
                    Object object5 = null;
                    charSequence = "zxb_log";
                    a$a.f((a$a)object4, (String)charSequence, string2, false, n13, null);
                    object3 = object;
                    object3 = (Iterable)object;
                    object4 = object3.iterator();
                    long l9 = l8 = 0L;
                    while (n10 = object4.hasNext()) {
                        object5 = (DownloadBean)object4.next();
                        boolean n92 = ((DownloadBean)object5).isUnable();
                        if (n92) continue;
                        long l10 = (object5 = ((DownloadBean)object5).getSize()) != null ? (Long)object5 : l8;
                        l9 += l10;
                    }
                    object3 = object3.iterator();
                    boolean bl2 = false;
                    object4 = null;
                    n10 = 0;
                    object5 = null;
                    boolean bl3 = false;
                    n9 = 0;
                    while (true) {
                        int n14;
                        int n15 = object3.hasNext();
                        n11 = 1;
                        if (!n15) break;
                        Object object6 = (DownloadBean)object3.next();
                        Object object7 = ((DownloadBean)object6).getVipInfo();
                        if (object7 != null && (object7 = ((VipInfo)object7).getRequireMemberType()) != null && (n14 = ((Integer)object7).intValue()) == n11) {
                            n14 = ((DownloadBean)object6).getEp();
                            if (n14 > 0) {
                                n14 = ((DownloadBean)object6).getEp();
                                if ((object6 = ((DownloadBean)object6).getVipInfo()) != null && (object6 = ((VipInfo)object6).getFreeEpisodeCount()) != null) {
                                    n15 = (Integer)object6;
                                } else {
                                    n15 = 0;
                                    object6 = null;
                                }
                                if (n14 <= n15) {
                                    n9 = n11;
                                    continue;
                                }
                            }
                            n8 = n11;
                            continue;
                        }
                        object7 = new Object[0];
                        object5 = (IPremiumApi)TheRouter.d(IPremiumApi.class, (Object[])object7);
                        n10 = object5 != null ? object5.t() : 720;
                        object7 = b0.a;
                        n15 = ((b0)object7).a((String)(object6 = String.valueOf(((DownloadBean)object6).getResolution())));
                        if (n15 >= n10) {
                            n10 = n11;
                            continue;
                        }
                        n10 = 0;
                        object5 = null;
                    }
                    this.v = l9;
                    n12 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
                    if (n12 == 0) {
                        object2 = (a0)this.getMViewBinding();
                        if (object2 != null && (object2 = ((a0)object2).q) != null) {
                            n12 = R$string.str_download;
                            object3 = this.getString(n12);
                            ((TextView)object2).setText((CharSequence)object3);
                        }
                        if ((object2 = (a0)this.getMViewBinding()) != null && (object2 = ((a0)object2).j) != null) {
                            ((View)object2).setSelected(false);
                        }
                        if ((object2 = (a0)this.getMViewBinding()) != null && (object2 = ((a0)object2).j) != null) {
                            n12 = R$drawable.selector_download_group_check;
                            ((AppCompatImageView)object2).setImageResource(n12);
                        }
                        if ((object2 = this.y) != null) {
                            ((DownloadReDetectorGroupFragment)object2).t1(false);
                        }
                    } else {
                        this.w = object3 = oh.b.a(l9, n11);
                        object3 = (a0)this.getMViewBinding();
                        if (object3 != null && (object3 = ((a0)object3).q) != null) {
                            charSequence = new StringBuilder();
                            int n16 = R$string.str_download;
                            string2 = this.getString(n16);
                            ((StringBuilder)charSequence).append(string2);
                            ((StringBuilder)charSequence).append(" \u00b7 ");
                            string2 = this.w;
                            ((StringBuilder)charSequence).append(string2);
                            charSequence = ((StringBuilder)charSequence).toString();
                            ((TextView)object3).setText(charSequence);
                        }
                        if ((object3 = (a0)this.getMViewBinding()) != null && (object3 = ((a0)object3).j) != null) {
                            ((View)object3).setSelected(bl);
                        }
                        if ((object3 = this.y) != null) {
                            ((DownloadReDetectorGroupFragment)object3).t1(bl);
                        }
                        if ((object3 = this.n) != null && (n12 = (int)(((Subject)object3).isEduType() ? 1 : 0)) == n11 || (object3 = this.n) != null && (n12 = (int)(((Subject)object3).isMusicType() ? 1 : 0)) == n11) {
                            n10 = 0;
                            object5 = null;
                        }
                        if (bl) {
                            if (n10) {
                                object2 = (a0)this.getMViewBinding();
                                if (object2 != null && (object2 = ((a0)object2).j) != null) {
                                    n12 = R$mipmap.p_v2_ic_download_group_selected;
                                    ((AppCompatImageView)object2).setImageResource(n12);
                                }
                            } else {
                                object2 = (a0)this.getMViewBinding();
                                if (object2 != null && (object2 = ((a0)object2).j) != null) {
                                    n12 = R$mipmap.ic_download_group_selected;
                                    ((AppCompatImageView)object2).setImageResource(n12);
                                }
                            }
                        } else {
                            object2 = (a0)this.getMViewBinding();
                            if (object2 != null && (object2 = ((a0)object2).j) != null) {
                                n12 = R$drawable.selector_download_group_check;
                                ((AppCompatImageView)object2).setImageResource(n12);
                            }
                        }
                    }
                    if ((object2 = this.n) != null) {
                        bl = ((Subject)object2).isTvType();
                    } else {
                        bl = false;
                        object2 = null;
                    }
                    if (bl) break block34;
                    object2 = this.n;
                    if (object2 != null) {
                        bl2 = ((Subject)object2).isMovieType();
                    }
                    if (!bl2) break block35;
                }
                this.c2(n8 != 0, n9 != 0, n10 != 0);
            }
            if (!(bl = collection.isEmpty())) {
                int n17 = ((DownloadBean)CollectionsKt.u0((List)object)).getResolution();
                this.F = object = Integer.valueOf(n17);
            }
        }
    }

    public static /* synthetic */ Unit Z0(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, DownloadListBean downloadListBean) {
        return DownloadReDetectorGroupMainFragment.Q1(downloadReDetectorGroupMainFragment, downloadListBean);
    }

    private final void Z1(String object) {
        hj.i i8 = hj.i.a;
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        String string2 = this.l;
        linkedHashMap.put("page_from", string2);
        linkedHashMap.put("type", "episode_tab");
        linkedHashMap.put("title", (String)object);
        object = Unit.a;
        i8.p("download", linkedHashMap);
    }

    public static /* synthetic */ void a1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, View view) {
        DownloadReDetectorGroupMainFragment.O1(downloadReDetectorGroupMainFragment, view);
    }

    private final List a2(List arrayList) {
        int n8;
        ArrayList<DownloadResolutionItem> arrayList2 = new ArrayList<DownloadResolutionItem>();
        Object object = this.s0();
        if (object != null && (object = ((DownloadResourcesDetectorViewModel)object).y()) != null && (object = (ResourcesSeasonList)((LiveData)object).f()) != null && (object = ((ResourcesSeasonList)object).getSeasons()) != null) {
            int n9;
            int n10;
            Object object2;
            Object object3;
            boolean bl;
            block10: {
                object = ((Iterable)object).iterator();
                while (bl = object.hasNext()) {
                    object2 = object3 = object.next();
                    object2 = (ResourcesSeason)object3;
                    n10 = ((ResourcesSeason)object2).getSe();
                    if (n10 != (n9 = this.A)) continue;
                    break block10;
                }
                bl = false;
                object3 = null;
            }
            object3 = (ResourcesSeason)object3;
            if (object3 != null) {
                object = ((ResourcesSeason)object3).getResolutions();
                if (object != null && (n8 = object.isEmpty()) == 0) {
                    object = ((ResourcesSeason)object3).getResolutions();
                    if (object != null && (n8 = object.size()) == (n10 = arrayList.size())) {
                        return arrayList;
                    }
                    object = ((ResourcesSeason)object3).getResolutions();
                    if (object != null) {
                        object = ((Iterable)object).iterator();
                        block1: while (bl = object.hasNext()) {
                            object3 = (ResolutionItem)object.next();
                            object2 = arrayList.iterator();
                            while ((n9 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                                int n11;
                                DownloadResolutionItem downloadResolutionItem = (DownloadResolutionItem)object2.next();
                                int n12 = ((ResolutionItem)object3).getResolution();
                                if (n12 != (n11 = downloadResolutionItem.getResolution())) continue;
                                arrayList2.add(downloadResolutionItem);
                                continue block1;
                            }
                        }
                    }
                } else {
                    return arrayList;
                }
            }
        }
        if ((n8 = arrayList2.isEmpty()) == 0) {
            arrayList = arrayList2;
        }
        return arrayList;
    }

    public static /* synthetic */ Unit b1(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, String string2) {
        return DownloadReDetectorGroupMainFragment.p1(downloadReDetectorGroupFragment, downloadReDetectorGroupMainFragment, string2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void b2(int var1_1) {
        block23: {
            block22: {
                block24: {
                    block21: {
                        var2_2 = this.s0();
                        var3_3 = null;
                        if (var2_2 == null || (var2_2 = var2_2.y()) == null || (var2_2 = (ResourcesSeasonList)var2_2.f()) == null || (var2_2 = var2_2.getSeasons()) == null) break block23;
                        var2_2 = ((Iterable)var2_2).iterator();
                        while ((var4_4 = var2_2.hasNext()) != 0) {
                            var5_5 = var2_2.next();
                            var6_6 = var5_5;
                            var6_6 = (ResourcesSeason)var5_5;
                            var7_7 = var6_6.getSe();
                            if (var7_7 != (var8_8 = this.A)) continue;
                            break block21;
                        }
                        var4_4 = 0;
                        var5_5 = null;
                        var9_9 = 0.0f;
                    }
                    var5_5 = (ResourcesSeason)var5_5;
                    if (var5_5 == null) break block23;
                    if (var1_1) break block24;
                    var10_10 = var5_5.getResolutions();
                    if (var10_10 != null) {
                        var11_11 = (int)(var10_10 = ((Iterable)var10_10).iterator()).hasNext();
                        if (!var11_11) {
                            var11_11 = 0;
                            var2_2 = null;
                        } else {
                            var2_2 = var10_10.next();
                            var4_4 = var10_10.hasNext();
                            if (var4_4 != 0) {
                                var5_5 = var2_2;
                                var5_5 = (ResolutionItem)var2_2;
                                var4_4 = var5_5.getEpNum();
                                do {
                                    var12_12 = var6_6 = var10_10.next();
                                    var12_12 = (ResolutionItem)var6_6;
                                    var8_8 = var12_12.getEpNum();
                                    if (var4_4 >= var8_8) continue;
                                    var2_2 = var6_6;
                                    var4_4 = var8_8;
                                } while ((var7_7 = (int)var10_10.hasNext()) != 0);
                            }
                        }
                        var2_2 = (ResolutionItem)var2_2;
                        if (var2_2 != null) {
                            this.D = var1_1 = var2_2.getEpNum();
                        }
                    }
                    break block23;
                }
                var2_2 = var5_5.getResolutions();
                if (var2_2 == null) ** GOTO lbl-1000
                var2_2 = ((Iterable)var2_2).iterator();
                while ((var7_7 = (int)var2_2.hasNext()) != 0) {
                    var12_12 = var6_6 = var2_2.next();
                    var12_12 = (ResolutionItem)var6_6;
                    var8_8 = var12_12.getResolution();
                    if (var1_1 != var8_8) continue;
                    break block22;
                }
                var7_7 = 0;
                var6_6 = null;
            }
            var6_6 = (ResolutionItem)var6_6;
            if (var6_6 != null) {
                this.D = var1_1 = var6_6.getEpNum();
            } else if ((var10_10 = var5_5.getResolutions()) != null && (var10_10 = (ResolutionItem)CollectionsKt.k0(var10_10)) != null) {
                this.D = var1_1 = var10_10.getEpNum();
            }
        }
        if ((var1_1 = (this.D + 49) / 50) <= (var11_11 = 1)) {
            var10_10 = (a0)this.getMViewBinding();
            if (var10_10 != null && (var10_10 = var10_10.z) != null) {
                c.g((View)var10_10);
            }
            return;
        }
        var5_5 = a.a;
        var6_6 = this.getTAG();
        Intrinsics.g(var6_6, "<get-TAG>(...)");
        var8_8 = this.D;
        var13_13 /* !! */  = new StringBuilder();
        var14_14 = "setSeasonOrEpTitleTab, totalEpisode:";
        var13_13 /* !! */ .append((String)var14_14);
        var13_13 /* !! */ .append(var8_8);
        var13_13 /* !! */ .append(", titleCount:");
        var13_13 /* !! */ .append(var1_1);
        var12_12 = var13_13 /* !! */ .toString();
        var15_15 = 4;
        var16_16 = null;
        var17_17 = 0;
        var13_13 /* !! */  = null;
        a$a.f((a$a)var5_5, (String)var6_6, (String)var12_12, false, var15_15, null);
        var5_5 = (a0)this.getMViewBinding();
        if (var5_5 != null && (var5_5 = var5_5.A) != null) {
            var5_5 = var5_5.getLayoutParams();
        } else {
            var4_4 = 0;
            var5_5 = null;
            var9_9 = 0.0f;
        }
        var7_7 = var5_5 instanceof LinearLayout.LayoutParams;
        if (var7_7 != 0) {
            var3_3 = var5_5;
            var3_3 = (LinearLayout.LayoutParams)var5_5;
        }
        if (var3_3 != null) {
            var9_9 = 12.0f;
            var3_3.bottomMargin = var4_4 = com.blankj.utilcode.util.a0.a(var9_9);
        }
        if ((var3_3 = (a0)this.getMViewBinding()) != null && (var3_3 = var3_3.z) != null) {
            c.k(var3_3);
        }
        var3_3 = new ArrayList<Object>();
        var4_4 = 0;
        var9_9 = 0.0f;
        var5_5 = null;
        var6_6 = null;
        for (var7_7 = 0; var7_7 < var1_1; ++var7_7) {
            var8_8 = var7_7 * 50;
            var17_17 = var8_8 + 1;
            var8_8 += 50;
            var15_15 = this.D;
            var8_8 = RangesKt.i(var8_8, var15_15);
            var16_16 = new StringBuilder();
            var16_16.append(var17_17);
            var13_13 /* !! */  = "-";
            var16_16.append((String)var13_13 /* !! */ );
            var16_16.append(var8_8);
            var12_12 = var16_16.toString();
            if (var7_7 == 0) {
                var17_17 = var11_11;
            } else {
                var17_17 = 0;
                var13_13 /* !! */  = null;
            }
            var14_14 = new e((String)var12_12, (boolean)var17_17);
            var3_3.add(var14_14);
        }
        this.E1(var3_3);
    }

    public static final /* synthetic */ CopyOnWriteArrayList c1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        return downloadReDetectorGroupMainFragment.E;
    }

    /*
     * WARNING - void declaration
     */
    private final void c2(boolean n8, boolean bl, boolean bl2) {
        void var3_12;
        int n9;
        boolean bl3;
        int n10 = 0;
        Object object = new Object[]{};
        Class<IPremiumApi> clazz = IPremiumApi.class;
        if ((object = (IPremiumApi)TheRouter.d(clazz, (Object[])object)) != null) {
            bl3 = object.c();
        } else {
            bl3 = false;
            object = null;
        }
        Object[] objectArray = new Object[]{};
        clazz = (IPremiumApi)TheRouter.d(clazz, objectArray);
        if (clazz != null) {
            n10 = clazz.f();
        }
        this.N = clazz = "default";
        if (!bl3 && n10 < (n9 = 1)) {
            Object object2;
            Context context = this.getContext();
            if (context != null) {
                if (!(n8 != 0 || bl || (object2 = this.n) != null && (object2 = ((Subject)object2).getVipInfo()) != null && (object2 = ((VipInfo)object2).getRequireMemberType()) != null && (n8 = ((Integer)object2).intValue()) == n9)) {
                    object2 = (a0)this.getMViewBinding();
                    if (object2 != null && (object2 = ((a0)object2).q) != null) {
                        int n11 = R$string.p_v2_unlock_hd_downloads;
                        String string2 = androidx.core.content.b.getString(context, n11);
                        ((TextView)object2).setText(string2);
                    }
                } else {
                    object2 = (a0)this.getMViewBinding();
                    if (object2 != null && (object2 = ((a0)object2).q) != null) {
                        int n12 = R$string.p_v2_unlock_downloads;
                        String string3 = androidx.core.content.b.getString(context, n12);
                        ((TextView)object2).setText(string3);
                    }
                }
            }
            if ((object2 = (a0)this.getMViewBinding()) != null && (object2 = ((a0)object2).i) != null) {
                int n13 = com.transsion.baseui.R$mipmap.p_v2_premium;
                ((AppCompatImageView)object2).setImageResource(n13);
            }
            if ((object2 = (a0)this.getMViewBinding()) != null && (object2 = ((a0)object2).b) != null) {
                int n14 = com.transsion.baseui.R$drawable.p_v2_download_bg;
                ((View)object2).setBackgroundResource(n14);
            }
            this.s1();
            this.N = "download/stream_restriction";
            return;
        }
        if (n8 != 0) {
            Object object3 = (a0)this.getMViewBinding();
            if (object3 != null && (object3 = ((a0)object3).b) != null) {
                int n15 = com.transsion.baseui.R$drawable.p_v2_download_bg;
                ((View)object3).setBackgroundResource(n15);
            }
            if (!bl3) {
                Object object4;
                object3 = this.getContext();
                if (object3 != null && (object4 = (a0)this.getMViewBinding()) != null && (object4 = ((a0)object4).q) != null) {
                    int n16 = R$string.p_v2_unlock_downloads;
                    object3 = androidx.core.content.b.getString((Context)object3, n16);
                    ((TextView)object4).setText((CharSequence)object3);
                }
                this.s1();
                this.N = object3 = "download/vip_content_block";
            }
        } else if (bl) {
            Object object5 = (a0)this.getMViewBinding();
            if (object5 != null && (object5 = ((a0)object5).b) != null) {
                int n17 = R$drawable.shape_download_group_button;
                ((View)object5).setBackgroundResource(n17);
            }
        } else if (var3_12 != false) {
            Object object6 = (a0)this.getMViewBinding();
            if (object6 != null && (object6 = ((a0)object6).b) != null) {
                int n18 = com.transsion.baseui.R$drawable.p_v2_download_bg;
                ((View)object6).setBackgroundResource(n18);
            }
            if (!bl3) {
                Object object7;
                object6 = this.getContext();
                if (object6 != null && (object7 = (a0)this.getMViewBinding()) != null && (object7 = ((a0)object7).q) != null) {
                    int n19 = R$string.p_v2_unlock_hd_downloads;
                    object6 = androidx.core.content.b.getString((Context)object6, n19);
                    ((TextView)object7).setText((CharSequence)object6);
                }
                this.s1();
                this.N = object6 = "download/hd_restriction";
            }
        } else {
            Object object8 = (a0)this.getMViewBinding();
            if (object8 != null && (object8 = ((a0)object8).b) != null) {
                int n20 = R$drawable.shape_download_group_button;
                ((View)object8).setBackgroundResource(n20);
            }
        }
    }

    public static final /* synthetic */ String d1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        return downloadReDetectorGroupMainFragment.o;
    }

    private final void d2(int n8, int n9, String object, Integer object2, int n10, boolean bl) {
        int n11 = this.isAdded();
        if (n11 != 0 && (n11 = this.isDetached()) == 0 && (n11 = this.isRemoving()) == 0) {
            Object object3 = this.F;
            Object object4 = "<get-TAG>(...)";
            if (object3 != null && n8 == (n11 = ((Integer)object3).intValue()) && n10 == (n11 = this.C) && (n11 = (int)(Intrinsics.c(object, object3 = this.H) ? 1 : 0)) != 0) {
                int n12;
                n11 = this.A;
                if (object2 != null && (n12 = ((Integer)object2).intValue()) == n11) {
                    Object object5 = a.a;
                    object = this.getTAG();
                    Intrinsics.g(object, (String)object4);
                    object2 = new StringBuilder();
                    ((StringBuilder)object2).append("\u5206\u8fa8\u7387\u672a\u5207\u6362\uff0c\u4e0d\u5904\u7406, resolution = ");
                    ((StringBuilder)object2).append(n8);
                    ((StringBuilder)object2).append(", tabIndex = ");
                    ((StringBuilder)object2).append(n10);
                    object2 = ((StringBuilder)object2).toString();
                    a$a a$a = object5;
                    object5 = object;
                    object = object2;
                    a$a.f(a$a, (String)object5, (String)object2, false, 4, null);
                    return;
                }
            }
            object3 = this.o;
            Object object6 = new StringBuilder();
            ((StringBuilder)object6).append("fragment_download_group-");
            ((StringBuilder)object6).append(n8);
            String string2 = "-";
            ((StringBuilder)object6).append(string2);
            ((StringBuilder)object6).append((String)object3);
            ((StringBuilder)object6).append(string2);
            ((StringBuilder)object6).append(n10);
            ((StringBuilder)object6).append(string2);
            ((StringBuilder)object6).append(object2);
            object3 = ((StringBuilder)object6).toString();
            object6 = a.a;
            string2 = this.getTAG();
            Intrinsics.g(string2, (String)object4);
            object4 = this.o;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("group showFragment, resolution:");
            charSequence.append(n8);
            charSequence.append(",  curEpTabPosition:");
            charSequence.append(n10);
            charSequence.append("\uff0c curSubjectId\uff1a");
            charSequence.append((String)object4);
            charSequence.append(" season:");
            charSequence.append(object2);
            charSequence = charSequence.toString();
            int n13 = 4;
            a$a.f((a$a)object6, string2, (String)charSequence, false, n13, null);
            this.F = object4 = Integer.valueOf(n8);
            this.C = n10;
            this.G = n9;
            this.H = object;
            Object object7 = this.s0();
            if (object7 != null && (object7 = ((DownloadResourcesDetectorViewModel)object7).g()) != null) {
                ((androidx.lifecycle.b0)object7).q(object);
            }
            int n14 = object2 != null ? (Integer)object2 : 1;
            this.A = n14;
            object = this.s0();
            if (object != null && (object = ((DownloadResourcesDetectorViewModel)object).h()) != null) {
                int n15 = this.A;
                object2 = n15;
                ((androidx.lifecycle.b0)object).q(object2);
            }
            this.z1();
            object = this.getChildFragmentManager().k0((String)object3);
            if (object == null) {
                object = this.n1(n8, n9, bl);
            }
            Intrinsics.f(object, "null cannot be cast to non-null type com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment");
            Object object8 = object;
            this.y = object8 = (DownloadReDetectorGroupFragment)object;
            if (object8 != null) {
                n9 = this.u ? 1 : 0;
                ((DownloadReDetectorGroupFragment)object8).t1(n9 != 0);
            }
            if ((n8 = (int)(((Fragment)object8).isAdded() ? 1 : 0)) != 0) {
                object8 = this.getChildFragmentManager().p().y((Fragment)object);
                ((w)object8).l();
            } else {
                object8 = this.getChildFragmentManager().p();
                n9 = R$id.fl_content;
                object8 = ((w)object8).c(n9, (Fragment)object, (String)object3);
                ((w)object8).l();
            }
        }
    }

    public static final /* synthetic */ Integer e1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        return downloadReDetectorGroupMainFragment.F;
    }

    static /* synthetic */ void e2(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, int n8, int n9, String string2, Integer n10, int n11, boolean bl, int n12, Object object) {
        int n13;
        int n14 = n12 & 8;
        if (n14 != 0) {
            n13 = downloadReDetectorGroupMainFragment.A;
            n10 = n13;
        }
        Integer n15 = n10;
        n13 = n12 & 0x10;
        if (n13 != 0) {
            n11 = 0;
        }
        int n16 = n11;
        n13 = n12 & 0x20;
        if (n13 != 0) {
            bl = true;
        }
        downloadReDetectorGroupMainFragment.d2(n8, n9, string2, n15, n16, bl);
    }

    public static final /* synthetic */ String f1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        return downloadReDetectorGroupMainFragment.N;
    }

    private final void f2() {
        boolean bl;
        Object object = null;
        Object object2 = new Object[]{};
        Class<IPremiumApi> clazz = IPremiumApi.class;
        if ((object2 = (IPremiumApi)TheRouter.d(clazz, (Object[])object2)) != null) {
            bl = object2.c();
        } else {
            bl = false;
            object2 = null;
        }
        int n8 = 8;
        if (bl) {
            object2 = (a0)this.getMViewBinding();
            if (object2 != null && (object2 = ((a0)object2).m) != null) {
                ((View)object2).setVisibility(n8);
            }
            if ((object2 = (a0)this.getMViewBinding()) != null && (object2 = ((a0)object2).g) != null) {
                ((View)object2).setVisibility(0);
            }
        } else {
            object2 = (a0)this.getMViewBinding();
            if (object2 != null && (object2 = ((a0)object2).m) != null) {
                ((View)object2).setVisibility(0);
            }
            if ((object = (a0)this.getMViewBinding()) != null && (object = ((a0)object).g) != null) {
                ((View)object).setVisibility(n8);
            }
        }
    }

    public static final /* synthetic */ String g1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        return downloadReDetectorGroupMainFragment.l;
    }

    private static final StartDownloadHelper g2() {
        StartDownloadHelper startDownloadHelper = new StartDownloadHelper();
        return startDownloadHelper;
    }

    public static final /* synthetic */ Subject h1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        return downloadReDetectorGroupMainFragment.n;
    }

    public static final /* synthetic */ String i1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        return downloadReDetectorGroupMainFragment.M;
    }

    private final void initView() {
        int n8;
        Object object;
        Object object2;
        Object object3;
        int n9 = this.t;
        if (n9 == 0 && (object3 = (a0)this.getMViewBinding()) != null && (object3 = ((a0)object3).c) != null) {
            object2 = new DrawableCreator$Builder();
            object = ((Context)this.requireActivity()).getResources();
            int n10 = R$color.gray_dark_00;
            int n11 = ((Resources)object).getColor(n10);
            object2 = ((DrawableCreator$Builder)object2).setSolidColor(n11).build();
            ((View)object3).setBackground((Drawable)object2);
        }
        if ((object3 = (a0)this.getMViewBinding()) != null && (object3 = ((a0)object3).c) != null && (object3 = ((View)object3).getLayoutParams()) != null) {
            ((ViewGroup.LayoutParams)object3).height = n8 = this.o0();
        }
        if ((object3 = (a0)this.getMViewBinding()) != null && (object3 = ((a0)object3).k) != null) {
            object2 = new p2(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object3 = (a0)this.getMViewBinding()) != null && (object3 = ((a0)object3).u) != null) {
            object2 = new q2(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
        }
        this.f2();
        object3 = (a0)this.getMViewBinding();
        if (object3 != null && (object3 = ((a0)object3).j) != null) {
            object2 = new r2(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
        }
        n8 = 0;
        object2 = null;
        object = new Object[0];
        object3 = (IPremiumApi)TheRouter.d(IPremiumApi.class, (Object[])object);
        if (object3 != null) {
            n9 = object3.f();
        } else {
            n9 = 0;
            object3 = null;
        }
        object = (a0)this.getMViewBinding();
        if (object != null && (object = ((a0)object).r) != null) {
            object3 = String.valueOf(n9);
            ((TextView)object).setText((CharSequence)object3);
        }
        if ((object3 = (a0)this.getMViewBinding()) != null && (object3 = ((a0)object3).b) != null) {
            object = new s2(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object);
        }
        if ((object3 = (a0)this.getMViewBinding()) != null && (object3 = ((a0)object3).f) != null) {
            ((View)object3).setVisibility(0);
        }
        if ((object3 = (a0)this.getMViewBinding()) != null && (object3 = ((a0)object3).B) != null) {
            object2 = this.n;
            if (object2 != null) {
                object2 = ((Subject)object2).getGenre();
            } else {
                n8 = 0;
                object2 = null;
            }
            ((DownloadMovieAdView)object3).loadAd((String)object2);
        }
    }

    public static final /* synthetic */ void j1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        downloadReDetectorGroupMainFragment.T1();
    }

    public static final /* synthetic */ void k1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        downloadReDetectorGroupMainFragment.W1();
    }

    private final void l1() {
    }

    private final void m1() {
        List list2;
        Object object = (DownloadListBean)this.v1().s().f();
        if (object != null && (list2 = ((DownloadListBean)object).getResolutionList()) != null) {
            Iterator iterator = a.a;
            String string2 = this.getTAG();
            Intrinsics.g(string2, "<get-TAG>(...)");
            int n8 = this.A;
            Object object2 = new StringBuilder();
            String string3 = "checkSeason2RestResolution curSeason:";
            ((StringBuilder)object2).append(string3);
            ((StringBuilder)object2).append(n8);
            ((StringBuilder)object2).append(",resolutionList: :");
            ((StringBuilder)object2).append(list2);
            String[] stringArray = ((StringBuilder)object2).toString();
            stringArray = new String[]{stringArray};
            int n9 = 4;
            int n10 = 0;
            DownloadResolutionItem downloadResolutionItem = null;
            int n11 = 0;
            object2 = null;
            a$a.r((a$a)((Object)iterator), string2, stringArray, false, n9, null);
            list2 = this.a2(list2);
            int n12 = list2.size();
            int n13 = 1;
            n8 = 0;
            stringArray = null;
            if (n12 > n13) {
                int n14;
                block19: {
                    DownloadResolutionItem downloadResolutionItem2;
                    int n15;
                    block18: {
                        if ((object = ((DownloadListBean)object).getResolution()) != null) {
                            n14 = (Integer)object;
                        } else {
                            n14 = 0;
                            object = null;
                        }
                        iterator = b.a.b();
                        n9 = -1;
                        n12 = ((MMKV)((Object)iterator)).getInt("download_last_resolution", n9);
                        object2 = list2.iterator();
                        n10 = 0;
                        downloadResolutionItem = null;
                        while ((n15 = object2.hasNext()) != 0) {
                            int n16;
                            downloadResolutionItem2 = (DownloadResolutionItem)object2.next();
                            n15 = downloadResolutionItem2.getResolution();
                            Integer n17 = this.F;
                            if (n17 == null || n15 != (n16 = n17.intValue())) {
                                ++n10;
                                continue;
                            }
                            break block18;
                        }
                        n10 = n9;
                    }
                    if (n10 < 0) {
                        object2 = list2.iterator();
                        n10 = 0;
                        downloadResolutionItem = null;
                        while ((n15 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                            downloadResolutionItem2 = (DownloadResolutionItem)object2.next();
                            n15 = downloadResolutionItem2.getResolution();
                            if (n15 != n12) {
                                ++n10;
                                continue;
                            }
                            break block19;
                        }
                        n10 = n9;
                    }
                }
                if (n10 < 0 && n14 > 0) {
                    iterator = list2.iterator();
                    n11 = 0;
                    object2 = null;
                    while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                        downloadResolutionItem = (DownloadResolutionItem)iterator.next();
                        n10 = downloadResolutionItem.getResolution();
                        if (n10 == n14) {
                            n9 = n11;
                            break;
                        }
                        ++n11;
                    }
                    n10 = n9;
                }
                if (n10 < 0) {
                    n10 = 0;
                    downloadResolutionItem = null;
                }
                object = list2;
                object = ((Iterable)list2).iterator();
                n12 = 0;
                iterator = null;
                while ((n11 = object.hasNext()) != 0) {
                    object2 = object.next();
                    n9 = n12 + 1;
                    if (n12 < 0) {
                        CollectionsKt.u();
                    }
                    object2 = (DownloadResolutionItem)object2;
                    if (n12 == n10) {
                        n12 = n13;
                    } else {
                        n12 = 0;
                        iterator = null;
                    }
                    ((DownloadResolutionItem)object2).setSelected(n12 != 0);
                    n12 = n9;
                }
                this.G1(list2, n10);
            } else {
                this.G1(list2, 0);
            }
        }
    }

    private final DownloadReDetectorGroupFragment n1(int n8, int n9, boolean bl) {
        Object object = DownloadReDetectorGroupFragment.T;
        Object object2 = this.l;
        String string2 = this.m;
        Subject subject = this.n;
        String string3 = this.o;
        String string4 = this.p;
        String string5 = this.q;
        String string6 = this.r;
        Integer n10 = n8;
        boolean bl2 = this.I;
        int n11 = this.A;
        int n12 = this.C;
        object = ((DownloadReDetectorGroupFragment$a)object).a((String)object2, string2, subject, string3, string4, string5, string6, n10, n9, bl2, bl, n11, n12);
        object2 = new i2(this);
        ((DownloadReDetectorGroupFragment)object).r1((Function2)object2);
        object2 = new j2((DownloadReDetectorGroupFragment)object, this);
        ((DownloadReDetectorGroupFragment)object).s1((Function1)object2);
        object2 = new k2(this);
        ((DownloadReDetectorGroupFragment)object).u1((Function1)object2);
        object2 = new l2(this);
        ((DownloadReDetectorGroupFragment)object).v1((Function1)object2);
        return object;
    }

    private static final Unit o1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, List list2, boolean bl) {
        Intrinsics.h(list2, "list");
        downloadReDetectorGroupMainFragment.Y1(list2, bl);
        return Unit.a;
    }

    private static final Unit p1(DownloadReDetectorGroupFragment object, DownloadReDetectorGroupMainFragment object2, String string2) {
        boolean bl;
        boolean bl2;
        boolean n8 = ((Fragment)object).isAdded();
        if (n8 && !(bl2 = ((Fragment)object).isDetached()) && !(bl = ((Fragment)object).isRemoving())) {
            int n9;
            if (string2 != null && (n9 = string2.length()) != 0) {
                if ((object2 = (a0)((PageStatusFragment)object2).getMViewBinding()) != null && (object2 = ((a0)object2).q) != null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    int n10 = R$string.str_download;
                    object = ((Fragment)object).getString(n10);
                    stringBuilder.append((String)object);
                    stringBuilder.append(" \u00b7 ");
                    stringBuilder.append(string2);
                    object = stringBuilder.toString();
                    ((TextView)object2).setText((CharSequence)object);
                }
            } else if ((object2 = (a0)((PageStatusFragment)object2).getMViewBinding()) != null && (object2 = ((a0)object2).q) != null) {
                int n11 = R$string.str_download;
                object = ((Fragment)object).getString(n11);
                ((TextView)object2).setText((CharSequence)object);
            }
            return Unit.a;
        }
        return Unit.a;
    }

    private static final Unit q1(DownloadReDetectorGroupMainFragment object, boolean n8) {
        if ((object = (a0)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((a0)object).h) != null) {
            n8 = n8 != 0 ? 0 : 8;
            ((View)object).setVisibility(n8);
        }
        return Unit.a;
    }

    private static final Unit r1(DownloadReDetectorGroupMainFragment object, boolean n8) {
        if ((object = (a0)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((a0)object).f) != null) {
            n8 = n8 != 0 ? 0 : 8;
            ((View)object).setVisibility(n8);
        }
        return Unit.a;
    }

    private final void s1() {
        String string2;
        Object object = this.M;
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (!bl) {
            return;
        }
        this.M = string2 = ti.n.a.b();
        f f9 = f.a;
        String string3 = this.l;
        object = this.n;
        if (object != null) {
            object = ((Subject)object).getSubjectId();
        } else {
            bl = false;
            object = null;
        }
        f9.h(string3, "download/vip_content_block", string2, (String)object, 0);
    }

    private final void t1(String object, String object2, String object3, String string2, String object4, String string3, String string4) {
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
        string4 = this.s;
        hashMap.put("module_name", string4);
        object4 = hj.i.a;
        string4 = "download_click";
        if (object == null) {
            object = string4;
        }
        ((hj.i)object4).s((String)object, string4, hashMap);
        object = new Bundle();
        ((BaseBundle)object).putString(string2, string3);
        ((BaseBundle)object).putString((String)object2, (String)object3);
        object2 = com.transsion.baselib.report.e.a;
        object3 = this.getContext();
        ((com.transsion.baselib.report.e)object2).l(string4, (Bundle)object, (Context)object3);
    }

    private final k0 u1() {
        return (k0)this.L.getValue();
    }

    private final DownloadResourcesDetectorViewModel v1() {
        return (DownloadResourcesDetectorViewModel)this.K.getValue();
    }

    private final StartDownloadHelper w1() {
        return (StartDownloadHelper)this.J.getValue();
    }

    private static final DownloadResourcesDetectorViewModel y1(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        v0 v02 = new v0(downloadReDetectorGroupMainFragment);
        return (DownloadResourcesDetectorViewModel)v02.a(DownloadResourcesDetectorViewModel.class);
    }

    private final void z1() {
        boolean bl;
        Object object = this.getChildFragmentManager().y0();
        Object object2 = "getFragments(...)";
        Intrinsics.g(object, (String)object2);
        object = object.iterator();
        while (bl = object.hasNext()) {
            object2 = (Fragment)object.next();
            w w8 = this.getChildFragmentManager().p();
            object2 = w8.p((Fragment)object2);
            ((w)object2).l();
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        a$a.f(a.a, "premium_d", "DownloadReDetectorGroupMainFragment --> initViewData()", false, 4, null);
        this.initView();
        this.l1();
    }

    public void initViewModel() {
        Object object = b.a.b();
        Object object2 = null;
        int n8 = ((MMKV)object).getInt("download_last_resolution", 0);
        Object object3 = this.n;
        if (object3 != null && (object2 = (a0)this.getMViewBinding()) != null && (object2 = ((a0)object2).A) != null) {
            ((DownloadResolutionTabView)object2).setSubject((Subject)object3);
        }
        if ((object3 = this.s0()) != null && (object3 = ((DownloadResourcesDetectorViewModel)object3).y()) != null) {
            object2 = new b2(this, n8);
            object = new DownloadReDetectorGroupMainFragment$c((Function1)object2);
            ((LiveData)object3).j(this, (c0)object);
        }
        if ((object = this.s0()) != null && (object = ((DownloadResourcesDetectorViewModel)object).n()) != null) {
            object3 = new m2(this);
            object2 = new DownloadReDetectorGroupMainFragment$c((Function1)object3);
            ((LiveData)object).j(this, (c0)object2);
        }
        object = this.v1().s();
        object3 = new o2(this);
        object2 = new DownloadReDetectorGroupMainFragment$c((Function1)object3);
        ((LiveData)object).j(this, (c0)object2);
        object = this.n;
        if (object != null && (object = ((Subject)object).getSubjectId()) != null) {
            this.o = object;
            object3 = this.s0();
            if (object3 != null && (object3 = ((DownloadResourcesDetectorViewModel)object3).g()) != null) {
                object2 = this.o;
                ((androidx.lifecycle.b0)object3).q(object2);
            }
            if ((object3 = this.s0()) != null) {
                ((DownloadResourcesDetectorViewModel)object3).t((String)object);
            }
        }
        this.getParentFragment();
        object = this.s0();
        if (object != null) {
            ((DownloadResourcesDetectorViewModel)object).v();
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public void onCreate(Bundle object) {
        int n8;
        String string2;
        String string3;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        Object object2 = "";
        if (object == null || (object = ((BaseBundle)object).getString(string3 = "extra_page_from")) == null) {
            object = object2;
        }
        this.l = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string3 = "extra_last_page_from")) == null) {
            object = object2;
        }
        this.m = object;
        object = this.getArguments();
        string3 = null;
        if (object != null) {
            string2 = "extra_subject";
            object = ((Bundle)object).getSerializable(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.n = object = (Subject)object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "extra_ops")) == null) {
            object = object2;
        }
        this.q = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "extra_target_resource_id")) == null) {
            object = object2;
        }
        this.r = object;
        object = this.getArguments();
        if (object != null && (object = ((BaseBundle)object).getString(string2 = "extra_module_name")) != null) {
            object2 = object;
        }
        this.s = object2;
        object = this.getArguments();
        if (object != null) {
            object2 = "extra_season";
            n8 = ((BaseBundle)object).getInt((String)object2);
        } else {
            n8 = 0;
            object = null;
        }
        this.z = n8;
        object = this.getArguments();
        if (object != null) {
            object2 = "extra_dialog_style";
            n8 = ((BaseBundle)object).getBoolean((String)object2) ? 1 : 0;
        } else {
            n8 = 1;
        }
        this.t = n8;
        object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            object2 = "page_from";
            string2 = this.l;
            object.put(object2, string2);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object2 = "last_page_from";
            string2 = this.m;
            object.put(object2, string2);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object2 = this.n;
            if (object2 != null) {
                string3 = ((Subject)object2).getSubjectId();
            }
            object2 = "subject_id";
            object.put(object2, string3);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object2 = "ops";
            string3 = this.q;
            object.put(object2, string3);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object2 = "type";
            string3 = "2";
            object.put(object2, string3);
        }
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
        object = (a0)this.getMViewBinding();
        if (object != null && (object = ((a0)object).B) != null) {
            ((DownloadMovieAdView)object).onDestroy();
        }
        super.onDestroy();
    }

    public void onResume() {
        super.onResume();
        this.l1();
    }

    public void retryLoadData() {
    }

    public void v0() {
        super.v0();
    }

    public void w0() {
        super.w0();
    }

    public void x0() {
        super.x0();
    }

    public a0 x1(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = a0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void y0() {
        super.y0();
    }
}

