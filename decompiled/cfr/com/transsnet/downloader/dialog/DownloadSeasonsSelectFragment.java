/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.noober.background.drawable.DrawableCreator$Builder;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.b;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsnet.downloader.R$anim;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.s;
import com.transsnet.downloader.bean.SeasonListBean;
import com.transsnet.downloader.dialog.DownloadSeasonsSelectFragment$a;
import com.transsnet.downloader.dialog.x;
import com.transsnet.downloader.dialog.y;
import com.transsnet.downloader.fragment.DownloadReDetectorBaseFragment;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import java.util.ArrayList;
import java.util.Collection;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import p6.d;
import py.j0;

public final class DownloadSeasonsSelectFragment
extends DownloadReDetectorBaseFragment {
    public static final DownloadSeasonsSelectFragment$a r;
    private ResourcesSeasonList l;
    private Integer m;
    private boolean n = true;
    private s o;
    private long p;
    private Integer q;

    static {
        DownloadSeasonsSelectFragment$a downloadSeasonsSelectFragment$a;
        r = downloadSeasonsSelectFragment$a = new DownloadSeasonsSelectFragment$a(null);
    }

    public static /* synthetic */ void H0(DownloadSeasonsSelectFragment downloadSeasonsSelectFragment, View view) {
        DownloadSeasonsSelectFragment.K0(downloadSeasonsSelectFragment, view);
    }

    public static /* synthetic */ void I0(DownloadSeasonsSelectFragment downloadSeasonsSelectFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        DownloadSeasonsSelectFragment.L0(downloadSeasonsSelectFragment, baseQuickAdapter, view, n8);
    }

    private static final void K0(DownloadSeasonsSelectFragment downloadSeasonsSelectFragment, View view) {
        downloadSeasonsSelectFragment.N0();
    }

    private static final void L0(DownloadSeasonsSelectFragment downloadSeasonsSelectFragment, BaseQuickAdapter object, View object2, int n8) {
        block14: {
            long l8;
            long l9;
            Object object3;
            block13: {
                Intrinsics.h(object, "adapter");
                object3 = "<unused var>";
                Intrinsics.h(object2, (String)object3);
                object = ((BaseQuickAdapter)object).getItem(n8);
                object2 = "null cannot be cast to non-null type com.transsnet.downloader.bean.SeasonListBean";
                Intrinsics.f(object, (String)object2);
                object = (SeasonListBean)object;
                l9 = downloadSeasonsSelectFragment.p;
                long l10 = 0L;
                l8 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
                if (l8 == false) break block13;
                l9 = System.currentTimeMillis();
                l10 = downloadSeasonsSelectFragment.p;
                long l11 = (l9 -= l10) - (l10 = 1000L);
                l8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                if (l8 <= 0) break block14;
            }
            downloadSeasonsSelectFragment.p = l9 = System.currentTimeMillis();
            object2 = downloadSeasonsSelectFragment.o;
            int n9 = -1;
            Boolean bl = null;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                int n10;
                object2 = object2.iterator();
                int n11 = 0;
                while ((n10 = object2.hasNext()) != 0) {
                    int n12;
                    SeasonListBean seasonListBean = (SeasonListBean)object2.next();
                    Integer n13 = downloadSeasonsSelectFragment.q;
                    n10 = seasonListBean.getSeason();
                    if (n13 != null && (n12 = n13.intValue()) == n10) {
                        n9 = n11;
                        break;
                    }
                    ++n11;
                }
            }
            if (n9 >= 0) {
                object2 = downloadSeasonsSelectFragment.o;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                    l8 = object2.size();
                } else {
                    l8 = 0;
                    object2 = null;
                }
                if (n9 < l8) {
                    object2 = downloadSeasonsSelectFragment.o;
                    if (object2 != null && (object2 = (SeasonListBean)((BaseQuickAdapter)object2).f0(n9)) != null) {
                        ((SeasonListBean)object2).setSelected(false);
                    }
                    if ((object2 = downloadSeasonsSelectFragment.o) != null) {
                        bl = Boolean.FALSE;
                        ((RecyclerView$Adapter)object2).notifyItemChanged(n9, bl);
                    }
                }
            }
            ((SeasonListBean)object).setSelected(true);
            l8 = ((SeasonListBean)object).getSeason();
            downloadSeasonsSelectFragment.q = object2 = Integer.valueOf((int)l8);
            object2 = downloadSeasonsSelectFragment.o;
            if (object2 != null) {
                object3 = Boolean.TRUE;
                ((RecyclerView$Adapter)object2).notifyItemChanged(n8, object3);
            }
            int n14 = ((SeasonListBean)object).getSeason();
            downloadSeasonsSelectFragment.M0(n14);
            downloadSeasonsSelectFragment.N0();
        }
    }

    private final void M0(int n8) {
        Object object = this.s0();
        if (object != null && (object = ((DownloadResourcesDetectorViewModel)object).z()) != null) {
            Integer n9 = n8;
            ((b0)object).q(n9);
        }
    }

    private final void N0() {
        Object object = this.s0();
        if (object != null && (object = ((DownloadResourcesDetectorViewModel)object).p()) != null) {
            int n8 = 2;
            Integer n9 = n8;
            ((b0)object).q(n9);
        }
    }

    public j0 J0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = j0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public final void O0(ResourcesSeasonList resourcesSeasonList) {
        this.l = resourcesSeasonList;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        Object[] objectArray;
        Object object;
        s s8 = null;
        Object object2 = a.a;
        int n8 = 4;
        int n9 = 0;
        Object object3 = null;
        String string2 = "premium_d";
        Object object4 = "DownloadSeasonsSelectFragment --> initViewData()";
        int n10 = 0;
        Object object5 = null;
        a$a.f((a$a)object2, string2, (String)object4, false, n8, null);
        object2 = this.q;
        int n11 = 1;
        if (object2 == null) {
            object2 = this.s0();
            if (object2 == null || (object2 = ((DownloadResourcesDetectorViewModel)object2).h()) == null || (object2 = (Integer)((LiveData)object2).f()) == null) {
                object2 = n11;
            }
            this.q = object2;
        }
        if ((object2 = (j0)this.getMViewBinding()) != null) {
            int n12 = this.n;
            if (n12 == 0) {
                object4 = ((j0)object2).b;
                object5 = new DrawableCreator$Builder();
                object = ((Context)this.requireActivity()).getResources();
                n9 = R$color.gray_dark_00;
                n8 = ((Resources)object).getColor(n9);
                object5 = ((DrawableCreator$Builder)object5).setSolidColor(n8).build();
                ((View)object4).setBackground((Drawable)object5);
            }
            object4 = ((j0)object2).b.getLayoutParams();
            ((ViewGroup.LayoutParams)object4).height = n10 = this.o0();
            object4 = ((j0)object2).e;
            object5 = new x(this);
            ((View)object4).setOnClickListener((View.OnClickListener)object5);
            object4 = this.l;
            object5 = "tvTitle";
            object = "tvAllEpisodes";
            if (object4 != null && (object4 = ((ResourcesSeasonList)object4).getSeasons()) != null && (n12 = object4.size()) == n11) {
                object4 = ((j0)object2).g;
                Intrinsics.g(object4, (String)object);
                c.k((View)object4);
                object4 = ((j0)object2).h;
                Intrinsics.g(object4, (String)object5);
                c.h((View)object4);
            } else {
                object4 = ((j0)object2).g;
                Intrinsics.g(object4, (String)object);
                c.h((View)object4);
                object4 = ((j0)object2).h;
                Intrinsics.g(object4, (String)object5);
                c.k((View)object4);
            }
            object4 = this.m;
            object5 = SubjectType.EDUCATION;
            n10 = ((SubjectType)((Object)object5)).getValue();
            n8 = 0;
            object = null;
            if (object4 != null && (n12 = ((Integer)object4).intValue()) == n10) {
                object4 = (j0)this.getMViewBinding();
                if (object4 != null && (object4 = ((j0)object4).g) != null) {
                    object5 = Utils.a();
                    n9 = R$string.download_series_all_lessons;
                    object5 = ((Context)object5).getString(n9);
                    ((TextView)object4).setText((CharSequence)object5);
                }
                object4 = ((j0)object2).h;
                object5 = this.getContext();
                if (object5 != null) {
                    n8 = R$string.download_video_detail_units;
                    object3 = this.l;
                    n9 = object3 != null && (object3 = ((ResourcesSeasonList)object3).getSeasons()) != null ? object3.size() : n11;
                    object3 = String.valueOf(n9);
                    objectArray = new Object[n11];
                    objectArray[0] = object3;
                    object = ((Context)object5).getString(n8, objectArray);
                }
                ((TextView)object4).setText((CharSequence)object);
            } else {
                object4 = (j0)this.getMViewBinding();
                if (object4 != null && (object4 = ((j0)object4).g) != null) {
                    object5 = Utils.a();
                    n9 = R$string.download_series_all_episodes;
                    object5 = ((Context)object5).getString(n9);
                    ((TextView)object4).setText((CharSequence)object5);
                }
                object4 = ((j0)object2).h;
                object5 = this.getContext();
                if (object5 != null) {
                    n8 = R$string.download_video_detail_seasons;
                    object3 = this.l;
                    n9 = object3 != null && (object3 = ((ResourcesSeasonList)object3).getSeasons()) != null ? object3.size() : n11;
                    object3 = String.valueOf(n9);
                    objectArray = new Object[n11];
                    objectArray[0] = object3;
                    object = ((Context)object5).getString(n8, objectArray);
                }
                ((TextView)object4).setText((CharSequence)object);
            }
            object4 = ((j0)object2).f;
            object5 = this.getContext();
            if (object5 != null && (n10 = (int)(b.a((Context)object5) ? 1 : 0)) == n11) {
                object = this.requireContext();
                n9 = 2;
                object5 = new NpaGridLayoutManager((Context)object, n9);
            } else {
                object = this.requireContext();
                object5 = new NpaLinearLayoutManager((Context)object, n11, false);
            }
            ((RecyclerView)object4).setLayoutManager((RecyclerView$m)object5);
            object2 = ((j0)object2).f;
            object5 = this.m;
            this.o = object4 = new s((Integer)object5);
            object5 = new y(this);
            ((BaseQuickAdapter)object4).w1((d)object5);
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object4);
        }
        if ((object2 = this.l) != null) {
            object4 = new ArrayList();
            if ((object2 = ((ResourcesSeasonList)object2).getSeasons()) != null) {
                object2 = ((Iterable)object2).iterator();
                while ((n10 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                    int n13;
                    object5 = (ResourcesSeason)object2.next();
                    n9 = ((ResourcesSeason)object5).getSe();
                    objectArray = this.q;
                    n10 = ((ResourcesSeason)object5).getSe();
                    if (objectArray != null && (n13 = objectArray.intValue()) == n10) {
                        n10 = n11;
                    } else {
                        n10 = 0;
                        object5 = null;
                    }
                    object = new SeasonListBean(n9, n10 != 0);
                    object4.add(object);
                }
            }
            if ((s8 = this.o) != null) {
                s8.n1((Collection)object4);
            }
        }
    }

    public void initViewModel() {
    }

    /*
     * WARNING - void declaration
     */
    public void onCreate(Bundle object) {
        void var3_5;
        String string2;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        if (object != null) {
            string2 = "extra_dialog_style";
            boolean n8 = ((BaseBundle)object).getBoolean(string2);
        } else {
            boolean bl = true;
        }
        this.n = var3_5;
        object = this.getArguments();
        if (object != null) {
            string2 = "extra_subject_id_type";
            int n8 = ((BaseBundle)object).getInt(string2);
            object = n8;
        } else {
            boolean bl = false;
            object = null;
        }
        this.m = object;
    }

    public Animation onCreateAnimation(int n8, boolean bl, int n9) {
        Object object;
        if (bl) {
            object = this.getActivity();
            int n10 = R$anim.enter_bottom_menu;
            object = AnimationUtils.loadAnimation((Context)object, n10);
        } else {
            object = this.getActivity();
            int n11 = R$anim.exit_bottom_menu;
            object = AnimationUtils.loadAnimation((Context)object, n11);
        }
        return object;
    }

    public void retryLoadData() {
    }
}

