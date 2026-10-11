/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.moviedetail.fragment.VideoDetailSeasonsSelectFragment;
import com.transsion.moviedetail.fragment.VideoDetailSeasonsSelectFragment$a;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import com.transsion.videodetail.R$id;
import com.transsion.videodetail.R$layout;
import com.transsion.videodetail.VideoDetailAllEpisodesFragment$a;
import com.transsion.videodetail.VideoDetailAllEpisodesFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.videodetail.VideoDetailAllEpisodesFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.videodetail.VideoDetailViewModel;
import com.transsion.videodetail.adapter.b;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import com.transsion.videodetail.m0;
import com.transsion.videodetail.n0;
import com.transsion.videodetail.o0;
import com.transsion.videodetail.p0;
import com.transsion.videodetail.q0;
import com.transsion.videodetail.r0;
import com.transsion.videodetail.s0;
import com.transsion.videodetail.util.d;
import com.transsnet.downloader.R$string;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import jg.c;
import jn.f;
import kotlin.Lazy;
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

public final class VideoDetailAllEpisodesFragment
extends BaseBottomDialogFragment {
    private Subject b;
    private int c = 1;
    private ResourcesSeasonList d;
    private b e;
    private final Lazy f;
    private final Lazy g;
    private long h;
    private Integer i;
    private Function1 j;

    public VideoDetailAllEpisodesFragment() {
        Object object = Reflection.b(VideoDetailViewModel.class);
        Lambda lambda = new VideoDetailAllEpisodesFragment$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda2 = new VideoDetailAllEpisodesFragment$special$$inlined$activityViewModels$default$2(this);
        this.f = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        object = Reflection.b(MovieDetailViewModel.class);
        super(this);
        super(this);
        this.g = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
    }

    private static final void A0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment, View view) {
        videoDetailAllEpisodesFragment.l0(true);
    }

    private static final void B0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment, b object, BaseQuickAdapter object2, View view, int n8) {
        block5: {
            long l8;
            long l9;
            block4: {
                String string2 = "<unused var>";
                Intrinsics.h(object2, string2);
                Intrinsics.h(view, string2);
                l9 = videoDetailAllEpisodesFragment.h;
                long l10 = 0L;
                l8 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
                if (l8 == false) break block4;
                l9 = System.currentTimeMillis();
                l10 = videoDetailAllEpisodesFragment.h;
                long l11 = (l9 -= l10) - (l10 = 1000L);
                l8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                if (l8 <= 0) break block5;
            }
            videoDetailAllEpisodesFragment.h = l9 = System.currentTimeMillis();
            object = (VideoDetailMediaSource)((BaseQuickAdapter)object).f0(n8);
            object2 = videoDetailAllEpisodesFragment.j;
            if (object2 != null) {
                object2.invoke(object);
            }
            int n9 = 1;
            l8 = 0;
            object2 = null;
            view = null;
            BaseBottomDialogFragment.m0(videoDetailAllEpisodesFragment, false, n9, null);
        }
    }

    private static final void C0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment, View object) {
        object = videoDetailAllEpisodesFragment.i;
        int n8 = 0;
        Object object2 = null;
        if (object == null) {
            object = videoDetailAllEpisodesFragment.b;
            object = object != null ? ((Subject)object).getSeNum() : null;
        }
        if (object != null) {
            object = VideoDetailSeasonsSelectFragment.h;
            ResourcesSeasonList resourcesSeasonList = videoDetailAllEpisodesFragment.d;
            Subject subject = videoDetailAllEpisodesFragment.b;
            if (subject != null) {
                object2 = subject.getSubjectType();
            }
            object = ((VideoDetailSeasonsSelectFragment$a)object).a(resourcesSeasonList, (Integer)object2);
            n8 = videoDetailAllEpisodesFragment.c;
            ((VideoDetailSeasonsSelectFragment)object).x0(n8);
            n8 = R$id.fl_season_container;
            ((BaseBottomDialogFragment)object).n0(videoDetailAllEpisodesFragment, n8);
            object2 = new s0(videoDetailAllEpisodesFragment);
            ((VideoDetailSeasonsSelectFragment)object).w0((Function1)object2);
        }
    }

    private static final Unit D0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment, int n8) {
        videoDetailAllEpisodesFragment.c = n8;
        videoDetailAllEpisodesFragment.G0(n8);
        videoDetailAllEpisodesFragment.K0();
        return Unit.a;
    }

    private static final Unit E0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment, ResourcesSeasonList object) {
        int n8;
        int n9 = 1;
        if (object != null && (object = ((ResourcesSeasonList)object).getSeasons()) != null) {
            n8 = object.size();
            object = n8;
        } else {
            object = n9;
        }
        videoDetailAllEpisodesFragment.i = object;
        n8 = (Integer)object;
        if (n8 == n9) {
            object = (jx.b)videoDetailAllEpisodesFragment.getMViewBinding();
            if (object != null && (object = ((jx.b)object).h) != null) {
                jg.c.h((View)object);
            }
            if ((object = (jx.b)videoDetailAllEpisodesFragment.getMViewBinding()) != null && (object = ((jx.b)object).g) != null) {
                jg.c.k((View)object);
            }
        } else {
            object = (jx.b)videoDetailAllEpisodesFragment.getMViewBinding();
            if (object != null && (object = ((jx.b)object).h) != null) {
                jg.c.k((View)object);
            }
            if ((object = (jx.b)videoDetailAllEpisodesFragment.getMViewBinding()) != null && (object = ((jx.b)object).g) != null) {
                jg.c.h((View)object);
            }
        }
        videoDetailAllEpisodesFragment.K0();
        return Unit.a;
    }

    private static final Unit F0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment, VideoDetailMediaSource videoDetailMediaSource) {
        videoDetailAllEpisodesFragment.J0(videoDetailMediaSource);
        return Unit.a;
    }

    private final void G0(int n8) {
        this.c = n8;
        Object object = this.v0().K();
        Object object2 = n8;
        ((b0)object).q(object2);
        object = this.e;
        if (object != null) {
            object2 = com.transsion.videodetail.util.d.a;
            VideoDetailViewModel videoDetailViewModel = this.w0();
            Collection collection = ((d)object2).a(videoDetailViewModel, n8);
            ((BaseQuickAdapter)object).n1(collection);
        }
    }

    /*
     * Unable to fully structure code
     */
    private final void J0(VideoDetailMediaSource var1_1) {
        block17: {
            block16: {
                var2_2 = this.e;
                if (var2_2 != null) {
                    var2_2.F1(var1_1);
                }
                var3_3 = a.a;
                var2_2 = null;
                if (var1_1 != null) {
                    var4_4 = var1_1.getSe();
                    var5_5 = var4_4;
                } else {
                    var4_4 = 0;
                    var5_5 = null;
                }
                if (var1_1 != null) {
                    var6_6 = var1_1.getEp();
                    var7_7 = var6_6;
                } else {
                    var6_6 = 0;
                    var7_7 = null;
                }
                var8_8 = new StringBuilder();
                var9_9 = "setPlayingItem,--------, se:";
                var8_8.append((String)var9_9);
                var8_8.append(var5_5);
                var8_8.append(", ep:");
                var8_8.append(var7_7);
                var7_7 = var8_8.toString();
                var10_10 = 4;
                var11_11 = 0;
                var12_12 = null;
                var13_13 = 0;
                var8_8 = null;
                a$a.f((a$a)var3_3, "VideoDetailEpisode", (String)var7_7, false, var10_10, null);
                var3_3 = (ResourcesSeasonList)this.w0().z().f();
                var4_4 = 0;
                var5_5 = null;
                if (var3_3 != null && (var3_3 = var3_3.getSeasons()) != null) {
                    var3_3 = var3_3.iterator();
                    var6_6 = 0;
                    var7_7 = null;
                    while ((var13_13 = var3_3.hasNext()) != 0) {
                        var8_8 = (ResourcesSeason)var3_3.next();
                        if (var1_1 == null || (var13_13 = var8_8.getSe()) != (var10_10 = var1_1.getSe())) {
                            ++var6_6;
                            continue;
                        }
                        break block16;
                    }
                    var6_6 = -1;
                } else {
                    var6_6 = 0;
                    var7_7 = null;
                }
            }
            var14_14 = 1;
            if (var6_6 > 0) {
                var6_6 = var1_1 != null ? var1_1.getSe() : var14_14;
                this.c = var6_6;
            }
            if ((var7_7 = (Map)this.w0().t().f()) == null) break block17;
            var7_7 = var7_7.entrySet().iterator();
            var13_13 = 0;
            var8_8 = null;
            while ((var10_10 = (int)var7_7.hasNext()) != 0) {
                block18: {
                    var9_9 = var7_7.next();
                    var12_12 = (Collection)var9_9.getValue();
                    var11_11 = var12_12.isEmpty();
                    if (var11_11 != 0) break block18;
                    var12_12 = (VideoDetailMediaSource)CollectionsKt.i0((List)var9_9.getValue());
                    var15_15 = (VideoDetailMediaSource)CollectionsKt.u0((List)var9_9.getValue());
                    var11_11 = var12_12.getEp();
                    var17_17 = var15_15.getEp();
                    var16_16 = new IntRange(var11_11, var17_17);
                    if (var1_1 != null) {
                        var11_11 = var1_1.getEp();
                        var12_12 = var11_11;
                    } else {
                        var11_11 = 0;
                        var12_12 = null;
                    }
                    if (var12_12 == null) ** GOTO lbl-1000
                    var11_11 = var12_12.intValue();
                    if ((var11_11 = (int)var16_16.o(var11_11)) != 0) {
                        var11_11 = var14_14;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var11_11 = 0;
                        var12_12 = null;
                    }
                    if (var11_11 != 0) {
                        var15_15 = a.a;
                        var9_9 = var9_9.getKey();
                        var12_12 = new StringBuilder();
                        var12_12.append("setPlayingItem,index:");
                        var12_12.append(var13_13);
                        var12_12.append(", EpTabTitle:");
                        var12_12.append(var9_9);
                        var18_18 = var12_12.toString();
                        var19_19 = 4;
                        var16_16 = "VideoDetailEpisode";
                        a$a.f((a$a)var15_15, (String)var16_16, var18_18, false, var19_19, null);
                    }
                }
                ++var13_13;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void K0() {
        Object[] objectArray;
        int n8;
        Object object;
        Object object2 = null;
        int n9 = 1;
        Object object3 = this.b;
        int n10 = 0;
        String string2 = null;
        if (object3 != null) {
            object3 = ((Subject)object3).getSubjectType();
            object = SubjectType.EDUCATION;
            int n11 = ((SubjectType)((Object)object)).getValue();
            if (object3 != null && (n8 = ((Integer)object3).intValue()) == n11) {
                Object[] objectArray2;
                object3 = (jx.b)this.getMViewBinding();
                if (object3 != null && (object3 = ((jx.b)object3).h) != null) {
                    object = this.getContext();
                    if (object != null) {
                        n10 = R$string.download_video_detail_unit_index;
                        int n12 = this.c;
                        String string3 = jn.f.a(n12);
                        objectArray2 = new Object[n9];
                        objectArray2[0] = string3;
                        string2 = ((Context)object).getString(n10, objectArray2);
                    }
                    ((TextView)object3).setText(string2);
                }
                if ((object2 = (jx.b)this.getMViewBinding()) == null) return;
                object2 = ((jx.b)object2).g;
                if (object2 == null) return;
                objectArray2 = Utils.a();
                n8 = R$string.download_series_all_lessons;
                objectArray2 = objectArray2.getString(n8);
                ((TextView)object2).setText((CharSequence)objectArray2);
                return;
            }
        }
        if ((object3 = (jx.b)this.getMViewBinding()) != null && (object3 = ((jx.b)object3).h) != null) {
            object = this.getContext();
            if (object != null) {
                n10 = R$string.download_video_detail_season_index;
                int n13 = this.c;
                String string4 = jn.f.a(n13);
                objectArray = new Object[n9];
                objectArray[0] = string4;
                string2 = ((Context)object).getString(n10, objectArray);
            }
            ((TextView)object3).setText(string2);
        }
        if ((object2 = (jx.b)this.getMViewBinding()) == null) return;
        object2 = ((jx.b)object2).g;
        if (object2 == null) return;
        objectArray = Utils.a();
        n8 = R$string.download_series_all_episodes;
        objectArray = objectArray.getString(n8);
        ((TextView)object2).setText((CharSequence)objectArray);
    }

    public static /* synthetic */ Unit o0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment, Integer n8) {
        return VideoDetailAllEpisodesFragment.z0(videoDetailAllEpisodesFragment, n8);
    }

    public static /* synthetic */ Unit p0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment, int n8) {
        return VideoDetailAllEpisodesFragment.D0(videoDetailAllEpisodesFragment, n8);
    }

    public static /* synthetic */ void q0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment, View view) {
        VideoDetailAllEpisodesFragment.C0(videoDetailAllEpisodesFragment, view);
    }

    public static /* synthetic */ void r0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment, View view) {
        VideoDetailAllEpisodesFragment.A0(videoDetailAllEpisodesFragment, view);
    }

    public static /* synthetic */ Unit s0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment, VideoDetailMediaSource videoDetailMediaSource) {
        return VideoDetailAllEpisodesFragment.F0(videoDetailAllEpisodesFragment, videoDetailMediaSource);
    }

    public static /* synthetic */ Unit t0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment, ResourcesSeasonList resourcesSeasonList) {
        return VideoDetailAllEpisodesFragment.E0(videoDetailAllEpisodesFragment, resourcesSeasonList);
    }

    public static /* synthetic */ void u0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment, b b9, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        VideoDetailAllEpisodesFragment.B0(videoDetailAllEpisodesFragment, b9, baseQuickAdapter, view, n8);
    }

    private final MovieDetailViewModel v0() {
        return (MovieDetailViewModel)this.g.getValue();
    }

    private final VideoDetailViewModel w0() {
        return (VideoDetailViewModel)this.f.getValue();
    }

    private final void y0() {
        Object object = a.a;
        int n8 = 4;
        Object object2 = "VideoDetailEpisode";
        Object object3 = "initFirstData,--------";
        int n9 = 0;
        a$a.f((a$a)object, (String)object2, (String)object3, false, n8, null);
        object = (jx.b)this.getMViewBinding();
        if (object != null && (object = ((jx.b)object).e) != null) {
            jg.c.g((View)object);
        }
        if ((object = this.e) != null) {
            object2 = com.transsion.videodetail.util.d.a;
            object3 = this.w0();
            n9 = this.c;
            object2 = ((d)object2).a((VideoDetailViewModel)object3, n9);
            ((BaseQuickAdapter)object).n1((Collection)object2);
        }
    }

    private static final Unit z0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment, Integer n8) {
        videoDetailAllEpisodesFragment.K0();
        return Unit.a;
    }

    public final void H0(Subject subject, int n8, ResourcesSeasonList resourcesSeasonList) {
        Intrinsics.h(subject, "mSubject");
        this.b = subject;
        this.c = n8;
        this.d = resourcesSeasonList;
    }

    public final void I0(Function1 function1) {
        this.j = function1;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        Object object;
        Object object2 = null;
        Object object3 = (jx.b)this.getMViewBinding();
        if (object3 != null) {
            float f9;
            int n8;
            int n9;
            Object object4;
            int n10;
            int n11;
            object = ((jx.b)object3).d;
            Object object5 = new m0(this);
            ((View)object).setOnClickListener((View.OnClickListener)object5);
            object = ((jx.b)object3).h;
            object5 = this.getContext();
            if (object5 != null) {
                n11 = R$string.download_video_detail_season_index;
                n10 = this.c;
                object4 = jn.f.a(n10);
                n9 = 1;
                Object[] objectArray = new Object[n9];
                objectArray[0] = object4;
                object5 = ((Context)object5).getString(n11, objectArray);
            } else {
                n8 = 0;
                f9 = 0.0f;
                object5 = null;
            }
            ((TextView)object).setText((CharSequence)object5);
            object = ((jx.b)object3).f;
            f9 = 4.0f;
            n8 = a0.a(f9);
            object4 = ((View)object).getContext();
            n9 = 6;
            Object object6 = new NpaGridLayoutManager((Context)object4, n9);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object6);
            n10 = n8 * 2;
            object6 = new ig.b(n8, n8, n10, n10);
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object6);
            object5 = SubjectType.TV;
            n8 = ((SubjectType)((Object)object5)).getValue();
            n11 = R$layout.item_video_detail_episode;
            object = new b(n8, false, n11);
            object2 = new n0(this, (b)object);
            ((BaseQuickAdapter)object).w1((p6.d)object2);
            this.e = object;
            ((jx.b)object3).f.setAdapter((RecyclerView$Adapter)object);
            this.y0();
            object2 = ((jx.b)object3).h;
            object3 = new o0(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
        }
        object2 = this.w0().z();
        object3 = new p0(this);
        object = new VideoDetailAllEpisodesFragment$a((Function1)object3);
        ((LiveData)object2).j(this, (c0)object);
        object2 = this.w0().x();
        object3 = new q0(this);
        object = new VideoDetailAllEpisodesFragment$a((Function1)object3);
        ((LiveData)object2).j(this, (c0)object);
        object2 = this.v0().K();
        object3 = new r0(this);
        object = new VideoDetailAllEpisodesFragment$a((Function1)object3);
        ((LiveData)object2).j(this, (c0)object);
    }

    public void initViewModel() {
    }

    public void retryLoadData() {
    }

    public jx.b x0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = jx.b.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

