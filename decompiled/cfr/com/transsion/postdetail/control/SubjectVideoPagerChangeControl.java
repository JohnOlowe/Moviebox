/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.control;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.r;
import androidx.lifecycle.u;
import ao.e;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.transsion.baselib.report.l$a;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PreVideoAddress;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.player.orplayer.ORPlayerPreloadManager;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.control.SubjectVideoPagerChangeControl$a;
import com.transsion.postdetail.control.SubjectVideoPagerChangeControl$b;
import com.transsion.postdetail.control.SubjectVideoPagerChangeControl$onStateChanged$1;
import com.transsion.postdetail.helper.ImmVideoHelper;
import com.transsion.postdetail.helper.ImmVideoHelper$a;
import com.transsion.postdetail.ui.adapter.l;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import com.transsnet.downloader.manager.DownloadEsHelper;
import cs.a;
import ej.f$a;
import in.d;
import java.io.Serializable;
import java.util.List;
import jn.b;
import jn.b$a;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import nh.m;

public class SubjectVideoPagerChangeControl
extends a
implements r,
l$a {
    public static final SubjectVideoPagerChangeControl$a n;
    private final Fragment a;
    private final l b;
    private final g c;
    private final ORPlayerView d;
    private PagerLayoutManager e;
    private final int f;
    private final long g;
    private int h;
    private boolean i;
    private boolean j;
    private View k;
    private final String l;
    private boolean m;

    static {
        SubjectVideoPagerChangeControl$a subjectVideoPagerChangeControl$a;
        n = subjectVideoPagerChangeControl$a = new SubjectVideoPagerChangeControl$a(null);
    }

    public SubjectVideoPagerChangeControl(Fragment object, l l8, g g9, ORPlayerView oRPlayerView, PagerLayoutManager pagerLayoutManager) {
        Intrinsics.h(object, "fragment");
        this.a = object;
        this.b = l8;
        this.c = g9;
        this.d = oRPlayerView;
        this.e = pagerLayoutManager;
        this.f = 3;
        this.g = 3000L;
        this.i = true;
        ((Fragment)object).getLifecycle().a(this);
        this.m();
        this.l = object = hj.i.a.i();
    }

    private final void h() {
        boolean bl;
        Object object = this.b;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            object = ((r6.f)object).i();
        } else {
            bl = false;
            object = null;
        }
        Object object2 = LoadMoreStatus.Fail;
        if (object == object2 && (bl = ((m)(object = nh.m.a)).e())) {
            object2 = lg.a.a;
            int n8 = 4;
            String string2 = "ShortTvImmVideoPlayer";
            String string3 = "current is fail, try load more";
            a$a.f((a$a)object2, string2, string3, false, n8, null);
            object = this.b.h0();
            ((r6.f)object).w();
        }
    }

    private final Video l(Subject serializable) {
        Video video = null;
        if (serializable == null) {
            return null;
        }
        Serializable serializable2 = ((Subject)serializable).getTrailer();
        serializable2 = serializable2 != null ? serializable2.getVideoAddress() : null;
        if (serializable2 != null) {
            if ((serializable = ((Subject)serializable).getTrailer()) != null && (serializable = ((Trailer)serializable).getVideoAddress()) != null) {
                video = in.d.a((PreVideoAddress)serializable);
            }
        } else if ((serializable = ((Subject)serializable).getShortTVFirstEp()) != null && (serializable = ((ShortTVItem)serializable).getVideo()) != null) {
            video = ((Media)serializable).getVideoAddress();
        }
        return video;
    }

    private final void m() {
        com.transsion.baselib.report.l.a.g(this);
    }

    public void d(View view) {
        PagerLayoutManager pagerLayoutManager = this.e;
        if (pagerLayoutManager != null) {
            int n8 = pagerLayoutManager.findFirstVisibleItemPosition();
            a$a a$a = lg.a.a;
            int n9 = this.h;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("onInitComplete, position = ");
            charSequence.append(n8);
            charSequence.append(", ----- currentPosition = ");
            charSequence.append(n9);
            charSequence = charSequence.toString();
            int n10 = 4;
            String string2 = "ShortTvImmVideoPlayer";
            a$a.v(a$a, string2, (String)charSequence, false, n10, null);
            int n11 = this.h;
            if (n11 == n8) {
                return;
            }
            n11 = -1;
            if (n8 != n11) {
                this.h = n8;
            }
            n8 = this.h;
            this.q(n8, view);
        }
    }

    public void e(boolean n8, int n9, View object) {
        a$a a$a = lg.a.a;
        n8 = this.h;
        object = new StringBuilder();
        ((StringBuilder)object).append("onPageRelease, position = ");
        ((StringBuilder)object).append(n9);
        ((StringBuilder)object).append(", ----- currentPosition = ");
        ((StringBuilder)object).append(n8);
        String string2 = ((StringBuilder)object).toString();
        int n10 = 4;
        String string3 = "ShortTvImmVideoPlayer";
        a$a.v(a$a, string3, string2, false, n10, null);
        n8 = this.h;
        if (n9 == n8) {
            this.w();
            ViewParent viewParent = this.d;
            if (viewParent != null) {
                viewParent = ((View)((Object)viewParent)).getParent();
            } else {
                n8 = 0;
                viewParent = null;
            }
            n9 = viewParent instanceof FrameLayout;
            if (n9 != 0) {
                viewParent = (FrameLayout)viewParent;
                ORPlayerView oRPlayerView = this.d;
                ((ViewGroup)viewParent).removeView(oRPlayerView);
            }
        }
    }

    public void f(int n8, boolean n9, View view) {
        this.h();
        Object object = lg.a.a;
        n9 = this.h;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("onPageSelected, position = ");
        charSequence.append(n8);
        charSequence.append(", ----- currentPosition = ");
        charSequence.append(n9);
        String string2 = charSequence.toString();
        int n10 = 4;
        charSequence = "ShortTvImmVideoPlayer";
        a$a.f((a$a)object, (String)charSequence, string2, false, n10, null);
        n9 = this.h;
        if (n9 == n8 && (n9 = (int)(this.j ? 1 : 0)) == 0) {
            return;
        }
        n9 = 0;
        this.j = false;
        this.h = n8;
        Object object2 = ImmVideoHelper.h;
        object = ((ImmVideoHelper$a)object2).a();
        boolean bl = ((ImmVideoHelper)object).n();
        if (bl) {
            object2 = ((ImmVideoHelper$a)object2).a();
            ((ImmVideoHelper)object2).t();
        }
        this.q(n8, view);
    }

    public void g(List collection) {
        Intrinsics.h(collection, "data");
        l l8 = this.b;
        if (l8 != null) {
            collection = collection;
            l8.q(collection);
        }
    }

    public final int i() {
        return this.h;
    }

    protected final Fragment j() {
        return this.a;
    }

    protected final g k() {
        return this.c;
    }

    public void n(int n8) {
        int n9;
        Subject subject;
        Object object = this.b;
        if (object != null && (subject = (Subject)((BaseQuickAdapter)object).f0(n8 += (n9 = this.f))) != null) {
            object = this.l(subject);
            if (object == null) {
                return;
            }
            this.t(subject, (Video)object);
        }
    }

    public final void o() {
        int n8 = this.i;
        if (n8 == 0) {
            return;
        }
        this.i = false;
        n8 = this.h;
        this.s(n8);
    }

    public void onBackgroundStatusChange(boolean bl) {
        if (!bl) {
            return;
        }
        bl = this.m;
        if (bl) {
            return;
        }
        View view = this.k;
        boolean bl2 = view instanceof ShortTvImmVideoItemView;
        if (bl2) {
            view = (ShortTvImmVideoItemView)view;
        } else {
            bl = false;
            view = null;
        }
        if (view != null) {
            ((ShortTvImmVideoItemView)view).app2Background();
        }
    }

    public void onStateChanged(u object, Lifecycle$Event object2) {
        Object object3 = "source";
        Intrinsics.h(object, (String)object3);
        Intrinsics.h(object2, "event");
        object = SubjectVideoPagerChangeControl$b.a;
        int n8 = object2.ordinal();
        Object object4 = object[n8];
        n8 = 1;
        if (object4 != n8) {
            n8 = 2;
            if (object4 != n8) {
                n8 = 3;
                if (object4 == n8) {
                    com.transsion.baselib.report.l.a.u(this);
                    object4 = false;
                    object = null;
                    this.k = null;
                    this.a.getLifecycle().d(this);
                    object2 = y0.b();
                    object3 = o0.a((CoroutineContext)object2);
                    SubjectVideoPagerChangeControl$onStateChanged$1 subjectVideoPagerChangeControl$onStateChanged$1 = new SubjectVideoPagerChangeControl$onStateChanged$1(null);
                    int n9 = 3;
                    kotlinx.coroutines.i.d((n0)object3, null, null, subjectVideoPagerChangeControl$onStateChanged$1, n9, null);
                }
            } else {
                object = ORPlayerPreloadManager.i.a();
                ((ORPlayerPreloadManager)object).k();
            }
        } else {
            object = ORPlayerPreloadManager.i.a();
            ((ORPlayerPreloadManager)object).h();
        }
    }

    public final void p(boolean bl) {
        this.m = bl;
        if (bl) {
            View view = this.k;
            boolean bl2 = view instanceof ShortTvImmVideoItemView;
            if (bl2) {
                view = (ShortTvImmVideoItemView)view;
            } else {
                bl = false;
                view = null;
            }
            if (view != null) {
                ((ShortTvImmVideoItemView)view).app2Background();
            }
        }
    }

    protected void q(int n8, View object) {
        this.k = object;
        Object object2 = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("on page select position = ");
        charSequence.append(n8);
        Object object3 = charSequence.toString();
        int n9 = 4;
        charSequence = "ImmVideoPlayer";
        boolean bl = false;
        Object object4 = null;
        a$a.f((a$a)object2, (String)charSequence, (String)object3, false, n9, null);
        this.u();
        if (n8 >= 0) {
            int n10;
            object2 = this.b;
            int n11 = 0;
            charSequence = null;
            if (object2 != null) {
                n10 = ((BaseQuickAdapter)object2).getItemCount();
            } else {
                n10 = 0;
                object2 = null;
            }
            if (n10 > n8) {
                n10 = object instanceof ShortTvImmVideoItemView;
                if (n10 == 0) {
                    return;
                }
                object2 = object;
                object2 = (ShortTvImmVideoItemView)object;
                object3 = n8;
                ((ShortTvImmVideoItemView)object2).setPosition((Integer)object3);
                object3 = this.c;
                if (object3 != null && (object4 = this.d) != null) {
                    ((ShortTvImmVideoItemView)object2).setPlayer((g)object3, (ORPlayerView)object4);
                }
                if ((object3 = this.e) != null) {
                    ((ShortTvImmVideoItemView)object2).setPagerLayoutManager((PagerLayoutManager)object3);
                }
                if ((object3 = this.c) != null) {
                    object = (f)object;
                    object3.setPlayerListener((f)object);
                }
                object = this.b;
                object3 = null;
                object = object != null ? (Subject)((BaseQuickAdapter)object).getItem(n8) : null;
                object4 = this.d;
                if (object4 != null) {
                    object3 = ((View)object4).getParent();
                }
                if (bl = object3 instanceof FrameLayout) {
                    object3 = (FrameLayout)object3;
                    object4 = this.d;
                    ((ViewGroup)object3).removeView((View)object4);
                }
                object3 = this.d;
                object4 = this.l((Subject)object);
                Object object5 = this.b;
                if (object5 != null && (object5 = ((BaseQuickAdapter)object5).getRecyclerView()) != null) {
                    n11 = ((View)object5).getHeight();
                }
                ((ShortTvImmVideoItemView)object2).addVideoView((View)object3, (Video)object4, n11);
                charSequence = this.l;
                ((ShortTvImmVideoItemView)object2).videoStartPrepare((String)charSequence);
                this.x((ShortTvImmVideoItemView)object2, (Subject)object);
                this.s(n8);
            }
        }
    }

    public final void r() {
        this.j = true;
    }

    public void s(int n8) {
        int n9 = this.f;
        if (n9 <= 0) {
            return;
        }
        l l8 = this.b;
        if (l8 == null) {
            return;
        }
        int n10 = 1;
        int n11 = 0;
        if (n10 <= n9) {
            Object object;
            int n12;
            int n13;
            int n14 = n10;
            while ((n13 = n8 + n14) >= 0 && (n12 = ((BaseQuickAdapter)(object = this.b)).getItemCount()) > n13) {
                boolean bl;
                object = (Subject)this.b.f0(n13);
                if (object != null && !(bl = ((Subject)object).getBuiltIn())) {
                    Video video = this.l((Subject)object);
                    if (video == null) {
                        n12 = this.f + n8 - n10;
                        if (n13 == n12) {
                            n11 = n10;
                        }
                    } else {
                        a$a a$a = lg.a.a;
                        Object object2 = video.getDuration();
                        String string2 = video.getUrl();
                        StringBuilder stringBuilder = new StringBuilder();
                        String string3 = "try preload position = ";
                        stringBuilder.append(string3);
                        stringBuilder.append(n13);
                        stringBuilder.append(", duration = ");
                        stringBuilder.append(object2);
                        String string4 = ", url = ";
                        stringBuilder.append(string4);
                        stringBuilder.append(string2);
                        string2 = stringBuilder.toString();
                        int n15 = 4;
                        object2 = "ShortTvImmVideoPlayer";
                        stringBuilder = null;
                        a$a.v(a$a, (String)object2, string2, false, n15, null);
                        this.t((Subject)object, video);
                    }
                }
                if (n14 == n9) break;
                ++n14;
            }
        }
        if (n11 != 0) {
            this.n(n8);
        }
    }

    public void t(Subject object, Video object2) {
        Intrinsics.h(object, "item");
        Object object3 = "video";
        Intrinsics.h(object2, (String)object3);
        object2 = ((Video)object2).getUrl();
        if (object2 != null) {
            object3 = ORPlayerPreloadManager.i.a();
            long l8 = this.g;
            ((ORPlayerPreloadManager)object3).j((String)object2, l8);
        }
        if ((object = ((Subject)object).getShortTVFirstEp()) != null && (object = ((ShortTVItem)object).getVideo()) != null && (object = ((Media)object).getCover()) != null && (object = ((Cover)object).getUrl()) != null) {
            object2 = ej.f.a;
            b$a b$a = jn.b.e;
            int n8 = b$a.a();
            object3 = object2;
            Object object4 = object;
            object4 = f$a.e((f$a)object2, (String)object, n8, false, true, 4, null);
            int n9 = b$a.a();
            int n10 = 8;
            f$a.j((f$a)object2, (String)object4, (String)object, n9, null, n10, null);
        }
    }

    protected void u() {
        g g9 = this.c;
        if (g9 != null) {
            g9.reset();
        }
    }

    protected final void v(View view) {
        this.k = view;
    }

    protected void w() {
        g g9 = this.c;
        if (g9 != null) {
            g9.stop();
        }
        if ((g9 = this.c) != null) {
            g9.reset();
        }
    }

    /*
     * Unable to fully structure code
     */
    protected void x(ShortTvImmVideoItemView var1_1, Subject var2_2) {
        block21: {
            var3_3 = this;
            var4_4 = var1_1;
            var5_5 = var2_2;
            Intrinsics.h(var1_1, "view");
            var6_6 = this.l(var2_2);
            var7_7 = lg.a.a;
            var8_8 = null;
            if (var6_6 != null) {
                var9_9 = var6_6.getUrl();
            } else {
                var10_10 = 0;
                var9_9 = null;
            }
            var11_11 = var6_6 != null ? var6_6.getWidth() : null;
            if (var6_6 != null) {
                var12_12 = var6_6.getHeight();
            } else {
                var13_13 = 0;
                var12_12 = null;
            }
            if (var6_6 != null) {
                var14_14 = var6_6.getDuration();
            } else {
                var15_15 = 0;
                var14_14 = null;
            }
            if (var5_5 != null) {
                var16_16 = var2_2.getBuiltIn();
                var17_17 = (boolean)var16_16;
            } else {
                var16_16 = 0;
                var17_17 = null;
            }
            var18_18 = new StringBuilder();
            var19_19 = "play url=";
            var18_18.append((String)var19_19);
            var18_18.append((String)var9_9);
            var18_18.append("  width:");
            var18_18.append(var11_11);
            var18_18.append(",height:");
            var18_18.append(var12_12);
            var18_18.append(", duration: ");
            var18_18.append(var14_14);
            var18_18.append(", builtIn = ");
            var18_18.append(var17_17);
            var12_12 = var18_18.toString();
            var16_16 = 4;
            var20_20 = 0;
            var18_18 = null;
            var15_15 = 0;
            var14_14 = null;
            var9_9 = var7_7;
            a$a.f(var7_7, "ImmVideoPlayer", (String)var12_12, false, var16_16, null);
            var9_9 = var3_3.c;
            var11_11 = null;
            var13_13 = 1;
            if (var9_9 == null) break block21;
            if (var5_5 == null) ** GOTO lbl-1000
            var14_14 = var2_2.getSubjectType();
            var17_17 = SubjectType.SHORT_TV;
            var16_16 = var17_17.getValue();
            if (var14_14 != null && (var15_15 = var14_14.intValue()) == var16_16) {
                var15_15 = var13_13;
            } else lbl-1000:
            // 2 sources

            {
                var15_15 = 0;
                var14_14 = null;
            }
            var9_9.setLooping((boolean)(var15_15 ^= var13_13));
        }
        if (var5_5 != null && (var10_10 = var2_2.getBuiltIn()) == var13_13) {
            if (var6_6 != null && (var19_19 = var6_6.getUrl()) != null) {
                var9_9 = "main/";
                var13_13 = 2;
                var10_10 = StringsKt.W((String)var19_19, (String)var9_9, false, var13_13, null);
                if (var10_10) {
                    var9_9 = DownloadEsHelper.m.a().g().getAbsolutePath();
                    var5_5 = var2_2.getTitle();
                    if (var5_5 == null) {
                        var5_5 = "";
                    }
                    var11_11 = new StringBuilder();
                    var11_11.append((String)var5_5);
                    var11_11.append(".mp4");
                    var5_5 = var11_11.toString();
                    var11_11 = new StringBuilder();
                    var11_11.append((String)var9_9);
                    var9_9 = "/";
                    var11_11.append((String)var9_9);
                    var11_11.append((String)var5_5);
                    var5_5 = var11_11.toString();
                    var6_6.setUrl((String)var5_5);
                    var21_21 = var5_5;
                } else {
                    var21_21 = var19_19;
                }
                var5_5 = new StringBuilder();
                var6_6 = "play url= ";
                var5_5.append((String)var6_6);
                var5_5.append((String)var21_21);
                var12_12 = var5_5.toString();
                var16_16 = 4;
                var20_20 = 0;
                var18_18 = null;
                var11_11 = "ImmVideoPlayer";
                var15_15 = 0;
                var14_14 = null;
                var9_9 = var7_7;
                a$a.f(var7_7, (String)var11_11, (String)var12_12, false, var16_16, null);
                var5_5 = var3_3.c;
                if (var5_5 != null) {
                    var22_22 = 28;
                    var6_6 = new e((String)var21_21, (String)var21_21, 0, null, null, var22_22, null);
                    var5_5.setDataSource((e)var6_6);
                }
                if ((var5_5 = var3_3.c) != null) {
                    var5_5.prepare();
                }
                var4_4.setVideoUrl((String)var19_19);
            }
        } else if (var6_6 != null && (var5_5 = var6_6.getUrl()) != null) {
            var8_8 = var3_3.c;
            if (var8_8 != null) {
                var20_20 = 28;
                var7_7 = null;
                var13_13 = 0;
                var12_12 = null;
                var15_15 = 0;
                var14_14 = null;
                var16_16 = 0;
                var17_17 = null;
                var6_6 = var19_19;
                var9_9 = var5_5;
                var11_11 = var5_5;
                var19_19 = new e((String)var5_5, (String)var5_5, 0, null, null, var20_20, null);
                var8_8.setDataSource((e)var19_19);
            }
            if ((var6_6 = var3_3.c) != null) {
                var6_6.prepare();
            }
            var4_4.setVideoUrl((String)var5_5);
            var4_4 = ORPlayerPreloadManager.i.a();
            var4_4.g((String)var5_5);
        }
    }
}

