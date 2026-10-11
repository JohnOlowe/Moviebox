/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.adapter.k;
import com.transsnet.downloader.adapter.u0$b;
import com.transsnet.downloader.bean.MovieRecBean;
import com.transsnet.downloader.fragment.DownloadEpisodesListFragment;
import com.transsnet.downloader.fragment.DownloadListBaseFragment;
import com.transsnet.downloader.fragment.DownloadedBaseFragment$a;
import com.transsnet.downloader.fragment.DownloadedBaseFragment$b;
import com.transsnet.downloader.fragment.DownloadedBaseFragment$openMedia$1;
import com.transsnet.downloader.fragment.DownloadedBaseFragment$openMp4File$$inlined$sortedByDescending$1;
import com.transsnet.downloader.fragment.c5;
import com.transsnet.downloader.fragment.d5;
import com.transsnet.downloader.fragment.e5;
import com.transsnet.downloader.fragment.f5;
import com.transsnet.downloader.fragment.g5;
import com.transsnet.downloader.fragment.h5;
import com.transsnet.downloader.fragment.i5;
import com.transsnet.downloader.fragment.j5;
import com.transsnet.downloader.popup.PopupManager;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.util.LocalVideoNotExistUtil;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.downloader.widget.DownloadPanelForYouFootView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import jg.c;
import jj.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import nh.m;
import py.v;
import uh.b;
import uh.b$a;

public abstract class DownloadedBaseFragment
extends DownloadListBaseFragment {
    private int d = 1;
    private DownloadViewModel e;
    private View f;
    private long g;
    private final Lazy h;
    private final Lazy i;
    private final Lazy j;

    public DownloadedBaseFragment() {
        Object object = new e5();
        this.h = object = LazyKt.b((Function0)object);
        object = new f5();
        this.i = object = LazyKt.b((Function0)object);
        object = new g5();
        this.j = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ IAudioApi E0() {
        return DownloadedBaseFragment.mAudioApi_delegate$lambda$0();
    }

    public static /* synthetic */ void F0(DownloadedBaseFragment downloadedBaseFragment, int n8) {
        DownloadedBaseFragment.d1(downloadedBaseFragment, n8);
    }

    public static /* synthetic */ Unit G0(DownloadedBaseFragment downloadedBaseFragment, String string2) {
        return DownloadedBaseFragment.U0(downloadedBaseFragment, string2);
    }

    public static /* synthetic */ IFloatingApi H0() {
        return DownloadedBaseFragment.W0();
    }

    public static /* synthetic */ a I0() {
        return DownloadedBaseFragment.P0();
    }

    public static /* synthetic */ Unit J0(DownloadedBaseFragment downloadedBaseFragment, BaseDto baseDto) {
        return DownloadedBaseFragment.T0(downloadedBaseFragment, baseDto);
    }

    public static /* synthetic */ Unit K0(DownloadedBaseFragment downloadedBaseFragment) {
        return DownloadedBaseFragment.Y0(downloadedBaseFragment);
    }

    public static /* synthetic */ Unit L0(DownloadedBaseFragment downloadedBaseFragment) {
        return DownloadedBaseFragment.S0(downloadedBaseFragment);
    }

    public static final /* synthetic */ a M0(DownloadedBaseFragment downloadedBaseFragment) {
        return downloadedBaseFragment.Q0();
    }

    public static final /* synthetic */ IAudioApi N0(DownloadedBaseFragment downloadedBaseFragment) {
        return downloadedBaseFragment.getMAudioApi();
    }

    public static final /* synthetic */ IFloatingApi O0(DownloadedBaseFragment downloadedBaseFragment) {
        return downloadedBaseFragment.getMFloatApi();
    }

    private static final a P0() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).o1();
    }

    private final a Q0() {
        return (a)this.j.getValue();
    }

    private static final Unit S0(DownloadedBaseFragment object) {
        m m8 = m.a;
        int n8 = m8.e();
        if (n8 == 0) {
            object = b.a;
            n8 = R$string.no_network_toast;
            ((b$a)object).d(n8);
            return Unit.a;
        }
        ((DownloadedBaseFragment)object).V0();
        return Unit.a;
    }

    private static final Unit T0(DownloadedBaseFragment downloadedBaseFragment, BaseDto object) {
        object = (MovieRecBean)((BaseDto)object).getData();
        downloadedBaseFragment.g1((MovieRecBean)object);
        return Unit.a;
    }

    private static final Unit U0(DownloadedBaseFragment downloadedBaseFragment, String string2) {
        int n8;
        if (string2 != null && (n8 = string2.length()) != 0) {
            downloadedBaseFragment.c1(string2);
        }
        return Unit.a;
    }

    private final void V0() {
        DownloadViewModel downloadViewModel = this.e;
        if (downloadViewModel != null) {
            int n8 = this.d;
            int n9 = 6;
            downloadViewModel.S(n8, n9);
        }
    }

    private static final IFloatingApi W0() {
        Object[] objectArray = new Object[]{};
        return (IFloatingApi)TheRouter.d(IFloatingApi.class, objectArray);
    }

    private static final Unit Y0(DownloadedBaseFragment object) {
        Navigator navigator = TheRouter.c("/download/transfer");
        object = ((Fragment)object).getContext();
        Navigator.x(navigator, (Context)object, null, 2, null);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void Z0(DownloadBean downloadBean, int n8) {
        int n9;
        int n10 = downloadBean.getType();
        if (n10 == (n9 = 1)) {
            n10 = downloadBean.isFileExist() ? 1 : 0;
            if (n10 == 0) {
                LocalVideoNotExistUtil localVideoNotExistUtil = LocalVideoNotExistUtil.a;
                Object object = this.getView();
                Intrinsics.e(object);
                object = ((View)object).getContext();
                Intrinsics.g(object, "getContext(...)");
                localVideoNotExistUtil.v((Context)object, downloadBean, n8);
                return;
            }
            n0 n02 = o0.a(y0.c());
            n8 = 0;
            DownloadedBaseFragment$openMedia$1 downloadedBaseFragment$openMedia$1 = new DownloadedBaseFragment$openMedia$1(this, downloadBean, null);
            int n11 = 3;
            Object var9_14 = null;
            n9 = 0;
            Object var6_9 = null;
            kotlinx.coroutines.i.d(n02, null, null, downloadedBaseFragment$openMedia$1, n11, null);
            return;
        }
        String string2 = downloadBean.getPath();
        String string3 = "";
        String string4 = string2 == null ? string3 : string2;
        string2 = downloadBean.getResourceId();
        if (string2 == null) {
            string2 = downloadBean.getUrl();
        }
        String string5 = string2;
        String string6 = downloadBean.getUrl();
        n10 = downloadBean.isSeries() ? 1 : 0;
        String string7 = (n10 != 0 && (string2 = downloadBean.getSubjectName()) != null && (n10 = string2.length()) > 0 ? (string2 = downloadBean.getSubjectName()) == null : (string2 = downloadBean.getName()) == null) ? string3 : string2;
        string2 = downloadBean.getPostId();
        if (string2 == null) {
            string2 = downloadBean.getUrl();
        }
        String string8 = string2;
        string2 = downloadBean.getSubjectId();
        String string9 = string2 == null ? string3 : string2;
        DownloadBean downloadBean2 = downloadBean;
        this.a1(downloadBean, string4, string5, string6, string7, string8, string9, n8);
    }

    /*
     * Unable to fully structure code
     */
    private final void a1(DownloadBean var1_1, String var2_2, String var3_3, String var4_4, String var5_5, String var6_6, String var7_7, int var8_8) {
        block11: {
            var9_9 = var7_7;
            var10_10 = var1_1.isShotTV();
            var11_11 = 2;
            var12_12 = "id";
            if (var10_10) {
                var9_9 = TheRouter.c(ls.a.a.b());
                var13_13 = var1_1.getSubjectId();
                var9_9 = var9_9.K((String)var12_12, (String)var13_13);
                var14_16 = var1_1.getEp();
                var9_9 = var9_9.F("ep", var14_16);
                var12_12 = var1_1.getOps();
                var9_9 = var9_9.K("ops", (String)var12_12);
                var15_18 = var1_1.getReadProgress();
                var9_9 = var9_9.G("ms", var15_18);
                var13_13 = this.getContext();
                Navigator.x((Navigator)var9_9, (Context)var13_13, null, var11_11, null);
                return;
            }
            var10_10 = var1_1.isShorts();
            var17_19 = 1;
            if (!var10_10) break block11;
            var9_9 = this.getView();
            var9_9 = var9_9 != null ? var9_9.getContext() : null;
            var10_10 = var9_9 instanceof AppCompatActivity;
            if ((var9_9 = var10_10 != false ? (AppCompatActivity)var9_9 : null) == null) {
                return;
            }
            var13_14 = (List)this.s0().O().f();
            if (var13_14 == null) ** GOTO lbl-1000
            var13_14 = (Iterable)var13_14;
            var18_20 = new ArrayList();
            var13_14 = var13_14.iterator();
            while ((var19_22 = var13_14.hasNext()) != 0) {
                var21_26 = var20_24 = var13_14.next();
                var21_26 = (DownloadBean)var20_24;
                var22_28 = var21_26.isShorts();
                if (!var22_28 || (var21_26 = var21_26.getPostId()) == null || (var23_30 = var21_26.length()) == 0) continue;
                var18_20.add(var20_24);
            }
            var13_14 = new DownloadedBaseFragment$openMp4File$$inlined$sortedByDescending$1();
            if ((var13_14 = CollectionsKt.I0(var18_20, (Comparator)var13_14)) != null) {
                var13_14 = (Iterable)var13_14;
                var19_22 = CollectionsKt.v((Iterable)var13_14, 10);
                var18_20 = new ArrayList(var19_22);
                var13_14 = var13_14.iterator();
                while ((var19_22 = (int)var13_14.hasNext()) != 0) {
                    var20_24 = (DownloadBean)var13_14.next();
                    var21_26 = DownloadUtil.a;
                    var20_24 = var21_26.l((DownloadBean)var20_24);
                    var18_20.add(var20_24);
                }
            } else lbl-1000:
            // 2 sources

            {
                var18_20 = CollectionsKt.l();
            }
            var13_14 = TheRouter.c("/post/detailVideo");
            var20_24 = var1_1.getPostId();
            var13_14 = var13_14.K((String)var12_12, (String)var20_24).K("page_from", "download_list").z("video_load_more", (boolean)var17_19);
            var18_20 = (Collection)var18_20;
            var12_12 = new ArrayList(var18_20);
            var13_14 = var13_14.J("downloaded_shorts_list", (Serializable)var12_12).z("prioritize_downloaded", (boolean)var17_19).z("is_from_downloaded", (boolean)var17_19);
            var12_12 = MediaType.VIDEO.getValue();
            var13_14 = var13_14.K("media_type", (String)var12_12);
            var12_12 = DownloadUtil.a;
            var18_20 = var1_1;
            var12_12 = var12_12.l(var1_1);
            Navigator.x(var13_14.J("item_object", (Serializable)var12_12), (Context)var9_9, null, var11_11, null);
            return;
        }
        var18_21 = var1_1;
        var13_15 = this.getView();
        if (var13_15 != null) {
            var13_15 = var13_15.getContext();
        } else {
            var10_10 = false;
            var13_15 = null;
        }
        var19_23 = var13_15 instanceof AppCompatActivity;
        if (var19_23 != 0) {
            var13_15 = (AppCompatActivity)var13_15;
        } else {
            var10_10 = false;
            var13_15 = null;
        }
        if (var13_15 == null) {
            return;
        }
        var20_25 = TheRouter.c("/video/detail");
        var22_29 = var1_1.getSubjectType();
        var12_12 = var20_25.F("subject_type", var22_29).K((String)var12_12, (String)var9_9);
        var21_27 = var2_2;
        var12_12 = var12_12.K("extra_local_path", var2_2);
        var21_27 = var4_4;
        var12_12 = var12_12.K("extra_url", var4_4);
        var21_27 = var3_3;
        var9_9 = var12_12.K("extra_resource_id", var3_3).K("extra_subject_id", (String)var9_9);
        var20_25 = var5_5;
        var9_9 = var9_9.K("extra_name", var5_5);
        var20_25 = var6_6;
        var9_9 = var9_9.K("extra_post_id", var6_6).z("extra_completed", (boolean)var17_19);
        var17_19 = var1_1.isSeries();
        var9_9 = var9_9.z("extra_is_series", (boolean)var17_19);
        var24_31 = this.getPageName();
        var9_9 = var9_9.K("extra_page_from", var24_31);
        var17_19 = var1_1.getVideoHeight();
        var9_9 = var9_9.F("extra_height", var17_19);
        var17_19 = var1_1.getVideoWidth();
        var9_9 = var9_9.F("extra_width", var17_19);
        var17_19 = var8_8;
        var9_9 = var9_9.F("extra_position", var8_8);
        var12_12 = "extra_parent_position";
        var19_23 = this.e1();
        var9_9 = var9_9.F((String)var12_12, var19_23);
        var14_17 = var1_1.isSeries();
        var14_17 = var14_17 != 0 ? var8_8 : -1;
        Navigator.x(var9_9.F("extra_series_position", var14_17), (Context)var13_15, null, var11_11, null);
    }

    private final void b1(DownloadBean object, int n8) {
        Object object2 = this.getView();
        object2 = object2 != null ? ((View)object2).getContext() : null;
        boolean bl = object2 instanceof AppCompatActivity;
        if ((object2 = bl ? (AppCompatActivity)object2 : null) == null) {
            return;
        }
        Navigator navigator = TheRouter.c("/download/series_list");
        String string2 = ((DownloadBean)object).getSubjectName();
        if (string2 == null) {
            string2 = "Series";
        }
        navigator = navigator.K("extra_name", string2);
        object = ((DownloadBean)object).getSubjectId();
        Navigator.x(navigator.K("extra_subject_id", (String)object).F("extra_parent_position", n8), (Context)object2, null, 2, null);
    }

    private final void c1(String object) {
        int n8;
        Object object2;
        block4: {
            boolean bl;
            object2 = this.r0();
            if (object2 == null) {
                return;
            }
            object2 = ((BaseQuickAdapter)object2).getData().iterator();
            n8 = 0;
            while (bl = object2.hasNext()) {
                Object object3 = (DownloadBean)object2.next();
                String string2 = ((DownloadBean)object3).getResourceId();
                boolean bl2 = Intrinsics.c(string2, object);
                if (!bl2 && !(bl = Intrinsics.c(object3 = ((DownloadBean)object3).getPostId(), object))) {
                    ++n8;
                    continue;
                }
                break block4;
            }
            n8 = -1;
        }
        if (n8 >= 0 && (object = (v)this.getMViewBinding()) != null && (object = ((v)object).e) != null) {
            object2 = new j5(this, n8);
            ((View)object).post((Runnable)object2);
        }
    }

    private static final void d1(DownloadedBaseFragment downloadedBaseFragment, int n8) {
        Object object = (v)downloadedBaseFragment.getMViewBinding();
        object = object != null && (object = ((v)object).e) != null ? ((RecyclerView)object).getLayoutManager() : null;
        boolean bl = object instanceof LinearLayoutManager;
        if ((object = bl ? (LinearLayoutManager)object : null) != null) {
            bl = false;
            ((LinearLayoutManager)object).scrollToPositionWithOffset(n8, 0);
        }
        downloadedBaseFragment.s0().R().q(null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void g1(MovieRecBean movieRecBean) {
        int n8;
        block27: {
            boolean bl;
            int n9;
            Object object;
            Object object2;
            int n10;
            block28: {
                Object object3;
                block29: {
                    Throwable throwable2;
                    block25: {
                        block24: {
                            block23: {
                                int n11;
                                Object object4;
                                StringBuilder stringBuilder;
                                String[] stringArray;
                                Object object5;
                                block26: {
                                    int n12;
                                    DownloadedBaseFragment downloadedBaseFragment = this;
                                    n10 = 1;
                                    int n13 = movieRecBean != null && (object2 = movieRecBean.getPager()) != null && (object2 = ((Pager)object2).getNextPage()) != null && (object2 = StringsKt.v((String)object2)) != null ? (Integer)object2 : n10;
                                    downloadedBaseFragment.d = n13;
                                    object2 = lg.a.a;
                                    object = this.getTAG();
                                    n8 = downloadedBaseFragment.d;
                                    object5 = null;
                                    if (movieRecBean != null && (stringArray = movieRecBean.getItems()) != null) {
                                        n12 = stringArray.size();
                                        stringArray = n12;
                                    } else {
                                        n12 = 0;
                                        stringArray = null;
                                    }
                                    stringBuilder = new StringBuilder();
                                    String string2 = "----------showFootMovieRec,empty  movieRecPage:";
                                    stringBuilder.append(string2);
                                    stringBuilder.append(n8);
                                    stringBuilder.append(", size:");
                                    stringBuilder.append(stringArray);
                                    object4 = stringBuilder.toString();
                                    stringArray = new String[]{object4};
                                    n11 = 4;
                                    stringBuilder = null;
                                    object4 = object2;
                                    a$a.r((a$a)object2, (String)object, stringArray, false, n11, null);
                                    object4 = (v)this.getMViewBinding();
                                    n9 = 0;
                                    if (object4 != null && (object4 = ((v)object4).f) != null && (n8 = ((View)object4).getVisibility()) == 0) {
                                        List list2;
                                        object = this.getTAG();
                                        stringArray = new String[]{"----------showFootMovieRec,empty  "};
                                        n11 = 4;
                                        stringBuilder = null;
                                        object4 = object2;
                                        a$a.r((a$a)object2, (String)object, stringArray, false, n11, null);
                                        object2 = (v)this.getMViewBinding();
                                        if (object2 != null && (object2 = ((v)object2).c) != null) {
                                            if (movieRecBean != null) {
                                                object4 = movieRecBean.getItems();
                                            } else {
                                                n8 = 0;
                                                object4 = null;
                                            }
                                            object4 = (Collection)object4;
                                            if (object4 != null && (n8 = (int)(object4.isEmpty() ? 1 : 0)) == 0) {
                                                n10 = 0;
                                                list2 = null;
                                            }
                                            if (n10 != 0) {
                                                n9 = 8;
                                            }
                                            ((View)object2).setVisibility(n9);
                                        }
                                        if (movieRecBean == null) return;
                                        list2 = movieRecBean.getItems();
                                        if (list2 == null) return;
                                        object2 = (v)this.getMViewBinding();
                                        if (object2 != null && (object2 = ((v)object2).c) != null) {
                                            object4 = (v)this.getMViewBinding();
                                            if (object4 != null) {
                                                object5 = ((v)object4).e;
                                            }
                                            ((DownloadPanelForYouFootView)object2).initBrowseReport((RecyclerView)object5);
                                        }
                                        if ((object2 = (v)this.getMViewBinding()) == null) return;
                                        object2 = ((v)object2).c;
                                        if (object2 == null) return;
                                        ((DownloadPanelForYouFootView)object2).setData(list2);
                                        return;
                                    }
                                    if (movieRecBean != null) {
                                        object4 = movieRecBean.getItems();
                                    } else {
                                        n8 = 0;
                                        object4 = null;
                                    }
                                    object4 = (Collection)object4;
                                    if (object4 == null) return;
                                    n8 = object4.isEmpty() ? 1 : 0;
                                    if (n8 != 0) {
                                        return;
                                    }
                                    object4 = this.r0();
                                    if (object4 != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null) {
                                        object4 = (DownloadBean)CollectionsKt.v0((List)object4);
                                    } else {
                                        n8 = 0;
                                        object4 = null;
                                    }
                                    if (object4 == null || (n8 = (int)(((DownloadBean)object4).isFroYouList() ? 1 : 0)) != n10) break block26;
                                    object = this.getTAG();
                                    stringArray = new String[]{"----------2showFootMovieRec, data refresh  "};
                                    n11 = 4;
                                    stringBuilder = null;
                                    object4 = object2;
                                    a$a.r((a$a)object2, (String)object, stringArray, false, n11, null);
                                    object2 = this.r0();
                                    n8 = -1;
                                    if (object2 == null || (object2 = ((BaseQuickAdapter)object2).getData()) == null) break block27;
                                    object2 = object2.iterator();
                                    break block28;
                                }
                                object = this.getTAG();
                                object4 = this.r0();
                                if (object4 != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null) {
                                    n8 = object4.size();
                                    object5 = n8;
                                }
                                object4 = new StringBuilder();
                                ((StringBuilder)object4).append("----------3showFootMovieRec, data add  size:");
                                ((StringBuilder)object4).append(object5);
                                object4 = ((StringBuilder)object4).toString();
                                stringArray = new String[]{object4};
                                n11 = 4;
                                stringBuilder = null;
                                object4 = object2;
                                a$a.r((a$a)object2, (String)object, stringArray, false, n11, null);
                                object2 = this.r0();
                                if (object2 != null) {
                                    long l8 = 0L;
                                    Long l9 = l8;
                                    char c9 = (char)-1;
                                    long l10 = 0L;
                                    long l11 = 0L;
                                    long l12 = 0L;
                                    long l13 = 0L;
                                    long l14 = 0L;
                                    long l15 = 0L;
                                    long l16 = 0L;
                                    int n14 = -32;
                                    int n15 = -1;
                                    String string3 = "";
                                    String string4 = "";
                                    String string5 = "";
                                    String string6 = "";
                                    object4 = new DownloadBean(string3, string4, string5, string6, l9, null, null, null, null, null, l10, 0, 0, 0, l11, l12, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l13, 0, 0, null, null, l14, null, null, l15, 0, l16, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n14, n15, c9, null);
                                    ((DownloadBean)object4).setFroYouList(n10 != 0);
                                    ((BaseQuickAdapter)object2).p(object4);
                                }
                                try {
                                    object3 = Result.Companion;
                                    object3 = this.r0();
                                    if (object3 == null || (object3 = ((BaseQuickAdapter)object3).getData()) == null) break block23;
                                    n10 = object3.size();
                                    break block24;
                                }
                                catch (Throwable throwable2) {
                                    break block25;
                                }
                            }
                            n10 = 0;
                            object3 = null;
                        }
                        if ((n10 += -2) >= 0 && (object3 = this.r0()) != null) {
                            object2 = this.r0();
                            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                                n9 = object2.size();
                            }
                            ((RecyclerView$Adapter)object3).notifyItemChanged(n9 += -2);
                        }
                        object3 = Unit.a;
                        object3 = Result.constructor-impl(object3);
                        break block29;
                    }
                    object2 = Result.Companion;
                    object3 = Result.constructor-impl(ResultKt.a(throwable2));
                }
                Result.box-impl(object3);
                return;
            }
            while (bl = object2.hasNext()) {
                object = (DownloadBean)object2.next();
                bl = ((DownloadBean)object).isFroYouList();
                if (bl) {
                    n8 = n9;
                    break;
                }
                n9 += n10;
            }
        }
        if (n8 < 0) return;
        k k8 = this.r0();
        if (k8 == null) return;
        k8.notifyItemChanged(n8);
    }

    private final IAudioApi getMAudioApi() {
        return (IAudioApi)this.h.getValue();
    }

    private final IFloatingApi getMFloatApi() {
        return (IFloatingApi)this.i.getValue();
    }

    private static final IAudioApi mAudioApi_delegate$lambda$0() {
        Object[] objectArray = new Object[]{};
        return (IAudioApi)TheRouter.d(IAudioApi.class, objectArray);
    }

    public void A0(k object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "view";
        Intrinsics.h(view, string2);
        object = (DownloadBean)((BaseQuickAdapter)object).getItem(n8);
        int n9 = view.getId();
        int n10 = R$id.iv_more;
        if (n9 == n10) {
            this.X0((DownloadBean)object, view, n8);
        }
    }

    public void B0(k object, View view, int n8) {
        int n9;
        Intrinsics.h(object, "adapter");
        String string2 = "view";
        Intrinsics.h(view, string2);
        object = (DownloadBean)((BaseQuickAdapter)object).getItem(n8);
        boolean n10 = ((DownloadBean)object).isFroYouList();
        if (n10) {
            return;
        }
        int n11 = ((DownloadBean)object).getStatus();
        if (n11 == (n9 = 14)) {
            return;
        }
        int n12 = ((DownloadBean)object).getStatus();
        if (n12 == (n9 = 10)) {
            this.b1((DownloadBean)object, n8);
            return;
        }
        this.Z0((DownloadBean)object, n8);
    }

    public void C0(k object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(view, "view");
        object = (DownloadBean)((BaseQuickAdapter)object).getItem(n8);
        this.X0((DownloadBean)object, view, n8);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void D0(List object) {
        int n8;
        int n9;
        Object object2 = object;
        object2 = (Collection)object;
        if (object2 != null && (n9 = object2.isEmpty()) == 0) {
            object2 = (v)this.getMViewBinding();
            if (object2 != null && (object2 = ((v)object2).e) != null) {
                c.k((View)object2);
            }
            if ((object2 = (v)this.getMViewBinding()) != null && (object2 = ((v)object2).f) != null) {
                c.g((View)object2);
            }
            super.D0((List)object);
            object = (String)this.s0().R().f();
            if (object != null && (n9 = object.length()) != 0) {
                this.c1((String)object);
            }
        } else {
            this.h1();
        }
        if ((n8 = this instanceof DownloadEpisodesListFragment) != 0) return;
        long l8 = System.currentTimeMillis();
        object = this.e;
        Object object3 = null;
        if (object != null && (object = ((DownloadViewModel)object).T()) != null) {
            object = (BaseDto)((LiveData)object).f();
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null) {
            if ((object = (MovieRecBean)((BaseDto)object).getData()) != null) {
                object = ((MovieRecBean)object).getItems();
            } else {
                n8 = 0;
                object = null;
            }
            object = (Collection)object;
            if (object != null && (n8 = object.isEmpty()) == 0) {
                long l9 = this.g;
                long l10 = 180000L;
                long l11 = (l9 = l8 - l9) - l10;
                n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                if (n8 < 0) {
                    object = this.e;
                    if (object == null) return;
                    if ((object = ((DownloadViewModel)object).T()) == null) return;
                    object2 = this.e;
                    if (object2 != null && (object2 = ((DownloadViewModel)object2).T()) != null) {
                        object3 = object2 = ((LiveData)object2).f();
                        object3 = (BaseDto)object2;
                    }
                    ((b0)object).q(object3);
                    return;
                }
            }
        }
        this.g = l8;
        this.V0();
    }

    protected final View R0() {
        return this.f;
    }

    public void X0(DownloadBean object, View view, int n8) {
        Intrinsics.h(object, "bean");
        Intrinsics.h(view, "view");
        PopupManager popupManager = new PopupManager(n8, (DownloadBean)object);
        popupManager.J(view, 1);
        object = new i5(this);
        popupManager.C((Function0)object);
        object = new DownloadedBaseFragment$a(this);
        popupManager.B((u0$b)object);
    }

    public int e1() {
        return -1;
    }

    protected final void f1(View view) {
        this.f = view;
    }

    public int getScreenType() {
        return 6;
    }

    public void h1() {
        View view;
        Object object = this.r0();
        if (object != null) {
            view = null;
            ((BaseQuickAdapter)object).n1(null);
        }
        if ((object = (v)this.getMViewBinding()) != null && (object = ((v)object).e) != null) {
            c.g((View)object);
        }
        if ((object = (v)this.getMViewBinding()) != null && (object = ((v)object).f) != null) {
            c.k((View)object);
        }
        if ((object = (v)this.getMViewBinding()) != null && (object = ((v)object).b) != null) {
            ((ViewGroup)object).removeAllViews();
        }
        if ((object = (v)this.getMViewBinding()) != null && (object = ((v)object).b) != null) {
            view = this.getEmptyView(false);
            ((ViewGroup)object).addView(view);
        }
    }

    public void initViewData() {
        super.initViewData();
        Object object = (v)this.getMViewBinding();
        if (object != null && (object = ((v)object).c) != null) {
            h5 h52 = new h5(this);
            ((DownloadPanelForYouFootView)object).setRefreshClickCallback(h52);
        }
    }

    public void initViewModel() {
        DownloadedBaseFragment$b downloadedBaseFragment$b;
        Function1 function1;
        super.initViewModel();
        Object object = this.e;
        if (object != null && (object = ((DownloadViewModel)object).T()) != null) {
            function1 = new c5(this);
            downloadedBaseFragment$b = new DownloadedBaseFragment$b(function1);
            ((LiveData)object).j(this, downloadedBaseFragment$b);
        }
        object = this.s0().R();
        function1 = new d5(this);
        downloadedBaseFragment$b = new DownloadedBaseFragment$b(function1);
        ((LiveData)object).j(this, downloadedBaseFragment$b);
    }

    public void o0(k k8) {
        Intrinsics.h(k8, "adapter");
        int n8 = R$id.iv_more;
        int[] nArray = new int[]{n8};
        k8.l(nArray);
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = new v0(this);
        this.e = object = (DownloadViewModel)((v0)object).a(DownloadViewModel.class);
    }

    public DownloadViewModel q0() {
        return this.e;
    }
}

