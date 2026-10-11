/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import cn.u;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.therouter.TheRouter;
import com.tn.lib.util.networkinfo.NetworkType;
import com.tn.lib.view.SecondariesSeekBar;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.core.utils.e;
import com.transsion.moviedetail.fragment.TrailerFragment$a;
import com.transsion.moviedetail.fragment.TrailerFragment$b;
import com.transsion.moviedetail.fragment.TrailerFragment$c;
import com.transsion.moviedetail.fragment.a3;
import com.transsion.moviedetail.fragment.d3;
import com.transsion.moviedetail.fragment.e3;
import com.transsion.moviedetail.fragment.y2;
import com.transsion.moviedetail.fragment.z2;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PreVideoAddress;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.postdetail.R$drawable;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.util.n;
import com.transsion.room.api.IAudioApi;
import ej.f$a;
import java.util.LinkedHashMap;
import ko.l0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import mo.c;
import mo.d;
import nh.m;
import nh.n$a;

public final class TrailerFragment
extends BaseFragment
implements f,
nh.n {
    public static final TrailerFragment$a s;
    private PreVideoAddress a;
    private long b;
    private boolean c;
    private int d;
    private boolean e;
    private Trailer f;
    private final String g;
    private final Lazy h;
    private final Lazy i;
    private final Lazy j;
    private long k;
    private long l;
    private String[] m;
    private int n;
    private final Runnable o;
    private PlayError p;
    private View q;
    private final Runnable r;

    static {
        TrailerFragment$a trailerFragment$a;
        s = trailerFragment$a = new TrailerFragment$a(null);
    }

    public TrailerFragment() {
        this.g = "TrailerFragment";
        Object object = new y2();
        object = LazyKt.b((Function0)object);
        this.h = object;
        object = new z2();
        object = LazyKt.b((Function0)object);
        this.i = object;
        object = new a3(this);
        object = LazyKt.b((Function0)object);
        this.j = object;
        object = new String[]{".", "..", "..."};
        this.m = object;
        super(this);
        this.o = object;
        super(this);
        this.r = object;
    }

    private final void A0() {
        Object object = lg.a.a;
        String string2 = this.g;
        a$a.f((a$a)object, string2, "video error\uff0creload~~", false, 4, null);
        this.k = 0L;
        this.p0().stop();
        this.p0().reset();
        this.p0().prepare();
        object = this.p0();
        long l8 = this.l;
        object.seekTo(l8);
        this.I0();
    }

    private final void B0(Trailer object) {
        String string2;
        String string3;
        long l8;
        long l9;
        long l10;
        Object object2 = ((Trailer)object).getCover();
        this.D0((Cover)object2);
        object = ((Trailer)object).getVideoAddress();
        this.a = object;
        object = (u)this.getMViewBinding();
        if (object != null && (object = ((u)object).l) != null) {
            l10 = 100;
            ((SecondariesSeekBar)object).setMax(l10);
        }
        object = this.a;
        l10 = 0L;
        if (object != null && (object = ((PreVideoAddress)object).getDuration()) != null) {
            l9 = ((Number)object).intValue() * 1000;
            l8 = l9;
        } else {
            l8 = l10;
        }
        this.b = l8;
        l9 = l8 == l10 ? 0 : (l8 < l10 ? -1 : 1);
        if (l9 > 0) {
            object = com.transsion.postdetail.util.n.d(l8);
            object2 = new StringBuilder();
            string3 = "00:00/";
            ((StringBuilder)object2).append(string3);
            ((StringBuilder)object2).append((String)object);
            object = ((StringBuilder)object2).toString();
            object2 = (u)this.getMViewBinding();
            if (object2 != null && (object2 = ((u)object2).m) != null) {
                ((TextView)object2).setText((CharSequence)object);
            }
        }
        if ((object = this.a) != null && (string2 = ((PreVideoAddress)object).getUrl()) != null) {
            ao.e e9;
            object = this.p0();
            int n8 = 28;
            object2 = e9;
            string3 = string2;
            e9 = new ao.e(string2, string2, 0, null, null, n8, null);
            object.setDataSource(e9);
        }
    }

    private final void C0() {
        Object object = (u)this.getMViewBinding();
        if (object != null && (object = ((u)object).e) != null) {
            jg.c.k((View)object);
        }
        if ((object = (u)this.getMViewBinding()) != null && (object = ((u)object).d) != null) {
            jg.c.k((View)object);
        }
    }

    private final void D0(Cover cover) {
        if (cover == null) {
            return;
        }
        Object object = (u)this.getMViewBinding();
        if (object != null) {
            int n8 = com.transsion.core.utils.e.f();
            Object object2 = ej.f.a;
            Object object3 = cover.getUrl();
            String string2 = "";
            if (object3 == null) {
                object3 = string2;
            }
            int n9 = 12;
            object2 = f$a.e((f$a)object2, (String)object3, n8, false, false, n9, null);
            object3 = cover.getThumbnail();
            Object object4 = object3 == null ? string2 : object3;
            com.transsion.base.image.blurhash.e e9 = com.transsion.base.image.blurhash.e.a;
            e3 e32 = new e3((u)object);
            int n10 = 6;
            com.transsion.base.image.blurhash.e.d(e9, (String)object4, 0, 0, e32, n10, null);
            object3 = Glide.with(this.requireContext());
            object2 = ((RequestManager)object3).load((String)object2);
            object = ((u)object).e;
            ((RequestBuilder)object2).into((ImageView)object);
        }
    }

    private static final Unit E0(u u8, BitmapDrawable bitmapDrawable) {
        Intrinsics.h(bitmapDrawable, "it");
        u8.d.setImageDrawable(bitmapDrawable);
        return Unit.a;
    }

    private final void F0(int n8) {
        Object object;
        int n9;
        Object object2 = this.q;
        if (object2 == null) {
            object2 = (u)this.getMViewBinding();
            if (object2 != null && (object2 = ((u)object2).n) != null) {
                object2 = ((ViewStub)object2).inflate();
            } else {
                n9 = 0;
                object2 = null;
            }
            this.q = object2;
        }
        n9 = 1;
        String string2 = "getString(...)";
        if (n8 == n9) {
            object2 = Utils.a();
            int n10 = R$string.downloading_play_timeout;
            Intrinsics.g(((Context)object2).getString(n10), string2);
            object2 = Utils.a();
            n10 = R$string.downloading_play_timeout_reload;
            object2 = ((Context)object2).getString(n10);
            Intrinsics.g(object2, string2);
            this.d = n9 = -1;
        } else {
            object2 = Utils.a();
            int n11 = R$string.downloading_play_load_failed;
            Intrinsics.g(((Context)object2).getString(n11), string2);
            object2 = Utils.a();
            n11 = R$string.turn_on_network;
            object2 = ((Context)object2).getString(n11);
            Intrinsics.g(object2, string2);
            this.d = n9 = 22;
        }
        this.p0().pause();
        object2 = (u)this.getMViewBinding();
        if (object2 != null && (object2 = ((u)object2).d) != null) {
            jg.c.k((View)object2);
        }
        if ((object2 = (u)this.getMViewBinding()) != null && (object2 = ((u)object2).e) != null) {
            jg.c.g((View)object2);
        }
        if ((object2 = (u)this.getMViewBinding()) != null && (object2 = ((u)object2).b) != null) {
            jg.c.g((View)object2);
        }
        if ((object2 = this.q) != null) {
            jg.c.k((View)object2);
        }
        if ((object2 = this.q) != null) {
            object = n8;
            ((View)object2).setTag(object);
        }
        if ((object = (u)this.getMViewBinding()) != null && (object = ((u)object).k) != null) {
            n9 = R$drawable.post_icon_play;
            ((AppCompatImageView)object).setImageResource(n9);
        }
        if ((object = (u)this.getMViewBinding()) != null && (object = ((u)object).k) != null) {
            n9 = 0;
            object2 = null;
            ((View)object).setKeepScreenOn(false);
        }
    }

    private final void G0(long l8) {
        Handler handler = this.o0();
        Runnable runnable2 = this.r;
        handler.removeCallbacks(runnable2);
        handler = this.o0();
        runnable2 = this.r;
        handler.postDelayed(runnable2, l8);
    }

    private static final void H0(TrailerFragment trailerFragment) {
        trailerFragment.F0(0);
    }

    private final void I0() {
        int n8;
        Object object = this.getMAudioApi();
        if (object != null) {
            object.pause();
        }
        this.d = 10;
        int n9 = 0;
        this.p = null;
        this.p0().play();
        object = this.q;
        if (object != null) {
            jg.c.g((View)object);
        }
        if ((object = (u)this.getMViewBinding()) != null && (object = ((u)object).f) != null) {
            jg.c.g((View)object);
        }
        if ((object = (u)this.getMViewBinding()) != null && (object = ((u)object).c) != null) {
            jg.c.k((View)object);
        }
        if ((object = (u)this.getMViewBinding()) != null && (object = ((u)object).k) != null) {
            n8 = R$drawable.post_icon_pause;
            ((AppCompatImageView)object).setImageResource(n8);
        }
        object = this.o0();
        Object object2 = this.r;
        ((Handler)object).removeCallbacks((Runnable)object2);
        object = this.f;
        if (object != null && (n9 = ((Trailer)object).getSubjectType()) == (n8 = ((SubjectType)((Object)(object2 = SubjectType.MUSIC))).getValue())) {
            this.C0();
        } else {
            this.n0();
        }
    }

    public static /* synthetic */ Unit a0(u u8, BitmapDrawable bitmapDrawable) {
        return TrailerFragment.E0(u8, bitmapDrawable);
    }

    public static /* synthetic */ void b0(TrailerFragment trailerFragment) {
        TrailerFragment.v0(trailerFragment);
    }

    public static /* synthetic */ Handler c0() {
        return TrailerFragment.u0();
    }

    public static /* synthetic */ g d0(TrailerFragment trailerFragment) {
        return TrailerFragment.w0(trailerFragment);
    }

    public static /* synthetic */ void e0(TrailerFragment trailerFragment, View view) {
        TrailerFragment.s0(trailerFragment, view);
    }

    public static /* synthetic */ IAudioApi f0() {
        return TrailerFragment.mAudioApi_delegate$lambda$0();
    }

    public static /* synthetic */ void g0(TrailerFragment trailerFragment) {
        TrailerFragment.H0(trailerFragment);
    }

    private final IAudioApi getMAudioApi() {
        return (IAudioApi)this.h.getValue();
    }

    public static final /* synthetic */ long h0(TrailerFragment trailerFragment) {
        return trailerFragment.b;
    }

    public static final /* synthetic */ g i0(TrailerFragment trailerFragment) {
        return trailerFragment.p0();
    }

    public static final /* synthetic */ int j0(TrailerFragment trailerFragment) {
        return trailerFragment.d;
    }

    public static final /* synthetic */ void k0(TrailerFragment trailerFragment) {
        trailerFragment.x0();
    }

    public static final /* synthetic */ void l0(TrailerFragment trailerFragment) {
        trailerFragment.z0();
    }

    public static final /* synthetic */ void m0(TrailerFragment trailerFragment, boolean bl) {
        trailerFragment.c = bl;
    }

    private static final IAudioApi mAudioApi_delegate$lambda$0() {
        Object[] objectArray = new Object[]{};
        return (IAudioApi)TheRouter.d(IAudioApi.class, objectArray);
    }

    private final void n0() {
        SubjectType subjectType;
        int n8;
        Object object;
        int n9 = this.e;
        if (n9 != 0 && ((object = this.f) == null || (n9 = ((Trailer)object).getSubjectType()) != (n8 = (subjectType = SubjectType.MUSIC).getValue()))) {
            object = (u)this.getMViewBinding();
            if (object != null && (object = ((u)object).e) != null) {
                jg.c.g((View)object);
            }
            if ((object = (u)this.getMViewBinding()) != null && (object = ((u)object).d) != null) {
                jg.c.g((View)object);
            }
        }
    }

    private final Handler o0() {
        return (Handler)this.i.getValue();
    }

    private final g p0() {
        return (g)this.j.getValue();
    }

    private final void r0() {
        Object object = (u)this.getMViewBinding();
        if (object != null && (object = ((u)object).l) != null) {
            TrailerFragment$b trailerFragment$b = new TrailerFragment$b(this);
            ((SecondariesSeekBar)object).setOnSeekBarChangeListener(trailerFragment$b);
        }
    }

    private static final void s0(TrailerFragment trailerFragment, View view) {
        trailerFragment.z0();
    }

    private final void t0() {
        Handler handler = this.o0();
        Runnable runnable2 = this.o;
        handler.postDelayed(runnable2, 1000L);
    }

    private static final Handler u0() {
        Looper looper = Looper.myLooper();
        Intrinsics.e(looper);
        Handler handler = new Handler(looper);
        return handler;
    }

    private static final void v0(TrailerFragment trailerFragment) {
        Object object;
        int n8 = trailerFragment.n;
        int n9 = 2;
        if (n8 >= n9) {
            n8 = 0;
            object = null;
            trailerFragment.n = 0;
        } else {
            trailerFragment.n = ++n8;
        }
        object = (u)trailerFragment.getMViewBinding();
        if (object != null && (object = ((u)object).i) != null) {
            Object object2 = Utils.a();
            int n10 = R$string.play_loading;
            object2 = ((Context)object2).getString(n10);
            Object object3 = trailerFragment.m;
            int n11 = trailerFragment.n;
            object3 = object3[n11];
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append((String)object3);
            object2 = stringBuilder.toString();
            ((TextView)object).setText((CharSequence)object2);
        }
        trailerFragment.t0();
    }

    private static final g w0(TrailerFragment trailerFragment) {
        g g9 = l0.a.s();
        int n8 = 126975;
        long l8 = 0L;
        Object object = new bo.d(null, false, 0, 0, 0, 0, 0, 0, l8, 0, 0, false, false, false, false, false, null, n8, null);
        g9.setPlayerConfig((bo.d)object);
        object = (u)trailerFragment.getMViewBinding();
        object = object != null ? ((u)object).h : null;
        g9.setTextureView((TextureView)object);
        g9.setLooping(false);
        object = trailerFragment;
        g9.setPlayerListener(trailerFragment);
        return g9;
    }

    private final void x0() {
        this.d = 20;
        this.p0().pause();
    }

    private final void y0() {
        this.d = 10;
        this.I0();
    }

    private final void z0() {
        int n8 = this.d;
        int n9 = -1;
        if (n8 != n9) {
            long l8 = 0L;
            int n10 = 10;
            if (n8 != 0) {
                if (n8 != n10) {
                    int n11 = 20;
                    if (n8 != n11 && n8 != (n11 = 22)) {
                        n11 = 30;
                        if (n8 == n11) {
                            Object object = this.p0();
                            object.seekTo(l8);
                            this.y0();
                            n8 = this.d;
                            if (n8 == n10 && (object = (u)this.getMViewBinding()) != null && (object = ((u)object).b) != null) {
                                jg.c.k((View)object);
                            }
                        }
                    } else {
                        this.y0();
                    }
                } else {
                    this.x0();
                }
            } else {
                this.p0().prepare();
                Object object = this.p0();
                object.seekTo(l8);
                this.y0();
                n8 = this.d;
                if (n8 == n10 && (object = (u)this.getMViewBinding()) != null && (object = ((u)object).b) != null) {
                    jg.c.k((View)object);
                }
            }
        } else {
            this.A0();
        }
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, d d9) {
        com.transsion.player.orplayer.f$a.a(this, bl, n8, n9, d9);
    }

    public void initPlayer() {
        com.transsion.player.orplayer.f$a.b(this);
    }

    public void initView(View object, Bundle object2) {
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (u)this.getMViewBinding();
        if (object != null) {
            object2 = new d3(this);
            ((u)object).f.setOnClickListener((View.OnClickListener)object2);
            AppCompatImageView appCompatImageView = ((u)object).k;
            appCompatImageView.setOnClickListener((View.OnClickListener)object2);
            object = ((u)object).j;
            object2 = new TrailerFragment$c(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        this.r0();
        nh.m.a.l(this);
    }

    public void lazyLoadData() {
        Object object;
        Object object2 = this.getArguments();
        int n8 = 0;
        Object object3 = null;
        if (object2 != null) {
            object = "trailer";
            object2 = ((Bundle)object2).getSerializable((String)object);
        } else {
            object2 = null;
        }
        object2 = (Trailer)object2;
        if (object2 != null) {
            int n9;
            this.B0((Trailer)object2);
            object3 = NetworkType.NETWORK_WIFI;
            object = nh.m.a.d();
            if (object3 == object && (n8 = ((Trailer)object2).getSubjectType()) < (n9 = ((SubjectType)((Object)(object = SubjectType.AUDIO))).getValue())) {
                this.z0();
            }
            object3 = object2;
        }
        this.f = object3;
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e e9) {
        com.transsion.player.orplayer.f$a.c(this, e9);
    }

    public void onBufferedPosition(long l8, ao.e linkedHashMap) {
        com.transsion.player.orplayer.f$a.d(this, l8, (ao.e)((Object)linkedHashMap));
        long l9 = this.k;
        long l10 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
        if (l10 < 0) {
            this.k = l8;
            linkedHashMap = new LinkedHashMap<Integer, Integer>();
            Integer n8 = 0;
            int n9 = 100;
            long l11 = n9;
            l8 *= l11;
            l11 = this.b;
            int n10 = (int)(l8 /= l11);
            Object object = n10;
            linkedHashMap.put(n8, (Integer)object);
            object = (u)this.getMViewBinding();
            if (object != null && (object = ((u)object).l) != null) {
                ((SecondariesSeekBar)object).setSecondariesProgress(linkedHashMap);
            }
        }
    }

    public void onCompletion(ao.e object) {
        com.transsion.player.orplayer.f$a.e(this, (ao.e)object);
        object = (u)this.getMViewBinding();
        if (object != null) {
            int n8;
            long l8;
            this.l = l8 = 0L;
            this.d = n8 = 30;
            Object object2 = ((u)object).f;
            Intrinsics.g(object2, "ivPlay");
            jg.c.k((View)object2);
            object2 = ((u)object).k;
            int n9 = R$drawable.post_icon_play;
            ((AppCompatImageView)object2).setImageResource(n9);
            object2 = ((u)object).c;
            Intrinsics.g(object2, "groupProgress");
            jg.c.g((View)object2);
            object2 = ((u)object).e;
            Intrinsics.g(object2, "ivMovieCover");
            jg.c.k((View)object2);
            object = ((u)object).d;
            object2 = "ivMovieBlurCover";
            Intrinsics.g(object, (String)object2);
            jg.c.k((View)object);
            a$a a$a = lg.a.a;
            String string2 = this.g;
            int n10 = 4;
            String string3 = "onCompletion";
            a$a.f(a$a, string2, string3, false, n10, null);
        }
    }

    public void onConnected() {
        n$a.a(this);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void onConnected(Network object, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(object, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        a$a a$a = lg.a.a;
        Object object2 = this.g;
        int n8 = 4;
        String string2 = "onConnected~~";
        a$a.f(a$a, (String)object2, string2, false, n8, null);
        object = this.q;
        if (object == null) return;
        int n9 = ((View)object).getVisibility();
        if (n9 != 0) return;
        n9 = this.d;
        int n10 = 20;
        if (n9 == n10) return;
        n10 = 21;
        if (n9 == n10) return;
        object = this.q;
        n10 = 1;
        a$a = null;
        if (object != null) {
            object = ((View)object).getTag();
            object2 = n10;
            n9 = Intrinsics.c(object, object2) ? 1 : 0;
        } else {
            n9 = 0;
            object = null;
        }
        if (n9 == 0) {
            int n11;
            object = this.p;
            if (object == null || (object = ((PlayError)object).getErrorCode()) == null || (n9 = ((Integer)object).intValue()) != (n11 = 537067524)) {
                n10 = 0;
                networkCapabilities = null;
            }
            if (n10 == 0) {
                this.I0();
                return;
            }
        }
        this.A0();
    }

    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.o0();
        Runnable runnable2 = this.o;
        handler.removeCallbacks(runnable2);
        nh.m.a.m(this);
    }

    public void onDisconnected() {
        Object object = lg.a.a;
        String string2 = this.g;
        int n8 = 4;
        String string3 = "onDisconnected~~";
        a$a.f((a$a)object, string2, string3, false, n8, null);
        int n9 = this.d;
        int n10 = 10;
        if (n9 == n10 && (n9 = (int)((object = this.p0()).isPlaying() ? 1 : 0)) == 0) {
            long l8 = 500L;
            this.G0(l8);
        }
    }

    public void onFocusChange(boolean bl) {
        com.transsion.player.orplayer.f$a.g(this, bl);
    }

    public void onIsPlayingChanged(boolean bl) {
        com.transsion.player.orplayer.f$a.h(this, bl);
    }

    public void onLoadingBegin(ao.e object) {
        com.transsion.player.orplayer.f$a.i(this, (ao.e)object);
        Object object2 = lg.a.a;
        String string2 = this.g;
        int n8 = 4;
        String string3 = "onLoadingBegin";
        a$a.f((a$a)object2, string2, string3, false, n8, null);
        object = nh.m.a;
        boolean bl = ((m)object).e();
        if (bl) {
            object = (u)this.getMViewBinding();
            if (object != null && (object = ((u)object).b) != null) {
                jg.c.k((View)object);
            }
            object = this.o0();
            object2 = this.o;
            ((Handler)object).post((Runnable)object2);
            object = this.q;
            if (object != null) {
                jg.c.g((View)object);
            }
        } else {
            long l8 = 1000L;
            this.G0(l8);
        }
    }

    public void onLoadingEnd(ao.e object) {
        com.transsion.player.orplayer.f$a.k(this, (ao.e)object);
        object = (u)this.getMViewBinding();
        if (object != null && (object = ((u)object).b) != null) {
            jg.c.g((View)object);
        }
        Object object2 = lg.a.a;
        String string2 = this.g;
        int n8 = 4;
        String string3 = "onLoadingEnd";
        a$a.f((a$a)object2, string2, string3, false, n8, null);
        object = this.q;
        if (object != null) {
            jg.c.g((View)object);
        }
        object = this.o0();
        object2 = this.o;
        ((Handler)object).removeCallbacks((Runnable)object2);
        object = this.o0();
        object2 = this.r;
        ((Handler)object).removeCallbacks((Runnable)object2);
    }

    public void onLoadingProgress(int n8, float f9, ao.e e9) {
        com.transsion.player.orplayer.f$a.m(this, n8, f9, e9);
    }

    public void onLoopingStart() {
        com.transsion.player.orplayer.f$a.o(this);
    }

    public void onMediaItemTransition(String string2) {
        com.transsion.player.orplayer.f$a.p(this, string2);
    }

    public void onPause() {
        int n8;
        int n9;
        super.onPause();
        Object object = this.getActivity();
        if (object != null && (n9 = ((Activity)object).isFinishing()) == (n8 = 1)) {
            object = this.p0();
            object.release();
        } else {
            n9 = this.d;
            n8 = 10;
            if (n9 == n8) {
                this.d = n9 = 21;
                object = this.p0();
                object.pause();
            }
        }
        object = this.getMAudioApi();
        if (object != null) {
            object.start();
        }
    }

    public void onPlayError(PlayError object, ao.e object2) {
        int n8;
        int n9;
        Intrinsics.h(object, "errorInfo");
        com.transsion.player.orplayer.f$a.q(this, (PlayError)object, (ao.e)object2);
        Object object3 = ((PlayError)object).getErrorCode();
        boolean bl = true;
        if (object3 != null && (n9 = ((Integer)object3).intValue()) == (n8 = 537067524)) {
            object3 = nh.m.a;
            n9 = ((m)object3).e() ? 1 : 0;
            if (n9 != 0) {
                this.F0(bl ? 1 : 0);
            } else {
                long l8 = 500L;
                this.G0(l8);
            }
        }
        this.p = object;
        object3 = lg.a.a;
        String string2 = this.g;
        Integer n10 = ((PlayError)object).getErrorCode();
        object = ((PlayError)object).getErrorMessage();
        object2 = object2 != null ? ((ao.e)object2).k() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> IPlayerListener --> onPlayError()  errorCode:");
        stringBuilder.append(n10);
        stringBuilder.append(" errorMessage:");
        stringBuilder.append((String)object);
        stringBuilder.append(" url:");
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> \u9884\u544a\u7247\u64ad\u653e\u5931\u8d25\u4e86");
        object = stringBuilder.toString();
        ((a$a)object3).i("i_media", (String)object, bl);
    }

    public void onPlayerRelease(ao.e e9) {
        com.transsion.player.orplayer.f$a.t(this, e9);
    }

    public void onPlayerReset() {
        com.transsion.player.orplayer.f$a.v(this);
    }

    public void onPrepare(ao.e e9) {
        com.transsion.player.orplayer.f$a.w(this, e9);
    }

    public void onProgress(long l8, ao.e object) {
        com.transsion.player.orplayer.f$a.y(this, l8, (ao.e)object);
        int n8 = this.c;
        if (n8 == 0) {
            this.l = l8;
            long l9 = this.b;
            long l10 = 0L;
            long l11 = l9 - l10;
            n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
            if (n8 <= 0) {
                object = this.p0();
                this.b = l9 = object.getDuration();
            }
            object = com.transsion.postdetail.util.n.d(l8);
            l9 = this.b;
            Object object2 = com.transsion.postdetail.util.n.d(l9);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append("/");
            stringBuilder.append((String)object2);
            object = stringBuilder.toString();
            object2 = (u)this.getMViewBinding();
            if (object2 != null && (object2 = ((u)object2).m) != null) {
                ((TextView)object2).setText((CharSequence)object);
            }
            if ((object = (u)this.getMViewBinding()) != null && (object = ((u)object).l) != null) {
                int n9 = 100;
                l9 = n9;
                l8 *= l9;
                l9 = this.b;
                ((SecondariesSeekBar)object).setProgress(l8 /= l9);
            }
        }
    }

    public void onRenderFirstFrame() {
        com.transsion.player.orplayer.f$a.A(this);
        this.e = true;
        a$a a$a = lg.a.a;
        String string2 = this.g;
        a$a.f(a$a, string2, "onRenderFirstFrame", false, 4, null);
        this.n0();
    }

    public void onResume() {
        int n8;
        super.onResume();
        Object object = this.a;
        if (object != null) {
            object = ((PreVideoAddress)object).getUrl();
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null) {
            int n9;
            object = this.p0();
            n8 = object.requestForce();
            if (n8 != 0) {
                this.p0().prepare();
                object = this.p0();
                long l8 = this.l;
                object.seekTo(l8);
            }
            if ((n8 = this.d) == (n9 = 21)) {
                this.d = n8 = 10;
                this.p0().play();
                object = this.getMAudioApi();
                if (object != null) {
                    object.pause();
                }
            }
        }
    }

    public void onSetDataSource() {
        com.transsion.player.orplayer.f$a.B(this);
    }

    public void onStart() {
        super.onStart();
        a$a a$a = lg.a.a;
        String string2 = this.g;
        a$a.f(a$a, string2, "onStart~~", false, 4, null);
    }

    public void onTracksAudioBitrateChange(int n8) {
        com.transsion.player.orplayer.f$a.C(this, n8);
    }

    public void onTracksChange(c c9) {
        com.transsion.player.orplayer.f$a.D(this, c9);
    }

    public void onTracksVideoBitrateChange(int n8) {
        com.transsion.player.orplayer.f$a.E(this, n8);
    }

    public void onVideoPause(ao.e object) {
        int n8;
        com.transsion.player.orplayer.f$a.F(this, (ao.e)object);
        object = (u)this.getMViewBinding();
        if (object != null && (object = ((u)object).k) != null) {
            n8 = R$drawable.post_icon_play;
            ((AppCompatImageView)object).setImageResource(n8);
        }
        if ((object = (u)this.getMViewBinding()) != null && (object = ((u)object).k) != null) {
            n8 = 0;
            ((View)object).setKeepScreenOn(false);
        }
        a$a a$a = lg.a.a;
        String string2 = this.g;
        a$a.f(a$a, string2, "onVideoPause", false, 4, null);
    }

    public void onVideoSizeChanged(int n8, int n9) {
        com.transsion.player.orplayer.f$a.H(this, n8, n9);
    }

    public void onVideoStart(ao.e object) {
        com.transsion.player.orplayer.f$a.I(this, (ao.e)object);
        object = (u)this.getMViewBinding();
        if (object != null) {
            View view = ((u)object).b;
            Intrinsics.g(view, "groupLoading");
            jg.c.g(view);
            view = ((u)object).k;
            int n8 = R$drawable.post_icon_pause;
            ((AppCompatImageView)view).setImageResource(n8);
            object = ((u)object).k;
            boolean bl = true;
            ((View)object).setKeepScreenOn(bl);
            this.n0();
            a$a a$a = lg.a.a;
            String string2 = this.g;
            int n9 = 4;
            String string3 = "onVideoStart";
            a$a.f(a$a, string2, string3, false, n9, null);
        }
    }

    public u q0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = u.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void setOnSeekCompleteListener() {
        com.transsion.player.orplayer.f$a.K(this);
    }
}

