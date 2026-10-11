/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.app.Activity;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.OrientationEventListener;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import ao.e;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.view.MemberGuideBannerView;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baselib.helper.ScreenRotationHelper;
import com.transsion.baselib.report.l$a;
import com.transsion.baselib.utils.PlayMode;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.music.MusicFloatManager;
import com.transsion.baseui.music.MusicFloatManager$a;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.player.config.RenderType;
import com.transsion.player.enum.ScaleMode;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.R$array;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.layer.BaseLayer;
import com.transsion.postdetail.layer.a;
import com.transsion.postdetail.layer.listener.LayerFlag;
import com.transsion.postdetail.layer.local.LocalUiType;
import com.transsion.postdetail.layer.local.LocalVideoMiddleLayer;
import com.transsion.postdetail.layer.local.g1;
import com.transsion.postdetail.layer.local.u0;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$a;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$b;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$c;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$d;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$e;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$f;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$g;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$localVideoPrepare$1;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$playerListener$1;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$save$1;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$screenHelper$2$1;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$screenHelper$2$2;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$setSubtitle$1;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.postdetail.ui.fragment.a0;
import com.transsion.postdetail.ui.fragment.b0;
import com.transsion.postdetail.ui.fragment.c0;
import com.transsion.postdetail.ui.fragment.d0;
import com.transsion.postdetail.ui.fragment.e0;
import com.transsion.postdetail.ui.fragment.f0;
import com.transsion.postdetail.ui.fragment.g0;
import com.transsion.postdetail.ui.fragment.h0;
import com.transsion.postdetail.ui.fragment.i0;
import com.transsion.postdetail.ui.fragment.j0;
import com.transsion.postdetail.ui.fragment.k0;
import com.transsion.postdetail.ui.fragment.l0;
import com.transsion.postdetail.ui.fragment.m0;
import com.transsion.postdetail.ui.fragment.n0;
import com.transsion.postdetail.ui.fragment.o0;
import com.transsion.postdetail.ui.fragment.p;
import com.transsion.postdetail.ui.fragment.p0;
import com.transsion.postdetail.ui.fragment.q;
import com.transsion.postdetail.ui.fragment.q0;
import com.transsion.postdetail.ui.fragment.r;
import com.transsion.postdetail.ui.fragment.s;
import com.transsion.postdetail.ui.fragment.t;
import com.transsion.postdetail.ui.fragment.u;
import com.transsion.postdetail.ui.fragment.v;
import com.transsion.postdetail.ui.fragment.w;
import com.transsion.postdetail.ui.fragment.x;
import com.transsion.postdetail.ui.fragment.y;
import com.transsion.postdetail.ui.fragment.z;
import com.transsion.postdetail.util.LocalFloatManager;
import com.transsion.postdetail.util.LocalVideoAdHelper;
import com.transsion.postdetail.util.n;
import com.transsion.postdetail.util.o;
import com.transsion.push.api.IPushProvider;
import com.transsion.rewardscenterapi.IRewardsCenterApi;
import com.transsion.rewardscenterapi.Lottery;
import com.transsion.rewardscenterapi.RewardsCenterData;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsion.subtitle.VideoSubtitleControl;
import com.transsion.subtitle.h;
import com.transsion.subtitle.h$b;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.util.DownloadUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Reflection;
import kotlin.random.Random;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;
import lg.a$a;
import lj.b;
import lj.b$a;
import mo.c;
import mo.d;
import nh.m;
import ox.b$b;
import so.l;

public final class LocalVideoDetailFragment
extends PageStatusFragment
implements f,
l$a {
    public static final LocalVideoDetailFragment$a k0;
    private int A;
    private int B;
    private List C;
    private final Lazy D;
    private final Lazy E;
    private final Lazy F;
    private boolean G;
    private boolean H;
    private long I;
    private boolean J;
    private boolean K;
    private boolean L;
    private AtomicInteger M;
    private VideoSubtitleControl N;
    private final int O;
    private final Lazy P;
    private LocalUiType Q;
    private boolean R;
    private LocalVideoAdHelper S;
    private PlayError T;
    private boolean U;
    private boolean V;
    private final Lazy W;
    private final Handler X;
    private String Y;
    private final Lazy Z;
    private final String a;
    private final Lazy a0;
    private g b;
    private boolean b0;
    private ORPlayerView c;
    private final int c0;
    private com.transsion.postdetail.layer.local.c0 d;
    private String d0;
    private String e;
    private final Lazy e0;
    private String f;
    private final LocalVideoDetailFragment$playerListener$1 f0;
    private String g;
    private final Runnable g0;
    private String h;
    private final LocalVideoDetailFragment$b h0;
    private String i;
    private final Runnable i0;
    private String j;
    private LocalUiType j0;
    private String k;
    private String l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private DownloadBean r;
    private final Lazy s;
    private final Handler t;
    private final Lazy u;
    private long v;
    private float w;
    private long x;
    private int y;
    private int z;

    static {
        LocalVideoDetailFragment$a localVideoDetailFragment$a;
        k0 = localVideoDetailFragment$a = new LocalVideoDetailFragment$a(null);
    }

    public LocalVideoDetailFragment() {
        int n8;
        int n9;
        this.a = "LocalVideoDetail";
        Object object = "";
        this.e = object;
        this.f = object;
        this.g = object;
        this.h = object;
        this.i = object;
        this.j = object;
        this.k = object;
        this.l = object;
        this.p = n9 = 1;
        this.q = n9;
        Object object2 = new p();
        this.s = object2 = LazyKt.b((Function0)object2);
        Object object3 = Looper.getMainLooper();
        this.t = object2 = new Handler((Looper)object3);
        object2 = LazyThreadSafetyMode.NONE;
        object3 = new j0();
        this.u = object3 = LazyKt.a((LazyThreadSafetyMode)((Object)object2), (Function0)object3);
        this.A = n8 = -1;
        this.B = n8;
        object3 = new ArrayList();
        this.C = object3;
        object3 = new k0();
        this.D = object3 = LazyKt.b((Function0)object3);
        object3 = new l0();
        this.E = object3 = LazyKt.b((Function0)object3);
        object3 = new m0(this);
        this.F = object3 = LazyKt.b((Function0)object3);
        this.M = object3 = new AtomicInteger(0);
        this.O = 15000;
        object3 = new n0();
        object2 = LazyKt.a((LazyThreadSafetyMode)((Object)object2), (Function0)object3);
        this.P = object2;
        object2 = new LocalVideoAdHelper();
        this.S = object2;
        this.U = n9;
        Object object4 = Reflection.b(com.transsion.postdetail.ui.dialog.o.class);
        object2 = new LocalVideoDetailFragment$special$$inlined$activityViewModels$default$1(this);
        object3 = new LocalVideoDetailFragment$special$$inlined$activityViewModels$default$2(this);
        this.W = object4 = FragmentViewModelLazyKt.a(this, (KClass)object4, (Function0)object2, (Function0)object3);
        object2 = Looper.getMainLooper();
        this.X = object4 = new Handler((Looper)object2);
        object4 = new o0();
        this.Z = object4 = LazyKt.b((Function0)object4);
        object4 = new p0();
        this.a0 = object4 = LazyKt.b((Function0)object4);
        this.c0 = n9 = com.blankj.utilcode.util.d.c();
        this.d0 = object;
        object = new q0(this);
        this.e0 = object = LazyKt.b((Function0)object);
        this.f0 = object = new LocalVideoDetailFragment$playerListener$1(this);
        this.g0 = object = new q(this);
        this.h0 = object = new LocalVideoDetailFragment$b(this);
        this.i0 = object = new a0(this);
        object = LocalUiType.MIDDLE;
        this.j0 = object;
    }

    public static /* synthetic */ void A0(LocalVideoDetailFragment localVideoDetailFragment, View view) {
        LocalVideoDetailFragment.E2(localVideoDetailFragment, view);
    }

    public static final /* synthetic */ void A1(LocalVideoDetailFragment localVideoDetailFragment, boolean bl) {
        localVideoDetailFragment.n = bl;
    }

    private final void A2() {
        this.z2();
        this.B2();
        this.K2();
        boolean bl = true;
        this.C2(bl);
        this.U2();
        this.initAudioListener();
        Object object = this.r;
        this.R2((DownloadBean)object);
        this.F2();
        this.initAd();
        this.S2();
        object = MusicFloatManager.h.b().q();
        if (object != null) {
            String string2 = "local_detail";
            ((MediaItem)object).setPageName(string2);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void A3(DownloadBean downloadBean, boolean bl) {
        boolean bl2;
        Object object;
        int n8;
        float f9;
        float f10;
        LocalVideoDetailFragment localVideoDetailFragment = this;
        int n9 = 1;
        float f11 = Float.MIN_VALUE;
        LinkedHashMap<Integer, Integer> linkedHashMap = new LinkedHashMap<Integer, Integer>();
        long l8 = this.x;
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        long l11 = 10000L;
        if (l10 > 0) {
            long l12 = this.v;
            f10 = l12;
            f9 = l8;
            f10 /= f9;
            f9 = l11;
            n8 = (int)(f10 *= f9);
        } else {
            n8 = 0;
            object = null;
            f9 = 0.0f;
        }
        Iterator iterator = ((Iterable)downloadBean.getDownloadRanges()).iterator();
        l10 = 0;
        f10 = 0.0f;
        int n10 = 0;
        while (bl2 = iterator.hasNext()) {
            float f12;
            Integer n11;
            int n12;
            DownloadRange downloadRange = (DownloadRange)iterator.next();
            long l13 = downloadRange.getStart();
            float f13 = l13;
            Long l14 = downloadBean.getSize();
            Intrinsics.e(l14);
            long l15 = l14;
            float f14 = l15;
            f13 /= f14;
            f14 = l11;
            int n13 = (int)(f13 *= f14);
            long l16 = downloadRange.getProgress();
            long l17 = l16 == l9 ? 0 : (l16 < l9 ? -1 : 1);
            if (l17 == false) {
                n12 = 0;
                n11 = null;
                f12 = 0.0f;
            } else {
                l9 = downloadRange.totalProgress();
                f12 = l9;
                Long l18 = downloadBean.getSize();
                Intrinsics.e(l18);
                l11 = l18;
                float f15 = l11;
                f12 = f12 / f15 * f14;
                n12 = (int)f12;
            }
            if (l10 != false) {
                n10 = n9;
                if (n8 < n13) {
                    if (n12 < n8) {
                        n12 = n8;
                        n13 = n8;
                    } else {
                        n13 = n8;
                    }
                }
                l10 = 0;
                f10 = 0.0f;
            }
            if (n8 > 0 && n10 == 0 && n8 > n12) {
                l10 = n9;
                f10 = f11;
            }
            Integer n14 = n13;
            n11 = n12;
            linkedHashMap.put(n14, n11);
            l9 = 0L;
            l11 = 10000L;
        }
        if (bl) {
            a$a a$a = lg.a.a;
            Object object2 = localVideoDetailFragment.a;
            object = new StringBuilder();
            String string2 = "start setDownloadedProgress, progressList = ";
            ((StringBuilder)object).append(string2);
            ((StringBuilder)object).append(linkedHashMap);
            String string3 = ((StringBuilder)object).toString();
            int n15 = 4;
            a$a.f(a$a, (String)object2, string3, false, n15, null);
            object2 = localVideoDetailFragment.t;
            object = new f0(localVideoDetailFragment, linkedHashMap);
            long l19 = 1000L;
            ((Handler)object2).postDelayed((Runnable)object, l19);
            return;
        }
        localVideoDetailFragment.t.removeCallbacksAndMessages(null);
        object = this.j2();
        LayerFlag layerFlag = LayerFlag.DOWNLOAD_PROGRESS;
        Object[] objectArray = new Object[n9];
        objectArray[0] = linkedHashMap;
        ((a)object).h(layerFlag, objectArray);
    }

    public static /* synthetic */ Unit B0(LocalVideoDetailFragment localVideoDetailFragment, String string2, String string3, int n8) {
        return LocalVideoDetailFragment.N2(localVideoDetailFragment, string2, string3, n8);
    }

    public static final /* synthetic */ void B1(LocalVideoDetailFragment localVideoDetailFragment, long l8) {
        localVideoDetailFragment.x = l8;
    }

    private final void B2() {
        int n8;
        Object object = new com.transsion.postdetail.layer.local.c0();
        this.d = object;
        ((com.transsion.postdetail.layer.local.c0)object).g();
        object = this.d;
        if (object != null) {
            n8 = this.B;
            ((com.transsion.postdetail.layer.local.c0)object).C(n8);
        }
        if ((object = this.d) != null) {
            n8 = this.A;
            ((com.transsion.postdetail.layer.local.c0)object).B(n8);
        }
        object = this.j2();
        LayerFlag layerFlag = LayerFlag.LAYER_EVENT;
        LocalVideoDetailFragment$c localVideoDetailFragment$c = new LocalVideoDetailFragment$c(this);
        Object[] objectArray = new Object[]{localVideoDetailFragment$c};
        ((a)object).h(layerFlag, objectArray);
    }

    private static final void B3(LocalVideoDetailFragment object, Map map2) {
        object = ((LocalVideoDetailFragment)object).j2();
        LayerFlag layerFlag = LayerFlag.DOWNLOAD_PROGRESS;
        Object[] objectArray = new Object[]{map2};
        ((a)object).h(layerFlag, objectArray);
    }

    public static /* synthetic */ void C0(LocalVideoDetailFragment localVideoDetailFragment, Ref$LongRef ref$LongRef) {
        LocalVideoDetailFragment.p3(localVideoDetailFragment, ref$LongRef);
    }

    public static final /* synthetic */ void C1(LocalVideoDetailFragment localVideoDetailFragment, PlayError playError) {
        localVideoDetailFragment.T = playError;
    }

    private final void C2(boolean bl) {
        int n8;
        long l8;
        LocalVideoDetailFragment localVideoDetailFragment = this;
        int n9 = 2;
        int n10 = 1;
        Object object = this.g2();
        Object object2 = this.h0;
        object.e((lj.m0)object2);
        object = DownloadEsHelper.m.a();
        object2 = this.h;
        this.r = object = ((DownloadEsHelper)object).q((String)object2);
        int n11 = object != null ? ((DownloadBean)object).isSeries() : this.q;
        localVideoDetailFragment.q = n11;
        object = localVideoDetailFragment.k;
        int n12 = object.length();
        Object object3 = "";
        if (n12 == 0 && ((object = localVideoDetailFragment.r) == null || (object = ((DownloadBean)object).getSubjectId()) == null)) {
            object = object3;
        }
        localVideoDetailFragment.k = object;
        object = localVideoDetailFragment.j;
        n12 = object.length();
        if (n12 == 0 && ((object = localVideoDetailFragment.r) == null || (object = ((DownloadBean)object).getPostId()) == null)) {
            object = object3;
        }
        localVideoDetailFragment.j = object;
        object = localVideoDetailFragment.l;
        object2 = "push";
        n11 = Intrinsics.c(object, object2);
        if (n11 != 0 && ((object = localVideoDetailFragment.r) == null || object != null && (n11 = ((DownloadBean)object).getStatus()) == (n12 = 7) || (object = localVideoDetailFragment.r) != null && (n11 = ((DownloadBean)object).getStatus()) == 0)) {
            object = uh.b.a;
            n12 = R$string.video_has_delete_tip;
            ((uh.b$a)object).d(n12);
            object = this.getActivity();
            if (object != null) {
                ((Activity)object).finish();
            }
        }
        object = this.j2();
        object2 = LayerFlag.UPDATE_DOWNLOAD_DATA;
        Object object4 = localVideoDetailFragment.r;
        Object object5 = localVideoDetailFragment.l;
        Object object6 = bl;
        int n13 = 3;
        Object object7 = new Object[n13];
        object7[0] = object4;
        object7[n10] = object5;
        object7[n9] = object6;
        ((a)object).h((LayerFlag)((Object)object2), object7);
        object = localVideoDetailFragment.N;
        if (object != null) {
            object2 = localVideoDetailFragment.r;
            ((VideoSubtitleControl)object).j0((DownloadBean)object2);
        }
        if ((object = localVideoDetailFragment.d) != null) {
            object2 = localVideoDetailFragment.r;
            object4 = localVideoDetailFragment.l;
            ((com.transsion.postdetail.layer.local.c0)object).A((DownloadBean)object2, (String)object4);
        }
        if ((n11 = (int)(localVideoDetailFragment.m ? 1 : 0)) != 0) {
            object = localVideoDetailFragment.r;
            long l9 = object != null ? ((DownloadBean)object).getProgress() : 0L;
            l8 = 0x100000L;
            n11 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
            if (n11 > 0 && (n11 = (int)(localVideoDetailFragment.n ? 1 : 0)) == 0) {
                object4 = lg.a.a;
                object5 = localVideoDetailFragment.a;
                n8 = 4;
                object6 = "3--------initDownloadBean, start video";
                n13 = 0;
                object7 = null;
                a$a.f((a$a)object4, (String)object5, (String)object6, false, n8, null);
                this.c2();
            }
        }
        this.E3();
        if (bl) {
            int n14;
            int n15;
            object = this.j2();
            object2 = LayerFlag.REQUEST_FORYOU;
            object4 = localVideoDetailFragment.r;
            if (object4 != null && (n15 = (int)(((DownloadBean)object4).isInnerRes() ? 1 : 0)) == n10 && (n15 = (object4 = localVideoDetailFragment.k).length()) != 0) {
                n15 = 0;
                object4 = null;
            } else {
                n15 = n10;
            }
            object4 = n15 != 0;
            object5 = localVideoDetailFragment.r;
            if (object5 != null && (n14 = ((DownloadBean)object5).isInnerRes()) == n10 && (n14 = (object5 = localVideoDetailFragment.k).length()) > 0) {
                object5 = localVideoDetailFragment.k;
            } else {
                object5 = localVideoDetailFragment.r;
                if (object5 == null || (object5 = ((DownloadBean)object5).getName()) == null) {
                    object5 = object3;
                }
            }
            object6 = new Object[n9];
            object6[0] = object4;
            object6[n10] = object5;
            ((a)object).h((LayerFlag)((Object)object2), object6);
            n11 = localVideoDetailFragment.q ? 1 : 0;
            if (n11 != 0) {
                object = this.j2();
                object2 = LayerFlag.SERIES_INIT;
                object4 = localVideoDetailFragment.k;
                object5 = localVideoDetailFragment.h;
                object6 = new Object[n9];
                object6[0] = object4;
                object6[n10] = object5;
                ((a)object).h((LayerFlag)((Object)object2), object6);
                this.J2();
            }
        }
        if ((n11 = (int)(localVideoDetailFragment.m ? 1 : 0)) != 0 && (n11 = (int)(((m)(object = nh.m.a)).e() ? 1 : 0)) == 0) {
            object = localVideoDetailFragment.t;
            object2 = localVideoDetailFragment.i0;
            l8 = 6000L;
            ((Handler)object).postDelayed((Runnable)object2, l8);
        }
        if ((object = localVideoDetailFragment.N) != null) {
            object2 = this.h2();
            ((VideoSubtitleControl)object).r0((List)object2);
        }
        object = localVideoDetailFragment.S;
        object2 = localVideoDetailFragment.r;
        ((LocalVideoAdHelper)object).v2((DownloadBean)object2);
        object = (l)this.getMViewBinding();
        if (object != null && (object = ((l)object).l) != null && (object = ((so.b0)object).f) != null) {
            Object object8;
            Object object9;
            ((View)object).setVisibility(0);
            object2 = ti.n.a.b();
            localVideoDetailFragment.d0 = object2;
            object2 = new u(localVideoDetailFragment, (MemberGuideBannerView)object);
            ((MemberGuideBannerView)object).setRefreshMemberInfo((Function0)object2);
            object2 = localVideoDetailFragment.r;
            Object object10 = null;
            if (object2 != null) {
                object9 = object2 = ((DownloadBean)object2).getSubjectId();
            } else {
                n8 = 0;
                object9 = null;
            }
            object7 = localVideoDetailFragment.d0;
            object2 = new Object[]{};
            object4 = IPremiumApi.class;
            object2 = (IPremiumApi)TheRouter.d(object4, (Object[])object2);
            if (object2 != null) {
                n12 = object2.c() ? 1 : 0;
                object8 = object2 = Boolean.valueOf(n12 != 0);
            } else {
                object8 = null;
            }
            object2 = new Object[]{};
            object2 = (IPremiumApi)TheRouter.d(object4, (Object[])object2);
            Object object11 = object2 != null ? (object2 = object2.o()) : null;
            object2 = new Object[]{};
            object2 = (IPremiumApi)TheRouter.d(object4, (Object[])object2);
            if (object2 != null) {
                n12 = object2.u();
                object2 = n12 != 0;
            } else {
                n12 = 0;
                object2 = null;
            }
            int n16 = 16;
            object5 = "local_video_detail";
            object6 = "video_detail/vip_banner";
            object4 = object;
            n10 = 0;
            object10 = object2;
            MemberGuideBannerView.setMemberInfo$default((MemberGuideBannerView)object, (String)object5, (String)object6, (String)object7, (String)object9, false, (Boolean)object8, (Integer)object11, (Boolean)object2, n16, null);
            n12 = 0;
            ((MemberGuideBannerView)object).setRadius(0.0f);
            object4 = new Object[]{};
            object2 = (IRewardsCenterApi)TheRouter.d(IRewardsCenterApi.class, (Object[])object4);
            object10 = object2 != null ? object2.a() : null;
            if (object10 == null || (object2 = ((RewardsCenterData)object10).getLottery()) == null || (object2 = ((Lottery)object2).getActivityId()) == null) {
                object2 = "0";
            }
            if ((n12 = Integer.parseInt((String)object2)) > 0) {
                n12 = 1;
            } else {
                n12 = 0;
                object2 = null;
            }
            object10 = object10 != null && (object4 = ((RewardsCenterData)object10).getLottery()) != null ? ((Lottery)object4).getBgImage() : null;
            MemberGuideBannerView.setZeroTreasureVisible$default((MemberGuideBannerView)object, n12 != 0, false, n9, null);
            if (n12 != 0) {
                if (object10 != null) {
                    object3 = object10;
                }
                ((MemberGuideBannerView)object).setZeroTreasureIcon((String)object3);
            }
            v v8 = new v(localVideoDetailFragment);
            ((MemberGuideBannerView)object).setBtnClickListener(v8);
        }
    }

    public static /* synthetic */ Unit D0(DubsInfo dubsInfo) {
        return LocalVideoDetailFragment.O2(dubsInfo);
    }

    public static final /* synthetic */ void D1(LocalVideoDetailFragment localVideoDetailFragment, boolean bl) {
        localVideoDetailFragment.V = bl;
    }

    private static final Unit D2(LocalVideoDetailFragment object, MemberGuideBannerView memberGuideBannerView) {
        Object object2;
        Object[] objectArray;
        Object object3 = ((LocalVideoDetailFragment)object).r;
        Boolean bl = null;
        if (object3 != null) {
            object3 = ((DownloadBean)object3).getSubjectId();
            objectArray = object3;
        } else {
            objectArray = null;
        }
        String string2 = ((LocalVideoDetailFragment)object).d0;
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
        memberGuideBannerView.setMemberInfo("local_video_detail", "video_detail/vip_banner", string2, (String)objectArray, true, (Boolean)object2, (Integer)object5, bl);
        return Unit.a;
    }

    public static /* synthetic */ void E0(LocalVideoDetailFragment localVideoDetailFragment) {
        LocalVideoDetailFragment.b3(localVideoDetailFragment);
    }

    public static final /* synthetic */ void E1(LocalVideoDetailFragment localVideoDetailFragment, String string2) {
        localVideoDetailFragment.e = string2;
    }

    private static final void E2(LocalVideoDetailFragment object, View object2) {
        object2 = new Object[]{};
        Class<IPremiumApi> clazz = IPremiumApi.class;
        if ((object2 = (IPremiumApi)TheRouter.d(clazz, (Object[])object2)) != null) {
            clazz = ((LocalVideoDetailFragment)object).l;
            String string2 = ti.n.a.b();
            object = ((LocalVideoDetailFragment)object).k;
            String string3 = "video_detail/vip_banner";
            object2.j((String)((Object)clazz), string2, string3, (String)object);
        }
    }

    private final void E3() {
        boolean bl;
        boolean bl2;
        DownloadBean downloadBean = this.r;
        if (downloadBean != null && (bl2 = downloadBean.isVideo()) == (bl = true) && ((downloadBean = this.r) == null || (bl2 = downloadBean.isMusic()) != bl)) {
            kotlinx.coroutines.n0 n02 = kotlinx.coroutines.o0.a(y0.a());
            bl2 = false;
            downloadBean = null;
            LocalVideoDetailFragment$setSubtitle$1 localVideoDetailFragment$setSubtitle$1 = new LocalVideoDetailFragment$setSubtitle$1(this, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(n02, null, null, localVideoDetailFragment$setSubtitle$1, n8, null);
        }
    }

    public static /* synthetic */ long F0() {
        return LocalVideoDetailFragment.j3();
    }

    public static final /* synthetic */ void F1(LocalVideoDetailFragment localVideoDetailFragment, String string2) {
        localVideoDetailFragment.i = string2;
    }

    private final void F2() {
        boolean bl = this.m;
        if (!bl) {
            return;
        }
        this.J = false;
        this.n = false;
        this.g2().B();
        Handler handler = this.t;
        x x8 = new x(this);
        handler.postDelayed(x8, 5000L);
    }

    private final void F3() {
        Object object = this.N;
        if (object != null) {
            Object object2 = this.d;
            if (object2 != null && (object2 = ((com.transsion.postdetail.layer.local.c0)object2).e()) != null) {
                object2.clear();
            }
            if ((object2 = this.d) != null && (object2 = ((com.transsion.postdetail.layer.local.c0)object2).e()) != null) {
                object = ((VideoSubtitleControl)object).G();
                object2.putAll(object);
            }
        }
    }

    public static /* synthetic */ Unit G0(LocalVideoDetailFragment localVideoDetailFragment, String string2, String string3) {
        return LocalVideoDetailFragment.Q2(localVideoDetailFragment, string2, string3);
    }

    public static final /* synthetic */ void G1(LocalVideoDetailFragment localVideoDetailFragment, boolean bl) {
        localVideoDetailFragment.G = bl;
    }

    private static final void G2(LocalVideoDetailFragment localVideoDetailFragment) {
        boolean bl = localVideoDetailFragment.n;
        if (!bl) {
            localVideoDetailFragment.c2();
        }
    }

    private final void G3(LocalUiType localUiType) {
        int n8;
        Object object = (l)this.getMViewBinding();
        object = object != null && (object = ((l)object).o) != null ? ((View)object).getLayoutParams() : null;
        Intrinsics.f(object, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        object = (ConstraintLayout$b)object;
        LocalUiType localUiType2 = LocalUiType.LAND;
        if (localUiType == localUiType2) {
            n8 = 0;
            localUiType = null;
        } else {
            n8 = this.c0;
        }
        ((ViewGroup.MarginLayoutParams)object).topMargin = n8;
    }

    public static /* synthetic */ void H0(LocalVideoDetailFragment localVideoDetailFragment, View view) {
        LocalVideoDetailFragment.x2(localVideoDetailFragment, view);
    }

    public static final /* synthetic */ void H1(LocalVideoDetailFragment localVideoDetailFragment, long l8) {
        localVideoDetailFragment.v = l8;
    }

    private final void H2(boolean bl) {
        Object object;
        boolean bl2;
        LocalVideoDetailFragment localVideoDetailFragment = this;
        Object object2 = this.r;
        Object object3 = null;
        if (object2 != null) {
            bl2 = ((DownloadBean)object2).isMusic();
        } else {
            bl2 = false;
            object2 = null;
        }
        localVideoDetailFragment.K = bl2;
        if (bl2 && (object2 = localVideoDetailFragment.d) != null) {
            object = "music_play";
            ((com.transsion.postdetail.layer.local.c0)object2).E((String)object);
        }
        if ((bl2 = localVideoDetailFragment.K) && bl) {
            object2 = localVideoDetailFragment.b;
            if (object2 != null && (object2 = object2.currentMediaSource()) != null) {
                object3 = MusicFloatManager.h;
                object = ((MusicFloatManager$a)object3).b();
                String string2 = ((e)object2).e();
                ((MusicFloatManager)object).C(string2);
                object3 = ((MusicFloatManager$a)object3).b();
                object2 = ((e)object2).i();
                ((MusicFloatManager)object3).B((MediaItem)object2);
            }
            localVideoDetailFragment.L = bl2 = true;
            object2 = localVideoDetailFragment.b;
            if (object2 != null && !(bl2 = object2.isPlaying()) && (object2 = localVideoDetailFragment.b) != null) {
                object2.play();
            }
            return;
        }
        localVideoDetailFragment.L = false;
        object3 = object2;
        object = RenderType.SURFACE_VIEW;
        int n8 = localVideoDetailFragment.O;
        int n9 = 129976;
        Object var7_8 = null;
        int n10 = 1000;
        int n11 = 3;
        long l8 = 0L;
        object2 = new bo.d((RenderType)((Object)object), false, n10, 0, 0, 0, n11, 0, l8, 0, n8, false, false, false, false, false, null, n9, null);
        object3 = localVideoDetailFragment.b;
        if (object3 != null) {
            object3.setPlayerConfig((bo.d)object2);
        }
    }

    private static final VideoDetailPlayDao H3() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).D1();
    }

    public static /* synthetic */ Unit I0(LocalVideoDetailFragment localVideoDetailFragment, int n8) {
        return LocalVideoDetailFragment.h3(localVideoDetailFragment, n8);
    }

    public static final /* synthetic */ void I1(LocalVideoDetailFragment localVideoDetailFragment, boolean bl) {
        localVideoDetailFragment.H = bl;
    }

    private final void I2() {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string2 = this.h;
        hashMap.put("resource_id", string2);
        string2 = this.k;
        hashMap.put("subject_id", string2);
        string2 = this.j;
        hashMap.put("post_id", string2);
        string2 = this.f;
        hashMap.put("url", string2);
        Object object = this.r;
        object = object != null ? ((DownloadBean)object).getOps() : null;
        string2 = "ops";
        hashMap.put(string2, object);
        object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            ((HashMap)object).putAll(hashMap);
        }
    }

    private final void I3() {
        Object object = com.transsnet.downloader.util.i.a;
        Object object2 = "5";
        ((com.transsnet.downloader.util.i)object).c((String)object2);
        boolean bl = this.m;
        if (bl && (object = this.r) != null) {
            object2 = DownloadUtil.a;
            Intrinsics.e(object);
            ((DownloadUtil)object2).B((DownloadBean)object);
            object = this.r;
            Intrinsics.e(object);
            boolean bl2 = true;
            this.A3((DownloadBean)object, bl2);
        }
    }

    public static /* synthetic */ VideoDetailPlayDao J0() {
        return LocalVideoDetailFragment.H3();
    }

    public static final /* synthetic */ void J1(LocalVideoDetailFragment localVideoDetailFragment, String string2) {
        localVideoDetailFragment.j = string2;
    }

    private final void J2() {
        Object object = lg.a.a;
        Object object2 = this.a;
        a$a.f((a$a)object, object2, "---------initSeries", false, 4, null);
        object = this.j2();
        object2 = LayerFlag.SERIES_EVENT;
        LocalVideoDetailFragment$d localVideoDetailFragment$d = new LocalVideoDetailFragment$d(this);
        Object[] objectArray = new Object[]{localVideoDetailFragment$d};
        ((a)object).h((LayerFlag)((Object)object2), objectArray);
    }

    public static /* synthetic */ Unit K0(LocalVideoDetailFragment localVideoDetailFragment, boolean bl) {
        return LocalVideoDetailFragment.L2(localVideoDetailFragment, bl);
    }

    public static final /* synthetic */ void K1(LocalVideoDetailFragment localVideoDetailFragment, boolean bl) {
        localVideoDetailFragment.o = bl;
    }

    private final void K2() {
        VideoSubtitleControl videoSubtitleControl;
        Object object = this.requireActivity();
        Intrinsics.g(object, "requireActivity(...)");
        float f9 = com.transsion.baselib.helper.d.a.d();
        List list2 = this.h2();
        y y8 = new y(this);
        z z8 = new z(this);
        b0 b02 = new b0(this);
        c0 c02 = new c0();
        d0 d02 = new d0();
        e0 e02 = new e0(this);
        Object object2 = videoSubtitleControl;
        videoSubtitleControl = new VideoSubtitleControl((FragmentActivity)object, "local_video_detail", f9, list2, y8, z8, b02, c02, d02, null, e02, 512, null);
        object2 = this.j2();
        object = LayerFlag.SUBTITLE_CONTROL;
        Object[] objectArray = new Object[]{videoSubtitleControl};
        ((a)object2).h((LayerFlag)((Object)object), objectArray);
        this.N = videoSubtitleControl;
    }

    public static final /* synthetic */ void L0(LocalVideoDetailFragment localVideoDetailFragment, boolean bl) {
        localVideoDetailFragment.X1(bl);
    }

    public static final /* synthetic */ void L1(LocalVideoDetailFragment localVideoDetailFragment, String string2) {
        localVideoDetailFragment.g = string2;
    }

    private static final Unit L2(LocalVideoDetailFragment object, boolean bl) {
        object = ((LocalVideoDetailFragment)object).j2();
        LayerFlag layerFlag = bl ? LayerFlag.LOADING_BEGIN : LayerFlag.LOADING_END;
        Object[] objectArray = new Object[]{};
        ((a)object).g(layerFlag, objectArray);
        return Unit.a;
    }

    public static final /* synthetic */ void M0(LocalVideoDetailFragment localVideoDetailFragment) {
        localVideoDetailFragment.a2();
    }

    public static final /* synthetic */ void M1(LocalVideoDetailFragment localVideoDetailFragment, boolean bl) {
        localVideoDetailFragment.J = bl;
    }

    private static final Unit M2(LocalVideoDetailFragment object, boolean bl, boolean bl2) {
        int n8 = 1;
        Boolean bl3 = null;
        int n9 = 2;
        if (bl) {
            object = ((LocalVideoDetailFragment)object).j2();
            LayerFlag layerFlag = LayerFlag.BOTTOM_CONTROL;
            Boolean bl4 = bl2;
            Object[] objectArray = new Object[n9];
            Boolean bl5 = Boolean.TRUE;
            objectArray[0] = bl5;
            objectArray[n8] = bl4;
            ((a)object).h(layerFlag, objectArray);
        } else {
            object = ((LocalVideoDetailFragment)object).j2();
            LayerFlag layerFlag = LayerFlag.BOTTOM_CONTROL;
            Object[] objectArray = new Object[n9];
            Boolean bl6 = Boolean.FALSE;
            objectArray[0] = bl6;
            bl3 = Boolean.TRUE;
            objectArray[n8] = bl3;
            ((a)object).h(layerFlag, objectArray);
        }
        return Unit.a;
    }

    public static final /* synthetic */ void N0(LocalVideoDetailFragment localVideoDetailFragment) {
        localVideoDetailFragment.c2();
    }

    public static final /* synthetic */ void N1(LocalVideoDetailFragment localVideoDetailFragment, String string2) {
        localVideoDetailFragment.h = string2;
    }

    private static final Unit N2(LocalVideoDetailFragment object, String string2, String string3, int n8) {
        Intrinsics.h(string2, "lanName");
        String string4 = "lan";
        Intrinsics.h(string3, string4);
        object = ((LocalVideoDetailFragment)object).d;
        if (object != null) {
            ((com.transsion.postdetail.layer.local.c0)object).s(string2, string3, n8);
        }
        return Unit.a;
    }

    public static final /* synthetic */ IAudioApi O0(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.e2();
    }

    public static final /* synthetic */ void O1(LocalVideoDetailFragment localVideoDetailFragment, String string2) {
        localVideoDetailFragment.k = string2;
    }

    private static final Unit O2(DubsInfo dubsInfo) {
        Intrinsics.h(dubsInfo, "it");
        return Unit.a;
    }

    public static final /* synthetic */ boolean P0(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.p;
    }

    public static final /* synthetic */ void P1(LocalVideoDetailFragment localVideoDetailFragment) {
        localVideoDetailFragment.F3();
    }

    private static final Unit P2(List list2) {
        Intrinsics.h(list2, "it");
        return Unit.a;
    }

    public static final /* synthetic */ DownloadBean Q0(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.r;
    }

    public static final /* synthetic */ void Q1(LocalVideoDetailFragment localVideoDetailFragment, LocalUiType localUiType) {
        localVideoDetailFragment.G3(localUiType);
    }

    private static final Unit Q2(LocalVideoDetailFragment object, String string2, String string3) {
        object = ((LocalVideoDetailFragment)object).d;
        if (object != null) {
            ((com.transsion.postdetail.layer.local.c0)object).t(string2, string3);
            object = Unit.a;
        } else {
            object = null;
        }
        return object;
    }

    public static final /* synthetic */ com.transsnet.downloader.manager.g R0(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.g2();
    }

    public static final /* synthetic */ void R1(LocalVideoDetailFragment localVideoDetailFragment, float f9) {
        localVideoDetailFragment.w = f9;
    }

    private final void R2(DownloadBean object) {
        Object object2;
        int n8;
        Object object3;
        int n9 = 5;
        int n10 = 1;
        if (object != null) {
            object3 = this.e;
            n8 = object3.length();
            object2 = "";
            if (n8 == 0 && (object3 = ((DownloadBean)object).getPath()) == null) {
                object3 = object2;
            }
            this.e = object3;
            object3 = this.f;
            n8 = object3.length();
            if (n8 == 0) {
                object3 = ((DownloadBean)object).getUrl();
            }
            this.f = object3;
            object3 = this.k;
            n8 = object3.length();
            if (n8 == 0 && (object3 = ((DownloadBean)object).getSubjectId()) == null) {
                object3 = object2;
            }
            this.k = object3;
            object3 = this.i;
            n8 = object3.length();
            if (n8 == 0 && (object3 = ((DownloadBean)object).getName()) == null) {
                object3 = object2;
            }
            this.i = object3;
            object3 = this.j;
            n8 = object3.length();
            if (n8 == 0) {
                object3 = ((DownloadBean)object).getPostId();
                if (object3 != null) {
                    object2 = object3;
                }
                object3 = object2;
            }
            this.j = object3;
            int n11 = ((DownloadBean)object).getStatus();
            if (n11 != n9 && (n11 = (int)(((DownloadBean)object).isInnerRes() ? 1 : 0)) != 0) {
                n11 = 0;
                object3 = null;
            } else {
                n11 = n10;
            }
            this.p = n11;
            n11 = ((DownloadBean)object).isSeries() ? 1 : 0;
            this.q = n11;
            this.z = n11 = ((DownloadBean)object).getVideoHeight();
            this.y = n11 = ((DownloadBean)object).getVideoWidth();
            n11 = this.p ? 1 : 0;
            n8 = n11 ^ 1;
            this.m = n8;
            if (n11 == 0 && (n11 = (object3 = this.g).length()) == 0 && (n11 = (int)(this.L ? 1 : 0)) == 0) {
                object3 = this.g2();
                this.g = object = object3.h((DownloadBean)object);
            }
        }
        object = this.e;
        this.Z2((String)object);
        object = this.j2();
        object3 = LayerFlag.INIT_DATA;
        String string2 = this.h;
        object2 = this.k;
        String string3 = this.j;
        boolean bl = this.m;
        Boolean bl2 = bl;
        boolean bl3 = this.q;
        Boolean bl4 = bl3;
        Object object4 = new Object[n9];
        object4[0] = string2;
        object4[n10] = object2;
        object4[2] = string3;
        object4[3] = bl2;
        n8 = 4;
        object4[n8] = bl4;
        ((a)object).h((LayerFlag)((Object)object3), object4);
        object = this.j2();
        object4 = LayerFlag.LOCAL_UI_CHANGED;
        Object[] objectArray = new Object[n10];
        objectArray[0] = object3 = LocalUiType.MIDDLE;
        ((a)object).h((LayerFlag)((Object)object4), objectArray);
        this.I2();
        this.G = false;
        object = this.N;
        if (object != null) {
            object4 = new LocalVideoDetailFragment$e(this);
            ((VideoSubtitleControl)object).i0((hu.a)object4);
        }
    }

    public static final /* synthetic */ long S0(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.x;
    }

    public static final /* synthetic */ void S1(LocalVideoDetailFragment localVideoDetailFragment, String string2) {
        localVideoDetailFragment.f = string2;
    }

    private final void S2() {
        Object object = (l)this.getMViewBinding();
        if (object != null && (object = ((l)object).b()) != null) {
            r r8 = new r(this);
            ((View)object).post(r8);
        }
    }

    public static final /* synthetic */ Handler T0(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.getHandler();
    }

    public static final /* synthetic */ void T1(LocalVideoDetailFragment localVideoDetailFragment, int n8) {
        localVideoDetailFragment.z = n8;
    }

    private static final void T2(LocalVideoDetailFragment object) {
        FragmentActivity fragmentActivity = ((Fragment)object).getActivity();
        if (fragmentActivity != null) {
            ox.b b9 = ox.b.a.c();
            String string2 = ((LocalVideoDetailFragment)object).k;
            object = ((LocalVideoDetailFragment)object).r;
            object = object != null ? ((DownloadBean)object).getOps() : null;
            String string3 = "local_video_detail";
            b9.e(fragmentActivity, string2, null, string3, (String)object);
        }
    }

    public static final /* synthetic */ a U0(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.j2();
    }

    public static final /* synthetic */ void U1(LocalVideoDetailFragment localVideoDetailFragment, int n8) {
        localVideoDetailFragment.y = n8;
    }

    private final void U2() {
        Object[] objectArray;
        int n8;
        LiveData liveData = null;
        int n9 = 1;
        Object object = this.requireActivity();
        Intrinsics.g(object, "requireActivity(...)");
        Object object2 = RenderType.SURFACE_VIEW;
        Object object3 = new ORPlayerView((Context)object, (RenderType)((Object)object2));
        this.c = object3;
        object3 = com.transsnet.downloader.util.i.a;
        object = "1";
        ((com.transsnet.downloader.util.i)object3).d((String)object);
        int n10 = this.m;
        object3 = n10 != 0 ? this.g : this.e;
        object = com.transsion.videofloat.manager.a0.a;
        object2 = LocalFloatManager.b;
        Object object4 = this.r;
        if (object4 == null || (object4 = object4.getResourceId()) == null) {
            object4 = this.r;
            object4 = object4 != null ? object4.getUrl() : "local";
        }
        object2 = object2.h((String)object4);
        object = ((com.transsion.videofloat.manager.a0)object).b((String)object2);
        object2 = ko.l0.a;
        n10 = ((String)object3).hashCode();
        object4 = object2.f((String)(object3 = String.valueOf(n10)));
        if (object4 == null && object == null) {
            n8 = n9;
        } else {
            n8 = 0;
            objectArray = null;
        }
        this.U = n8;
        a$a a$a = lg.a.a;
        String string2 = this.a;
        String string3 = this.k;
        StringBuilder stringBuilder = new StringBuilder();
        String string4 = "initVideoPlayer, subjectId:";
        stringBuilder.append(string4);
        stringBuilder.append(string3);
        string3 = ", isNewPlayer:";
        stringBuilder.append(string3);
        stringBuilder.append(n8 != 0);
        objectArray = ", id:";
        stringBuilder.append((String)objectArray);
        stringBuilder.append((String)object3);
        object3 = stringBuilder.toString();
        a$a.c(string2, (String)object3, n9 != 0);
        if (object != null) {
            object3 = this.j2();
            object2 = LayerFlag.PLAYER_FOREGROUND;
            object4 = new Object[n9];
            objectArray = Boolean.FALSE;
            object4[0] = objectArray;
            ((a)object3).h((LayerFlag)((Object)object2), object4);
            string2 = this.a;
            int n11 = 4;
            string3 = "initVideoPlayer, float player\u590d\u7528";
            stringBuilder = null;
            a$a.f(a$a, string2, string3, false, n11, null);
            n10 = n9;
        } else if (object4 != null) {
            object3 = this.j2();
            object = LayerFlag.PLAYER_FOREGROUND;
            object2 = new Object[n9];
            objectArray = Boolean.FALSE;
            object2[0] = objectArray;
            ((a)object3).h((LayerFlag)((Object)object), object2);
            string2 = this.a;
            int n12 = 4;
            string3 = "initVideoPlayer, music player\u590d\u7528";
            stringBuilder = null;
            a$a.f(a$a, string2, string3, false, n12, null);
            n10 = n9;
            object = object4;
        } else {
            object = object2.s();
            n10 = 0;
            object3 = null;
        }
        this.b = object;
        object = ox.b.a.c();
        float f9 = 0.0f;
        object2 = null;
        b$b.a((ox.b)object, false, n9, null);
        this.H2(n10 != 0);
        object3 = this.b;
        if (object3 != null) {
            object = this.c;
            if (object != null) {
                object2 = ((ORPlayerView)object).getSurface();
            }
            object3.setSurfaceView((SurfaceView)object2);
            object3.setLooping(false);
            object = this.f0;
            object3.addPlayerListener((f)object);
            object = com.transsion.baselib.helper.d.a;
            f9 = ((com.transsion.baselib.helper.d)object).d();
            object3.setSpeed(f9);
            object = ((com.transsion.baselib.helper.d)object).c();
            object3.setScaleMode((ScaleMode)((Object)object));
            object = this.d;
            if (object != null) {
                ((com.transsion.postdetail.layer.local.c0)object).I((g)object3);
            }
        }
        object3 = this.j2();
        object = LayerFlag.SET_PLAYER;
        object2 = this.b;
        object4 = this.c;
        objectArray = new Object[2];
        objectArray[0] = object2;
        objectArray[n9] = object4;
        ((a)object3).e((LayerFlag)((Object)object), objectArray);
        liveData = this.r2().b();
        w w8 = new w(this);
        object3 = new LocalVideoDetailFragment$g(w8);
        liveData.j(this, (androidx.lifecycle.c0)object3);
    }

    public static final /* synthetic */ LocalVideoAdHelper V0(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.S;
    }

    public static final /* synthetic */ void V1(LocalVideoDetailFragment localVideoDetailFragment) {
        localVideoDetailFragment.I3();
    }

    private static final Unit V2(LocalVideoDetailFragment object, Float f9) {
        Object object2 = ((LocalVideoDetailFragment)object).b;
        if (object2 != null) {
            Intrinsics.e(f9);
            float f10 = f9.floatValue();
            object2.setSpeed(f10);
        }
        object = ((LocalVideoDetailFragment)object).j2();
        object2 = LayerFlag.UPDATE_SPEED;
        Object[] objectArray = new Object[]{f9};
        ((a)object).h((LayerFlag)((Object)object2), objectArray);
        return Unit.a;
    }

    public static final /* synthetic */ com.transsion.postdetail.layer.local.c0 W0(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.d;
    }

    private static final IAudioApi W1() {
        Object[] objectArray = new Object[]{};
        return (IAudioApi)TheRouter.d(IAudioApi.class, objectArray);
    }

    public static final /* synthetic */ Runnable X0(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.i0;
    }

    private final void X1(boolean bl) {
        int n8;
        int n9 = 1;
        Object object = this.j0;
        boolean bl2 = this.isResumed();
        Object object2 = this.Q;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\u7ad6\u5c4f: ");
        stringBuilder.append(bl);
        String string2 = "\uff0ccurUiRation: ";
        stringBuilder.append(string2);
        stringBuilder.append(object);
        stringBuilder.append(", isResumed");
        stringBuilder.append(bl2);
        stringBuilder.append(", ui:");
        stringBuilder.append(object2);
        object = this.d;
        if (object != null && (n8 = ((com.transsion.postdetail.layer.local.c0)object).d()) == n9) {
            return;
        }
        if (bl) {
            this.t3();
        }
        LocalUiType localUiType = bl ? LocalUiType.MIDDLE : LocalUiType.LAND;
        n8 = this.isResumed();
        if (n8 != 0 && (object = this.j0) != localUiType && localUiType != (object = this.Q)) {
            this.j0 = localUiType;
            object = hj.i.a;
            object2 = LocalUiType.LAND;
            object2 = localUiType == object2 ? "land" : "port";
            Object object3 = new Pair("orientation", object2);
            object3 = MapsKt.f((Pair)object3);
            ((hj.i)object).t("auto_screen", (Map)object3);
            object = this.j2();
            object3 = LayerFlag.SCREEN_ORIENTATION_CHANGED;
            Object[] objectArray = new Object[n9];
            objectArray[0] = localUiType;
            ((a)object).h((LayerFlag)((Object)object3), objectArray);
            return;
        }
        this.j0 = localUiType;
    }

    private final boolean X2() {
        return ox.e.a.b().j();
    }

    public static final /* synthetic */ g Y0(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.b;
    }

    private static final a Y2() {
        a a9 = new a();
        return a9;
    }

    public static final /* synthetic */ long Z0(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.v;
    }

    private static final com.transsnet.downloader.manager.g Z1() {
        p$a p$a = com.transsnet.downloader.manager.p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    private final void Z2(String string2) {
        int n8;
        int n9 = this.z;
        if (n9 > 0 && (n8 = this.y) > 0) {
            a$a a$a = lg.a.a;
            String string3 = this.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("localVideoPrepare, videoWidth  = ");
            charSequence.append(n8);
            charSequence.append(",videoHeight = ");
            charSequence.append(n9);
            charSequence = charSequence.toString();
            a$a.v(a$a, string3, (String)charSequence, false, 4, null);
            n9 = this.y;
            n8 = this.z;
            this.f3(n9, n8, string2);
            return;
        }
        kotlinx.coroutines.n0 n02 = kotlinx.coroutines.o0.a(y0.c());
        LocalVideoDetailFragment$localVideoPrepare$1 localVideoDetailFragment$localVideoPrepare$1 = new LocalVideoDetailFragment$localVideoPrepare$1(string2, this, null);
        kotlinx.coroutines.i.d(n02, null, null, localVideoDetailFragment$localVideoPrepare$1, 3, null);
        a$a a$a = lg.a.a;
        String string4 = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("play path = ");
        stringBuilder.append(string2);
        String string5 = stringBuilder.toString();
        a$a.f(a$a, string4, string5, false, 4, null);
    }

    public static final /* synthetic */ Handler a1(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.t;
    }

    private final void a2() {
        Object object = nh.m.a;
        boolean bl = ((m)object).e();
        if (bl) {
            Object object2 = lg.a.a;
            String string2 = this.a;
            int n8 = 4;
            Object var6_8 = null;
            String string3 = "---------has net\uff0c delay show toast";
            Object var8_12 = null;
            a$a.f((a$a)object2, string2, string3, false, n8, null);
            object = this.getHandler();
            object2 = new h0(this);
            long l8 = 10000L;
            ((Handler)object).postDelayed((Runnable)object2, l8);
        } else {
            a$a a$a = lg.a.a;
            String string4 = this.a;
            int n9 = 4;
            String string5 = "---------no net\uff0c show error";
            a$a.f(a$a, string4, string5, false, n9, null);
            object = this.j2();
            LayerFlag layerFlag = LayerFlag.NETWORK_CHANGE;
            int n10 = 1;
            Object[] objectArray = new Object[n10];
            Boolean bl2 = Boolean.FALSE;
            a$a = null;
            objectArray[0] = bl2;
            ((a)object).h(layerFlag, objectArray);
        }
    }

    public static final /* synthetic */ String b1(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.h;
    }

    private static final void b2(LocalVideoDetailFragment object) {
        object = ((LocalVideoDetailFragment)object).j2();
        LayerFlag layerFlag = LayerFlag.SHOW_TOAST;
        Object object2 = Utils.a();
        int n8 = R$string.downloading_play_wait_msg;
        object2 = ((Context)object2).getString(n8);
        Object[] objectArray = new Object[]{object2};
        ((a)object).h(layerFlag, objectArray);
    }

    private static final void b3(LocalVideoDetailFragment object) {
        Object object2 = lg.a.a;
        Object[] objectArray = ((LocalVideoDetailFragment)object).a;
        a$a.f(object2, (String)objectArray, "---------no net\uff0c show error", false, 4, null);
        object = ((LocalVideoDetailFragment)object).j2();
        object2 = LayerFlag.NETWORK_CHANGE;
        objectArray = new Object[1];
        Boolean bl = Boolean.FALSE;
        objectArray[0] = bl;
        ((a)object).h((LayerFlag)((Object)object2), objectArray);
    }

    public static final /* synthetic */ VideoSubtitleControl c1(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.N;
    }

    private final void c2() {
        boolean bl;
        this.o = false;
        this.n = bl = true;
        Object object = this.d;
        if (object != null) {
            ((com.transsion.postdetail.layer.local.c0)object).a();
        }
        com.transsnet.downloader.util.i.a.b("2");
        object = this.g;
        this.n3((String)object);
    }

    private final void c3(DownloadBean object) {
        Object object2;
        int n8;
        long l8;
        long l9;
        long l10;
        this.I = l10 = SystemClock.elapsedRealtime();
        int n9 = this.n;
        if (n9 == 0 && (n9 = (int)((l9 = (l10 = ((DownloadBean)object).getProgress()) - (l8 = (long)(n8 = ((b$a)(object2 = lj.b.a)).d()))) == 0L ? 0 : (l9 < 0L ? -1 : 1))) >= 0) {
            a$a a$a = lg.a.a;
            object2 = this.a;
            int n10 = 4;
            Object var11_10 = null;
            String string2 = "1------ onDownloading, start video";
            a$a.f(a$a, (String)object2, string2, false, n10, null);
            this.c2();
        } else {
            l10 = ((DownloadBean)object).getProgress();
            long l11 = l10 - (l8 = 0xA00000L);
            n9 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
            if (n9 >= 0 && (n9 = (int)(this.o ? 1 : 0)) == 0) {
                l10 = SystemClock.elapsedRealtime();
                l8 = this.I;
                n8 = this.O;
                long l12 = (l10 -= l8) - (l8 = (long)n8);
                n9 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
                if (n9 > 0) {
                    a$a a$a = lg.a.a;
                    long l13 = ((DownloadBean)object).getProgress();
                    boolean bl = this.o;
                    long l14 = System.currentTimeMillis();
                    long l15 = this.I;
                    l14 -= l15;
                    StringBuilder stringBuilder = new StringBuilder();
                    String string3 = "video error\uff0creload~~ from onDownloading progress=";
                    stringBuilder.append(string3);
                    stringBuilder.append(l13);
                    stringBuilder.append(",isPrepare=");
                    stringBuilder.append(bl);
                    stringBuilder.append(",waitTime=");
                    stringBuilder.append(l14);
                    object = stringBuilder.toString();
                    String string4 = "long_video_play";
                    n8 = 1;
                    a$a.x(string4, (String)object, n8 != 0);
                    this.I = l10 = SystemClock.elapsedRealtime();
                    bl = false;
                    object = null;
                    n9 = 0;
                    a$a = null;
                    LocalVideoDetailFragment.s3(this, false, n8, null);
                }
            }
        }
    }

    public static final /* synthetic */ List d1(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.C;
    }

    public static final /* synthetic */ String e1(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.a;
    }

    private final IAudioApi e2() {
        return (IAudioApi)this.P.getValue();
    }

    private final void e3() {
        a a9 = this.j2();
        LayerFlag layerFlag = LayerFlag.COMPLETION;
        Object[] objectArray = new Object[]{};
        a9.g(layerFlag, objectArray);
    }

    public static final /* synthetic */ int f1(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.z;
    }

    private final Intent f2() {
        Intent intent = new Intent();
        intent.putExtra("path", "/video/detail");
        String string2 = this.k;
        intent.putExtra("id", string2);
        Object object = this.r;
        string2 = null;
        object = object != null ? ((DownloadBean)object).getResourceId() : null;
        String string3 = "extra_resource_id";
        intent.putExtra(string3, (String)object);
        object = this.r;
        if (object != null) {
            string2 = ((DownloadBean)object).getPath();
        }
        intent.putExtra("extra_local_path", string2);
        return intent;
    }

    private final void f3(int n8, int n9, String object) {
        Object object2 = this.j2();
        LayerFlag layerFlag = LayerFlag.ADD_SURFACE;
        Object[] objectArray = n8;
        Object object3 = n9;
        int n10 = 2;
        Object[] objectArray2 = new Object[n10];
        objectArray2[0] = objectArray;
        n8 = 1;
        objectArray2[n8] = object3;
        object2.h(layerFlag, objectArray2);
        n9 = this.m ? 1 : 0;
        if (n9 != 0) {
            object3 = this.b;
            if (object3 != null && (n9 = (int)(object3.isPlaying() ? 1 : 0)) == 0) {
                object3 = this.j2();
                object = LayerFlag.LOADING_BEGIN;
                object2 = new Object[]{};
                ((a)object3).g((LayerFlag)((Object)object), object2);
            }
            long l8 = (object3 = this.r) != null ? ((DownloadBean)object3).getProgress() : 0L;
            long l9 = 0x100000L;
            n9 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
            if (n9 < 0 && (n9 = (int)(((m)(object3 = nh.m.a)).e() ? 1 : 0)) == 0) {
                object3 = this.j2();
                object = LayerFlag.NETWORK_CHANGE;
                objectArray = new Object[n8];
                objectArray[0] = object2 = Boolean.FALSE;
                ((a)object3).h((LayerFlag)((Object)object), objectArray);
            }
        } else {
            this.o = false;
            objectArray = com.transsnet.downloader.util.i.a;
            object3 = "2";
            objectArray.b((String)object3);
            objectArray = this.d;
            if (objectArray != null) {
                objectArray.a();
            }
            this.n3((String)object);
        }
    }

    public static final /* synthetic */ int g1(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.y;
    }

    private final com.transsnet.downloader.manager.g g2() {
        return (com.transsnet.downloader.manager.g)this.E.getValue();
    }

    private static final o g3(LocalVideoDetailFragment localVideoDetailFragment) {
        o o8;
        FragmentActivity fragmentActivity = localVideoDetailFragment.getActivity();
        if (fragmentActivity != null) {
            g0 g02 = new g0(localVideoDetailFragment);
            o8 = new o(fragmentActivity, g02);
        } else {
            o8 = null;
        }
        return o8;
    }

    private final Handler getHandler() {
        return (Handler)this.s.getValue();
    }

    public static final /* synthetic */ void h1(LocalVideoDetailFragment localVideoDetailFragment) {
        localVideoDetailFragment.v2();
    }

    private final List h2() {
        int n8;
        Object object = this.r;
        String string2 = null;
        if (object != null) {
            object = ((DownloadBean)object).getCurrentDubLanName();
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null && (n8 = object.length()) != 0) {
            String string3 = this.k;
            Object object2 = this.r;
            Object object3 = object2 != null ? (object2 = ((DownloadBean)object2).getCurrentDubLanName()) : null;
            object2 = this.r;
            if (object2 != null) {
                string2 = ((DownloadBean)object2).getCurrentDubLanCode();
            }
            object2 = object;
            object = new DubsInfo(string3, (String)object3, string2, false, 8, null);
            ((DubsInfo)object).setSelected(true);
            return CollectionsKt.e(object);
        }
        return CollectionsKt.l();
    }

    private static final Unit h3(LocalVideoDetailFragment object, int n8) {
        int n9;
        int n10 = 1;
        if (n8 == n10 || n8 == (n9 = 3)) {
            object = ((LocalVideoDetailFragment)object).j2();
            LayerFlag layerFlag = LayerFlag.UPDATE_ROTATION;
            Integer n11 = n8;
            Object[] objectArray = new Object[n10];
            objectArray[0] = n11;
            ((a)object).h(layerFlag, objectArray);
        }
        return Unit.a;
    }

    public static final /* synthetic */ void i1(LocalVideoDetailFragment localVideoDetailFragment, boolean bl) {
        localVideoDetailFragment.C2(bl);
    }

    private final Intent i2(String object) {
        boolean bl;
        boolean n8 = false;
        Object object2 = null;
        Object object3 = new Object[]{};
        object3 = (IPushProvider)TheRouter.d(IPushProvider.class, (Object[])object3);
        Object object4 = this.r;
        if (object4 != null) {
            bl = ((DownloadBean)object4).isCompleted();
        }
        object4 = new StringBuilder("oneroom://com.community.oneroom?type=");
        ((StringBuilder)object4).append("/video/detail");
        String string2 = "&";
        ((StringBuilder)object4).append(string2);
        ((StringBuilder)object4).append("extra_resource_id");
        String string3 = "=";
        ((StringBuilder)object4).append(string3);
        Object object5 = this.r;
        Object object6 = null;
        object5 = object5 != null ? ((DownloadBean)object5).getResourceId() : null;
        ((StringBuilder)object4).append((String)object5);
        ((StringBuilder)object4).append(string2);
        ((StringBuilder)object4).append("extra_local_path");
        ((StringBuilder)object4).append(string3);
        object5 = this.r;
        object5 = object5 != null ? ((DownloadBean)object5).getPath() : null;
        ((StringBuilder)object4).append((String)object5);
        ((StringBuilder)object4).append(string2);
        ((StringBuilder)object4).append("extra_url");
        ((StringBuilder)object4).append(string3);
        object5 = this.r;
        object5 = object5 != null ? ((DownloadBean)object5).getUrl() : null;
        ((StringBuilder)object4).append((String)object5);
        ((StringBuilder)object4).append(string2);
        object5 = "extra_page_from";
        ((StringBuilder)object4).append((String)object5);
        ((StringBuilder)object4).append(string3);
        ((StringBuilder)object4).append((String)object);
        ((StringBuilder)object4).append(string2);
        ((StringBuilder)object4).append("channel=media_notification&");
        object = "extra_completed";
        ((StringBuilder)object4).append((String)object);
        ((StringBuilder)object4).append(string3);
        ((StringBuilder)object4).append(bl);
        if (object3 != null) {
            object = Utils.a();
            object2 = "getApp(...)";
            Intrinsics.g(object, (String)object2);
            object = object3.a((Context)object);
            if (object != null) {
                int n9 = 0x24000000;
                ((Intent)object).addFlags(n9);
                object2 = Uri.parse(((StringBuilder)object4).toString());
                ((Intent)object).setData((Uri)object2);
                object6 = object;
            }
        }
        return object6;
    }

    private final void initAd() {
        Object object = this.S;
        Object object2 = (l)this.getMViewBinding();
        Object object3 = this.r;
        object3 = object3 != null ? ((DownloadBean)object3).getGenre() : null;
        s s8 = new s(this);
        ((LocalVideoAdHelper)object).n2((l)object2, (String)object3, s8);
        object = (l)this.getMViewBinding();
        if (object != null && (object = ((l)object).n) != null) {
            object2 = new t(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    private final void initAudioListener() {
        IAudioApi iAudioApi = this.e2();
        if (iAudioApi != null) {
            iAudioApi.addPlayerListener(this);
        }
        if ((iAudioApi = this.e2()) != null) {
            iAudioApi.pause();
        }
    }

    private final void initView() {
        Object[] objectArray;
        LayerFlag layerFlag;
        Object object;
        boolean bl = false;
        Object object2 = null;
        int n8 = 2;
        int n9 = 1;
        Object object3 = (l)this.getMViewBinding();
        if (object3 != null && (object3 = ((l)object3).b()) != null) {
            ((View)object3).setKeepScreenOn(n9 != 0);
        }
        object3 = (l)this.getMViewBinding();
        ConstraintLayout constraintLayout = null;
        if ((object3 = object3 != null && (object3 = ((l)object3).m) != null ? ((so.d0)object3).i : null) != null) {
            object = this.j2();
            layerFlag = LayerFlag.INIT_VIEW_TYPE;
            objectArray = new Object[n8];
            objectArray[0] = object3;
            objectArray[n9] = object3 = LocalUiType.PORTRAIT;
            ((a)object).h(layerFlag, objectArray);
        }
        if ((object3 = (object3 = (l)this.getMViewBinding()) != null && (object3 = ((l)object3).k) != null ? ((so.z)object3).l : null) != null) {
            object = this.j2();
            layerFlag = LayerFlag.INIT_VIEW_TYPE;
            objectArray = new Object[n8];
            objectArray[0] = object3;
            objectArray[n9] = object3 = LocalUiType.LAND;
            ((a)object).h(layerFlag, objectArray);
        }
        if ((object3 = (l)this.getMViewBinding()) != null && (object3 = ((l)object3).l) != null) {
            constraintLayout = ((so.b0)object3).s;
        }
        if (constraintLayout != null) {
            object3 = this.j2();
            object = LayerFlag.INIT_VIEW_TYPE;
            Object[] objectArray2 = new Object[n8];
            objectArray2[0] = constraintLayout;
            objectArray2[n9] = object2 = LocalUiType.MIDDLE;
            ((a)object3).h((LayerFlag)((Object)object), objectArray2);
        }
        object2 = LocalUiType.PORTRAIT;
        this.G3((LocalUiType)((Object)object2));
        this.y2();
        object2 = this.getContext();
        if (object2 != null && !(bl = com.transsion.baseui.util.b.a((Context)object2))) {
            object2 = this.q2();
            ((ScreenRotationHelper)object2).h();
        }
    }

    public static /* synthetic */ void j0(LocalVideoDetailFragment localVideoDetailFragment) {
        LocalVideoDetailFragment.T2(localVideoDetailFragment);
    }

    public static final /* synthetic */ void j1(LocalVideoDetailFragment localVideoDetailFragment) {
        localVideoDetailFragment.I2();
    }

    private final a j2() {
        return (a)this.u.getValue();
    }

    private static final long j3() {
        int n8;
        Object object = sm.f.c.a();
        String string2 = "sb_lv_play_timeout_dp";
        boolean bl = true;
        object = (object = ((sm.f)object).c(string2, bl)) != null ? ((ConfigBean)object).getValue() : null;
        long l8 = 12000L;
        if (object != null && (n8 = object.length()) != 0 && (object = StringsKt.x((String)object)) != null) {
            l8 = (Long)object;
        }
        return l8;
    }

    public static /* synthetic */ a k0() {
        return LocalVideoDetailFragment.Y2();
    }

    public static final /* synthetic */ boolean k1(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.X2();
    }

    private final MediaItem k2() {
        boolean bl;
        boolean bl2;
        LocalVideoDetailFragment localVideoDetailFragment = this;
        Object object = this.r;
        Object object2 = null;
        Object object3 = object != null ? (object = ((DownloadBean)object).getTotalTitleName()) : null;
        String string2 = localVideoDetailFragment.k;
        object = localVideoDetailFragment.r;
        Object object4 = object != null ? (object = ((DownloadBean)object).getCover()) : null;
        object = MusicFloatManager.h.b();
        Object object5 = localVideoDetailFragment.k;
        String string3 = ((MusicFloatManager)object).t((String)object5);
        PendingIntent pendingIntent = this.l2();
        Intent intent = this.f2();
        object = localVideoDetailFragment.r;
        boolean bl3 = false;
        object5 = null;
        if (object != null && (bl2 = ((DownloadBean)object).getType()) == (bl = 6 != 0)) {
            bl3 = true;
        }
        bl2 = bl3;
        object5 = localVideoDetailFragment.r;
        if (object5 != null) {
            object2 = ((DownloadBean)object5).getOps();
        }
        String string4 = object2;
        object5 = object2;
        Boolean bl4 = bl2;
        object2 = new MediaItem((String)object3, "", (String)object4, null, null, null, pendingIntent, intent, string2, string3, bl4, "local_detail", null, string4, 4152, null);
        return object2;
    }

    private static final void k3(LocalVideoDetailFragment object) {
        String string2 = ((LocalVideoDetailFragment)object).Y;
        if (string2 != null) {
            g g9;
            Object object2;
            Object object3 = ((LocalVideoDetailFragment)object).b;
            if (object3 != null) {
                object3.reset();
            }
            if ((object3 = ((LocalVideoDetailFragment)object).b) != null) {
                object3.stop();
            }
            object3 = ((LocalVideoDetailFragment)object).d;
            boolean bl = true;
            if (object3 != null) {
                ((com.transsion.postdetail.layer.local.c0)object3).M(bl);
            }
            int n8 = string2.hashCode();
            String string3 = String.valueOf(n8);
            object3 = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("playerTimeout,change 2 software decoder, id:");
            charSequence.append(string3);
            charSequence.append(", path = ");
            charSequence.append(string2);
            charSequence = charSequence.toString();
            Object object4 = "long_video_play";
            ((a$a)object3).c((String)object4, (String)charSequence, bl);
            object3 = ((LocalVideoDetailFragment)object).b;
            if (object3 != null) {
                bl = false;
                object2 = null;
                object3.enableHardwareDecoder(false);
            }
            if ((g9 = ((LocalVideoDetailFragment)object).b) != null) {
                e e9;
                object4 = ((LocalVideoDetailFragment)object).k2();
                int n9 = 12;
                object3 = e9;
                object2 = string3;
                string3 = null;
                charSequence = null;
                e9 = new e((String)object2, string2, 0, null, (MediaItem)object4, n9, null);
                object3 = MusicFloatManager.h;
                object2 = ((MusicFloatManager$a)object3).b();
                string2 = e9.e();
                ((MusicFloatManager)object2).C(string2);
                object3 = ((MusicFloatManager$a)object3).b();
                object2 = e9.i();
                ((MusicFloatManager)object3).B((MediaItem)object2);
                g9.setDataSource(e9);
            }
            if ((object = ((LocalVideoDetailFragment)object).b) != null) {
                object.prepare();
            }
        }
    }

    public static /* synthetic */ void l0(LocalVideoDetailFragment localVideoDetailFragment) {
        LocalVideoDetailFragment.k3(localVideoDetailFragment);
    }

    public static final /* synthetic */ boolean l1(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.m;
    }

    private final PendingIntent l2() {
        Application application = Utils.a();
        Intent intent = this.i2("media_notification");
        int n8 = this.n2();
        return PendingIntent.getActivity(application, 0, intent, n8);
    }

    private static final long l3() {
        int n8;
        Object object = sm.f.c.a();
        String string2 = "sb_lv_play_timeout";
        boolean bl = true;
        object = (object = ((sm.f)object).c(string2, bl)) != null ? ((ConfigBean)object).getValue() : null;
        long l8 = 8000L;
        if (object != null && (n8 = object.length()) != 0 && (object = StringsKt.x((String)object)) != null) {
            l8 = (Long)object;
        }
        return l8;
    }

    public static /* synthetic */ Unit m0(List list2) {
        return LocalVideoDetailFragment.P2(list2);
    }

    public static final /* synthetic */ boolean m1(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.n;
    }

    private final o m2() {
        return (o)this.e0.getValue();
    }

    private final void m3(long l8) {
        int n8 = 1;
        int n9 = this.L;
        if (n9 == 0 && (n9 = this.U) != 0) {
            boolean bl;
            Object object;
            Object object2;
            Object object3;
            long l9;
            long l10;
            Object object4 = this.b;
            if (object4 != null) {
                object4.seekTo(l8);
            }
            if ((object4 = this.b) != null) {
                object4.play();
            }
            float f9 = this.w;
            int n10 = 0;
            Object object5 = null;
            float f10 = f9 - 0.0f;
            n9 = f10 == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1);
            if (n9 <= 0 && (n9 = (int)((l10 = l8 - (l9 = 1000L)) == 0L ? 0 : (l10 < 0L ? -1 : 1))) >= 0 && (n9 = (int)(this.J ? 1 : 0)) == 0) {
                object4 = this.j2();
                object5 = LayerFlag.SHOW_TOAST;
                object3 = Utils.a();
                int n11 = R$string.last_played_time;
                object3 = ((Context)object3).getString(n11);
                object2 = com.transsion.postdetail.util.n.d(l8);
                object = new StringBuilder();
                ((StringBuilder)object).append((String)object3);
                object3 = " ";
                ((StringBuilder)object).append((String)object3);
                ((StringBuilder)object).append((String)object2);
                object2 = ((StringBuilder)object).toString();
                object = new Object[n8];
                object[0] = object2;
                ((a)object4).h((LayerFlag)((Object)object5), (Object[])object);
            }
            if ((bl = this.m) && !(bl = this.J)) {
                object2 = this.j2();
                object = LayerFlag.SHOW_TOAST;
                object4 = Utils.a();
                n10 = R$string.analysing_from;
                object4 = ((Context)object4).getString(n10);
                object5 = ((Context)Utils.a()).getResources();
                int n12 = R$array.analysing_array;
                object5 = ((Resources)object5).getStringArray(n12);
                Intrinsics.g(object5, "getStringArray(...)");
                object3 = Random.Default;
                object5 = ArraysKt.y0((Object[])object5, (Random)object3);
                object3 = new StringBuilder();
                ((StringBuilder)object3).append((String)object4);
                ((StringBuilder)object3).append(" [");
                ((StringBuilder)object3).append(object5);
                ((StringBuilder)object3).append("]");
                object4 = ((StringBuilder)object3).toString();
                Object[] objectArray = new Object[n8];
                objectArray[0] = object4;
                ((a)object2).h((LayerFlag)((Object)object), objectArray);
            }
        }
    }

    public static /* synthetic */ void n0(LocalVideoDetailFragment localVideoDetailFragment) {
        LocalVideoDetailFragment.b2(localVideoDetailFragment);
    }

    public static final /* synthetic */ boolean n1(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.H;
    }

    private final int n2() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 31;
        n8 = n8 >= n9 ? 0x4000000 : 0x8000000;
        return n8;
    }

    private final void n3(String object) {
        Object object2 = lg.a.a;
        int n8 = this.L;
        Object object3 = this.r;
        boolean bl = false;
        Object object4 = null;
        object3 = object3 != null ? ((DownloadBean)object3).getSubjectId() : null;
        Object object5 = this.r;
        object5 = object5 != null ? ((DownloadBean)object5).getTotalTitleName() : null;
        Object object6 = this.r;
        object6 = object6 != null ? ((DownloadBean)object6).getResourceId() : null;
        Object object7 = this.r;
        if (object7 != null) {
            object4 = ((DownloadBean)object7).getCreateAtFormat();
        }
        object7 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "playerSetDataSource, isBgPlaying = ";
        stringBuilder.append(string2);
        stringBuilder.append(n8 != 0);
        stringBuilder.append(", subjectId = ");
        stringBuilder.append((String)object3);
        stringBuilder.append(", name:");
        stringBuilder.append((String)object5);
        stringBuilder.append("resourceId = ");
        stringBuilder.append((String)object6);
        stringBuilder.append(", downloadTime:");
        stringBuilder.append((String)object4);
        stringBuilder.append("\uff0c orPlayer:");
        stringBuilder.append(object7);
        stringBuilder.append(", path = ");
        stringBuilder.append((String)object);
        Object object8 = stringBuilder.toString();
        object3 = "long_video_play";
        bl = true;
        ((a$a)object2).c((String)object3, (String)object8, bl);
        boolean bl2 = this.U;
        if (!bl2 && (object2 = this.N) != null) {
            ((VideoSubtitleControl)object2).d0(bl);
        }
        if (!(bl2 = this.L) && (bl2 = this.U)) {
            object2 = this.b;
            if (object2 != null) {
                object2.clearScreen();
            }
            if ((object2 = this.r) != null) {
                ((DownloadBean)object2).setPlayingUrl((String)object);
            }
            if ((object2 = this.b) != null) {
                e e9;
                n8 = ((String)object).hashCode();
                object3 = String.valueOf(n8);
                object7 = this.k2();
                int n9 = 12;
                string2 = null;
                object5 = null;
                object6 = null;
                object8 = e9;
                object4 = object;
                e9 = new e((String)object3, (String)object, 0, null, (MediaItem)object7, n9, null);
                object8 = MusicFloatManager.h;
                object3 = ((MusicFloatManager$a)object8).b();
                object4 = e9.e();
                ((MusicFloatManager)object3).C((String)object4);
                object8 = ((MusicFloatManager$a)object8).b();
                object3 = e9.i();
                ((MusicFloatManager)object8).B((MediaItem)object3);
                object2.setDataSource(e9);
            }
            if ((object2 = this.b) != null) {
                object2.prepare();
            }
            this.u3();
            this.Y = object;
            object = this.X;
            object2 = this.g0;
            n8 = this.m ? 1 : 0;
            long l8 = n8 != 0 ? this.p2() : this.o2();
            ((Handler)object).postDelayed((Runnable)object2, l8);
            return;
        }
        this.U = bl;
    }

    public static /* synthetic */ long o0() {
        return LocalVideoDetailFragment.l3();
    }

    public static final /* synthetic */ boolean o1(LocalVideoDetailFragment localVideoDetailFragment) {
        return localVideoDetailFragment.q;
    }

    private final long o2() {
        return ((Number)this.Z.getValue()).longValue();
    }

    private final void o3(DownloadBean object) {
        boolean bl;
        Object object2;
        Object object3 = this.b;
        long l8 = 0L;
        long l9 = object3 != null ? object3.getDuration() : l8;
        this.x = l9;
        this.S.D1(l9);
        object3 = lg.a.a;
        int n8 = 0;
        Object object4 = null;
        if (object != null) {
            long l10 = ((DownloadBean)object).getReadProgress();
            object2 = l10;
        } else {
            bl = false;
            object2 = null;
        }
        long l11 = this.x;
        float f9 = this.w;
        String string2 = object != null ? ((DownloadBean)object).getResourceId() : null;
        if (object != null) {
            n8 = ((DownloadBean)object).getEpse();
            object4 = n8;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "onPrepare history progress ";
        stringBuilder.append(string3);
        stringBuilder.append(object2);
        stringBuilder.append("\uff0c duration = ");
        stringBuilder.append(l11);
        stringBuilder.append(", unplaySeekProgress = ");
        stringBuilder.append(f9);
        stringBuilder.append(", id =");
        stringBuilder.append(string2);
        object2 = ", epse = ";
        stringBuilder.append((String)object2);
        stringBuilder.append(object4);
        object4 = stringBuilder.toString();
        bl = true;
        String string4 = "long_video_play";
        ((a$a)object3).c(string4, (String)object4, bl);
        object3 = new Ref$LongRef();
        l9 = object != null ? ((DownloadBean)object).getReadProgress() : l8;
        ((Ref$LongRef)object3).element = l9;
        l11 = this.x;
        l9 = Math.abs(l9 - l11);
        l11 = 100;
        long l12 = l9 == l11 ? 0 : (l9 < l11 ? -1 : 1);
        if (l12 < 0) {
            ((Ref$LongRef)object3).element = l8;
        }
        float f10 = this.w;
        float f11 = 0.0f;
        i0 i02 = null;
        float f12 = f10 - 0.0f;
        float f13 = f12 == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1);
        if (f13 > 0) {
            f11 = this.x;
            ((Ref$LongRef)object3).element = l8 = (long)(f10 *= f11);
        }
        if ((l12 = (long)(object = this.C).isEmpty()) != false) {
            long l13 = ((Ref$LongRef)object3).element;
            this.m3(l13);
        } else {
            object = this.c;
            if (object != null) {
                i02 = new i0(this, (Ref$LongRef)object3);
                long l14 = 200L;
                ((View)object).postDelayed(i02, l14);
            }
        }
    }

    public static /* synthetic */ com.transsnet.downloader.manager.g p0() {
        return LocalVideoDetailFragment.Z1();
    }

    public static final /* synthetic */ void p1(LocalVideoDetailFragment localVideoDetailFragment, DownloadBean downloadBean) {
        localVideoDetailFragment.c3(downloadBean);
    }

    private final long p2() {
        return ((Number)this.a0.getValue()).longValue();
    }

    private static final void p3(LocalVideoDetailFragment localVideoDetailFragment, Ref$LongRef ref$LongRef) {
        long l8 = ref$LongRef.element;
        localVideoDetailFragment.m3(l8);
    }

    public static /* synthetic */ void q0(LocalVideoDetailFragment localVideoDetailFragment) {
        LocalVideoDetailFragment.G2(localVideoDetailFragment);
    }

    public static final /* synthetic */ void q1(LocalVideoDetailFragment localVideoDetailFragment) {
        localVideoDetailFragment.e3();
    }

    private final ScreenRotationHelper q2() {
        return (ScreenRotationHelper)this.F.getValue();
    }

    public static /* synthetic */ ScreenRotationHelper r0(LocalVideoDetailFragment localVideoDetailFragment) {
        return LocalVideoDetailFragment.y3(localVideoDetailFragment);
    }

    public static final /* synthetic */ void r1(LocalVideoDetailFragment localVideoDetailFragment, int n8, int n9, String string2) {
        localVideoDetailFragment.f3(n8, n9, string2);
    }

    private final com.transsion.postdetail.ui.dialog.o r2() {
        return (com.transsion.postdetail.ui.dialog.o)this.W.getValue();
    }

    public static /* synthetic */ Unit s0(LocalVideoDetailFragment localVideoDetailFragment, boolean bl, boolean bl2) {
        return LocalVideoDetailFragment.M2(localVideoDetailFragment, bl, bl2);
    }

    public static final /* synthetic */ void s1(LocalVideoDetailFragment localVideoDetailFragment, DownloadBean downloadBean) {
        localVideoDetailFragment.o3(downloadBean);
    }

    private final VideoDetailPlayDao s2() {
        return (VideoDetailPlayDao)this.D.getValue();
    }

    public static /* synthetic */ void s3(LocalVideoDetailFragment localVideoDetailFragment, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        localVideoDetailFragment.r3(bl);
    }

    public static /* synthetic */ Unit t0(LocalVideoDetailFragment localVideoDetailFragment, boolean bl) {
        return LocalVideoDetailFragment.w2(localVideoDetailFragment, bl);
    }

    public static final /* synthetic */ void t1(LocalVideoDetailFragment localVideoDetailFragment) {
        localVideoDetailFragment.u3();
    }

    /*
     * Unable to fully structure code
     */
    private final void t3() {
        var1_1 = this.isAdded();
        if (var1_1 && !(var1_1 = this.isDetached()) && !(var1_1 = this.isRemoving())) {
            var2_2 = this.getParentFragmentManager().y0();
            var3_3 = "getFragments(...)";
            Intrinsics.g(var2_2, (String)var3_3);
            var2_2 = var2_2.iterator();
            while (var4_5 = var2_2.hasNext()) {
                var3_3 = (Fragment)var2_2.next();
                var5_6 = var3_3 instanceof BaseDialog;
                if (!var5_6) continue;
                ** try [egrp 0[TRYBLOCK] [0 : 88->91)] { 
lbl12:
                // 1 sources

                var3_3 = (BaseDialog)var3_3;
                var3_3.dismissAllowingStateLoss();
                var3_3 = Unit.a;
                try {
                    Result.constructor-impl(var3_3);
                }
lbl22:
                // 4 sources

                catch (Throwable var3_4) {
                    var3_3 = ResultKt.a(var3_4);
                    Result.constructor-impl(var3_3);
                }
            }
        }
    }

    public static /* synthetic */ IAudioApi u0() {
        return LocalVideoDetailFragment.W1();
    }

    public static final /* synthetic */ void u1(LocalVideoDetailFragment localVideoDetailFragment, DownloadBean downloadBean, long l8, boolean bl) {
        localVideoDetailFragment.v3(downloadBean, l8, bl);
    }

    private static final Handler u2() {
        Looper looper = Looper.myLooper();
        Intrinsics.e(looper);
        Handler handler = new Handler(looper);
        return handler;
    }

    private final void u3() {
        Runnable runnable2;
        this.Y = null;
        Object object = this.d;
        if (object != null) {
            runnable2 = null;
            ((com.transsion.postdetail.layer.local.c0)object).M(false);
        }
        object = this.X;
        runnable2 = this.g0;
        ((Handler)object).removeCallbacks(runnable2);
    }

    public static /* synthetic */ void v0(LocalVideoDetailFragment localVideoDetailFragment, Map map2) {
        LocalVideoDetailFragment.B3(localVideoDetailFragment, map2);
    }

    public static final /* synthetic */ Object v1(LocalVideoDetailFragment localVideoDetailFragment, DownloadBean downloadBean, Continuation continuation) {
        return localVideoDetailFragment.x3(downloadBean, continuation);
    }

    private final void v2() {
        boolean bl = this.isAdded();
        if (bl && !(bl = this.isDetached()) && !(bl = this.isRemoving())) {
            bl = this.K;
            if (bl) {
                return;
            }
            Object object = lg.a.a;
            String[] stringArray = new String[]{"\u6ca1\u5b57\u5e55\u51c6\u5907\u63d0\u793a\u7528\u6237"};
            int n8 = 4;
            String string2 = "ORSubtitle";
            a$a.r((a$a)object, string2, stringArray, false, n8, null);
            Object object2 = com.transsion.baselib.report.launch.b.a.b();
            object = "no_subtitle_tip_again";
            boolean bl2 = true;
            bl = ((MMKV)object2).getBoolean((String)object, bl2);
            if (bl && (object2 = this.N) != null) {
                int n9 = 2;
                stringArray = null;
                VideoSubtitleControl.m0((VideoSubtitleControl)object2, bl2, false, n9, null);
            }
        }
    }

    private final void v3(DownloadBean downloadBean, long l8, boolean bl) {
        kotlinx.coroutines.n0 n02 = kotlinx.coroutines.o0.a(y0.b());
        LocalVideoDetailFragment$save$1 localVideoDetailFragment$save$1 = new LocalVideoDetailFragment$save$1(bl, this, l8, downloadBean, null);
        kotlinx.coroutines.i.d(n02, null, null, localVideoDetailFragment$save$1, 3, null);
    }

    public static /* synthetic */ Handler w0() {
        return LocalVideoDetailFragment.u2();
    }

    public static final /* synthetic */ void w1(LocalVideoDetailFragment localVideoDetailFragment, boolean bl) {
        localVideoDetailFragment.p = bl;
    }

    private static final Unit w2(LocalVideoDetailFragment object, boolean bl) {
        boolean bl2;
        g g9;
        ((LocalVideoDetailFragment)object).b0 = bl;
        if (bl && (g9 = ((LocalVideoDetailFragment)object).b) != null && (bl = g9.isPlaying()) == (bl2 = true) && (object = ((LocalVideoDetailFragment)object).b) != null) {
            object.pause();
        }
        return Unit.a;
    }

    static /* synthetic */ void w3(LocalVideoDetailFragment localVideoDetailFragment, DownloadBean downloadBean, long l8, boolean bl, int n8, Object object) {
        if ((n8 &= 4) != 0) {
            bl = false;
        }
        localVideoDetailFragment.v3(downloadBean, l8, bl);
    }

    public static /* synthetic */ Unit x0(LocalVideoDetailFragment localVideoDetailFragment, MemberGuideBannerView memberGuideBannerView) {
        return LocalVideoDetailFragment.D2(localVideoDetailFragment, memberGuideBannerView);
    }

    public static final /* synthetic */ void x1(LocalVideoDetailFragment localVideoDetailFragment, DownloadBean downloadBean) {
        localVideoDetailFragment.r = downloadBean;
    }

    private static final void x2(LocalVideoDetailFragment object, View object2) {
        object2 = ((LocalVideoDetailFragment)object).Q;
        LocalUiType localUiType = LocalUiType.LAND;
        if (object2 == localUiType) {
            localUiType = LocalUiType.MIDDLE;
        }
        object = ((LocalVideoDetailFragment)object).j2();
        object2 = LayerFlag.SCREEN_ORIENTATION_CHANGED;
        Object[] objectArray = new Object[]{localUiType};
        ((a)object).h((LayerFlag)((Object)object2), objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final Object x3(DownloadBean downloadBean, Continuation continuation) {
        Object object;
        int n8;
        Object object2 = downloadBean.getSubjectId();
        Object object3 = "";
        Object object4 = object2 == null ? object3 : object2;
        object2 = downloadBean.getResourceId();
        Object object5 = object2 == null ? object3 : object2;
        int n9 = downloadBean.getEp();
        int n10 = downloadBean.getSe();
        long l8 = downloadBean.getReadProgress();
        Long l9 = downloadBean.getDuration();
        object2 = downloadBean.getSubjectName();
        if (object2 == null) {
            object2 = downloadBean.getFileName();
        }
        String string2 = object2;
        String string3 = downloadBean.getUrl();
        long l10 = downloadBean.getLastPlayTimeStamp();
        String string4 = downloadBean.getCover();
        String string5 = downloadBean.getThumbnail();
        String string6 = downloadBean.getAverageHueLight();
        object2 = downloadBean.getSubjectDurationSeconds();
        if (object2 != null) {
            n8 = (Integer)object2;
            object = object3;
            long l11 = n8;
            object2 = Boxing.e(l11);
        } else {
            object = object3;
            n8 = 0;
            object2 = null;
        }
        Object object6 = object2;
        n8 = downloadBean.getSubjectType();
        String string7 = PlayMode.DOWNLOAD.getValue();
        String string8 = downloadBean.getUrl();
        String string9 = downloadBean.getPath();
        object3 = downloadBean.getSize();
        long l12 = object3 != null ? (Long)object3 : 0L;
        long l13 = l12;
        object3 = downloadBean.getOps();
        Object object7 = object3 == null ? object : object3;
        object = object3;
        Integer n11 = Boxing.d(n8);
        int n12 = 66061312;
        object3 = new VideoDetailPlayBean((String)object4, (String)object5, n9, n10, l8, string2, string4, string5, string3, l10, null, l9, (Long)object6, string6, n11, false, string7, string8, string9, l13, null, null, null, false, false, false, (String)object7, n12, null);
        object2 = this.s2();
        object = continuation;
        object2 = object2.p((VideoDetailPlayBean)object3, continuation);
        object3 = IntrinsicsKt.f();
        if (object2 == object3) {
            return object2;
        }
        return Unit.a;
    }

    public static /* synthetic */ o y0(LocalVideoDetailFragment localVideoDetailFragment) {
        return LocalVideoDetailFragment.g3(localVideoDetailFragment);
    }

    public static final /* synthetic */ void y1(LocalVideoDetailFragment localVideoDetailFragment, DownloadBean downloadBean, boolean bl) {
        localVideoDetailFragment.A3(downloadBean, bl);
    }

    private final void y2() {
        com.transsion.baselib.report.l.a.g(this);
    }

    private static final ScreenRotationHelper y3(LocalVideoDetailFragment localVideoDetailFragment) {
        Context context = localVideoDetailFragment.requireContext();
        Intrinsics.g(context, "requireContext(...)");
        LocalVideoDetailFragment$screenHelper$2$1 localVideoDetailFragment$screenHelper$2$1 = new LocalVideoDetailFragment$screenHelper$2$1(localVideoDetailFragment);
        LocalVideoDetailFragment$screenHelper$2$2 localVideoDetailFragment$screenHelper$2$2 = new LocalVideoDetailFragment$screenHelper$2$2(localVideoDetailFragment);
        ScreenRotationHelper screenRotationHelper = new ScreenRotationHelper(context, localVideoDetailFragment$screenHelper$2$1, localVideoDetailFragment$screenHelper$2$2);
        return screenRotationHelper;
    }

    public static /* synthetic */ Unit z0(LocalVideoDetailFragment localVideoDetailFragment, Float f9) {
        return LocalVideoDetailFragment.V2(localVideoDetailFragment, f9);
    }

    public static final /* synthetic */ void z1(LocalVideoDetailFragment localVideoDetailFragment, boolean bl) {
        localVideoDetailFragment.m = bl;
    }

    private final void z2() {
        Bundle bundle = this.getArguments();
        if (bundle != null) {
            int n8;
            int n9;
            String string2 = bundle.getString("extra_local_path");
            String string3 = "";
            if (string2 == null) {
                string2 = string3;
            }
            this.e = string2;
            string2 = bundle.getString("extra_url");
            if (string2 == null) {
                string2 = string3;
            }
            this.f = string2;
            string2 = bundle.getString("extra_proxy_url");
            if (string2 == null) {
                string2 = string3;
            }
            this.g = string2;
            string2 = bundle.getString("extra_resource_id");
            if (string2 == null) {
                string2 = string3;
            }
            this.h = string2;
            string2 = bundle.getString("extra_subject_id");
            if (string2 == null) {
                string2 = string3;
            }
            this.k = string2;
            string2 = bundle.getString("extra_name");
            if (string2 == null) {
                string2 = string3;
            }
            this.i = string2;
            string2 = bundle.getString("extra_post_id");
            if (string2 == null) {
                string2 = string3;
            }
            this.j = string2;
            this.p = n9 = bundle.getBoolean("extra_completed");
            this.q = n9 = bundle.getBoolean("extra_is_series");
            string2 = bundle.getString("extra_page_from");
            if (string2 != null) {
                string3 = string2;
            }
            this.l = string3;
            this.z = n9 = bundle.getInt("extra_height");
            this.y = n9 = bundle.getInt("extra_width");
            int n10 = -1;
            this.A = n9 = bundle.getInt("extra_parent_position", n10);
            string2 = "extra_position";
            this.B = n8 = bundle.getInt(string2, n10);
            n8 = this.p ^ 1;
            this.m = n8;
        }
    }

    public final void C3(LocalUiType localUiType) {
        this.Q = localUiType;
    }

    public final void D3(boolean bl) {
        this.R = bl;
    }

    public final boolean W2() {
        return this.b0;
    }

    public final void Y1(String string2, String string3) {
        a a9 = this.j2();
        LayerFlag layerFlag = LayerFlag.SERIES_PLAY;
        Object[] objectArray = new Object[]{string2, string3};
        a9.h(layerFlag, objectArray);
    }

    public final void a3(boolean bl) {
        com.transsion.postdetail.layer.local.c0 c02 = this.d;
        if (c02 != null) {
            c02.F(bl);
        }
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, d d9) {
        f$a.a(this, bl, n8, n9, d9);
    }

    public final void d2() {
        com.transsion.postdetail.layer.local.c0 c02 = this.d;
        if (c02 != null) {
            c02.q();
        }
    }

    public final void d3() {
        this.S.m2();
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public final void i3() {
        boolean bl;
        g g9 = this.b;
        if (g9 != null && !(bl = g9.isPlaying()) && !(bl = this.b0) && (g9 = this.b) != null) {
            g9.play();
        }
    }

    public void initListener() {
    }

    public void initPlayer() {
        f$a.b(this);
    }

    public void initViewData() {
        MusicFloatManager.h.b().u();
        this.initView();
        this.A2();
        Object object = this.l;
        int n8 = object.length();
        if (n8 == 0) {
            this.l = object = hj.i.a.i();
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            String string2 = "page_from";
            String string3 = this.l;
            object = ((HashMap)object).put(string2, string3);
        }
    }

    public void initViewModel() {
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isRegisteDeviceKeyMonitor() {
        return true;
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("local_video_detail", false, 2, null);
        return b9;
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e e9) {
        f$a.c(this, e9);
    }

    public void onAttach(Context object) {
        Intrinsics.h(object, "context");
        super.onAttach((Context)object);
        object = this.j2();
        Object object2 = new g1(this);
        ((a)object).d((BaseLayer)object2);
        object = this.j2();
        object2 = new u0(this);
        ((a)object).d((BaseLayer)object2);
        object = this.j2();
        object2 = new LocalVideoMiddleLayer(this);
        ((a)object).d((BaseLayer)object2);
        object = this.j2();
        object2 = LayerFlag.SET_MANAGER;
        a a9 = this.j2();
        Object[] objectArray = new Object[]{a9};
        ((a)object).e((LayerFlag)((Object)object2), objectArray);
        object = new LocalVideoDetailFragment$f(this);
        this.requireActivity().getOnBackPressedDispatcher().i(this, (androidx.activity.u)object);
    }

    public void onBackgroundStatusChange(boolean bl) {
        com.transsion.postdetail.layer.local.c0 c02;
        if (bl && (c02 = this.d) != null) {
            boolean bl2 = true;
            c02.b(bl2);
        }
    }

    public void onBufferedPosition(long l8, e e9) {
        f$a.d(this, l8, e9);
    }

    public void onCompletion(e e9) {
        f$a.e(this, e9);
    }

    public void onConfigurationChanged(Configuration object) {
        Class<IFloatingApi> clazz = "newConfig";
        Intrinsics.h(object, (String)((Object)clazz));
        super.onConfigurationChanged((Configuration)object);
        a$a a$a = lg.a.a;
        String string2 = this.a;
        int n8 = ((Configuration)object).orientation;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("onConfigurationChanged ");
        charSequence.append(n8);
        charSequence = charSequence.toString();
        int n9 = 4;
        a$a.f(a$a, string2, (String)charSequence, false, n9, null);
        int n10 = ((Configuration)object).orientation;
        n8 = 2;
        if (n10 == n8) {
            object = this.e2();
            if (object != null) {
                object.pause();
            }
        } else {
            n8 = 1;
            if (n10 == n8) {
                n10 = 0;
                object = new Object[]{};
                clazz = IFloatingApi.class;
                if ((object = (IFloatingApi)TheRouter.d(clazz, (Object[])object)) != null) {
                    object.show();
                }
            }
        }
    }

    public void onConnected(Network object, NetworkCapabilities object2) {
        int n8;
        StringBuilder stringBuilder;
        String string2;
        String string3;
        Object[] objectArray;
        Object[] objectArray2 = null;
        Object object3 = "network";
        Intrinsics.h(object, (String)object3);
        Intrinsics.h(object2, "networkCapabilities");
        object = this.r;
        int n9 = 1;
        if (object != null) {
            object3 = lg.a.a;
            objectArray = com.transsion.baselib.report.a.a.a();
            string3 = ((DownloadBean)object).getTotalTitleName();
            string2 = ((DownloadBean)object).getSubtitleResId();
            stringBuilder = new StringBuilder();
            String string4 = "\u7f51\u7edc\u8fde\u63a5\u6210\u529f\u5f00\u59cb\u68c0\u6d4b\u5b57\u5e55,name:";
            stringBuilder.append(string4);
            stringBuilder.append(string3);
            stringBuilder.append(", subtitleResId:");
            stringBuilder.append(string2);
            string3 = stringBuilder.toString();
            ((a$a)object3).c((String)objectArray, string3, n9 != 0);
            object3 = com.transsion.subtitle.h.a.b();
            int n10 = 2;
            string3 = null;
            h$b.a((h)object3, (DownloadBean)object, null, n10, null);
        }
        if ((n8 = this.m) != 0 && (n8 = this.isResumed()) != 0) {
            object = this.r;
            if (object != null) {
                object3 = this.g2();
                object3.k((DownloadBean)object);
            }
            objectArray = lg.a.a;
            string3 = this.a;
            int n11 = 4;
            string2 = "onNetworkConnected";
            stringBuilder = null;
            a$a.v((a$a)objectArray, string3, string2, false, n11, null);
            object = this.b;
            if (object != null && (n8 = object.isPlaying()) == 0 || (object = this.b) != null && (n8 = object.isLoading()) == n9) {
                object = this.j2();
                object3 = LayerFlag.LOADING_BEGIN;
                objectArray = new Object[]{};
                ((a)object).g((LayerFlag)((Object)object3), objectArray);
                this.a2();
                object = this.T;
                if (object == null && (n8 = (int)(this.b0 ? 1 : 0)) == 0) {
                    object = this.b;
                    if (object != null) {
                        object.play();
                    }
                } else {
                    this.r3(false);
                }
            }
            object = this.j2();
            object3 = LayerFlag.NETWORK_CHANGE;
            object2 = new Object[n9];
            object2[0] = objectArray = Boolean.TRUE;
            ((a)object).h((LayerFlag)((Object)object3), object2);
            n8 = this.H ? 1 : 0;
            if (n8 != 0) {
                object = this.j2();
                object2 = LayerFlag.PLAYER_TIMEOUT_TIPS;
                objectArray2 = new Object[]{};
                ((a)object).h((LayerFlag)((Object)object2), objectArray2);
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        Object object = lg.a.a;
        Object object2 = this.a;
        int n8 = 4;
        a$a.f((a$a)object, object2, "onDestroy", false, n8, null);
        object = this.r;
        int n9 = 1;
        Object[] objectArray = null;
        if (object != null) {
            ((DownloadBean)object).setQuitDPRestart(n9 != 0);
            ((DownloadBean)object).setDownloadingPlay(false);
        }
        object = com.transsion.baselib.report.l.a;
        ((com.transsion.baselib.report.l)object).u(this);
        boolean bl = this.m;
        if (bl) {
            object = this.g2();
            object.d();
        }
        this.F3();
        object = this.d;
        if (object != null) {
            com.transsion.postdetail.layer.local.c0.c((com.transsion.postdetail.layer.local.c0)object, false, n9, null);
        }
        if ((object = (l)this.getMViewBinding()) != null && (object = ((l)object).b()) != null) {
            ((View)object).setKeepScreenOn(false);
        }
        if ((object = this.N) != null) {
            ((VideoSubtitleControl)object).N();
        }
        object = this.j2();
        object2 = LayerFlag.FRAGMENT_DESTROY;
        objectArray = new Object[]{};
        ((a)object).h((LayerFlag)((Object)object2), objectArray);
        object = this.e2();
        if (object != null) {
            object.removePlayerListener(this);
        }
        this.g2().o();
        object = this.g2();
        object2 = this.h0;
        object.x((lj.m0)object2);
        this.S.l2();
        object = this.b;
        if (object != null) {
            object2 = this.f0;
            object.removePlayerListener((f)object2);
        }
        object = this.X;
        object2 = this.g0;
        ((Handler)object).removeCallbacks((Runnable)object2);
        object = this.getContext();
        if (object != null && !(bl = com.transsion.baseui.util.b.a((Context)object))) {
            object = this.q2();
            ((ScreenRotationHelper)object).l();
        }
        this.setMViewBinding(null);
    }

    public void onDisconnected() {
        int n8 = 1;
        int n9 = this.m ? 1 : 0;
        if (n9 != 0) {
            Object object = lg.a.a;
            Object object2 = this.b;
            if (object2 != null) {
                boolean bl = object2.isLoading();
                object2 = bl;
            } else {
                boolean bl = false;
                object2 = null;
            }
            boolean bl = this.o;
            boolean bl2 = this.n;
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "onNetworkDisconnected  isLoading= ";
            stringBuilder.append(string2);
            stringBuilder.append(object2);
            stringBuilder.append(", isPrepare = ");
            stringBuilder.append(bl);
            stringBuilder.append(", isDownloadingPlayStart =");
            stringBuilder.append(bl2);
            object2 = stringBuilder.toString();
            Object object3 = "long_video_play";
            ((a$a)object).c((String)object3, (String)object2, n8 != 0);
            object = this.b;
            if (object != null && (n9 = object.isLoading()) == n8 || (n9 = this.n) == 0 || (n9 = this.o) == 0) {
                object = this.j2();
                object2 = LayerFlag.NETWORK_CHANGE;
                Object[] objectArray = new Object[n8];
                object3 = Boolean.FALSE;
                bl2 = false;
                objectArray[0] = object3;
                ((a)object).h((LayerFlag)((Object)object2), objectArray);
            }
        }
    }

    public void onFocusChange(boolean bl) {
        f$a.g(this, bl);
    }

    public void onHomeClick() {
        super.onHomeClick();
        Object object = lg.a.a;
        int n8 = 1;
        ((a$a)object).c("VideoFloat", "local onHomeClick", n8 != 0);
        object = this.j2();
        LayerFlag layerFlag = LayerFlag.SHOW_FLOAT_2_WINDOW;
        Object[] objectArray = new Object[n8];
        FloatActionType floatActionType = FloatActionType.HOME;
        objectArray[0] = floatActionType;
        ((a)object).h(layerFlag, objectArray);
    }

    public void onIsPlayingChanged(boolean bl) {
        f$a.h(this, bl);
    }

    public void onLoadingBegin(e e9) {
        f$a.i(this, e9);
    }

    public void onLoadingEnd(e e9) {
        f$a.k(this, e9);
    }

    public void onLoadingProgress(int n8, float f9, e e9) {
        f$a.m(this, n8, f9, e9);
    }

    public void onLoopingStart() {
        f$a.o(this);
    }

    public void onMediaItemTransition(String string2) {
        f$a.p(this, string2);
    }

    public void onPause() {
        super.onPause();
        boolean bl = this.K;
        if (bl) {
            return;
        }
        Object object = this.j2();
        LayerFlag layerFlag = LayerFlag.FRAGMENT_PAUSE;
        Object[] objectArray = new Object[]{};
        ((a)object).h(layerFlag, objectArray);
        object = this.m2();
        if (object != null) {
            ((OrientationEventListener)object).disable();
        }
        this.S.t2();
    }

    public void onPictureInPictureModeChanged(boolean bl) {
        super.onPictureInPictureModeChanged(bl);
        Object object = this.j2();
        LayerFlag layerFlag = LayerFlag.INTO_PIP;
        Boolean bl2 = bl;
        int n8 = 1;
        Object[] objectArray = new Object[n8];
        objectArray[0] = bl2;
        ((a)object).h(layerFlag, objectArray);
        ox.e.a.b().onPipModeChanged(bl);
        object = this.d;
        if (object != null) {
            ((com.transsion.postdetail.layer.local.c0)object).D(bl);
        }
    }

    public void onPlayError(PlayError playError, e e9) {
        f$a.q(this, playError, e9);
    }

    public void onPlayerRelease(e e9) {
        f$a.t(this, e9);
    }

    public void onPlayerReset() {
        f$a.v(this);
    }

    public void onPrepare(e e9) {
        f$a.w(this, e9);
    }

    public void onProgress(long l8, e e9) {
        f$a.y(this, l8, e9);
    }

    public void onRecentClick() {
        super.onRecentClick();
        Object object = lg.a.a;
        int n8 = 1;
        ((a$a)object).c("VideoFloat", "local onRecentClick", n8 != 0);
        object = this.j2();
        LayerFlag layerFlag = LayerFlag.SHOW_FLOAT_2_WINDOW;
        Object[] objectArray = new Object[n8];
        FloatActionType floatActionType = FloatActionType.HOME;
        objectArray[0] = floatActionType;
        ((a)object).h(layerFlag, objectArray);
    }

    public void onRenderFirstFrame() {
        f$a.A(this);
    }

    public void onResume() {
        super.onResume();
        boolean bl = this.K;
        if (bl) {
            return;
        }
        Object object = this.j2();
        LayerFlag layerFlag = LayerFlag.FRAGMENT_RESUME;
        Object[] objectArray = new Object[]{};
        ((a)object).h(layerFlag, objectArray);
        object = this.m2();
        if (object != null) {
            ((OrientationEventListener)object).enable();
        }
        this.S.u2();
    }

    public void onSetDataSource() {
        f$a.B(this);
    }

    public void onStop() {
        Object object = this.r;
        long l8 = this.v;
        int n8 = 4;
        Object object2 = this;
        LocalVideoDetailFragment.w3(this, object, l8, false, n8, null);
        boolean bl = this.K;
        if (!bl) {
            object2 = this.j2();
            object = LayerFlag.FRAGMENT_STOP;
            Object[] objectArray = new Object[]{};
            ((a)object2).h((LayerFlag)((Object)object), objectArray);
        }
        super.onStop();
    }

    public void onTracksAudioBitrateChange(int n8) {
        f$a.C(this, n8);
    }

    public void onTracksChange(c c9) {
        f$a.D(this, c9);
    }

    public void onTracksVideoBitrateChange(int n8) {
        f$a.E(this, n8);
    }

    public void onVideoPause(e e9) {
        f$a.F(this, e9);
    }

    public void onVideoSizeChanged(int n8, int n9) {
        f$a.H(this, n8, n9);
    }

    public void onVideoStart(e e9) {
        f$a.I(this, e9);
    }

    public final void q3() {
        boolean bl = this.K;
        if (!bl) {
            a a9 = this.j2();
            LayerFlag layerFlag = LayerFlag.RELEASE_PLAYER;
            Object[] objectArray = new Object[]{};
            a9.h(layerFlag, objectArray);
        }
        this.u3();
    }

    public final void r3(boolean bl) {
        boolean bl2 = this.L;
        if (!bl2 && (bl2 = this.U)) {
            boolean bl3;
            Object object;
            bl2 = false;
            Object[] objectArray = null;
            if (bl) {
                object = this.M;
                ((AtomicInteger)object).set(0);
            }
            if ((bl = ((AtomicInteger)(object = this.M)).get()) > (bl3 = 2 != 0)) {
                return;
            }
            bl = false;
            this.T = null;
            object = this.M;
            bl3 = true;
            ((AtomicInteger)object).getAndAdd(bl3 ? 1 : 0);
            object = lg.a.a;
            String string2 = "long_video_play";
            String string3 = "video error\uff0creload~~";
            ((a$a)object).x(string2, string3, bl3);
            object = this.b;
            if (object != null) {
                object.stop();
            }
            if ((object = this.b) != null) {
                object.reset();
            }
            this.o = false;
            this.J = bl3;
            object = this.j2();
            LayerFlag layerFlag = LayerFlag.LOADING_BEGIN;
            objectArray = new Object[]{};
            ((a)object).g(layerFlag, objectArray);
            bl = this.m;
            object = !bl ? this.e : this.g;
            this.n3((String)object);
        }
    }

    public void retryLoadData() {
    }

    public void setOnSeekCompleteListener() {
        f$a.K(this);
    }

    public l t2(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = so.l.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public final void z3(long l8, float f9) {
        boolean bl;
        com.transsion.postdetail.layer.local.c0 c02 = this.d;
        if (c02 != null) {
            c02.q();
        }
        if (!(bl = this.o)) {
            this.w = f9;
        }
        this.v = l8;
    }
}

