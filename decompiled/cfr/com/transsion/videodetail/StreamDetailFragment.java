/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.MemberGuideBannerView;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.activity.BaseMusicFloatActivity;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.bean.GameInfoType;
import com.transsion.commercializationapi.IGameResApi;
import com.transsion.fissionapi.IFissionProvider;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.activity.MovieDetailActivity;
import com.transsion.moviedetail.activity.MovieDetailActivity$a;
import com.transsion.moviedetail.fragment.ResourceDetectorEmptyFragment;
import com.transsion.moviedetail.fragment.ResourceDetectorFamilyModeFragment;
import com.transsion.moviedetail.fragment.RestrictTipsDialog;
import com.transsion.moviedetail.fragment.RestrictTipsDialog$a;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubjectGameInfo;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.player.enum.PlayMimeType;
import com.transsion.player.longvideo.constants.LongVodPageType;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.h0;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.publish.api.IPublishApi;
import com.transsion.rewardscenterapi.IRewardsCenterApi;
import com.transsion.rewardscenterapi.Lottery;
import com.transsion.rewardscenterapi.RewardsCenterData;
import com.transsion.usercenter.setting.labelsfeedback.model.FbTvData;
import com.transsion.videodetail.R$id;
import com.transsion.videodetail.R$layout;
import com.transsion.videodetail.StreamDetailFragment$a;
import com.transsion.videodetail.StreamDetailFragment$b;
import com.transsion.videodetail.StreamDetailFragment$c;
import com.transsion.videodetail.StreamDetailFragment$d;
import com.transsion.videodetail.StreamDetailFragment$e;
import com.transsion.videodetail.StreamDetailFragment$f;
import com.transsion.videodetail.StreamDetailFragment$g;
import com.transsion.videodetail.StreamDetailFragment$h;
import com.transsion.videodetail.StreamDetailFragment$initViewModel$1$1$1;
import com.transsion.videodetail.StreamDetailFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.videodetail.StreamDetailFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.videodetail.VideoDetailViewModel;
import com.transsion.videodetail.VideoEpisodeFragment;
import com.transsion.videodetail.a0;
import com.transsion.videodetail.b0;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import com.transsion.videodetail.bean.VideoDetailStream;
import com.transsion.videodetail.bean.VideoDetailStreamList;
import com.transsion.videodetail.c;
import com.transsion.videodetail.c0;
import com.transsion.videodetail.d;
import com.transsion.videodetail.e;
import com.transsion.videodetail.f;
import com.transsion.videodetail.g;
import com.transsion.videodetail.h;
import com.transsion.videodetail.j;
import com.transsion.videodetail.k;
import com.transsion.videodetail.l;
import com.transsion.videodetail.m;
import com.transsion.videodetail.n;
import com.transsion.videodetail.o;
import com.transsion.videodetail.p;
import com.transsion.videodetail.q;
import com.transsion.videodetail.r;
import com.transsion.videodetail.s;
import com.transsion.videodetail.t;
import com.transsion.videodetail.u;
import com.transsion.videodetail.util.StreamFloatManager;
import com.transsion.videodetail.v;
import com.transsion.videodetail.w;
import com.transsion.videodetail.x;
import com.transsion.videodetail.y;
import com.transsion.videodetail.z;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.videofloat.bean.FloatPlayType;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper;
import com.transsion.wrapperad.view.cardpage.NativeCardPageView;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.viewmodel.k0;
import com.transsnet.downloader.widget.DownloadView;
import ej.f$a;
import ej.f$b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import ox.e$a;
import px.a;

public final class StreamDetailFragment
extends PageStatusFragment
implements yn.a {
    public static final StreamDetailFragment$a T;
    private Function0 A;
    private boolean B;
    private NativeCardPageAdHelper C;
    private long D;
    private long E;
    private long F;
    private long G;
    private long H;
    private long I;
    private long J;
    private long K;
    private final StreamDetailFragment$d L;
    private VideoDetailStreamList M;
    private final androidx.lifecycle.c0 N;
    private VideoDetailPlayBean O;
    private jx.j P;
    private boolean Q;
    private String R;
    private String S;
    private fo.a a;
    private tn.e b;
    private Subject c;
    private final Lazy d;
    private final Lazy e;
    private final Lazy f;
    private final Lazy g;
    private String h;
    private String i;
    private boolean j;
    private String k;
    private boolean l;
    private boolean m;
    private String n;
    private int o;
    private int p;
    private int q;
    private int r;
    private String s;
    private boolean t;
    private View u;
    private boolean v;
    private IFissionProvider w;
    private final Lazy x;
    private long y;
    private LongVodUiType z;

    static {
        StreamDetailFragment$a streamDetailFragment$a;
        T = streamDetailFragment$a = new StreamDetailFragment$a(null);
    }

    public StreamDetailFragment() {
        int n8;
        Object object = Reflection.b(MovieDetailViewModel.class);
        Object object2 = new StreamDetailFragment$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda = new StreamDetailFragment$special$$inlined$activityViewModels$default$2(this);
        this.d = object = FragmentViewModelLazyKt.a(this, (KClass)object, (Function0)object2, lambda);
        object = Reflection.b(VideoDetailViewModel.class);
        super(this);
        super(this);
        this.e = object = FragmentViewModelLazyKt.a(this, (KClass)object, (Function0)object2, lambda);
        object = Reflection.b(k0.class);
        super(this);
        super(this);
        this.f = object = FragmentViewModelLazyKt.a(this, (KClass)object, (Function0)object2, lambda);
        object = new h();
        this.g = object = LazyKt.b((Function0)object);
        this.p = n8 = 1;
        object2 = new Object[]{};
        this.w = object2 = (IFissionProvider)TheRouter.d(IFissionProvider.class, object2);
        super();
        this.x = object2 = LazyKt.b((Function0)object2);
        this.z = object2 = LongVodUiType.MIDDLE;
        this.B = n8;
        this.L = object = new StreamDetailFragment$d(this);
        this.N = object = new j(this);
        this.R = object = "";
        this.S = object;
    }

    public static /* synthetic */ Unit A0(StreamDetailFragment streamDetailFragment, VideoDetailPlayBean videoDetailPlayBean) {
        return StreamDetailFragment.H1(streamDetailFragment, videoDetailPlayBean);
    }

    private static final void A1(StreamDetailFragment e9, View object) {
        object = ((StreamDetailFragment)e9).a;
        if (object != null) {
            if (object != null) {
                object.onBackPressed();
            }
        } else if ((e9 = ((Fragment)e9).getActivity()) != null) {
            ((Activity)((Object)e9)).finish();
        }
    }

    public static /* synthetic */ Unit B0(StreamDetailFragment streamDetailFragment, List list2) {
        return StreamDetailFragment.M1(streamDetailFragment, list2);
    }

    private final void B1() {
        Object object = this.h;
        if (object != null) {
            object = (ResourcesSeasonList)this.o1().z().f();
            if (object == null) {
                return;
            }
            boolean bl = ((ResourcesSeasonList)object).isNoSource();
            if (bl) {
                a$a a$a = lg.a.a;
                int n8 = 4;
                String string2 = "videoDetail";
                String string3 = "checkPlayInfo \u6ca1\u6709\u8d44\u6e90";
                boolean bl2 = false;
                a$a.f(a$a, string2, string3, false, n8, null);
            } else {
                bl = ((ResourcesSeasonList)object).isSeries();
                if (bl) {
                    a$a a$a = lg.a.a;
                    int n9 = 4;
                    String string4 = "videoDetail";
                    String string5 = "checkPlayInfo \u662f\u5267\u96c6\uff0c\u83b7\u53d6\u8bb0\u5f55\u51b3\u5b9a\u54ea\u96c6";
                    boolean bl3 = false;
                    a$a.f(a$a, string4, string5, false, n9, null);
                    object = (List)this.o1().s().f();
                    if (object == null) {
                        return;
                    }
                    Object object2 = (VideoDetailPlayBean)this.o1().u().f();
                    this.O = object2;
                    object = this.m1((VideoDetailPlayBean)object2, (List)object);
                    object2 = this.o1();
                    ((VideoDetailViewModel)object2).C((VideoDetailMediaSource)object);
                } else {
                    boolean bl4 = ((ResourcesSeasonList)object).isMovie();
                    if (bl4) {
                        Object object3 = lg.a.a;
                        int n10 = 4;
                        boolean bl5 = false;
                        String string6 = "videoDetail";
                        String string7 = "checkPlayInfo \u662f\u7535\u5f71";
                        Object var6_14 = null;
                        a$a.f((a$a)object3, string6, string7, false, n10, null);
                        object = (List)this.o1().s().f();
                        if (object == null) {
                            return;
                        }
                        this.O = object3 = (VideoDetailPlayBean)this.o1().u().f();
                        object3 = this.o1();
                        object = (VideoDetailMediaSource)CollectionsKt.k0((List)object);
                        ((VideoDetailViewModel)object3).C((VideoDetailMediaSource)object);
                    }
                }
            }
        }
    }

    public static /* synthetic */ void C0(StreamDetailFragment streamDetailFragment) {
        StreamDetailFragment.F1(streamDetailFragment);
    }

    private final void C1(Subject object) {
        int n8;
        Object object2 = ((Subject)object).getRestrictLevel();
        if (object2 != null && (n8 = object2.length()) != 0) {
            int n9;
            String string2;
            object2 = com.transsion.baselib.report.launch.b.a.b();
            n8 = ((MMKV)object2).getBoolean(string2 = "restrict_tips_dialog_again", (n9 = 1) != 0) ? 1 : 0;
            if (n8 == 0) {
                return;
            }
            object2 = this.a;
            if (object2 != null) {
                object2.onHandlePause();
            }
            object2 = sm.f.c.a();
            int n10 = 0;
            string2 = null;
            n9 = 2;
            String string3 = "sa_restrict_tips";
            String string4 = null;
            if ((object2 = sm.f.d((sm.f)object2, string3, false, n9, null)) != null) {
                string4 = ((ConfigBean)object2).getValue();
            }
            if (string4 == null || (n8 = string4.length()) == 0) {
                object2 = Utils.a();
                n10 = R$string.movie_detail_restrict_tips;
                string4 = ((Context)object2).getString(n10);
            }
            object2 = RestrictTipsDialog.i;
            string2 = "stream_detail";
            object = ((Subject)object).getSubjectId();
            object = ((RestrictTipsDialog$a)object2).a(string4, string2, (String)object);
            ((BaseDialog)object).l0(this, "RestrictTipsDialog");
            object2 = new u((RestrictTipsDialog)object, this);
            ((RestrictTipsDialog)object).y0((Function1)object2);
        }
    }

    public static /* synthetic */ void D0(StreamDetailFragment streamDetailFragment, View view) {
        StreamDetailFragment.i1(streamDetailFragment, view);
    }

    private static final Unit D1(RestrictTipsDialog object, StreamDetailFragment streamDetailFragment, boolean bl) {
        if (!bl) {
            if ((object = ((Fragment)object).getActivity()) != null) {
                ((Activity)object).finish();
            }
        } else {
            object = streamDetailFragment.a;
            if (object != null) {
                object.onHandlePlay();
            }
        }
        return Unit.a;
    }

    public static /* synthetic */ void E0(StreamDetailFragment streamDetailFragment, Subject subject, View view) {
        StreamDetailFragment.b2(streamDetailFragment, subject, view);
    }

    private final void E1() {
        Object object = (jx.i)this.getMViewBinding();
        if (object != null && (object = ((jx.i)object).b()) != null) {
            c0 c02 = new c0(this);
            ((View)object).post(c02);
        }
    }

    public static /* synthetic */ IPublishApi F0() {
        return StreamDetailFragment.X1();
    }

    private static final void F1(StreamDetailFragment object) {
        String string2;
        Object object2;
        FragmentActivity fragmentActivity = ((Fragment)object).getActivity();
        if (fragmentActivity != null && (object2 = ((StreamDetailFragment)object).c) != null && (string2 = ((Subject)object2).getSubjectId()) != null) {
            object2 = ox.b.a.c();
            Object object3 = ((StreamDetailFragment)object).c;
            Object object4 = object3 != null && (object3 = ((Subject)object3).getOps()) != null ? object3 : (object = ((StreamDetailFragment)object).i);
            object3 = null;
            String string3 = "stream_detail";
            object2.e(fragmentActivity, string2, null, string3, (String)object4);
        }
    }

    public static /* synthetic */ Unit G0(StreamDetailFragment streamDetailFragment, ResourcesSeasonList resourcesSeasonList) {
        return StreamDetailFragment.L1(streamDetailFragment, resourcesSeasonList);
    }

    private static final Unit G1(StreamDetailFragment streamDetailFragment, VideoDetailMediaSource videoDetailMediaSource) {
        a$a.v(lg.a.a, "VideoDetailEpisode", "--------PlayingEpisodeMediaLiveDat:observe", false, 4, null);
        streamDetailFragment.g1(videoDetailMediaSource);
        return Unit.a;
    }

    public static /* synthetic */ IMemberApi H0() {
        return StreamDetailFragment.Q1();
    }

    private static final Unit H1(StreamDetailFragment object, VideoDetailPlayBean videoDetailPlayBean) {
        int n8;
        Object object2 = ((StreamDetailFragment)object).i;
        String string2 = null;
        if (object2 == null || (n8 = object2.length()) == 0) {
            if (videoDetailPlayBean != null) {
                object2 = videoDetailPlayBean.getOps();
            } else {
                n8 = 0;
                object2 = null;
            }
            ((StreamDetailFragment)object).i = object2;
        }
        if ((object2 = ((StreamDetailFragment)object).c) != null) {
            object2 = ((Subject)object2).getOps();
        } else {
            n8 = 0;
            object2 = null;
        }
        if ((object2 == null || (n8 = object2.length()) == 0) && (object = ((StreamDetailFragment)object).c) != null) {
            if (videoDetailPlayBean != null) {
                string2 = videoDetailPlayBean.getOps();
            }
            ((Subject)object).setOps(string2);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit I0(RestrictTipsDialog restrictTipsDialog, StreamDetailFragment streamDetailFragment, boolean bl) {
        return StreamDetailFragment.D1(restrictTipsDialog, streamDetailFragment, bl);
    }

    private static final Unit I1(StreamDetailFragment streamDetailFragment, DubsInfo object) {
        fo.a a9 = streamDetailFragment.a;
        long l8 = a9 != null ? a9.currentPosition() : 0L;
        streamDetailFragment.y = l8;
        streamDetailFragment.h = object = ((DubsInfo)object).getSubjectId();
        streamDetailFragment.c = null;
        streamDetailFragment.M = null;
        streamDetailFragment.o1().D();
        object = streamDetailFragment.l1();
        int n8 = streamDetailFragment.o;
        String string2 = streamDetailFragment.h;
        if (string2 == null) {
            string2 = "";
        }
        Integer n9 = streamDetailFragment.p;
        ((MovieDetailViewModel)object).S(n8, string2, n9);
        streamDetailFragment.O1(true);
        return Unit.a;
    }

    public static /* synthetic */ Unit J0(StreamDetailFragment streamDetailFragment, int n8) {
        return StreamDetailFragment.v1(streamDetailFragment, n8);
    }

    private static final Unit J1(StreamDetailFragment streamDetailFragment, Pair object) {
        Subject subject = (Subject)((Pair)object).getSecond();
        Object object2 = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("get movie detail data==");
        charSequence.append(object);
        charSequence = charSequence.toString();
        String string2 = "videoDetail";
        boolean bl = true;
        ((a$a)object2).c(string2, (String)charSequence, bl);
        object2 = null;
        if (subject == null) {
            object = ((Pair)object).getFirst();
            boolean bl2 = Intrinsics.c(object, "404");
            subject = null;
            if (bl2) {
                object = com.tn.lib.widget.toast.core.h.a;
                int n8 = R$string.movie_lost_content;
                ((com.tn.lib.widget.toast.core.h)object).k(n8);
                LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(streamDetailFragment);
                StreamDetailFragment$initViewModel$1$1$1 streamDetailFragment$initViewModel$1$1$1 = new StreamDetailFragment$initViewModel$1$1$1(streamDetailFragment, null);
                int n9 = 3;
                boolean bl3 = false;
                Object var13_18 = null;
                Object var14_20 = null;
                kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, streamDetailFragment$initViewModel$1$1$1, n9, null);
            }
            if (!(bl2 = ((nh.m)(object = nh.m.a)).e())) {
                PageStatusFragment.showNoNetworkView$default(streamDetailFragment, false, bl ? 1 : 0, null);
            } else {
                PageStatusFragment.showEmptyView$default(streamDetailFragment, false, bl ? 1 : 0, null);
            }
        } else {
            long l8;
            boolean bl4 = subject.isRefreshViewOnly();
            if (bl4) {
                streamDetailFragment.w2(subject);
                return Unit.a;
            }
            streamDetailFragment.F = l8 = SystemClock.elapsedRealtime();
            MovieDetailViewModel movieDetailViewModel = streamDetailFragment.l1();
            String string3 = subject.getSubjectId();
            Integer n10 = subject.getSubjectType();
            object = streamDetailFragment.getContext();
            boolean bl5 = object != null && (bl4 = com.transsion.baseui.util.b.a((Context)object)) == bl ? bl : false;
            int n11 = 4;
            Object var10_13 = null;
            MovieDetailViewModel.u(movieDetailViewModel, string3, n10, 0, bl5, n11, null);
            streamDetailFragment.showContentView();
            streamDetailFragment.j = bl;
            streamDetailFragment.w2(subject);
            streamDetailFragment.u2();
            streamDetailFragment.r1();
            streamDetailFragment.n2();
            object = streamDetailFragment.getLogViewConfig();
            if (object != null) {
                ((hj.b)object).k(bl);
            }
            if ((object = streamDetailFragment.getLogViewConfig()) != null) {
                object2 = streamDetailFragment.i;
                ((hj.b)object).n((String)object2);
            }
            if ((object = streamDetailFragment.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
                object2 = subject.getSubjectId();
                if (object2 == null) {
                    object2 = "";
                }
                charSequence = "subject_id";
                object.put(charSequence, object2);
            }
            if ((object = streamDetailFragment.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
                object2 = String.valueOf(subject.getHasResource());
                charSequence = "has_resource";
                object.put(charSequence, object2);
            }
            if ((object = streamDetailFragment.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
                object2 = "module_name";
                charSequence = streamDetailFragment.k;
                object.put(object2, charSequence);
            }
            streamDetailFragment.o2(subject);
            streamDetailFragment.f2(subject);
        }
        return Unit.a;
    }

    public static final /* synthetic */ void K0(StreamDetailFragment streamDetailFragment) {
        streamDetailFragment.b1();
    }

    private static final Unit K1(StreamDetailFragment object, Integer object2) {
        int n8;
        int n9;
        int n10 = ((StreamDetailFragment)object).p;
        if (object2 != null && n10 == (n9 = ((Integer)object2).intValue())) {
            return Unit.a;
        }
        Intrinsics.e(object2);
        ((StreamDetailFragment)object).p = n8 = ((Integer)object2).intValue();
        object2 = ((StreamDetailFragment)object).h;
        if (object2 != null) {
            MovieDetailViewModel movieDetailViewModel = ((StreamDetailFragment)object).l1();
            int n11 = ((StreamDetailFragment)object).p;
            object = n11;
            n9 = 1;
            movieDetailViewModel.D((String)object2, (Integer)object, n9 != 0);
        }
        return Unit.a;
    }

    public static final /* synthetic */ void L0(StreamDetailFragment streamDetailFragment) {
        streamDetailFragment.f1();
    }

    private static final Unit L1(StreamDetailFragment streamDetailFragment, ResourcesSeasonList resourcesSeasonList) {
        streamDetailFragment.u2();
        return Unit.a;
    }

    public static final /* synthetic */ void M0(StreamDetailFragment streamDetailFragment, VideoDetailMediaSource videoDetailMediaSource) {
        streamDetailFragment.g1(videoDetailMediaSource);
    }

    private static final Unit M1(StreamDetailFragment streamDetailFragment, List list2) {
        streamDetailFragment.B1();
        return Unit.a;
    }

    public static final /* synthetic */ Function0 N0(StreamDetailFragment streamDetailFragment) {
        return streamDetailFragment.A;
    }

    private final void N1(String object) {
        Object object2 = (jx.i)this.getMViewBinding();
        if (object2 != null && (object2 = ((jx.i)object2).p) != null) {
            Object object3;
            jg.c.g((View)object2);
            NativeCardPageAdHelper nativeCardPageAdHelper = this.C;
            if (nativeCardPageAdHelper != null && (nativeCardPageAdHelper = nativeCardPageAdHelper.G((String)(object3 = "StreamingMediaContentScene"))) != null) {
                object3 = com.transsion.ad.strategy.d.a;
                object = ((com.transsion.ad.strategy.d)object3).a((String)object);
                if ((object = nativeCardPageAdHelper.F((Map)object)) != null) {
                    ((NativeCardPageAdHelper)object).u((NativeCardPageView)object2);
                }
            }
        }
    }

    public static final /* synthetic */ tn.e O0(StreamDetailFragment streamDetailFragment) {
        return streamDetailFragment.b;
    }

    private final void O1(boolean bl) {
        String string2;
        Object object = MovieDetailActivity.t;
        Object object2 = "videoDetail start load data ....";
        ((MovieDetailActivity$a)object).a((String)object2);
        object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            object2 = this.h;
            if (object2 == null) {
                object2 = "";
            }
            string2 = "subject_id";
            object.put(string2, object2);
        }
        if ((object = this.getArguments()) != null) {
            object2 = "ops";
            object = ((BaseBundle)object).getString((String)object2);
        } else {
            boolean n8 = false;
            object = null;
        }
        this.i = object;
        object = nh.m.a;
        boolean bl2 = ((nh.m)object).e();
        if (bl2) {
            String string3;
            if (!bl) {
                this.showLoadingView();
            }
            if ((string3 = this.h) != null) {
                long l8;
                this.E = l8 = SystemClock.elapsedRealtime();
                object2 = this.l1();
                int n8 = this.p;
                Integer n9 = n8;
                int n10 = 4;
                string2 = string3;
                MovieDetailViewModel.E((MovieDetailViewModel)object2, string3, n9, false, n10, null);
                this.o1().r(string3);
                object = this.o1();
                ((VideoDetailViewModel)object).q(string3);
            }
        }
    }

    public static final /* synthetic */ View P0(StreamDetailFragment streamDetailFragment) {
        return streamDetailFragment.u;
    }

    static /* synthetic */ void P1(StreamDetailFragment streamDetailFragment, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        streamDetailFragment.O1(bl);
    }

    public static final /* synthetic */ fo.a Q0(StreamDetailFragment streamDetailFragment) {
        return streamDetailFragment.a;
    }

    private static final IMemberApi Q1() {
        Object[] objectArray = new Object[]{};
        return (IMemberApi)TheRouter.d(IMemberApi.class, objectArray);
    }

    public static final /* synthetic */ boolean R0(StreamDetailFragment streamDetailFragment) {
        return streamDetailFragment.Q;
    }

    private final void R1(boolean bl) {
        Object object = this.c;
        if (object != null && (object = ((Subject)object).getGenre()) != null) {
            boolean bl2;
            String string2;
            boolean bl3;
            Object object2 = Locale.ROOT;
            object = ((String)object).toLowerCase((Locale)object2);
            object2 = "toLowerCase(...)";
            Intrinsics.g(object, (String)object2);
            if (object != null && (bl3 = StringsKt.c0((CharSequence)object, string2 = "game", false, 2, null)) == (bl2 = true)) {
                if (bl) {
                    IMemberApi iMemberApi = this.j1();
                    if (iMemberApi != null) {
                        iMemberApi.i();
                    }
                } else {
                    IMemberApi iMemberApi = this.j1();
                    if (iMemberApi != null) {
                        iMemberApi.q();
                    }
                }
            }
        }
    }

    public static final /* synthetic */ VideoDetailViewModel S0(StreamDetailFragment streamDetailFragment) {
        return streamDetailFragment.o1();
    }

    private final void S1() {
        Object object = this.a;
        if (object != null) {
            object.onPageDestroy();
        }
        object = nh.m.a;
        StreamDetailFragment$d streamDetailFragment$d = this.L;
        ((nh.m)object).m(streamDetailFragment$d);
    }

    public static final /* synthetic */ void T0(StreamDetailFragment streamDetailFragment, LongVodUiType longVodUiType) {
        streamDetailFragment.T1(longVodUiType);
    }

    private final void T1(LongVodUiType longVodUiType) {
        Object object = this.u;
        if (object != null && longVodUiType == (object = LongVodUiType.MIDDLE)) {
            this.j2();
        }
    }

    public static final /* synthetic */ void U0(StreamDetailFragment streamDetailFragment, go.a a9) {
        streamDetailFragment.U1(a9);
    }

    private final void U1(go.a object) {
        int n8;
        int n9;
        Navigator navigator = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_PLAY");
        String string2 = this.h;
        navigator = navigator.K("subject_id", string2);
        Object object2 = this.c;
        if (object2 != null && (n9 = ((in.a)object2).getType()) == (n8 = 3) && object != null) {
            string2 = ((go.a)object).o();
            int n10 = ((go.a)object).l();
            int n11 = ((go.a)object).e();
            object2 = new FbTvData(string2, n10, n11);
            object = "TV_DATA";
            navigator.I((String)object, (Parcelable)object2);
        }
        object = this.requireContext();
        Navigator.x(navigator, (Context)object, null, 2, null);
    }

    public static final /* synthetic */ void V0(StreamDetailFragment streamDetailFragment, long l8) {
        streamDetailFragment.Z1(l8);
    }

    private static final void V1(StreamDetailFragment streamDetailFragment, VideoDetailStreamList object) {
        boolean bl;
        a$a a$a = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        String string2 = "playInfoObserver  playInfo==";
        charSequence.append(string2);
        charSequence.append(object);
        charSequence = charSequence.toString();
        boolean bl2 = true;
        String string3 = "videoDetail";
        a$a.c(string3, (String)charSequence, bl2);
        streamDetailFragment.r1();
        if (object == null && !(bl = ((nh.m)(object = nh.m.a)).e())) {
            streamDetailFragment.k2();
        } else {
            streamDetailFragment.f1();
        }
    }

    public static final /* synthetic */ void W0(StreamDetailFragment streamDetailFragment, LongVodUiType longVodUiType) {
        streamDetailFragment.z = longVodUiType;
    }

    /*
     * Unable to fully structure code
     */
    private final void W1(VideoDetailStreamList var1_1) {
        block18: {
            block19: {
                block17: {
                    block20: {
                        block21: {
                            var2_2 = this;
                            var3_3 = var1_1;
                            var4_4 = this.c;
                            var5_5 = 1;
                            if (var4_4 != null && (var6_6 = var4_4.isFamilyModeIntercept()) == var5_5) {
                                return;
                            }
                            var4_4 = lg.a.a;
                            var7_7 = var2_2.h;
                            var8_8 = var2_2.c;
                            var9_9 = new StringBuilder();
                            var9_9.append("playStream   videoDetailStreamList:");
                            var9_9.append(var3_3);
                            var10_10 = "  mSubjectId:";
                            var9_9.append(var10_10);
                            var9_9.append((String)var7_7);
                            var9_9.append("  mMovieDetailBean:");
                            var9_9.append(var8_8);
                            var7_7 = var9_9.toString();
                            var11_11 = "videoDetail";
                            var4_4.c(var11_11, (String)var7_7, (boolean)var5_5);
                            var12_12 = null;
                            var13_13 = var3_3 != null ? (var7_7 = var1_1.getStreams()) : null;
                            if (var3_3 == null) break block18;
                            var7_7 = var13_13;
                            var7_7 = (Collection)var13_13;
                            if (var7_7 == null || (var14_14 = var7_7.isEmpty()) != 0) break block18;
                            var7_7 = (VideoDetailMediaSource)this.o1().x().f();
                            if (var7_7 == null) {
                                return;
                            }
                            var15_15 = var7_7.getEp();
                            if (var15_15 != (var16_16 = var1_1.getEp()) || (var14_14 = var7_7.getSe()) != (var15_15 = var1_1.getSe())) break block19;
                            var17_17 = var2_2.y;
                            var19_18 = 0L;
                            var16_16 = var17_17 == var19_18 ? 0 : (var17_17 < var19_18 ? -1 : 1);
                            var10_10 = " ";
                            var21_19 = 0;
                            if (var16_16 > 0) {
                                var2_2.y = var19_18;
                                var7_7 = new StringBuilder();
                                var7_7.append("playStream\uff0c AudioTrack\uff0cseekTo:");
                                var7_7.append(var17_17);
                                var7_7.append(var10_10);
                                var9_9 = var7_7.toString();
                                var22_20 = 4;
                                var8_8 = "videoDetail";
                                var10_10 = null;
                                var7_7 = var4_4;
                                a$a.v((a$a)var4_4, (String)var8_8, (String)var9_9, false, var22_20, null);
lbl58:
                                // 2 sources

                                while (true) {
                                    var23_22 = var17_17;
                                    break block17;
                                    break;
                                }
                            }
                            var9_9 = var2_2.O;
                            if (var9_9 == null || var9_9 == null || (var22_21 = var1_1.getSe()) != (var16_16 = var9_9.getSe()) || (var9_9 = var2_2.O) == null || (var22_21 = var1_1.getEp()) != (var16_16 = var9_9.getEp())) break block20;
                            var16_16 = var2_2.q;
                            if (var16_16 > 0 && (var9_9 = var2_2.O) != null && (var16_16 = var9_9.getSe()) == (var22_21 = var2_2.q) || (var16_16 = var2_2.q) <= 0) break block21;
                            var9_9 = var2_2.O;
                            if (var9_9 != null) {
                                var16_16 = var9_9.getSe();
                            } else {
                                var16_16 = 0;
                                var9_9 = null;
                            }
                            if (var16_16 > 0) break block20;
                        }
                        this.o1().n();
                        var9_9 = var2_2.O;
                        if (var9_9 != null) {
                            var17_17 = var9_9.getProgress();
                            var7_7 = new StringBuilder();
                            var7_7.append("playStream\uff0c history\uff0cseekTo:");
                            var7_7.append(var17_17);
                            var7_7.append(var10_10);
                            var9_9 = var7_7.toString();
                            var22_21 = 4;
                            var8_8 = "videoDetail";
                            var10_10 = null;
                            var7_7 = var4_4;
                            a$a.v((a$a)var4_4, (String)var8_8, (String)var9_9, false, var22_21, null);
                            ** continue;
                        }
                    }
                    var23_22 = var19_18;
                }
                var7_7 = (VideoDetailStream)CollectionsKt.k0((List)var13_13);
                var25_23 = var2_2.k1((VideoDetailStream)var7_7);
                var7_7 = (VideoDetailMediaSource)this.o1().x().f();
                var26_24 = var7_7 != null ? (var15_15 = var7_7.getEp()) : 0;
                var27_25 = var7_7 != null ? (var14_14 = var7_7.getSe()) : 0;
                var7_7 = var2_2.h;
                if (var7_7 != null && (var8_8 = var2_2.c) != null) {
                    var9_9 = var8_8.getTitle();
                    var10_10 = "";
                    var28_26 = var9_9 == null ? var10_10 : var9_9;
                    var29_27 = var1_1.getTitle();
                    var3_3 = var2_2.s;
                    var30_28 = var3_3 == null ? var10_10 : var3_3;
                    var31_29 = var2_2.q1((List)var13_13);
                    var3_3 = var8_8.getCover();
                    var32_30 = var3_3 != null && (var3_3 = var3_3.getUrl()) != null ? var3_3 : var10_10;
                    var3_3 = var8_8.getCover();
                    var33_31 = var3_3 != null && (var3_3 = var3_3.getThumbnail()) != null ? var3_3 : var10_10;
                    var3_3 = var8_8.getCover();
                    var34_32 = var3_3 != null && (var3_3 = var3_3.getAverageHueLight()) != null ? var3_3 : var10_10;
                    var3_3 = var8_8.getDurationSeconds();
                    if (var3_3 != null) {
                        var21_19 = var3_3.intValue();
                    }
                    var35_33 = var21_19;
                    var3_3 = var8_8.getSubjectType();
                    var36_34 = var3_3 != null ? var3_3.intValue() : var5_5;
                    var8_8 = var2_2.c;
                    var37_35 = var8_8 != null ? (var8_8 = var8_8.getOps()) : null;
                    var8_8 = var2_2.c;
                    if (var8_8 != null) {
                        var12_12 = var8_8.getTitle();
                    }
                    var38_36 = var36_34;
                    var39_37 = 32768;
                    var40_38 = "stream_detail";
                    var8_8 = new go.a((String)var7_7, var25_23, var23_22, var26_24, var27_25, (String)var28_26, var29_27, (String)var30_28, var40_38, var31_29, (String)var32_30, (String)var33_31, (String)var34_32, var35_33, var38_36, false, var12_12, (String)var37_35, var39_37, null);
                    var3_3 = var2_2.c;
                    var8_8.A((Subject)var3_3);
                    var3_3 = var8_8.a();
                    var7_7 = var2_2.c;
                    if (var7_7 != null && (var7_7 = var7_7.getDubs()) != null) lbl-1000:
                    // 2 sources

                    {
                        while (true) {
                            continue;
                            break;
                        }
                    }
                    var7_7 = CollectionsKt.l();
                    ** continue;
                    var7_7 = (Collection)var7_7;
                    var3_3.addAll(var7_7);
                    var3_3 = var2_2.a;
                    var7_7 = new StringBuilder();
                    var7_7.append("playStream  addDataSource:");
                    var7_7.append(var8_8);
                    var9_9 = "  playerControl:";
                    var7_7.append((String)var9_9);
                    var7_7.append(var3_3);
                    var3_3 = var7_7.toString();
                    var4_4.c(var11_11, (String)var3_3, (boolean)var5_5);
                    this.l2();
                    var3_3 = var2_2.a;
                    if (var3_3 != null) {
                        var3_3.setDataSource((go.a)var8_8);
                    }
                }
            }
            return;
        }
        var7_7 = var4_4;
        a$a.l((a$a)var4_4, "videoDetail", "\u7a7a\u8fd4\u56de", false, 4, null);
    }

    public static final /* synthetic */ boolean X0(StreamDetailFragment streamDetailFragment, FloatActionType floatActionType) {
        return streamDetailFragment.g2(floatActionType);
    }

    private static final IPublishApi X1() {
        Object[] objectArray = new Object[]{};
        return (IPublishApi)TheRouter.d(IPublishApi.class, objectArray);
    }

    private final boolean Y0() {
        boolean bl = this.t;
        boolean bl2 = false;
        if (bl) {
            return false;
        }
        IFissionProvider iFissionProvider = this.w;
        if (iFissionProvider != null) {
            bl2 = iFissionProvider.g();
        }
        return bl2;
    }

    private final void Z0() {
        Object object = (jx.i)this.getMViewBinding();
        if (object != null && (object = ((jx.i)object).b) != null && (object = ((View)object).getViewTreeObserver()) != null) {
            StreamDetailFragment$b streamDetailFragment$b = new StreamDetailFragment$b(this);
            ((ViewTreeObserver)object).addOnGlobalLayoutListener(streamDetailFragment$b);
        }
    }

    private final void Z1(long l8) {
        long l9 = this.D;
        long l10 = 0L;
        long l11 = l9 - l10;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 == false) {
            return;
        }
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string2 = this.h;
        if (string2 == null) {
            string2 = "";
        }
        hashMap.put("subject_id", string2);
        long l13 = this.J;
        long l14 = this.D;
        string2 = String.valueOf(l13 - l14);
        hashMap.put("t_view_created_start", string2);
        l13 = this.K;
        l14 = this.D;
        string2 = String.valueOf(l13 - l14);
        hashMap.put("t_view_created_end", string2);
        l13 = this.E;
        l14 = this.D;
        string2 = String.valueOf(l13 - l14);
        hashMap.put("t_request", string2);
        l13 = this.F;
        l14 = this.D;
        string2 = String.valueOf(l13 - l14);
        hashMap.put("t_callback", string2);
        l13 = this.G;
        l14 = this.D;
        string2 = String.valueOf(l13 - l14);
        hashMap.put("t_init_start", string2);
        l13 = this.H;
        l14 = this.D;
        string2 = String.valueOf(l13 - l14);
        hashMap.put("t_init_done", string2);
        l13 = this.I;
        l14 = this.D;
        string2 = String.valueOf(l13 - l14);
        hashMap.put("t_add_view", string2);
        l13 = this.D;
        String string3 = String.valueOf(l8 - l13);
        hashMap.put("t_layout_done", string3);
        hj.i.a.s("stream_detail", "app_perf", hashMap);
    }

    private final void a1() {
        Object object = (ResourcesSeasonList)this.o1().z().f();
        if (object == null) {
            return;
        }
        boolean n8 = ((ResourcesSeasonList)object).isSeries();
        int n9 = 0;
        if (n8) {
            int n10;
            int n11;
            int n12;
            int n13;
            Object object2 = lg.a.a;
            int n14 = 4;
            String string2 = "videoDetail";
            String string3 = "checkHasNext \u662f\u5267\u96c6\uff0c\u5224\u65ad\u4e0b\u4e00\u96c6\u8fd8\u662f\u5b8c\u6210 ";
            a$a.f((a$a)object2, string2, string3, false, n14, null);
            object = (List)this.o1().s().f();
            if (object == null) {
                object = CollectionsKt.l();
            }
            if ((n13 = (object2 = (VideoDetailMediaSource)this.o1().x().f()) != null ? object.indexOf(object2) : -1) >= 0 && n13 < (n12 = (n11 = object.size()) - (n10 = 1))) {
                n9 = n10;
            }
        }
        if ((object = this.a) != null) {
            object.hasNextEpisode(n9 != 0);
        }
    }

    private final void a2() {
        Subject subject = this.c;
        if (subject != null) {
            View.OnClickListener onClickListener;
            Object object = (jx.i)this.getMViewBinding();
            if (object != null && (object = ((jx.i)object).m) != null) {
                onClickListener = new l(this, subject);
                ((View)object).setOnClickListener(onClickListener);
            }
            if ((object = (jx.i)this.getMViewBinding()) != null && (object = ((jx.i)object).u) != null) {
                onClickListener = new m(this, subject);
                ((View)object).setOnClickListener(onClickListener);
            }
        }
    }

    private final void b1() {
        Object object = (ResourcesSeasonList)this.o1().z().f();
        if (object == null) {
            return;
        }
        boolean bl = ((ResourcesSeasonList)object).isNoSource();
        if (bl) {
            a$a a$a = lg.a.a;
            int n8 = 4;
            String string2 = "videoDetail";
            String string3 = "checkPlayNextOrReplay \u6ca1\u6709\u8d44\u6e90";
            boolean bl2 = false;
            a$a.f(a$a, string2, string3, false, n8, null);
        } else {
            bl = ((ResourcesSeasonList)object).isSeries();
            if (bl) {
                object = lg.a.a;
                int n9 = 4;
                String string4 = "videoDetail";
                String string5 = "checkPlayNextOrReplay \u662f\u5267\u96c6\uff0c\u5224\u65ad\u4e0b\u4e00\u96c6\u8fd8\u662f\u5b8c\u6210 ";
                boolean bl3 = false;
                Object object2 = object;
                a$a.f((a$a)object, string4, string5, false, n9, null);
                Object object3 = (List)this.o1().s().f();
                if (object3 == null) {
                    return;
                }
                object2 = (VideoDetailMediaSource)this.o1().x().f();
                if (object2 == null) {
                    object = this.o1();
                    object3 = (VideoDetailMediaSource)CollectionsKt.k0((List)object3);
                    ((VideoDetailViewModel)object).C((VideoDetailMediaSource)object3);
                } else {
                    int n10;
                    int n11 = object3.indexOf(object2);
                    if (n11 >= (n10 = object3.size() + -1)) {
                        n9 = 4;
                        string4 = "videoDetail";
                        string5 = "checkPlayInfo \u662f\u5267\u96c6\u5b8c\u6210\u64ad\u653e";
                        bl3 = false;
                        object2 = object;
                        a$a.f((a$a)object, string4, string5, false, n9, null);
                        object = this.a;
                        if (object != null) {
                            object.showReplay();
                        }
                    } else {
                        object2 = new StringBuilder();
                        ((StringBuilder)object2).append("checkPlayInfo \u81ea\u52a8\u64ad\u653e\u4e0b\u4e00\u96c6\uff0ccurrentIndex\uff1a");
                        ((StringBuilder)object2).append(n11);
                        string5 = ((StringBuilder)object2).toString();
                        n9 = 4;
                        string4 = "videoDetail";
                        bl3 = false;
                        object2 = object;
                        a$a.f((a$a)object, string4, string5, false, n9, null);
                        object = this.o1();
                        object3 = (VideoDetailMediaSource)CollectionsKt.l0((List)object3, ++n11);
                        ((VideoDetailViewModel)object).C((VideoDetailMediaSource)object3);
                    }
                }
            } else {
                boolean bl4 = ((ResourcesSeasonList)object).isMovie();
                if (bl4) {
                    a$a a$a = lg.a.a;
                    int n12 = 4;
                    boolean bl5 = false;
                    String string6 = "videoDetail";
                    String string7 = "checkPlayInfo \u662f\u7535\u5f71";
                    Object var6_14 = null;
                    a$a.f(a$a, string6, string7, false, n12, null);
                    object = this.a;
                    if (object != null) {
                        object.showReplay();
                    }
                }
            }
        }
    }

    private static final void b2(StreamDetailFragment streamDetailFragment, Subject subject, View view) {
        IPublishApi iPublishApi = streamDetailFragment.n1();
        if (iPublishApi != null) {
            String string2;
            String string3;
            Object object;
            Context context = view.getContext();
            Intrinsics.g(context, "getContext(...)");
            Object object2 = streamDetailFragment;
            object2 = streamDetailFragment.h;
            Object object3 = "";
            if (object2 == null) {
                object2 = object3;
            }
            if ((object = subject.getCover()) == null || (object = ((Cover)object).getUrl()) == null) {
                object = object3;
            }
            if ((string3 = subject.getTitle()) == null) {
                string3 = object3;
            }
            if ((string2 = subject.getDescription()) == null) {
                string2 = object3;
            }
            int n8 = 3;
            object3 = object;
            object = string3;
            string3 = string2;
            iPublishApi.e(context, (String)object2, (String)object3, (String)object, string2, n8);
        }
        com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.a, "subjectdetail", "post", null, null, null, null, 60, null);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void c1() {
        int n8;
        int n9;
        int n10;
        int n11;
        StreamDetailFragment streamDetailFragment = this;
        Object object = this.getContext();
        if (object == null) {
            return;
        }
        object = this.c;
        String string2 = "";
        if (object != null && (object = ((Subject)object).getResourceDetector()) != null) {
            String string3 = ((ResourceDetectors)object).getResourceLink();
            if (string3 != null) {
                string2 = string3;
            }
            ((ResourceDetectors)object).getResourceId();
            ((ResourceDetectors)object).isMultiResolution();
        }
        String string4 = string2;
        object = streamDetailFragment.c;
        string2 = null;
        String string5 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
        if (object != null) {
            object = ((Subject)object).getSubjectType();
            SubjectType subjectType = SubjectType.SHORT_TV;
            n11 = subjectType.getValue();
            if (object != null && (n10 = ((Integer)object).intValue()) == n11) {
                DownloadManagerApi downloadManagerApi = DownloadManagerApi.j.a();
                object = this.getContext();
                Intrinsics.f(object, string5);
                Object object2 = object;
                object2 = (FragmentActivity)object;
                object = streamDetailFragment.i;
                if (object != null && (n10 = object.length()) != 0) {
                    string2 = streamDetailFragment.i;
                } else {
                    object = streamDetailFragment.c;
                    if (object != null) {
                        string2 = ((Subject)object).getOps();
                    }
                }
                Subject subject = streamDetailFragment.c;
                int n12 = 384;
                String string6 = "subjectdetail";
                String string7 = "";
                string4 = "download_subject";
                boolean bl = true;
                boolean bl2 = false;
                DownloadManagerApi.e0(downloadManagerApi, (FragmentActivity)object2, string6, string7, string2, string4, bl, subject, null, null, n12, null);
                return;
            }
        }
        if ((object = (VideoDetailMediaSource)this.o1().x().f()) != null && (n11 = ((VideoDetailMediaSource)object).getSe()) == (n9 = streamDetailFragment.p)) {
            n10 = ((VideoDetailMediaSource)object).getEp();
        } else {
            n10 = 0;
            object = null;
        }
        DownloadManagerApi downloadManagerApi = DownloadManagerApi.j.a();
        Object object3 = this.getContext();
        Intrinsics.f(object3, string5);
        object3 = (FragmentActivity)object3;
        Object object4 = streamDetailFragment.c;
        String string8 = streamDetailFragment.i;
        if (string8 != null && (n8 = string8.length()) != 0) {
            string2 = streamDetailFragment.i;
        } else {
            Subject subject = streamDetailFragment.c;
            if (subject != null) {
                string2 = subject.getOps();
            }
        }
        String string9 = String.valueOf(n10);
        String string10 = streamDetailFragment.k;
        int n13 = streamDetailFragment.p;
        int n14 = 256;
        object = "subjectdetail";
        String string11 = "";
        boolean bl = true;
        DownloadManagerApi downloadManagerApi2 = downloadManagerApi;
        Context context = object3;
        object3 = object4;
        object4 = object;
        DownloadManagerApi.N(downloadManagerApi2, (FragmentActivity)context, (Subject)object3, (String)object, string11, string2, string4, string9, string10, null, bl, n13, false, n14, null);
    }

    private static final void c2(StreamDetailFragment streamDetailFragment, Subject subject, View view) {
        IPublishApi iPublishApi = streamDetailFragment.n1();
        if (iPublishApi != null) {
            String string2;
            String string3;
            Object object;
            Context context = view.getContext();
            Intrinsics.g(context, "getContext(...)");
            Object object2 = streamDetailFragment;
            object2 = streamDetailFragment.h;
            Object object3 = "";
            if (object2 == null) {
                object2 = object3;
            }
            if ((object = subject.getCover()) == null || (object = ((Cover)object).getUrl()) == null) {
                object = object3;
            }
            if ((string3 = subject.getTitle()) == null) {
                string3 = object3;
            }
            if ((string2 = subject.getDescription()) == null) {
                string2 = object3;
            }
            int n8 = 3;
            object3 = object;
            object = string3;
            string3 = string2;
            iPublishApi.e(context, (String)object2, (String)object3, (String)object, string2, n8);
        }
        com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.a, "subjectdetail", "post", null, null, null, null, 60, null);
    }

    private final void d1() {
        boolean bl;
        this.t = bl = true;
        Object object = (jx.i)this.getMViewBinding();
        if (object != null && (object = ((jx.i)object).b) != null) {
            jg.c.g((View)object);
        }
    }

    private final void d2(Subject subject) {
        block3: {
            Object object;
            block1: {
                block2: {
                    object = lg.a.a;
                    int n8 = 4;
                    Object object2 = "videoDetail";
                    Object object3 = "\u5c55\u793a\u4f5c\u54c1\u5927\u56fe\u6216\u8005\u9884\u544a\u7247";
                    int n9 = 0;
                    String string2 = null;
                    a$a.l((a$a)object, (String)object2, (String)object3, false, n8, null);
                    if (subject == null) break block1;
                    object = subject.getTrailer();
                    if ((object == null || (object = ((Trailer)object).getCover()) == null) && (object = subject.getStills()) == null) {
                        object = subject.getCover();
                    }
                    if (object == null) break block1;
                    n9 = com.transsion.core.utils.e.f();
                    object2 = (jx.i)this.getMViewBinding();
                    if (object2 == null || (object2 = ((jx.i)object2).h) == null) break block2;
                    int n10 = ((ViewGroup)object2).getChildCount();
                    if (n10 != 0) break block1;
                    object3 = ((View)object2).getContext();
                    ImageView imageView = new ImageView((Context)object3);
                    object3 = ImageView.ScaleType.CENTER_CROP;
                    imageView.setScaleType((ImageView.ScaleType)((Object)object3));
                    n8 = n9 * 9 / 16;
                    object3 = new FrameLayout.LayoutParams(n9, n8);
                    ((ViewGroup)object2).addView((View)imageView, (ViewGroup.LayoutParams)object3);
                    f$a f$a = ej.f.a;
                    object2 = ((Cover)object).getUrl();
                    String string3 = "";
                    object3 = object2 == null ? string3 : object2;
                    int n11 = 12;
                    n8 = 0;
                    object2 = f$a;
                    object2 = f$a.e(f$a, (String)object3, n9, false, false, n11, null);
                    object = ((Cover)object).getThumbnail();
                    Object object4 = object == null ? string3 : object;
                    com.transsion.base.image.blurhash.e e9 = com.transsion.base.image.blurhash.e.a;
                    object = this;
                    o o8 = new o(this);
                    int n12 = 6;
                    com.transsion.base.image.blurhash.e.d(e9, (String)object4, 0, 0, o8, n12, null);
                    object3 = imageView.getContext();
                    string2 = "getContext(...)";
                    Intrinsics.g(object3, string2);
                    object3 = f$a.m((Context)object3);
                    object2 = ((f$b)object3).g((String)object2);
                    n10 = R$color.transparent;
                    object2 = ((f$b)object2).i(n10);
                    ((f$b)object2).d(imageView);
                    break block3;
                }
                object = this;
                return;
            }
            object = this;
        }
    }

    private final void e1() {
        boolean bl;
        ViewParent viewParent;
        Object object = this.P;
        if (object != null && (object = ((jx.j)object).b()) != null && (viewParent = ((View)object).getParent()) != null && (bl = viewParent instanceof ViewGroup)) {
            viewParent = (ViewGroup)viewParent;
            ((ViewGroup)viewParent).removeView((View)object);
        }
    }

    private static final Unit e2(StreamDetailFragment object, BitmapDrawable bitmapDrawable) {
        String string2 = "drawable";
        Intrinsics.h(bitmapDrawable, string2);
        object = (jx.i)((PageStatusFragment)object).getMViewBinding();
        if (object != null && (object = ((jx.i)object).h) != null) {
            ((View)object).setBackground(bitmapDrawable);
        }
        return Unit.a;
    }

    private final void f1() {
        fo.a a9 = this.a;
        if (a9 != null) {
            a9.removeNoNetError();
        }
        this.Q = false;
    }

    private final void g1(VideoDetailMediaSource videoDetailMediaSource) {
        int n8;
        int n9;
        int n10;
        if (videoDetailMediaSource == null) {
            return;
        }
        Object object = (VideoDetailStreamList)this.o1().w().f();
        if (object != null && (n10 = ((VideoDetailStreamList)object).getSe()) == (n9 = videoDetailMediaSource.getSe()) && (n8 = ((VideoDetailStreamList)object).getEp()) == (n10 = videoDetailMediaSource.getEp())) {
            return;
        }
        object = this.a;
        if (object != null) {
            object.reset();
        }
        this.showLoading();
        this.o1().v(videoDetailMediaSource);
        this.a1();
    }

    private final boolean g2(FloatActionType enum_) {
        int n8;
        Object object = this.c;
        if (object != null && (object = ((Subject)object).getSubjectType()) != null) {
            n8 = (Integer)object;
        } else {
            object = SubjectType.MOVIE;
            n8 = ((SubjectType)((Object)object)).getValue();
        }
        SubjectType subjectType = SubjectType.MUSIC;
        int n9 = subjectType.getValue();
        int n10 = 0;
        d d9 = null;
        if (n8 == n9) {
            return false;
        }
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity != null && (n8 = (int)(fragmentActivity.isDestroyed() ? 1 : 0)) == 0 && (n8 = (int)(fragmentActivity.isFinishing() ? 1 : 0)) == 0) {
            Object object2;
            Object object3;
            int n11;
            object = FloatActionType.ICON;
            n9 = 1;
            if (enum_ != object && (n11 = ((MMKV)(object3 = com.transsion.baselib.report.launch.b.a.b())).getBoolean((String)(object2 = "k_pip_enable"), n9 != 0)) == 0) {
                lg.a.a.c("VideoFloat", "\u8bbe\u7f6e\u9875pip\u5f00\u5173\u88ab\u5173\u95ed\u4e86", n9 != 0);
                return false;
            }
            object2 = this.h1();
            if (object2 != null) {
                Object object4;
                int n12;
                object3 = "VideoFloat-pip";
                if (enum_ != object && !(n12 = (object4 = ((a)object2).f()).isPlaying())) {
                    lg.a.a.c((String)object3, "stream \u89c6\u9891\u6682\u505c\uff0c\u65e0\u9700\u89e6\u53d1\u753b\u4e2d\u753b", n9 != 0);
                    return false;
                }
                object4 = ox.e.a;
                Object object5 = ((e$a)object4).b();
                int n13 = object5.c();
                if (n13) {
                    object = this.a;
                    if (object != null) {
                        object.hideBottomController(n9 != 0);
                    }
                    object = lg.a.a;
                    object5 = "stream \u5f53\u524d\u53ef\u7528\u753b\u4e2d\u753b\uff0c\u4f7f\u7528\u753b\u4e2d\u753b\u64ad\u653e";
                    ((a$a)object).c((String)object3, (String)object5, n9 != 0);
                    n8 = Build.VERSION.SDK_INT;
                    n11 = 31;
                    if (n8 >= n11 && enum_ == (object = FloatActionType.HOME)) {
                        object = (jx.i)this.getMViewBinding();
                        if (object != null && (object = ((jx.i)object).b()) != null) {
                            d9 = new d(fragmentActivity, (a)object2, (FloatActionType)enum_, this);
                            long l8 = 1000L;
                            ((View)object).postDelayed(d9, l8);
                        }
                    } else {
                        object = ((e$a)object4).b();
                        object3 = this.z;
                        object4 = LongVodUiType.LAND;
                        if (object3 == object4) {
                            n10 = n9;
                        }
                        object.k(fragmentActivity, (a)object2, (FloatActionType)enum_, n10 != 0);
                    }
                    return n9;
                }
                object3 = ox.b.a.c();
                if (enum_ == object) {
                    n12 = n9;
                } else {
                    n12 = 0;
                    object4 = null;
                }
                enum_ = this.z;
                object = LongVodUiType.LAND;
                if (enum_ == object) {
                    n13 = n9;
                } else {
                    n13 = 0;
                    object5 = null;
                }
                e e9 = new e(this, fragmentActivity);
                StreamDetailFragment$f streamDetailFragment$f = new StreamDetailFragment$f();
                object3.g(fragmentActivity, (a)object2, n12 != 0, n13 != 0, e9, streamDetailFragment$f);
            }
        }
        return false;
    }

    private final a h1() {
        Object object;
        block15: {
            Object object2;
            Object object3;
            StreamDetailFragment streamDetailFragment;
            block17: {
                block16: {
                    int n8;
                    Object object4;
                    Object object5;
                    ArrayList<Object> arrayList;
                    int n9;
                    int n10;
                    String string2;
                    streamDetailFragment = this;
                    object = (VideoDetailStreamList)this.o1().w().f();
                    int n11 = 0;
                    object3 = null;
                    if (object == null) {
                        return null;
                    }
                    object2 = (List)this.o1().s().f();
                    if (object2 == null) {
                        return null;
                    }
                    Object object6 = this.a;
                    Object object7 = object6 != null ? (object6 = object6.getPlayer()) : null;
                    object6 = streamDetailFragment.a;
                    Object object8 = object6 != null ? (object6 = object6.getPlayerView()) : null;
                    object6 = streamDetailFragment.a;
                    object6 = object6 != null ? object6.getSubtitleView() : null;
                    Object object9 = streamDetailFragment.a;
                    Object object10 = object9 != null ? (object9 = object9.getSubtitleViewGroup()) : null;
                    if (object8 == null || object7 == null || (object9 = streamDetailFragment.c) == null || object6 == null) break block15;
                    object6 = (VideoDetailStream)CollectionsKt.k0(((VideoDetailStreamList)object).getStreams());
                    object6 = streamDetailFragment.k1((VideoDetailStream)object6);
                    object9 = streamDetailFragment.c;
                    Intrinsics.e(object9);
                    ArrayList<Object> arrayList2 = new ArrayList<Object>();
                    object2 = ((Iterable)object2).iterator();
                    String string3 = string2 = "";
                    while (true) {
                        int n12 = object2.hasNext();
                        n10 = 0;
                        String string4 = null;
                        n9 = 1;
                        float f9 = Float.MIN_VALUE;
                        if (n12 == 0) break;
                        arrayList = (VideoDetailMediaSource)object2.next();
                        object5 = ((Subject)object9).getSubjectId();
                        if (object5 == null) {
                            object5 = string2;
                        }
                        int n13 = ((VideoDetailMediaSource)((Object)arrayList)).getEp();
                        int n14 = ((VideoDetailMediaSource)((Object)arrayList)).getSe();
                        object4 = ((Subject)object9).getTitle();
                        Object object11 = object4 == null ? string2 : object4;
                        object4 = streamDetailFragment.s;
                        Object object12 = object4 == null ? string2 : object4;
                        arrayList = ((VideoDetailMediaSource)((Object)arrayList)).getStreams();
                        Object object13 = streamDetailFragment.q1(arrayList);
                        arrayList = ((Subject)object9).getCover();
                        Object object14 = arrayList != null && (arrayList = ((Cover)((Object)arrayList)).getUrl()) != null ? arrayList : string2;
                        arrayList = ((Subject)object9).getCover();
                        Object object15 = arrayList != null && (arrayList = ((Cover)((Object)arrayList)).getThumbnail()) != null ? arrayList : string2;
                        arrayList = ((Subject)object9).getCover();
                        Object object16 = arrayList != null && (arrayList = ((Cover)((Object)arrayList)).getAverageHueLight()) != null ? arrayList : string2;
                        arrayList = ((Subject)object9).getDurationSeconds();
                        int n15 = arrayList != null ? (n12 = ((Integer)((Object)arrayList)).intValue()) : 0;
                        arrayList = ((Subject)object9).getSubjectType();
                        if (arrayList != null) {
                            n9 = (Integer)((Object)arrayList);
                        }
                        String string5 = ((Subject)object9).getOps();
                        String string6 = ((Subject)object9).getTitle();
                        arrayList = object4;
                        Integer n16 = n9;
                        int n17 = 32832;
                        long l8 = 0L;
                        String string7 = "stream_detail";
                        object3 = object4;
                        object4 = object6;
                        n8 = n14;
                        string4 = object11;
                        CharSequence charSequence = object12;
                        object11 = object13;
                        object12 = object14;
                        object13 = object15;
                        object14 = object16;
                        ((go.a)((Object)arrayList))((String)object5, (PlayMimeType)((Object)object6), l8, n13, n14, string4, null, (String)charSequence, string7, (List)object11, (String)object12, (String)object15, (String)object16, n15, n16, false, string6, string5, n17, null);
                        string3 = io.a.a.a((go.a)object3);
                        arrayList = streamDetailFragment.c;
                        ((go.a)object3).A((Subject)((Object)arrayList));
                        arrayList = arrayList2;
                        arrayList2.add(object3);
                        n11 = 0;
                        object3 = null;
                    }
                    arrayList = arrayList2;
                    object3 = lg.a.a;
                    object2 = streamDetailFragment.c;
                    object2 = object2 != null ? ((Subject)object2).getTitle() : null;
                    int n18 = ((VideoDetailStreamList)object).getSe();
                    int n19 = ((VideoDetailStreamList)object).getEp();
                    object4 = new StringBuilder();
                    String string8 = "stream-----showFloat, title:";
                    ((StringBuilder)object4).append(string8);
                    ((StringBuilder)object4).append((String)object2);
                    ((StringBuilder)object4).append(",se:");
                    ((StringBuilder)object4).append(n18);
                    ((StringBuilder)object4).append(",ep:");
                    ((StringBuilder)object4).append(n19);
                    object2 = ((StringBuilder)object4).toString();
                    object9 = "VideoFloat";
                    ((a$a)object3).c((String)object9, (String)object2, n9 != 0);
                    StreamFloatManager.b.v(arrayList);
                    object3 = streamDetailFragment.a;
                    if (object3 != null) {
                        object3 = object3.getPlayingStream();
                    } else {
                        n11 = 0;
                        object3 = null;
                    }
                    arrayList = FloatPlayType.STREAM;
                    object9 = streamDetailFragment.c;
                    object5 = object9 != null && (object9 = ((Subject)object9).getSubjectId()) != null ? object9 : string2;
                    int n20 = ((VideoDetailStreamList)object).getSe();
                    int n21 = ((VideoDetailStreamList)object).getEp();
                    object = object3 != null ? ((go.c)object3).e() : null;
                    object9 = object2;
                    n8 = n9;
                    Object object17 = object;
                    object = string3;
                    string3 = "stream_detail";
                    object2 = new a((ORPlayerView)object8, (com.transsion.player.orplayer.g)object7, (ViewGroup)object10, (FloatPlayType)((Object)arrayList), (String)object5, n20, n21, (String)object17, string3);
                    ((a)object2).I((PlayMimeType)((Object)object6));
                    object3 = streamDetailFragment.c;
                    if (object3 != null) {
                        object3 = ((Subject)object3).getSubjectType();
                    } else {
                        n11 = 0;
                        object3 = null;
                    }
                    ((a)object2).J((Integer)object3);
                    ((a)object2).C((String)object);
                    object = streamDetailFragment.c;
                    if (object == null || (object = ((Subject)object).getOps()) == null) break block16;
                    n11 = object.length();
                    if (n11 > 0) {
                        n10 = n8;
                    }
                    if (n10 != 0) {
                        object3 = object;
                    } else {
                        n11 = 0;
                        object3 = null;
                    }
                    if (object3 != null) break block17;
                }
                object3 = streamDetailFragment.i;
            }
            ((a)object2).A((String)object3);
            object = streamDetailFragment.s;
            ((a)object2).B((String)object);
            return object2;
        }
        object = null;
        return null;
    }

    private static final void h2(FragmentActivity fragmentActivity, a a9, FloatActionType floatActionType, StreamDetailFragment object) {
        boolean bl;
        ox.e e9 = ox.e.a.b();
        object = object.z;
        LongVodUiType longVodUiType = LongVodUiType.LAND;
        if (object == longVodUiType) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        e9.k(fragmentActivity, a9, floatActionType, bl);
    }

    private static final void i1(StreamDetailFragment streamDetailFragment, View view) {
        streamDetailFragment.requireActivity().finish();
    }

    private static final Unit i2(StreamDetailFragment object, FragmentActivity fragmentActivity, boolean bl) {
        fo.a a9;
        if (bl && (a9 = ((StreamDetailFragment)object).a) != null) {
            a9.exitFullScreen();
        }
        if ((object = ((StreamDetailFragment)object).a) != null) {
            object.setFloatIsShow(bl);
        }
        if (bl) {
            fragmentActivity.finish();
        }
        return Unit.a;
    }

    public static /* synthetic */ void j0(StreamDetailFragment streamDetailFragment, Subject subject, View view) {
        StreamDetailFragment.c2(streamDetailFragment, subject, view);
    }

    private final IMemberApi j1() {
        return (IMemberApi)this.x.getValue();
    }

    private final void j2() {
        View view;
        Object object = this.u;
        int n8 = 0;
        Object object2 = null;
        object = object != null ? ((View)object).getParent() : null;
        boolean bl = object instanceof ViewGroup;
        if ((object = bl ? (ViewGroup)object : null) != null) {
            view = this.u;
            ((ViewGroup)object).removeView(view);
        }
        if (bl = (object = this.u) instanceof ok.a) {
            object2 = object;
            object2 = (ok.a)object;
        }
        if (object2 != null) {
            object = "detail";
            ((ok.a)object2).setPageStyle((String)object);
        }
        if ((object = (jx.i)this.getMViewBinding()) != null && (object = ((jx.i)object).k) != null) {
            jg.c.k((View)object);
        }
        if ((object = (jx.i)this.getMViewBinding()) != null && (object = ((jx.i)object).k) != null) {
            ((ViewGroup)object).removeAllViews();
        }
        n8 = -1;
        object = new FrameLayout.LayoutParams(n8, n8);
        object2 = (jx.i)this.getMViewBinding();
        if (object2 != null && (object2 = ((jx.i)object2).k) != null) {
            view = this.u;
            ((ViewGroup)object2).addView(view, (ViewGroup.LayoutParams)object);
        }
    }

    public static /* synthetic */ void k0(FragmentActivity fragmentActivity, a a9, FloatActionType floatActionType, StreamDetailFragment streamDetailFragment) {
        StreamDetailFragment.h2(fragmentActivity, a9, floatActionType, streamDetailFragment);
    }

    private final PlayMimeType k1(VideoDetailStream object) {
        boolean bl;
        Object object2;
        if (object != null && (object = ((VideoDetailStream)object).getFormat()) != null) {
            object2 = Locale.ROOT;
            object = ((String)object).toUpperCase((Locale)object2);
            object2 = "toUpperCase(...)";
            Intrinsics.g(object, (String)object2);
        } else {
            bl = false;
            object = null;
        }
        object2 = "DASH";
        boolean bl2 = Intrinsics.c(object, object2);
        object = bl2 ? PlayMimeType.DASH : ((bl = Intrinsics.c(object, object2 = "HLS")) ? PlayMimeType.HLS : PlayMimeType.DEFAULT);
        return object;
    }

    private final void k2() {
        fo.a a9 = this.a;
        if (a9 != null) {
            a9.showNoNetError();
        }
        this.Q = true;
    }

    public static /* synthetic */ Unit l0(StreamDetailFragment streamDetailFragment, View view) {
        return StreamDetailFragment.z1(streamDetailFragment, view);
    }

    private final MovieDetailViewModel l1() {
        return (MovieDetailViewModel)this.d.getValue();
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private final void l2() {
        void var2_8;
        int n8;
        Integer n9;
        Object object = this.a;
        if (object != null) {
            return;
        }
        object = this.getContext();
        if (object == null) {
            return;
        }
        Subject subject = this.c;
        if (subject != null && (n9 = subject.getSubjectType()) != null) {
            n8 = n9;
        } else {
            SubjectType subjectType = SubjectType.MOVIE;
            n8 = subjectType.getValue();
        }
        Object object2 = SubjectType.MUSIC;
        int n10 = ((SubjectType)((Object)object2)).getValue();
        if (n8 == n10) {
            LongVodPageType longVodPageType = LongVodPageType.MUSIC;
        } else {
            LongVodPageType longVodPageType = LongVodPageType.STREAM;
        }
        void var6_17 = var2_8;
        jx.i i8 = (jx.i)this.getMViewBinding();
        if (i8 != null) {
            boolean bl;
            long l8;
            this.G = l8 = SystemClock.elapsedRealtime();
            LongVodPlayerView longVodPlayerView = new LongVodPlayerView((Context)object);
            object = var6_17.name();
            object2 = this.c;
            FrameLayout frameLayout = null;
            if (object2 != null) {
                object2 = ((Subject)object2).getSubjectId();
            } else {
                n10 = 0;
                object2 = null;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append((String)object2);
            String string2 = stringBuilder.toString();
            FrameLayout frameLayout2 = i8.g;
            LinearLayoutCompat linearLayoutCompat = i8.n.f;
            object = this.c;
            if (object == null || (object = ((Subject)object).getDubs()) == null) {
                object = CollectionsKt.l();
            }
            int n11 = 64;
            String string3 = "stream_detail";
            object2 = longVodPlayerView;
            fo.a$a.a(longVodPlayerView, string3, (LongVodPageType)var6_17, string2, frameLayout2, linearLayoutCompat, (List)object, null, n11, null);
            object = this.c;
            if (object != null) {
                object = ((Subject)object).getGenre();
            } else {
                bl = false;
                object = null;
            }
            longVodPlayerView.initAdHelper((String)object);
            object = (jx.i)this.getMViewBinding();
            if (object != null) {
                frameLayout = ((jx.i)object).i;
            }
            longVodPlayerView.setPortraitPremiumView(frameLayout);
            bl = true;
            longVodPlayerView.setFeedBackVisible(bl);
            object = new p(this);
            longVodPlayerView.setAudioSelectCallback((Function1)object);
            this.H = l8 = SystemClock.elapsedRealtime();
            this.I = l8 = SystemClock.elapsedRealtime();
            i8.h.addView(longVodPlayerView);
            this.a = longVodPlayerView;
            object = longVodPlayerView.getViewTreeObserver();
            StreamDetailFragment$g streamDetailFragment$g = new StreamDetailFragment$g(longVodPlayerView, this);
            ((ViewTreeObserver)object).addOnGlobalLayoutListener(streamDetailFragment$g);
        }
        if ((object = this.c) != null) {
            this.C1((Subject)object);
        }
        if ((object = this.a) != null) {
            StreamDetailFragment$h streamDetailFragment$h = new StreamDetailFragment$h(this);
            object.setCallback(streamDetailFragment$h);
        }
    }

    public static /* synthetic */ Unit m0(StreamDetailFragment streamDetailFragment, Integer n8) {
        return StreamDetailFragment.K1(streamDetailFragment, n8);
    }

    private final VideoDetailMediaSource m1(VideoDetailPlayBean object, List list2) {
        int n8 = 1;
        Object object2 = null;
        if (object == null) {
            a$a a$a = lg.a.a;
            int n9 = this.q;
            Object object3 = new StringBuilder();
            ((StringBuilder)object3).append("getPlayingItem \u65e0\u5386\u53f2\u8bb0\u5f55\uff0cse:");
            ((StringBuilder)object3).append(n9);
            String string2 = ((StringBuilder)object3).toString();
            int n10 = 4;
            Object var10_17 = null;
            object3 = "videoDetail";
            int n11 = 0;
            Object var12_23 = null;
            a$a.f(a$a, (String)object3, string2, false, n10, null);
            n9 = this.q;
            if (n9 > 0) {
                boolean bl;
                object = list2;
                object = ((Iterable)list2).iterator();
                while (bl = object.hasNext()) {
                    int n12;
                    a$a = object.next();
                    object3 = a$a;
                    object3 = (VideoDetailMediaSource)((Object)a$a);
                    int n13 = ((VideoDetailMediaSource)object3).getSe();
                    if (n13 != (n11 = this.q) || (n12 = ((VideoDetailMediaSource)object3).getEp()) != n8) continue;
                    object2 = a$a;
                    break;
                }
                if ((object2 = (VideoDetailMediaSource)object2) == null) {
                    object2 = object = CollectionsKt.k0(list2);
                    object2 = (VideoDetailMediaSource)object;
                }
            } else {
                object2 = object = CollectionsKt.k0(list2);
                object2 = (VideoDetailMediaSource)object;
            }
        } else {
            int n14 = ((VideoDetailPlayBean)object).getSe();
            int n15 = this.q;
            String string3 = ", ep:";
            if (n14 != n15 && n15 > 0 && (n14 = ((VideoDetailPlayBean)object).getSe()) > 0) {
                a$a a$a = lg.a.a;
                n14 = ((VideoDetailPlayBean)object).getSe();
                int n16 = ((VideoDetailPlayBean)object).getEp();
                n15 = this.q;
                int n17 = this.r;
                CharSequence charSequence = new StringBuilder();
                charSequence.append("getPlayingItem \u6709\u5386\u53f2\u8bb0\u5f55\uff0c\u6307\u5b9a\u5b63\uff0chistory se:");
                charSequence.append(n14);
                charSequence.append(string3);
                charSequence.append(n16);
                charSequence.append("\uff0c target se:");
                charSequence.append(n15);
                charSequence.append(", targetEp:");
                charSequence.append(n17);
                charSequence = charSequence.toString();
                int n18 = 4;
                String string4 = "videoDetail";
                a$a.f(a$a, string4, (String)charSequence, false, n18, null);
                object = list2;
                object = ((Iterable)list2).iterator();
                while ((n14 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                    int n19;
                    Object t8 = object.next();
                    Object object4 = t8;
                    object4 = (VideoDetailMediaSource)t8;
                    int n20 = ((VideoDetailMediaSource)object4).getSe();
                    if (n20 != (n19 = this.q)) continue;
                    n15 = ((VideoDetailMediaSource)object4).getEp();
                    n20 = this.r;
                    if (n20 <= 0) {
                        n20 = n8;
                    }
                    if (n15 != n20) continue;
                    object2 = t8;
                    break;
                }
                if ((object2 = (VideoDetailMediaSource)object2) == null) {
                    object2 = object = CollectionsKt.k0(list2);
                    object2 = (VideoDetailMediaSource)object;
                }
            } else {
                this.p = n8 = ((VideoDetailPlayBean)object).getSe();
                a$a a$a = lg.a.a;
                n8 = ((VideoDetailPlayBean)object).getSe();
                n14 = ((VideoDetailPlayBean)object).getEp();
                Serializable serializable = new StringBuilder();
                ((StringBuilder)serializable).append("getPlayingItem \u6709\u5386\u53f2\u8bb0\u5f55\uff0c\u4e0d\u6307\u5b9a\u5b63\u4f7f\u7528\u5386\u53f2\u8bb0\u5f55\uff0cse:");
                ((StringBuilder)serializable).append(n8);
                ((StringBuilder)serializable).append(string3);
                ((StringBuilder)serializable).append(n14);
                String string5 = ((StringBuilder)serializable).toString();
                int n21 = 4;
                String string6 = "videoDetail";
                a$a.f(a$a, string6, string5, false, n21, null);
                Object object5 = list2;
                object5 = ((Iterable)list2).iterator();
                while ((n14 = (int)(object5.hasNext() ? 1 : 0)) != 0) {
                    int n22;
                    Object e9 = object5.next();
                    serializable = e9;
                    serializable = (VideoDetailMediaSource)e9;
                    int n23 = ((VideoDetailMediaSource)serializable).getSe();
                    if (n23 != (n22 = ((VideoDetailPlayBean)object).getSe()) || (n15 = ((VideoDetailMediaSource)serializable).getEp()) != (n23 = ((VideoDetailPlayBean)object).getEp())) continue;
                    object2 = e9;
                    break;
                }
                if ((object2 = (VideoDetailMediaSource)object2) == null) {
                    object2 = object = CollectionsKt.k0(list2);
                    object2 = (VideoDetailMediaSource)object;
                }
            }
        }
        return object2;
    }

    private static final Unit m2(StreamDetailFragment object, DubsInfo object2) {
        int n8;
        Intrinsics.h(object2, "info");
        Object object3 = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("AudioSelectCallback ");
        charSequence.append(object2);
        charSequence = charSequence.toString();
        int n9 = 2;
        a$a.g((a$a)object3, (String)charSequence, false, n9, null);
        object3 = ((StreamDetailFragment)object).c;
        int n10 = -1;
        if (object3 != null && (object3 = ((Subject)object3).getDubs()) != null) {
            int n11;
            block6: {
                boolean bl;
                object3 = object3.iterator();
                n11 = 0;
                while (bl = object3.hasNext()) {
                    String string2;
                    String string3 = ((DubsInfo)object3.next()).getLanCode();
                    bl = Intrinsics.c(string3, string2 = ((DubsInfo)object2).getLanCode());
                    if (!bl) {
                        ++n11;
                        continue;
                    }
                    break block6;
                }
                n11 = n10;
            }
            object3 = n11;
        } else {
            n8 = 0;
            object3 = null;
        }
        if ((object3 == null || (n8 = ((Integer)object3).intValue()) != n10) && (object3 = ((DubsInfo)object2).getSubjectId()) != null) {
            object = ((StreamDetailFragment)object).l1().P();
            ((androidx.lifecycle.b0)object).q(object2);
        } else {
            object = lg.a.a;
            object2 = "AudioSelectCallback info can't find in dubs";
            a$a.g((a$a)object, (String)object2, false, n9, null);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit n0(StreamDetailFragment streamDetailFragment, FragmentActivity fragmentActivity, boolean bl) {
        return StreamDetailFragment.i2(streamDetailFragment, fragmentActivity, bl);
    }

    private final IPublishApi n1() {
        return (IPublishApi)this.g.getValue();
    }

    private final void n2() {
        int n8 = R$id.subjectDetailLayout;
        Subject subject = this.c;
        String string2 = this.k;
        tn.g g9 = new tn.g(this, n8, subject, "stream_detail", string2, false, false, 96, null);
    }

    public static /* synthetic */ Unit o0(StreamDetailFragment streamDetailFragment, DubsInfo dubsInfo) {
        return StreamDetailFragment.v2(streamDetailFragment, dubsInfo);
    }

    private final VideoDetailViewModel o1() {
        return (VideoDetailViewModel)this.e.getValue();
    }

    private final void o2(Subject object) {
        Object object2 = this.S;
        Object object3 = ((Subject)object).getSubjectId();
        int n8 = TextUtils.equals((CharSequence)object2, (CharSequence)object3);
        if (n8 != 0) {
            return;
        }
        object2 = ((Subject)object).getSubjectId();
        object3 = "";
        if (object2 == null) {
            object2 = object3;
        }
        this.S = object2;
        object2 = ti.n.a.b();
        this.R = object2;
        object2 = h0.a;
        boolean bl = ((h0)object2).d((Subject)object);
        if (bl) {
            object = (jx.i)this.getMViewBinding();
            n8 = 0;
            object2 = null;
            if (object != null && (object = ((jx.i)object).j) != null) {
                ((View)object).setVisibility(0);
            }
            if ((object = (jx.i)this.getMViewBinding()) != null && (object = ((jx.i)object).j) != null) {
                boolean bl2;
                Object object4;
                Object object5;
                boolean bl3;
                Object[] objectArray;
                Object object6 = new r(this, (MemberGuideBannerView)object);
                ((MemberGuideBannerView)object).setRefreshMemberInfo((Function0)object6);
                object6 = this.c;
                if (object6 != null) {
                    object6 = ((Subject)object6).getSubjectId();
                    objectArray = object6;
                } else {
                    objectArray = null;
                }
                String string2 = this.R;
                object6 = new Object[]{};
                Object object7 = IPremiumApi.class;
                object6 = (IPremiumApi)TheRouter.d(object7, (Object[])object6);
                if (object6 != null) {
                    bl3 = object6.c();
                    object5 = object6 = Boolean.valueOf(bl3);
                } else {
                    object5 = null;
                }
                object6 = new Object[]{};
                object6 = (IPremiumApi)TheRouter.d(object7, (Object[])object6);
                Object object8 = object6 != null ? (object6 = object6.o()) : null;
                object6 = new Object[]{};
                object6 = (IPremiumApi)TheRouter.d(object7, (Object[])object6);
                if (object6 != null) {
                    bl3 = object6.u();
                    object4 = object6 = Boolean.valueOf(bl3);
                } else {
                    object4 = null;
                }
                int n9 = 16;
                String string3 = "video_detail/vip_banner";
                object6 = object;
                MemberGuideBannerView.setMemberInfo$default((MemberGuideBannerView)object, "stream_detail", string3, string2, (String)objectArray, false, (Boolean)object5, (Integer)object8, (Boolean)object4, n9, null);
                bl3 = false;
                ((MemberGuideBannerView)object).setRadius(0.0f);
                object7 = new Object[]{};
                object6 = (IRewardsCenterApi)TheRouter.d(IRewardsCenterApi.class, (Object[])object7);
                if (object6 != null) {
                    object6 = object6.a();
                } else {
                    bl3 = false;
                    object6 = null;
                }
                if (object6 == null || (object7 = ((RewardsCenterData)object6).getLottery()) == null || (object7 = ((Lottery)object7).getActivityId()) == null) {
                    object7 = "0";
                }
                if ((bl2 = Integer.parseInt((String)object7)) > false) {
                    bl2 = true;
                } else {
                    bl2 = false;
                    object7 = null;
                }
                if (object6 != null && (object6 = ((RewardsCenterData)object6).getLottery()) != null) {
                    object6 = ((Lottery)object6).getBgImage();
                } else {
                    bl3 = false;
                    object6 = null;
                }
                int n10 = 2;
                MemberGuideBannerView.setZeroTreasureVisible$default((MemberGuideBannerView)object, bl2, false, n10, null);
                if (bl2) {
                    if (object6 != null) {
                        object3 = object6;
                    }
                    ((MemberGuideBannerView)object).setZeroTreasureIcon((String)object3);
                }
                object2 = new s(this);
                ((MemberGuideBannerView)object).setBtnClickListener((View.OnClickListener)object2);
            }
        } else {
            object = (jx.i)this.getMViewBinding();
            if (object != null && (object = ((jx.i)object).j) != null) {
                n8 = 8;
                ((View)object).setVisibility(n8);
            }
        }
    }

    public static /* synthetic */ void p0(StreamDetailFragment streamDetailFragment, View view) {
        StreamDetailFragment.A1(streamDetailFragment, view);
    }

    private static final Unit p2(StreamDetailFragment object, MemberGuideBannerView memberGuideBannerView) {
        Object object2;
        Object[] objectArray;
        Object object3 = ((StreamDetailFragment)object).c;
        Boolean bl = null;
        if (object3 != null) {
            object3 = ((Subject)object3).getSubjectId();
            objectArray = object3;
        } else {
            objectArray = null;
        }
        String string2 = ((StreamDetailFragment)object).R;
        boolean bl2 = false;
        object = null;
        object3 = new Object[]{};
        Object object4 = IPremiumApi.class;
        object3 = (IPremiumApi)TheRouter.d(object4, (Object[])object3);
        if (object3 != null) {
            boolean bl3 = object3.c();
            object2 = object3 = Boolean.valueOf(bl3);
        } else {
            object2 = null;
        }
        object3 = new Object[]{};
        object3 = (IPremiumApi)TheRouter.d(object4, (Object[])object3);
        Object object5 = object3 != null ? (object3 = object3.o()) : null;
        object = new Object[]{};
        object = (IPremiumApi)TheRouter.d(object4, (Object[])object);
        if (object != null) {
            bl2 = object.u();
            bl = bl2;
        }
        object4 = memberGuideBannerView;
        memberGuideBannerView.setMemberInfo("stream_detail", "video_detail/vip_banner", string2, (String)objectArray, true, (Boolean)object2, (Integer)object5, bl);
        return Unit.a;
    }

    public static /* synthetic */ Unit q0(StreamDetailFragment streamDetailFragment, VideoDetailMediaSource videoDetailMediaSource) {
        return StreamDetailFragment.G1(streamDetailFragment, videoDetailMediaSource);
    }

    private final List q1(List object) {
        ArrayList<go.c> arrayList = new ArrayList<go.c>();
        if (object != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                VideoDetailStream videoDetailStream = (VideoDetailStream)object.next();
                PlayMimeType playMimeType = this.k1(videoDetailStream);
                String string2 = videoDetailStream.getId();
                String string3 = videoDetailStream.getUrl();
                String string4 = videoDetailStream.getResolutions();
                String string5 = videoDetailStream.getSize();
                String string6 = videoDetailStream.getDuration();
                String string7 = videoDetailStream.getSignCookie();
                int n8 = 128;
                go.c c9 = new go.c(playMimeType, string2, string3, string4, string5, string6, string7, null, n8, null);
                arrayList.add(c9);
            }
        }
        return arrayList;
    }

    private static final void q2(StreamDetailFragment streamDetailFragment, View object) {
        PlaybackInterceptionManager playbackInterceptionManager;
        object = streamDetailFragment.a;
        if (object != null && (playbackInterceptionManager = object.getPlaybackInterceptionManager()) != null) {
            String string2 = streamDetailFragment.R;
            int n8 = 8;
            boolean bl = true;
            String string3 = "video_detail/vip_banner";
            PlaybackInterceptionManager.X(playbackInterceptionManager, bl, string3, string2, false, n8, null);
        }
    }

    public static /* synthetic */ void r0(StreamDetailFragment streamDetailFragment, View view) {
        StreamDetailFragment.x1(streamDetailFragment, view);
    }

    private final void r1() {
        int n8;
        Serializable serializable = this.c;
        if (serializable == null) {
            a$a.f(lg.a.a, "videoDetail", "PlayInfoLive  mMovieDetailBean==null", false, 4, null);
            return;
        }
        serializable = (VideoDetailStreamList)this.o1().w().f();
        if (serializable == null) {
            a$a.f(lg.a.a, "videoDetail", "PlayInfoLive playInfo==null", false, 4, null);
            return;
        }
        VideoDetailMediaSource videoDetailMediaSource = (VideoDetailMediaSource)this.o1().x().f();
        if (videoDetailMediaSource == null) {
            a$a.f(lg.a.a, "videoDetail", "PlayInfoLive media==null", false, 4, null);
            return;
        }
        Serializable serializable2 = this.M;
        int n9 = Intrinsics.c(serializable, serializable2);
        String string2 = "  media:";
        String string3 = "PlayInfoLive data:";
        if (n9 != 0) {
            a$a a$a = lg.a.a;
            serializable2 = new StringBuilder();
            ((StringBuilder)serializable2).append(string3);
            ((StringBuilder)serializable2).append(serializable);
            ((StringBuilder)serializable2).append(string2);
            ((StringBuilder)serializable2).append(videoDetailMediaSource);
            ((StringBuilder)serializable2).append("  \u91cd\u590d\u64ad\u653e\u6570\u636e\uff0c\u4e0d\u5904\u7406");
            String string4 = ((StringBuilder)serializable2).toString();
            a$a.f(a$a, "videoDetail", string4, false, 4, null);
            return;
        }
        n9 = videoDetailMediaSource.getEp();
        if (n9 == (n8 = ((VideoDetailStreamList)serializable).getEp()) && (n9 = videoDetailMediaSource.getSe()) == (n8 = ((VideoDetailStreamList)serializable).getSe())) {
            this.M = serializable;
            this.e1();
            this.W1((VideoDetailStreamList)serializable);
            return;
        }
        a$a a$a = lg.a.a;
        serializable2 = new StringBuilder();
        ((StringBuilder)serializable2).append(string3);
        ((StringBuilder)serializable2).append(serializable);
        ((StringBuilder)serializable2).append(string2);
        ((StringBuilder)serializable2).append(videoDetailMediaSource);
        ((StringBuilder)serializable2).append("  \u4e0d\u76f8\u540c\uff0c\u4e0d\u64ad\u653e");
        String string5 = ((StringBuilder)serializable2).toString();
        a$a.f(a$a, "videoDetail", string5, false, 4, null);
    }

    private final void r2() {
        Object object;
        int n8 = this.Y0();
        if (n8 != 0 && (object = (jx.i)this.getMViewBinding()) != null && (object = ((jx.i)object).d) != null && (n8 = ((View)object).getVisibility()) == 0 && (object = (jx.i)this.getMViewBinding()) != null && (object = ((jx.i)object).d) != null && (n8 = ((DownloadView)object).getShowType()) == 0) {
            object = (jx.i)this.getMViewBinding();
            if (object != null && (object = ((jx.i)object).b) != null) {
                jg.c.k((View)object);
            }
            this.Z0();
        } else {
            object = (jx.i)this.getMViewBinding();
            if (object != null && (object = ((jx.i)object).b) != null) {
                jg.c.g((View)object);
            }
        }
    }

    public static /* synthetic */ void s0(StreamDetailFragment streamDetailFragment, View view) {
        StreamDetailFragment.q2(streamDetailFragment, view);
    }

    private final void s1() {
        Object object = (jx.i)this.getMViewBinding();
        if (object != null && (object = ((jx.i)object).b) != null) {
            b0 b02 = new b0(this);
            ((View)object).setOnClickListener(b02);
        }
        if ((object = (jx.i)this.getMViewBinding()) != null && (object = ((jx.i)object).b) != null) {
            jg.c.k((View)object);
        }
        this.Z0();
        object = (jx.i)this.getMViewBinding();
        if (object != null && (object = ((jx.i)object).b) != null) {
            jg.c.g((View)object);
        }
    }

    private final void s2(int n8) {
        Object object;
        Object object2 = (jx.i)this.getMViewBinding();
        if (object2 != null && (object2 = ((jx.i)object2).d) != null) {
            ((View)object2).setVisibility(n8);
        }
        if ((object = this.c) != null && (object = ((Subject)object).getResourceDetector()) != null) {
            ((ResourceDetectors)object).getResourceId();
            ((ResourceDetectors)object).isMultiResolution();
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object2 = "show_type";
            String string2 = "download_subject";
            object = ((HashMap)object).put(object2, string2);
        }
        this.r2();
    }

    private final void showLoading() {
        FrameLayout.LayoutParams layoutParams;
        Object object = this.getContext();
        if (object == null) {
            return;
        }
        Object object2 = this.P;
        if (object2 == null) {
            object = LayoutInflater.from((Context)object);
            object2 = (jx.i)this.getMViewBinding();
            object2 = object2 != null ? ((jx.i)object2).h : null;
            layoutParams = null;
            this.P = object = jx.j.c((LayoutInflater)object, (ViewGroup)object2, false);
        }
        if ((object = this.P) != null && (object = ((jx.j)object).b()) != null) {
            object2 = ((View)object).getParent();
            if (object2 == null && (object2 = (jx.i)this.getMViewBinding()) != null && (object2 = ((jx.i)object2).h) != null) {
                int n8 = -2;
                layoutParams = new FrameLayout.LayoutParams(n8, n8);
                layoutParams.gravity = 17;
                float f9 = 20.0f;
                layoutParams.bottomMargin = n8 = com.blankj.utilcode.util.i.e(f9);
                ((ViewGroup)object2).addView((View)object, layoutParams);
            }
            jg.c.k((View)object);
        }
    }

    public static /* synthetic */ Unit t0(StreamDetailFragment streamDetailFragment, BitmapDrawable bitmapDrawable) {
        return StreamDetailFragment.e2(streamDetailFragment, bitmapDrawable);
    }

    private static final void t1(StreamDetailFragment streamDetailFragment, View view) {
        a$a.f(lg.a.a, "videoDetail", "Click activity tip", false, 4, null);
        streamDetailFragment.t = true;
        Intrinsics.e(view);
        jg.c.g(view);
    }

    static /* synthetic */ void t2(StreamDetailFragment streamDetailFragment, int n8, int n9, Object object) {
        if ((n9 &= 1) != 0) {
            n8 = 0;
        }
        streamDetailFragment.s2(n8);
    }

    public static /* synthetic */ void u0(StreamDetailFragment streamDetailFragment, VideoDetailStreamList videoDetailStreamList) {
        StreamDetailFragment.V1(streamDetailFragment, videoDetailStreamList);
    }

    private final void u1() {
        tn.e e9;
        Subject subject = this.c;
        Object object = (jx.i)this.getMViewBinding();
        Object object2 = object != null ? (object = ((jx.i)object).o) : null;
        object = (jx.i)this.getMViewBinding();
        Object object3 = object != null ? (object = ((jx.i)object).q) : null;
        q q8 = new q(this);
        object = e9;
        this.b = e9 = new tn.e(this, subject, (MagicIndicator)object2, (ViewPager2)object3, "stream_detail", false, false, q8, 96, null);
    }

    private final void u2() {
        Object object;
        int n8 = 0;
        Object object2 = null;
        int n9 = 1;
        Object object3 = (ResourcesSeasonList)this.o1().z().f();
        if (object3 != null && (object = this.c) != null) {
            boolean bl;
            int n10;
            int n11 = 8;
            Object object4 = "data_key_resource_detectors";
            Object object5 = "beginTransaction()";
            Object object6 = "getChildFragmentManager(...)";
            if (object != null && (n10 = ((Subject)object).isFamilyModeIntercept()) == n9) {
                object3 = this.getChildFragmentManager();
                Intrinsics.g(object3, (String)object6);
                object3 = ((FragmentManager)object3).p();
                Intrinsics.g(object3, (String)object5);
                object = new ResourceDetectorFamilyModeFragment();
                object5 = this.c;
                object4 = TuplesKt.a(object4, object5);
                Pair[] pairArray = new Pair[n9];
                pairArray[0] = object4;
                object2 = androidx.core.os.d.b(pairArray);
                ((Fragment)object).setArguments((Bundle)object2);
                n8 = R$id.resourceDetectorGroup;
                ((androidx.fragment.app.w)object3).s(n8, (Fragment)object);
                ((androidx.fragment.app.w)object3).j();
                this.s2(n11);
                return;
            }
            this.B = bl = ((ResourcesSeasonList)object3).isNoSource() ^ n9;
            boolean bl2 = ((ResourcesSeasonList)object3).isNoSource();
            Object object7 = null;
            if (bl2) {
                object2 = this.getChildFragmentManager();
                Intrinsics.g(object2, (String)object6);
                object2 = ((FragmentManager)object2).p();
                Intrinsics.g(object2, (String)object5);
                ResourceDetectorEmptyFragment resourceDetectorEmptyFragment = new ResourceDetectorEmptyFragment();
                object = new Bundle();
                object5 = this.c;
                ((Bundle)object).putSerializable((String)object4, (Serializable)object5);
                resourceDetectorEmptyFragment.setArguments((Bundle)object);
                int n12 = R$id.resourceDetectorGroup;
                ((androidx.fragment.app.w)object2).s(n12, resourceDetectorEmptyFragment);
                ((androidx.fragment.app.w)object2).j();
                this.s2(n11);
            } else {
                object = this.getChildFragmentManager();
                Intrinsics.g(object, (String)object6);
                object = ((FragmentManager)object).p();
                Intrinsics.g(object, (String)object5);
                VideoEpisodeFragment videoEpisodeFragment = new VideoEpisodeFragment();
                object5 = new Bundle();
                object6 = this.c;
                ((Bundle)object5).putSerializable((String)object4, (Serializable)object6);
                object6 = this.i;
                ((BaseBundle)object5).putString("ops", (String)object6);
                int n13 = this.m;
                ((BaseBundle)object5).putBoolean("auto_play", n13 != 0);
                object6 = this.n;
                ((BaseBundle)object5).putString("auto_play_resource_id", (String)object6);
                object6 = this.k;
                ((BaseBundle)object5).putString("module_name", (String)object6);
                n13 = this.p;
                ((BaseBundle)object5).putInt("season", n13);
                videoEpisodeFragment.setArguments((Bundle)object5);
                int n14 = R$id.resourceDetectorGroup;
                ((androidx.fragment.app.w)object).s(n14, videoEpisodeFragment);
                object4 = new k(this);
                videoEpisodeFragment.P0((Function1)object4);
                ((androidx.fragment.app.w)object).j();
                StreamDetailFragment.t2(this, 0, n9, null);
            }
            n8 = ((ResourcesSeasonList)object3).isNoSource() ? 1 : 0;
            if (n8 != 0) {
                object2 = this.c;
                this.d2((Subject)object2);
                object2 = this.getActivity();
                n9 = object2 instanceof BaseMusicFloatActivity;
                if (n9 != 0) {
                    object7 = object2;
                    object7 = (BaseMusicFloatActivity)object2;
                }
                if (object7 != null) {
                    ((BaseMusicFloatActivity)object7).showMusicFloating();
                }
            } else {
                this.l2();
            }
        }
    }

    public static /* synthetic */ Unit v0(StreamDetailFragment streamDetailFragment, DubsInfo dubsInfo) {
        return StreamDetailFragment.I1(streamDetailFragment, dubsInfo);
    }

    private static final Unit v1(StreamDetailFragment object, int n8) {
        Object object2;
        int n9 = ((StreamDetailFragment)object).B;
        int n10 = 8;
        int n11 = 1;
        if (n9 != 0 && ((object2 = ((StreamDetailFragment)object).c) == null || (n9 = ((Subject)object2).isFamilyModeIntercept()) != n11)) {
            object2 = (jx.i)((PageStatusFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((jx.i)object2).d) != null) {
                int n12 = n8 != n11 ? n11 : 0;
                n12 = n12 != 0 ? 0 : n10;
                ((View)object2).setVisibility(n12);
            }
        } else {
            object2 = (jx.i)((PageStatusFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((jx.i)object2).d) != null) {
                jg.c.g((View)object2);
            }
        }
        if ((object = (jx.i)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((jx.i)object).u) != null) {
            if (n8 != n11) {
                n11 = 0;
            }
            if (n11 != 0) {
                n10 = 0;
            }
            ((View)object).setVisibility(n10);
        }
        return Unit.a;
    }

    private static final Unit v2(StreamDetailFragment object, DubsInfo object2) {
        int n8;
        Intrinsics.h(object2, "info");
        Object object3 = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("AudioSelectCallback ");
        charSequence.append(object2);
        charSequence = charSequence.toString();
        int n9 = 2;
        a$a.g((a$a)object3, (String)charSequence, false, n9, null);
        object3 = ((StreamDetailFragment)object).c;
        int n10 = -1;
        if (object3 != null && (object3 = ((Subject)object3).getDubs()) != null) {
            int n11;
            block6: {
                boolean bl;
                object3 = object3.iterator();
                n11 = 0;
                while (bl = object3.hasNext()) {
                    String string2;
                    String string3 = ((DubsInfo)object3.next()).getLanCode();
                    bl = Intrinsics.c(string3, string2 = ((DubsInfo)object2).getLanCode());
                    if (!bl) {
                        ++n11;
                        continue;
                    }
                    break block6;
                }
                n11 = n10;
            }
            object3 = n11;
        } else {
            n8 = 0;
            object3 = null;
        }
        if ((object3 == null || (n8 = ((Integer)object3).intValue()) != n10) && (object3 = ((DubsInfo)object2).getSubjectId()) != null) {
            object = ((StreamDetailFragment)object).l1().P();
            ((androidx.lifecycle.b0)object).q(object2);
        } else {
            object = lg.a.a;
            object2 = "AudioSelectCallback info can't find in dubs";
            a$a.g((a$a)object, (String)object2, false, n9, null);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit w0(StreamDetailFragment streamDetailFragment, MemberGuideBannerView memberGuideBannerView) {
        return StreamDetailFragment.p2(streamDetailFragment, memberGuideBannerView);
    }

    private final void w1() {
        Object object;
        Object object2 = (jx.i)this.getMViewBinding();
        if (object2 != null && (object = ((jx.i)object2).d) != null) {
            int n8 = com.transsion.core.utils.e.g(16.0f);
            float f9 = n8;
            Float f10 = Float.valueOf(f9);
            int n9 = 5;
            DownloadView.setAttrs$default((DownloadView)object, null, f10, null, n9, null);
        }
        if ((object2 = (jx.i)this.getMViewBinding()) != null && (object2 = ((jx.i)object2).d) != null) {
            object = new f(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
    }

    private final void w2(Subject object) {
        int n8;
        this.c = object;
        int n9 = 0;
        Object object2 = null;
        if (object != null) {
            object = ((Subject)object).getGenre();
        } else {
            n8 = 0;
            object = null;
        }
        this.N1((String)object);
        n8 = this.v;
        int n10 = 1;
        if (n8 == 0) {
            this.y1();
            this.R1(n10 != 0);
        }
        if ((object = this.c) != null) {
            object2 = ((Subject)object).getOps();
        }
        if ((object2 == null || (n8 = object2.length()) == 0) && (object = this.c) != null) {
            object2 = this.i;
            ((Subject)object).setOps((String)object2);
        }
        object = (ResourcesSeasonList)this.o1().z().f();
        object2 = this.c;
        if (object2 != null && (n9 = ((Subject)object2).isFamilyModeIntercept()) == n10) {
            object = (jx.i)this.getMViewBinding();
            if (object != null && (object = ((jx.i)object).h) != null) {
                object2 = ((View)object).getLayoutParams();
                if (object2 != null) {
                    object2 = (ConstraintLayout$b)object2;
                    ((ViewGroup.MarginLayoutParams)object2).height = n10 = dk.a.b(48);
                    ((View)object).setLayoutParams((ViewGroup.LayoutParams)object2);
                } else {
                    object = new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    throw object;
                }
            }
            if ((object = (jx.i)this.getMViewBinding()) != null && (object = ((jx.i)object).v) != null) {
                jg.c.g((View)object);
            }
            if ((object = (jx.i)this.getMViewBinding()) != null && (object = ((jx.i)object).w) != null) {
                n9 = R$color.bg_01;
                ((View)object).setBackgroundResource(n9);
            }
        } else if (object != null && (n8 = (int)(((ResourcesSeasonList)object).isNoSource() ? 1 : 0)) != 0) {
            object = this.c;
            this.d2((Subject)object);
        }
        this.u1();
        this.a2();
    }

    public static /* synthetic */ Unit x0(StreamDetailFragment streamDetailFragment, Pair pair) {
        return StreamDetailFragment.J1(streamDetailFragment, pair);
    }

    private static final void x1(StreamDetailFragment streamDetailFragment, View object) {
        object = streamDetailFragment.c;
        if (object != null && (object = ((Subject)object).getResourceDetector()) != null && (object = ((ResourceDetectors)object).getResolutionList()) != null) {
            object = (Collection)object;
            int n8 = object.isEmpty();
            int n9 = 1;
            if ((n8 ^= n9) == n9) {
                object = streamDetailFragment.c;
                if (object != null && (object = ((Subject)object).getResourceDetector()) != null && (object = ((ResourceDetectors)object).getResolutionList()) != null) {
                    n8 = object.size();
                    object = n8;
                } else {
                    n8 = 0;
                    object = null;
                }
                Intrinsics.e(object);
                n8 = (Integer)object;
                if (n8 > n9 && (object = streamDetailFragment.c) != null && (object = ((Subject)object).getResourceDetector()) != null) {
                    Integer n10 = n9;
                    ((ResourceDetectors)object).setType(n10);
                }
            }
        }
        streamDetailFragment.c1();
        streamDetailFragment.d1();
    }

    public static /* synthetic */ void y0(StreamDetailFragment streamDetailFragment, View view) {
        StreamDetailFragment.t1(streamDetailFragment, view);
    }

    private final void y1() {
        int n8;
        int n9;
        StreamDetailFragment streamDetailFragment = this;
        this.v = n9 = 1;
        Object object = this.c;
        Object object2 = null;
        if (object != null && (object = object.getGameInfo()) != null) {
            object = object.getType();
        } else {
            n8 = 0;
            object = null;
        }
        String string2 = null;
        if (object != null && (n8 = object.length()) != 0) {
            object = streamDetailFragment.c;
            if (object != null && (object = object.getGameInfo()) != null) {
                object = object.getItemId();
            } else {
                n8 = 0;
                object = null;
            }
            if (object != null && (n8 = object.length()) != 0) {
                Object object3;
                a$a a$a = lg.a.a;
                int n10 = 4;
                String string3 = "GameResLoader";
                String string4 = "stream detail game initGameRes";
                a$a.f(a$a, string3, string4, false, n10, null);
                Context context = this.getContext();
                if (context == null) {
                    return;
                }
                object = new Object[]{};
                Object object4 = object3 = TheRouter.d(IGameResApi.class, object);
                object4 = (IGameResApi)object3;
                if (object4 != null) {
                    object3 = streamDetailFragment.c;
                    Object object5 = object3 != null && (object3 = ((Subject)object3).getGameInfo()) != null ? (object3 = ((SubjectGameInfo)object3).getGameInfoType()) : null;
                    Intrinsics.e(object5);
                    object3 = streamDetailFragment.c;
                    if (object3 != null && (object3 = ((Subject)object3).getGameInfo()) != null) {
                        object2 = ((SubjectGameInfo)object3).getItemId();
                    }
                    Intrinsics.e(object2);
                    object3 = new t(streamDetailFragment);
                    String string5 = "stream_detail";
                    object4.a(context, string5, (GameInfoType)((Object)object5), (String)object2, (Function1)object3);
                }
                return;
            }
        }
        if ((object = streamDetailFragment.c) != null && (object = object.getGenre()) != null) {
            int n11;
            Object object6 = Locale.ROOT;
            object = object.toLowerCase((Locale)object6);
            object6 = "toLowerCase(...)";
            Intrinsics.g(object, (String)object6);
            if (object != null && (n8 = (int)(StringsKt.c0((CharSequence)object, (CharSequence)(object6 = "game"), false, n11 = 2, null) ? 1 : 0)) == n9) {
                object2 = lg.a.a;
                int n12 = 4;
                string2 = "GameResLoader";
                object6 = "stream detail,  game is null";
                n11 = 0;
                Object var9_11 = null;
                a$a.l((a$a)object2, string2, (String)object6, false, n12, null);
            }
        }
    }

    public static /* synthetic */ Unit z0(StreamDetailFragment streamDetailFragment, DubsInfo dubsInfo) {
        return StreamDetailFragment.m2(streamDetailFragment, dubsInfo);
    }

    private static final Unit z1(StreamDetailFragment object, View object2) {
        ((StreamDetailFragment)object).u = object2;
        if (object2 == null) {
            object2 = (jx.i)((PageStatusFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((jx.i)object2).k) != null) {
                jg.c.g((View)object2);
            }
            if ((object = (jx.i)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((jx.i)object).k) != null) {
                ((ViewGroup)object).removeAllViews();
            }
        } else {
            ((StreamDetailFragment)object).j2();
        }
        return Unit.a;
    }

    public void R(Function0 function0) {
        this.A = function0;
    }

    public final void Y1() {
        Object object = ox.c.a;
        Object object2 = this.a;
        object2 = object2 != null ? object2.getPlayer() : null;
        boolean bl = ((ox.c)object).c((com.transsion.player.orplayer.g)object2);
        if (!bl && (object = this.a) != null) {
            object.release();
        }
    }

    public final void f2(Subject object) {
        Intrinsics.h(object, "data");
        Object object2 = h0.a;
        boolean n8 = ((h0)object2).d((Subject)object);
        if (n8) {
            int n9;
            int n10;
            if ((object = ((Subject)object).getVipInfo()) != null && (object = ((VipInfo)object).getRequireMemberType()) != null && (n10 = ((Integer)object).intValue()) == (n9 = 1)) {
                object = (jx.i)this.getMViewBinding();
                if (object != null && (object = ((jx.i)object).d) != null) {
                    int n11 = R$drawable.bg_btn_radius_20_2;
                    ((View)object).setBackgroundResource(n11);
                }
                if ((object = (jx.i)this.getMViewBinding()) != null && (object = ((jx.i)object).d) != null) {
                    int n12 = R$mipmap.p_v2_premium;
                    ((DownloadView)object).setDownloadIconSrc(n12);
                }
                if ((object = (jx.i)this.getMViewBinding()) != null && (object = ((jx.i)object).d) != null) {
                    boolean bl = false;
                    object2 = null;
                    ((DownloadView)object).setIcTintColor(null);
                }
            } else {
                object = (jx.i)this.getMViewBinding();
                if (object != null && (object = ((jx.i)object).d) != null) {
                    int n13 = R$drawable.bg_btn_radius_20;
                    ((View)object).setBackgroundResource(n13);
                }
                if ((object = (jx.i)this.getMViewBinding()) != null && (object = ((jx.i)object).d) != null) {
                    int n14 = R$drawable.ic_download_btn_left_dark;
                    ((DownloadView)object).setDownloadIconSrc(n14);
                }
                if ((object = (jx.i)this.getMViewBinding()) != null && (object = ((jx.i)object).d) != null) {
                    int n15 = R$color.gray_dark_00;
                    object2 = n15;
                    ((DownloadView)object).setIcTintColor((Integer)object2);
                }
            }
        } else {
            object = (jx.i)this.getMViewBinding();
            if (object != null && (object = ((jx.i)object).d) != null) {
                int n16 = R$drawable.bg_btn_radius_20;
                ((View)object).setBackgroundResource(n16);
            }
            if ((object = (jx.i)this.getMViewBinding()) != null && (object = ((jx.i)object).d) != null) {
                int n17 = R$drawable.ic_download_btn_left_dark;
                ((DownloadView)object).setDownloadIconSrc(n17);
            }
            if ((object = (jx.i)this.getMViewBinding()) != null && (object = ((jx.i)object).d) != null) {
                int n18 = R$color.gray_dark_00;
                object2 = n18;
                ((DownloadView)object).setIcTintColor((Integer)object2);
            }
        }
    }

    public View getLoadingView() {
        Object object = LayoutInflater.from(this.requireContext());
        int n8 = R$layout.default_movie_detail_skeleton_drawing_layout;
        Object object2 = this.getFlStateView();
        object = ((LayoutInflater)object).inflate(n8, (ViewGroup)object2, false);
        n8 = R$id.ivBack;
        AppCompatImageView appCompatImageView = (AppCompatImageView)((View)object).findViewById(n8);
        object2 = new g(this);
        appCompatImageView.setOnClickListener((View.OnClickListener)object2);
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        Object object = (jx.i)this.getMViewBinding();
        if (object != null) {
            object = ((jx.i)object).l;
            a0 a02 = new a0(this);
            ((View)object).setOnClickListener(a02);
        }
    }

    public void initViewData() {
        long l8;
        this.J = l8 = SystemClock.elapsedRealtime();
        Object object = (jx.i)this.getMViewBinding();
        if (object != null && (object = ((jx.i)object).w) != null) {
            ViewGroup.LayoutParams layoutParams = ((View)object).getLayoutParams();
            if (layoutParams != null) {
                int n8;
                layoutParams = (ConstraintLayout$b)layoutParams;
                ((ViewGroup.MarginLayoutParams)layoutParams).height = n8 = com.blankj.utilcode.util.d.c();
                ((View)object).setLayoutParams(layoutParams);
            } else {
                object = new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                throw object;
            }
        }
        object = new StreamDetailFragment$c(this);
        this.requireActivity().getOnBackPressedDispatcher().i(this, (androidx.activity.u)object);
        this.s1();
        this.w1();
        this.E1();
    }

    public void initViewModel() {
        Object object = this.l1();
        Object object2 = ((MovieDetailViewModel)object).F();
        Object object3 = new c(this);
        StreamDetailFragment$e streamDetailFragment$e = new StreamDetailFragment$e((Function1)object3);
        ((LiveData)object2).j(this, streamDetailFragment$e);
        object = ((MovieDetailViewModel)object).K();
        object2 = new n(this);
        object3 = new StreamDetailFragment$e((Function1)object2);
        ((LiveData)object).j(this, (androidx.lifecycle.c0)object3);
        object = this.o1().z();
        object2 = new v(this);
        object3 = new StreamDetailFragment$e((Function1)object2);
        ((LiveData)object).j(this, (androidx.lifecycle.c0)object3);
        object = this.o1().s();
        object2 = new w(this);
        object3 = new StreamDetailFragment$e((Function1)object2);
        ((LiveData)object).j(this, (androidx.lifecycle.c0)object3);
        object = this.o1().x();
        object2 = new x(this);
        object3 = new StreamDetailFragment$e((Function1)object2);
        ((LiveData)object).j(this, (androidx.lifecycle.c0)object3);
        object = this.o1().u();
        object2 = new y(this);
        object3 = new StreamDetailFragment$e((Function1)object2);
        ((LiveData)object).j(this, (androidx.lifecycle.c0)object3);
        object = this.l1().P();
        object2 = new z(this);
        object3 = new StreamDetailFragment$e((Function1)object2);
        ((LiveData)object).j(this, (androidx.lifecycle.c0)object3);
    }

    public boolean isRegisteDeviceKeyMonitor() {
        return true;
    }

    public void loadDefaultData() {
        long l8;
        StreamDetailFragment.P1(this, false, 1, null);
        this.K = l8 = SystemClock.elapsedRealtime();
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("stream_detail", false, 2, null);
        return b9;
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        MovieDetailActivity.t.a("videoDetail------- onCreate ------");
        object = nh.m.a;
        Object object2 = this.L;
        ((nh.m)object).l((nh.n)object2);
        object2 = androidx.lifecycle.v.a(this);
        this.C = object = new NativeCardPageAdHelper((LifecycleCoroutineScope)object2);
    }

    public void onDestroy() {
        super.onDestroy();
        this.S1();
        this.setMViewBinding(null);
        NativeCardPageAdHelper nativeCardPageAdHelper = this.C;
        if (nativeCardPageAdHelper != null) {
            nativeCardPageAdHelper.x();
        }
        this.C = null;
    }

    public void onHomeClick() {
        super.onHomeClick();
        a$a.f(lg.a.a, "VideoFloat", "StreamDetail onHomeClick", false, 4, null);
        FloatActionType floatActionType = FloatActionType.HOME;
        this.g2(floatActionType);
    }

    public void onPause() {
        super.onPause();
        Object object = ox.c.a;
        Object object2 = this.a;
        object2 = object2 != null ? object2.getPlayer() : null;
        boolean bl = ((ox.c)object).c((com.transsion.player.orplayer.g)object2);
        if (!bl) {
            object = this.o1().w();
            object2 = this.N;
            ((LiveData)object).o((androidx.lifecycle.c0)object2);
        }
        bl = false;
        this.R1(false);
        object = this.C;
        if (object != null) {
            ((NativeCardPageAdHelper)object).C();
        }
    }

    public void onPictureInPictureModeChanged(boolean bl) {
        fo.a a9;
        Object object;
        super.onPictureInPictureModeChanged(bl);
        if (bl) {
            boolean bl2;
            object = this.getActivity();
            if (object != null && !(bl2 = ((Activity)object).isDestroyed()) && !(bl2 = ((Activity)object).isFinishing())) {
                int n8;
                int n9;
                a a10 = this.h1();
                if (a10 != null && (n9 = Build.VERSION.SDK_INT) >= (n8 = 31)) {
                    a$a a$a = lg.a.a;
                    int n10 = 4;
                    String string2 = "VideoFloat-pip";
                    String string3 = "onPictureInPictureModeChanged stream--- updateData==2";
                    a$a.f(a$a, string2, string3, false, n10, null);
                    ox.e e9 = ox.e.a.b();
                    e9.h((FragmentActivity)object, a10);
                }
            } else {
                return;
            }
        }
        ox.e.a.b().onPipModeChanged(bl);
        object = this.a;
        if (object != null) {
            object.onPipModeChanged(bl);
        }
        if (!bl && (a9 = this.a) != null) {
            a9.exitFullScreen();
        }
    }

    public void onRecentClick() {
        super.onRecentClick();
        a$a.f(lg.a.a, "VideoFloat", "StreamDetail onRecentClick", false, 4, null);
        FloatActionType floatActionType = FloatActionType.HOME;
        this.g2(floatActionType);
    }

    public void onResume() {
        super.onResume();
        Object object = this.a;
        if (object != null) {
            object.onViewResume();
        }
        object = this.o1().w();
        androidx.lifecycle.c0 c02 = this.N;
        ((LiveData)object).k(c02);
        boolean bl = true;
        this.R1(bl);
        c02 = null;
        Object[] objectArray = new Object[]{};
        object = (IPremiumApi)TheRouter.d(IPremiumApi.class, objectArray);
        if (object != null) {
            bl = object.c();
        } else {
            bl = false;
            object = null;
        }
        int n8 = 8;
        if (bl) {
            object = (jx.i)this.getMViewBinding();
            if (object != null && (object = ((jx.i)object).j) != null) {
                ((View)object).setVisibility(n8);
            }
        } else {
            object = h0.a;
            Subject subject = this.c;
            bl = ((h0)object).d(subject);
            if (bl) {
                object = (jx.i)this.getMViewBinding();
                if (object != null && (object = ((jx.i)object).j) != null) {
                    ((View)object).setVisibility(0);
                }
            } else {
                object = (jx.i)this.getMViewBinding();
                if (object != null && (object = ((jx.i)object).j) != null) {
                    ((View)object).setVisibility(n8);
                }
            }
        }
    }

    public void onStop() {
        super.onStop();
        Object object = this.a;
        if (object != null) {
            object.onSaveHistory();
        }
        object = ox.c.a;
        Object object2 = this.a;
        object2 = object2 != null ? object2.getPlayer() : null;
        boolean bl = ((ox.c)object).c((com.transsion.player.orplayer.g)object2);
        if (!bl && (object = this.a) != null) {
            object.onViewPause();
        }
    }

    public jx.i p1(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = jx.i.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    /*
     * WARNING - void declaration
     */
    public void receiveArguments() {
        int n8;
        void var9_23;
        void var9_20;
        void var9_16;
        void var9_13;
        String string2;
        String string3;
        long l8;
        long l9;
        long l10;
        Object object = this.getArguments();
        long l11 = 0L;
        int n9 = 0;
        Object object2 = null;
        if (object != null) {
            String string4 = "ts_enter";
            l10 = ((BaseBundle)object).getLong(string4, l11);
            object = l10;
        } else {
            boolean n82 = false;
            object = null;
        }
        if (object != null && (l9 = (l8 = (l10 = ((Long)object).longValue()) - l11) == 0L ? 0 : (l8 < 0L ? -1 : 1)) == false) {
            boolean bl = false;
            object = null;
        }
        long l12 = object != null ? (Long)object : SystemClock.elapsedRealtime();
        this.D = l12;
        this.s = object = hj.i.a.i();
        object = this.getArguments();
        if (object != null) {
            string3 = "ops";
            object = ((BaseBundle)object).getString(string3);
        } else {
            boolean bl = false;
            object = null;
        }
        this.i = object;
        object = this.getArguments();
        if (object != null) {
            string3 = "id";
            object = ((BaseBundle)object).getString(string3);
        } else {
            boolean bl = false;
            object = null;
        }
        this.h = object;
        object = this.getArguments();
        l9 = 0;
        string3 = null;
        if (object != null) {
            string2 = "auto_download";
            boolean bl = ((BaseBundle)object).getBoolean(string2);
        } else {
            boolean bl = false;
            object = null;
        }
        this.l = var9_13;
        object = this.getArguments();
        if (object != null) {
            string2 = "auto_play";
            boolean bl = ((BaseBundle)object).getBoolean(string2);
        } else {
            boolean bl = false;
            object = null;
        }
        this.m = var9_16;
        object = this.getArguments();
        if (object != null) {
            string2 = "auto_play_resource_id";
            object = ((BaseBundle)object).getString(string2);
        } else {
            boolean bl = false;
            object = null;
        }
        this.n = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "yy_preload_id";
            int n10 = ((BaseBundle)object).getInt(string2);
        } else {
            boolean bl = false;
            object = null;
        }
        this.o = var9_20;
        object = this.getArguments();
        if (object != null) {
            string2 = "module_name";
            object2 = ((BaseBundle)object).getString(string2);
        }
        this.k = object2;
        object = this.getArguments();
        if (object != null) {
            string2 = "season";
            int n11 = ((BaseBundle)object).getInt(string2);
        } else {
            boolean bl = false;
            object = null;
        }
        this.q = var9_23;
        object = this.getArguments();
        if (object != null) {
            string3 = "episode";
            l9 = ((BaseBundle)object).getInt(string3);
        }
        this.r = (int)l9;
        int n12 = this.q;
        if (n12 <= 0) {
            n8 = 1;
        }
        this.p = n8;
        object = this.l1();
        l9 = this.o;
        string2 = this.h;
        if (string2 == null) {
            string2 = "";
        }
        n9 = this.p;
        object2 = n9;
        ((MovieDetailViewModel)object).S((int)l9, string2, (Integer)object2);
        object = this.getLogViewConfig();
        if (object != null) {
            string3 = this.s;
            ((hj.b)object).j(string3);
        }
    }

    public void retryLoadData() {
        Subject subject = this.c;
        if (subject == null) {
            this.loadDefaultData();
        }
    }
}

