/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.music;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Group;
import cn.j;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.therouter.TheRouter;
import com.tn.lib.util.networkinfo.NetworkType;
import com.tn.lib.view.SecondariesSeekBar;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.core.utils.e;
import com.transsion.moviedetail.music.MusicTrailerV2Fragment$a;
import com.transsion.moviedetail.music.MusicTrailerV2Fragment$b;
import com.transsion.moviedetail.music.MusicTrailerV2Fragment$c;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PreVideoAddress;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.mediasession.i;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.postdetail.R$drawable;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.util.n;
import com.transsion.push.api.IPushProvider;
import ej.f$a;
import en.a;
import en.b;
import java.util.LinkedHashMap;
import ko.l0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;
import mo.c;
import mo.d;
import nh.m;

public final class MusicTrailerV2Fragment
extends PageStatusFragment
implements f {
    public static final MusicTrailerV2Fragment$a p;
    private Trailer a;
    private long b;
    private boolean c;
    private int d;
    private long e;
    private long f;
    private PlayError g;
    private View h;
    private g i;
    private final Lazy j;
    private final Runnable k;
    private String[] l;
    private int m;
    private final Runnable n;
    private final androidx.activity.result.b o;

    static {
        MusicTrailerV2Fragment$a musicTrailerV2Fragment$a;
        p = musicTrailerV2Fragment$a = new MusicTrailerV2Fragment$a(null);
    }

    public MusicTrailerV2Fragment() {
        Object object = new b();
        object = LazyKt.b((Function0)object);
        this.j = object;
        object = new en.c(this);
        this.k = object;
        object = new String[]{".", "..", "..."};
        this.l = object;
        super(this);
        this.n = object;
        super();
        en.e e9 = new en.e();
        object = this.registerForActivityResult((f.a)object, e9);
        Intrinsics.g(object, "registerForActivityResult(...)");
        this.o = object;
    }

    private final int A0() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 31;
        n8 = n8 >= n9 ? 0x4000000 : 0x8000000;
        return n8;
    }

    private static final void C0(MusicTrailerV2Fragment musicTrailerV2Fragment, View view) {
        musicTrailerV2Fragment.K0();
    }

    private final void D0() {
        Object object = (j)this.getMViewBinding();
        if (object != null && (object = ((j)object).k) != null) {
            MusicTrailerV2Fragment$c musicTrailerV2Fragment$c = new MusicTrailerV2Fragment$c(this);
            ((SecondariesSeekBar)object).setOnSeekBarChangeListener(musicTrailerV2Fragment$c);
        }
    }

    private final void E0() {
        Handler handler = this.x0();
        Runnable runnable2 = this.n;
        handler.postDelayed(runnable2, 1000L);
    }

    private static final Handler F0() {
        Looper looper = Looper.myLooper();
        Intrinsics.e(looper);
        Handler handler = new Handler(looper);
        return handler;
    }

    private static final void G0(MusicTrailerV2Fragment musicTrailerV2Fragment) {
        Object object;
        int n8 = musicTrailerV2Fragment.m;
        int n9 = 2;
        if (n8 >= n9) {
            n8 = 0;
            object = null;
            musicTrailerV2Fragment.m = 0;
        } else {
            musicTrailerV2Fragment.m = ++n8;
        }
        object = (j)musicTrailerV2Fragment.getMViewBinding();
        if (object != null && (object = ((j)object).h) != null) {
            Object object2 = Utils.a();
            int n10 = R$string.play_loading;
            object2 = ((Context)object2).getString(n10);
            Object object3 = musicTrailerV2Fragment.l;
            int n11 = musicTrailerV2Fragment.m;
            object3 = object3[n11];
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append((String)object3);
            object2 = stringBuilder.toString();
            ((TextView)object).setText((CharSequence)object2);
        }
        musicTrailerV2Fragment.E0();
    }

    private final void H0() {
        int n8;
        this.d = n8 = 20;
        g g9 = this.i;
        if (g9 != null) {
            g9.pause();
        }
    }

    private final void I0(boolean bl) {
        this.d = 10;
        this.S0(bl);
    }

    static /* synthetic */ void J0(MusicTrailerV2Fragment musicTrailerV2Fragment, boolean bl, int n8, Object object) {
        int n9;
        int n10 = 1;
        if ((var2_3 &= n10) != 0) {
            n9 = n10;
        }
        musicTrailerV2Fragment.I0(n9 != 0);
    }

    private final void K0() {
        block7: {
            block3: {
                g g9;
                String string2;
                block4: {
                    block5: {
                        int n8;
                        block6: {
                            n8 = this.d;
                            int n9 = -1;
                            if (n8 == n9) break block3;
                            n9 = 0;
                            string2 = null;
                            if (n8 == 0) break block4;
                            int n10 = 10;
                            if (n8 == n10) break block5;
                            n10 = 20;
                            if (n8 == n10 || n8 == (n10 = 22)) break block6;
                            n10 = 30;
                            if (n8 == n10) break block4;
                            break block7;
                        }
                        n8 = 1;
                        MusicTrailerV2Fragment.J0(this, false, n8, null);
                        break block7;
                    }
                    this.H0();
                    break block7;
                }
                if ((g9 = this.i) != null) {
                    String string3;
                    Object object = this.a;
                    if (object != null && (object = ((Trailer)object).getVideoAddress()) != null && (string3 = ((PreVideoAddress)object).getUrl()) != null) {
                        Object object2 = this.a;
                        if (object2 != null) {
                            string2 = ((Trailer)object2).getSubjectId();
                        }
                        MediaItem mediaItem = this.y0();
                        int n11 = 12;
                        object2 = object;
                        object = new ao.e(string2, string3, 0, null, mediaItem, n11, null);
                        g9.setDataSource((ao.e)object);
                    }
                    g9.prepare();
                }
                this.I0(false);
                break block7;
            }
            this.L0();
        }
    }

    private final void L0() {
        long l8;
        Object object = lg.a.a;
        String string2 = "MusicTrailerV2Fragment --> reloadVideo() --> video error\uff0creload~~";
        int n8 = 2;
        a$a.g((a$a)object, string2, false, n8, null);
        this.e = l8 = 0L;
        object = this.i;
        if (object != null) {
            object.stop();
            object.reset();
            object.prepare();
        }
        if ((object = this.i) != null) {
            long l9 = this.f;
            object.seekTo(l9);
        }
        MusicTrailerV2Fragment.T0(this, false, 1, null);
    }

    private static final void M0(Boolean object) {
        Intrinsics.h(object, "granted");
        boolean bl = (Boolean)object;
        int n8 = 2;
        if (bl) {
            object = lg.a.a;
            String string2 = "User allow the permission.";
            a$a.g((a$a)object, string2, false, n8, null);
        } else {
            object = lg.a.a;
            String string3 = "User deny the permission.";
            a$a.g((a$a)object, string3, false, n8, null);
        }
    }

    private final void N0(int n8) {
        Object object;
        int n9;
        Object object2 = this.h;
        if (object2 == null) {
            object2 = (j)this.getMViewBinding();
            if (object2 != null && (object2 = ((j)object2).m) != null) {
                object2 = ((ViewStub)object2).inflate();
            } else {
                n9 = 0;
                object2 = null;
            }
            this.h = object2;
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
        object2 = this.i;
        if (object2 != null) {
            object2.pause();
        }
        if ((object2 = (j)this.getMViewBinding()) != null && (object2 = ((j)object2).d) != null) {
            jg.c.k((View)object2);
        }
        if ((object2 = (j)this.getMViewBinding()) != null && (object2 = ((j)object2).e) != null) {
            jg.c.g((View)object2);
        }
        if ((object2 = (j)this.getMViewBinding()) != null && (object2 = ((j)object2).b) != null) {
            jg.c.g((View)object2);
        }
        if ((object2 = this.h) != null) {
            jg.c.k((View)object2);
        }
        if ((object2 = this.h) != null) {
            object = n8;
            ((View)object2).setTag(object);
        }
        if ((object = (j)this.getMViewBinding()) != null && (object = ((j)object).j) != null) {
            n9 = R$drawable.post_icon_play;
            ((AppCompatImageView)object).setImageResource(n9);
        }
        if ((object = (j)this.getMViewBinding()) != null && (object = ((j)object).j) != null) {
            n9 = 0;
            object2 = null;
            ((View)object).setKeepScreenOn(false);
        }
    }

    private final void O0(long l8) {
        Handler handler = this.x0();
        Runnable runnable2 = this.k;
        handler.removeCallbacks(runnable2);
        handler = this.x0();
        runnable2 = this.k;
        handler.postDelayed(runnable2, l8);
    }

    private static final void P0(MusicTrailerV2Fragment musicTrailerV2Fragment) {
        musicTrailerV2Fragment.N0(0);
    }

    private final void Q0() {
        Object object;
        int n8 = this.isAdded();
        if (n8 != 0 && (object = this.getActivity()) != null) {
            Object object2;
            Object object3;
            long l8;
            long l9;
            object = (j)this.getMViewBinding();
            if (object != null && (object = ((j)object).k) != null) {
                l9 = 100;
                ((SecondariesSeekBar)object).setMax(l9);
            }
            object = this.a;
            l9 = 0L;
            if (object != null && (object = ((Trailer)object).getVideoAddress()) != null && (object = ((PreVideoAddress)object).getDuration()) != null) {
                n8 = ((Number)object).intValue() * 1000;
                l8 = n8;
            } else {
                l8 = l9;
            }
            this.b = l8;
            n8 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
            if (n8 > 0) {
                object = com.transsion.postdetail.util.n.d(l8);
                object3 = new StringBuilder();
                object2 = "00:00/";
                ((StringBuilder)object3).append((String)object2);
                ((StringBuilder)object3).append((String)object);
                object = ((StringBuilder)object3).toString();
                object3 = (j)this.getMViewBinding();
                if (object3 != null && (object3 = ((j)object3).l) != null) {
                    ((TextView)object3).setText((CharSequence)object);
                }
            }
            object = this.a;
            object3 = "";
            Object object4 = object != null && (object = ((Trailer)object).getCover()) != null && (object = ((Cover)object).getThumbnail()) != null ? object : object3;
            object2 = com.transsion.base.image.blurhash.e.a;
            a a9 = new a(this);
            int n9 = 6;
            int n10 = 0;
            Object object5 = null;
            int n11 = 0;
            com.transsion.base.image.blurhash.e.d((com.transsion.base.image.blurhash.e)object2, (String)object4, 0, 0, a9, n9, null);
            object = (j)this.getMViewBinding();
            if (object != null && (object = ((j)object).e) != null) {
                ((View)object).setVisibility(0);
                object2 = Glide.with(this.requireContext());
                object4 = ej.f.a;
                object5 = this.a;
                if (object5 == null || (object5 = ((Trailer)object5).getCover()) == null || (object5 = ((Cover)object5).getUrl()) == null) {
                    object5 = object3;
                }
                n11 = com.transsion.core.utils.e.f();
                n10 = 12;
                a9 = null;
                n9 = 0;
                object3 = f$a.e((f$a)object4, (String)object5, n11, false, false, n10, null);
                object3 = ((RequestManager)object2).load((String)object3);
                ((RequestBuilder)object3).into((ImageView)object);
            }
        }
    }

    private static final Unit R0(MusicTrailerV2Fragment object, BitmapDrawable bitmapDrawable) {
        String string2 = "it";
        Intrinsics.h(bitmapDrawable, string2);
        object = (j)((PageStatusFragment)object).getMViewBinding();
        if (object != null && (object = ((j)object).d) != null) {
            ((AppCompatImageView)object).setImageDrawable(bitmapDrawable);
        }
        return Unit.a;
    }

    private final void S0(boolean bl) {
        Object object;
        this.d = 10;
        int n8 = 0;
        Runnable runnable2 = null;
        this.g = null;
        if (bl && (object = this.i) != null) {
            object.play();
        }
        if ((object = (j)this.getMViewBinding()) != null && (object = ((j)object).b) != null) {
            jg.c.k((View)object);
        }
        if ((object = this.h) != null) {
            jg.c.g((View)object);
        }
        if ((object = (j)this.getMViewBinding()) != null && (object = ((j)object).f) != null) {
            jg.c.g((View)object);
        }
        if ((object = (j)this.getMViewBinding()) != null && (object = ((j)object).c) != null) {
            jg.c.k((View)object);
        }
        if ((object = (j)this.getMViewBinding()) != null && (object = ((j)object).j) != null) {
            n8 = R$drawable.post_icon_pause;
            ((AppCompatImageView)object).setImageResource(n8);
        }
        object = this.x0();
        runnable2 = this.k;
        ((Handler)object).removeCallbacks(runnable2);
        this.Q0();
    }

    static /* synthetic */ void T0(MusicTrailerV2Fragment musicTrailerV2Fragment, boolean bl, int n8, Object object) {
        int n9;
        int n10 = 1;
        if ((var2_3 &= n10) != 0) {
            n9 = n10;
        }
        musicTrailerV2Fragment.S0(n9 != 0);
    }

    public static /* synthetic */ Unit j0(MusicTrailerV2Fragment musicTrailerV2Fragment, BitmapDrawable bitmapDrawable) {
        return MusicTrailerV2Fragment.R0(musicTrailerV2Fragment, bitmapDrawable);
    }

    public static /* synthetic */ void k0(MusicTrailerV2Fragment musicTrailerV2Fragment) {
        MusicTrailerV2Fragment.P0(musicTrailerV2Fragment);
    }

    public static /* synthetic */ void l0(MusicTrailerV2Fragment musicTrailerV2Fragment) {
        MusicTrailerV2Fragment.G0(musicTrailerV2Fragment);
    }

    public static /* synthetic */ Handler m0() {
        return MusicTrailerV2Fragment.F0();
    }

    public static /* synthetic */ void n0(MusicTrailerV2Fragment musicTrailerV2Fragment, View view) {
        MusicTrailerV2Fragment.C0(musicTrailerV2Fragment, view);
    }

    public static /* synthetic */ void o0(Boolean bl) {
        MusicTrailerV2Fragment.M0(bl);
    }

    public static final /* synthetic */ long p0(MusicTrailerV2Fragment musicTrailerV2Fragment) {
        return musicTrailerV2Fragment.b;
    }

    public static final /* synthetic */ g q0(MusicTrailerV2Fragment musicTrailerV2Fragment) {
        return musicTrailerV2Fragment.i;
    }

    public static final /* synthetic */ int r0(MusicTrailerV2Fragment musicTrailerV2Fragment) {
        return musicTrailerV2Fragment.d;
    }

    public static final /* synthetic */ void s0(MusicTrailerV2Fragment musicTrailerV2Fragment) {
        musicTrailerV2Fragment.H0();
    }

    public static final /* synthetic */ void t0(MusicTrailerV2Fragment musicTrailerV2Fragment) {
        musicTrailerV2Fragment.K0();
    }

    public static final /* synthetic */ void u0(MusicTrailerV2Fragment musicTrailerV2Fragment, boolean bl) {
        musicTrailerV2Fragment.c = bl;
    }

    private final Intent w0(String object) {
        int n8 = 0;
        Object object2 = new Object[]{};
        object2 = (IPushProvider)TheRouter.d(IPushProvider.class, (Object[])object2);
        StringBuilder stringBuilder = new StringBuilder("oneroom://com.community.oneroom?type=");
        stringBuilder.append("/movie/detail");
        Object object3 = "&";
        stringBuilder.append((String)object3);
        stringBuilder.append("id");
        String string2 = "=";
        stringBuilder.append(string2);
        Object object4 = this.a;
        Object object5 = null;
        object4 = object4 != null ? ((Trailer)object4).getSubjectId() : null;
        stringBuilder.append((String)object4);
        stringBuilder.append((String)object3);
        stringBuilder.append("subject_type");
        stringBuilder.append(string2);
        object3 = this.a;
        if (object3 != null) {
            int n9 = ((Trailer)object3).getSubjectType();
            object3 = n9;
        } else {
            boolean bl = false;
            object3 = null;
        }
        stringBuilder.append(object3);
        object3 = "extra_page_from";
        stringBuilder.append((String)object3);
        stringBuilder.append(string2);
        stringBuilder.append((String)object);
        if (object2 != null) {
            object = Utils.a();
            object3 = "getApp(...)";
            Intrinsics.g(object, (String)object3);
            object = object2.a((Context)object);
            if (object != null) {
                n8 = 0x24000000;
                ((Intent)object).addFlags(n8);
                object2 = Uri.parse(stringBuilder.toString());
                ((Intent)object).setData((Uri)object2);
                object5 = object;
            }
        }
        return object5;
    }

    private final Handler x0() {
        return (Handler)this.j.getValue();
    }

    private final MediaItem y0() {
        MusicTrailerV2Fragment musicTrailerV2Fragment = this;
        Object object = this.a;
        String string2 = null;
        Object object2 = object != null ? (object = ((Trailer)object).getMusicName()) : null;
        object = musicTrailerV2Fragment.a;
        Object object3 = object != null && (object = ((Trailer)object).getCover()) != null ? (object = ((Cover)object).getUrl()) : null;
        object = musicTrailerV2Fragment.a;
        if (object != null && (object = ((Trailer)object).getVideoAddress()) != null) {
            string2 = ((PreVideoAddress)object).getUrl();
        }
        PendingIntent pendingIntent = this.z0();
        Intent intent = musicTrailerV2Fragment.w0("media_music_float_notification");
        Boolean bl = Boolean.TRUE;
        object = new MediaItem((String)object2, "", (String)object3, null, null, null, pendingIntent, intent, null, string2, bl, null, null, null, 14648, null);
        return object;
    }

    private final PendingIntent z0() {
        Application application = Utils.a();
        Intent intent = this.w0("media_notification");
        int n8 = this.A0();
        return PendingIntent.getActivity(application, 0, intent, n8);
    }

    public j B0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = cn.j.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, d d9) {
        com.transsion.player.orplayer.f$a.a(this, bl, n8, n9, d9);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        this.D0();
        Object object = (j)this.getMViewBinding();
        if (object != null) {
            boolean bl;
            Object object2 = new en.f(this);
            ((j)object).f.setOnClickListener((View.OnClickListener)object2);
            AppCompatImageView appCompatImageView = ((j)object).j;
            appCompatImageView.setOnClickListener((View.OnClickListener)object2);
            object = ((j)object).i;
            object2 = new MusicTrailerV2Fragment$b(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
            object = NetworkType.NETWORK_WIFI;
            object2 = nh.m.a.d();
            if (object == object2 && (object = this.i) != null && !(bl = object.isPlaying())) {
                this.K0();
            }
        }
    }

    public void initPlayer() {
        com.transsion.player.orplayer.f$a.b(this);
    }

    public void initViewData() {
        this.v0();
        Object object = this.a;
        if (object != null && (object = ((Trailer)object).getSubjectId()) != null) {
            l0 l02 = l0.a;
            if ((object = l02.f((String)object)) != null) {
                boolean bl = object.isPlaying();
                if (bl) {
                    bl = false;
                    l02 = null;
                    this.S0(false);
                }
            } else {
                object = l02.s();
            }
            object.addPlayerListener(this);
            this.i = object;
        }
    }

    public void initViewModel() {
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public void loadDefaultData() {
        super.loadDefaultData();
        this.Q0();
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e e9) {
        com.transsion.player.orplayer.f$a.c(this, e9);
    }

    public void onBufferedPosition(long l8, ao.e linkedHashMap) {
        long l9;
        long l10;
        com.transsion.player.orplayer.f$a.d(this, l8, (ao.e)((Object)linkedHashMap));
        long l11 = this.e;
        long l12 = l11 == l8 ? 0 : (l11 < l8 ? -1 : 1);
        if (l12 < 0 && (l12 = (l10 = (l11 = this.b) - (l9 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1)) > 0) {
            this.e = l8;
            linkedHashMap = new LinkedHashMap<Integer, Integer>();
            Integer n8 = 0;
            int n9 = 100;
            long l13 = n9;
            l8 *= l13;
            l13 = this.b;
            int n10 = (int)(l8 /= l13);
            Object object = n10;
            linkedHashMap.put(n8, (Integer)object);
            object = (j)this.getMViewBinding();
            if (object != null && (object = ((j)object).k) != null) {
                ((SecondariesSeekBar)object).setSecondariesProgress(linkedHashMap);
            }
        }
    }

    public void onCompletion(ao.e object) {
        com.transsion.player.orplayer.f$a.e(this, (ao.e)object);
        object = lg.a.a;
        int n8 = 2;
        int n9 = 0;
        String string2 = null;
        String string3 = "MusicTrailerV2Fragment --> onCompletion()";
        a$a.g((a$a)object, string3, false, n8, null);
        object = (j)this.getMViewBinding();
        if (object != null) {
            long l8;
            this.f = l8 = 0L;
            this.d = n8 = 30;
            Object object2 = ((j)object).f;
            Intrinsics.g(object2, "ivPlay");
            jg.c.k((View)object2);
            object2 = ((j)object).j;
            n9 = R$drawable.post_icon_play;
            ((AppCompatImageView)object2).setImageResource(n9);
            object2 = ((j)object).c;
            Intrinsics.g(object2, "groupProgress");
            jg.c.g((View)object2);
            object2 = ((j)object).e;
            string2 = "ivMovieCover";
            Intrinsics.g(object2, string2);
            jg.c.k((View)object2);
            object = ((j)object).d;
            object2 = "ivMovieBlurCover";
            Intrinsics.g(object, (String)object2);
            jg.c.k((View)object);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        g g9 = this.i;
        if (g9 != null) {
            g9.removePlayerListener(this);
        }
    }

    public void onDisconnected() {
        Object object = lg.a.a;
        String string2 = "MusicTrailerV2Fragment --> onDisconnected()";
        a$a.g((a$a)object, string2, false, 2, null);
        int n8 = this.d;
        int n9 = 10;
        if (n8 == n9 && (object = this.i) != null && (n8 = (int)(object.isPlaying() ? 1 : 0)) == 0) {
            long l8 = 500L;
            this.O0(l8);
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
        object = lg.a.a;
        int n8 = 2;
        String string2 = "MusicTrailerV2Fragment --> onLoadingBegin()";
        a$a.g((a$a)object, string2, false, n8, null);
        object = nh.m.a;
        boolean bl = ((m)object).e();
        if (bl) {
            object = (j)this.getMViewBinding();
            if (object != null && (object = ((j)object).b) != null) {
                jg.c.k((View)object);
            }
            object = this.x0();
            Runnable runnable2 = this.n;
            ((Handler)object).post(runnable2);
            object = this.h;
            if (object != null) {
                jg.c.g((View)object);
            }
        } else {
            long l8 = 1000L;
            this.O0(l8);
        }
    }

    public void onLoadingEnd(ao.e object) {
        com.transsion.player.orplayer.f$a.k(this, (ao.e)object);
        object = lg.a.a;
        int n8 = 2;
        String string2 = "MusicTrailerV2Fragment --> onLoadingEnd()";
        a$a.g((a$a)object, string2, false, n8, null);
        object = (j)this.getMViewBinding();
        if (object != null && (object = ((j)object).b) != null) {
            jg.c.g((View)object);
        }
        if ((object = this.h) != null) {
            jg.c.g((View)object);
        }
        object = this.x0();
        Runnable runnable2 = this.n;
        ((Handler)object).removeCallbacks(runnable2);
        object = this.x0();
        runnable2 = this.k;
        ((Handler)object).removeCallbacks(runnable2);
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

    public void onPlayError(PlayError playError, ao.e object) {
        int n8;
        int n9;
        Intrinsics.h(playError, "errorInfo");
        com.transsion.player.orplayer.f$a.q(this, playError, (ao.e)object);
        object = lg.a.a;
        Object object2 = playError.getErrorCode();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MusicTrailerV2Fragment --> onPlayError() --> errorInfo.errorCode = ");
        stringBuilder.append(object2);
        object2 = stringBuilder.toString();
        int n10 = 2;
        a$a.g((a$a)object, (String)object2, false, n10, null);
        object = playError.getErrorCode();
        if (object != null && (n9 = ((Integer)object).intValue()) == (n8 = 537067524)) {
            object = nh.m.a;
            n9 = ((m)object).e() ? 1 : 0;
            if (n9 != 0) {
                n9 = 1;
                this.N0(n9);
            } else {
                long l8 = 500L;
                this.O0(l8);
            }
        }
        this.g = playError;
    }

    public void onPlayerRelease(ao.e e9) {
        com.transsion.player.orplayer.f$a.t(this, e9);
    }

    public void onPlayerReset() {
        com.transsion.player.orplayer.f$a.v(this);
    }

    public void onPrepare(ao.e object) {
        com.transsion.player.orplayer.f$a.w(this, (ao.e)object);
        object = this.i;
        if (object != null) {
            object.play();
        }
    }

    public void onProgress(long l8, ao.e object) {
        int n8;
        int n9;
        com.transsion.player.orplayer.f$a.y(this, l8, (ao.e)object);
        object = (j)this.getMViewBinding();
        if (object != null && (object = ((j)object).b) != null) {
            n9 = 8;
            ((Group)object).setVisibility(n9);
        }
        if ((n8 = this.c) == 0) {
            this.f = l8;
            long l9 = this.b;
            long l10 = 0L;
            long l11 = l9 - l10;
            n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
            if (n8 <= 0 && (object = this.i) != null) {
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
            object2 = (j)this.getMViewBinding();
            if (object2 != null && (object2 = ((j)object2).l) != null) {
                ((TextView)object2).setText((CharSequence)object);
            }
            if ((object = (j)this.getMViewBinding()) != null && (object = ((j)object).k) != null) {
                n9 = 100;
                l9 = n9;
                l8 *= l9;
                l9 = this.b;
                ((SecondariesSeekBar)object).setProgress(l8 /= l9);
            }
        }
    }

    public void onRenderFirstFrame() {
        com.transsion.player.orplayer.f$a.A(this);
        a$a.g(lg.a.a, "MusicTrailerV2Fragment --> onRenderFirstFrame()", false, 2, null);
    }

    public void onResume() {
        super.onResume();
    }

    public void onSetDataSource() {
        com.transsion.player.orplayer.f$a.B(this);
    }

    public void onStop() {
        super.onStop();
        Object object = com.blankj.utilcode.util.a.b();
        Object object2 = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("zxb_lob --> topActivity = ");
        charSequence.append(object);
        charSequence = charSequence.toString();
        int n8 = 2;
        a$a.g((a$a)object2, (String)charSequence, false, n8, null);
        if (object != null) {
            object = object.getClass().getSimpleName();
            Intrinsics.g(object, "getSimpleName(...)");
            object2 = "LocalVideoDetailActivity";
            boolean bl = StringsKt.c0((CharSequence)object, (CharSequence)object2, false, n8, null);
            if (bl) {
                this.d = 0;
                object = (j)this.getMViewBinding();
                if (object != null && (object = ((j)object).j) != null) {
                    int n9 = R$drawable.post_icon_play;
                    ((AppCompatImageView)object).setImageResource(n9);
                }
                if ((object = (j)this.getMViewBinding()) != null && (object = ((j)object).j) != null) {
                    ((View)object).setKeepScreenOn(false);
                }
            }
        }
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
        object = lg.a.a;
        int n9 = 2;
        String string2 = "MusicTrailerV2Fragment --> onVideoPause()";
        a$a.g((a$a)object, string2, false, n9, null);
        this.d = n8 = 20;
        object = (j)this.getMViewBinding();
        if (object != null && (object = ((j)object).j) != null) {
            n9 = R$drawable.post_icon_play;
            ((AppCompatImageView)object).setImageResource(n9);
        }
        if ((object = (j)this.getMViewBinding()) != null && (object = ((j)object).j) != null) {
            ((View)object).setKeepScreenOn(false);
        }
    }

    public void onVideoSizeChanged(int n8, int n9) {
        com.transsion.player.orplayer.f$a.H(this, n8, n9);
    }

    public void onVideoStart(ao.e object) {
        com.transsion.player.orplayer.f$a.I(this, (ao.e)object);
        object = lg.a.a;
        int bl = 2;
        int n8 = 0;
        String string2 = null;
        String string3 = "MusicTrailerV2Fragment --> onVideoStart()";
        a$a.g((a$a)object, string3, false, bl, null);
        object = (j)this.getMViewBinding();
        if (object != null) {
            View view = ((j)object).b;
            string2 = "groupLoading";
            Intrinsics.g(view, string2);
            jg.c.g(view);
            view = ((j)object).j;
            n8 = R$drawable.post_icon_pause;
            ((AppCompatImageView)view).setImageResource(n8);
            object = ((j)object).j;
            boolean bl2 = true;
            ((View)object).setKeepScreenOn(bl2);
            this.S0(false);
        }
    }

    public void receiveArguments() {
        Object object;
        Object object2 = this.getArguments();
        if (object2 != null) {
            object = "trailer";
            object2 = ((Bundle)object2).getSerializable((String)object);
        } else {
            object2 = null;
        }
        this.a = object2 = (Trailer)object2;
        object = com.transsion.player.mediasession.i.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MusicTrailerV2Fragment --> receiveArguments() --> trailer = ");
        stringBuilder.append(object2);
        object2 = stringBuilder.toString();
        ((i)object).a((String)object2);
    }

    public void retryLoadData() {
        int n8;
        int n9;
        Object object = lg.a.a;
        String string2 = "MusicTrailerV2Fragment --> retryLoadData()";
        int n10 = 2;
        a$a.g((a$a)object, string2, false, n10, null);
        this.Q0();
        object = this.h;
        if (object != null && (n9 = ((View)object).getVisibility()) == 0 && (n9 = this.d) != (n8 = 20) && n9 != (n8 = 21)) {
            n9 = 1;
            MusicTrailerV2Fragment.T0(this, false, n9, null);
        }
    }

    public void setOnSeekCompleteListener() {
        com.transsion.player.orplayer.f$a.K(this);
    }

    public final void v0() {
    }
}

