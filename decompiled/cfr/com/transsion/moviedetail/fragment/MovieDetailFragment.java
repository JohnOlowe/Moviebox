/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.MemberGuideBannerView;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.bean.GameInfoType;
import com.transsion.commercializationapi.IGameResApi;
import com.transsion.fissionapi.IFissionProvider;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.IPremiumApi$a;
import com.transsion.memberapi.MemberSource;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.activity.MovieDetailActivity;
import com.transsion.moviedetail.activity.MovieDetailActivity$a;
import com.transsion.moviedetail.fragment.MovieDetailFragment$a;
import com.transsion.moviedetail.fragment.MovieDetailFragment$b;
import com.transsion.moviedetail.fragment.MovieDetailFragment$c;
import com.transsion.moviedetail.fragment.MovieDetailFragment$d;
import com.transsion.moviedetail.fragment.MovieDetailFragment$e;
import com.transsion.moviedetail.fragment.MovieDetailFragment$f;
import com.transsion.moviedetail.fragment.MovieDetailFragment$g;
import com.transsion.moviedetail.fragment.MovieDetailFragment$initViewModel$1$1$1;
import com.transsion.moviedetail.fragment.MovieDetailFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.moviedetail.fragment.MovieDetailFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.moviedetail.fragment.ResourceDetectorEmptyFragment;
import com.transsion.moviedetail.fragment.ResourceDetectorFamilyModeFragment;
import com.transsion.moviedetail.fragment.ResourceDetectorFragment;
import com.transsion.moviedetail.fragment.RestrictTipsDialog;
import com.transsion.moviedetail.fragment.RestrictTipsDialog$a;
import com.transsion.moviedetail.fragment.StillsFragment;
import com.transsion.moviedetail.fragment.StillsFragment$a;
import com.transsion.moviedetail.fragment.a0;
import com.transsion.moviedetail.fragment.b0;
import com.transsion.moviedetail.fragment.c0;
import com.transsion.moviedetail.fragment.d0;
import com.transsion.moviedetail.fragment.e0;
import com.transsion.moviedetail.fragment.f0;
import com.transsion.moviedetail.fragment.i;
import com.transsion.moviedetail.fragment.j;
import com.transsion.moviedetail.fragment.k;
import com.transsion.moviedetail.fragment.l;
import com.transsion.moviedetail.fragment.m;
import com.transsion.moviedetail.fragment.n;
import com.transsion.moviedetail.fragment.o;
import com.transsion.moviedetail.fragment.p;
import com.transsion.moviedetail.fragment.q;
import com.transsion.moviedetail.fragment.r;
import com.transsion.moviedetail.fragment.s;
import com.transsion.moviedetail.fragment.t;
import com.transsion.moviedetail.fragment.u;
import com.transsion.moviedetail.fragment.v;
import com.transsion.moviedetail.fragment.w;
import com.transsion.moviedetail.fragment.x;
import com.transsion.moviedetail.fragment.y;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.moviedetailapi.bean.PreVideoAddress;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubjectGameInfo;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.player.enum.PlayMimeType;
import com.transsion.player.longvideo.constants.LongVodPageType;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.publish.api.IPublishApi;
import com.transsion.rewardscenterapi.IRewardsCenterApi;
import com.transsion.rewardscenterapi.Lottery;
import com.transsion.rewardscenterapi.RewardsCenterData;
import com.transsion.usercenter.setting.labelsfeedback.model.FbTvData;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.videofloat.bean.FloatPlayType;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.viewmodel.k0;
import com.transsnet.downloader.widget.DownloadView;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import jg.c;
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
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import ox.e$a;
import px.a;
import sm.f;
import tn.e;
import tn.g;

public final class MovieDetailFragment
extends PageStatusFragment
implements yn.a {
    public static final MovieDetailFragment$a M;
    private Function0 A;
    private long B;
    private long C;
    private long D;
    private long E;
    private long F;
    private long G;
    private long H;
    private long I;
    private Fragment J;
    private String K;
    private String L;
    private DownloadView a;
    private e b;
    private Subject c;
    private final Lazy d;
    private final Lazy e;
    private final Lazy f;
    private String g;
    private int h;
    private String i;
    private boolean j;
    private String k;
    private boolean l;
    private boolean m;
    private String n;
    private int o;
    private boolean p;
    private int q;
    private String r;
    private fo.a s;
    private boolean t;
    private View u;
    private boolean v;
    private IFissionProvider w;
    private final Lazy x;
    private long y;
    private LongVodUiType z;

    static {
        MovieDetailFragment$a movieDetailFragment$a;
        M = movieDetailFragment$a = new MovieDetailFragment$a(null);
    }

    public MovieDetailFragment() {
        int n8;
        Object object = Reflection.b(MovieDetailViewModel.class);
        Lambda lambda = new MovieDetailFragment$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda2 = new MovieDetailFragment$special$$inlined$activityViewModels$default$2(this);
        object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        this.d = object;
        object = Reflection.b(k0.class);
        super(this);
        super(this);
        object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        this.e = object;
        object = new y();
        object = LazyKt.b((Function0)object);
        this.f = object;
        this.h = n8 = SubjectType.MOVIE.getValue();
        this.q = 1;
        object = new Object[]{};
        this.w = object = (IFissionProvider)TheRouter.d(IFissionProvider.class, object);
        super();
        this.x = object = LazyKt.b((Function0)object);
        this.z = object = LongVodUiType.MIDDLE;
        this.K = object = "";
        this.L = object;
    }

    public static /* synthetic */ IPublishApi A0() {
        return MovieDetailFragment.B1();
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void A1(Trailer trailer) {
        int n8;
        MovieDetailFragment movieDetailFragment = this;
        Object object = this.c;
        int n9 = 1;
        if (object != null && (n8 = ((Subject)object).isFamilyModeIntercept()) == n9) {
            return;
        }
        this.Q1();
        Object object2 = movieDetailFragment.g;
        if (object2 != null && (object = movieDetailFragment.c) != null) {
            int n10;
            Object object3 = PlayMimeType.DEFAULT;
            long l8 = movieDetailFragment.y;
            Object object4 = ((Subject)object).getTitle();
            String string2 = "";
            Object object5 = object4 == null ? string2 : object4;
            object4 = movieDetailFragment.r;
            Object object6 = object4 == null ? string2 : object4;
            List list2 = this.c1(trailer);
            object4 = trailer.getCover();
            Object object7 = object4 != null && (object4 = ((Cover)object4).getUrl()) != null ? object4 : string2;
            object4 = trailer.getCover();
            Object object8 = object4 != null && (object4 = ((Cover)object4).getThumbnail()) != null ? object4 : string2;
            object4 = ((Subject)object).getCover();
            Object object9 = object4 != null && (object4 = ((Cover)object4).getAverageHueLight()) != null ? object4 : string2;
            object4 = ((Subject)object).getDurationSeconds();
            if (object4 != null) {
                n10 = (Integer)object4;
            } else {
                n10 = 0;
                object4 = null;
            }
            int n11 = n10;
            object4 = ((Subject)object).getSubjectType();
            int n12 = object4 != null ? (n10 = ((Integer)object4).intValue()) : n9;
            String string3 = ((Subject)object).getOps();
            String string4 = ((Subject)object).getTitle();
            object4 = object;
            Integer n13 = n12;
            int n14 = 32832;
            n12 = 0;
            string2 = null;
            String string5 = "subjectdetail";
            object = new go.a((String)object2, (PlayMimeType)((Object)object3), l8, 0, 0, (String)object5, null, (String)object6, string5, list2, (String)object7, (String)object8, (String)object9, n11, n13, false, string4, string3, n14, null);
            object4 = movieDetailFragment.c;
            ((go.a)object).A((Subject)object4);
            object4 = lg.a.a;
            object2 = movieDetailFragment.s;
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("playTrailer  addDataSource:");
            ((StringBuilder)object3).append(object);
            String string6 = "  playerControl:";
            ((StringBuilder)object3).append(string6);
            ((StringBuilder)object3).append(object2);
            object2 = ((StringBuilder)object3).toString();
            object3 = "movie_detail";
            ((a$a)object4).c((String)object3, (String)object2, n9 != 0);
            fo.a a9 = movieDetailFragment.s;
            if (a9 != null) {
                a9.setDataSource((go.a)object);
            }
        }
    }

    public static /* synthetic */ Unit B0(MovieDetailFragment movieDetailFragment, Pair pair) {
        return MovieDetailFragment.p1(movieDetailFragment, pair);
    }

    private static final IPublishApi B1() {
        Object[] objectArray = new Object[]{};
        return (IPublishApi)TheRouter.d(IPublishApi.class, objectArray);
    }

    public static /* synthetic */ void C0(MovieDetailFragment movieDetailFragment, MemberGuideBannerView memberGuideBannerView, View view) {
        MovieDetailFragment.U1(movieDetailFragment, memberGuideBannerView, view);
    }

    public static /* synthetic */ Unit D0(RestrictTipsDialog restrictTipsDialog, MovieDetailFragment movieDetailFragment, boolean bl) {
        return MovieDetailFragment.m1(restrictTipsDialog, movieDetailFragment, bl);
    }

    private final void D1(long l8) {
        long l9 = this.B;
        long l10 = 0L;
        long l11 = l9 - l10;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 == false) {
            return;
        }
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string2 = this.g;
        if (string2 == null) {
            string2 = "";
        }
        hashMap.put("subject_id", string2);
        long l13 = this.H;
        long l14 = this.B;
        string2 = String.valueOf(l13 - l14);
        hashMap.put("t_view_created_start", string2);
        l13 = this.I;
        l14 = this.B;
        string2 = String.valueOf(l13 - l14);
        hashMap.put("t_view_created_end", string2);
        l13 = this.C;
        l14 = this.B;
        string2 = String.valueOf(l13 - l14);
        hashMap.put("t_request", string2);
        l13 = this.D;
        l14 = this.B;
        string2 = String.valueOf(l13 - l14);
        hashMap.put("t_callback", string2);
        l13 = this.E;
        l14 = this.B;
        string2 = String.valueOf(l13 - l14);
        hashMap.put("t_init_start", string2);
        l13 = this.F;
        l14 = this.B;
        string2 = String.valueOf(l13 - l14);
        hashMap.put("t_init_done", string2);
        l13 = this.G;
        l14 = this.B;
        string2 = String.valueOf(l13 - l14);
        hashMap.put("t_add_view", string2);
        l13 = this.B;
        String string3 = String.valueOf(l8 - l13);
        hashMap.put("t_layout_done", string3);
        hj.i.a.s("subjectdetail", "app_perf", hashMap);
    }

    public static /* synthetic */ Unit E0(MovieDetailFragment movieDetailFragment, Integer n8) {
        return MovieDetailFragment.r1(movieDetailFragment, n8);
    }

    private final void E1(boolean bl, String string2, String string3, boolean bl2) {
        if (bl) {
            Object object;
            Object object2 = (cn.h)this.getMViewBinding();
            boolean bl3 = false;
            if (object2 != null && (object2 = ((cn.h)object2).i) != null && (object = ((View)object2).getContext()) != null) {
                int n8;
                int n9;
                Object object3 = new Object[]{};
                object3 = object2 = TheRouter.d(IPremiumApi.class, (Object[])object3);
                object3 = (IPremiumApi)object2;
                object2 = null;
                if (object3 != null) {
                    w w8 = new w(this);
                    x x8 = new x();
                    MemberSource memberSource = MemberSource.SOURCE_LANDSCAPE_PLAY;
                    String string4 = this.g;
                    int n10 = 32;
                    n9 = 0;
                    String string5 = "subjectdetail";
                    object3 = IPremiumApi$a.a((IPremiumApi)object3, (Context)object, 0, w8, x8, memberSource, null, string5, string3, string2, string4, n10, null);
                } else {
                    object3 = null;
                }
                if (object3 != null && (object = (cn.h)this.getMViewBinding()) != null && (object = ((cn.h)object).i) != null && (n8 = ((ViewGroup)object).indexOfChild((View)object3)) == (n9 = -1)) {
                    object = ((View)object3).getParent();
                    n9 = object instanceof ViewGroup;
                    if (n9 != 0) {
                        object2 = object;
                        object2 = (ViewGroup)object;
                    }
                    if (object2 != null) {
                        ((ViewGroup)object2).removeView((View)object3);
                    }
                    if ((object2 = (cn.h)this.getMViewBinding()) != null && (object2 = ((cn.h)object2).i) != null) {
                        ((ViewGroup)object2).addView((View)object3);
                    }
                }
            }
            if ((object2 = (cn.h)this.getMViewBinding()) != null && (object2 = ((cn.h)object2).i) != null) {
                ((View)object2).setVisibility(0);
            }
        } else {
            Object object = (cn.h)this.getMViewBinding();
            if (object != null && (object = ((cn.h)object).i) != null) {
                int n11 = 8;
                ((View)object).setVisibility(n11);
            }
        }
    }

    public static /* synthetic */ Unit F0() {
        return MovieDetailFragment.H1();
    }

    static /* synthetic */ void F1(MovieDetailFragment movieDetailFragment, boolean bl, String string2, String string3, boolean bl2, int n8, Object object) {
        if ((n8 &= 8) != 0) {
            bl2 = false;
        }
        movieDetailFragment.E1(bl, string2, string3, bl2);
    }

    public static /* synthetic */ void G0(MovieDetailFragment movieDetailFragment, View view) {
        MovieDetailFragment.j1(movieDetailFragment, view);
    }

    private static final Unit G1(MovieDetailFragment object) {
        if ((object = (cn.h)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((cn.h)object).i) != null) {
            int n8 = 8;
            ((View)object).setVisibility(n8);
        }
        return Unit.a;
    }

    public static final /* synthetic */ Function0 H0(MovieDetailFragment movieDetailFragment) {
        return movieDetailFragment.A;
    }

    private static final Unit H1() {
        return Unit.a;
    }

    public static final /* synthetic */ e I0(MovieDetailFragment movieDetailFragment) {
        return movieDetailFragment.b;
    }

    private final void I1() {
        Subject subject = this.c;
        if (subject != null) {
            View.OnClickListener onClickListener;
            Object object = (cn.h)this.getMViewBinding();
            if (object != null && (object = ((cn.h)object).m) != null) {
                onClickListener = new r(this, subject);
                ((View)object).setOnClickListener(onClickListener);
            }
            if ((object = (cn.h)this.getMViewBinding()) != null && (object = ((cn.h)object).t) != null) {
                onClickListener = new s(this, subject);
                ((View)object).setOnClickListener(onClickListener);
            }
        }
    }

    public static final /* synthetic */ View J0(MovieDetailFragment movieDetailFragment) {
        return movieDetailFragment.u;
    }

    private static final void J1(MovieDetailFragment movieDetailFragment, Subject subject, View view) {
        IPublishApi iPublishApi = movieDetailFragment.a1();
        if (iPublishApi != null) {
            String string2;
            String string3;
            Object object;
            Context context = view.getContext();
            Intrinsics.g(context, "getContext(...)");
            Object object2 = movieDetailFragment;
            object2 = movieDetailFragment.g;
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

    public static final /* synthetic */ fo.a K0(MovieDetailFragment movieDetailFragment) {
        return movieDetailFragment.s;
    }

    private static final void K1(MovieDetailFragment movieDetailFragment, Subject subject, View view) {
        IPublishApi iPublishApi = movieDetailFragment.a1();
        if (iPublishApi != null) {
            String string2;
            String string3;
            Object object;
            Context context = view.getContext();
            Intrinsics.g(context, "getContext(...)");
            Object object2 = movieDetailFragment;
            object2 = movieDetailFragment.g;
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

    public static final /* synthetic */ void L0(MovieDetailFragment movieDetailFragment, LongVodUiType longVodUiType) {
        movieDetailFragment.y1(longVodUiType);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void L1(Subject subject) {
        Object object;
        int n8;
        int n9;
        Object object2;
        int n10;
        Object object3;
        MovieDetailFragment movieDetailFragment;
        block22: {
            int n11;
            Object object4;
            movieDetailFragment = this;
            object3 = this.J;
            if (object3 != null) return;
            if (subject == null) return;
            object3 = subject.getResourceDetector();
            n10 = 0;
            object2 = null;
            if (object3 != null) {
                object4 = object3 = ((ResourceDetectors)object3).getDownloadUrl();
            } else {
                n11 = 0;
                object4 = null;
            }
            object3 = subject.getSubjectType();
            SubjectType subjectType = SubjectType.MUSIC;
            n9 = subjectType.getValue();
            if (object3 == null || (n8 = ((Integer)object3).intValue()) != n9 || object4 == null || (n8 = object4.length()) == 0) {
                object3 = subject.getSubjectType();
                object = SubjectType.EDUCATION;
                int n12 = ((SubjectType)((Object)object)).getValue();
                if (object3 != null && (n8 = ((Integer)object3).intValue()) == n12) {
                    n8 = movieDetailFragment.p ? 1 : 0;
                    if (n8 == 0) return;
                    object3 = (DownloadListBean)this.Z0().y().f();
                    if (object3 != null && (object3 = ((DownloadListBean)object3).getItems()) != null) {
                        object3 = (DownloadItem)CollectionsKt.k0((List)object3);
                    } else {
                        n8 = 0;
                        object3 = null;
                    }
                    if (object3 == null) {
                        object3 = subject.getTrailer();
                        if (object3 != null) {
                            movieDetailFragment.A1((Trailer)object3);
                            return;
                        }
                        object3 = subject.getStills();
                        if (object3 == null) {
                            object3 = subject.getCover();
                        }
                        if (object3 == null) return;
                        object = StillsFragment.a;
                        object3 = ((StillsFragment$a)object).a((Cover)object3);
                        break block22;
                    } else {
                        Trailer trailer;
                        n11 = 31;
                        Object var23_33 = null;
                        Object var13_16 = null;
                        Object var14_18 = null;
                        Object var15_20 = null;
                        Object var18_23 = null;
                        Object var19_25 = null;
                        Serializable serializable = trailer;
                        trailer = new Trailer(0, null, null, null, null, n11, null);
                        serializable = subject.getStills();
                        if (serializable == null) {
                            serializable = subject.getCover();
                        }
                        trailer.setCover((Cover)serializable);
                        n9 = ((SubjectType)((Object)object)).getValue();
                        trailer.setSubjectType(n9);
                        object = subject.getSubjectId();
                        trailer.setSubjectId((String)object);
                        Integer n13 = 0;
                        serializable = ((DownloadItem)object3).getDuration();
                        if (serializable != null) {
                            long l8 = (Long)serializable;
                            n10 = (int)l8;
                            object2 = n10;
                        }
                        Object object5 = object2;
                        Integer n14 = 0;
                        Integer n15 = 0;
                        Long l9 = ((DownloadItem)object3).getSize();
                        Integer n16 = 0;
                        String string2 = ((DownloadItem)object3).getUrl();
                        Integer n17 = 0;
                        Object object6 = object;
                        object = new PreVideoAddress(n13, null, (Integer)object2, n14, n15, l9, n16, string2, null, n17);
                        trailer.setVideoAddress((PreVideoAddress)object);
                        movieDetailFragment.A1(trailer);
                        return;
                    }
                }
                object3 = subject.getTrailer();
                if (object3 != null) {
                    movieDetailFragment.A1((Trailer)object3);
                    return;
                }
                object3 = subject.getStills();
                if (object3 == null) {
                    object3 = subject.getCover();
                }
                if (object3 == null) return;
                object = StillsFragment.a;
                object3 = ((StillsFragment$a)object).a((Cover)object3);
            } else {
                PreVideoAddress preVideoAddress;
                object3 = 0;
                object = subject.getDurationSeconds();
                if (object != null) {
                    n9 = (Integer)object;
                } else {
                    n9 = 0;
                    object = null;
                }
                Integer n18 = n9;
                Integer n19 = 0;
                Integer n20 = 0;
                long l10 = 0L;
                Long l11 = l10;
                Integer n21 = 0;
                Integer n22 = 0;
                boolean bl = false;
                Object var22_30 = null;
                String string3 = "";
                object = preVideoAddress;
                preVideoAddress = new PreVideoAddress((Integer)object3, null, n18, n19, n20, l11, n21, (String)object4, string3, n22);
                object3 = subject.getStills();
                if (object3 == null) {
                    object3 = subject.getCover();
                }
                Object object7 = object3;
                int n23 = subjectType.getValue();
                int n24 = 24;
                Object var27_38 = null;
                Object var28_40 = null;
                Object var29_42 = null;
                Object object8 = object3;
                object3 = new Trailer(n23, preVideoAddress, (Cover)object7, null, null, n24, null);
                object = subject.getSubjectId();
                ((Trailer)object3).setSubjectId((String)object);
                object = subject.getTitle();
                ((Trailer)object3).setMusicName((String)object);
                movieDetailFragment.A1((Trailer)object3);
                return;
            }
        }
        if (object3 == null) return;
        movieDetailFragment.J = object3;
        object3 = (cn.h)this.getMViewBinding();
        if (object3 == null) return;
        n8 = com.transsion.core.utils.e.f();
        object = (cn.h)this.getMViewBinding();
        if (object != null && (object = ((cn.h)object).h) != null) {
            object2 = ((View)object).getLayoutParams();
        }
        if (object2 == null) {
            n9 = n8 * 9 / 16;
            object2 = new ConstraintLayout$b(n8, n9);
        } else {
            ((ViewGroup.LayoutParams)object2).height = n8 = n8 * 9 / 16;
        }
        object3 = (cn.h)this.getMViewBinding();
        if (object3 != null && (object3 = ((cn.h)object3).h) != null) {
            ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object2);
        }
        object3 = this.getChildFragmentManager();
        Intrinsics.g(object3, "getChildFragmentManager(...)");
        object3 = ((FragmentManager)object3).p();
        object2 = "beginTransaction()";
        Intrinsics.g(object3, (String)object2);
        n10 = R$id.fl_player;
        object = movieDetailFragment.J;
        Intrinsics.e(object);
        ((androidx.fragment.app.w)object3).s(n10, (Fragment)object);
        ((androidx.fragment.app.w)object3).j();
    }

    public static final /* synthetic */ void M0(MovieDetailFragment movieDetailFragment, go.a a9) {
        movieDetailFragment.z1(a9);
    }

    private final boolean M1(FloatActionType enum_) {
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
        i i8 = null;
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
            object2 = this.W0();
            if (object2 != null) {
                Object object4;
                int n12;
                object3 = "VideoFloat-pip";
                if (enum_ != object && !(n12 = (object4 = ((a)object2).f()).isPlaying())) {
                    lg.a.a.c((String)object3, "movie \u89c6\u9891\u6682\u505c\uff0c\u65e0\u9700\u89e6\u53d1\u753b\u4e2d\u753b", n9 != 0);
                    return false;
                }
                object4 = ox.e.a;
                Object object5 = ((e$a)object4).b();
                int n13 = object5.c();
                if (n13) {
                    object = lg.a.a;
                    object5 = "movie \u5f53\u524d\u53ef\u7528\u753b\u4e2d\u753b\uff0c\u4f7f\u7528\u753b\u4e2d\u753b\u64ad\u653e";
                    ((a$a)object).c((String)object3, (String)object5, n9 != 0);
                    n8 = Build.VERSION.SDK_INT;
                    n11 = 31;
                    if (n8 >= n11 && enum_ == (object = FloatActionType.HOME)) {
                        object = (cn.h)this.getMViewBinding();
                        if (object != null && (object = ((cn.h)object).b()) != null) {
                            i8 = new i(fragmentActivity, (a)object2, (FloatActionType)enum_, this);
                            long l8 = 1000L;
                            ((View)object).postDelayed(i8, l8);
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
                t t8 = new t(fragmentActivity);
                MovieDetailFragment$e movieDetailFragment$e = new MovieDetailFragment$e();
                object3.g(fragmentActivity, (a)object2, n12 != 0, n13 != 0, t8, movieDetailFragment$e);
            }
        }
        return false;
    }

    public static final /* synthetic */ void N0(MovieDetailFragment movieDetailFragment, long l8) {
        movieDetailFragment.D1(l8);
    }

    private static final void N1(FragmentActivity fragmentActivity, a a9, FloatActionType floatActionType, MovieDetailFragment object) {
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

    public static final /* synthetic */ void O0(MovieDetailFragment movieDetailFragment, LongVodUiType longVodUiType) {
        movieDetailFragment.z = longVodUiType;
    }

    private static final Unit O1(FragmentActivity fragmentActivity, boolean bl) {
        if (bl && fragmentActivity != null) {
            fragmentActivity.finish();
        }
        return Unit.a;
    }

    public static final /* synthetic */ boolean P0(MovieDetailFragment movieDetailFragment, FloatActionType floatActionType) {
        return movieDetailFragment.M1(floatActionType);
    }

    private final void P1() {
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
        if ((object = (cn.h)this.getMViewBinding()) != null && (object = ((cn.h)object).k) != null) {
            jg.c.k((View)object);
        }
        if ((object = (cn.h)this.getMViewBinding()) != null && (object = ((cn.h)object).k) != null) {
            ((ViewGroup)object).removeAllViews();
        }
        n8 = -1;
        object = new FrameLayout.LayoutParams(n8, n8);
        object2 = (cn.h)this.getMViewBinding();
        if (object2 != null && (object2 = ((cn.h)object2).k) != null) {
            view = this.u;
            ((ViewGroup)object2).addView(view, (ViewGroup.LayoutParams)object);
        }
    }

    private final boolean Q0() {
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

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private final void Q1() {
        void var2_8;
        int n8;
        Integer n9;
        Object object = this.s;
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
            LongVodPageType longVodPageType = LongVodPageType.TRAILER;
        }
        void var6_17 = var2_8;
        cn.h h9 = (cn.h)this.getMViewBinding();
        if (h9 != null) {
            boolean bl;
            long l8;
            this.E = l8 = SystemClock.elapsedRealtime();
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
            FrameLayout frameLayout2 = h9.g;
            LinearLayoutCompat linearLayoutCompat = h9.n.f;
            int n11 = 96;
            String string3 = "subjectdetail";
            object2 = longVodPlayerView;
            fo.a$a.a(longVodPlayerView, string3, (LongVodPageType)var6_17, string2, frameLayout2, linearLayoutCompat, null, null, n11, null);
            object = this.c;
            if (object != null) {
                object = ((Subject)object).getGenre();
            } else {
                bl = false;
                object = null;
            }
            longVodPlayerView.initAdHelper((String)object);
            object = (cn.h)this.getMViewBinding();
            if (object != null) {
                frameLayout = ((cn.h)object).i;
            }
            longVodPlayerView.setPortraitPremiumView(frameLayout);
            bl = true;
            longVodPlayerView.setFeedBackVisible(bl);
            this.F = l8 = SystemClock.elapsedRealtime();
            this.s = longVodPlayerView;
            this.G = l8 = SystemClock.elapsedRealtime();
            h9.h.addView(longVodPlayerView);
            object = longVodPlayerView.getViewTreeObserver();
            MovieDetailFragment$f movieDetailFragment$f = new MovieDetailFragment$f(longVodPlayerView, this);
            ((ViewTreeObserver)object).addOnGlobalLayoutListener(movieDetailFragment$f);
        }
        if ((object = this.c) != null) {
            this.l1((Subject)object);
        }
        if ((object = this.s) != null) {
            MovieDetailFragment$g movieDetailFragment$g = new MovieDetailFragment$g(this);
            object.setCallback(movieDetailFragment$g);
        }
    }

    private final void R0() {
        int n8;
        Object object;
        int n9 = this.t1();
        if (n9 != 0 && ((object = this.c) == null || (n9 = ((Subject)object).isFamilyModeIntercept()) != (n8 = 1))) {
            DownloadView downloadView;
            Object object2;
            float f9;
            object = (cn.h)this.getMViewBinding();
            if (object != null) {
                object = ((cn.h)object).d;
            } else {
                n9 = 0;
                f9 = 0.0f;
                object = null;
            }
            this.a = object;
            if (object != null) {
                object2 = "subjectdetail";
                ((DownloadView)object).setPageFrom((String)object2);
            }
            if ((downloadView = this.a) != null) {
                n9 = com.transsion.core.utils.e.g(16.0f);
                f9 = n9;
                Float f10 = Float.valueOf(f9);
                int n10 = 5;
                DownloadView.setAttrs$default(downloadView, null, f10, null, n10, null);
            }
            if ((object = this.a) != null) {
                object2 = new n(this);
                ((View)object).setOnClickListener((View.OnClickListener)object2);
            }
        }
    }

    private final void R1() {
        int n8 = R$id.subjectDetailLayout;
        Subject subject = this.c;
        String string2 = this.k;
        g g9 = new g(this, n8, subject, "subjectdetail", string2, false, false, 96, null);
    }

    private static final void S0(MovieDetailFragment movieDetailFragment, View object) {
        object = movieDetailFragment.c;
        if (object != null && (object = ((Subject)object).getResourceDetector()) != null && (object = ((ResourceDetectors)object).getResolutionList()) != null) {
            object = (Collection)object;
            int n8 = object.isEmpty();
            int n9 = 1;
            if ((n8 ^= n9) == n9) {
                object = movieDetailFragment.c;
                if (object != null && (object = ((Subject)object).getResourceDetector()) != null && (object = ((ResourceDetectors)object).getResolutionList()) != null) {
                    n8 = object.size();
                    object = n8;
                } else {
                    n8 = 0;
                    object = null;
                }
                Intrinsics.e(object);
                n8 = (Integer)object;
                if (n8 > n9 && (object = movieDetailFragment.c) != null && (object = ((Subject)object).getResourceDetector()) != null) {
                    Integer n10 = n9;
                    ((ResourceDetectors)object).setType(n10);
                }
            }
        }
        movieDetailFragment.U0();
    }

    private final void S1(Subject object) {
        Object object2 = this.L;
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
        this.L = object2;
        object2 = ti.n.a.b();
        this.K = object2;
        object2 = com.transsion.postdetail.util.h.a;
        boolean bl = ((com.transsion.postdetail.util.h)object2).a((Subject)object);
        if (bl) {
            object = (cn.h)this.getMViewBinding();
            n8 = 0;
            object2 = null;
            if (object != null && (object = ((cn.h)object).j) != null) {
                ((View)object).setVisibility(0);
            }
            if ((object = (cn.h)this.getMViewBinding()) != null && (object = ((cn.h)object).j) != null) {
                boolean bl2;
                Object object4;
                Object object5;
                boolean bl3;
                Object[] objectArray;
                Object object6 = new u(this, (MemberGuideBannerView)object);
                ((MemberGuideBannerView)object).setRefreshMemberInfo((Function0)object6);
                object6 = this.c;
                if (object6 != null) {
                    object6 = ((Subject)object6).getSubjectId();
                    objectArray = object6;
                } else {
                    objectArray = null;
                }
                String string2 = this.K;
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
                MemberGuideBannerView.setMemberInfo$default((MemberGuideBannerView)object, "subjectdetail", string3, string2, (String)objectArray, false, (Boolean)object5, (Integer)object8, (Boolean)object4, n9, null);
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
                object2 = new v(this, (MemberGuideBannerView)object);
                ((MemberGuideBannerView)object).setBtnClickListener((View.OnClickListener)object2);
            }
        } else {
            object = (cn.h)this.getMViewBinding();
            if (object != null && (object = ((cn.h)object).j) != null) {
                n8 = 8;
                ((View)object).setVisibility(n8);
            }
        }
    }

    private final void T0() {
        Object object = (cn.h)this.getMViewBinding();
        if (object != null && (object = ((cn.h)object).b) != null && (object = ((View)object).getViewTreeObserver()) != null) {
            MovieDetailFragment$b movieDetailFragment$b = new MovieDetailFragment$b(this);
            ((ViewTreeObserver)object).addOnGlobalLayoutListener(movieDetailFragment$b);
        }
    }

    private static final Unit T1(MovieDetailFragment object, MemberGuideBannerView memberGuideBannerView) {
        Object object2;
        Object[] objectArray;
        Object object3 = ((MovieDetailFragment)object).c;
        Boolean bl = null;
        if (object3 != null) {
            object3 = ((Subject)object3).getSubjectId();
            objectArray = object3;
        } else {
            objectArray = null;
        }
        String string2 = ((MovieDetailFragment)object).K;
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
        memberGuideBannerView.setMemberInfo("subjectdetail", "video_detail/vip_banner", string2, (String)objectArray, true, (Boolean)object2, (Integer)object5, bl);
        return Unit.a;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private final void U0() {
        void var3_11;
        void var3_5;
        Object object;
        int n8;
        Object object2;
        MovieDetailFragment movieDetailFragment = this;
        Object object3 = this.getContext();
        if (object3 == null) {
            return;
        }
        this.V0();
        object3 = this.c;
        String string2 = "";
        if (object3 != null && (object3 = ((Subject)object3).getResourceDetectors()) != null) {
            object2 = object3;
            object2 = (Collection)object3;
            n8 = object2.isEmpty();
            if (n8 == 0) {
                n8 = 0;
                object2 = null;
                object = ((ResourceDetectors)object3.get(0)).getResourceLink();
                if (object != null) {
                    Object object4 = object;
                }
                object = (ResourceDetectors)object3.get(0);
                ((ResourceDetectors)object).getResourceId();
                object3 = (ResourceDetectors)object3.get(0);
                ((ResourceDetectors)object3).isMultiResolution();
            }
        }
        String string3 = var3_5;
        object3 = movieDetailFragment.c;
        Object var3_6 = null;
        object2 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
        if (object3 != null) {
            int n9;
            object3 = ((Subject)object3).getSubjectType();
            object = SubjectType.SHORT_TV;
            int n10 = ((SubjectType)((Object)object)).getValue();
            if (object3 != null && (n9 = ((Integer)object3).intValue()) == n10) {
                void var3_8;
                object = DownloadManagerApi.j.a();
                object3 = this.getContext();
                Intrinsics.f(object3, (String)object2);
                Object object5 = object3;
                object5 = (FragmentActivity)object3;
                object3 = movieDetailFragment.i;
                if (object3 != null && (n9 = object3.length()) != 0) {
                    String string4 = movieDetailFragment.i;
                } else {
                    object3 = movieDetailFragment.c;
                    if (object3 != null) {
                        String string5 = ((Subject)object3).getOps();
                    }
                }
                Subject subject = movieDetailFragment.c;
                int n11 = 384;
                String string6 = "subjectdetail";
                String string7 = "";
                string3 = "download_subject";
                boolean bl = true;
                DownloadManagerApi.e0((DownloadManagerApi)object, (FragmentActivity)object5, string6, string7, (String)var3_8, string3, bl, subject, null, null, n11, null);
                return;
            }
        }
        object3 = DownloadManagerApi.j.a();
        object = this.getContext();
        Intrinsics.f(object, (String)object2);
        object = (FragmentActivity)object;
        Subject subject = movieDetailFragment.c;
        object2 = movieDetailFragment.i;
        if (object2 != null && (n8 = object2.length()) != 0) {
            String string8 = movieDetailFragment.i;
        } else {
            object2 = movieDetailFragment.c;
            if (object2 != null) {
                String string9 = ((Subject)object2).getOps();
            }
        }
        String string10 = movieDetailFragment.k;
        int n12 = movieDetailFragment.q;
        int n13 = 832;
        String string11 = "subjectdetail";
        String string12 = "";
        boolean bl = false;
        object2 = object3;
        DownloadManagerApi.N((DownloadManagerApi)object3, (FragmentActivity)object, subject, string11, string12, (String)var3_11, string3, null, string10, null, false, n12, false, n13, null);
    }

    private static final void U1(MovieDetailFragment movieDetailFragment, MemberGuideBannerView memberGuideBannerView, View view) {
        Object object;
        fo.a a9 = movieDetailFragment.s;
        if (a9 != null && (object = a9.getPlaybackInterceptionManager()) != null) {
            String string2 = movieDetailFragment.K;
            int n8 = 8;
            boolean bl = true;
            String string3 = "video_detail/vip_banner";
            PlaybackInterceptionManager.X((PlaybackInterceptionManager)object, bl, string3, string2, false, n8, null);
        } else {
            String string4 = movieDetailFragment.K;
            int n9 = 8;
            boolean bl = true;
            object = "video_detail/vip_banner";
            Object var8_9 = null;
            MovieDetailFragment.F1(movieDetailFragment, bl, (String)object, string4, false, n9, null);
        }
    }

    private final void V0() {
        boolean bl;
        this.t = bl = true;
        Object object = (cn.h)this.getMViewBinding();
        if (object != null && (object = ((cn.h)object).b) != null) {
            jg.c.g((View)object);
        }
    }

    private final void V1() {
        Object object;
        int n8 = this.Q0();
        if (n8 != 0 && (object = this.a) != null && (n8 = ((View)object).getVisibility()) == 0 && (object = this.a) != null && (n8 = ((DownloadView)object).getShowType()) == 0) {
            object = (cn.h)this.getMViewBinding();
            if (object != null && (object = ((cn.h)object).b) != null) {
                jg.c.k((View)object);
            }
            this.T0();
        } else {
            object = (cn.h)this.getMViewBinding();
            if (object != null && (object = ((cn.h)object).b) != null) {
                jg.c.g((View)object);
            }
        }
    }

    private final a W0() {
        Object object = this.s;
        Object object2 = null;
        Object object3 = object != null ? (object = object.getPlayer()) : null;
        object = this.s;
        Object object4 = object != null ? (object = object.getPlayerView()) : null;
        if (object4 != null && object3 != null) {
            object = lg.a.a;
            Object object5 = this.c;
            if (object5 != null) {
                object2 = ((Subject)object5).getTitle();
            }
            object5 = new StringBuilder();
            ((StringBuilder)object5).append("trailer--showFloat, title:");
            ((StringBuilder)object5).append((String)object2);
            object2 = ((StringBuilder)object5).toString();
            boolean bl = true;
            String string2 = "VideoFloat";
            ((a$a)object).c(string2, (String)object2, bl);
            FloatPlayType floatPlayType = FloatPlayType.TRAILER;
            object2 = this.c;
            if (object2 == null || (object2 = ((Subject)object2).getSubjectId()) == null) {
                object2 = "";
            }
            object5 = object;
            object = new a((ORPlayerView)object4, (com.transsion.player.orplayer.g)object3, null, floatPlayType, (String)object2, 0, 0, "", "subjectdetail");
            return object;
        }
        return null;
    }

    private final void W1(int n8) {
        Object object;
        Object object2;
        Object object3 = this.a;
        if (object3 != null) {
            ((View)object3).setVisibility(n8);
        }
        if ((object2 = this.c) != null && (object2 = ((Subject)object2).getResourceDetectors()) != null) {
            object3 = object2;
            object3 = (Collection)object2;
            boolean bl = object3.isEmpty();
            if (!bl) {
                bl = false;
                object3 = null;
                object = (ResourceDetectors)object2.get(0);
                ((ResourceDetectors)object).getResourceId();
                object2 = (ResourceDetectors)object2.get(0);
                ((ResourceDetectors)object2).isMultiResolution();
            }
        }
        if ((object2 = this.c) != null && (object2 = ((Subject)object2).getResourceDetector()) != null) {
            ((ResourceDetectors)object2).getResourceId();
            ((ResourceDetectors)object2).isMultiResolution();
        }
        if ((object2 = this.getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
            object3 = "show_type";
            object = "download_subject";
            object2 = ((HashMap)object2).put(object3, object);
        }
        this.V1();
    }

    private static final void X0(MovieDetailFragment movieDetailFragment, View view) {
        movieDetailFragment.requireActivity().finish();
    }

    static /* synthetic */ void X1(MovieDetailFragment movieDetailFragment, int n8, int n9, Object object) {
        if ((n9 &= 1) != 0) {
            n8 = 0;
        }
        movieDetailFragment.W1(n8);
    }

    private final IMemberApi Y0() {
        return (IMemberApi)this.x.getValue();
    }

    private final void Y1(Subject object) {
        Object object2;
        Object object3;
        this.c = object;
        int n8 = this.v;
        int n9 = 1;
        if (n8 == 0) {
            this.h1();
            this.x1(n9 != 0);
        }
        if ((object3 = this.c) != null) {
            object3 = ((Subject)object3).getOps();
        } else {
            n8 = 0;
            object3 = null;
        }
        if ((object3 == null || (n8 = object3.length()) == 0) && (object3 = this.c) != null) {
            object2 = this.i;
            ((Subject)object3).setOps((String)object2);
        }
        if ((object3 = this.c) != null && (n8 = (int)(((Subject)object3).isFamilyModeIntercept() ? 1 : 0)) == n9) {
            object3 = (cn.h)this.getMViewBinding();
            if (object3 != null && (object3 = ((cn.h)object3).h) != null) {
                object2 = ((View)object3).getLayoutParams();
                if (object2 != null) {
                    int n10;
                    object2 = (ConstraintLayout$b)object2;
                    ((ViewGroup.MarginLayoutParams)object2).height = n10 = dk.a.b(48);
                    ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object2);
                } else {
                    object = new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    throw object;
                }
            }
            if ((object3 = (cn.h)this.getMViewBinding()) != null && (object3 = ((cn.h)object3).u) != null) {
                jg.c.g((View)object3);
            }
            if ((object3 = (cn.h)this.getMViewBinding()) != null && (object3 = ((cn.h)object3).v) != null) {
                int n11 = R$color.bg_01;
                ((View)object3).setBackgroundResource(n11);
            }
        } else {
            object3 = this.c;
            this.L1((Subject)object3);
        }
        this.S1((Subject)object);
        object = this.a;
        n8 = 0;
        object3 = null;
        if (object == null) {
            this.R0();
            MovieDetailFragment.X1(this, 0, n9, null);
        }
        this.f1();
        this.k1();
        boolean bl = this.l;
        if (bl) {
            this.l = false;
            object = this.a;
            if (object != null) {
                object3 = new m(this);
                ((View)object).post((Runnable)object3);
            }
        }
        this.I1();
    }

    private final MovieDetailViewModel Z0() {
        return (MovieDetailViewModel)this.d.getValue();
    }

    private static final void Z1(MovieDetailFragment movieDetailFragment) {
        movieDetailFragment.U0();
    }

    private final IPublishApi a1() {
        return (IPublishApi)this.f.getValue();
    }

    private final List c1(Trailer object) {
        go.c c9;
        ArrayList<go.c> arrayList = new ArrayList<go.c>();
        PlayMimeType playMimeType = PlayMimeType.DEFAULT;
        Object object2 = ((Trailer)object).getVideoAddress();
        Object object3 = "";
        Object object4 = object2 != null && (object2 = ((PreVideoAddress)object2).getVideoId()) != null ? object2 : object3;
        object2 = ((Trailer)object).getVideoAddress();
        Object object5 = object2 != null && (object2 = ((PreVideoAddress)object2).getUrl()) != null ? object2 : object3;
        object2 = ((Trailer)object).getVideoAddress();
        Object object6 = object2 != null && (object2 = ((PreVideoAddress)object2).getSize()) != null && (object2 = ((Long)object2).toString()) != null ? object2 : object3;
        object = ((Trailer)object).getVideoAddress();
        Object object7 = object != null && (object = ((PreVideoAddress)object).getDuration()) != null && (object = ((Integer)object).toString()) != null ? object : object3;
        object2 = c9;
        object3 = object4;
        object4 = object5;
        object5 = "";
        c9 = new go.c(playMimeType, (String)object3, (String)object4, (String)object5, (String)object6, (String)object7, "", null, 128, null);
        arrayList.add(c9);
        return arrayList;
    }

    private final void d1() {
        Object object = (cn.h)this.getMViewBinding();
        if (object != null && (object = ((cn.h)object).b) != null) {
            b0 b02 = new b0(this);
            ((View)object).setOnClickListener(b02);
        }
    }

    private static final void e1(MovieDetailFragment movieDetailFragment, View view) {
        a$a.f(lg.a.a, "movie_detail", "Click activity tip", false, 4, null);
        movieDetailFragment.t = true;
        Intrinsics.e(view);
        jg.c.g(view);
    }

    private final void f1() {
        e e9;
        Subject subject = this.c;
        Object object = (cn.h)this.getMViewBinding();
        Object object2 = object != null ? (object = ((cn.h)object).o) : null;
        object = (cn.h)this.getMViewBinding();
        Object object3 = object != null ? (object = ((cn.h)object).p) : null;
        p p8 = new p(this);
        object = e9;
        this.b = e9 = new e(this, subject, (MagicIndicator)object2, (ViewPager2)object3, "subjectdetail", false, false, p8, 96, null);
    }

    private static final Unit g1(MovieDetailFragment object, int n8) {
        DownloadView downloadView = ((MovieDetailFragment)object).a;
        int n9 = 8;
        int n10 = 1;
        if (downloadView != null && downloadView != null) {
            int n11 = n8 != n10 ? n10 : 0;
            n11 = n11 != 0 ? 0 : n9;
            downloadView.setVisibility(n11);
        }
        if ((object = (cn.h)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((cn.h)object).t) != null) {
            if (n8 != n10) {
                n10 = 0;
            }
            if (n10 != 0) {
                n9 = 0;
            }
            ((View)object).setVisibility(n9);
        }
        return Unit.a;
    }

    private final void h1() {
        int n8;
        int n9;
        MovieDetailFragment movieDetailFragment = this;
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
            object = movieDetailFragment.c;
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
                String string4 = "sub detail game initGameRes";
                a$a.f(a$a, string3, string4, false, n10, null);
                Context context = this.getContext();
                if (context == null) {
                    return;
                }
                object = new Object[]{};
                Object object4 = object3 = TheRouter.d(IGameResApi.class, object);
                object4 = (IGameResApi)object3;
                if (object4 != null) {
                    object3 = movieDetailFragment.c;
                    Object object5 = object3 != null && (object3 = ((Subject)object3).getGameInfo()) != null ? (object3 = ((SubjectGameInfo)object3).getGameInfoType()) : null;
                    Intrinsics.e(object5);
                    object3 = movieDetailFragment.c;
                    if (object3 != null && (object3 = ((Subject)object3).getGameInfo()) != null) {
                        object2 = ((SubjectGameInfo)object3).getItemId();
                    }
                    Intrinsics.e(object2);
                    object3 = new q(movieDetailFragment);
                    String string5 = "subjectdetail";
                    object4.a(context, string5, (GameInfoType)((Object)object5), (String)object2, (Function1)object3);
                }
                return;
            }
        }
        if ((object = movieDetailFragment.c) != null && (object = object.getGenre()) != null) {
            int n11;
            Object object6 = Locale.ROOT;
            object = object.toLowerCase((Locale)object6);
            object6 = "toLowerCase(...)";
            Intrinsics.g(object, (String)object6);
            if (object != null && (n8 = (int)(StringsKt.c0((CharSequence)object, (CharSequence)(object6 = "game"), false, n11 = 2, null) ? 1 : 0)) == n9) {
                object2 = lg.a.a;
                int n12 = 4;
                string2 = "GameResLoader";
                object6 = "sub detail,  game is null";
                n11 = 0;
                Object var9_11 = null;
                a$a.l((a$a)object2, string2, (String)object6, false, n12, null);
            }
        }
    }

    private static final Unit i1(MovieDetailFragment object, View object2) {
        ((MovieDetailFragment)object).u = object2;
        if (object2 == null) {
            object2 = (cn.h)((PageStatusFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((cn.h)object2).k) != null) {
                jg.c.g((View)object2);
            }
            if ((object = (cn.h)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((cn.h)object).k) != null) {
                ((ViewGroup)object).removeAllViews();
            }
        } else {
            ((MovieDetailFragment)object).P1();
        }
        return Unit.a;
    }

    public static /* synthetic */ void j0(MovieDetailFragment movieDetailFragment) {
        MovieDetailFragment.Z1(movieDetailFragment);
    }

    private static final void j1(MovieDetailFragment e9, View object) {
        object = ((MovieDetailFragment)e9).s;
        if (object != null) {
            object = FloatActionType.BACK;
            boolean bl = ((MovieDetailFragment)e9).M1((FloatActionType)((Object)object));
            if (!bl && (e9 = ((Fragment)e9).getActivity()) != null) {
                ((Activity)((Object)e9)).finish();
            }
        } else if ((e9 = ((Fragment)e9).getActivity()) != null) {
            ((Activity)((Object)e9)).finish();
        }
    }

    public static /* synthetic */ void k0(MovieDetailFragment movieDetailFragment, Subject subject, View view) {
        MovieDetailFragment.J1(movieDetailFragment, subject, view);
    }

    private final void k1() {
        int n8;
        int n9 = 1;
        Object object = this.getChildFragmentManager();
        Intrinsics.g(object, "getChildFragmentManager(...)");
        object = ((FragmentManager)object).p();
        Intrinsics.g(object, "beginTransaction()");
        Object object2 = this.c;
        Object object3 = "data_key_resource_detectors";
        if (object2 != null && (n8 = ((Subject)object2).isFamilyModeIntercept()) == n9) {
            object2 = new ResourceDetectorFamilyModeFragment();
            Subject subject = this.c;
            object3 = TuplesKt.a(object3, subject);
            Object object4 = new Pair[n9];
            boolean bl = false;
            subject = null;
            object4[0] = object3;
            object4 = androidx.core.os.d.b(object4);
            ((Fragment)object2).setArguments((Bundle)object4);
            n9 = R$id.resourceDetectorGroup;
            ((androidx.fragment.app.w)object).s(n9, (Fragment)object2);
        } else {
            n9 = this.t1();
            if (n9 != 0) {
                ResourceDetectorFragment resourceDetectorFragment = new ResourceDetectorFragment();
                object2 = new Bundle();
                Object object5 = this.c;
                ((Bundle)object2).putSerializable((String)object3, (Serializable)object5);
                object5 = this.i;
                ((BaseBundle)object2).putString("ops", (String)object5);
                int n10 = this.m;
                ((BaseBundle)object2).putBoolean("auto_play", n10 != 0);
                object5 = this.n;
                ((BaseBundle)object2).putString("auto_play_resource_id", (String)object5);
                object5 = this.k;
                ((BaseBundle)object2).putString("module_name", (String)object5);
                object3 = "season";
                n10 = this.q;
                ((BaseBundle)object2).putInt((String)object3, n10);
                resourceDetectorFragment.setArguments((Bundle)object2);
                n8 = R$id.resourceDetectorGroup;
                ((androidx.fragment.app.w)object).s(n8, resourceDetectorFragment);
            } else {
                ResourceDetectorEmptyFragment resourceDetectorEmptyFragment = new ResourceDetectorEmptyFragment();
                object2 = new Bundle();
                Subject subject = this.c;
                ((Bundle)object2).putSerializable((String)object3, subject);
                resourceDetectorEmptyFragment.setArguments((Bundle)object2);
                n8 = R$id.resourceDetectorGroup;
                ((androidx.fragment.app.w)object).s(n8, resourceDetectorEmptyFragment);
            }
        }
        ((androidx.fragment.app.w)object).j();
    }

    public static /* synthetic */ Unit l0(MovieDetailFragment movieDetailFragment, MemberGuideBannerView memberGuideBannerView) {
        return MovieDetailFragment.T1(movieDetailFragment, memberGuideBannerView);
    }

    private final void l1(Subject object) {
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
            object2 = this.s;
            if (object2 != null) {
                object2.onHandlePause();
            }
            object2 = sm.f.c.a();
            int n10 = 0;
            string2 = null;
            n9 = 2;
            String string3 = "sa_restrict_tips";
            String string4 = null;
            if ((object2 = sm.f.d((f)object2, string3, false, n9, null)) != null) {
                string4 = ((ConfigBean)object2).getValue();
            }
            if (string4 == null || (n8 = string4.length()) == 0) {
                object2 = Utils.a();
                n10 = R$string.movie_detail_restrict_tips;
                string4 = ((Context)object2).getString(n10);
            }
            object2 = RestrictTipsDialog.i;
            string2 = "subjectdetail";
            object = ((Subject)object).getSubjectId();
            object = ((RestrictTipsDialog$a)object2).a(string4, string2, (String)object);
            ((BaseDialog)object).l0(this, "RestrictTipsDialog");
            object2 = new o((RestrictTipsDialog)object, this);
            ((RestrictTipsDialog)object).y0((Function1)object2);
        }
    }

    public static /* synthetic */ void m0(MovieDetailFragment movieDetailFragment, View view) {
        MovieDetailFragment.S0(movieDetailFragment, view);
    }

    private static final Unit m1(RestrictTipsDialog object, MovieDetailFragment movieDetailFragment, boolean bl) {
        if (!bl) {
            if ((object = ((Fragment)object).getActivity()) != null) {
                ((Activity)object).finish();
            }
        } else {
            object = movieDetailFragment.s;
            if (object != null) {
                object.onHandlePlay();
            }
        }
        return Unit.a;
    }

    public static /* synthetic */ void n0(MovieDetailFragment movieDetailFragment, Subject subject, View view) {
        MovieDetailFragment.K1(movieDetailFragment, subject, view);
    }

    private final void n1() {
        Object object = (cn.h)this.getMViewBinding();
        if (object != null && (object = ((cn.h)object).b()) != null) {
            e0 e02 = new e0(this);
            ((View)object).post(e02);
        }
    }

    public static /* synthetic */ Unit o0(MovieDetailFragment movieDetailFragment, DubsInfo dubsInfo) {
        return MovieDetailFragment.s1(movieDetailFragment, dubsInfo);
    }

    private static final void o1(MovieDetailFragment object) {
        String string2;
        Object object2;
        FragmentActivity fragmentActivity = ((Fragment)object).getActivity();
        if (fragmentActivity != null && (object2 = ((MovieDetailFragment)object).c) != null && (string2 = ((Subject)object2).getSubjectId()) != null) {
            object2 = ox.b.a.c();
            Object object3 = ((MovieDetailFragment)object).c;
            Object object4 = object3 != null && (object3 = ((Subject)object3).getOps()) != null ? object3 : (object = ((MovieDetailFragment)object).i);
            object3 = null;
            String string3 = "subjectdetail";
            object2.e(fragmentActivity, string2, null, string3, (String)object4);
        }
    }

    public static /* synthetic */ void p0(FragmentActivity fragmentActivity, a a9, FloatActionType floatActionType, MovieDetailFragment movieDetailFragment) {
        MovieDetailFragment.N1(fragmentActivity, a9, floatActionType, movieDetailFragment);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit p1(MovieDetailFragment object, Pair object2) {
        long l8;
        ((MovieDetailFragment)object).D = l8 = SystemClock.elapsedRealtime();
        Object object3 = (Subject)((Pair)object2).getSecond();
        Object object4 = MovieDetailActivity.t;
        CharSequence charSequence = new StringBuilder();
        Object object5 = "movie_detail get movie detail data --> it = ";
        charSequence.append((String)object5);
        charSequence.append(object3);
        charSequence = charSequence.toString();
        ((MovieDetailActivity$a)object4).a((String)charSequence);
        object4 = null;
        boolean n8 = true;
        if (object3 == null) {
            boolean n12;
            object2 = ((Pair)object2).getFirst();
            boolean bl = Intrinsics.c(object2, "404");
            object3 = null;
            if (bl) {
                object2 = com.tn.lib.widget.toast.core.h.a;
                int n9 = R$string.movie_lost_content;
                ((h)object2).k(n9);
                LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a((androidx.lifecycle.u)object);
                MovieDetailFragment$initViewModel$1$1$1 movieDetailFragment$initViewModel$1$1$1 = new MovieDetailFragment$initViewModel$1$1$1((MovieDetailFragment)object, null);
                int n10 = 3;
                Object var14_22 = null;
                kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, movieDetailFragment$initViewModel$1$1$1, n10, null);
            }
            if (!(n12 = ((nh.m)(object2 = nh.m.a)).e())) {
                PageStatusFragment.showNoNetworkView$default((PageStatusFragment)object, false, n8 ? 1 : 0, null);
            } else {
                PageStatusFragment.showEmptyView$default((PageStatusFragment)object, false, n8 ? 1 : 0, null);
            }
        } else {
            void var9_14;
            boolean bl;
            boolean bl2;
            boolean bl3 = ((Subject)object3).isRefreshViewOnly();
            if (bl3) {
                return Unit.a;
            }
            object5 = super.Z0();
            String string2 = ((Subject)object3).getSubjectId();
            Integer n11 = ((Subject)object3).getSubjectType();
            object2 = ((Fragment)object).getContext();
            if (object2 != null && (bl2 = com.transsion.baseui.util.b.a((Context)object2)) == n8) {
                bl = n8;
            } else {
                bl = false;
                Object var12_19 = null;
            }
            int n12 = 4;
            MovieDetailViewModel.u((MovieDetailViewModel)object5, string2, n11, 0, bl, n12, null);
            object2 = ((Subject)object3).getSubjectType();
            if (object2 != null) {
                int n13 = (Integer)object2;
            } else {
                int n14 = ((MovieDetailFragment)object).h;
            }
            ((MovieDetailFragment)object).h = var9_14;
            ((PageStatusFragment)object).showContentView();
            ((MovieDetailFragment)object).j = n8;
            super.Y1((Subject)object3);
            super.R1();
            object2 = ((PageStatusFragment)object).getLogViewConfig();
            if (object2 != null) {
                ((hj.b)object2).k(n8);
            }
            if ((object2 = ((PageStatusFragment)object).getLogViewConfig()) != null) {
                object4 = ((MovieDetailFragment)object).i;
                ((hj.b)object2).n((String)object4);
            }
            if ((object2 = ((PageStatusFragment)object).getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
                object4 = ((Subject)object3).getSubjectId();
                if (object4 == null) {
                    object4 = "";
                }
                charSequence = "subject_id";
                object2.put(charSequence, object4);
            }
            if ((object2 = ((PageStatusFragment)object).getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
                object3 = String.valueOf(((Subject)object3).getHasResource());
                object4 = "has_resource";
                object2.put(object4, object3);
            }
            if ((object2 = ((PageStatusFragment)object).getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
                object3 = "module_name";
                object = ((MovieDetailFragment)object).k;
                object2.put(object3, object);
            }
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit q0(MovieDetailFragment movieDetailFragment, View view) {
        return MovieDetailFragment.i1(movieDetailFragment, view);
    }

    private static final Unit q1(MovieDetailFragment movieDetailFragment, DownloadListBean serializable) {
        int n8;
        movieDetailFragment.p = n8 = 1;
        serializable = movieDetailFragment.c;
        if (serializable != null) {
            serializable = ((Subject)serializable).getSubjectType();
            SubjectType subjectType = SubjectType.EDUCATION;
            int n9 = subjectType.getValue();
            if (serializable != null && (n8 = ((Integer)serializable).intValue()) == n9) {
                serializable = movieDetailFragment.c;
                movieDetailFragment.L1((Subject)serializable);
            }
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit r0(MovieDetailFragment movieDetailFragment) {
        return MovieDetailFragment.G1(movieDetailFragment);
    }

    private static final Unit r1(MovieDetailFragment object, Integer object2) {
        int n8;
        int n9;
        int n10 = ((MovieDetailFragment)object).q;
        if (object2 != null && n10 == (n9 = ((Integer)object2).intValue())) {
            return Unit.a;
        }
        Intrinsics.e(object2);
        ((MovieDetailFragment)object).q = n8 = ((Integer)object2).intValue();
        object2 = ((MovieDetailFragment)object).g;
        if (object2 != null) {
            MovieDetailViewModel movieDetailViewModel = ((MovieDetailFragment)object).Z0();
            int n11 = ((MovieDetailFragment)object).q;
            object = n11;
            n9 = 1;
            movieDetailViewModel.D((String)object2, (Integer)object, n9 != 0);
        }
        return Unit.a;
    }

    public static /* synthetic */ IMemberApi s0() {
        return MovieDetailFragment.u1();
    }

    private static final Unit s1(MovieDetailFragment movieDetailFragment, DubsInfo object) {
        fo.a a9 = movieDetailFragment.s;
        long l8 = a9 != null ? a9.currentPosition() : 0L;
        movieDetailFragment.y = l8;
        movieDetailFragment.g = object = ((DubsInfo)object).getSubjectId();
        movieDetailFragment.c = null;
        object = movieDetailFragment.Z0();
        int n8 = movieDetailFragment.o;
        String string2 = movieDetailFragment.g;
        if (string2 == null) {
            string2 = "";
        }
        Integer n9 = movieDetailFragment.q;
        ((MovieDetailViewModel)object).S(n8, string2, n9);
        movieDetailFragment.loadDefaultData();
        return Unit.a;
    }

    public static /* synthetic */ void t0(MovieDetailFragment movieDetailFragment, View view) {
        MovieDetailFragment.e1(movieDetailFragment, view);
    }

    private final boolean t1() {
        boolean bl;
        Serializable serializable = this.c;
        if (serializable != null && (serializable = ((Subject)serializable).getHasResource()) != null) {
            bl = (Boolean)serializable;
        } else {
            bl = false;
            serializable = null;
        }
        return bl;
    }

    public static /* synthetic */ Unit u0(MovieDetailFragment movieDetailFragment, DownloadListBean downloadListBean) {
        return MovieDetailFragment.q1(movieDetailFragment, downloadListBean);
    }

    private static final IMemberApi u1() {
        Object[] objectArray = new Object[]{};
        return (IMemberApi)TheRouter.d(IMemberApi.class, objectArray);
    }

    public static /* synthetic */ Unit v0(FragmentActivity fragmentActivity, boolean bl) {
        return MovieDetailFragment.O1(fragmentActivity, bl);
    }

    private final void v1() {
        Object object = this.getContext();
        Intrinsics.f(object, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        Context context = object;
        context = (AppCompatActivity)object;
        a0 a02 = new a0(this);
        Object object2 = object = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object2 = (FlowEventBus)object;
        String string2 = AddToDownloadEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        ((FlowEventBus)object2).observeEvent((androidx.lifecycle.u)((Object)context), string2, lifecycle$State, a22, false, a02);
    }

    public static /* synthetic */ void w0(MovieDetailFragment movieDetailFragment, View view) {
        MovieDetailFragment.X0(movieDetailFragment, view);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit w1(MovieDetailFragment object, AddToDownloadEvent object2) {
        Intrinsics.h(object2, "value");
        try {
            object2 = ((AddToDownloadEvent)object2).getSubjectId();
            String string2 = ((MovieDetailFragment)object).g;
            boolean bl = TextUtils.equals((CharSequence)object2, string2);
            if (!bl) {
                return Unit.a;
            }
            object2 = ((MovieDetailFragment)object).a;
            if (object2 == null) return Unit.a;
            int n8 = 1;
            MovieDetailFragment.X1((MovieDetailFragment)object, 0, n8, null);
            return Unit.a;
        }
        catch (Exception exception) {
            object = lg.a.a;
            object2 = " callback change data fail";
            int n9 = 2;
            a$a.g((a$a)object, (String)object2, false, n9, null);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit x0(MovieDetailFragment movieDetailFragment, AddToDownloadEvent addToDownloadEvent) {
        return MovieDetailFragment.w1(movieDetailFragment, addToDownloadEvent);
    }

    private final void x1(boolean bl) {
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
                    IMemberApi iMemberApi = this.Y0();
                    if (iMemberApi != null) {
                        iMemberApi.i();
                    }
                } else {
                    IMemberApi iMemberApi = this.Y0();
                    if (iMemberApi != null) {
                        iMemberApi.q();
                    }
                }
            }
        }
    }

    public static /* synthetic */ Unit y0(MovieDetailFragment movieDetailFragment, int n8) {
        return MovieDetailFragment.g1(movieDetailFragment, n8);
    }

    private final void y1(LongVodUiType longVodUiType) {
        Object object = this.u;
        if (object != null && longVodUiType == (object = LongVodUiType.MIDDLE)) {
            this.P1();
        }
    }

    public static /* synthetic */ void z0(MovieDetailFragment movieDetailFragment) {
        MovieDetailFragment.o1(movieDetailFragment);
    }

    private final void z1(go.a object) {
        int n8;
        int n9;
        Navigator navigator = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_PLAY");
        String string2 = this.g;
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

    public final void C1() {
        Object object = ox.c.a;
        Object object2 = this.s;
        object2 = object2 != null ? object2.getPlayer() : null;
        boolean bl = ((ox.c)object).c((com.transsion.player.orplayer.g)object2);
        if (!bl && (object = this.s) != null) {
            object.release();
        }
        if ((object = this.s) != null) {
            object.onPageDestroy();
        }
    }

    public void R(Function0 function0) {
        this.A = function0;
    }

    public cn.h b1(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = cn.h.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public View getLoadingView() {
        Object object = LayoutInflater.from(this.requireContext());
        int n8 = R$layout.default_movie_detail_skeleton_drawing_layout_2;
        Object object2 = this.getFlStateView();
        object = ((LayoutInflater)object).inflate(n8, (ViewGroup)object2, false);
        n8 = R$id.ivBack;
        AppCompatImageView appCompatImageView = (AppCompatImageView)((View)object).findViewById(n8);
        object2 = new c0(this);
        appCompatImageView.setOnClickListener((View.OnClickListener)object2);
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        Object object = (cn.h)this.getMViewBinding();
        if (object != null) {
            object = ((cn.h)object).l;
            d0 d02 = new d0(this);
            ((View)object).setOnClickListener(d02);
        }
    }

    public void initViewData() {
        long l8;
        this.H = l8 = SystemClock.elapsedRealtime();
        Object object = (cn.h)this.getMViewBinding();
        if (object != null && (object = ((cn.h)object).v) != null) {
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
        object = new MovieDetailFragment$c(this);
        this.requireActivity().getOnBackPressedDispatcher().i(this, (androidx.activity.u)object);
        this.v1();
        this.d1();
        this.n1();
    }

    public void initViewModel() {
        Object object = this.Z0();
        Object object2 = ((MovieDetailViewModel)object).F();
        Object object3 = new f0(this);
        MovieDetailFragment$d movieDetailFragment$d = new MovieDetailFragment$d((Function1)object3);
        ((LiveData)object2).j(this, movieDetailFragment$d);
        object2 = ((MovieDetailViewModel)object).y();
        object3 = new j(this);
        movieDetailFragment$d = new MovieDetailFragment$d((Function1)object3);
        ((LiveData)object2).j(this, movieDetailFragment$d);
        object2 = ((MovieDetailViewModel)object).K();
        object3 = new k(this);
        movieDetailFragment$d = new MovieDetailFragment$d((Function1)object3);
        ((LiveData)object2).j(this, movieDetailFragment$d);
        object = ((MovieDetailViewModel)object).P();
        object2 = new l(this);
        object3 = new MovieDetailFragment$d((Function1)object2);
        ((LiveData)object).j(this, (androidx.lifecycle.c0)object3);
    }

    public boolean isRegisteDeviceKeyMonitor() {
        return true;
    }

    public void loadDefaultData() {
        long l8;
        String string2;
        Object object = MovieDetailActivity.t;
        Object object2 = "movie_detail start load data ....";
        ((MovieDetailActivity$a)object).a((String)object2);
        object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            object2 = this.g;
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
        boolean bl = ((nh.m)object).e();
        if (bl) {
            this.showLoadingView();
            string2 = this.g;
            if (string2 != null) {
                this.C = l8 = SystemClock.elapsedRealtime();
                object2 = this.Z0();
                int n8 = this.q;
                Integer n9 = n8;
                int n10 = 4;
                MovieDetailViewModel.E((MovieDetailViewModel)object2, string2, n9, false, n10, null);
            }
        }
        this.I = l8 = SystemClock.elapsedRealtime();
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("subjectdetail", false, 2, null);
        return b9;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        MovieDetailActivity.t.a("movie_detail------- onCreate ------");
    }

    public void onDestroy() {
        super.onDestroy();
        fo.a a9 = this.s;
        if (a9 != null) {
            a9.onPageDestroy();
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
    }

    public void onHomeClick() {
        super.onHomeClick();
        a$a.f(lg.a.a, "VideoFloat", "MovieDetailFragment onHomeClick", false, 4, null);
        FloatActionType floatActionType = FloatActionType.HOME;
        this.M1(floatActionType);
    }

    public void onPause() {
        super.onPause();
        ox.c c9 = ox.c.a;
        Object object = this.s;
        object = object != null ? object.getPlayer() : null;
        c9.c((com.transsion.player.orplayer.g)object);
        this.x1(false);
    }

    public void onPictureInPictureModeChanged(boolean bl) {
        super.onPictureInPictureModeChanged(bl);
        if (bl) {
            boolean bl2;
            FragmentActivity fragmentActivity = this.getActivity();
            if (fragmentActivity != null && !(bl2 = fragmentActivity.isDestroyed()) && !(bl2 = fragmentActivity.isFinishing())) {
                int n8;
                int n9;
                a a9 = this.W0();
                if (a9 != null && (n9 = Build.VERSION.SDK_INT) >= (n8 = 31)) {
                    ox.e e9 = ox.e.a.b();
                    e9.h(fragmentActivity, a9);
                }
            } else {
                return;
            }
        }
        ox.e.a.b().onPipModeChanged(bl);
    }

    public void onRecentClick() {
        super.onRecentClick();
        a$a.f(lg.a.a, "VideoFloat", "MovieDetailFragment onRecentClick", false, 4, null);
        FloatActionType floatActionType = FloatActionType.HOME;
        this.M1(floatActionType);
    }

    public void onResume() {
        super.onResume();
        fo.a a9 = this.s;
        if (a9 != null) {
            a9.onViewResume();
        }
        this.x1(true);
    }

    public void onStop() {
        super.onStop();
        Object object = ox.c.a;
        Object object2 = this.s;
        object2 = object2 != null ? object2.getPlayer() : null;
        boolean bl = ((ox.c)object).c((com.transsion.player.orplayer.g)object2);
        if (!bl && (object = this.s) != null) {
            object.onViewPause();
        }
    }

    public void receiveArguments() {
        String string2;
        String string3;
        long l8;
        long l9;
        int n8;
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
            n8 = 0;
            object = null;
        }
        if (object != null && (l9 = (l8 = (l10 = ((Long)object).longValue()) - l11) == 0L ? 0 : (l8 < 0L ? -1 : 1)) == false) {
            n8 = 0;
            object = null;
        }
        long l12 = object != null ? (Long)object : SystemClock.elapsedRealtime();
        this.B = l12;
        this.r = object = hj.i.a.i();
        object = this.getArguments();
        if (object != null) {
            string3 = "ops";
            object = ((BaseBundle)object).getString(string3);
        } else {
            n8 = 0;
            object = null;
        }
        this.i = object;
        object = this.getArguments();
        if (object != null) {
            string3 = "id";
            object = ((BaseBundle)object).getString(string3);
        } else {
            n8 = 0;
            object = null;
        }
        this.g = object;
        object = this.getArguments();
        if (object != null) {
            string3 = "subject_type";
            int n10 = this.h;
            n8 = ((BaseBundle)object).getInt(string3, n10);
        } else {
            n8 = this.h;
        }
        this.h = n8;
        object = this.getArguments();
        l9 = 0;
        string3 = null;
        if (object != null) {
            string2 = "auto_download";
            n8 = ((BaseBundle)object).getBoolean(string2) ? 1 : 0;
        } else {
            n8 = 0;
            object = null;
        }
        this.l = n8;
        object = this.getArguments();
        if (object != null) {
            string2 = "auto_play";
            n8 = ((BaseBundle)object).getBoolean(string2) ? 1 : 0;
        } else {
            n8 = 0;
            object = null;
        }
        this.m = n8;
        object = this.getArguments();
        if (object != null) {
            string2 = "auto_play_resource_id";
            object = ((BaseBundle)object).getString(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.n = object;
        object = this.getArguments();
        if (object != null) {
            string3 = "yy_preload_id";
            l9 = ((BaseBundle)object).getInt(string3);
        }
        this.o = (int)l9;
        object = this.getArguments();
        if (object != null) {
            string3 = "module_name";
            object2 = ((BaseBundle)object).getString(string3);
        }
        this.k = object2;
        object = this.getArguments();
        if (object != null) {
            string3 = "season";
            n8 = ((BaseBundle)object).getInt(string3);
        } else {
            n8 = 1;
        }
        this.q = n8;
        object = this.Z0();
        l9 = this.o;
        string2 = this.g;
        if (string2 == null) {
            string2 = "";
        }
        n9 = this.q;
        object2 = n9;
        ((MovieDetailViewModel)object).S((int)l9, string2, (Integer)object2);
        object = this.getLogViewConfig();
        if (object != null) {
            string3 = this.r;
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

