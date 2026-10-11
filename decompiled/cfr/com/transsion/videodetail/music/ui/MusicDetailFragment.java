/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.activity.OnBackPressedDispatcher;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.d;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.music.MusicLikedDbBean;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.report.l$a;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.music.MusicFloatManager;
import com.transsion.baseui.music.MusicFloatManager$a;
import com.transsion.bean.GameInfoType;
import com.transsion.commercializationapi.IGameResApi;
import com.transsion.fissionapi.IFissionProvider;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.memberapi.IMemberApi;
import com.transsion.moviedetail.fragment.ResourceDetectorEmptyFragment;
import com.transsion.moviedetail.fragment.RestrictTipsDialog;
import com.transsion.moviedetail.fragment.RestrictTipsDialog$a;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PreVideoAddress;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubjectGameInfo;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.player.enum.PlayMimeType;
import com.transsion.player.longvideo.constants.LongVodPageType;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.publish.api.IPublishApi;
import com.transsion.usercenter.setting.labelsfeedback.model.FbTvData;
import com.transsion.videodetail.R$id;
import com.transsion.videodetail.R$layout;
import com.transsion.videodetail.R$string;
import com.transsion.videodetail.VideoDetailViewModel;
import com.transsion.videodetail.VideoEpisodeFragment;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import com.transsion.videodetail.bean.VideoDetailStream;
import com.transsion.videodetail.bean.VideoDetailStreamList;
import com.transsion.videodetail.music.bean.MusicLikedMultiItemEntity;
import com.transsion.videodetail.music.bean.MusicStateEnum;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel;
import com.transsion.videodetail.music.ui.BaseMusicLikedFragment;
import com.transsion.videodetail.music.ui.MusicDetailFragment$a;
import com.transsion.videodetail.music.ui.MusicDetailFragment$b;
import com.transsion.videodetail.music.ui.MusicDetailFragment$c;
import com.transsion.videodetail.music.ui.MusicDetailFragment$d;
import com.transsion.videodetail.music.ui.MusicDetailFragment$e;
import com.transsion.videodetail.music.ui.MusicDetailFragment$f;
import com.transsion.videodetail.music.ui.MusicDetailFragment$g;
import com.transsion.videodetail.music.ui.MusicDetailFragment$initViewModel$1$1;
import com.transsion.videodetail.music.ui.MusicDetailFragment$playDownloadMusic$1;
import com.transsion.videodetail.music.ui.MusicDetailFragment$retryLoadData$1;
import com.transsion.videodetail.music.ui.MusicDetailFragment$saveDownloadHistory$1;
import com.transsion.videodetail.music.ui.MusicDetailFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.videodetail.music.ui.MusicDetailFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.videodetail.music.ui.a0;
import com.transsion.videodetail.music.ui.b0;
import com.transsion.videodetail.music.ui.c0;
import com.transsion.videodetail.music.ui.d0;
import com.transsion.videodetail.music.ui.e;
import com.transsion.videodetail.music.ui.e0;
import com.transsion.videodetail.music.ui.f;
import com.transsion.videodetail.music.ui.g;
import com.transsion.videodetail.music.ui.h;
import com.transsion.videodetail.music.ui.i;
import com.transsion.videodetail.music.ui.j;
import com.transsion.videodetail.music.ui.k;
import com.transsion.videodetail.music.ui.l;
import com.transsion.videodetail.music.ui.m;
import com.transsion.videodetail.music.ui.n;
import com.transsion.videodetail.music.ui.o;
import com.transsion.videodetail.music.ui.p;
import com.transsion.videodetail.music.ui.q;
import com.transsion.videodetail.music.ui.r;
import com.transsion.videodetail.music.ui.s;
import com.transsion.videodetail.music.ui.t;
import com.transsion.videodetail.music.ui.u;
import com.transsion.videodetail.music.ui.v;
import com.transsion.videodetail.music.ui.w;
import com.transsion.videodetail.music.widget.MusicDetailListOperateView;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.widget.DownloadView;
import ej.f$a;
import ej.f$b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kx.a;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import uh.b$a;

public final class MusicDetailFragment
extends PageStatusFragment
implements l$a,
yn.a {
    public static final MusicDetailFragment$a M;
    private VideoDetailPlayBean A;
    private boolean B;
    private boolean C;
    private DownloadBean D;
    private Function0 E;
    private final MusicDetailFragment$e F;
    private VideoDetailStreamList G;
    private jx.j H;
    private boolean I;
    private View J;
    private boolean K;
    private final androidx.lifecycle.c0 L;
    private final String a;
    private fo.a b;
    private tn.e c;
    private Subject d;
    private final Lazy e;
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;
    private String i;
    private String j;
    private boolean k;
    private String l;
    private boolean m;
    private boolean n;
    private String o;
    private int p;
    private int q;
    private int r;
    private int s;
    private String t;
    private boolean u;
    private boolean v;
    private IFissionProvider w;
    private final Lazy x;
    private final Lazy y;
    private long z;

    static {
        MusicDetailFragment$a musicDetailFragment$a;
        M = musicDetailFragment$a = new MusicDetailFragment$a(null);
    }

    public MusicDetailFragment() {
        Object object = UUID.randomUUID().toString();
        Intrinsics.g(object, "toString(...)");
        this.a = object;
        object = Reflection.b(MovieDetailViewModel.class);
        Lambda lambda = new MusicDetailFragment$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda2 = new MusicDetailFragment$special$$inlined$activityViewModels$default$2(this);
        object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        this.e = object;
        object = Reflection.b(VideoDetailViewModel.class);
        super(this);
        super(this);
        object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        this.f = object;
        object = new e();
        object = LazyKt.b((Function0)object);
        this.g = object;
        object = new p();
        object = LazyKt.b((Function0)object);
        this.h = object;
        this.q = 1;
        object = new Object[]{};
        this.w = object = (IFissionProvider)TheRouter.d(IFissionProvider.class, object);
        super();
        this.x = object = LazyKt.b((Function0)object);
        super();
        this.y = object = LazyKt.b((Function0)object);
        super(this);
        this.F = object;
        super(this);
        this.L = object;
    }

    public static /* synthetic */ Unit A0(MusicDetailFragment musicDetailFragment, String string2, String string3) {
        return MusicDetailFragment.T1(musicDetailFragment, string2, string3);
    }

    private final void A1() {
        tn.e e9;
        Subject subject = this.d;
        Object object = (jx.f)this.getMViewBinding();
        Object object2 = object != null ? (object = ((jx.f)object).n) : null;
        object = (jx.f)this.getMViewBinding();
        Object object3 = object != null ? (object = ((jx.f)object).p) : null;
        s s8 = new s(this);
        object = e9;
        this.c = e9 = new tn.e(this, subject, (MagicIndicator)object2, (ViewPager2)object3, "music_stream_detail", false, false, s8, 96, null);
    }

    private final void A2(Subject subject) {
    }

    public static /* synthetic */ Unit B0(MusicDetailFragment musicDetailFragment, View view) {
        return MusicDetailFragment.F1(musicDetailFragment, view);
    }

    private static final Unit B1(MusicDetailFragment object, int n8) {
        int n9;
        Object object2 = (jx.f)((PageStatusFragment)object).getMViewBinding();
        int n10 = 8;
        int n11 = 1;
        if (object2 != null && (object2 = ((jx.f)object2).d) != null && (n9 = ((DownloadView)object2).getShowType()) == n11) {
            object2 = (jx.f)((PageStatusFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((jx.f)object2).d) != null) {
                jg.c.g((View)object2);
            }
        } else {
            object2 = (jx.f)((PageStatusFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((jx.f)object2).d) != null) {
                int n12 = n8 != n11 ? n11 : 0;
                n12 = n12 != 0 ? 0 : n10;
                ((View)object2).setVisibility(n12);
            }
        }
        if ((object = (jx.f)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((jx.f)object).u) != null) {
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

    private final void B2(boolean bl) {
        int n8 = R$id.subjectDetailLayout;
        Subject subject = this.d;
        String string2 = this.l;
        tn.g g9 = new tn.g(this, n8, subject, "music_stream_detail", string2, false, false, 96, null);
    }

    public static /* synthetic */ void C0(MusicDetailFragment musicDetailFragment, VideoDetailStreamList videoDetailStreamList) {
        MusicDetailFragment.d2(musicDetailFragment, videoDetailStreamList);
    }

    private final void C1() {
        Object object;
        Object object2 = (jx.f)this.getMViewBinding();
        if (object2 != null && (object = ((jx.f)object2).d) != null) {
            int n8 = com.transsion.core.utils.e.g(16.0f);
            float f9 = n8;
            Float f10 = Float.valueOf(f9);
            int n9 = 5;
            DownloadView.setAttrs$default((DownloadView)object, null, f10, null, n9, null);
        }
        if ((object2 = (jx.f)this.getMViewBinding()) != null && (object2 = ((jx.f)object2).d) != null) {
            object = new b0(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
    }

    static /* synthetic */ void C2(MusicDetailFragment musicDetailFragment, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        musicDetailFragment.B2(bl);
    }

    public static /* synthetic */ Unit D0(MusicDetailFragment musicDetailFragment, String string2, String string3) {
        return MusicDetailFragment.b2(musicDetailFragment, string2, string3);
    }

    private static final void D1(MusicDetailFragment musicDetailFragment, View object) {
        object = musicDetailFragment.d;
        if (object != null && (object = ((Subject)object).getResourceDetector()) != null && (object = ((ResourceDetectors)object).getResolutionList()) != null) {
            object = (Collection)object;
            int n8 = object.isEmpty();
            int n9 = 1;
            if ((n8 ^= n9) == n9) {
                object = musicDetailFragment.d;
                if (object != null && (object = ((Subject)object).getResourceDetector()) != null && (object = ((ResourceDetectors)object).getResolutionList()) != null) {
                    n8 = object.size();
                    object = n8;
                } else {
                    n8 = 0;
                    object = null;
                }
                Intrinsics.e(object);
                n8 = (Integer)object;
                if (n8 > n9 && (object = musicDetailFragment.d) != null && (object = ((Subject)object).getResourceDetector()) != null) {
                    Integer n10 = n9;
                    ((ResourceDetectors)object).setType(n10);
                }
            }
        }
        musicDetailFragment.e1();
        musicDetailFragment.f1();
    }

    private final void D2() {
        Object object;
        int n8 = this.a1();
        if (n8 != 0 && (object = (jx.f)this.getMViewBinding()) != null && (object = ((jx.f)object).d) != null && (n8 = ((View)object).getVisibility()) == 0 && (object = (jx.f)this.getMViewBinding()) != null && (object = ((jx.f)object).d) != null && (n8 = ((DownloadView)object).getShowType()) == 0) {
            object = (jx.f)this.getMViewBinding();
            if (object != null && (object = ((jx.f)object).b) != null) {
                jg.c.k((View)object);
            }
            this.b1();
        } else {
            object = (jx.f)this.getMViewBinding();
            if (object != null && (object = ((jx.f)object).b) != null) {
                jg.c.g((View)object);
            }
        }
    }

    public static /* synthetic */ Unit E0(MusicDetailFragment musicDetailFragment, VideoDetailPlayBean videoDetailPlayBean) {
        return MusicDetailFragment.O1(musicDetailFragment, videoDetailPlayBean);
    }

    private final void E1() {
        int n8;
        int n9;
        MusicDetailFragment musicDetailFragment = this;
        this.K = n9 = 1;
        Object object = this.d;
        Object object2 = null;
        if (object != null && (object = object.getGameInfo()) != null) {
            object = object.getType();
        } else {
            n8 = 0;
            object = null;
        }
        String string2 = null;
        if (object != null && (n8 = object.length()) != 0) {
            object = musicDetailFragment.d;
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
                    object3 = musicDetailFragment.d;
                    Object object5 = object3 != null && (object3 = ((Subject)object3).getGameInfo()) != null ? (object3 = ((SubjectGameInfo)object3).getGameInfoType()) : null;
                    Intrinsics.e(object5);
                    object3 = musicDetailFragment.d;
                    if (object3 != null && (object3 = ((Subject)object3).getGameInfo()) != null) {
                        object2 = ((SubjectGameInfo)object3).getItemId();
                    }
                    Intrinsics.e(object2);
                    object3 = new o(musicDetailFragment);
                    String string5 = "music_stream_detail";
                    object4.a(context, string5, (GameInfoType)((Object)object5), (String)object2, (Function1)object3);
                }
                return;
            }
        }
        if ((object = musicDetailFragment.d) != null && (object = object.getGenre()) != null) {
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

    private final void E2(int n8) {
        Object object;
        Object object2 = (jx.f)this.getMViewBinding();
        if (object2 != null && (object2 = ((jx.f)object2).d) != null) {
            ((View)object2).setVisibility(n8);
        }
        Object object3 = this.d;
        int n9 = 0;
        object2 = null;
        String string2 = "";
        int n10 = 1;
        float f9 = Float.MIN_VALUE;
        if (object3 != null && (object3 = ((Subject)object3).getResourceDetector()) != null) {
            object = ((ResourceDetectors)object3).getResourceId();
            if (object != null) {
                string2 = object;
            }
            n8 = ((ResourceDetectors)object3).isMultiResolution() ? 1 : 0;
            if (n8 == n10) {
                n9 = n10;
            }
        }
        int n11 = n9;
        String string3 = string2;
        object3 = (jx.f)this.getMViewBinding();
        if (object3 != null && (object = ((jx.f)object3).d) != null) {
            String string4 = this.i;
            object3 = this.d;
            if (object3 != null) {
                n8 = ((Subject)object3).isSeries() ? 1 : 0;
                object3 = n8 != 0;
            } else {
                n8 = 0;
                object3 = null;
            }
            int n12 = 16;
            DownloadView.setShowType$default((DownloadView)object, string4, string3, (Boolean)object3, n11 != 0, 0, n12, null);
        }
        if ((object3 = (jx.f)this.getMViewBinding()) != null && (object3 = ((jx.f)object3).d) != null && (n8 = ((DownloadView)object3).getShowType()) == n10) {
            object3 = (jx.f)this.getMViewBinding();
            if (object3 != null && (object3 = ((jx.f)object3).d) != null) {
                n9 = 8;
                ((View)object3).setVisibility(n9);
            }
            object3 = "play_subject";
        } else {
            object3 = "download_subject";
        }
        object2 = this.getLogViewConfig();
        if (object2 != null && (object2 = ((hj.b)object2).g()) != null) {
            string2 = "show_type";
            object3 = (String)((HashMap)object2).put(string2, object3);
        }
        this.D2();
    }

    public static /* synthetic */ Unit F0(MusicDetailFragment musicDetailFragment, boolean bl) {
        return MusicDetailFragment.y2(musicDetailFragment, bl);
    }

    private static final Unit F1(MusicDetailFragment object, View object2) {
        ((MusicDetailFragment)object).J = object2;
        if (object2 == null) {
            object2 = (jx.f)((PageStatusFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((jx.f)object2).j) != null) {
                jg.c.g((View)object2);
            }
            if ((object = (jx.f)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((jx.f)object).j) != null) {
                ((ViewGroup)object).removeAllViews();
            }
        } else {
            ((MusicDetailFragment)object).s2();
        }
        return Unit.a;
    }

    static /* synthetic */ void F2(MusicDetailFragment musicDetailFragment, int n8, int n9, Object object) {
        if ((n9 &= 1) != 0) {
            n8 = 0;
        }
        musicDetailFragment.E2(n8);
    }

    public static /* synthetic */ void G0(MusicDetailFragment musicDetailFragment, View view) {
        MusicDetailFragment.G1(musicDetailFragment, view);
    }

    private static final void G1(MusicDetailFragment e9, View view) {
        if ((e9 = ((Fragment)e9).getActivity()) != null) {
            ((Activity)((Object)e9)).finish();
        }
    }

    private final void G2() {
        Object object;
        Object object2 = (ResourcesSeasonList)this.s1().z().f();
        if (object2 != null && (object = this.d) != null) {
            boolean n8 = ((ResourcesSeasonList)object2).isNoSource();
            object = "data_key_resource_detectors";
            Object object3 = "beginTransaction()";
            Object object4 = "getChildFragmentManager(...)";
            if (n8) {
                object2 = this.getChildFragmentManager();
                Intrinsics.g(object2, (String)object4);
                object2 = ((FragmentManager)object2).p();
                Intrinsics.g(object2, (String)object3);
                object3 = new ResourceDetectorEmptyFragment();
                object4 = new Bundle();
                Subject subject = this.d;
                ((Bundle)object4).putSerializable((String)object, subject);
                ((Fragment)object3).setArguments((Bundle)object4);
                int n9 = R$id.resourceDetectorGroup;
                ((androidx.fragment.app.w)object2).s(n9, (Fragment)object3);
                ((androidx.fragment.app.w)object2).j();
                int n10 = 8;
                this.E2(n10);
            } else {
                object2 = this.getChildFragmentManager();
                Intrinsics.g(object2, (String)object4);
                object2 = ((FragmentManager)object2).p();
                Intrinsics.g(object2, (String)object3);
                object3 = new VideoEpisodeFragment();
                object4 = new Bundle();
                Object object5 = this.d;
                ((Bundle)object4).putSerializable((String)object, (Serializable)object5);
                object5 = this.j;
                ((BaseBundle)object4).putString("ops", (String)object5);
                int n11 = this.n;
                ((BaseBundle)object4).putBoolean("auto_play", n11 != 0);
                object5 = this.o;
                ((BaseBundle)object4).putString("auto_play_resource_id", (String)object5);
                object5 = this.l;
                ((BaseBundle)object4).putString("module_name", (String)object5);
                n11 = this.q;
                ((BaseBundle)object4).putInt("season", n11);
                ((Fragment)object3).setArguments((Bundle)object4);
                int n12 = R$id.resourceDetectorGroup;
                ((androidx.fragment.app.w)object2).s(n12, (Fragment)object3);
                ((androidx.fragment.app.w)object2).j();
                int n13 = 1;
                n12 = 0;
                object = null;
                object3 = null;
                MusicDetailFragment.F2(this, 0, n13, null);
            }
        }
    }

    public static /* synthetic */ void H0(MusicDetailFragment musicDetailFragment, View view) {
        MusicDetailFragment.l1(musicDetailFragment, view);
    }

    private final void H1() {
        Object object = kx.a.a;
        String string2 = this.getClassTag();
        boolean bl = this.B;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> initMusicLikedOperate() --> isMusicLikedFragment = ");
        stringBuilder.append(bl);
        string2 = stringBuilder.toString();
        ((a)object).c(string2);
        boolean bl2 = this.B;
        if (bl2) {
            bl2 = this.C;
            if (bl2) {
                object = this.m1();
                string2 = this.i;
                f f9 = new f(this);
                ((MusicLikedFragmentViewModel)object).F(string2, f9);
            } else {
                this.a2();
                object = kx.b.a;
                boolean bl3 = true;
                ((kx.b)object).b(bl3);
            }
        } else {
            object = (jx.f)this.getMViewBinding();
            if (object != null && (object = ((jx.f)object).o) != null) {
                int n8 = 8;
                ((View)object).setVisibility(n8);
            }
        }
    }

    private final void H2(Subject object) {
        int n8;
        this.d = object;
        if (object != null) {
            object = ((Subject)object).getOps();
        } else {
            n8 = 0;
            object = null;
        }
        if ((object == null || (n8 = object.length()) == 0) && (object = this.d) != null) {
            String string2 = this.j;
            ((Subject)object).setOps(string2);
        }
        if ((object = (ResourcesSeasonList)this.s1().z().f()) != null && (n8 = (int)(((ResourcesSeasonList)object).isNoSource() ? 1 : 0)) != 0) {
            object = this.d;
            this.p2((Subject)object);
        } else {
            this.z2();
        }
        object = null;
        boolean bl = true;
        MusicDetailFragment.C2(this, false, bl ? 1 : 0, null);
        n8 = this.K ? 1 : 0;
        if (n8 == 0) {
            this.E1();
            this.X1(bl);
        }
        object = this.d;
        this.t2((Subject)object);
        object = this.d;
        this.A2((Subject)object);
        this.m2();
        this.A1();
        this.G2();
    }

    public static /* synthetic */ void I0(MusicDetailFragment musicDetailFragment, Subject subject, View view) {
        MusicDetailFragment.o2(musicDetailFragment, subject, view);
    }

    private static final Unit I1(MusicDetailFragment object, boolean bl) {
        if (bl) {
            super.a2();
            object = kx.b.a;
            boolean bl2 = true;
            ((kx.b)object).b(bl2);
        } else if ((object = (jx.f)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((jx.f)object).o) != null) {
            int n8 = 8;
            ((View)object).setVisibility(n8);
        }
        return Unit.a;
    }

    public static /* synthetic */ void J0(MusicDetailFragment musicDetailFragment) {
        MusicDetailFragment.W1(musicDetailFragment);
    }

    private final void J1() {
        Object object = this.i;
        if (object != null) {
            object = (ResourcesSeasonList)this.s1().z().f();
            if (object == null) {
                return;
            }
            boolean bl = ((ResourcesSeasonList)object).isNoSource();
            if (bl) {
                object = kx.a.a;
                String string2 = this.getClassTag();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(" --> initPlayInfo() --> checkPlayInfo --> \u6ca1\u6709\u8d44\u6e90");
                string2 = stringBuilder.toString();
                ((a)object).a(string2);
            } else {
                bl = ((ResourcesSeasonList)object).isSeries();
                if (bl) {
                    object = kx.a.a;
                    Object object2 = this.getClassTag();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append((String)object2);
                    stringBuilder.append(" --> initPlayInfo() --> checkPlayInfo --> \u662f\u5267\u96c6\uff0c\u83b7\u53d6\u8bb0\u5f55\u51b3\u5b9a\u54ea\u96c6");
                    object2 = stringBuilder.toString();
                    ((a)object).a((String)object2);
                    object = (List)this.s1().s().f();
                    if (object == null) {
                        return;
                    }
                    object2 = this.A;
                    object = this.q1((VideoDetailPlayBean)object2, (List)object);
                    object2 = this.s1();
                    ((VideoDetailViewModel)object2).C((VideoDetailMediaSource)object);
                } else {
                    boolean bl2 = ((ResourcesSeasonList)object).isMovie();
                    if (bl2) {
                        object = kx.a.a;
                        Object object3 = this.getClassTag();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append((String)object3);
                        stringBuilder.append(" --> initPlayInfo() --> checkPlayInfo --> \u662f\u7535\u5f71");
                        object3 = stringBuilder.toString();
                        ((a)object).a((String)object3);
                        object = (List)this.s1().s().f();
                        if (object == null) {
                            return;
                        }
                        object3 = this.s1();
                        object = (VideoDetailMediaSource)CollectionsKt.k0((List)object);
                        ((VideoDetailViewModel)object3).C((VideoDetailMediaSource)object);
                    } else {
                        object = kx.a.a;
                        String string3 = this.getClassTag();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(string3);
                        stringBuilder.append(" --> initPlayInfo() --> checkPlayInfo --> \u662f\u4ec0\u4e48\u5462\u3002\u3002\u3002");
                        string3 = stringBuilder.toString();
                        ((a)object).a(string3);
                    }
                }
            }
        }
    }

    public static final /* synthetic */ void K0(MusicDetailFragment musicDetailFragment) {
        musicDetailFragment.d1();
    }

    private final void K1(Subject object) {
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
            object2 = this.b;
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
                n10 = com.transsion.moviedetail.R$string.movie_detail_restrict_tips;
                string4 = ((Context)object2).getString(n10);
            }
            object2 = RestrictTipsDialog.i;
            string2 = "music_stream_detail";
            object = ((Subject)object).getSubjectId();
            object = ((RestrictTipsDialog$a)object2).a(string4, string2, (String)object);
            ((BaseDialog)object).l0(this, "RestrictTipsDialog");
            object2 = new w((RestrictTipsDialog)object, this);
            ((RestrictTipsDialog)object).y0((Function1)object2);
        }
    }

    public static final /* synthetic */ void L0(MusicDetailFragment musicDetailFragment) {
        musicDetailFragment.h1();
    }

    private static final Unit L1(RestrictTipsDialog object, MusicDetailFragment musicDetailFragment, boolean bl) {
        if (!bl) {
            if ((object = ((Fragment)object).getActivity()) != null) {
                ((Activity)object).finish();
            }
        } else {
            object = musicDetailFragment.b;
            if (object != null) {
                object.onHandlePlay();
            }
        }
        return Unit.a;
    }

    public static final /* synthetic */ void M0(MusicDetailFragment musicDetailFragment, VideoDetailMediaSource videoDetailMediaSource) {
        musicDetailFragment.j1(videoDetailMediaSource);
    }

    private static final Unit M1(MusicDetailFragment musicDetailFragment, List list2) {
        musicDetailFragment.J1();
        return Unit.a;
    }

    public static final /* synthetic */ Function0 N0(MusicDetailFragment musicDetailFragment) {
        return musicDetailFragment.E;
    }

    private static final Unit N1(MusicDetailFragment object, Pair object2) {
        Object object3 = (Subject)((Pair)object2).getSecond();
        Object object4 = (jx.f)((PageStatusFragment)object).getMViewBinding();
        String string2 = null;
        if (object4 != null && (object4 = ((jx.f)object4).e) != null) {
            ((CoordinatorLayout)object4).setVisibility(0);
        }
        boolean bl = true;
        if (object3 == null) {
            object2 = ((Pair)object2).getFirst();
            boolean bl2 = Intrinsics.c(object2, "404");
            object3 = null;
            if (bl2) {
                object2 = com.tn.lib.widget.toast.core.h.a;
                int n8 = com.transsion.moviedetail.R$string.movie_lost_content;
                ((com.tn.lib.widget.toast.core.h)object2).k(n8);
                LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a((androidx.lifecycle.u)object);
                MusicDetailFragment$initViewModel$1$1 musicDetailFragment$initViewModel$1$1 = new MusicDetailFragment$initViewModel$1$1((MusicDetailFragment)object, null);
                int n9 = 3;
                boolean bl3 = false;
                Object var12_17 = null;
                Object var13_19 = null;
                kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, musicDetailFragment$initViewModel$1$1, n9, null);
            }
            if (!(bl2 = ((nh.m)(object2 = nh.m.a)).e())) {
                PageStatusFragment.showNoNetworkView$default((PageStatusFragment)object, false, bl ? 1 : 0, null);
            } else {
                PageStatusFragment.showEmptyView$default((PageStatusFragment)object, false, bl ? 1 : 0, null);
            }
        } else {
            boolean bl4;
            object2 = kx.a.a;
            String string3 = ((PageStatusFragment)object).getClassTag();
            Object object5 = ((Subject)object3).getSubjectId();
            CharSequence charSequence = new StringBuilder();
            charSequence.append(string3);
            charSequence.append(" --> initDetailViewModel() --> \u83b7\u53d6\u5230\u6570\u636e --> subjectId = ");
            charSequence.append((String)object5);
            charSequence.append(" --> \u5237\u65b0UI");
            string3 = charSequence.toString();
            ((a)object2).a(string3);
            object5 = ((MusicDetailFragment)object).p1();
            charSequence = ((Subject)object3).getSubjectId();
            Integer n10 = ((Subject)object3).getSubjectType();
            object2 = ((Fragment)object).getContext();
            boolean bl5 = object2 != null && (bl4 = com.transsion.baseui.util.b.a((Context)object2)) == bl ? bl : false;
            int n11 = 4;
            Object var9_12 = null;
            MovieDetailViewModel.u((MovieDetailViewModel)object5, (String)charSequence, n10, 0, bl5, n11, null);
            ((PageStatusFragment)object).showContentView();
            ((MusicDetailFragment)object).k = bl;
            ((MusicDetailFragment)object).H2((Subject)object3);
            ((MusicDetailFragment)object).u2((Subject)object3);
            object2 = ((PageStatusFragment)object).getLogViewConfig();
            if (object2 != null) {
                ((hj.b)object2).k(bl);
            }
            if ((object2 = ((PageStatusFragment)object).getLogViewConfig()) != null) {
                object4 = ((MusicDetailFragment)object).j;
                ((hj.b)object2).n((String)object4);
            }
            if ((object2 = ((PageStatusFragment)object).getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
                object4 = ((Subject)object3).getSubjectId();
                if (object4 == null) {
                    object4 = "";
                }
                string2 = "subject_id";
                object2.put(string2, object4);
            }
            if ((object = ((PageStatusFragment)object).getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
                object2 = String.valueOf(((Subject)object3).getHasResource());
                object3 = "has_resource";
                object.put(object3, object2);
            }
        }
        return Unit.a;
    }

    public static final /* synthetic */ tn.e O0(MusicDetailFragment musicDetailFragment) {
        return musicDetailFragment.c;
    }

    private static final Unit O1(MusicDetailFragment object, VideoDetailPlayBean videoDetailPlayBean) {
        int n8;
        Object object2 = ((MusicDetailFragment)object).j;
        String string2 = null;
        if (object2 == null || (n8 = object2.length()) == 0) {
            if (videoDetailPlayBean != null) {
                object2 = videoDetailPlayBean.getOps();
            } else {
                n8 = 0;
                object2 = null;
            }
            ((MusicDetailFragment)object).j = object2;
        }
        if ((object2 = ((MusicDetailFragment)object).d) != null) {
            object2 = ((Subject)object2).getOps();
        } else {
            n8 = 0;
            object2 = null;
        }
        if ((object2 == null || (n8 = object2.length()) == 0) && (object = ((MusicDetailFragment)object).d) != null) {
            if (videoDetailPlayBean != null) {
                string2 = videoDetailPlayBean.getOps();
            }
            ((Subject)object).setOps(string2);
        }
        return Unit.a;
    }

    public static final /* synthetic */ DownloadBean P0(MusicDetailFragment musicDetailFragment) {
        return musicDetailFragment.D;
    }

    private static final Unit P1(MusicDetailFragment musicDetailFragment, Integer n8) {
        int n9;
        Intrinsics.e(n8);
        musicDetailFragment.q = n9 = n8.intValue();
        return Unit.a;
    }

    public static final /* synthetic */ lj.c Q0(MusicDetailFragment musicDetailFragment) {
        return musicDetailFragment.k1();
    }

    private static final Unit Q1(MusicDetailFragment musicDetailFragment, ResourcesSeasonList resourcesSeasonList) {
        musicDetailFragment.G2();
        return Unit.a;
    }

    public static final /* synthetic */ View R0(MusicDetailFragment musicDetailFragment) {
        return musicDetailFragment.J;
    }

    private final void R1(String string2, boolean bl, String object) {
        Object object2 = kx.a.a;
        String string3 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(" --> loadData() --> isAudioTracksChange = ");
        stringBuilder.append(bl);
        stringBuilder.append(" --> subjectId = ");
        stringBuilder.append(string2);
        string3 = " --> from = ";
        stringBuilder.append(string3);
        stringBuilder.append((String)object);
        stringBuilder.append(" --> \u5f00\u59cb\u52a0\u8f7d\u6570\u636e");
        object = stringBuilder.toString();
        ((a)object2).a((String)object);
        object = nh.m.a;
        boolean bl2 = ((nh.m)object).e();
        if (bl2) {
            if (!bl) {
                this.showLoadingView();
            }
            if (string2 != null) {
                object2 = this.p1();
                int n8 = 6;
                stringBuilder = null;
                string3 = string2;
                MovieDetailViewModel.E((MovieDetailViewModel)object2, string2, null, false, n8, null);
                VideoDetailViewModel videoDetailViewModel = this.s1();
                videoDetailViewModel.r(string2);
            }
        } else {
            MusicLikedFragmentViewModel musicLikedFragmentViewModel = this.m1();
            object = new c0(this, string2);
            musicLikedFragmentViewModel.E(string2, (Function1)object);
        }
    }

    public static final /* synthetic */ String S0(MusicDetailFragment musicDetailFragment) {
        return musicDetailFragment.i;
    }

    static /* synthetic */ void S1(MusicDetailFragment musicDetailFragment, String string2, boolean bl, String string3, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            bl = false;
        }
        if ((n8 &= 4) != 0) {
            string3 = "";
        }
        musicDetailFragment.R1(string2, bl, string3);
    }

    public static final /* synthetic */ fo.a T0(MusicDetailFragment musicDetailFragment) {
        return musicDetailFragment.b;
    }

    private static final Unit T1(MusicDetailFragment object, String object2, String object3) {
        String string2 = "path";
        Intrinsics.h(object3, string2);
        boolean bl = TextUtils.isEmpty((CharSequence)object3);
        if (bl) {
            object2 = kx.a.a;
            object = ((PageStatusFragment)object).getClassTag();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object);
            ((StringBuilder)object3).append(" --> loadData() --> \u65e0\u7f51\u7edc \u65e0\u4e0b\u8f7d --> \u52a0\u8f7d\u5931\u8d25\uff0c\u8fd9\u79cd\u60c5\u51b5\u9700\u8981\u524d\u7f6e\u62e6\u622a");
            object = ((StringBuilder)object3).toString();
            ((a)object2).b((String)object);
        } else {
            object3 = (jx.f)((PageStatusFragment)object).getMViewBinding();
            if (object3 != null && (object3 = ((jx.f)object3).e) != null) {
                int n8 = 8;
                ((CoordinatorLayout)object3).setVisibility(n8);
            }
            super.c2((String)object2);
        }
        return Unit.a;
    }

    public static final /* synthetic */ boolean U0(MusicDetailFragment musicDetailFragment) {
        return musicDetailFragment.I;
    }

    private static final MusicLikedFragmentViewModel U1() {
        MusicLikedFragmentViewModel musicLikedFragmentViewModel = new MusicLikedFragmentViewModel();
        return musicLikedFragmentViewModel;
    }

    public static final /* synthetic */ VideoDetailViewModel V0(MusicDetailFragment musicDetailFragment) {
        return musicDetailFragment.s1();
    }

    private static final IMemberApi V1() {
        Object[] objectArray = new Object[]{};
        return (IMemberApi)TheRouter.d(IMemberApi.class, objectArray);
    }

    public static final /* synthetic */ void W0(MusicDetailFragment musicDetailFragment, String string2, boolean bl, String string3) {
        musicDetailFragment.R1(string2, bl, string3);
    }

    private static final void W1(MusicDetailFragment musicDetailFragment) {
        Object object = ((Context)Utils.a()).getSystemService("keyguard");
        String string2 = "null cannot be cast to non-null type android.app.KeyguardManager";
        Intrinsics.f(object, string2);
        object = (KeyguardManager)object;
        boolean bl = ((KeyguardManager)object).isKeyguardLocked();
        if (!bl) {
            object = kx.a.a;
            string2 = musicDetailFragment.getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> onBackgroundStatusChange() --> 2Background~~");
            string2 = stringBuilder.toString();
            ((a)object).a(string2);
            bl = false;
            object = null;
            musicDetailFragment.r2(false);
        }
    }

    public static final /* synthetic */ void X0(MusicDetailFragment musicDetailFragment, LongVodUiType longVodUiType) {
        musicDetailFragment.Y1(longVodUiType);
    }

    private final void X1(boolean bl) {
        Object object = this.d;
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
                    IMemberApi iMemberApi = this.n1();
                    if (iMemberApi != null) {
                        iMemberApi.i();
                    }
                } else {
                    IMemberApi iMemberApi = this.n1();
                    if (iMemberApi != null) {
                        iMemberApi.q();
                    }
                }
            }
        }
    }

    public static final /* synthetic */ void Y0(MusicDetailFragment musicDetailFragment, go.a a9) {
        musicDetailFragment.Z1(a9);
    }

    private final void Y1(LongVodUiType longVodUiType) {
        Object object = this.J;
        if (object != null && longVodUiType == (object = LongVodUiType.MIDDLE)) {
            this.s2();
        }
    }

    public static final /* synthetic */ void Z0(MusicDetailFragment musicDetailFragment, DownloadBean downloadBean) {
        musicDetailFragment.f2(downloadBean);
    }

    private final void Z1(go.a object) {
        int n8;
        int n9;
        Navigator navigator = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_PLAY");
        String string2 = this.i;
        navigator = navigator.K("subject_id", string2);
        Object object2 = this.d;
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

    private final boolean a1() {
        boolean bl = this.v;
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
    private final void a2() {
        Object object = (jx.f)this.getMViewBinding();
        if (object != null && (object = ((jx.f)object).o) != null) {
            void var3_5;
            ((View)object).setVisibility(0);
            String string2 = this.i;
            jx.f f9 = (jx.f)this.getMViewBinding();
            if (f9 != null) {
                FrameLayout frameLayout = f9.h;
            } else {
                Object var3_6 = null;
            }
            void var4_9 = var3_5;
            FragmentManager fragmentManager = this.getChildFragmentManager();
            Intrinsics.g(fragmentManager, "getChildFragmentManager(...)");
            int n8 = R$id.flMusicContainer;
            n n9 = new n(this);
            Object object2 = object;
            ((MusicDetailListOperateView)object).setContainer(string2, (FrameLayout)var4_9, fragmentManager, n8, n9);
            MusicStateEnum musicStateEnum = MusicStateEnum.OPEN;
            ((MusicDetailListOperateView)object).setState(musicStateEnum);
        }
    }

    private final void b1() {
        Object object = (jx.f)this.getMViewBinding();
        if (object != null && (object = ((jx.f)object).b) != null && (object = ((View)object).getViewTreeObserver()) != null) {
            MusicDetailFragment$c musicDetailFragment$c = new MusicDetailFragment$c(this);
            ((ViewTreeObserver)object).addOnGlobalLayoutListener(musicDetailFragment$c);
        }
    }

    private static final Unit b2(MusicDetailFragment object, String string2, String string3) {
        boolean bl;
        Object object2 = kx.a.a;
        String string4 = ((PageStatusFragment)object).getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string4);
        stringBuilder.append(" --> setContainer() --> onItemCLick{} --> subjectId = ");
        stringBuilder.append(string2);
        stringBuilder.append(" --> path = ");
        stringBuilder.append(string3);
        stringBuilder.append(" --> \u91cd\u7f6e\u6570\u636e\uff0c\u91cd\u65b0\u52a0\u8f7d");
        string4 = stringBuilder.toString();
        ((a)object2).a(string4);
        boolean bl2 = TextUtils.isEmpty(string2);
        if (bl2) {
            object = uh.b.a;
            int n8 = com.tn.lib.widget.R$string.error_load_failed;
            ((b$a)object).d(n8);
            return Unit.a;
        }
        object2 = nh.m.a;
        bl2 = ((nh.m)object2).e();
        if (!bl2 && (bl = TextUtils.isEmpty(string3))) {
            object = uh.b.a;
            int n9 = R$string.music_no_network;
            ((b$a)object).d(n9);
            return Unit.a;
        }
        super.e2(string2);
        return Unit.a;
    }

    private final void c1() {
        Object object = (ResourcesSeasonList)this.s1().z().f();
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
            String string2 = "MusicDetailFragment";
            String string3 = "checkPlayNextOrReplay \u662f\u5267\u96c6\uff0c\u5224\u65ad\u4e0b\u4e00\u96c6\u8fd8\u662f\u5b8c\u6210 ";
            a$a.f((a$a)object2, string2, string3, false, n14, null);
            object = (List)this.s1().s().f();
            if (object == null) {
                object = CollectionsKt.l();
            }
            if ((n13 = (object2 = (VideoDetailMediaSource)this.s1().x().f()) != null ? object.indexOf(object2) : -1) >= 0 && n13 < (n12 = (n11 = object.size()) - (n10 = 1))) {
                n9 = n10;
            }
        }
        if ((object = this.b) != null) {
            object.hasNextEpisode(n9 != 0);
        }
    }

    private final void c2(String string2) {
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        MusicDetailFragment$playDownloadMusic$1 musicDetailFragment$playDownloadMusic$1 = new MusicDetailFragment$playDownloadMusic$1(this, string2, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, musicDetailFragment$playDownloadMusic$1, 3, null);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private final void d1() {
        Object object = kx.c.a.b();
        int[] nArray = MusicDetailFragment$b.a;
        int n8 = ((Enum)object).ordinal();
        int n9 = 1;
        if ((n8 = nArray[n8]) == n9) {
            object = this.b;
            if (object == null) return;
            object.showReplay();
            return;
        }
        n9 = 2;
        if (n8 != n9) {
            n9 = 3;
            if (n8 == n9) {
                object = kx.a.a;
                String string2 = this.getClassTag();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(" --> checkPlayNextOrReplay() --> playerControl?.replay()");
                String string3 = stringBuilder.toString();
                ((a)object).a(string3);
                object = this.b;
                if (object == null) return;
                object.replay();
                return;
            }
            object = new NoWhenBranchMatchedException();
            throw object;
        }
        object = (jx.f)this.getMViewBinding();
        n9 = 0;
        Object var2_5 = null;
        if (object != null && (object = ((jx.f)object).o) != null && (object = ((MusicDetailListOperateView)object).getMusicDetailLikedFragment()) != null) {
            object = ((BaseMusicLikedFragment)object).v0();
        } else {
            n8 = 0;
            object = null;
        }
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (bl) {
            void var2_7;
            object = (jx.f)this.getMViewBinding();
            if (object != null && (object = ((jx.f)object).o) != null && (object = ((MusicDetailListOperateView)object).getMusicDetailLikedFragment()) != null && (object = ((BaseMusicLikedFragment)object).r0()) != null && (object = ((MusicLikedMultiItemEntity)object).getMusicLikedDbBean()) != null) {
                String string4 = ((MusicLikedDbBean)object).getSubjectId();
            }
            object = var2_7;
        }
        this.e2((String)object);
    }

    private static final void d2(MusicDetailFragment musicDetailFragment, VideoDetailStreamList object) {
        boolean bl;
        a$a a$a = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        String string2 = "playInfoObserver  playInfo==";
        charSequence.append(string2);
        charSequence.append(object);
        charSequence = charSequence.toString();
        boolean bl2 = true;
        String string3 = "MusicDetailFragment";
        a$a.c(string3, (String)charSequence, bl2);
        musicDetailFragment.x1();
        if (object == null && !(bl = ((nh.m)(object = nh.m.a)).e())) {
            musicDetailFragment.w2();
        } else {
            musicDetailFragment.h1();
        }
    }

    /*
     * Unable to fully structure code
     */
    private final void e1() {
        block20: {
            block19: {
                var1_1 = this;
                var2_2 = this.getContext();
                if (var2_2 == null) {
                    return;
                }
                var2_2 = this.d;
                var3_3 = 1;
                var4_4 = "";
                var5_5 = 0;
                if (var2_2 != null && (var2_2 = var2_2.getResourceDetector()) != null) {
                    var6_6 = var2_2.getResourceLink();
                    if (var6_6 == null) {
                        var6_6 = var4_4;
                    }
                    if ((var7_7 = var2_2.getResourceId()) != null) {
                        var4_4 = var7_7;
                    }
                    var8_8 = var2_2.isMultiResolution();
                    if (var8_8 == var3_3) {
                        var8_8 = var3_3;
                    } else {
                        var8_8 = 0;
                        var2_2 = null;
                    }
                    var9_9 = var6_6;
                } else {
                    var9_9 = var4_4;
                    var8_8 = 0;
                    var2_2 = null;
                }
                var6_6 = DownloadManagerApi.j;
                var7_7 = var6_6.a();
                var10_10 = var1_1.d;
                var11_11 = null;
                var10_10 = var10_10 != null ? var10_10.getSubjectId() : null;
                var12_12 = var1_1.d;
                if (var12_12 == null || (var13_13 = var12_12.isSeries()) != var3_3) {
                    var3_3 = 0;
                    var14_14 = null;
                }
                var8_8 = var7_7.w0((String)var10_10, (String)var4_4, (boolean)var3_3, (boolean)var8_8);
                if (var8_8 == 0) break block19;
                var2_2 = var1_1.d;
                if (var2_2 != null && (var10_10 = var2_2.getSubjectId()) != null) {
                    var7_7 = var6_6.a();
                    var11_11 = this.getContext();
                    Intrinsics.e(var11_11);
                    var15_15 = 8;
                    var16_16 = null;
                    var12_12 = "music_stream_detail";
                    var17_19 = null;
                    DownloadManagerApi.z0((DownloadManagerApi)var7_7, (String)var10_10, (Context)var11_11, (String)var12_12, null, var15_15, null);
                }
                break block20;
            }
            var2_2 = var1_1.d;
            var14_14 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
            if (var2_2 == null) ** GOTO lbl-1000
            var2_2 = var2_2.getSubjectType();
            var4_4 = SubjectType.SHORT_TV;
            var18_21 = var4_4.getValue();
            if (var2_2 != null && (var8_8 = var2_2.intValue()) == var18_21) {
                var16_17 = var6_6.a();
                var2_2 = this.getContext();
                Intrinsics.f(var2_2, var14_14);
                var19_22 = var2_2;
                var19_22 = (FragmentActivity)var2_2;
                var2_2 = var1_1.j;
                if (var2_2 != null && (var8_8 = var2_2.length()) != 0) {
                    var11_11 = var1_1.j;
                } else {
                    var2_2 = var1_1.d;
                    if (var2_2 != null) {
                        var11_11 = var2_2.getOps();
                    }
                }
                var2_2 = var1_1.d;
                var20_24 = 384;
                var21_25 = "music_stream_detail";
                var22_27 = "";
                var23_29 = "download_subject";
                var24_31 = true;
                DownloadManagerApi.e0(var16_17, (FragmentActivity)var19_22, var21_25, var22_27, (String)var11_11, var23_29, var24_31, (Subject)var2_2, null, null, var20_24, null);
            } else lbl-1000:
            // 2 sources

            {
                if ((var2_2 = (VideoDetailMediaSource)this.s1().x().f()) != null && (var18_21 = var2_2.getSe()) == (var25_33 = var1_1.q)) {
                    var5_5 = var2_2.getEp();
                }
                var6_6 = var6_6.a();
                var2_2 = this.getContext();
                Intrinsics.f(var2_2, var14_14);
                var7_7 = var2_2;
                var7_7 = (FragmentActivity)var2_2;
                var10_10 = var1_1.d;
                var2_2 = var1_1.j;
                if (var2_2 != null && (var8_8 = var2_2.length()) != 0) {
                    var2_2 = var1_1.j;
lbl87:
                    // 2 sources

                    while (true) {
                        var17_20 = var2_2;
                        break;
                    }
                } else {
                    var2_2 = var1_1.d;
                    if (var2_2 != null) {
                        var2_2 = var2_2.getOps();
                        ** continue;
                    }
                    var17_20 = null;
                }
                var16_18 = String.valueOf(var5_5);
                var19_23 = var1_1.l;
                var8_8 = var1_1.q;
                var24_32 = 768;
                var11_11 = "music_stream_detail";
                var12_12 = "";
                var21_26 = null;
                var22_28 = null;
                var23_30 = null;
                DownloadManagerApi.N((DownloadManagerApi)var6_6, (FragmentActivity)var7_7, (Subject)var10_10, (String)var11_11, (String)var12_12, (String)var17_20, (String)var9_9, var16_18, var19_23, null, false, var8_8, false, var24_32, null);
            }
        }
    }

    private final void e2(String object) {
        Object object2 = kx.a.a;
        String string2 = this.getClassTag();
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append(" --> playNext() --> subjectId = ");
        ((StringBuilder)object3).append((String)object);
        string2 = ((StringBuilder)object3).toString();
        ((a)object2).b(string2);
        int n8 = TextUtils.isEmpty((CharSequence)object);
        if (n8 != 0) {
            object = uh.b.a;
            n8 = com.tn.lib.widget.R$string.error_load_failed;
            ((b$a)object).d(n8);
            return;
        }
        this.i = object;
        this.d = null;
        this.G = null;
        this.s1().D();
        object2 = this.p1();
        int n9 = this.p;
        object = this.i;
        if (object == null) {
            object = "";
        }
        object3 = object;
        MovieDetailViewModel.T((MovieDetailViewModel)object2, n9, (String)object, null, 4, null);
        object = this.i;
        this.R1((String)object, true, "playNext()");
    }

    private final void f1() {
        boolean bl;
        this.v = bl = true;
        Object object = (jx.f)this.getMViewBinding();
        if (object != null && (object = ((jx.f)object).b) != null) {
            jg.c.g((View)object);
        }
    }

    private final void f2(DownloadBean downloadBean) {
        MusicDetailFragment musicDetailFragment = this;
        Object object = downloadBean;
        this.D = downloadBean;
        this.z2();
        String string2 = this.i;
        if (string2 != null) {
            Object object2 = PlayMimeType.DEFAULT;
            Object object3 = downloadBean.getSubjectName();
            CharSequence charSequence = "";
            Object object4 = object3 == null ? charSequence : object3;
            object3 = musicDetailFragment.t;
            Object object5 = object3 == null ? charSequence : object3;
            List list2 = this.u1(downloadBean);
            object3 = downloadBean.getCover();
            Object object6 = object3 == null ? charSequence : object3;
            object3 = downloadBean.getThumbnail();
            Object object7 = object3 == null ? charSequence : object3;
            int n8 = downloadBean.getSubjectType();
            String string3 = downloadBean.getOps();
            String string4 = downloadBean.getTitleName();
            object3 = object;
            Integer n9 = n8;
            int n10 = 32832;
            long l8 = 0L;
            String string5 = "music_stream_detail";
            String string6 = "";
            object = new go.a(string2, (PlayMimeType)((Object)object2), l8, 0, 0, (String)object4, null, (String)object5, string5, list2, (String)object6, (String)object7, string6, 0, n9, false, string4, string3, n10, null);
            object3 = musicDetailFragment.d;
            ((go.a)object).A((Subject)object3);
            object3 = kx.a.a;
            string2 = this.getClassTag();
            object2 = musicDetailFragment.b;
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append(string2);
            ((StringBuilder)charSequence).append(" --> playOfflineMusic() --> \u64ad\u653e\u672c\u5730\u6587\u4ef6 --> addDataSource = ");
            ((StringBuilder)charSequence).append(object);
            ((StringBuilder)charSequence).append(" -->  playerControl = ");
            ((StringBuilder)charSequence).append(object2);
            string2 = ((StringBuilder)charSequence).toString();
            ((a)object3).a(string2);
            object3 = musicDetailFragment.b;
            if (object3 != null) {
                object3.setDataSource((go.a)object);
            }
        }
    }

    private final void g1() {
        boolean bl;
        ViewParent viewParent;
        Object object = this.H;
        if (object != null && (object = ((jx.j)object).b()) != null && (viewParent = ((View)object).getParent()) != null && (bl = viewParent instanceof ViewGroup)) {
            viewParent = (ViewGroup)viewParent;
            ((ViewGroup)viewParent).removeView((View)object);
        }
    }

    private final void g2(VideoDetailStreamList videoDetailStreamList) {
        MusicDetailFragment musicDetailFragment = this;
        Object object = videoDetailStreamList;
        a a9 = kx.a.a;
        Object object2 = this.getClassTag();
        List list2 = this.d;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(" --> playStream() --> videoDetailStreamList = ");
        ((StringBuilder)object3).append(videoDetailStreamList);
        ((StringBuilder)object3).append(" --> mMovieDetailBean = ");
        ((StringBuilder)object3).append(list2);
        object2 = ((StringBuilder)object3).toString();
        a9.a((String)object2);
        object2 = null;
        list2 = videoDetailStreamList != null ? videoDetailStreamList.getStreams() : null;
        if (object != null) {
            int n8;
            object3 = list2;
            object3 = list2;
            if (object3 != null && (n8 = object3.isEmpty()) == 0) {
                int n9;
                object3 = (VideoDetailMediaSource)this.s1().x().f();
                if (object3 == null) {
                    return;
                }
                int n10 = ((VideoDetailMediaSource)object3).getEp();
                if (n10 == (n9 = videoDetailStreamList.getEp()) && (n8 = ((VideoDetailMediaSource)object3).getSe()) == (n10 = videoDetailStreamList.getSe())) {
                    Object object4;
                    long l8 = musicDetailFragment.z;
                    long l9 = 0L;
                    long l10 = l8 - l9;
                    n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
                    if (n8 > 0) {
                        object3 = this.getClassTag();
                        object4 = new StringBuilder();
                        ((StringBuilder)object4).append((String)object3);
                        ((StringBuilder)object4).append(" --> playStream() --> \u64ad\u653e\u5386\u53f2\u8fdb\u5ea6 --> AudioTrack -- seekTo = ");
                        ((StringBuilder)object4).append(l9);
                        object3 = ((StringBuilder)object4).toString();
                        a9.a((String)object3);
                    } else {
                        object3 = musicDetailFragment.A;
                        if (object3 != null && object3 != null && (n10 = videoDetailStreamList.getSe()) == (n8 = ((VideoDetailPlayBean)object3).getSe()) && (object3 = musicDetailFragment.A) != null && (n10 = videoDetailStreamList.getEp()) == (n8 = ((VideoDetailPlayBean)object3).getEp()) && ((n8 = musicDetailFragment.r) > 0 && (object3 = musicDetailFragment.A) != null && (n8 = ((VideoDetailPlayBean)object3).getSe()) == (n10 = musicDetailFragment.r) || (n8 = musicDetailFragment.r) <= 0)) {
                            object3 = this.s1();
                            ((VideoDetailViewModel)object3).n();
                        }
                    }
                    object3 = (VideoDetailStream)CollectionsKt.i0(list2);
                    PlayMimeType playMimeType = musicDetailFragment.o1((VideoDetailStream)object3);
                    object3 = (VideoDetailMediaSource)this.s1().x().f();
                    n10 = 0;
                    object4 = null;
                    int n11 = object3 != null ? (n9 = ((VideoDetailMediaSource)object3).getEp()) : 0;
                    int n12 = object3 != null ? (n8 = ((VideoDetailMediaSource)object3).getSe()) : 0;
                    String string2 = musicDetailFragment.i;
                    if (string2 != null && (object3 = musicDetailFragment.d) != null) {
                        int n13;
                        String string3 = ((Subject)object3).getTitle();
                        String string4 = "";
                        String string5 = string3 == null ? string4 : string3;
                        String string6 = videoDetailStreamList.getTitle();
                        object = musicDetailFragment.t;
                        Object object5 = object == null ? string4 : object;
                        List list3 = musicDetailFragment.w1(list2);
                        object = ((Subject)object3).getCover();
                        Object object6 = object != null && (object = ((Cover)object).getUrl()) != null ? object : string4;
                        object = ((Subject)object3).getCover();
                        Object object7 = object != null && (object = ((Cover)object).getThumbnail()) != null ? object : string4;
                        object = ((Subject)object3).getCover();
                        Object object8 = object != null && (object = ((Cover)object).getAverageHueLight()) != null ? object : string4;
                        object = ((Subject)object3).getDurationSeconds();
                        int n14 = object != null ? (n13 = ((Integer)object).intValue()) : 0;
                        object = ((Subject)object3).getSubjectType();
                        n13 = object != null ? (Integer)object : 1;
                        list2 = musicDetailFragment.d;
                        List list4 = list2 != null ? (list2 = ((Subject)((Object)list2)).getOps()) : null;
                        list2 = musicDetailFragment.d;
                        if (list2 != null) {
                            object2 = ((Subject)((Object)list2)).getTitle();
                        }
                        String string7 = object2;
                        object4 = object2;
                        Integer n15 = n13;
                        int n16 = 32768;
                        long l11 = 0L;
                        String string8 = "music_stream_detail";
                        object2 = new go.a(string2, playMimeType, l11, n11, n12, string5, string6, (String)object5, string8, list3, (String)object6, (String)object7, (String)object8, n14, n15, false, string7, (String)((Object)list4), n16, null);
                        object = musicDetailFragment.d;
                        ((go.a)object2).A((Subject)object);
                        object = musicDetailFragment.d;
                        if (object != null && (object = ((Subject)object).getDubs()) != null) {
                            list2 = ((go.a)object2).a();
                            object = (Collection)object;
                            list2.addAll(object);
                        }
                        this.z2();
                        object = this.getClassTag();
                        list2 = new StringBuilder();
                        ((StringBuilder)((Object)list2)).append((String)object);
                        ((StringBuilder)((Object)list2)).append(" --> playStream() --> playerControl?.setDataSource(playBean)");
                        object = ((StringBuilder)((Object)list2)).toString();
                        a9.a((String)object);
                        object = musicDetailFragment.b;
                        if (object != null) {
                            object.setDataSource((go.a)object2);
                        }
                    }
                }
                return;
            }
        }
        object2 = this.getClassTag();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(" --> playStream() --> \u7a7a\u8fd4\u56de --> videoDetailStreamList = ");
        ((StringBuilder)object3).append(object);
        ((StringBuilder)object3).append(" --> videoDetailStream = ");
        ((StringBuilder)object3).append(list2);
        object = ((StringBuilder)object3).toString();
        a9.b((String)object);
    }

    private final void h1() {
        fo.a a9 = this.b;
        if (a9 != null) {
            a9.removeNoNetError();
        }
        this.I = false;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void h2(Subject object) {
        PreVideoAddress preVideoAddress;
        int n8 = 0;
        Object object2 = null;
        Integer n9 = 0;
        Integer n10 = ((Subject)object).getDurationSeconds();
        if (n10 != null) {
            n8 = n10;
        }
        Object object3 = n8;
        long l8 = 0L;
        Long l9 = l8;
        object2 = ((Subject)object).getResourceDetector();
        if (object2 != null) {
            object2 = ((ResourceDetectors)object2).getDownloadUrl();
        } else {
            n8 = 0;
            object2 = null;
        }
        Object object4 = object2;
        String string2 = "";
        object2 = preVideoAddress;
        n10 = n9;
        preVideoAddress = new PreVideoAddress(n9, null, (Integer)object3, n9, n9, l9, n9, (String)object4, string2, n9);
        object2 = ((Subject)object).getStills();
        if (object2 == null) {
            object2 = ((Subject)object).getCover();
        }
        object3 = object2;
        int n11 = SubjectType.MUSIC.getValue();
        object2 = object4;
        object4 = new Trailer(n11, preVideoAddress, (Cover)object3, null, null, 24, null);
        object2 = ((Subject)object).getSubjectId();
        ((Trailer)object4).setSubjectId((String)object2);
        object = ((Subject)object).getTitle();
        ((Trailer)object4).setMusicName((String)object);
        this.i2((Trailer)object4);
    }

    private static final lj.c i1() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).p1();
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void i2(Trailer trailer) {
        Object object;
        MusicDetailFragment musicDetailFragment = this;
        this.z2();
        Object object2 = this.i;
        if (object2 != null && (object = this.d) != null) {
            String string2;
            int n8;
            PlayMimeType playMimeType = PlayMimeType.DEFAULT;
            Object object3 = ((Subject)object).getTitle();
            CharSequence charSequence = "";
            Object object4 = object3 == null ? charSequence : object3;
            object3 = musicDetailFragment.t;
            Object object5 = object3 == null ? charSequence : object3;
            List list2 = this.v1(trailer);
            object3 = trailer.getCover();
            Object object6 = object3 != null && (object3 = ((Cover)object3).getUrl()) != null ? object3 : charSequence;
            object3 = trailer.getCover();
            Object object7 = object3 != null && (object3 = ((Cover)object3).getThumbnail()) != null ? object3 : charSequence;
            object3 = ((Subject)object).getCover();
            Object object8 = object3 != null && (object3 = ((Cover)object3).getAverageHueLight()) != null ? object3 : charSequence;
            object3 = ((Subject)object).getDurationSeconds();
            if (object3 != null) {
                n8 = (Integer)object3;
            } else {
                n8 = 0;
                object3 = null;
            }
            int n9 = n8;
            object3 = ((Subject)object).getSubjectType();
            n8 = object3 != null ? (Integer)object3 : 1;
            String string3 = ((Subject)object).getOps();
            String string4 = ((Subject)object).getTitle();
            object = string2;
            Integer n10 = n8;
            int n11 = 32832;
            long l8 = 0L;
            go.a a9 = string2;
            string2 = "music_stream_detail";
            ((go.a)object)((String)object2, playMimeType, l8, 0, 0, (String)object4, null, (String)object5, string2, list2, (String)object6, (String)object7, (String)object8, n9, n10, false, string4, string3, n11, null);
            object = musicDetailFragment.d;
            object2 = a9;
            a9.A((Subject)object);
            object = kx.a.a;
            String string5 = this.getClassTag();
            object3 = musicDetailFragment.b;
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append(string5);
            ((StringBuilder)charSequence).append(" --> playTrailer() --> \u5f53\u524d\u6709\u7f51\u7edc\uff0c\u6ca1\u6709\u4e0b\u8f7d\u8d44\u6e90 --> \u64ad\u653e\u6d41\u5a92\u4f53\u6570\u636e --> addDataSource = ");
            ((StringBuilder)charSequence).append(a9);
            ((StringBuilder)charSequence).append(" -->  playerControl = ");
            ((StringBuilder)charSequence).append(object3);
            String string6 = ((StringBuilder)charSequence).toString();
            ((a)object).a(string6);
            object = musicDetailFragment.b;
            if (object != null) {
                object.setDataSource(a9);
            }
        }
    }

    public static /* synthetic */ Unit j0(MusicDetailFragment musicDetailFragment, ResourcesSeasonList resourcesSeasonList) {
        return MusicDetailFragment.Q1(musicDetailFragment, resourcesSeasonList);
    }

    private final void j1(VideoDetailMediaSource videoDetailMediaSource) {
        int n8;
        int n9;
        int n10;
        if (videoDetailMediaSource == null) {
            return;
        }
        Object object = (VideoDetailStreamList)this.s1().w().f();
        if (object != null && (n10 = ((VideoDetailStreamList)object).getSe()) == (n9 = videoDetailMediaSource.getSe()) && (n8 = ((VideoDetailStreamList)object).getEp()) == (n10 = videoDetailMediaSource.getEp())) {
            return;
        }
        object = this.b;
        if (object != null) {
            object.reset();
        }
        this.showLoading();
        this.s1().v(videoDetailMediaSource);
        this.c1();
    }

    private static final IPublishApi j2() {
        Object[] objectArray = new Object[]{};
        return (IPublishApi)TheRouter.d(IPublishApi.class, objectArray);
    }

    public static /* synthetic */ Unit k0(MusicDetailFragment musicDetailFragment, Integer n8) {
        return MusicDetailFragment.P1(musicDetailFragment, n8);
    }

    private final lj.c k1() {
        return (lj.c)this.h.getValue();
    }

    private static final Unit k2(MusicDetailFragment e9, boolean bl) {
        nh.m m8 = nh.m.a;
        boolean bl2 = m8.e();
        if (!bl2 && (bl2 = ((MusicDetailFragment)e9).C) && !bl && (e9 = ((Fragment)e9).getActivity()) != null) {
            ((Activity)((Object)e9)).finish();
        }
        return Unit.a;
    }

    public static /* synthetic */ IMemberApi l0() {
        return MusicDetailFragment.V1();
    }

    private static final void l1(MusicDetailFragment musicDetailFragment, View view) {
        musicDetailFragment.requireActivity().finish();
    }

    private final void l2() {
        long l8;
        Object object = this.D;
        if (object == null) {
            return;
        }
        object = this.b;
        long l9 = object != null && (object = object.getPlayer()) != null ? object.getCurrentPosition() : l8;
        long l10 = l9 - (l8 = 0L);
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
            l11 = 0;
            object = null;
            MusicDetailFragment$saveDownloadHistory$1 musicDetailFragment$saveDownloadHistory$1 = new MusicDetailFragment$saveDownloadHistory$1(this, l9, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, musicDetailFragment$saveDownloadHistory$1, n8, null);
        }
    }

    public static /* synthetic */ Unit m0(MusicDetailFragment musicDetailFragment, boolean bl) {
        return MusicDetailFragment.k2(musicDetailFragment, bl);
    }

    private final MusicLikedFragmentViewModel m1() {
        return (MusicLikedFragmentViewModel)this.g.getValue();
    }

    private final void m2() {
        Subject subject = this.d;
        if (subject != null) {
            View.OnClickListener onClickListener;
            Object object = (jx.f)this.getMViewBinding();
            if (object != null && (object = ((jx.f)object).l) != null) {
                onClickListener = new q(this, subject);
                ((View)object).setOnClickListener(onClickListener);
            }
            if ((object = (jx.f)this.getMViewBinding()) != null && (object = ((jx.f)object).u) != null) {
                onClickListener = new r(this, subject);
                ((View)object).setOnClickListener(onClickListener);
            }
        }
    }

    public static /* synthetic */ Unit n0(MusicDetailFragment musicDetailFragment, BitmapDrawable bitmapDrawable) {
        return MusicDetailFragment.q2(musicDetailFragment, bitmapDrawable);
    }

    private final IMemberApi n1() {
        return (IMemberApi)this.x.getValue();
    }

    private static final void n2(MusicDetailFragment musicDetailFragment, Subject subject, View view) {
        IPublishApi iPublishApi = musicDetailFragment.r1();
        if (iPublishApi != null) {
            String string2;
            String string3;
            Object object;
            Context context = view.getContext();
            Intrinsics.g(context, "getContext(...)");
            Object object2 = musicDetailFragment;
            object2 = musicDetailFragment.i;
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

    public static /* synthetic */ void o0(MusicDetailFragment musicDetailFragment, Subject subject, View view) {
        MusicDetailFragment.n2(musicDetailFragment, subject, view);
    }

    private final PlayMimeType o1(VideoDetailStream object) {
        boolean bl;
        object = ((VideoDetailStream)object).getFormat();
        Object object2 = Locale.ROOT;
        object = ((String)object).toUpperCase((Locale)object2);
        Intrinsics.g(object, "toUpperCase(...)");
        object2 = "DASH";
        boolean bl2 = Intrinsics.c(object, object2);
        object = bl2 ? PlayMimeType.DASH : ((bl = Intrinsics.c(object, object2 = "HLS")) ? PlayMimeType.HLS : PlayMimeType.DEFAULT);
        return object;
    }

    private static final void o2(MusicDetailFragment musicDetailFragment, Subject subject, View view) {
        IPublishApi iPublishApi = musicDetailFragment.r1();
        if (iPublishApi != null) {
            String string2;
            String string3;
            Object object;
            Context context = view.getContext();
            Intrinsics.g(context, "getContext(...)");
            Object object2 = musicDetailFragment;
            object2 = musicDetailFragment.i;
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

    public static /* synthetic */ IPublishApi p0() {
        return MusicDetailFragment.j2();
    }

    private final MovieDetailViewModel p1() {
        return (MovieDetailViewModel)this.e.getValue();
    }

    private final void p2(Subject subject) {
        block3: {
            Object object;
            block1: {
                block2: {
                    if (subject == null) break block1;
                    object = subject.getTrailer();
                    if ((object == null || (object = ((Trailer)object).getCover()) == null) && (object = subject.getStills()) == null) {
                        object = subject.getCover();
                    }
                    if (object == null) break block1;
                    int n8 = com.transsion.core.utils.e.f();
                    Object object2 = (jx.f)this.getMViewBinding();
                    if (object2 == null || (object2 = ((jx.f)object2).i) == null) break block2;
                    int n9 = ((ViewGroup)object2).getChildCount();
                    if (n9 != 0) break block1;
                    Object object3 = ((View)object2).getContext();
                    ImageView imageView = new ImageView((Context)object3);
                    object3 = ImageView.ScaleType.CENTER_CROP;
                    imageView.setScaleType((ImageView.ScaleType)((Object)object3));
                    int n10 = n8 * 9 / 16;
                    object3 = new FrameLayout.LayoutParams(n8, n10);
                    ((ViewGroup)object2).addView((View)imageView, (ViewGroup.LayoutParams)object3);
                    f$a f$a = ej.f.a;
                    object2 = ((Cover)object).getUrl();
                    String string2 = "";
                    object3 = object2 == null ? string2 : object2;
                    int n11 = 12;
                    n10 = 0;
                    object2 = f$a;
                    object2 = f$a.e(f$a, (String)object3, n8, false, false, n11, null);
                    object = ((Cover)object).getThumbnail();
                    Object object4 = object == null ? string2 : object;
                    com.transsion.base.image.blurhash.e e9 = com.transsion.base.image.blurhash.e.a;
                    object = this;
                    v v8 = new v(this);
                    int n12 = 6;
                    com.transsion.base.image.blurhash.e.d(e9, (String)object4, 0, 0, v8, n12, null);
                    object3 = imageView.getContext();
                    String string3 = "getContext(...)";
                    Intrinsics.g(object3, string3);
                    object3 = f$a.m((Context)object3);
                    object2 = ((f$b)object3).g((String)object2);
                    n9 = R$color.transparent;
                    object2 = ((f$b)object2).i(n9);
                    ((f$b)object2).d(imageView);
                    break block3;
                }
                object = this;
                return;
            }
            object = this;
        }
    }

    public static /* synthetic */ MusicLikedFragmentViewModel q0() {
        return MusicDetailFragment.U1();
    }

    private final VideoDetailMediaSource q1(VideoDetailPlayBean object, List list2) {
        int n8 = 1;
        Object object2 = null;
        if (object == null) {
            a$a a$a = lg.a.a;
            int n9 = this.r;
            Object object3 = new StringBuilder();
            ((StringBuilder)object3).append("getPlayingItem \u65e0\u5386\u53f2\u8bb0\u5f55\uff0cse:");
            ((StringBuilder)object3).append(n9);
            String string2 = ((StringBuilder)object3).toString();
            int n10 = 4;
            Object var10_17 = null;
            object3 = "MusicDetailFragment";
            int n11 = 0;
            Object var12_23 = null;
            a$a.f(a$a, (String)object3, string2, false, n10, null);
            n9 = this.r;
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
                    if (n13 != (n11 = this.r) || (n12 = ((VideoDetailMediaSource)object3).getEp()) != n8) continue;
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
            int n15 = this.r;
            String string3 = ", ep:";
            if (n14 != n15 && n15 > 0) {
                a$a a$a = lg.a.a;
                n14 = ((VideoDetailPlayBean)object).getSe();
                int n16 = ((VideoDetailPlayBean)object).getEp();
                n15 = this.r;
                int n17 = this.s;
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
                String string4 = "MusicDetailFragment";
                a$a.f(a$a, string4, (String)charSequence, false, n18, null);
                object = list2;
                object = ((Iterable)list2).iterator();
                while ((n14 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                    int n19;
                    Object t8 = object.next();
                    Object object4 = t8;
                    object4 = (VideoDetailMediaSource)t8;
                    int n20 = ((VideoDetailMediaSource)object4).getSe();
                    if (n20 != (n19 = this.r)) continue;
                    n15 = ((VideoDetailMediaSource)object4).getEp();
                    n20 = this.s;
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
                this.q = n8 = ((VideoDetailPlayBean)object).getSe();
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
                String string6 = "MusicDetailFragment";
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

    private static final Unit q2(MusicDetailFragment object, BitmapDrawable bitmapDrawable) {
        String string2 = "drawable";
        Intrinsics.h(bitmapDrawable, string2);
        object = (jx.f)((PageStatusFragment)object).getMViewBinding();
        if (object != null && (object = ((jx.f)object).i) != null) {
            ((View)object).setBackground(bitmapDrawable);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit r0(MusicDetailFragment musicDetailFragment, boolean bl) {
        return MusicDetailFragment.I1(musicDetailFragment, bl);
    }

    private final IPublishApi r1() {
        return (IPublishApi)this.y.getValue();
    }

    private final void r2(boolean bl) {
        Object object = this.d;
        if (object == null || (object = ((Subject)object).getSubjectType()) == null) {
            object = SubjectType.MOVIE;
            ((SubjectType)((Object)object)).getValue();
        }
        SubjectType.MUSIC.getValue();
    }

    public static /* synthetic */ void s0(MusicDetailFragment musicDetailFragment, View view) {
        MusicDetailFragment.D1(musicDetailFragment, view);
    }

    private final VideoDetailViewModel s1() {
        return (VideoDetailViewModel)this.f.getValue();
    }

    private final void s2() {
        View view;
        Object object = this.J;
        int n8 = 0;
        Object object2 = null;
        object = object != null ? ((View)object).getParent() : null;
        boolean bl = object instanceof ViewGroup;
        if ((object = bl ? (ViewGroup)object : null) != null) {
            view = this.J;
            ((ViewGroup)object).removeView(view);
        }
        if (bl = (object = this.J) instanceof ok.a) {
            object2 = object;
            object2 = (ok.a)object;
        }
        if (object2 != null) {
            object = "detail";
            ((ok.a)object2).setPageStyle((String)object);
        }
        if ((object = (jx.f)this.getMViewBinding()) != null && (object = ((jx.f)object).j) != null) {
            jg.c.k((View)object);
        }
        if ((object = (jx.f)this.getMViewBinding()) != null && (object = ((jx.f)object).j) != null) {
            ((ViewGroup)object).removeAllViews();
        }
        n8 = -1;
        object = new FrameLayout.LayoutParams(n8, n8);
        object2 = (jx.f)this.getMViewBinding();
        if (object2 != null && (object2 = ((jx.f)object2).j) != null) {
            view = this.J;
            ((ViewGroup)object2).addView(view, (ViewGroup.LayoutParams)object);
        }
    }

    private final void showLoading() {
        FrameLayout.LayoutParams layoutParams;
        Object object = this.getContext();
        if (object == null) {
            return;
        }
        Object object2 = this.H;
        if (object2 == null) {
            object = LayoutInflater.from((Context)object);
            object2 = (jx.f)this.getMViewBinding();
            object2 = object2 != null ? ((jx.f)object2).i : null;
            layoutParams = null;
            this.H = object = jx.j.c((LayoutInflater)object, (ViewGroup)object2, false);
        }
        if ((object = this.H) != null && (object = ((jx.j)object).b()) != null) {
            object2 = ((View)object).getParent();
            if (object2 == null && (object2 = (jx.f)this.getMViewBinding()) != null && (object2 = ((jx.f)object2).i) != null) {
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

    public static /* synthetic */ Unit t0(MusicDetailFragment musicDetailFragment, List list2) {
        return MusicDetailFragment.M1(musicDetailFragment, list2);
    }

    private final void t2(Subject subject) {
    }

    public static /* synthetic */ Unit u0(RestrictTipsDialog restrictTipsDialog, MusicDetailFragment musicDetailFragment, boolean bl) {
        return MusicDetailFragment.L1(restrictTipsDialog, musicDetailFragment, bl);
    }

    private final List u1(DownloadBean object) {
        go.c c9;
        ArrayList<go.c> arrayList = new ArrayList<go.c>();
        PlayMimeType playMimeType = PlayMimeType.DEFAULT;
        Object object2 = ((DownloadBean)object).getResourceId();
        String string2 = "";
        Object object3 = object2 == null ? string2 : object2;
        object2 = ((DownloadBean)object).getPath();
        Object object4 = object2 == null ? string2 : object2;
        object2 = ((DownloadBean)object).getSize();
        Object object5 = object2 != null && (object2 = ((Long)object2).toString()) != null ? object2 : string2;
        object = ((DownloadBean)object).getDuration();
        Object object6 = object != null && (object = ((Long)object).toString()) != null ? object : string2;
        object2 = c9;
        string2 = object3;
        object3 = object4;
        object4 = "";
        c9 = new go.c(playMimeType, string2, (String)object3, (String)object4, (String)object5, (String)object6, "", null, 128, null);
        arrayList.add(c9);
        return arrayList;
    }

    private final void u2(Subject subject) {
        MusicLikedFragmentViewModel musicLikedFragmentViewModel = this.m1();
        String string2 = subject.getSubjectId();
        t t8 = new t(this, subject);
        musicLikedFragmentViewModel.E(string2, t8);
    }

    public static /* synthetic */ Unit v0(MusicDetailFragment musicDetailFragment, Pair pair) {
        return MusicDetailFragment.N1(musicDetailFragment, pair);
    }

    private final List v1(Trailer object) {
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

    private static final Unit v2(MusicDetailFragment musicDetailFragment, Subject object, String string2) {
        String string3 = "path";
        Intrinsics.h(string2, string3);
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            musicDetailFragment.h2((Subject)object);
        } else {
            object = ((Subject)object).getSubjectId();
            musicDetailFragment.c2((String)object);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit w0(MusicDetailFragment musicDetailFragment, int n8) {
        return MusicDetailFragment.B1(musicDetailFragment, n8);
    }

    private final List w1(List object) {
        ArrayList<go.c> arrayList = new ArrayList<go.c>();
        if (object != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                VideoDetailStream videoDetailStream = (VideoDetailStream)object.next();
                PlayMimeType playMimeType = this.o1(videoDetailStream);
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

    private final void w2() {
        fo.a a9 = this.b;
        if (a9 != null) {
            a9.showNoNetError();
        }
        this.I = true;
    }

    public static /* synthetic */ lj.c x0() {
        return MusicDetailFragment.i1();
    }

    private final void x1() {
        int n8;
        int n9;
        Serializable serializable = this.d;
        if (serializable == null) {
            return;
        }
        serializable = (VideoDetailStreamList)this.s1().w().f();
        if (serializable == null) {
            return;
        }
        VideoDetailMediaSource videoDetailMediaSource = (VideoDetailMediaSource)this.s1().x().f();
        if (videoDetailMediaSource == null) {
            return;
        }
        VideoDetailStreamList videoDetailStreamList = this.G;
        int n10 = Intrinsics.c(serializable, videoDetailStreamList);
        if (n10 != 0) {
            return;
        }
        n10 = videoDetailMediaSource.getEp();
        if (n10 == (n9 = ((VideoDetailStreamList)serializable).getEp()) && (n8 = videoDetailMediaSource.getSe()) == (n10 = ((VideoDetailStreamList)serializable).getSe())) {
            this.G = serializable;
            this.g1();
            this.g2((VideoDetailStreamList)serializable);
        }
    }

    private final void x2() {
        Object object = nh.m.a;
        boolean bl = ((nh.m)object).e();
        if (bl) {
            return;
        }
        object = this.m1();
        String string2 = this.i;
        a0 a02 = new a0(this);
        ((MusicLikedFragmentViewModel)object).F(string2, a02);
    }

    public static /* synthetic */ Unit y0(MusicDetailFragment musicDetailFragment, Subject subject, String string2) {
        return MusicDetailFragment.v2(musicDetailFragment, subject, string2);
    }

    private final void y1() {
        Object object = (jx.f)this.getMViewBinding();
        if (object != null && (object = ((jx.f)object).b) != null) {
            l l8 = new l(this);
            ((View)object).setOnClickListener(l8);
        }
        if ((object = (jx.f)this.getMViewBinding()) != null && (object = ((jx.f)object).b) != null) {
            jg.c.k((View)object);
        }
        this.b1();
        object = (jx.f)this.getMViewBinding();
        if (object != null && (object = ((jx.f)object).b) != null) {
            jg.c.g((View)object);
        }
    }

    private static final Unit y2(MusicDetailFragment musicDetailFragment, boolean bl) {
        a a9 = kx.a.a;
        String string2 = musicDetailFragment.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> showNoNetworkLayout() --> \u5f53\u524d\u65e0\u7f51\u7edc\u4e14\u662f\u6536\u85cfMusic");
        string2 = stringBuilder.toString();
        a9.a(string2);
        musicDetailFragment.B2(true);
        return Unit.a;
    }

    public static /* synthetic */ void z0(MusicDetailFragment musicDetailFragment, View view) {
        MusicDetailFragment.z1(musicDetailFragment, view);
    }

    private static final void z1(MusicDetailFragment musicDetailFragment, View view) {
        a$a.f(lg.a.a, "MusicDetailFragment", "Click activity tip", false, 4, null);
        musicDetailFragment.v = true;
        Intrinsics.e(view);
        jg.c.g(view);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private final void z2() {
        void var2_8;
        int n8;
        Integer n9;
        Object object = this.b;
        if (object != null) {
            return;
        }
        object = this.getContext();
        if (object == null) {
            return;
        }
        Subject subject = this.d;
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
            LongVodPageType longVodPageType = LongVodPageType.MUSIC;
        }
        void var6_15 = var2_8;
        jx.f f9 = (jx.f)this.getMViewBinding();
        if (f9 != null) {
            LongVodPlayerView longVodPlayerView = new LongVodPlayerView((Context)object);
            object = var6_15.name();
            object2 = this.d;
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
            FrameLayout frameLayout = f9.g;
            LinearLayoutCompat linearLayoutCompat = f9.m.f;
            int n11 = 96;
            String string3 = "music_stream_detail";
            object2 = longVodPlayerView;
            fo.a$a.a(longVodPlayerView, string3, (LongVodPageType)var6_15, string2, frameLayout, linearLayoutCompat, null, null, n11, null);
            longVodPlayerView.setFeedBackVisible(true);
            object = this.a;
            longVodPlayerView.setFragmentId((String)object);
            object = f9.i;
            ((ViewGroup)object).addView(longVodPlayerView);
            boolean bl = this.B;
            longVodPlayerView.setMusicLikedFragment(bl);
            this.b = longVodPlayerView;
        }
        if ((object = this.d) != null) {
            this.K1((Subject)object);
        }
        if ((object = this.b) != null) {
            MusicDetailFragment$g musicDetailFragment$g = new MusicDetailFragment$g(this);
            object.setCallback(musicDetailFragment$g);
        }
    }

    public void R(Function0 function0) {
        this.E = function0;
    }

    public View getLoadingView() {
        Object object = LayoutInflater.from(this.requireContext());
        int n8 = R$layout.default_movie_detail_skeleton_drawing_layout;
        Object object2 = this.getFlStateView();
        object = ((LayoutInflater)object).inflate(n8, (ViewGroup)object2, false);
        n8 = R$id.ivBack;
        AppCompatImageView appCompatImageView = (AppCompatImageView)((View)object).findViewById(n8);
        object2 = new m(this);
        appCompatImageView.setOnClickListener((View.OnClickListener)object2);
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        com.transsion.baselib.report.l.a.g(this);
        Object object = this.requireActivity().getOnBackPressedDispatcher();
        Object object2 = new MusicDetailFragment$d(this);
        ((OnBackPressedDispatcher)object).i(this, (androidx.activity.u)object2);
        object = (jx.f)this.getMViewBinding();
        if (object != null) {
            object = ((jx.f)object).k;
            object2 = new d0(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public void initViewData() {
        int n8;
        Object object = (jx.f)this.getMViewBinding();
        Object object2 = null;
        if (object != null && (object = ((jx.f)object).v) != null) {
            object = ((View)object).getLayoutParams();
        } else {
            n8 = 0;
            object = null;
        }
        boolean bl = object instanceof ConstraintLayout$b;
        if (bl) {
            object2 = object;
            object2 = (ConstraintLayout$b)object;
        }
        if (object2 != null) {
            ((ViewGroup.MarginLayoutParams)object2).topMargin = n8 = com.blankj.utilcode.util.d.c();
        }
        if ((object = (jx.f)this.getMViewBinding()) != null && (object = ((jx.f)object).v) != null) {
            ((View)object).setLayoutParams((ViewGroup.LayoutParams)object2);
        }
        this.y1();
        this.C1();
        this.H1();
    }

    public void initViewModel() {
        LiveData liveData = this.p1().F();
        Function1 function1 = new g(this);
        MusicDetailFragment$f musicDetailFragment$f = new MusicDetailFragment$f(function1);
        liveData.j(this, musicDetailFragment$f);
        liveData = this.s1().u();
        function1 = new h(this);
        musicDetailFragment$f = new MusicDetailFragment$f(function1);
        liveData.j(this, musicDetailFragment$f);
        liveData = this.p1().K();
        function1 = new i(this);
        musicDetailFragment$f = new MusicDetailFragment$f(function1);
        liveData.j(this, musicDetailFragment$f);
        liveData = this.s1().z();
        function1 = new j(this);
        musicDetailFragment$f = new MusicDetailFragment$f(function1);
        liveData.j(this, musicDetailFragment$f);
        liveData = this.s1().s();
        function1 = new k(this);
        musicDetailFragment$f = new MusicDetailFragment$f(function1);
        liveData.j(this, musicDetailFragment$f);
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public void loadDefaultData() {
        super.loadDefaultData();
        String string2 = this.i;
        MusicDetailFragment.S1(this, string2, false, "loadDefaultData()", 2, null);
        this.x2();
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("music_stream_detail", false, 2, null);
        return b9;
    }

    public void onBackgroundStatusChange(boolean bl) {
        Object object;
        if (bl && (object = (jx.f)this.getMViewBinding()) != null && (object = ((jx.f)object).i) != null) {
            u u8 = new u(this);
            long l8 = 500L;
            ((View)object).postDelayed(u8, l8);
        }
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = kx.a.a;
        Object object2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> onCreate() --> \u97f3\u4e50\u8be6\u60c5\u9875");
        object2 = stringBuilder.toString();
        ((a)object).a((String)object2);
        object = nh.m.a;
        object2 = this.F;
        ((nh.m)object).l((nh.n)object2);
    }

    public void onDestroy() {
        boolean bl;
        super.onDestroy();
        Object object = MusicFloatManager.h;
        Object object2 = ((MusicFloatManager$a)object).b().w();
        String string2 = this.a;
        object2.remove(string2);
        boolean bl2 = this.u;
        if (!bl2 && (bl = (object = ((MusicFloatManager$a)object).b().w()).isEmpty()) && (object = this.b) != null) {
            object.release();
        }
        if ((object = this.b) != null) {
            object.onPageDestroy();
        }
        object = nh.m.a;
        object2 = this.F;
        ((nh.m)object).m((nh.n)object2);
        object = com.transsion.baselib.report.l.a;
        ((com.transsion.baselib.report.l)object).u(this);
        bl = this.B;
        if (bl) {
            object = kx.b.a;
            bl2 = false;
            object2 = null;
            ((kx.b)object).b(false);
        }
    }

    public void onPause() {
        fo.a a9;
        super.onPause();
        boolean bl = this.u;
        if (!bl && (a9 = this.b) != null) {
            a9.onViewPause();
        }
    }

    public void onResume() {
        super.onResume();
        fo.a a9 = this.b;
        if (a9 != null) {
            a9.onViewResume();
        }
    }

    public void onStop() {
        super.onStop();
        this.l2();
    }

    /*
     * WARNING - void declaration
     */
    public void receiveArguments() {
        int n8;
        void var5_28;
        int n9;
        int n10;
        void var5_22;
        void var5_19;
        void var5_16;
        void var5_12;
        void var5_9;
        Object object;
        Object object2;
        Object object3 = hj.i.a.i();
        this.t = object3;
        object3 = this.getArguments();
        int n92 = 0;
        String string2 = null;
        if (object3 != null) {
            object2 = "ops";
            object3 = ((BaseBundle)object3).getString((String)object2);
        } else {
            boolean n82 = false;
            object3 = null;
        }
        this.j = object3;
        object3 = this.getArguments();
        if (object3 != null) {
            object2 = "id";
            object3 = ((BaseBundle)object3).getString((String)object2);
        } else {
            boolean bl = false;
            object3 = null;
        }
        this.i = object3;
        object3 = this.getArguments();
        int n11 = 0;
        object2 = null;
        if (object3 != null) {
            object = "auto_download";
            boolean bl = ((BaseBundle)object3).getBoolean((String)object);
        } else {
            boolean bl = false;
            object3 = null;
        }
        this.m = var5_9;
        object3 = this.getArguments();
        if (object3 != null) {
            object = "auto_play";
            boolean bl = ((BaseBundle)object3).getBoolean((String)object);
        } else {
            boolean bl = false;
            object3 = null;
        }
        this.n = var5_12;
        object3 = this.getArguments();
        if (object3 != null) {
            object = "auto_play_resource_id";
            object3 = ((BaseBundle)object3).getString((String)object);
        } else {
            boolean bl = false;
            object3 = null;
        }
        this.o = object3;
        object3 = this.getArguments();
        if (object3 != null) {
            object = "yy_preload_id";
            int n12 = ((BaseBundle)object3).getInt((String)object);
        } else {
            boolean bl = false;
            object3 = null;
        }
        this.p = var5_16;
        object = this.p1();
        int n13 = this.p;
        object3 = this.i;
        String string3 = "";
        Object object4 = object3 == null ? string3 : object3;
        int n14 = 4;
        MovieDetailViewModel.T((MovieDetailViewModel)object, n13, (String)object4, null, n14, null);
        object3 = this.getArguments();
        if (object3 != null) {
            string2 = ((BaseBundle)object3).getString("module_name");
        }
        this.l = string2;
        object3 = this.getArguments();
        if (object3 != null) {
            string2 = "season";
            int n15 = ((BaseBundle)object3).getInt(string2);
        } else {
            boolean bl = false;
            object3 = null;
        }
        this.r = var5_19;
        object3 = this.getArguments();
        if (object3 != null) {
            string2 = "episode";
            int n16 = ((BaseBundle)object3).getInt(string2);
        } else {
            boolean bl = false;
            object3 = null;
        }
        this.s = var5_22;
        int n17 = this.r;
        n92 = 1;
        if (n17 <= 0) {
            n10 = n92;
        }
        this.q = n10;
        object3 = this.getArguments();
        if (object3 != null && (n9 = ((BaseBundle)object3).getBoolean((String)(object = "is_music_liked_fragment"))) == n92) {
            int n18 = n92;
        } else {
            boolean bl = false;
            object3 = null;
        }
        this.B = var5_28;
        object3 = this.getArguments();
        if (object3 != null && (n8 = ((BaseBundle)object3).getBoolean((String)(object = "is_music_float_view_click"))) == n92) {
            n11 = n92;
        }
        this.C = n11;
        object3 = this.getLogViewConfig();
        if (object3 != null && (object3 = ((hj.b)object3).g()) != null) {
            string2 = this.i;
            if (string2 != null) {
                string3 = string2;
            }
            string2 = "subject_id";
            object3.put(string2, string3);
        }
        object3 = this.m1();
        string2 = this.i;
        object2 = new e0(this);
        ((MusicLikedFragmentViewModel)object3).F(string2, (Function1)object2);
    }

    public void retryLoadData() {
        Subject subject = this.d;
        if (subject == null) {
            LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
            subject = null;
            MusicDetailFragment$retryLoadData$1 musicDetailFragment$retryLoadData$1 = new MusicDetailFragment$retryLoadData$1(this, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, musicDetailFragment$retryLoadData$1, n8, null);
        }
    }

    public jx.f t1(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = jx.f.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

