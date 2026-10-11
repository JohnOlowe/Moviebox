/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.control;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.transsion.baselib.report.l;
import com.transsion.baselib.report.l$a;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.FirstFrame;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.player.orplayer.ORPlayerPreloadManager;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.control.VideoPagerChangeControl$a;
import com.transsion.postdetail.control.VideoPagerChangeControl$b;
import com.transsion.postdetail.control.VideoPagerChangeControl$onStateChanged$1;
import com.transsion.postdetail.helper.ImmVideoHelper;
import com.transsion.postdetail.helper.ImmVideoHelper$a;
import com.transsion.postdetail.ui.adapter.e;
import com.transsion.postdetail.ui.view.ImmVideoItemView;
import com.transsion.postdetail.util.u;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import com.transsnet.downloader.manager.DownloadEsHelper;
import cs.a;
import ej.f$a;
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

public abstract class VideoPagerChangeControl
extends a
implements r,
l$a {
    public static final VideoPagerChangeControl$a o;
    private final Fragment a;
    private boolean b;
    private final e c;
    private final g d;
    private final ORPlayerView e;
    private PagerLayoutManager f;
    private String g;
    private final int h;
    private final long i;
    private int j;
    private boolean k;
    private boolean l;
    private View m;
    private boolean n;

    static {
        VideoPagerChangeControl$a videoPagerChangeControl$a;
        o = videoPagerChangeControl$a = new VideoPagerChangeControl$a(null);
    }

    public VideoPagerChangeControl(Fragment fragment, boolean bl, e e9, g g9, ORPlayerView oRPlayerView, PagerLayoutManager pagerLayoutManager, String string2) {
        Intrinsics.h(fragment, "fragment");
        this.a = fragment;
        this.b = bl;
        this.c = e9;
        this.d = g9;
        this.e = oRPlayerView;
        this.f = pagerLayoutManager;
        this.g = string2;
        this.h = 3;
        this.i = 3000L;
        this.k = true;
        fragment.getLifecycle().a(this);
        this.i();
    }

    private final void g() {
        boolean bl;
        Object object = this.c;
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
            String string2 = "ImmVideoPlayer";
            String string3 = "current is fail, try load more";
            a$a.f((a$a)object2, string2, string3, false, n8, null);
            object = this.c.h0();
            ((r6.f)object).w();
        }
    }

    private final void i() {
        com.transsion.baselib.report.l.a.g(this);
    }

    private final void j(int n8) {
        int n9;
        PostSubjectItem postSubjectItem;
        Object object = this.c;
        if (object != null && (postSubjectItem = (PostSubjectItem)((BaseQuickAdapter)object).f0(n8 += (n9 = this.h))) != null) {
            object = postSubjectItem.getMedia();
            object = object != null ? ((Media)object).getVideo() : null;
            if ((object = u.a((List)object)) == null) {
                return;
            }
            this.p(postSubjectItem, (Video)object);
        }
    }

    private final void m(int n8, View object) {
        this.m = object;
        Object object2 = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("on page select position = ");
        charSequence.append(n8);
        Object object3 = charSequence.toString();
        int n9 = 4;
        int n10 = 0;
        charSequence = "ImmVideoPlayer";
        boolean bl = false;
        ORPlayerView oRPlayerView = null;
        a$a.f((a$a)object2, (String)charSequence, (String)object3, false, n9, null);
        object2 = this.d;
        if (object2 != null) {
            object2.reset();
        }
        if (n8 >= 0) {
            int n11;
            object2 = this.c;
            charSequence = null;
            if (object2 != null) {
                n11 = ((BaseQuickAdapter)object2).getItemCount();
            } else {
                n11 = 0;
                object2 = null;
            }
            if (n11 > n8) {
                n11 = object instanceof ImmVideoItemView;
                if (n11 == 0) {
                    return;
                }
                object2 = object;
                object2 = (ImmVideoItemView)object;
                object3 = n8;
                ((ImmVideoItemView)object2).setPosition((Integer)object3);
                object3 = this.d;
                if (object3 != null && (oRPlayerView = this.e) != null) {
                    ((ImmVideoItemView)object2).setPlayer((g)object3, oRPlayerView);
                }
                if ((object3 = this.f) != null) {
                    ((ImmVideoItemView)object2).setPagerLayoutManager((PagerLayoutManager)object3);
                }
                if ((object3 = this.d) != null) {
                    object = (f)object;
                    object3.setPlayerListener((f)object);
                }
                object = this.c;
                boolean bl2 = false;
                object3 = null;
                object = object != null ? (PostSubjectItem)((BaseQuickAdapter)object).getItem(n8) : null;
                oRPlayerView = this.e;
                if (oRPlayerView != null) {
                    object3 = oRPlayerView.getParent();
                }
                if (bl = object3 instanceof FrameLayout) {
                    object3 = (FrameLayout)object3;
                    oRPlayerView = this.e;
                    ((ViewGroup)object3).removeView(oRPlayerView);
                }
                object3 = ((ImmVideoItemView)object2).getPlayerContainer();
                oRPlayerView = this.e;
                n10 = -1;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(n10, n10);
                ((ViewGroup)object3).addView((View)oRPlayerView, layoutParams);
                bl2 = this.b;
                if (bl2) {
                    this.b = false;
                    ((ImmVideoItemView)object2).showCommentDialog();
                }
                charSequence = this.g;
                ((ImmVideoItemView)object2).videoStartPrepare((String)charSequence);
                this.q((ImmVideoItemView)object2, (PostSubjectItem)object);
                this.o(n8);
            }
        }
    }

    private final void o(int n8) {
        int n9 = this.h;
        if (n9 <= 0) {
            return;
        }
        e e9 = this.c;
        if (e9 == null) {
            return;
        }
        int n10 = 1;
        int n11 = 0;
        if (n10 <= n9) {
            Object object;
            int n12;
            int n13;
            int n14 = n10;
            while ((n13 = n8 + n14) >= 0 && (n12 = ((BaseQuickAdapter)(object = this.c)).getItemCount()) > n13) {
                boolean bl;
                object = (PostSubjectItem)this.c.f0(n13);
                if (object != null && !(bl = ((PostSubjectItem)object).getBuiltIn())) {
                    Object object2 = ((PostSubjectItem)object).getMedia();
                    if (object2 != null) {
                        object2 = ((Media)object2).getVideo();
                    } else {
                        bl = false;
                        object2 = null;
                    }
                    object2 = u.a((List)object2);
                    if (object2 == null) {
                        n12 = this.h + n8 - n10;
                        if (n13 == n12) {
                            n11 = n10;
                        }
                    } else {
                        a$a a$a = lg.a.a;
                        Object object3 = ((Video)object2).getDuration();
                        String string2 = ((Video)object2).getUrl();
                        StringBuilder stringBuilder = new StringBuilder();
                        String string3 = "try preload position = ";
                        stringBuilder.append(string3);
                        stringBuilder.append(n13);
                        stringBuilder.append(", duration = ");
                        stringBuilder.append(object3);
                        String string4 = ", url = ";
                        stringBuilder.append(string4);
                        stringBuilder.append(string2);
                        string2 = stringBuilder.toString();
                        int n15 = 4;
                        object3 = "ImmVideoPlayer";
                        stringBuilder = null;
                        a$a.v(a$a, (String)object3, string2, false, n15, null);
                        this.p((PostSubjectItem)object, (Video)object2);
                    }
                }
                if (n14 == n9) break;
                ++n14;
            }
        }
        if (n11 != 0) {
            this.j(n8);
        }
    }

    private final void p(PostSubjectItem object, Video object2) {
        Object object3;
        if ((object2 = ((Video)object2).getUrl()) != null) {
            object3 = ORPlayerPreloadManager.i.a();
            long l8 = this.i;
            ((ORPlayerPreloadManager)object3).j((String)object2, l8);
        }
        if ((object = ((PostSubjectItem)object).getMedia()) != null && (object = ((Media)object).getFirstFrame()) != null && (object = ((FirstFrame)object).getUrl()) != null) {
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

    public void d(View view) {
        PagerLayoutManager pagerLayoutManager = this.f;
        if (pagerLayoutManager != null) {
            int n8 = pagerLayoutManager.findFirstVisibleItemPosition();
            a$a a$a = lg.a.a;
            int n9 = this.j;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("onInitComplete, position = ");
            charSequence.append(n8);
            charSequence.append(", ----- currentPosition = ");
            charSequence.append(n9);
            charSequence = charSequence.toString();
            int n10 = 4;
            String string2 = "ImmVideoPlayer";
            a$a.v(a$a, string2, (String)charSequence, false, n10, null);
            int n11 = this.j;
            if (n11 == n8) {
                return;
            }
            n11 = -1;
            if (n8 != n11) {
                this.j = n8;
            }
            n8 = this.j;
            this.m(n8, view);
        }
    }

    public void e(boolean n8, int n9, View object) {
        a$a a$a = lg.a.a;
        n8 = this.j;
        object = new StringBuilder();
        ((StringBuilder)object).append("onPageRelease, position = ");
        ((StringBuilder)object).append(n9);
        ((StringBuilder)object).append(", ----- currentPosition = ");
        ((StringBuilder)object).append(n8);
        String string2 = ((StringBuilder)object).toString();
        int n10 = 4;
        String string3 = "ImmVideoPlayer";
        a$a.v(a$a, string3, string2, false, n10, null);
        n8 = this.j;
        if (n9 == n8) {
            Object object2 = this.d;
            if (object2 != null) {
                object2.stop();
            }
            if ((object2 = this.d) != null) {
                object2.reset();
            }
            if ((object2 = this.e) != null) {
                object2 = ((View)object2).getParent();
            } else {
                n8 = 0;
                object2 = null;
            }
            n9 = object2 instanceof FrameLayout;
            if (n9 != 0) {
                object2 = (FrameLayout)object2;
                ORPlayerView oRPlayerView = this.e;
                ((ViewGroup)object2).removeView(oRPlayerView);
            }
        }
    }

    public void f(int n8, boolean n9, View view) {
        this.g();
        Object object = lg.a.a;
        n9 = this.j;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("onPageSelected, position = ");
        charSequence.append(n8);
        charSequence.append(", ----- currentPosition = ");
        charSequence.append(n9);
        String string2 = charSequence.toString();
        int n10 = 4;
        charSequence = "ImmVideoPlayer";
        a$a.f((a$a)object, (String)charSequence, string2, false, n10, null);
        n9 = this.j;
        if (n9 == n8 && (n9 = (int)(this.l ? 1 : 0)) == 0) {
            return;
        }
        n9 = 0;
        this.l = false;
        this.j = n8;
        Object object2 = ImmVideoHelper.h;
        object = ((ImmVideoHelper$a)object2).a();
        boolean bl = ((ImmVideoHelper)object).n();
        if (bl) {
            object2 = ((ImmVideoHelper$a)object2).a();
            ((ImmVideoHelper)object2).t();
        }
        this.m(n8, view);
    }

    public final int h() {
        return this.j;
    }

    public final void k() {
        int n8 = this.k;
        if (n8 == 0) {
            return;
        }
        this.k = false;
        n8 = this.j;
        this.o(n8);
    }

    public final void l(boolean bl) {
        this.n = bl;
        if (bl) {
            View view = this.m;
            boolean bl2 = view instanceof ImmVideoItemView;
            if (bl2) {
                view = (ImmVideoItemView)view;
            } else {
                bl = false;
                view = null;
            }
            if (view != null) {
                ((ImmVideoItemView)view).app2Background();
            }
        }
    }

    public final void n() {
        this.l = true;
    }

    public void onBackgroundStatusChange(boolean bl) {
        if (!bl) {
            return;
        }
        bl = this.n;
        if (bl) {
            return;
        }
        View view = this.m;
        boolean bl2 = view instanceof ImmVideoItemView;
        if (bl2) {
            view = (ImmVideoItemView)view;
        } else {
            bl = false;
            view = null;
        }
        if (view != null) {
            ((ImmVideoItemView)view).app2Background();
        }
    }

    public void onStateChanged(androidx.lifecycle.u object, Lifecycle$Event object2) {
        Object object3 = "source";
        Intrinsics.h(object, (String)object3);
        Intrinsics.h(object2, "event");
        object = VideoPagerChangeControl$b.a;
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
                    this.m = null;
                    this.a.getLifecycle().d(this);
                    object2 = y0.b();
                    object3 = o0.a((CoroutineContext)object2);
                    VideoPagerChangeControl$onStateChanged$1 videoPagerChangeControl$onStateChanged$1 = new VideoPagerChangeControl$onStateChanged$1(null);
                    int n9 = 3;
                    kotlinx.coroutines.i.d((n0)object3, null, null, videoPagerChangeControl$onStateChanged$1, n9, null);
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

    /*
     * Unable to fully structure code
     */
    protected final void q(ImmVideoItemView var1_1, PostSubjectItem var2_2) {
        block22: {
            var3_3 = this;
            var4_4 = var1_1;
            Intrinsics.h(var1_1, "view");
            var5_5 = null;
            var6_6 = var2_2 != null && (var6_6 = var2_2.getMedia()) != null ? var6_6.getVideo() : null;
            var6_6 = u.a((List)var6_6);
            var7_7 = lg.a.a;
            if (var6_6 != null) {
                var8_8 = var6_6.getUrl();
            } else {
                var9_9 = 0;
                var8_8 = null;
            }
            var10_10 = var6_6 != null ? var6_6.getWidth() : null;
            if (var6_6 != null) {
                var11_11 = var6_6.getHeight();
            } else {
                var12_12 = 0;
                var11_11 = null;
            }
            if (var6_6 != null) {
                var13_13 = var6_6.getDuration();
            } else {
                var14_14 = 0;
                var13_13 = null;
            }
            if (var2_2 != null) {
                var15_15 = var2_2.getBuiltIn();
                var16_16 = (boolean)var15_15;
            } else {
                var15_15 = 0;
                var16_16 = null;
            }
            var17_17 = new StringBuilder();
            var18_18 = "play url=";
            var17_17.append((String)var18_18);
            var17_17.append((String)var8_8);
            var17_17.append("  width:");
            var17_17.append(var10_10);
            var17_17.append(",height:");
            var17_17.append(var11_11);
            var17_17.append(", duration: ");
            var17_17.append(var13_13);
            var17_17.append(", builtIn = ");
            var17_17.append(var16_16);
            var11_11 = var17_17.toString();
            var15_15 = 4;
            var19_19 = 0;
            var17_17 = null;
            var14_14 = 0;
            var13_13 = null;
            var8_8 = var7_7;
            a$a.f(var7_7, "ImmVideoPlayer", (String)var11_11, false, var15_15, null);
            var8_8 = var3_3.d;
            var10_10 = null;
            var12_12 = 1;
            if (var8_8 == null) break block22;
            if (var2_2 == null || (var13_13 = var2_2.getSubject()) == null) ** GOTO lbl-1000
            var13_13 = var13_13.getSubjectType();
            var16_16 = SubjectType.SHORT_TV;
            var15_15 = var16_16.getValue();
            if (var13_13 != null && (var14_14 = var13_13.intValue()) == var15_15) {
                var14_14 = var12_12;
            } else lbl-1000:
            // 2 sources

            {
                var14_14 = 0;
                var13_13 = null;
            }
            var8_8.setLooping((boolean)(var14_14 ^= var12_12));
        }
        if (var2_2 != null && (var9_9 = var2_2.getBuiltIn()) == var12_12) {
            if (var6_6 != null && (var18_18 = var6_6.getUrl()) != null) {
                var8_8 = "main/";
                var12_12 = 2;
                var9_9 = StringsKt.W((String)var18_18, (String)var8_8, false, var12_12, null);
                if (var9_9) {
                    var8_8 = DownloadEsHelper.m.a().g().getAbsolutePath();
                    var10_10 = var2_2.getTitle();
                    if (var10_10 == null) {
                        var10_10 = var2_2.getSubject();
                        if (var10_10 != null) {
                            var5_5 = var10_10.getTitle();
                        }
                        var10_10 = var5_5 == null ? "" : var5_5;
                    }
                    var5_5 = new StringBuilder();
                    var5_5.append((String)var10_10);
                    var5_5.append(".mp4");
                    var5_5 = var5_5.toString();
                    var10_10 = new StringBuilder();
                    var10_10.append((String)var8_8);
                    var8_8 = "/";
                    var10_10.append((String)var8_8);
                    var10_10.append((String)var5_5);
                    var5_5 = var10_10.toString();
                    var6_6.setUrl((String)var5_5);
                    var20_20 = var5_5;
                } else {
                    var20_20 = var18_18;
                }
                var5_5 = new StringBuilder();
                var6_6 = "play url= ";
                var5_5.append((String)var6_6);
                var5_5.append((String)var20_20);
                var11_11 = var5_5.toString();
                var15_15 = 4;
                var19_19 = 0;
                var17_17 = null;
                var10_10 = "ImmVideoPlayer";
                var14_14 = 0;
                var13_13 = null;
                var8_8 = var7_7;
                a$a.f(var7_7, (String)var10_10, (String)var11_11, false, var15_15, null);
                var5_5 = var3_3.d;
                if (var5_5 != null) {
                    var21_21 = 28;
                    var22_22 = var6_6;
                    var6_6 = new ao.e((String)var20_20, (String)var20_20, 0, null, null, var21_21, null);
                    var5_5.setDataSource((ao.e)var6_6);
                }
                if ((var5_5 = var3_3.d) != null) {
                    var5_5.prepare();
                }
                var4_4.setVideoUrl((String)var18_18);
            }
        } else if (var6_6 != null && (var5_5 = var6_6.getUrl()) != null) {
            var18_18 = var3_3.d;
            if (var18_18 != null) {
                var19_19 = 28;
                var7_7 = null;
                var12_12 = 0;
                var11_11 = null;
                var14_14 = 0;
                var13_13 = null;
                var15_15 = 0;
                var16_16 = null;
                var6_6 = var22_23;
                var8_8 = var5_5;
                var10_10 = var5_5;
                var22_23 = new ao.e((String)var5_5, (String)var5_5, 0, null, null, var19_19, null);
                var18_18.setDataSource(var22_23);
            }
            if ((var6_6 = var3_3.d) != null) {
                var6_6.prepare();
            }
            var4_4.setVideoUrl((String)var5_5);
            var4_4 = ORPlayerPreloadManager.i.a();
            var4_4.g((String)var5_5);
        }
    }
}

