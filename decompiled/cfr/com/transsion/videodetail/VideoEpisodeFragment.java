/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetail.fragment.ResourceDetectorDialogFragment;
import com.transsion.moviedetail.fragment.ResourceDetectorDialogFragment$a;
import com.transsion.moviedetail.fragment.VideoDetailSeasonsSelectFragment;
import com.transsion.moviedetail.fragment.VideoDetailSeasonsSelectFragment$a;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import com.transsion.player.longvideo.helper.o0;
import com.transsion.videodetail.R$id;
import com.transsion.videodetail.R$layout;
import com.transsion.videodetail.VideoDetailAllEpisodesFragment;
import com.transsion.videodetail.VideoDetailAudioTrackSelectDialog;
import com.transsion.videodetail.VideoDetailViewModel;
import com.transsion.videodetail.VideoEpisodeFragment$a;
import com.transsion.videodetail.VideoEpisodeFragment$b;
import com.transsion.videodetail.VideoEpisodeFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.videodetail.VideoEpisodeFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.videodetail.adapter.b;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import com.transsion.videodetail.d1;
import com.transsion.videodetail.e1;
import com.transsion.videodetail.f1;
import com.transsion.videodetail.g1;
import com.transsion.videodetail.h1;
import com.transsion.videodetail.i1;
import com.transsion.videodetail.j1;
import com.transsion.videodetail.k1;
import com.transsion.videodetail.l1;
import com.transsion.videodetail.m1;
import com.transsion.videodetail.n1;
import com.transsion.videodetail.o1;
import com.transsion.videodetail.p1;
import com.transsion.videodetail.q1;
import com.transsion.videodetail.r1;
import com.transsion.videodetail.s1;
import com.transsion.videodetail.util.d;
import com.transsnet.downloader.R$string;
import ig.e;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import jg.c;
import jn.f;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KClass;
import lg.a;
import lg.a$a;

public final class VideoEpisodeFragment
extends BaseFragment {
    public static final VideoEpisodeFragment$a o;
    private final Lazy a;
    private final Lazy b;
    private b c;
    private Subject d;
    private long e;
    private String f;
    private final Lazy g;
    private boolean h;
    private Function1 i;
    private int j;
    private String k;
    private boolean l;
    private int m;
    private final int n;

    static {
        VideoEpisodeFragment$a videoEpisodeFragment$a;
        o = videoEpisodeFragment$a = new VideoEpisodeFragment$a(null);
    }

    public VideoEpisodeFragment() {
        int n8;
        Object object = Reflection.b(MovieDetailViewModel.class);
        Lambda lambda = new VideoEpisodeFragment$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda2 = new VideoEpisodeFragment$special$$inlined$activityViewModels$default$2(this);
        this.a = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        object = Reflection.b(VideoDetailViewModel.class);
        super(this);
        super(this);
        this.b = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        object = Reflection.b(o0.class);
        super(this);
        super(this);
        this.g = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        this.j = n8 = 1;
        this.k = "1-50";
        this.l = n8;
        this.m = n8;
        n8 = y.e() / 2;
        int n9 = a0.a(88.0f);
        this.n = n8 -= n9;
    }

    private static final Unit A0(VideoEpisodeFragment object, Pair object2) {
        a$a a$a = lg.a.a;
        Object object3 = ((Pair)object2).getFirst();
        Object object4 = ((Pair)object2).getSecond();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("\u5b57\u5e55\u9009\u62e9\u4e86, name:");
        charSequence.append(object3);
        charSequence.append(", ");
        charSequence.append(object4);
        charSequence = charSequence.toString();
        int n8 = 4;
        object4 = "VideoDetailEpisode";
        object3 = a$a;
        a$a.f(a$a, (String)object4, (String)charSequence, false, n8, null);
        boolean bl = ((VideoEpisodeFragment)object).h;
        if (bl) {
            a$a.f(a$a, "VideoDetailEpisode", "\u5b57\u5e55\u9009\u62e9\u4e86, \u662f\u591a\u914d\u97f3\uff0c\u4e0d\u5c55\u793a\u5b57\u5e55", false, 4, null);
            return Unit.a;
        }
        object3 = ((Pair)object2).getFirst();
        bl = Intrinsics.c(object3, object4 = "Off");
        if (bl) {
            object3 = a$a;
            a$a.f(a$a, "VideoDetailEpisode", "\u5173\u95ed\u4e86\u5b57\u5e55\uff0c\u6587\u6848\u4e0d\u66f4\u6539", false, 4, null);
            return Unit.a;
        }
        if ((object = (jx.d)((BaseFragment)object).getMViewBinding()) != null && (object = ((jx.d)object).i) != null) {
            object2 = (CharSequence)((Pair)object2).getFirst();
            ((TextView)object).setText((CharSequence)object2);
        }
        return Unit.a;
    }

    private static final Unit B0(VideoEpisodeFragment object, List collection) {
        boolean bl;
        if ((collection = (Collection)collection) != null && !(bl = collection.isEmpty())) {
            if ((object = (jx.d)((BaseFragment)object).getMViewBinding()) != null && (object = ((jx.d)object).i) != null) {
                jg.c.k((View)object);
            }
            return Unit.a;
        }
        if ((object = (jx.d)((BaseFragment)object).getMViewBinding()) != null && (object = ((jx.d)object).i) != null) {
            jg.c.g((View)object);
        }
        return Unit.a;
    }

    private final void C0(boolean bl) {
        Object object = (jx.d)this.getMViewBinding();
        if (object != null && (object = ((jx.d)object).h) != null) {
            float f9;
            int n8;
            Object object2 = ((View)object).getContext();
            int n9 = 0;
            Object object3 = new NpaLinearLayoutManager((Context)object2, 0, false);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
            if (bl) {
                n8 = 0;
                f9 = 0.0f;
                object2 = null;
            } else {
                n8 = 0x40800000;
                f9 = 4.0f;
            }
            int n10 = 2;
            float f10 = 8.0f;
            float f11 = 12.0f;
            object3 = new e(f10, 0.0f, f9, f11, n10, null);
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object3);
            object2 = this.d;
            if (object2 != null && (object2 = ((Subject)object2).getSubjectType()) != null) {
                n8 = (Integer)object2;
            } else {
                object2 = SubjectType.MOVIE;
                n8 = ((SubjectType)((Object)object2)).getValue();
            }
            n9 = R$layout.item_video_detail_episode;
            object3 = new b(n8, bl, n9);
            i1 i12 = new i1(this, (b)object3);
            ((BaseQuickAdapter)object3).w1(i12);
            this.c = object3;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
        }
    }

    private static final void D0(VideoEpisodeFragment object, b object2, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        block3: {
            long l8;
            block2: {
                String string2 = "<unused var>";
                Intrinsics.h(baseQuickAdapter, string2);
                Intrinsics.h(view, string2);
                l8 = ((VideoEpisodeFragment)object).e;
                long l9 = 0L;
                long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
                if (l10 == false) break block2;
                l8 = System.currentTimeMillis();
                l9 = ((VideoEpisodeFragment)object).e;
                long l11 = (l8 -= l9) - (l9 = 1000L);
                l10 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                if (l10 <= 0) break block3;
            }
            ((VideoEpisodeFragment)object).e = l8 = System.currentTimeMillis();
            object = ((VideoEpisodeFragment)object).s0();
            object2 = (VideoDetailMediaSource)((BaseQuickAdapter)object2).f0(n8);
            ((VideoDetailViewModel)object).C((VideoDetailMediaSource)object2);
        }
    }

    private static final void E0(VideoEpisodeFragment videoEpisodeFragment, View object) {
        Object object2 = lg.a.a;
        int n8 = 4;
        Object object3 = "VideoEpisodeFragment";
        String string2 = "innerTvTitle click then switch audio track";
        a$a.f((a$a)object2, (String)object3, string2, false, n8, null);
        object = videoEpisodeFragment.d;
        if (object != null && (object = ((Subject)object).getSubjectId()) != null && (object2 = videoEpisodeFragment.getParentFragment()) != null) {
            object3 = new VideoDetailAudioTrackSelectDialog();
            ((VideoDetailAudioTrackSelectDialog)object3).A0((String)object);
            int n9 = R$id.fl_bottom_dialog_container;
            ((BaseBottomDialogFragment)object3).n0((Fragment)object2, n9);
            object = new j1(videoEpisodeFragment);
            ((VideoDetailAudioTrackSelectDialog)object3).z0((Function1)object);
        }
    }

    private static final Unit F0(VideoEpisodeFragment object, DubsInfo dubsInfo) {
        String string2 = "it";
        Intrinsics.h(dubsInfo, string2);
        object = ((VideoEpisodeFragment)object).i;
        if (object != null) {
            object.invoke(dubsInfo);
        }
        return Unit.a;
    }

    private static final void G0(VideoEpisodeFragment videoEpisodeFragment, View object) {
        object = videoEpisodeFragment.getParentFragment();
        if (object != null) {
            Object object2 = VideoDetailSeasonsSelectFragment.h;
            ResourcesSeasonList resourcesSeasonList = (ResourcesSeasonList)videoEpisodeFragment.s0().z().f();
            Serializable serializable = videoEpisodeFragment.d;
            serializable = serializable != null ? serializable.getSubjectType() : null;
            object2 = ((VideoDetailSeasonsSelectFragment$a)object2).a(resourcesSeasonList, (Integer)serializable);
            int n8 = videoEpisodeFragment.j;
            ((VideoDetailSeasonsSelectFragment)object2).x0(n8);
            n8 = R$id.fl_bottom_dialog_container;
            ((BaseBottomDialogFragment)object2).n0((Fragment)object, n8);
            object = new h1(videoEpisodeFragment);
            ((VideoDetailSeasonsSelectFragment)object2).w0((Function1)object);
        }
    }

    private static final Unit H0(VideoEpisodeFragment videoEpisodeFragment, int n8) {
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setSeasonSelectCallback, season:");
        stringBuilder.append(n8);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "VideoDetailEpisode", string2, false, 4, null);
        videoEpisodeFragment.j = n8;
        videoEpisodeFragment.N0(n8);
        videoEpisodeFragment.R0();
        return Unit.a;
    }

    private static final void I0(VideoEpisodeFragment videoEpisodeFragment, View object) {
        Fragment fragment;
        object = videoEpisodeFragment.d;
        if (object != null && (fragment = videoEpisodeFragment.getParentFragment()) != null) {
            VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment = new VideoDetailAllEpisodesFragment();
            int n8 = videoEpisodeFragment.j;
            ResourcesSeasonList resourcesSeasonList = (ResourcesSeasonList)videoEpisodeFragment.s0().z().f();
            videoDetailAllEpisodesFragment.H0((Subject)object, n8, resourcesSeasonList);
            int n9 = R$id.fl_bottom_dialog_container;
            videoDetailAllEpisodesFragment.n0(fragment, n9);
            object = new g1(videoEpisodeFragment);
            videoDetailAllEpisodesFragment.I0((Function1)object);
        }
    }

    private static final Unit J0(VideoEpisodeFragment videoEpisodeFragment, VideoDetailMediaSource videoDetailMediaSource) {
        block3: {
            long l8;
            block2: {
                l8 = videoEpisodeFragment.e;
                long l9 = 0L;
                long l10 = l8 - l9;
                long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
                if (l11 == false) break block2;
                l8 = System.currentTimeMillis();
                l9 = videoEpisodeFragment.e;
                long l12 = (l8 -= l9) - (l9 = 1000L);
                l11 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
                if (l11 <= 0) break block3;
            }
            videoEpisodeFragment.e = l8 = System.currentTimeMillis();
            videoEpisodeFragment.M0(videoDetailMediaSource);
        }
        return Unit.a;
    }

    private static final void K0(VideoEpisodeFragment object, View object2) {
        object2 = ((VideoEpisodeFragment)object).d;
        if (object2 != null && (object2 = ((Subject)object2).getResourceDetectors()) != null && (object2 = (ResourceDetectors)CollectionsKt.k0((List)object2)) != null) {
            Object object3 = ResourceDetectorDialogFragment.e;
            Object object4 = ((VideoEpisodeFragment)object).d;
            if (object4 == null || (object4 = ((Subject)object4).getTitle()) == null) {
                object4 = "";
            }
            object2 = ((ResourceDetectorDialogFragment$a)object3).a((String)object4, (ResourceDetectors)object2);
            object = ((Fragment)object).getChildFragmentManager();
            Intrinsics.g(object, "getChildFragmentManager(...)");
            object3 = "ResourceDetectorFragment --> ";
            ((BaseDialog)object2).show((FragmentManager)object, (String)object3);
        }
    }

    private static final void L0(VideoEpisodeFragment object, View object2) {
        object2 = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_DETAIL");
        Object object3 = ((VideoEpisodeFragment)object).d;
        object3 = object3 != null ? ((Subject)object3).getSubjectId() : null;
        object2 = ((Navigator)object2).K("subject_id", (String)object3);
        object = ((Fragment)object).getContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    private final void M0(VideoDetailMediaSource object) {
        this.s0().C((VideoDetailMediaSource)object);
        Iterator iterator = this.c;
        int n8 = -1;
        int n9 = 0;
        if (iterator != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
            int n10;
            iterator = iterator.iterator();
            int n11 = 0;
            while ((n10 = iterator.hasNext()) != 0) {
                int n12;
                int n13;
                VideoDetailMediaSource videoDetailMediaSource = (VideoDetailMediaSource)iterator.next();
                if (object != null && (n13 = videoDetailMediaSource.getSe()) == (n12 = ((VideoDetailMediaSource)object).getSe()) && (n10 = videoDetailMediaSource.getEp()) == (n13 = ((VideoDetailMediaSource)object).getEp())) {
                    n8 = n11;
                    break;
                }
                ++n11;
            }
        }
        if (n8 >= 0) {
            object = this.c;
            if (object != null) {
                n9 = ((BaseQuickAdapter)object).getItemCount();
            }
            if (n8 < n9) {
                this.O0(n8);
            }
        }
    }

    private final void N0(int n8) {
        this.j = n8;
        Object object = this.q0().K();
        Object object2 = n8;
        ((b0)object).q(object2);
        object = this.c;
        if (object != null) {
            object2 = com.transsion.videodetail.util.d.a;
            VideoDetailViewModel videoDetailViewModel = this.s0();
            Collection collection = ((d)object2).a(videoDetailViewModel, n8);
            ((BaseQuickAdapter)object).n1(collection);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void O0(int n8) {
        Object object;
        if (n8 < 0) {
            return;
        }
        try {
            object = this.getMViewBinding();
            object = (jx.d)object;
            if (object != null && (object = ((jx.d)object).h) != null) {
                ((RecyclerView)object).scrollToPosition(n8);
            }
            object = this.getMViewBinding();
            object = (object = (jx.d)object) != null && (object = ((jx.d)object).h) != null ? ((RecyclerView)object).getLayoutManager() : null;
        }
        catch (Throwable throwable) {
            return;
        }
        int n9 = object instanceof LinearLayoutManager;
        if (n9 == 0) return;
        {
            object = (LinearLayoutManager)object;
            n9 = this.n;
            if (n9 <= 0) {
                n9 = 0;
            }
            ((LinearLayoutManager)object).scrollToPositionWithOffset(n8, n9);
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void Q0(VideoDetailMediaSource var1_1) {
        block18: {
            block17: {
                block16: {
                    var2_2 = this.c;
                    if (var2_2 != null) {
                        var2_2.F1((VideoDetailMediaSource)var1_1);
                    }
                    var3_3 = lg.a.a;
                    var4_4 = 0;
                    var2_2 = null;
                    if (var1_1 != null) {
                        var5_5 = var1_1.getSe();
                        var6_6 = var5_5;
                    } else {
                        var5_5 = 0;
                        var6_6 = null;
                    }
                    if (var1_1 != null) {
                        var7_7 = var1_1.getEp();
                        var8_8 = var7_7;
                    } else {
                        var7_7 = 0;
                        var8_8 = null;
                    }
                    var9_9 /* !! */  = new StringBuilder();
                    var10_10 = "setPlayingItem,--------, se:";
                    var9_9 /* !! */ .append((String)var10_10);
                    var9_9 /* !! */ .append(var6_6);
                    var9_9 /* !! */ .append(", ep:");
                    var9_9 /* !! */ .append(var8_8);
                    var8_8 = var9_9 /* !! */ .toString();
                    var11_11 = 4;
                    var12_12 = 0;
                    var13_13 = null;
                    var6_6 = "VideoDetailEpisode";
                    var14_14 = 0;
                    var9_9 /* !! */  = null;
                    a$a.f((a$a)var3_3, (String)var6_6, (String)var8_8, false, var11_11, null);
                    var15_15 = this.l;
                    var5_5 = 1;
                    var7_7 = 0;
                    var8_8 = null;
                    if (var15_15 == 0) break block17;
                    var2_2 = (ResourcesSeasonList)this.s0().z().f();
                    if (var2_2 != null && (var2_2 = var2_2.getSeasons()) != null) {
                        var2_2 = var2_2.iterator();
                        while ((var15_15 = var2_2.hasNext()) != 0) {
                            var3_3 = (ResourcesSeason)var2_2.next();
                            if (var1_1 == null || (var15_15 = var3_3.getSe()) != (var14_14 = var1_1.getSe())) {
                                ++var7_7;
                                continue;
                            }
                            break block16;
                        }
                        var7_7 = var4_4 = -1;
                    }
                }
                if (var7_7 > 0) {
                    if (var1_1 != null) {
                        var5_5 = var1_1.getSe();
                    }
                    this.j = var5_5;
                    var8_8 = lg.a.a;
                    var1_1 = new StringBuilder();
                    var2_2 = "setPlayingItem,  curSeason\uff1a";
                    var1_1.append((String)var2_2);
                    var1_1.append(var5_5);
                    var10_10 = var1_1.toString();
                    var16_16 = 4;
                    var17_18 = null;
                    var9_9 /* !! */  = "VideoDetailEpisode";
                    var12_12 = 0;
                    var13_13 = null;
                    a$a.f((a$a)var8_8, (String)var9_9 /* !! */ , (String)var10_10, false, var16_16, null);
                    var18_20 = this.j;
                    this.N0(var18_20);
                }
                break block18;
            }
            var3_3 = (Map)this.s0().t().f();
            if (var3_3 == null) break block18;
            var3_3 = var3_3.entrySet().iterator();
            var14_14 = 0;
            var9_9 /* !! */  = null;
            while ((var11_11 = (int)var3_3.hasNext()) != 0) {
                block19: {
                    var10_10 = var3_3.next();
                    var13_13 = (Collection)var10_10.getValue();
                    var12_12 = var13_13.isEmpty();
                    if (var12_12 != 0) break block19;
                    var13_13 = (VideoDetailMediaSource)CollectionsKt.i0((List)var10_10.getValue());
                    var19_21 = (VideoDetailMediaSource)CollectionsKt.u0((List)var10_10.getValue());
                    var12_12 = var13_13.getEp();
                    var16_17 = var19_21.getEp();
                    var17_19 = new IntRange(var12_12, var16_17);
                    if (var1_1 != null) {
                        var12_12 = var1_1.getEp();
                        var13_13 = var12_12;
                    } else {
                        var12_12 = 0;
                        var13_13 = null;
                    }
                    if (var13_13 == null) ** GOTO lbl-1000
                    var12_12 = var13_13.intValue();
                    if ((var12_12 = (int)var17_19.o(var12_12)) != 0) {
                        var12_12 = var5_5;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var12_12 = 0;
                        var13_13 = null;
                    }
                    if (var12_12 != 0) {
                        this.k = var10_10 = (String)var10_10.getKey();
                        var13_13 = lg.a.a;
                        var19_21 = new StringBuilder();
                        var19_21.append("setPlayingItem,index:");
                        var19_21.append(var14_14);
                        var19_21.append(", EpTabTitle:");
                        var19_21.append((String)var10_10);
                        var17_19 = var19_21.toString();
                        var20_22 = 4;
                        var19_21 = "VideoDetailEpisode";
                        a$a.f((a$a)var13_13, (String)var19_21, (String)var17_19, false, var20_22, null);
                    }
                }
                ++var14_14;
            }
        }
    }

    private final void R0() {
        int n8;
        Object object = this.d;
        int n9 = 0;
        String string2 = null;
        int n10 = 1;
        if (object != null && (n8 = ((Subject)object).isTvType()) == n10) {
            object = (jx.d)this.getMViewBinding();
            if (object != null && (object = ((jx.d)object).f) != null) {
                Context context = this.getContext();
                if (context != null) {
                    n9 = R$string.download_video_detail_season_index;
                    int n11 = this.j;
                    String string3 = jn.f.a(n11);
                    Object[] objectArray = new Object[n10];
                    objectArray[0] = string3;
                    string2 = context.getString(n9, objectArray);
                }
                ((TextView)object).setText(string2);
            }
        } else {
            object = this.d;
            if (object != null && (n8 = ((Subject)object).isEduType()) == n10 && (object = (jx.d)this.getMViewBinding()) != null && (object = ((jx.d)object).f) != null) {
                Context context = this.getContext();
                if (context != null) {
                    n9 = R$string.download_video_detail_unit_index;
                    int n12 = this.j;
                    String string4 = jn.f.a(n12);
                    Object[] objectArray = new Object[n10];
                    objectArray[0] = string4;
                    string2 = context.getString(n9, objectArray);
                }
                ((TextView)object).setText(string2);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    private final void S0(List var1_1) {
        var2_2 = var1_1;
        var2_2 = (Collection)var1_1;
        if (var2_2 != null && (var3_4 = var2_2.isEmpty()) == 0) {
            var3_4 = var1_1.size();
            var4_5 = 6;
            var5_6 = 0;
            var6_7 = 1;
            if (var3_4 > var6_7 && (var2_2 = this.d) != null && (var3_4 = (int)var2_2.isMovieType()) == var6_7) {
                var2_2 = (jx.d)this.getMViewBinding();
                if (var2_2 != null && (var2_2 = var2_2.h) != null && (var7_8 = var2_2.getItemDecorationCount()) > 0) {
                    ** try [egrp 0[TRYBLOCK] [0 : 100->103)] { 
lbl12:
                    // 1 sources

                    var2_2.removeItemDecorationAt(0);
                    var2_2 = Unit.a;
                    try {
                        Result.constructor-impl(var2_2);
                    }
lbl20:
                    // 3 sources

                    catch (Throwable var2_3) {
                        var2_2 = ResultKt.a(var2_3);
                        Result.constructor-impl(var2_2);
                    }
                }
                if ((var2_2 = (jx.d)this.getMViewBinding()) != null && (var2_2 = var2_2.h) != null) {
                    var7_8 = var1_1.size();
                    if (var7_8 > var4_5) {
                        var7_8 = 0x41400000;
                        var9_10 = 12.0f;
                    } else {
                        var7_8 = 0;
                        var9_10 = 0.0f;
                    }
                    var10_11 = 2;
                    var11_12 = 8.0f;
                    var12_13 = 12.0f;
                    var8_9 = new e(var11_12, 0.0f, var12_13, var9_10, var10_11, null);
                    var2_2.addItemDecoration(var8_9);
                }
            }
            if ((var2_2 = (jx.d)this.getMViewBinding()) != null && (var2_2 = var2_2.j) != null) {
                var7_8 = var1_1.size();
                if (var7_8 <= var4_5) {
                    var6_7 = 0;
                }
                if (var6_7 == 0) {
                    var5_6 = 8;
                }
                var2_2.setVisibility(var5_6);
            }
            if ((var1_1 = (VideoDetailMediaSource)CollectionsKt.k0((List)var1_1)) != null && (var3_4 = var1_1.getSe()) == 0 && (var3_4 = var1_1.getEp()) == 0) {
                var2_2 = this.d;
                if (var2_2 != null) {
                    var2_2 = var2_2.getTitle();
                } else {
                    var3_4 = 0;
                    var2_2 = null;
                }
                var1_1.setName((String)var2_2);
            }
            if ((var1_1 = this.c) != null) {
                var2_2 = com.transsion.videodetail.util.d.a;
                var13_14 = this.s0();
                var5_6 = this.j;
                var2_2 = var2_2.a(var13_14, var5_6);
                var1_1.n1((Collection)var2_2);
            }
        }
    }

    public static /* synthetic */ void a0(VideoEpisodeFragment videoEpisodeFragment, View view) {
        VideoEpisodeFragment.I0(videoEpisodeFragment, view);
    }

    public static /* synthetic */ void b0(VideoEpisodeFragment videoEpisodeFragment, View view) {
        VideoEpisodeFragment.G0(videoEpisodeFragment, view);
    }

    public static /* synthetic */ void c0(VideoEpisodeFragment videoEpisodeFragment, View view) {
        VideoEpisodeFragment.E0(videoEpisodeFragment, view);
    }

    public static /* synthetic */ Unit d0(VideoEpisodeFragment videoEpisodeFragment, ResourcesSeasonList resourcesSeasonList) {
        return VideoEpisodeFragment.v0(videoEpisodeFragment, resourcesSeasonList);
    }

    public static /* synthetic */ Unit e0(VideoEpisodeFragment videoEpisodeFragment, DubsInfo dubsInfo) {
        return VideoEpisodeFragment.F0(videoEpisodeFragment, dubsInfo);
    }

    public static /* synthetic */ Unit f0(VideoEpisodeFragment videoEpisodeFragment, VideoDetailMediaSource videoDetailMediaSource) {
        return VideoEpisodeFragment.x0(videoEpisodeFragment, videoDetailMediaSource);
    }

    public static /* synthetic */ Unit g0(VideoEpisodeFragment videoEpisodeFragment, Pair pair) {
        return VideoEpisodeFragment.A0(videoEpisodeFragment, pair);
    }

    public static /* synthetic */ Unit h0(VideoEpisodeFragment videoEpisodeFragment, List list2) {
        return VideoEpisodeFragment.w0(videoEpisodeFragment, list2);
    }

    public static /* synthetic */ Unit i0(VideoEpisodeFragment videoEpisodeFragment, Integer n8) {
        return VideoEpisodeFragment.y0(videoEpisodeFragment, n8);
    }

    public static /* synthetic */ void j0(VideoEpisodeFragment videoEpisodeFragment, View view) {
        VideoEpisodeFragment.K0(videoEpisodeFragment, view);
    }

    public static /* synthetic */ Unit k0(VideoEpisodeFragment videoEpisodeFragment, List list2) {
        return VideoEpisodeFragment.B0(videoEpisodeFragment, list2);
    }

    public static /* synthetic */ Unit l0(VideoEpisodeFragment videoEpisodeFragment, int n8) {
        return VideoEpisodeFragment.H0(videoEpisodeFragment, n8);
    }

    public static /* synthetic */ Unit m0(VideoEpisodeFragment videoEpisodeFragment, ResourcesSeasonList resourcesSeasonList) {
        return VideoEpisodeFragment.z0(videoEpisodeFragment, resourcesSeasonList);
    }

    public static /* synthetic */ void n0(VideoEpisodeFragment videoEpisodeFragment, View view) {
        VideoEpisodeFragment.L0(videoEpisodeFragment, view);
    }

    public static /* synthetic */ void o0(VideoEpisodeFragment videoEpisodeFragment, b b9, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        VideoEpisodeFragment.D0(videoEpisodeFragment, b9, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit p0(VideoEpisodeFragment videoEpisodeFragment, VideoDetailMediaSource videoDetailMediaSource) {
        return VideoEpisodeFragment.J0(videoEpisodeFragment, videoDetailMediaSource);
    }

    private final MovieDetailViewModel q0() {
        return (MovieDetailViewModel)this.a.getValue();
    }

    private final o0 r0() {
        return (o0)this.g.getValue();
    }

    private final VideoDetailViewModel s0() {
        return (VideoDetailViewModel)this.b.getValue();
    }

    private final void u0(ResourcesSeasonList object) {
        int n8;
        int n9;
        Object object2;
        CharSequence charSequence;
        Object object3;
        int n10;
        int n11;
        Object object4;
        block6: {
            block4: {
                block5: {
                    if (object != null && (object4 = ((ResourcesSeasonList)object).getSeasons()) != null && (n11 = object4.isEmpty()) == (n10 = 1)) {
                        return;
                    }
                    if (object == null || (object = ((ResourcesSeasonList)object).getSeasons()) == null) break block4;
                    n11 = (object = ((Iterable)object).iterator()).hasNext() ? 1 : 0;
                    if (n11 == 0) break block5;
                    object4 = object.next();
                    n10 = object.hasNext() ? 1 : 0;
                    if (n10 != 0) {
                        boolean bl;
                        object3 = object4;
                        object3 = (ResourcesSeason)object4;
                        n10 = ((ResourcesSeason)object3).getSe();
                        do {
                            charSequence = object.next();
                            object2 = charSequence;
                            object2 = (ResourcesSeason)((Object)charSequence);
                            n9 = ((ResourcesSeason)object2).getSe();
                            if (n10 <= n9) continue;
                            object4 = charSequence;
                            n10 = n9;
                        } while (bl = object.hasNext());
                    }
                    object4 = (ResourcesSeason)object4;
                    if (object4 == null) break block4;
                    n8 = ((ResourcesSeason)object4).getSe();
                    break block6;
                }
                object = new NoSuchElementException();
                throw object;
            }
            n8 = this.j;
        }
        object4 = lg.a.a;
        n10 = this.j;
        charSequence = new StringBuilder();
        charSequence.append("initCurSeason, minSeason:");
        charSequence.append(n8);
        charSequence.append("\uff0c curSeason\uff1a");
        charSequence.append(n10);
        charSequence = charSequence.toString();
        int n12 = 4;
        object3 = "VideoDetailEpisode";
        n9 = 0;
        object2 = null;
        a$a.f((a$a)object4, (String)object3, (String)charSequence, false, n12, null);
        n11 = this.j;
        if (n11 < n8) {
            this.j = n8;
            this.R0();
        }
    }

    private static final Unit v0(VideoEpisodeFragment videoEpisodeFragment, ResourcesSeasonList object) {
        boolean bl;
        videoEpisodeFragment.u0((ResourcesSeasonList)object);
        videoEpisodeFragment.hideLoading();
        object = videoEpisodeFragment.d;
        boolean bl2 = true;
        if (!(object != null && (bl = ((Subject)object).isTvType()) == bl2 || (object = videoEpisodeFragment.d) != null && (bl = ((Subject)object).isEduType()) == bl2)) {
            bl2 = false;
        }
        videoEpisodeFragment.C0(bl2);
        return Unit.a;
    }

    private static final Unit w0(VideoEpisodeFragment videoEpisodeFragment, List list2) {
        videoEpisodeFragment.S0(list2);
        return Unit.a;
    }

    private static final Unit x0(VideoEpisodeFragment videoEpisodeFragment, VideoDetailMediaSource videoDetailMediaSource) {
        videoEpisodeFragment.Q0(videoDetailMediaSource);
        return Unit.a;
    }

    private static final Unit y0(VideoEpisodeFragment videoEpisodeFragment, Integer n8) {
        videoEpisodeFragment.R0();
        return Unit.a;
    }

    private static final Unit z0(VideoEpisodeFragment object, ResourcesSeasonList object2) {
        int n8;
        int n9 = 1;
        int n10 = object2 != null && (object2 = ((ResourcesSeasonList)object2).getSeasons()) != null ? object2.size() : n9;
        ((VideoEpisodeFragment)object).m = n10;
        Object object3 = (jx.d)((BaseFragment)object).getMViewBinding();
        if (object3 != null && (object3 = ((jx.d)object3).f) != null && (n8 = ((View)object3).getVisibility()) == 0) {
            if (n10 == n9) {
                if ((object = (jx.d)((BaseFragment)object).getMViewBinding()) != null && (object = ((jx.d)object).f) != null) {
                    jg.c.g((View)object);
                }
            } else if ((object = (jx.d)((BaseFragment)object).getMViewBinding()) != null && (object = ((jx.d)object).f) != null) {
                jg.c.k((View)object);
            }
        }
        return Unit.a;
    }

    public final void P0(Function1 function1) {
        this.i = function1;
    }

    /*
     * Unable to fully structure code
     */
    public void initData(View var1_1, Bundle var2_2) {
        block12: {
            Intrinsics.h(var1_1, "view");
            super.initData((View)var1_1, (Bundle)var2_2);
            var1_1 = this.s0().z();
            var2_2 = new o1(this);
            var3_3 = new VideoEpisodeFragment$b((Function1)var2_2);
            var1_1.j(this, var3_3);
            var1_1 = this.s0().s();
            var2_2 = new p1(this);
            var3_3 = new VideoEpisodeFragment$b((Function1)var2_2);
            var1_1.j(this, var3_3);
            var1_1 = this.s0().x();
            var2_2 = new q1(this);
            var3_3 = new VideoEpisodeFragment$b((Function1)var2_2);
            var1_1.j(this, var3_3);
            var1_1 = this.q0().K();
            var2_2 = new r1(this);
            var3_3 = new VideoEpisodeFragment$b((Function1)var2_2);
            var1_1.j(this, var3_3);
            var1_1 = this.s0().z();
            var2_2 = new s1(this);
            var3_3 = new VideoEpisodeFragment$b((Function1)var2_2);
            var1_1.j(this, var3_3);
            var1_1 = this.d;
            var4_4 = 0;
            var2_2 = null;
            var5_5 = 1;
            if (var1_1 == null) break block12;
            var6_6 = var1_1.getSubjectId();
            if ((var1_1 = var1_1.getDubs()) == null) ** GOTO lbl-1000
            var7_7 = var1_1;
            var7_7 = (Collection)var1_1;
            var8_8 = var7_7.isEmpty() ^ var5_5;
            if (var8_8 == var5_5 && (var8_8 = var1_1.size()) > var5_5) {
                var8_8 = var5_5;
            } else lbl-1000:
            // 2 sources

            {
                var8_8 = 0;
                var7_7 = null;
            }
            this.h = var8_8;
            if (var1_1 != null) {
                block11: {
                    var1_1 = ((Iterable)var1_1).iterator();
                    while ((var8_8 = (int)var1_1.hasNext()) != 0) {
                        var9_9 = var7_7 = var1_1.next();
                        var9_9 = ((DubsInfo)var7_7).getSubjectId();
                        var10_10 = Intrinsics.c(var9_9, var6_6);
                        if (!var10_10) continue;
                        break block11;
                    }
                    var8_8 = 0;
                    var7_7 = null;
                }
                var7_7 = (DubsInfo)var7_7;
                if (var7_7 != null && (var11_11 = (int)this.h) != 0) {
                    var7_7.setSelected((boolean)var5_5);
                    var1_1 = (jx.d)this.getMViewBinding();
                    if (var1_1 != null && (var1_1 = var1_1.i) != null) {
                        var6_6 = var7_7.getLanName();
                        var1_1.setText(var6_6);
                    }
                }
            }
        }
        if ((var1_1 = this.d) != null && (var11_11 = var1_1.isMovieType()) == var5_5 || (var1_1 = this.d) != null && (var11_11 = var1_1.isTvType()) == var5_5) {
            var1_1 = (jx.d)this.getMViewBinding();
            if (var1_1 != null && (var1_1 = var1_1.i) != null) {
                var5_5 = this.h;
                if (var5_5 == 0) {
                    var4_4 = 8;
                }
                var1_1.setVisibility(var4_4);
            }
        } else {
            var1_1 = (jx.d)this.getMViewBinding();
            if (var1_1 != null && (var1_1 = var1_1.i) != null) {
                jg.c.g((View)var1_1);
            }
        }
        var1_1 = this.r0().d();
        var2_2 = new e1(this);
        var3_3 = new VideoEpisodeFragment$b((Function1)var2_2);
        var1_1.j(this, var3_3);
        var1_1 = this.r0().c();
        var2_2 = new f1(this);
        var3_3 = new VideoEpisodeFragment$b((Function1)var2_2);
        var1_1.j(this, var3_3);
    }

    public void initView(View object, Bundle bundle) {
        int n8 = 1;
        Object object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (jx.d)this.getMViewBinding();
        if (object != null && (object = ((jx.d)object).j) != null) {
            object2 = new d1(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.d) != null && (object = ((Subject)object).getResourceDetectors()) != null && (object = (ResourceDetectors)CollectionsKt.k0((List)object)) != null && (object2 = (jx.d)this.getMViewBinding()) != null && (object2 = ((jx.d)object2).d) != null) {
            object = ((ResourceDetectors)object).getUploadBy();
            ((TextView)object2).setText((CharSequence)object);
        }
        object = new k1(this);
        object2 = (jx.d)this.getMViewBinding();
        if (object2 != null && (object2 = ((jx.d)object2).c) != null) {
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = (jx.d)this.getMViewBinding()) != null && (object2 = ((jx.d)object2).d) != null) {
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object = (jx.d)this.getMViewBinding()) != null && (object = ((jx.d)object).b) != null) {
            object2 = new l1(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = (jx.d)this.getMViewBinding()) != null && (object = ((jx.d)object).i) != null) {
            object2 = new m1(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = (jx.d)this.getMViewBinding()) != null && (object = ((jx.d)object).f) != null) {
            object2 = new n1(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = (jx.d)this.getMViewBinding()) != null) {
            int n9;
            object2 = this.d;
            int n10 = 0;
            String string2 = null;
            String string3 = "ivSeasons";
            if (object2 != null && (n9 = ((Subject)object2).isTvType()) == n8) {
                object2 = ((jx.d)object).f;
                Intrinsics.g(object2, string3);
                jg.c.k((View)object2);
                object = ((jx.d)object).f;
                object2 = this.getContext();
                if (object2 != null) {
                    n10 = R$string.download_video_detail_season_index;
                    int n11 = this.j;
                    string3 = jn.f.a(n11);
                    Object[] objectArray = new Object[n8];
                    objectArray[0] = string3;
                    string2 = ((Context)object2).getString(n10, objectArray);
                }
                ((TextView)object).setText(string2);
            } else {
                object2 = this.d;
                if (object2 != null && (n9 = ((Subject)object2).isEduType()) == n8) {
                    object2 = ((jx.d)object).f;
                    Intrinsics.g(object2, string3);
                    jg.c.k((View)object2);
                    object = ((jx.d)object).f;
                    object2 = this.getContext();
                    if (object2 != null) {
                        n10 = R$string.download_video_detail_unit_index;
                        int n12 = this.j;
                        string3 = jn.f.a(n12);
                        Object[] objectArray = new Object[n8];
                        objectArray[0] = string3;
                        string2 = ((Context)object2).getString(n10, objectArray);
                    }
                    ((TextView)object).setText(string2);
                } else {
                    object = ((jx.d)object).f;
                    Intrinsics.g(object, string3);
                    jg.c.g((View)object);
                }
            }
        }
    }

    public void lazyLoadData() {
    }

    public void onCreate(Bundle object) {
        int n8;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        String string2 = null;
        if (object != null) {
            String string3 = "data_key_resource_detectors";
            object = ((Bundle)object).getSerializable(string3);
        } else {
            n8 = 0;
            object = null;
        }
        boolean bl = object instanceof Subject;
        if (bl) {
            object = (Subject)object;
        } else {
            n8 = 0;
            object = null;
        }
        this.d = object;
        object = this.getArguments();
        if (object != null) {
            string2 = ((BaseBundle)object).getString("module_name");
        }
        this.f = string2;
        object = this.getArguments();
        if (object != null) {
            string2 = "season";
            n8 = ((BaseBundle)object).getInt(string2);
        } else {
            n8 = 1;
        }
        this.j = n8;
    }

    public jx.d t0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = jx.d.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

