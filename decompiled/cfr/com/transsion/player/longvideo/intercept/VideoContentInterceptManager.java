/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.app.Application;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.VideoContentInterceptManager$intercept$1$1;
import com.transsion.player.longvideo.intercept.VideoContentInterceptView;
import com.transsion.player.longvideo.intercept.d;
import com.transsion.player.longvideo.intercept.e;
import com.transsion.player.longvideo.intercept.h0;
import com.transsion.player.longvideo.intercept.i0;
import com.transsion.player.longvideo.intercept.j0;
import com.transsion.player.longvideo.intercept.k0;
import com.transsion.player.longvideo.intercept.l0;
import com.transsion.player.ui.longvideo.a;
import com.transsnet.downloader.util.b0;
import go.b;
import ho.j;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import lg.a$a;
import ti.n;

public final class VideoContentInterceptManager {
    private final Lazy a;

    public VideoContentInterceptManager() {
        Object object = new i0();
        this.a = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ PlaybackRecordDao a() {
        return VideoContentInterceptManager.o();
    }

    public static /* synthetic */ void b(j j8, d d9, a a9) {
        VideoContentInterceptManager.l(j8, d9, a9);
    }

    public static /* synthetic */ void c(VideoContentInterceptManager videoContentInterceptManager, int n8, PlaybackRecordTable playbackRecordTable, j j8, d d9, a a9) {
        VideoContentInterceptManager.k(videoContentInterceptManager, n8, playbackRecordTable, j8, d9, a9);
    }

    public static /* synthetic */ void d(j j8, d d9, a a9) {
        VideoContentInterceptManager.m(j8, d9, a9);
    }

    public static final /* synthetic */ String e(VideoContentInterceptManager videoContentInterceptManager) {
        return videoContentInterceptManager.h();
    }

    public static final /* synthetic */ PlaybackRecordDao f(VideoContentInterceptManager videoContentInterceptManager) {
        return videoContentInterceptManager.i();
    }

    public static final /* synthetic */ void g(VideoContentInterceptManager videoContentInterceptManager, go.a a9, PlaybackRecordTable playbackRecordTable, j j8, a a10, PlaybackInterceptionManager playbackInterceptionManager, d d9) {
        videoContentInterceptManager.j(a9, playbackRecordTable, j8, a10, playbackInterceptionManager, d9);
    }

    private final String h() {
        String string2 = VideoContentInterceptManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final PlaybackRecordDao i() {
        return (PlaybackRecordDao)this.a.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private final void j(go.a a9, PlaybackRecordTable playbackRecordTable, j j8, a a10, PlaybackInterceptionManager playbackInterceptionManager, d d9) {
        boolean bl;
        Object object;
        int n8;
        Object object2;
        Object object3;
        Object object4 = a9;
        Object object5 = j8;
        a a11 = a10;
        d d10 = d9;
        Object object6 = h0.a;
        int n11 = 0;
        Object object7 = null;
        if (a9 != null) {
            object3 = a9.m();
        } else {
            boolean n10 = false;
            object3 = null;
        }
        boolean bl2 = ((h0)object6).f((Subject)object3);
        if (object4 != null) {
            object2 = a9.m();
        } else {
            n8 = 0;
            object2 = null;
        }
        n8 = ((h0)object6).a((Subject)object2);
        object6 = lg.a.a;
        Object object8 = this.h();
        if (object4 != null && (object = a9.m()) != null) {
            object = object.getVipInfo();
        } else {
            bl = false;
            object = null;
        }
        CharSequence charSequence = new StringBuilder();
        charSequence.append((String)object8);
        charSequence.append(" --> intercept() --> \u8d44\u6e90\u5185\u5bb9\u62e6\u622a --> isVipResource = ");
        charSequence.append(bl2);
        charSequence.append(" --> vipInfo = ");
        charSequence.append(object);
        charSequence = charSequence.toString();
        int n9 = 4;
        object = "premium_p";
        object8 = object6;
        a$a.f((a$a)object6, (String)object, (String)charSequence, false, n9, null);
        int n10 = 0;
        int n12 = 8;
        long l8 = 200L;
        if (bl2) {
            if (playbackRecordTable != null) {
                n10 = playbackRecordTable.getEp();
            }
            object3 = this.h();
            if (object4 != null && (object8 = a9.m()) != null) {
                object7 = ((Subject)object8).getVipInfo();
            }
            object8 = new StringBuilder();
            ((StringBuilder)object8).append((String)object3);
            ((StringBuilder)object8).append(" --> intercept() --> \u8d44\u6e90\u5185\u5bb9\u62e6\u622a --> vipInfo = ");
            ((StringBuilder)object8).append(object7);
            ((StringBuilder)object8).append(" --> ep = ");
            ((StringBuilder)object8).append(n10);
            object7 = " --> freeEpisodeCount = ";
            ((StringBuilder)object8).append((String)object7);
            ((StringBuilder)object8).append(n8);
            charSequence = ((StringBuilder)object8).toString();
            n11 = 4;
            boolean bl3 = false;
            object3 = null;
            object = "premium_p";
            object8 = object6;
            n9 = n11;
            a$a.f((a$a)object6, (String)object, (String)charSequence, false, n11, null);
            if (n10 <= n8 && n10 > 0) {
                object8 = ((j)object5).n;
                object6 = object;
                object7 = this;
                int n13 = n8;
                object2 = playbackRecordTable;
                object4 = j8;
                d10 = d9;
                object5 = a10;
                object = new j0(this, n8, playbackRecordTable, j8, d9, a10);
                long l9 = 200L;
                ((View)object8).postDelayed((Runnable)object, l9);
            } else {
                ((j)object5).n.onShowPremium(playbackInterceptionManager, (go.a)object4);
                ((j)object5).o.setVisibility(n12);
                object6 = n.a;
                object4 = ((n)object6).b();
                int n14 = 8;
                a11 = null;
                boolean bl4 = true;
                object2 = "vip_intercept_auto";
                d10 = null;
                object7 = playbackInterceptionManager;
                PlaybackInterceptionManager.X(playbackInterceptionManager, bl4, (String)object2, (String)object4, false, n14, null);
            }
        } else {
            boolean bl5;
            long l10 = l8;
            object8 = e.a;
            boolean bl6 = ((e)object8).c();
            if (bl6) {
                void var30_36;
                int n15;
                object8 = this.h();
                object = new StringBuilder();
                object.append((String)object8);
                object.append(" --> intercept() --> \u4f7f\u7528\u6bcf\u65e5\u514d\u8d39\u6b21\u6570");
                charSequence = object.toString();
                n9 = 4;
                object = "premium_p";
                object8 = object6;
                a$a.f((a$a)object6, (String)object, (String)charSequence, false, n9, null);
                if (d10 != null) {
                    object6 = d9.c();
                } else {
                    n15 = 0;
                    object6 = null;
                }
                object8 = b0.a;
                if (object6 != null) {
                    object6 = ((b)object6).d();
                } else {
                    n15 = 0;
                    object6 = null;
                }
                n15 = ((b0)object8).a((String)object6);
                object = new Object[]{};
                object8 = (IPremiumApi)TheRouter.d(IPremiumApi.class, object);
                if (object8 != null) {
                    int n16 = object8.t();
                } else {
                    int n17 = 720;
                }
                if (n15 >= var30_36) {
                    object6 = ((j)object5).n;
                    if (object4 != null && (object3 = a9.m()) != null) {
                        object7 = ((Subject)object3).getGenre();
                    }
                    object3 = object7;
                    object7 = playbackRecordTable;
                    object2 = playbackInterceptionManager;
                    object4 = a9;
                    d10 = d9;
                    ((VideoContentInterceptView)object6).onShowResolutionRatio(playbackRecordTable, (String)object3, playbackInterceptionManager, a9, d9);
                    object6 = ((j)object5).o;
                    ((View)object6).setVisibility(n12);
                } else {
                    object6 = ((j)object5).n;
                    object7 = new k0((j)object5, d10, a11);
                    ((View)object6).postDelayed((Runnable)object7, l10);
                }
            } else if (playbackRecordTable != null && (bl5 = playbackRecordTable.getRewardUnlock()) == (bl = true)) {
                object7 = this.h();
                object4 = new StringBuilder();
                ((StringBuilder)object4).append((String)object7);
                ((StringBuilder)object4).append(" --> intercept() --> \u5df2\u89e3\u9501");
                charSequence = ((StringBuilder)object4).toString();
                n9 = 4;
                object = "premium_p";
                object8 = object6;
                a$a.f((a$a)object6, (String)object, (String)charSequence, false, n9, null);
                object6 = ((j)object5).n;
                object7 = new l0((j)object5, d10, a11);
                ((View)object6).postDelayed((Runnable)object7, l8);
            } else {
                object6 = ((j)object5).n;
                if (object4 != null && (object3 = a9.m()) != null) {
                    object7 = ((Subject)object3).getGenre();
                }
                object3 = object7;
                object7 = playbackRecordTable;
                object2 = playbackInterceptionManager;
                object4 = a9;
                d10 = d9;
                ((VideoContentInterceptView)object6).onShowResolutionRatio(playbackRecordTable, (String)object3, playbackInterceptionManager, a9, d9);
                object6 = ((j)object5).o;
                ((View)object6).setVisibility(n12);
            }
        }
    }

    private static final void k(VideoContentInterceptManager object, int n8, PlaybackRecordTable object2, j j8, d d9, a a9) {
        a$a a$a = lg.a.a;
        object = ((VideoContentInterceptManager)object).h();
        if (object2 != null) {
            int n9 = ((PlaybackRecordTable)object2).getEp();
            object2 = n9;
        } else {
            boolean bl = false;
            object2 = null;
        }
        CharSequence charSequence = new StringBuilder();
        charSequence.append((String)object);
        charSequence.append(" --> intercept() --> freeEpisodeCount = ");
        charSequence.append(n8);
        charSequence.append(" --> ep = ");
        charSequence.append(object2);
        charSequence.append(" --> \u5f53\u524d\u53ef\u4ee5\u514d\u8d39\u64ad\u653e");
        String string2 = charSequence.toString();
        int n10 = 4;
        charSequence = "premium_p";
        a$a.f(a$a, (String)charSequence, string2, false, n10, null);
        object = j8.n;
        n8 = 8;
        ((View)object).setVisibility(n8);
        if (d9 != null) {
            d9.d();
        }
        if (a9 != null) {
            a9.play();
        }
    }

    private static final void l(j object, d d9, a a9) {
        object = ((j)object).n;
        int n8 = 8;
        ((View)object).setVisibility(n8);
        if (d9 != null) {
            d9.d();
        }
        if (a9 != null) {
            a9.play();
        }
        if (d9 != null) {
            d9.e();
        }
        e.a.a();
    }

    private static final void m(j object, d d9, a a9) {
        object = ((j)object).n;
        int n8 = 8;
        ((View)object).setVisibility(n8);
        if (d9 != null) {
            d9.d();
        }
        if (a9 != null) {
            a9.play();
        }
    }

    private static final PlaybackRecordDao o() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).v1();
    }

    public final void n(go.a a9, j j8, a a10, PlaybackInterceptionManager playbackInterceptionManager, d d9) {
        Intrinsics.h(j8, "viewBinding");
        Object object = "interceptionManager";
        Intrinsics.h(playbackInterceptionManager, (String)object);
        if (a9 != null) {
            object = j8.getRoot().getContext();
            boolean bl = object instanceof AppCompatActivity;
            object = bl ? (AppCompatActivity)object : null;
            if (object != null && (object = v.a((u)object)) != null) {
                VideoContentInterceptManager$intercept$1$1 videoContentInterceptManager$intercept$1$1 = new VideoContentInterceptManager$intercept$1$1(this, a9, a9, j8, a10, playbackInterceptionManager, d9, null);
                int n8 = 3;
                i.d((n0)object, null, null, videoContentInterceptManager$intercept$1$1, n8, null);
            }
        }
    }
}

