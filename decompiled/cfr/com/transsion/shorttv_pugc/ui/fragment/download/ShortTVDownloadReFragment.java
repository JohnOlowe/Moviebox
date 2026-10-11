/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment.download;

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
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager$Companion;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.ad.bidding.video.BiddingVideoManager$Companion;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$drawable;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv_pugc.base.fragment.PageStatusFragment;
import com.transsion.shorttv_pugc.base.widget.DefaultView;
import com.transsion.shorttv_pugc.base.widget.DefaultView$DefaultViewStyle;
import com.transsion.shorttv_pugc.base.widget.DefaultView$ModelStyle;
import com.transsion.shorttv_pugc.bean.Cover;
import com.transsion.shorttv_pugc.bean.DownloadItem;
import com.transsion.shorttv_pugc.bean.DownloadListBean;
import com.transsion.shorttv_pugc.bean.ShortTVFavInfo;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.ui.adapter.ShortTvDownloadEpListAdapter;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment$a;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment$b;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment$c;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment$d;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment$initHistory$1;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTvDownloadReBaseFragment;
import com.transsion.shorttv_pugc.ui.fragment.download.a;
import com.transsion.shorttv_pugc.ui.fragment.download.b;
import com.transsion.shorttv_pugc.ui.fragment.download.c;
import com.transsion.shorttv_pugc.ui.fragment.download.d;
import com.transsion.shorttv_pugc.ui.fragment.download.e;
import com.transsion.shorttv_pugc.ui.fragment.download.f;
import com.transsion.shorttv_pugc.ui.fragment.download.g;
import com.transsion.shorttv_pugc.ui.fragment.download.h;
import com.transsion.shorttv_pugc.ui.fragment.download.i;
import com.transsion.shorttv_pugc.ui.fragment.download.j;
import com.transsion.shorttv_pugc.ui.fragment.download.k;
import com.transsion.shorttv_pugc.ui.fragment.download.l;
import com.transsion.shorttv_pugc.ui.fragment.download.m;
import com.transsion.shorttv_pugc.ui.fragment.download.n;
import com.transsion.shorttv_pugc.ui.fragment.download.o;
import com.transsion.shorttv_pugc.ui.fragment.download.p;
import com.transsion.shorttv_pugc.ui.fragment.download.q;
import com.transsion.shorttv_pugc.ui.fragment.download.r;
import com.transsion.shorttv_pugc.ui.fragment.download.s;
import com.transsion.shorttv_pugc.ui.fragment.download.t;
import com.transsion.shorttv_pugc.ui.widget.ShortTvDownloadInfoExtendView;
import com.transsion.shorttv_pugc.viewmodel.ShortTvDownloadViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import et.b$a;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a$a;

public class ShortTVDownloadReFragment
extends ShortTvDownloadReBaseFragment {
    public static final ShortTVDownloadReFragment$a L;
    private Subject A;
    private String B;
    private String C;
    private String D;
    private boolean E;
    private boolean F;
    private int G;
    private String H;
    private boolean I;
    private Function0 J;
    private DownloadListBean K;
    private final int m;
    private final int n;
    private final Lazy o;
    private boolean p;
    private ShortTvDownloadEpListAdapter q;
    private int r;
    private int s;
    private final Map t;
    private final Map u;
    private int v;
    private int w;
    private int x;
    private String y;
    private String z;

    static {
        ShortTVDownloadReFragment$a shortTVDownloadReFragment$a;
        L = shortTVDownloadReFragment$a = new ShortTVDownloadReFragment$a(null);
    }

    public ShortTVDownloadReFragment() {
        int n8;
        this.m = n8 = a0.a(12.0f);
        n8 = com.blankj.utilcode.util.y.e();
        int n9 = a0.a(24.0f);
        this.n = n8 = (n8 - n9) / 5;
        Object object = new a();
        this.o = object = LazyKt.b((Function0)object);
        object = new LinkedHashMap();
        this.t = object;
        object = new LinkedHashMap();
        this.u = object;
        this.v = n8 = 1;
        this.w = n8;
        this.y = object = "";
        this.z = object;
        this.H = object;
    }

    public static /* synthetic */ com.transsion.shorttv_pugc.utils.b A0() {
        return ShortTVDownloadReFragment.z1();
    }

    private final void A1() {
        Object object = (ms.d)this.getMViewBinding();
        if (object != null && (object = ((ms.d)object).h) != null) {
            ((ViewGroup)object).removeAllViews();
            int n8 = 8;
            ((View)object).setVisibility(n8);
        }
    }

    public static /* synthetic */ void B0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        ShortTVDownloadReFragment.X0(shortTVDownloadReFragment, view);
    }

    private final void B1() {
        Object object = (ms.d)this.getMViewBinding();
        if (object != null && (object = ((ms.d)object).h) != null) {
            ((ViewGroup)object).removeAllViews();
            ((View)object).setVisibility(0);
            View view = this.P0();
            ((ViewGroup)object).addView(view);
        }
    }

    public static final /* synthetic */ int C0(ShortTVDownloadReFragment shortTVDownloadReFragment) {
        return shortTVDownloadReFragment.x;
    }

    /*
     * WARNING - void declaration
     */
    private final void C1() {
        void var2_5;
        Object object = nh.m.a;
        boolean n8 = ((nh.m)object).e();
        if (!n8) {
            object = kt.b.a;
            int n9 = R$string.short_tv_no_network_toast;
            ((kt.b$a)object).d(n9);
            return;
        }
        Object object2 = lg.a.a;
        String string2 = this.getTAG();
        Intrinsics.g(string2, "<get-TAG>(...)");
        int n10 = 4;
        String string3 = "showWatchAd";
        a$a.f((a$a)object2, string2, string3, false, n10, null);
        object = this.q;
        if (object != null && (object = ((ShortTvDownloadEpListAdapter)object).getData()) != null) {
            int n11 = object.size();
        } else {
            boolean bl = false;
            object = null;
        }
        int n12 = this.r;
        void var2_6 = var2_5 - n12;
        n12 = this.s;
        if (var2_6 <= n12) {
            object = Utils.a();
            n12 = R$string.download_short_tv_watch_ad_all;
            object = ((Context)object).getString(n12);
        } else {
            object = String.valueOf(n12);
        }
        Intrinsics.e(object);
        Object object3 = this.h0();
        if (object3 != null && (object3 = ((ShortTvDownloadViewModel)object3).h()) != null) {
            ((b0)object3).q(object);
        }
        if ((object = this.h0()) != null && (object = ((ShortTvDownloadViewModel)object).n()) != null) {
            object3 = this.B;
            ((b0)object).q(object3);
        }
        if ((object = this.h0()) != null && (object = ((ShortTvDownloadViewModel)object).e()) != null) {
            object3 = "download_short_tv_ad";
            ((b0)object).q(object3);
        }
        object2 = this.R0();
        string2 = this.B;
        com.transsion.shorttv_pugc.utils.b.d((com.transsion.shorttv_pugc.utils.b)object2, string2, "dialog_minitv_download_unlock", null, 4, null);
    }

    public static final /* synthetic */ int D0(ShortTVDownloadReFragment shortTVDownloadReFragment) {
        return shortTVDownloadReFragment.r;
    }

    private final void D1(DownloadListBean downloadListBean) {
        Object object;
        ShortTVDownloadReFragment shortTVDownloadReFragment = this;
        Serializable serializable = downloadListBean;
        this.K = downloadListBean;
        int n8 = this.p;
        if (n8 == 0 && ((object = downloadListBean.getTotalEpisode()) == null || (n8 = ((Integer)object).intValue()) != 0)) {
            int n9;
            int n10;
            int n11;
            Object object2;
            ot.c c9;
            int n12;
            String string2;
            int n13;
            Object object3;
            int n14;
            Object object4;
            Object object5;
            String string3;
            Object object6;
            Object object7;
            n8 = shortTVDownloadReFragment.r;
            Object object8 = downloadListBean.getTotalEpisode();
            int n15 = 1;
            int n16 = object8 != null ? (Integer)object8 : n15;
            if (n8 > n16) {
                object = downloadListBean.getTotalEpisode();
                n8 = object != null ? (Integer)object : n15;
                shortTVDownloadReFragment.r = n8;
            }
            if ((object = shortTVDownloadReFragment.A) == null) {
                object7 = downloadListBean.getSubjectId();
                object6 = downloadListBean.getSubjectTitle();
                string3 = downloadListBean.getDescription();
                n8 = downloadListBean.getSubjectType();
                object5 = n8;
                int n17 = 0x3FFFFF;
                object4 = null;
                n14 = 0;
                object3 = null;
                n13 = 0;
                string2 = null;
                n12 = 0;
                c9 = null;
                object2 = null;
                n11 = 0;
                long l8 = 0L;
                long l9 = 0L;
                int n18 = -72;
                shortTVDownloadReFragment.A = object8 = new Subject((String)object7, (Integer)object5, (String)object6, null, null, null, string3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, l8, null, null, l9, null, 0, false, null, 0, null, null, null, null, null, false, null, n18, n17, null);
            }
            object = shortTVDownloadReFragment.A;
            n16 = 0;
            object8 = null;
            if (object != null) {
                object = ((Subject)object).getShortTVFavInfo();
            } else {
                n8 = 0;
                object = null;
            }
            if (object == null && (object = shortTVDownloadReFragment.A) != null) {
                boolean bl2;
                object5 = downloadListBean.getShortTVFavInfo();
                if (object5 != null) {
                    object5 = ((ShortTVFavInfo)object5).getFavoriteNum();
                } else {
                    n10 = 0;
                    object5 = null;
                }
                object6 = downloadListBean.getShortTVFavInfo();
                if (object6 != null) {
                    bl2 = ((ShortTVFavInfo)object6).getHasFavorite();
                } else {
                    bl2 = false;
                    object6 = null;
                }
                object4 = downloadListBean.getShortTVFavInfo();
                object4 = object4 != null ? ((ShortTVFavInfo)object4).getFavoriteTime() : null;
                object7 = new ShortTVFavInfo((String)object5, bl2, (String)object4);
                ((Subject)object).setShortTVFavInfo((ShortTVFavInfo)object7);
            }
            shortTVDownloadReFragment.p = n15;
            object = (ms.d)this.getMViewBinding();
            if (object != null && (object = ((ms.d)object).D) != null) {
                object7 = downloadListBean.getSubjectTitle();
                ((TextView)object).setText((CharSequence)object7);
            }
            if ((object = (ms.d)this.getMViewBinding()) != null && (object = ((ms.d)object).C) != null) {
                object7 = downloadListBean.getSubjectTitle();
                ((TextView)object).setText((CharSequence)object7);
            }
            object = (ms.d)this.getMViewBinding();
            object7 = "";
            if (object != null && (object4 = ((ms.d)object).m) != null) {
                object5 = et.b.a;
                object6 = this.requireContext();
                Intrinsics.g(object6, "requireContext(...)");
                object = downloadListBean.getCover();
                object3 = object != null && (object = ((Cover)object).getUrl()) != null ? object : object7;
                n13 = R$color.short_tv_module_04;
                int bl = ((View)object4).getWidth();
                n12 = ((View)object4).getHeight();
                object = downloadListBean.getCover();
                object2 = object != null && (object = ((Cover)object).getThumbnail()) != null ? object : object7;
                n11 = 32448;
                c9 = null;
                b$a.l((b$a)object5, (Context)object6, (ImageView)object4, (String)object3, n13, bl, n12, 0, false, (String)object2, false, false, false, false, false, 0, n11, null);
            }
            this.J0(downloadListBean);
            object = downloadListBean.getGenre();
            if (object != null && (n8 = object.length()) != 0) {
                object = new StringBuffer();
                object5 = downloadListBean.getReleaseDate();
                if (object5 != null && (n10 = object5.length()) > 0) {
                    object5 = c0.l(downloadListBean.getReleaseDate(), "yyyy-MM-dd");
                    object6 = Calendar.getInstance();
                    ((Calendar)object6).setTime((Date)object5);
                    n10 = ((Calendar)object6).get(n15);
                    object5 = String.valueOf(n10);
                    ((StringBuffer)object).append((String)object5);
                }
                object5 = downloadListBean.getGenre();
                object6 = " \u2022 ";
                if (object5 != null && (n10 = object5.length()) > 0) {
                    n10 = object.length();
                    if (n10 > 0) {
                        ((StringBuffer)object).append((String)object6);
                    }
                    if ((object4 = downloadListBean.getGenre()) != null) {
                        n12 = 4;
                        object3 = "\uff0c";
                        string2 = " \u2022 ";
                        boolean bl = false;
                        string3 = null;
                        object8 = StringsKt.Q((String)object4, (String)object3, string2, false, n12, null);
                    }
                    ((StringBuffer)object).append((String)object8);
                }
                if ((object8 = downloadListBean.getCountryName()) != null && (n16 = object8.length()) > 0) {
                    n16 = object.length();
                    if (n16 > 0) {
                        ((StringBuffer)object).append((String)object6);
                    }
                    object8 = downloadListBean.getCountryName();
                    ((StringBuffer)object).append((String)object8);
                }
                if ((object8 = (ms.d)this.getMViewBinding()) != null && (object8 = ((ms.d)object8).y) != null) {
                    ((TextView)object8).setText((CharSequence)object);
                }
            }
            if ((object = (ms.d)this.getMViewBinding()) != null && (object = ((ms.d)object).n) != null) {
                object8 = downloadListBean.getShortTVFavInfo();
                if (object8 != null) {
                    n16 = ((ShortTVFavInfo)object8).getHasFavorite() ? 1 : 0;
                } else {
                    n16 = 0;
                    object8 = null;
                }
                ((View)object).setSelected(n16 != 0);
            }
            if ((object = (ms.d)this.getMViewBinding()) != null && (object = ((ms.d)object).i) != null) {
                object8 = downloadListBean.getDescription();
                if (object8 == null) {
                    object8 = object7;
                }
                ((ShortTvDownloadInfoExtendView)object).showData((String)object8);
            }
            if ((object = shortTVDownloadReFragment.A) != null) {
                n8 = ((Subject)object).getTotalEpisode();
            } else {
                n8 = 0;
                object = null;
            }
            serializable = downloadListBean.getTotalEpisode();
            if (serializable != null) {
                n9 = (Integer)serializable;
            } else {
                n9 = 0;
                serializable = null;
            }
            n9 = Math.max(n8, n9);
            if (n9 > 0) {
                shortTVDownloadReFragment.I0(n9);
                object = null;
                for (n8 = 0; n8 < n9; ++n8) {
                    object8 = shortTVDownloadReFragment.q;
                    if (object8 == null || (object8 = ((ShortTvDownloadEpListAdapter)object8).getData()) == null) continue;
                    object5 = shortTVDownloadReFragment.A;
                    object6 = object5 != null && (object5 = ((Subject)object5).getSubjectId()) != null ? object5 : object7;
                    n10 = shortTVDownloadReFragment.r;
                    if (n8 < n10) {
                        n14 = n15;
                    } else {
                        n14 = 0;
                        object3 = null;
                    }
                    object5 = shortTVDownloadReFragment.u;
                    object4 = n8;
                    boolean bl = object5.containsKey(object4);
                    n12 = 8;
                    n13 = 0;
                    string2 = null;
                    object5 = c9;
                    c9 = new ot.c((String)object6, n8, n14 != 0, false, bl, n12, null);
                    object8.add(c9);
                }
                object = shortTVDownloadReFragment.q;
                if (object != null) {
                    ((RecyclerView$Adapter)object).notifyItemRangeChanged(0, n9);
                }
            }
        }
    }

    public static final /* synthetic */ ShortTvDownloadEpListAdapter E0(ShortTVDownloadReFragment shortTVDownloadReFragment) {
        return shortTVDownloadReFragment.q;
    }

    private final void E1(List list2, int n8, int n9) {
    }

    public static final /* synthetic */ String F0(ShortTVDownloadReFragment shortTVDownloadReFragment) {
        return shortTVDownloadReFragment.B;
    }

    public static final /* synthetic */ Map G0(ShortTVDownloadReFragment shortTVDownloadReFragment) {
        return shortTVDownloadReFragment.t;
    }

    public static final /* synthetic */ void H0(ShortTVDownloadReFragment shortTVDownloadReFragment, TabLayout$Tab tabLayout$Tab) {
        shortTVDownloadReFragment.k1(tabLayout$Tab);
    }

    private final void I0(int n8) {
        int n9 = (n8 + 24) / 25;
        int n10 = 1;
        if (n9 <= n10) {
            Object object = (ms.d)this.getMViewBinding();
            if (object != null && (object = ((ms.d)object).t) != null) {
                ct.b.b((View)object);
            }
        } else {
            Object object;
            Object object2 = (ms.d)this.getMViewBinding();
            if (object2 != null && (object2 = ((ms.d)object2).t) != null) {
                ((TabLayout)object2).removeAllTabs();
                object = new ShortTVDownloadReFragment$b(this);
                ((TabLayout)object2).addOnTabSelectedListener((TabLayout$OnTabSelectedListener)object);
            }
            object2 = null;
            for (n10 = 0; n10 < n9; ++n10) {
                int n11 = n10 * 25;
                int n12 = n11 + 1;
                n11 = RangesKt.i(n11 + 25, n8);
                Object object3 = (ms.d)this.getMViewBinding();
                if (object3 == null || (object3 = ((ms.d)object3).t) == null) continue;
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

    private final void J0(DownloadListBean object) {
        boolean bl;
        Object object2 = ((DownloadListBean)object).getTags();
        if (object2 != null && !(bl = object2.isEmpty())) {
            object = ((DownloadListBean)object).getTags();
            Intrinsics.e(object);
            object2 = new com.transsion.shorttv_pugc.ui.adapter.q((List)object);
            object = (ms.d)this.getMViewBinding();
            if (object != null && (object = ((ms.d)object).s) != null) {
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
                int n9 = R$drawable.short_tv_space_tag_decoration;
                object3 = androidx.core.content.b.getDrawable((Context)object3, n9);
                ((com.google.android.flexbox.d)object4).i((Drawable)object3);
                ((RecyclerView)object).addItemDecoration((RecyclerView$l)object4);
                ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            }
            return;
        }
        object = (ms.d)this.getMViewBinding();
        if (object != null && (object = ((ms.d)object).s) != null) {
            ct.b.b((View)object);
        }
    }

    private final void K0() {
        int n8;
        int n9 = 1;
        Object object = this.h0();
        if (object != null && (object = ((ShortTvDownloadViewModel)object).l()) != null && (object = (Map)((LiveData)object).f()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        Object object2 = lg.a.a;
        Object object3 = this.getTAG();
        Intrinsics.g(object3, "<get-TAG>(...)");
        int n10 = this.r;
        int n11 = this.u.size();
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
        int n13 = this.r;
        object3 = this.u;
        int n14 = object3.size();
        if (n8 == (n13 -= n14)) {
            n13 = n9;
        } else {
            n13 = 0;
            object2 = null;
        }
        this.F = n13;
        object2 = (ms.d)this.getMViewBinding();
        if (object2 != null && (object2 = ((ms.d)object2).k) != null) {
            n14 = this.F ? 1 : 0;
            ((View)object2).setSelected(n14 != 0);
        }
        if ((object2 = (ms.d)this.getMViewBinding()) != null && (object2 = ((ms.d)object2).w) != null) {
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
            n10 = R$string.short_tv_download_ep_selected_count;
            object = String.valueOf(n8);
            Object object4 = new Object[n9];
            object4[0] = object;
            object4 = ((Context)object3).getString(n10, object4);
            ((TextView)object2).setText((CharSequence)object4);
        }
    }

    private final View L0() {
        LayoutInflater layoutInflater = LayoutInflater.from(this.requireContext());
        int n8 = R$layout.short_tv_layout_download_loading;
        Object object = (ms.d)this.getMViewBinding();
        object = object != null ? ((ms.d)object).h : null;
        return layoutInflater.inflate(n8, (ViewGroup)object, false);
    }

    /*
     * WARNING - void declaration
     */
    private final View M0(Context object, String string2, boolean bl) {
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
        int n11 = R$string.short_tv_go_to_setting;
        object2 = ((Context)object).getString(n11);
        String string3 = "getString(...)";
        Intrinsics.g(object2, string3);
        defaultView.setBtnText((CharSequence)object2);
        defaultView.setTipOperationVisibility(n9);
        object2 = Utils.a();
        int n12 = R$drawable.short_tv_download_empty_btn_bg;
        object2 = androidx.core.content.b.getDrawable((Context)object2, n12);
        defaultView.setBtnBg((Drawable)object2);
        defaultView.setBtnTextColor(n8);
        defaultView.setBackgroundColor(0);
        object2 = new j();
        defaultView.setBtnClickListener((View.OnClickListener)object2);
        defaultView.setLeftBtnVisibility(0);
        int n13 = R$string.short_tv_Retry;
        object = ((Context)object).getString(n13);
        Intrinsics.g(object, string3);
        defaultView.setLeftBtnText((CharSequence)object);
        object = Utils.a();
        int n14 = R$drawable.short_tv_download_empty_btn_bg;
        object = androidx.core.content.b.getDrawable((Context)object, n14);
        defaultView.setLeftBtnBg((Drawable)object);
        defaultView.setLeftBtnTextColor(n8);
        object = new k(this, defaultView);
        defaultView.setLeftBtnClickListener((View.OnClickListener)object);
        defaultView.setTitleViewVisibility(n9);
        int n15 = a0.a(16.0f);
        n8 = a0.a(110.0f);
        defaultView.setPadding(n15, n8, n15, 0);
        defaultView.setVisibility(0);
        return defaultView;
    }

    private static final void N0(View view) {
        NetworkUtils.v();
    }

    private static final void O0(ShortTVDownloadReFragment shortTVDownloadReFragment, DefaultView defaultView, View view) {
        shortTVDownloadReFragment.showLoading();
        shortTVDownloadReFragment.loadData();
        defaultView.setVisibility(8);
    }

    private final View P0() {
        Context context = this.requireContext();
        Intrinsics.g(context, "requireContext(...)");
        Object object = Utils.a();
        int n8 = R$string.short_tv_error_load_failed;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        return this.M0(context, (String)object, false);
    }

    private final View Q0() {
        Context context = this.requireContext();
        Intrinsics.g(context, "requireContext(...)");
        Object object = Utils.a();
        int n8 = R$string.short_tv_no_network_title;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        return this.M0(context, (String)object, true);
    }

    private final com.transsion.shorttv_pugc.utils.b R0() {
        return (com.transsion.shorttv_pugc.utils.b)this.o.getValue();
    }

    private static final void T0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        shortTVDownloadReFragment.f0();
    }

    private static final void U0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        Intrinsics.e(view);
        shortTVDownloadReFragment.n1(view);
    }

    private static final void V0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        Intrinsics.e(view);
        shortTVDownloadReFragment.l1(view);
    }

    private static final void W0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        Intrinsics.e(view);
        shortTVDownloadReFragment.q1(view);
    }

    private static final void X0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        shortTVDownloadReFragment.o1();
    }

    private static final void Y0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        shortTVDownloadReFragment.o1();
    }

    private static final void Z0(ShortTVDownloadReFragment object, View object2) {
        ht.c c9 = ht.c.a;
        int n8 = ((View)object2).getId();
        long l8 = 500L;
        if ((n8 = (int)(c9.a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object2 = nh.m.a;
        n8 = ((nh.m)object2).e() ? 1 : 0;
        if (n8 == 0) {
            object = kt.b.a;
            n8 = R$string.short_tv_no_network_toast;
            ((kt.b$a)object).d(n8);
            return;
        }
        object2 = (ms.d)((PageStatusFragment)object).getMViewBinding();
        if (object2 != null && (object2 = ((ms.d)object2).g) != null && (n8 = ((View)object2).getVisibility()) == 0) {
            object = lg.a.a;
            object2 = new String[]{"DownloadReDetectorGroupMainFragment --> onDownload() --> \u5f53\u524d\u6b63\u5728\u5168\u9009\u4e2d"};
            ((a$a)object).p("Download", (String[])object2, true);
            return;
        }
        object2 = ((ShortTvDownloadReBaseFragment)object).h0();
        if (object2 != null && (object2 = ((ShortTvDownloadViewModel)object2).l()) != null) {
            object2 = (Map)((LiveData)object2).f();
        } else {
            n8 = 0;
            object2 = null;
        }
        if (object2 != null && (n8 = (int)(object2.isEmpty() ? 1 : 0)) == 0) {
            object2 = ((ShortTvDownloadReBaseFragment)object).h0();
            long l9 = object2 != null && (object2 = ((ShortTvDownloadViewModel)object2).m()) != null && (object2 = (Long)((LiveData)object2).f()) != null ? (Long)object2 : 0L;
            super.j1(l9);
            return;
        }
        object = kt.b.a;
        object2 = Utils.a();
        int n9 = R$string.download_short_tv_unselected_toast;
        object2 = ((Context)object2).getString(n9);
        ((kt.b$a)object).e((CharSequence)object2);
    }

    private static final Unit a1(ShortTVDownloadReFragment shortTVDownloadReFragment, int n8) {
        shortTVDownloadReFragment.m1(n8);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Unit b1(ShortTVDownloadReFragment shortTVDownloadReFragment, DownloadListBean object) {
        int n8;
        shortTVDownloadReFragment.A1();
        if (object == null) {
            int n9;
            object = shortTVDownloadReFragment.q;
            if (object != null && (object = ((ShortTvDownloadEpListAdapter)object).getData()) != null && (n9 = object.size()) == 0) {
                shortTVDownloadReFragment.B1();
            }
            return Unit.a;
        }
        Object object2 = lg.a.a;
        String string2 = shortTVDownloadReFragment.getTAG();
        Intrinsics.g(string2, "<get-TAG>(...)");
        Object object3 = ((DownloadListBean)object).getItems();
        if (object3 != null) {
            int n10 = object3.size();
            object3 = n10;
        } else {
            boolean bl = false;
            object3 = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "get data from  net, size = ";
        stringBuilder.append(string3);
        stringBuilder.append(object3);
        object3 = stringBuilder.toString();
        int n11 = 4;
        stringBuilder = null;
        a$a.f((a$a)object2, string2, (String)object3, false, n11, null);
        object2 = ((DownloadListBean)object).getTotalEpisode();
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == 0) {
            object2 = shortTVDownloadReFragment.A;
            if (object2 != null) {
                n8 = ((Subject)object2).getTotalEpisode();
            } else {
                n8 = 0;
                object2 = null;
            }
            object2 = n8;
            ((DownloadListBean)object).setTotalEpisode((Integer)object2);
        }
        shortTVDownloadReFragment.D1((DownloadListBean)object);
        object2 = ((DownloadListBean)object).getItems();
        int n12 = ((DownloadListBean)object).getStartPosition();
        int n13 = ((DownloadListBean)object).getEndPosition();
        shortTVDownloadReFragment.E1((List)object2, n12, n13);
        return Unit.a;
    }

    private static final Unit c1(ShortTVDownloadReFragment shortTVDownloadReFragment, Subject subject) {
        if (subject != null) {
            shortTVDownloadReFragment.A = subject;
        }
        return Unit.a;
    }

    private static final Unit d1(ShortTVDownloadReFragment shortTVDownloadReFragment, Map map2) {
        shortTVDownloadReFragment.K0();
        return Unit.a;
    }

    private static final Unit e1(ShortTVDownloadReFragment shortTVDownloadReFragment, Long l8) {
        Intrinsics.e(l8);
        long l9 = l8;
        shortTVDownloadReFragment.p1(l9);
        return Unit.a;
    }

    private static final Unit f1(ShortTVDownloadReFragment shortTVDownloadReFragment, String string2) {
        Intrinsics.e(string2);
        shortTVDownloadReFragment.r1(string2);
        return Unit.a;
    }

    private static final Unit g1(Integer n8) {
        int n9;
        int n10;
        n9 = n8 != null && (n10 = n8.intValue()) == 0 ? R$string.short_tv_error_load_failed : (n8 != null && (n9 = n8.intValue()) == (n10 = 2) ? R$string.short_tv_favorite_remove_toast : R$string.short_tv_favorite_toast);
        kt.b.a.d(n9);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit h1(ShortTVDownloadReFragment object, uy.c c9) {
        Object object2 = "value";
        Intrinsics.h(c9, (String)object2);
        try {
            object2 = c9.c();
            String string2 = ((ShortTVDownloadReFragment)object).B;
            boolean bl = TextUtils.equals((CharSequence)object2, string2);
            if (!bl) {
                return Unit.a;
            }
            object2 = ((ShortTVDownloadReFragment)object).A;
            if (object2 != null && (object2 = ((Subject)object2).getShortTVFavInfo()) != null) {
                string2 = c9.b();
                ((ShortTVFavInfo)object2).setFavoriteNum(string2);
                boolean bl2 = c9.a();
                ((ShortTVFavInfo)object2).setHasFavorite(bl2);
            }
            object = ((PageStatusFragment)object).getMViewBinding();
            if ((object = (ms.d)object) == null) return Unit.a;
            object = ((ms.d)object).n;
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

    public static /* synthetic */ void i0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        ShortTVDownloadReFragment.V0(shortTVDownloadReFragment, view);
    }

    private final boolean i1() {
        int n8 = this.G;
        int n9 = this.r;
        n8 = n8 < n9 ? 1 : 0;
        return n8 != 0;
    }

    private final void initHistory() {
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        ShortTVDownloadReFragment$initHistory$1 shortTVDownloadReFragment$initHistory$1 = new ShortTVDownloadReFragment$initHistory$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, shortTVDownloadReFragment$initHistory$1, 3, null);
    }

    private final void initView() {
        int n8;
        int n9;
        Object object;
        Object object2 = (ms.d)this.getMViewBinding();
        if (object2 != null && (object2 = ((ms.d)object2).C) != null) {
            object = this.A;
            if (object != null) {
                object = ((Subject)object).getTitle();
            } else {
                n9 = 0;
                object = null;
            }
            ((TextView)object2).setText((CharSequence)object);
        }
        object2 = (ms.d)this.getMViewBinding();
        n9 = 1;
        if (object2 != null && (object2 = ((ms.d)object2).b) != null) {
            n8 = this.E ^ n9;
            ((AppBarLayout)object2).setExpanded(n8 != 0);
        }
        if ((object2 = (ms.d)this.getMViewBinding()) != null && (object2 = ((ms.d)object2).r) != null) {
            n8 = this.m;
            ((View)object2).setPadding(n8, 0, n8, 0);
            Context context = ((View)object2).getContext();
            int n10 = 5;
            GridLayoutManager gridLayoutManager = new GridLayoutManager(context, n10, n9, false);
            ((RecyclerView)object2).setLayoutManager(gridLayoutManager);
            object = new ShortTVDownloadReFragment$c(this);
            ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object);
        }
        object2 = new ShortTvDownloadEpListAdapter();
        object = new s(this);
        ((ShortTvDownloadEpListAdapter)object2).l((Function1)object);
        this.q = object2;
        object2 = (ms.d)this.getMViewBinding();
        if (object2 != null && (object2 = ((ms.d)object2).r) != null) {
            object = this.q;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
    }

    public static /* synthetic */ void j0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        ShortTVDownloadReFragment.Y0(shortTVDownloadReFragment, view);
    }

    private final void j1(long l8) {
    }

    public static /* synthetic */ void k0(ShortTVDownloadReFragment shortTVDownloadReFragment, DefaultView defaultView, View view) {
        ShortTVDownloadReFragment.O0(shortTVDownloadReFragment, defaultView, view);
    }

    private final void k1(TabLayout$Tab tabLayout$Tab) {
        int n8;
        int n9;
        if (tabLayout$Tab != null && (n9 = tabLayout$Tab.isSelected()) == (n8 = 1)) {
            this.x = n9 = tabLayout$Tab.getPosition();
            int n10 = tabLayout$Tab.getPosition() * 25;
            Object object = (ms.d)this.getMViewBinding();
            Object object2 = null;
            if (object != null && (object = ((ms.d)object).r) != null) {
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
                n9 = this.n;
                n10 *= n9;
                object = (ms.d)this.getMViewBinding();
                if (object != null && (object = ((ms.d)object).r) != null && (n9 = (int)(((View)object).canScrollVertically(n10) ? 1 : 0)) == n8 && (object = (ms.d)this.getMViewBinding()) != null && (object = ((ms.d)object).r) != null) {
                    n8 = 0;
                    ((RecyclerView)object).scrollBy(0, n10);
                }
            }
        }
    }

    public static /* synthetic */ void l0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        ShortTVDownloadReFragment.U0(shortTVDownloadReFragment, view);
    }

    private final void l1(View object) {
        boolean bl;
        Object object2 = ht.c.a;
        int n8 = ((View)object).getId();
        long l8 = 500L;
        if ((n8 = (int)(((ht.c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = nh.m.a;
        n8 = ((nh.m)object).e() ? 1 : 0;
        if (n8 == 0) {
            object = kt.b.a;
            int n9 = R$string.short_tv_no_network_toast;
            ((kt.b$a)object).d(n9);
            return;
        }
        object = this.R0();
        object2 = this.B;
        Serializable serializable = this.A;
        if (serializable != null && (serializable = ((Subject)serializable).getShortTVFavInfo()) != null) {
            bl = ((ShortTVFavInfo)serializable).getHasFavorite();
        } else {
            bl = false;
            serializable = null;
        }
        String string2 = "minitv_download";
        String string3 = "";
        ((com.transsion.shorttv_pugc.utils.b)object).e((String)object2, string3, bl, string2);
        object = this.h0();
        if (object != null) {
            object2 = this.A;
            ((ShortTvDownloadViewModel)object).d((Subject)object2);
        }
    }

    private final void loadData() {
        Object object = nh.m.a;
        boolean n8 = ((nh.m)object).e();
        if (n8) {
            boolean bl;
            Object object2 = lg.a.a;
            String string2 = this.getTAG();
            Intrinsics.g(string2, "<get-TAG>(...)");
            int n9 = this.v;
            int n10 = this.w;
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "loadData ,  startPosition:";
            stringBuilder.append(string3);
            stringBuilder.append(n9);
            stringBuilder.append(", endPosition:");
            stringBuilder.append(n10);
            String string4 = stringBuilder.toString();
            int n11 = 4;
            stringBuilder = null;
            a$a.f((a$a)object2, string2, string4, false, n11, null);
            this.I = bl = true;
            object = this.h0();
            if (object != null) {
                object2 = this.A;
                if (object2 == null || (object2 = ((Subject)object2).getSubjectId()) == null) {
                    object2 = "";
                }
                int n12 = this.v;
                n10 = this.w;
                ((ShortTvDownloadViewModel)object).g((String)object2, n12, n10);
            }
        } else {
            this.showNotNetError();
        }
    }

    public static /* synthetic */ Unit m0(ShortTVDownloadReFragment shortTVDownloadReFragment, uy.c c9) {
        return ShortTVDownloadReFragment.h1(shortTVDownloadReFragment, c9);
    }

    private final void m1(int n8) {
        Object object = this.q;
        Intrinsics.e(object);
        object = ((ShortTvDownloadEpListAdapter)object).getData();
        int n9 = object.size();
        if (n8 >= n9) {
            return;
        }
        n9 = ((ot.c)(object = (ot.c)object.get(n8))).b() ? 1 : 0;
        if (n9) {
            return;
        }
        n9 = ((ot.c)object).c() ? 1 : 0;
        if (n9) {
            Object object2 = this.h0();
            if (object2 != null) {
                ((ShortTvDownloadViewModel)object2).q((ot.c)object);
            }
            object2 = this.t;
            Number number = n8;
            object2 = (DownloadItem)object2.get(number);
            long l8 = 0L;
            long l9 = object2 != null && (object2 = ((DownloadItem)object2).getSize()) != null ? (Long)object2 : l8;
            object2 = this.h0();
            if (object2 != null && (object2 = ((ShortTvDownloadViewModel)object2).m()) != null && (object2 = (Long)((LiveData)object2).f()) != null) {
                l8 = (Long)object2;
            }
            if (n9 = (int)(((ot.c)object).d() ? 1 : 0)) {
                n9 = 0;
                ((ot.c)object).f(false);
                object2 = this.h0();
                if (object2 != null && (object2 = ((ShortTvDownloadViewModel)object2).m()) != null) {
                    number = l8 -= l9;
                    ((b0)object2).q(number);
                }
            } else {
                n9 = 1;
                ((ot.c)object).f(n9 != 0);
                object2 = this.h0();
                if (object2 != null && (object2 = ((ShortTvDownloadViewModel)object2).m()) != null) {
                    number = l8 += l9;
                    ((b0)object2).q(number);
                }
            }
            if ((object2 = this.q) != null) {
                ((RecyclerView$Adapter)object2).notifyItemChanged(n8, object);
            }
        } else {
            int n10 = this.r;
            if (n8 == n10) {
                this.C1();
            } else {
                kt.b$a b$a = kt.b.a;
                n10 = R$string.short_tv_unlock_in_order;
                b$a.d(n10);
            }
        }
    }

    public static /* synthetic */ Unit n0(ShortTVDownloadReFragment shortTVDownloadReFragment, Subject subject) {
        return ShortTVDownloadReFragment.c1(shortTVDownloadReFragment, subject);
    }

    private final void n1(View object) {
        Object object2 = ht.c.a;
        int n8 = ((View)object).getId();
        long l8 = 500L;
        if ((n8 = (int)(((ht.c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = TheRouter.c(ls.a.a.b());
        object2 = this.A;
        object2 = object2 != null ? ((Subject)object2).getSubjectId() : null;
        object = ((Navigator)object).K("id", (String)object2);
        object2 = this.requireContext();
        Navigator.x((Navigator)object, (Context)object2, null, 2, null);
        this.f0();
    }

    public static /* synthetic */ void o0(String string2) {
        ShortTVDownloadReFragment.s1(string2);
    }

    private final void o1() {
        Object object = ht.c.a;
        int n8 = -912345;
        long l8 = 1000L;
        boolean bl = ((ht.c)object).a(n8, l8);
        if (bl) {
            return;
        }
        bl = this.i1();
        if (!bl) {
            object = kt.b.a;
            n8 = R$string.short_tv_download_no_options_toast;
            ((kt.b$a)object).d(n8);
            return;
        }
        object = (ms.d)this.getMViewBinding();
        if (object != null && (object = ((ms.d)object).k) != null) {
            this.F = bl = ((View)object).isSelected() ^ true;
            this.u1(bl);
        }
    }

    public static /* synthetic */ Unit p0(ShortTVDownloadReFragment shortTVDownloadReFragment, boolean bl) {
        return ShortTVDownloadReFragment.v1(shortTVDownloadReFragment, bl);
    }

    private final void p1(long l8) {
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 <= 0) {
            Object object = (ms.d)this.getMViewBinding();
            if (object != null && (object = ((ms.d)object).v) != null) {
                Object object2 = Utils.a();
                l11 = R$string.short_tv_download;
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
        Object object3 = com.blankj.utilcode.util.i.b(l8, (int)l11);
        CharSequence charSequence2 = "byte2FitMemorySize(...)";
        Intrinsics.g(object3, (String)charSequence2);
        this.H = object3;
        object3 = (ms.d)this.getMViewBinding();
        if (object3 != null && (object3 = ((ms.d)object3).v) != null) {
            charSequence2 = new StringBuilder();
            object = Utils.a();
            int n9 = R$string.short_tv_download;
            object = ((Context)object).getString(n9);
            ((StringBuilder)charSequence2).append((String)object);
            ((StringBuilder)charSequence2).append(" \u00b7 ");
            object = this.H;
            ((StringBuilder)charSequence2).append((String)object);
            charSequence2 = ((StringBuilder)charSequence2).toString();
            ((TextView)object3).setText(charSequence2);
        }
    }

    public static /* synthetic */ Unit q0(ShortTVDownloadReFragment shortTVDownloadReFragment, DownloadListBean downloadListBean) {
        return ShortTVDownloadReFragment.b1(shortTVDownloadReFragment, downloadListBean);
    }

    private final void q1(View object) {
        Object object2 = ht.c.a;
        int n8 = ((View)object).getId();
        long l8 = 500L;
        if ((n8 = (int)(((ht.c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = this.R0();
        object2 = this.B;
        int n9 = 2;
        String string2 = null;
        com.transsion.shorttv_pugc.utils.b.g((com.transsion.shorttv_pugc.utils.b)object, (String)object2, null, n9, null);
        object = this.g0().P();
        if (object != null) {
            object2 = this.B;
            Object object3 = this.A;
            if (object3 != null) {
                string2 = ((Subject)object3).getTitle();
            }
            object3 = this.y;
            object.a(this, (String)object2, string2, (String)object3);
        }
    }

    public static /* synthetic */ void r0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        ShortTVDownloadReFragment.T0(shortTVDownloadReFragment, view);
    }

    private final void r1(String linkedHashMap) {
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
            n10 = this.w;
            this.v = n9 = n10 + 1;
            n9 = this.s;
            this.w = n10 += n9;
            Object object2 = this.q;
            if (object2 != null && (object2 = ((ShortTvDownloadEpListAdapter)object2).getData()) != null) {
                n9 = object2.size();
            } else {
                n9 = 0;
                object2 = null;
            }
            if (n10 > n9) {
                object = this.q;
                if (object != null && (object = ((ShortTvDownloadEpListAdapter)object).getData()) != null) {
                    n10 = object.size();
                } else {
                    n10 = 0;
                    object = null;
                }
                this.w = n10;
            }
            a$a a$a = lg.a.a;
            Object object3 = this.getTAG();
            Intrinsics.g(object3, "<get-TAG>(...)");
            n10 = this.v;
            n9 = this.w;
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
            object = com.transsion.shorttv_pugc.utils.h.a;
            object2 = this.B;
            if (object2 == null) {
                object2 = "";
            }
            int n12 = this.w;
            ((com.transsion.shorttv_pugc.utils.h)object).k((String)object2, n12);
            object = this.q;
            if (object != null && (object = ((ShortTvDownloadEpListAdapter)object).getData()) != null) {
                n10 = object.size();
            } else {
                n10 = 0;
                object = null;
            }
            n9 = this.r;
            n10 -= n9;
            n9 = this.s;
            n12 = 1;
            if (n10 <= n9) {
                object = Utils.a();
                n9 = R$string.download_short_tv_watch_ad_all;
                object = ((Context)object).getString(n9);
            } else {
                n10 = this.w;
                n9 = this.v;
                n10 = n10 - n9 + n12;
                object = String.valueOf(n10);
            }
            Intrinsics.e(object);
            object2 = new Handler();
            object3 = new h((String)object);
            long l8 = 400L;
            ((Handler)object2).postDelayed((Runnable)object3, l8);
            object = new StringBuilder();
            n9 = this.v;
            int n13 = this.w;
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
            object4 = this.R0();
            object5 = this.A;
            string3 = ((StringBuilder)object).toString();
            object = "toString(...)";
            Intrinsics.g(string3, (String)object);
            int n14 = 8;
            com.transsion.shorttv_pugc.utils.b.i((com.transsion.shorttv_pugc.utils.b)object4, (Subject)object5, (String)((Object)linkedHashMap), string3, null, n14, null);
            int n15 = this.r;
            n10 = this.w;
            if (n15 < n10) {
                this.r = n10;
                linkedHashMap = this.h0();
                n10 = 0;
                object = null;
                if (linkedHashMap != null && (linkedHashMap = ((ShortTvDownloadViewModel)((Object)linkedHashMap)).l()) != null) {
                    linkedHashMap = (Map)((LiveData)((Object)linkedHashMap)).f();
                } else {
                    n15 = 0;
                    linkedHashMap = null;
                }
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<Object, Object>();
                }
                if ((object2 = this.q) != null && (object2 = ((ShortTvDownloadEpListAdapter)object2).getData()) != null) {
                    n9 = object2.size();
                } else {
                    n9 = 0;
                    object2 = null;
                }
                n13 = this.w;
                if (n9 >= n13) {
                    for (n9 = this.v - n12; n9 < n13; ++n9) {
                        object4 = this.q;
                        if (object4 != null && (object4 = ((ShortTvDownloadEpListAdapter)object4).getData()) != null) {
                            n8 = object4.size();
                        } else {
                            n8 = 0;
                            object4 = null;
                        }
                        if (n9 >= n8) continue;
                        object4 = this.q;
                        if (object4 != null && (object4 = ((ShortTvDownloadEpListAdapter)object4).getData()) != null) {
                            object4 = (ot.c)object4.get(n9);
                        } else {
                            n8 = 0;
                            object4 = null;
                        }
                        if (object4 == null) continue;
                        bl = this.F;
                        if (bl) {
                            ((ot.c)object4).f(n12 != 0);
                            object5 = n9;
                            linkedHashMap.put(object5, object4);
                        }
                        ((ot.c)object4).e(n12 != 0);
                        object5 = this.q;
                        if (object5 == null) continue;
                        ((RecyclerView$Adapter)object5).notifyItemChanged(n9, object4);
                    }
                }
                if ((object = this.h0()) != null && (object = ((ShortTvDownloadViewModel)object).l()) != null) {
                    ((b0)object).q(linkedHashMap);
                }
            }
            this.loadData();
        }
    }

    public static /* synthetic */ void s0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        ShortTVDownloadReFragment.W0(shortTVDownloadReFragment, view);
    }

    private static final void s1(String string2) {
        kt.b$a b$a = kt.b.a;
        Application application = Utils.a();
        int n8 = R$string.download_short_tv_unlock_success_toast;
        Object[] objectArray = new Object[]{string2};
        string2 = application.getString(n8, objectArray);
        b$a.e(string2);
    }

    private final void showLoading() {
        Object object = (ms.d)this.getMViewBinding();
        if (object != null && (object = ((ms.d)object).h) != null) {
            ((ViewGroup)object).removeAllViews();
            ((View)object).setVisibility(0);
            View view = this.L0();
            ((ViewGroup)object).addView(view);
        }
    }

    private final void showNotNetError() {
        Object object = (ms.d)this.getMViewBinding();
        if (object != null && (object = ((ms.d)object).h) != null) {
            ((ViewGroup)object).removeAllViews();
            ((View)object).setVisibility(0);
            View view = this.Q0();
            ((ViewGroup)object).addView(view);
        }
    }

    public static /* synthetic */ void t0(View view) {
        ShortTVDownloadReFragment.N0(view);
    }

    private final void t1() {
        BiddingInterstitialManager$Companion biddingInterstitialManager$Companion = BiddingInterstitialManager.w;
        int n8 = 2;
        BiddingInterstitialManager$Companion.b(biddingInterstitialManager$Companion, "ShortTvInterstitialScene", null, n8, null);
        BiddingVideoManager$Companion.b(BiddingVideoManager.w, "ShortTvVideoScene", null, n8, null);
    }

    public static /* synthetic */ Unit u0(ShortTVDownloadReFragment shortTVDownloadReFragment, String string2) {
        return ShortTVDownloadReFragment.f1(shortTVDownloadReFragment, string2);
    }

    private final void u1(boolean bl) {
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
        this.F = bl;
        boolean bl2 = this.I;
        if (bl2) {
            object = (ms.d)this.getMViewBinding();
            if (object != null && (object = ((ms.d)object).g) != null) {
                ct.b.d((View)object);
            }
            this.J = object = new i(this, bl);
        } else {
            this.w1(bl);
        }
    }

    public static /* synthetic */ Unit v0(ShortTVDownloadReFragment shortTVDownloadReFragment, Map map2) {
        return ShortTVDownloadReFragment.d1(shortTVDownloadReFragment, map2);
    }

    private static final Unit v1(ShortTVDownloadReFragment shortTVDownloadReFragment, boolean bl) {
        shortTVDownloadReFragment.w1(bl);
        shortTVDownloadReFragment.J = null;
        return Unit.a;
    }

    public static /* synthetic */ Unit w0(ShortTVDownloadReFragment shortTVDownloadReFragment, int n8) {
        return ShortTVDownloadReFragment.a1(shortTVDownloadReFragment, n8);
    }

    private final void w1(boolean bl) {
        int n8 = this.r;
        int n9 = 30;
        if (n8 > n9) {
            this.y1(bl);
        } else {
            this.x1(bl);
        }
    }

    public static /* synthetic */ void x0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        ShortTVDownloadReFragment.Z0(shortTVDownloadReFragment, view);
    }

    private final void x1(boolean bl) {
        int n8;
        Object object = this.h0();
        if (object != null && (object = ((ShortTvDownloadViewModel)object).l()) != null) {
            object = (Map)((LiveData)object).f();
        } else {
            n8 = 0;
            object = null;
        }
        if (object == null) {
            object = new LinkedHashMap();
        }
        object.clear();
        int n9 = this.r;
        long l8 = 0L;
        long l9 = l8;
        for (int i8 = 0; i8 < n9; ++i8) {
            boolean bl2;
            boolean bl3;
            int n10;
            Object object2 = this.q;
            if (object2 != null && (object2 = ((ShortTvDownloadEpListAdapter)object2).getData()) != null) {
                n10 = object2.size();
            } else {
                n10 = 0;
                object2 = null;
            }
            if (i8 >= n10) continue;
            object2 = this.q;
            if (object2 != null && (object2 = ((ShortTvDownloadEpListAdapter)object2).getData()) != null) {
                object2 = (ot.c)object2.get(i8);
            } else {
                n10 = 0;
                object2 = null;
            }
            Object object3 = this.t;
            Integer n11 = i8;
            boolean bl4 = object3.containsKey(n11);
            if (!bl4) continue;
            object3 = this.t;
            n11 = i8;
            if ((object3 = (DownloadItem)object3.get(n11)) != null && (bl3 = ((DownloadItem)object3).isUnable()) == (bl2 = true) || object2 == null) continue;
            ((ot.c)object2).f(bl);
            if (bl) {
                long l10 = object3 != null && (object3 = ((DownloadItem)object3).getSize()) != null ? (Long)object3 : l8;
                l9 += l10;
                object3 = i8;
                object.put(object3, object2);
                continue;
            }
            object2 = i8;
            object.remove(object2);
        }
        Object object4 = this.h0();
        if (object4 != null && (object4 = ((ShortTvDownloadViewModel)object4).l()) != null) {
            ((b0)object4).q(object);
        }
        if ((object4 = this.h0()) != null && (object4 = ((ShortTvDownloadViewModel)object4).m()) != null) {
            object = l9;
            ((b0)object4).q(object);
        }
        if ((object4 = this.q) != null) {
            n8 = this.r;
            ((RecyclerView$Adapter)object4).notifyItemRangeChanged(0, n8);
        }
    }

    public static /* synthetic */ Unit y0(ShortTVDownloadReFragment shortTVDownloadReFragment, Long l8) {
        return ShortTVDownloadReFragment.e1(shortTVDownloadReFragment, l8);
    }

    private final void y1(boolean bl) {
        Object object = (ms.d)this.getMViewBinding();
        if (object != null && (object = ((ms.d)object).g) != null) {
            ct.b.d((View)object);
        }
        object = new Ref$ObjectRef();
        Object object2 = this.h0();
        object2 = object2 != null && (object2 = ((ShortTvDownloadViewModel)object2).l()) != null ? (Map)((LiveData)object2).f() : null;
        ((Ref$ObjectRef)object).element = object2;
        if (object2 == null) {
            ((Ref$ObjectRef)object).element = object2 = new Object();
        }
        ((Map)((Ref$ObjectRef)object).element).clear();
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1 shortTVDownloadReFragment$selectAllWithSizeMoreThan30$1 = new ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1(this, bl, (Ref$ObjectRef)object, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, shortTVDownloadReFragment$selectAllWithSizeMoreThan30$1, 3, null);
    }

    public static /* synthetic */ Unit z0(Integer n8) {
        return ShortTVDownloadReFragment.g1(n8);
    }

    private static final com.transsion.shorttv_pugc.utils.b z1() {
        com.transsion.shorttv_pugc.utils.b b9 = new com.transsion.shorttv_pugc.utils.b();
        return b9;
    }

    public ms.d S0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = ms.d.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        View.OnClickListener onClickListener;
        Object object = (ms.d)this.getMViewBinding();
        if (object != null && (object = ((ms.d)object).l) != null) {
            onClickListener = new t(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (ms.d)this.getMViewBinding()) != null && (object = ((ms.d)object).G) != null) {
            onClickListener = new b(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (ms.d)this.getMViewBinding()) != null && (object = ((ms.d)object).n) != null) {
            onClickListener = new c(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (ms.d)this.getMViewBinding()) != null && (object = ((ms.d)object).o) != null) {
            onClickListener = new d(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (ms.d)this.getMViewBinding()) != null && (object = ((ms.d)object).A) != null) {
            onClickListener = new e(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (ms.d)this.getMViewBinding()) != null && (object = ((ms.d)object).k) != null) {
            onClickListener = new f(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (ms.d)this.getMViewBinding()) != null && (object = ((ms.d)object).d) != null) {
            onClickListener = new g(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    public void initViewData() {
        this.initView();
        this.t1();
    }

    public void initViewModel() {
        Object object;
        Object object2;
        Object object3;
        Object object4 = this.getParentFragment();
        if (object4 != null) {
            object3 = this.h0();
            if (object3 != null && (object3 = ((ShortTvDownloadViewModel)object3).l()) != null) {
                object2 = new l(this);
                object = new ShortTVDownloadReFragment$d((Function1)object2);
                ((LiveData)object3).j((u)object4, (androidx.lifecycle.c0)object);
            }
            if ((object3 = this.h0()) != null && (object3 = ((ShortTvDownloadViewModel)object3).m()) != null) {
                object2 = new m(this);
                object = new ShortTVDownloadReFragment$d((Function1)object2);
                ((LiveData)object3).j((u)object4, (androidx.lifecycle.c0)object);
            }
            if ((object3 = this.h0()) != null && (object3 = ((ShortTvDownloadViewModel)object3).o()) != null) {
                object2 = new n(this);
                object = new ShortTVDownloadReFragment$d((Function1)object2);
                ((LiveData)object3).j((u)object4, (androidx.lifecycle.c0)object);
            }
            if ((object3 = this.h0()) != null && (object3 = ((ShortTvDownloadViewModel)object3).j()) != null) {
                object2 = new o();
                object = new ShortTVDownloadReFragment$d((Function1)object2);
                ((LiveData)object3).j((u)object4, (androidx.lifecycle.c0)object);
            }
        }
        object4 = this.getContext();
        Intrinsics.f(object4, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        object = object4;
        object = (AppCompatActivity)object4;
        p p8 = new p(this);
        object4 = AppScopeVMlProvider.INSTANCE;
        object3 = FlowEventBus.class;
        object2 = object4 = ((AppScopeVMlProvider)object4).getApplicationScopeViewModel((Class)object3);
        object2 = (FlowEventBus)object4;
        Object object5 = uy.c.class.getName();
        Intrinsics.g(object5, "getName(...)");
        Object object6 = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        ((FlowEventBus)object2).observeEvent((u)object, (String)object5, (Lifecycle$State)((Object)object6), a22, false, p8);
        object4 = this.getParentFragment();
        if (object4 != null && (object3 = this.h0()) != null) {
            object3 = this.h0();
            if (object3 != null && (object3 = ((ShortTvDownloadViewModel)object3).i()) != null) {
                object2 = new q(this);
                object = new ShortTVDownloadReFragment$d((Function1)object2);
                ((LiveData)object3).j((u)object4, (androidx.lifecycle.c0)object);
            }
            if ((object3 = this.h0()) != null && (object3 = ((ShortTvDownloadViewModel)object3).k()) != null) {
                object2 = new r(this);
                object = new ShortTVDownloadReFragment$d((Function1)object2);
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
        void var7_10;
        Object object2;
        String string2;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        Object object3 = "page_from";
        Object object4 = "";
        if (object == null || (object = ((BaseBundle)object).getString((String)object3)) == null) {
            object = object4;
        }
        this.y = object;
        object = this.getArguments();
        Object object5 = "last_page_from";
        if (object == null || (object = ((BaseBundle)object).getString((String)object5)) == null) {
            object = object4;
        }
        this.z = object;
        object = this.getArguments();
        String string3 = null;
        if (object != null) {
            string2 = "subject";
            object = ((Bundle)object).getSerializable(string2);
        } else {
            boolean n92 = false;
            object = null;
        }
        this.A = object = (Subject)object;
        object = this.getArguments();
        string2 = "ops";
        if (object == null || (object = ((BaseBundle)object).getString(string2)) == null) {
            object = object4;
        }
        this.C = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "module_name"))) == null) {
            object = object4;
        }
        this.D = object;
        object = this.getArguments();
        if (object != null) {
            object2 = "download_scroll_to_download";
            boolean bl = ((BaseBundle)object).getBoolean((String)object2);
        } else {
            boolean bl = false;
            object = null;
        }
        this.E = var7_10;
        object = this.A;
        if (object != null) {
            object = ((Subject)object).getSubjectId();
        } else {
            boolean bl = false;
            object = null;
        }
        this.B = object;
        object = com.transsion.shorttv_pugc.utils.h.a;
        object2 = this.A;
        if (object2 != null && (object2 = ((Subject)object2).getSubjectId()) != null) {
            object4 = object2;
        }
        this.r = n10 = ((com.transsion.shorttv_pugc.utils.h)object).e((String)object4);
        this.s = n9 = ((com.transsion.shorttv_pugc.utils.h)object).h();
        int n11 = this.r;
        n10 = 20;
        if (n11 > n10) {
            n8 = n10;
        }
        this.w = n8;
        object2 = lg.a.a;
        String string4 = this.getTAG();
        Intrinsics.g(string4, "<get-TAG>(...)");
        object = this.B;
        n10 = this.r;
        int n12 = this.s;
        StringBuilder stringBuilder = new StringBuilder();
        String string5 = "ShortTv download init subjectId:";
        stringBuilder.append(string5);
        stringBuilder.append((String)object);
        stringBuilder.append(", curUnlockAllCount:");
        stringBuilder.append(n10);
        stringBuilder.append(", perUnlockCount:");
        stringBuilder.append(n12);
        String string6 = stringBuilder.toString();
        int n13 = 4;
        stringBuilder = null;
        a$a.f((a$a)object2, string4, string6, false, n13, null);
        object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            object4 = this.y;
            object.put(object3, object4);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object3 = this.z;
            object.put(object5, object3);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object3 = this.A;
            if (object3 != null) {
                string3 = ((Subject)object3).getSubjectId();
            }
            object3 = "subject_id";
            object.put(object3, string3);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object3 = this.C;
            object.put(string2, object3);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object3 = "type";
            object4 = "2";
            object.put(object3, object4);
        }
        object5 = this.R0();
        string3 = this.B;
        com.transsion.shorttv_pugc.utils.b.d((com.transsion.shorttv_pugc.utils.b)object5, string3, "dialog_minitv_download", null, 4, null);
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public void onStart() {
        super.onStart();
        this.initHistory();
    }

    public void retryLoadData() {
        int n8;
        Object object = this.q;
        if (object != null && (object = ((ShortTvDownloadEpListAdapter)object).getData()) != null && (n8 = object.size()) == 0) {
            this.showLoading();
            this.loadData();
        }
    }
}

