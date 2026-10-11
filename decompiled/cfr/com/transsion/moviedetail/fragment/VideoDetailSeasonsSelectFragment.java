/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import cn.v;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.util.b;
import com.transsion.moviedetail.fragment.VideoDetailSeasonsSelectFragment$a;
import com.transsion.moviedetail.fragment.f3;
import com.transsion.moviedetail.fragment.g3;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import com.transsnet.downloader.R$anim;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.s;
import com.transsnet.downloader.bean.SeasonListBean;
import java.util.ArrayList;
import java.util.Collection;
import jg.c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p6.d;

public final class VideoDetailSeasonsSelectFragment
extends BaseBottomDialogFragment {
    public static final VideoDetailSeasonsSelectFragment$a h;
    private ResourcesSeasonList b;
    private Integer c;
    private s d;
    private long e;
    private Integer f;
    private Function1 g;

    static {
        VideoDetailSeasonsSelectFragment$a videoDetailSeasonsSelectFragment$a;
        h = videoDetailSeasonsSelectFragment$a = new VideoDetailSeasonsSelectFragment$a(null);
    }

    public static /* synthetic */ void o0(VideoDetailSeasonsSelectFragment videoDetailSeasonsSelectFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        VideoDetailSeasonsSelectFragment.s0(videoDetailSeasonsSelectFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void p0(VideoDetailSeasonsSelectFragment videoDetailSeasonsSelectFragment, View view) {
        VideoDetailSeasonsSelectFragment.r0(videoDetailSeasonsSelectFragment, view);
    }

    private static final void r0(VideoDetailSeasonsSelectFragment videoDetailSeasonsSelectFragment, View view) {
        videoDetailSeasonsSelectFragment.u0();
    }

    private static final void s0(VideoDetailSeasonsSelectFragment videoDetailSeasonsSelectFragment, BaseQuickAdapter object, View object2, int n8) {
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
                l9 = videoDetailSeasonsSelectFragment.e;
                long l10 = 0L;
                l8 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
                if (l8 == false) break block13;
                l9 = System.currentTimeMillis();
                l10 = videoDetailSeasonsSelectFragment.e;
                long l11 = (l9 -= l10) - (l10 = 1000L);
                l8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                if (l8 <= 0) break block14;
            }
            videoDetailSeasonsSelectFragment.e = l9 = System.currentTimeMillis();
            object2 = videoDetailSeasonsSelectFragment.d;
            int n9 = -1;
            Boolean bl = null;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                int n10;
                object2 = object2.iterator();
                int n11 = 0;
                while ((n10 = object2.hasNext()) != 0) {
                    int n12;
                    SeasonListBean seasonListBean = (SeasonListBean)object2.next();
                    Integer n13 = videoDetailSeasonsSelectFragment.f;
                    n10 = seasonListBean.getSeason();
                    if (n13 != null && (n12 = n13.intValue()) == n10) {
                        n9 = n11;
                        break;
                    }
                    ++n11;
                }
            }
            if (n9 >= 0) {
                object2 = videoDetailSeasonsSelectFragment.d;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                    l8 = object2.size();
                } else {
                    l8 = 0;
                    object2 = null;
                }
                if (n9 < l8) {
                    object2 = videoDetailSeasonsSelectFragment.d;
                    if (object2 != null && (object2 = (SeasonListBean)((BaseQuickAdapter)object2).getItem(n9)) != null) {
                        ((SeasonListBean)object2).setSelected(false);
                    }
                    if ((object2 = videoDetailSeasonsSelectFragment.d) != null) {
                        bl = Boolean.FALSE;
                        ((RecyclerView$Adapter)object2).notifyItemChanged(n9, bl);
                    }
                }
            }
            ((SeasonListBean)object).setSelected(true);
            l8 = ((SeasonListBean)object).getSeason();
            videoDetailSeasonsSelectFragment.f = object2 = Integer.valueOf((int)l8);
            object2 = videoDetailSeasonsSelectFragment.d;
            if (object2 != null) {
                object3 = Boolean.TRUE;
                ((RecyclerView$Adapter)object2).notifyItemChanged(n8, object3);
            }
            int n14 = ((SeasonListBean)object).getSeason();
            videoDetailSeasonsSelectFragment.t0(n14);
            videoDetailSeasonsSelectFragment.u0();
        }
    }

    private final void t0(int n8) {
        Function1 function1 = this.g;
        if (function1 != null) {
            Integer n9 = n8;
            function1.invoke(n9);
        }
    }

    private final void u0() {
        this.l0(true);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        Object[] objectArray;
        int n8;
        int n9;
        Object object;
        Object object2;
        Object object3;
        Object object4 = (v)this.getMViewBinding();
        int n10 = 1;
        if (object4 != null) {
            Object object5;
            int n11;
            object3 = ((v)object4).d;
            object2 = new f3(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
            object3 = this.b;
            object2 = "tvTitle";
            object = "tvAllEpisodes";
            if (object3 != null && (object3 = ((ResourcesSeasonList)object3).getSeasons()) != null && (n11 = object3.size()) == n10) {
                object3 = ((v)object4).f;
                Intrinsics.g(object3, (String)object);
                jg.c.k((View)object3);
                object3 = ((v)object4).g;
                Intrinsics.g(object3, (String)object2);
                jg.c.h((View)object3);
            } else {
                object3 = ((v)object4).f;
                Intrinsics.g(object3, (String)object);
                jg.c.h((View)object3);
                object3 = ((v)object4).g;
                Intrinsics.g(object3, (String)object2);
                jg.c.k((View)object3);
            }
            object3 = this.c;
            object2 = SubjectType.EDUCATION;
            n9 = ((SubjectType)((Object)object2)).getValue();
            int n12 = 0;
            object = null;
            if (object3 != null && (n11 = ((Integer)object3).intValue()) == n9) {
                object3 = (v)this.getMViewBinding();
                if (object3 != null && (object3 = ((v)object3).f) != null) {
                    object2 = Utils.a();
                    n8 = R$string.download_series_all_lessons;
                    object2 = ((Context)object2).getString(n8);
                    ((TextView)object3).setText((CharSequence)object2);
                }
                object3 = ((v)object4).g;
                object2 = this.getContext();
                if (object2 != null) {
                    n12 = R$string.download_video_detail_units;
                    object5 = this.b;
                    n8 = object5 != null && (object5 = ((ResourcesSeasonList)object5).getSeasons()) != null ? object5.size() : n10;
                    object5 = String.valueOf(n8);
                    objectArray = new Object[n10];
                    objectArray[0] = object5;
                    object = ((Context)object2).getString(n12, objectArray);
                }
                ((TextView)object3).setText((CharSequence)object);
            } else {
                object3 = (v)this.getMViewBinding();
                if (object3 != null && (object3 = ((v)object3).f) != null) {
                    object2 = Utils.a();
                    n8 = R$string.download_series_all_episodes;
                    object2 = ((Context)object2).getString(n8);
                    ((TextView)object3).setText((CharSequence)object2);
                }
                object3 = ((v)object4).g;
                object2 = this.getContext();
                if (object2 != null) {
                    n12 = R$string.download_video_detail_seasons;
                    object5 = this.b;
                    n8 = object5 != null && (object5 = ((ResourcesSeasonList)object5).getSeasons()) != null ? object5.size() : n10;
                    object5 = String.valueOf(n8);
                    objectArray = new Object[n10];
                    objectArray[0] = object5;
                    object = ((Context)object2).getString(n12, objectArray);
                }
                ((TextView)object3).setText((CharSequence)object);
            }
            object3 = ((v)object4).e;
            object2 = this.getContext();
            if (object2 != null && (n9 = (int)(com.transsion.baseui.util.b.a((Context)object2) ? 1 : 0)) == n10) {
                object = this.requireContext();
                n8 = 2;
                object2 = new NpaGridLayoutManager((Context)object, n8);
            } else {
                object = this.requireContext();
                object2 = new NpaLinearLayoutManager((Context)object, n10, false);
            }
            ((RecyclerView)object3).setLayoutManager((RecyclerView$m)object2);
            object4 = ((v)object4).e;
            object2 = this.c;
            this.d = object3 = new s((Integer)object2);
            object2 = new g3(this);
            ((BaseQuickAdapter)object3).w1((d)object2);
            ((RecyclerView)object4).setAdapter((RecyclerView$Adapter)object3);
        }
        if ((object4 = this.b) != null) {
            object3 = new ArrayList();
            if ((object4 = ((ResourcesSeasonList)object4).getSeasons()) != null) {
                object4 = ((Iterable)object4).iterator();
                while ((n9 = object4.hasNext()) != 0) {
                    int n13;
                    object2 = (ResourcesSeason)object4.next();
                    n8 = ((ResourcesSeason)object2).getSe();
                    objectArray = this.f;
                    n9 = ((ResourcesSeason)object2).getSe();
                    if (objectArray != null && (n13 = objectArray.intValue()) == n9) {
                        n9 = n10;
                    } else {
                        n9 = 0;
                        object2 = null;
                    }
                    object = new SeasonListBean(n8, n9 != 0);
                    object3.add(object);
                }
            }
            if ((object4 = this.d) != null) {
                ((BaseQuickAdapter)object4).n1((Collection)object3);
            }
        }
    }

    public void initViewModel() {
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

    public v q0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = v.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void retryLoadData() {
    }

    public final void v0(ResourcesSeasonList resourcesSeasonList, Integer n8) {
        this.b = resourcesSeasonList;
        this.c = n8;
    }

    public final void w0(Function1 function1) {
        this.g = function1;
    }

    public final void x0(int n8) {
        Integer n9;
        this.f = n9 = Integer.valueOf(n8);
    }
}

