/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Insets;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.core.view.g2;
import androidx.core.view.j2;
import androidx.core.view.k2;
import androidx.core.view.o2;
import androidx.core.view.t2;
import androidx.core.view.v2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.r;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.i;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.RequestListener;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import com.transsion.player.orplayer.g;
import com.transsion.player.orplayer.global.TnPlayerType;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.ShorttvModel;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCollection;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCreator;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoHasTag;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoInteractiveInfo;
import com.transsion.shorttv_pugc.base.pager.PagerLayoutManager;
import com.transsion.shorttv_pugc.base.widget.e$a;
import com.transsion.shorttv_pugc.base.widget.expand.ExpandView;
import com.transsion.shorttv_pugc.base.widget.expand.ExpandView$c;
import com.transsion.shorttv_pugc.base.widget.k;
import com.transsion.shorttv_pugc.bean.Cover;
import com.transsion.shorttv_pugc.bean.ShortTvInnerPlayBean;
import com.transsion.shorttv_pugc.bean.Video;
import com.transsion.shorttv_pugc.ui.adapter.p;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment;
import com.transsion.shorttv_pugc.ui.widget.ShortTvVideoItemView$a;
import com.transsion.shorttv_pugc.ui.widget.ShortTvVideoItemView$b;
import com.transsion.shorttv_pugc.ui.widget.ShortTvVideoItemView$c;
import com.transsion.shorttv_pugc.ui.widget.ShortTvVideoItemView$d;
import com.transsion.shorttv_pugc.ui.widget.ShortTvVideoItemView$e;
import com.transsion.shorttv_pugc.ui.widget.ShortTvVideoProgressDragGestureView;
import com.transsion.shorttv_pugc.ui.widget.a;
import com.transsion.shorttv_pugc.ui.widget.a0;
import com.transsion.shorttv_pugc.ui.widget.b0;
import com.transsion.shorttv_pugc.ui.widget.c0;
import com.transsion.shorttv_pugc.ui.widget.d0;
import com.transsion.shorttv_pugc.ui.widget.e0;
import com.transsion.shorttv_pugc.ui.widget.f0;
import com.transsion.shorttv_pugc.ui.widget.g0;
import com.transsion.shorttv_pugc.ui.widget.h0;
import com.transsion.shorttv_pugc.ui.widget.i0;
import com.transsion.shorttv_pugc.ui.widget.v;
import com.transsion.shorttv_pugc.ui.widget.w;
import com.transsion.shorttv_pugc.ui.widget.x;
import com.transsion.shorttv_pugc.ui.widget.y;
import com.transsion.shorttv_pugc.ui.widget.z;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import com.transsion.shorttv_pugc.utils.j;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import et.b;
import et.b$a;
import ht.e;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import lg.a$a;
import mo.c;
import mo.d;
import ms.j0;
import nh.m;

public final class ShortTvVideoItemView
extends ConstraintLayout
implements f,
View.OnClickListener,
r,
a,
com.transsion.subtitle_download.a {
    private final androidx.lifecycle.c0 A;
    private final androidx.lifecycle.c0 B;
    private final androidx.lifecycle.c0 C;
    private boolean D;
    private boolean E;
    private final Runnable F;
    private boolean G;
    private final Handler H;
    private final Runnable I;
    private p J;
    private final String a;
    private final int b;
    private final j0 c;
    private ShorttvModel$UGCVideo d;
    private ShortTvDetailListFragment e;
    private Boolean f;
    private Integer g;
    private String h;
    private g i;
    private ORPlayerView j;
    private PagerLayoutManager k;
    private GestureDetector l;
    private ut.c m;
    private boolean n;
    private boolean o;
    private boolean p;
    private long q;
    private final int r;
    private final int s;
    private final int t;
    private final int u;
    private String v;
    private ShortTvViewModel w;
    private xt.a x;
    private final androidx.lifecycle.c0 y;
    private final androidx.lifecycle.c0 z;

    public ShortTvVideoItemView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public ShortTvVideoItemView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public ShortTvVideoItemView(Context object, AttributeSet object2, int n8) {
        int n9;
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        this.a = "ShortTvVideoItemView";
        this.b = n9 = com.blankj.utilcode.util.y.e();
        this.v = object2 = "";
        Object object3 = this.getContext();
        int n10 = R$layout.short_tv_layout_play_detail;
        View.inflate((Context)object3, n10, this);
        object3 = j0.a(this);
        Intrinsics.g(object3, "bind(...)");
        this.c = object3;
        ((j0)object3).y.setText((CharSequence)object2);
        object2 = ((j0)object3).w;
        int n11 = com.blankj.utilcode.util.d.c();
        ((View)object2).setPadding(0, n11, 0, 0);
        ((j0)object3).h.setOnClickListener(this);
        ((j0)object3).z.setOnClickListener(this);
        ((j0)object3).y.setOnClickListener(this);
        ((j0)object3).l.setOnClickListener(this);
        ((j0)object3).k.setOnClickListener(this);
        ((j0)object3).j.setOnClickListener(this);
        ((j0)object3).m.setOnClickListener(this);
        ((j0)object3).B.setOnClickListener(this);
        ((j0)object3).C.setOnClickListener(this);
        ((j0)object3).n.setOnClickListener(this);
        this.r = n9 = com.blankj.utilcode.util.a0.a(48.0f);
        this.s = n9 = com.blankj.utilcode.util.a0.a(64.0f);
        this.t = n9 = com.blankj.utilcode.util.a0.a(24.0f);
        this.u = n9 = com.blankj.utilcode.util.a0.a(32.0f);
        this.D((Context)object);
        this.y = object = new v(this);
        this.z = object = new a0(this);
        this.A = object = new b0(this);
        this.B = object = new c0(this);
        this.C = object = new d0(this);
        this.F = object = new e0(this);
        object2 = Looper.myLooper();
        Intrinsics.e(object2);
        this.H = object = new Handler((Looper)object2);
        this.I = object = new f0(this);
    }

    private static final void A(ShortTvVideoItemView shortTvVideoItemView, Boolean bl) {
        shortTvVideoItemView.b0();
    }

    private final void B() {
        Object object = this.H;
        Runnable runnable2 = this.I;
        ((Handler)object).removeCallbacks(runnable2);
        object = this.w;
        if (object != null) {
            runnable2 = null;
            ((ShortTvViewModel)object).q0(false);
        }
    }

    private final void C() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 30;
        int n10 = 0;
        Window window = null;
        if (n8 >= n9) {
            Object object = this.getContext();
            n9 = object instanceof Activity;
            if (n9 != 0) {
                object = (Activity)object;
            } else {
                n8 = 0;
                object = null;
            }
            if (object != null) {
                window = ((Activity)object).getWindow();
            }
            if (window != null && (object = t2.a(window)) != null) {
                n9 = j2.a();
                n10 = k2.a();
                androidx.core.view.e0.a((WindowInsetsController)object, n9 |= n10);
                n9 = 2;
                v2.a((WindowInsetsController)object, n9);
            }
        } else {
            Object object = this.getContext();
            n9 = object instanceof Activity;
            if (n9 != 0) {
                object = (Activity)object;
            } else {
                n8 = 0;
                object = null;
            }
            if (object != null) {
                window = ((Activity)object).getWindow();
            }
            if (window != null && (object = window.getDecorView()) != null) {
                n9 = 5894;
                ((View)object).setSystemUiVisibility(n9);
            }
        }
    }

    private final void D(Context context) {
        GestureDetector gestureDetector;
        ShortTvVideoItemView$b shortTvVideoItemView$b = new ShortTvVideoItemView$b(this);
        this.l = gestureDetector = new GestureDetector(context, shortTvVideoItemView$b);
        this.G();
    }

    private final void E() {
        Object object;
        Object object2;
        Object object3 = this.d;
        Object object4 = null;
        if (object3 != null && (object3 = ((ShorttvModel$UGCVideo)object3).getHashTags()) != null) {
            int n8 = 1;
            object2 = new p(0, n8, null);
            object = object3;
            object = (Collection)object3;
            ((BaseQuickAdapter)object2).n1((Collection)object);
            object = new y((p)object2, (List)object3, this);
            ((BaseQuickAdapter)object2).w1((p6.d)object);
            this.J = object2;
        }
        object3 = this.c.t;
        object = ((View)object3).getContext();
        object2 = new LinearLayoutManager((Context)object, 0, false);
        ((RecyclerView)object3).setLayoutManager((RecyclerView$m)object2);
        object4 = new k(8.0f, 0.0f, 0.0f, 6, null);
        ((RecyclerView)object3).addItemDecoration((RecyclerView$l)object4);
        object4 = this.J;
        ((RecyclerView)object3).setAdapter((RecyclerView$Adapter)object4);
    }

    private static final void F(p object, List object2, ShortTvVideoItemView shortTvVideoItemView, BaseQuickAdapter object3, View object4, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(object3, string2);
        Intrinsics.h(object4, string2);
        object3 = (ShorttvModel$UGCVideoHasTag)((BaseQuickAdapter)object).getData().get(n8);
        object4 = TheRouter.c("/home/hashtag");
        object2 = ShortTvExtKt.o((List)object2, (ShorttvModel$UGCVideoHasTag)object3);
        object2 = ((Navigator)object4).K("hashtag", (String)object2);
        object = ((BaseQuickAdapter)object).getContext();
        int n9 = 2;
        string2 = null;
        Navigator.x((Navigator)object2, (Context)object, null, n9, null);
        object = ut.a.a;
        object2 = shortTvVideoItemView.w;
        if (object2 != null) {
            string2 = ((ShortTvViewModel)object2).I();
        }
        ((ut.a)object).c((ShorttvModel$UGCVideoHasTag)object3, n8, string2);
    }

    private final void G() {
        Object object = this.getContext();
        ShortTvVideoProgressDragGestureView shortTvVideoProgressDragGestureView = this.c.I;
        Object object2 = new com.transsion.shorttv_pugc.base.widget.e((Context)object, shortTvVideoProgressDragGestureView);
        object = new ShortTvVideoItemView$c(this);
        ((com.transsion.shorttv_pugc.base.widget.e)object2).r((e$a)object);
        object2 = this.c.u;
        object = new z();
        ((View)object2).setOnTouchListener((View.OnTouchListener)object);
    }

    private static final boolean H(View view, MotionEvent motionEvent) {
        return true;
    }

    private static final void I(ShortTvVideoItemView shortTvVideoItemView, Boolean bl) {
        shortTvVideoItemView.c0();
    }

    private static final void J(ShortTvVideoItemView shortTvVideoItemView, boolean bl) {
        shortTvVideoItemView.W(bl);
    }

    private static final Unit K(ShortTvVideoItemView object) {
        ShortTvViewModel shortTvViewModel = ((ShortTvVideoItemView)object).w;
        if (shortTvViewModel != null) {
            object = ((ShortTvVideoItemView)object).d;
            shortTvViewModel.o((ShorttvModel$UGCVideo)object);
        }
        return Unit.a;
    }

    private static final Unit L(ShortTvVideoItemView object) {
        ShortTvViewModel shortTvViewModel = ((ShortTvVideoItemView)object).w;
        if (shortTvViewModel != null) {
            object = ((ShortTvVideoItemView)object).d;
            shortTvViewModel.V((ShorttvModel$UGCVideo)object);
        }
        return Unit.a;
    }

    private static final Unit M(ShortTvVideoItemView object) {
        ShorttvModel$UGCVideo shorttvModel$UGCVideo = ((ShortTvVideoItemView)object).d;
        object = ((ShortTvVideoItemView)object).w;
        if (object != null) {
            ((ShortTvViewModel)object).n(shorttvModel$UGCVideo);
        }
        return Unit.a;
    }

    private static final Unit N(ShortTvVideoItemView object) {
        Object object2 = ((ShortTvVideoItemView)object).d;
        if (object2 != null && (object2 = ((ShorttvModel$UGCVideo)object2).getCreator()) != null) {
            Navigator navigator = TheRouter.c("/profile/user_profile");
            object2 = ((ShorttvModel$UGCVideoCreator)object2).getUid();
            object2 = navigator.K("userId", (String)object2);
            object = ((View)object).getContext();
            int n8 = 2;
            Navigator.x((Navigator)object2, (Context)object, null, n8, null);
        }
        return Unit.a;
    }

    private final void O() {
        boolean bl;
        boolean bl2;
        boolean bl22 = this.G;
        Object object = "layoutTvEpisode";
        if (bl22) {
            FrameLayout frameLayout = this.c.o;
            Intrinsics.g(frameLayout, (String)object);
            int n8 = frameLayout.getVisibility();
            if (n8 == 0) {
                this.B();
            } else {
                this.Y();
            }
            return;
        }
        Object object2 = this.i;
        if (object2 != null && (bl2 = object2.isPlaying()) == (bl = true)) {
            object2 = this.c.o;
            Intrinsics.g(object2, (String)object);
            int n9 = ((View)object2).getVisibility();
            if (n9 == 0) {
                this.n = bl;
                object2 = this.e;
                if (object2 != null) {
                    ((ShortTvDetailListFragment)object2).P0(bl);
                }
                if ((object2 = this.m) != null) {
                    ((ut.c)object2).b();
                }
                if ((object2 = this.i) != null) {
                    object2.pause();
                }
                this.Y();
            } else {
                this.Y();
                this.w();
            }
        } else {
            object2 = this.c.o;
            Intrinsics.g(object2, (String)object);
            int n10 = ((View)object2).getVisibility();
            if (n10 != 0) {
                this.Y();
            }
            object2 = this.m;
            if (object2 != null) {
                ((ut.c)object2).c();
            }
            this.R();
            boolean bl3 = false;
            object2 = null;
            this.n = false;
            object = this.e;
            if (object != null) {
                ((ShortTvDetailListFragment)object).P0(false);
            }
        }
    }

    private final void P() {
        Object object = this.d;
        if (object == null) {
            return;
        }
        object = this.w;
        if (object != null && (object = ((ShortTvViewModel)object).P()) != null) {
            ShortTvDetailListFragment shortTvDetailListFragment = this.e;
            Object object2 = this.d;
            Intrinsics.e(object2);
            object2 = ((ShorttvModel$UGCVideo)object2).getUgcVideoId();
            Object object3 = this.d;
            Intrinsics.e(object3);
            object3 = ((ShorttvModel$UGCVideo)object3).getTitle();
            Object object4 = this.e;
            if (object4 == null || (object4 = ((ShortTvDetailListFragment)object4).getPageName()) == null) {
                object4 = "";
            }
            object.a(shortTvDetailListFragment, (String)object2, (String)object3, (String)object4);
        }
    }

    private static final void Q(ShortTvVideoItemView shortTvVideoItemView) {
        shortTvVideoItemView.R();
    }

    private final void R() {
        a$a a$a = lg.a.a;
        Object object = this.a;
        Object object2 = this.d;
        Object object3 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "playVideo   data:";
        stringBuilder.append(string2);
        stringBuilder.append(object2);
        stringBuilder.append("  orPlayer:");
        stringBuilder.append(object3);
        stringBuilder.append(" ------- ");
        stringBuilder.append(this);
        object3 = stringBuilder.toString();
        int n8 = 4;
        stringBuilder = null;
        object2 = a$a;
        a$a.f(a$a, (String)object, (String)object3, false, n8, null);
        object2 = this.d;
        if (object2 == null) {
            return;
        }
        object = this.i;
        if (object != null) {
            boolean bl;
            if (object2 != null) {
                object2 = ((ShorttvModel$UGCVideo)object2).getPlayUrl();
            } else {
                bl = false;
                object2 = null;
            }
            if (object2 != null) {
                boolean bl2;
                object2 = this.i;
                if (object2 != null && (bl = object2.isComplete()) == (bl2 = true) && (object2 = this.i) != null) {
                    long l8 = 0L;
                    object2.seekTo(l8);
                }
                if ((object2 = this.i) != null) {
                    object2.play();
                }
                if ((object2 = this.w) != null) {
                    ((ShortTvViewModel)object2).X();
                }
                object = this.a;
                n8 = 4;
                object3 = "player- startplay";
                stringBuilder = null;
                object2 = a$a;
                a$a.f(a$a, (String)object, (String)object3, false, n8, null);
            }
        }
    }

    private final void S(Function0 function0) {
        m m8 = nh.m.a;
        boolean bl = m8.e();
        if (bl) {
            function0.invoke();
        } else {
            this.X();
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private final void T(String object, ShorttvModel$UGCVideo object2) {
        void var1_4;
        int n8;
        void var2_11;
        int n9;
        void var2_7;
        int n10 = 2;
        int n11 = 1;
        ExpandView expandView = this.c.c;
        Object object3 = new ShortTvVideoItemView$d(this);
        expandView.setExpandListener((ExpandView$c)object3);
        if (var2_7 != null && (object3 = var2_7.getDescription()) != null && (n9 = object3.length()) > 0) {
            String string2 = var2_7.getDescription();
        } else {
            String string3 = var2_7.getDescription();
            if (string3 == null) {
                String string4 = "";
            }
        }
        object3 = "format(...)";
        if (var2_11 != null && (n8 = var2_11.length()) != 0) {
            Object[] objectArray = StringCompanionObject.a;
            objectArray = new Object[n10];
            objectArray[0] = object;
            objectArray[n11] = var2_11;
            Object[] objectArray2 = Arrays.copyOf(objectArray, n10);
            String string5 = "EP%s | %s";
            String string6 = String.format(string5, objectArray2);
        } else {
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            Object[] objectArray = new Object[n11];
            objectArray[0] = object;
            Object[] objectArray3 = Arrays.copyOf(objectArray, n11);
            String string7 = "EP%s";
            String string8 = String.format(string7, objectArray3);
        }
        Intrinsics.g(var1_4, (String)object3);
        expandView.setTitle((CharSequence)var1_4);
    }

    private final void U() {
        Object object = this.w;
        boolean bl = object != null && (object = ((ShortTvViewModel)object).S()) != null && (object = (Boolean)((LiveData)object).f()) != null ? (Boolean)object : true;
        this.W(bl);
    }

    private static final void V(ShortTvVideoItemView shortTvVideoItemView, String string2) {
        shortTvVideoItemView.f0();
    }

    private final void W(boolean bl) {
        Object object = "groupContent";
        if (bl) {
            this.Z();
            Object object2 = this.d;
            if (object2 != null && (object2 = ((ShorttvModel$UGCVideo)object2).getCreator()) != null) {
                object2 = ((ShorttvModel$UGCVideoCreator)object2).getAvatar();
            } else {
                bl = false;
                object2 = null;
            }
            if (object2 != null) {
                int n8;
                object2 = this.c.f;
                Intrinsics.g(object2, (String)object);
                ct.b.d((View)object2);
                object2 = this.c.n;
                object = this.d;
                int n9 = 0;
                if (object != null && (object = ((ShorttvModel$UGCVideo)object).getCreator()) != null) {
                    object = ((ShorttvModel$UGCVideoCreator)object).getHasSubscribe();
                    Boolean bl2 = Boolean.FALSE;
                    n8 = Intrinsics.c(object, bl2);
                } else {
                    n8 = 0;
                    object = null;
                }
                if (n8 == 0) {
                    n9 = 8;
                }
                ((View)object2).setVisibility(n9);
                object2 = this.c.c;
                bl = ((ExpandView)object2).isSetTitleSuccess();
                if (!bl && (object2 = this.d) != null) {
                    n8 = ((ShorttvModel$UGCVideo)object2).getEp();
                    object = String.valueOf(n8);
                    this.T((String)object, (ShorttvModel$UGCVideo)object2);
                }
            } else {
                object2 = this.c.f;
                Intrinsics.g(object2, (String)object);
                ct.b.c((View)object2);
                object2 = this.c.o;
                object = "layoutTvEpisode";
                Intrinsics.g(object2, (String)object);
                ct.b.d((View)object2);
            }
        } else {
            this.C();
            View view = this.c.f;
            Intrinsics.g(view, (String)object);
            ct.b.c(view);
            view = this.c.n;
            object = "ivSubscribe";
            Intrinsics.g(view, (String)object);
            ct.b.c(view);
        }
    }

    private final void X() {
        ShortTvDetailListFragment shortTvDetailListFragment = this.e;
        if (shortTvDetailListFragment != null) {
            shortTvDetailListFragment.S0();
        }
    }

    private final void Y() {
        Object object = this.H;
        Runnable runnable2 = this.I;
        ((Handler)object).removeCallbacks(runnable2);
        object = this.w;
        if (object != null) {
            boolean bl = true;
            ((ShortTvViewModel)object).q0(bl);
        }
    }

    private final void Z() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 30;
        int n10 = 0;
        Window window = null;
        if (n8 >= n9) {
            Object object = this.getContext();
            n9 = object instanceof Activity;
            if (n9 != 0) {
                object = (Activity)object;
            } else {
                n8 = 0;
                object = null;
            }
            if (object != null) {
                window = ((Activity)object).getWindow();
            }
            if (window != null && (object = t2.a(window)) != null) {
                n9 = j2.a();
                n10 = k2.a();
                androidx.core.view.b0.a((WindowInsetsController)object, n9 |= n10);
            }
        } else {
            Object object = this.getContext();
            n9 = object instanceof Activity;
            if (n9 != 0) {
                object = (Activity)object;
            } else {
                n8 = 0;
                object = null;
            }
            if (object != null) {
                window = ((Activity)object).getWindow();
            }
            if (window != null && (object = window.getDecorView()) != null) {
                n9 = 1792;
                ((View)object).setSystemUiVisibility(n9);
            }
        }
    }

    private final void a0() {
        boolean bl;
        Object object = this.d;
        long l8 = object != null && (object = ((ShorttvModel$UGCVideo)object).getInteractiveInfo()) != null && (object = ((ShorttvModel$UGCVideoInteractiveInfo)object).getFavoriteNum()) != null ? Long.parseLong((String)object) : 0L;
        object = ht.e.a(l8);
        Object object2 = this.c.z;
        object = ShortTvExtKt.t((String)object);
        ((TextView)object2).setText((CharSequence)object);
        object = this.c.z;
        object2 = this.d;
        if (object2 != null && (object2 = ((ShorttvModel$UGCVideo)object2).getInteractiveInfo()) != null && (object2 = ((ShorttvModel$UGCVideoInteractiveInfo)object2).getHasFavorite()) != null) {
            bl = (Boolean)object2;
        } else {
            bl = false;
            object2 = null;
        }
        ((View)object).setSelected(bl);
    }

    public static final /* synthetic */ void access$autoHideRightMenu(ShortTvVideoItemView shortTvVideoItemView) {
        shortTvVideoItemView.w();
    }

    public static final /* synthetic */ ShorttvModel$UGCVideo access$getData$p(ShortTvVideoItemView shortTvVideoItemView) {
        return shortTvVideoItemView.d;
    }

    public static final /* synthetic */ ut.c access$getDotLayer$p(ShortTvVideoItemView shortTvVideoItemView) {
        return shortTvVideoItemView.m;
    }

    public static final /* synthetic */ g access$getOrPlayer$p(ShortTvVideoItemView shortTvVideoItemView) {
        return shortTvVideoItemView.i;
    }

    public static final /* synthetic */ PagerLayoutManager access$getPagerLayoutManager$p(ShortTvVideoItemView shortTvVideoItemView) {
        return shortTvVideoItemView.k;
    }

    public static final /* synthetic */ String access$getTAG$p(ShortTvVideoItemView shortTvVideoItemView) {
        return shortTvVideoItemView.a;
    }

    public static final /* synthetic */ j0 access$getViewBinding$p(ShortTvVideoItemView shortTvVideoItemView) {
        return shortTvVideoItemView.c;
    }

    public static final /* synthetic */ boolean access$isHorizontalDragging$p(ShortTvVideoItemView shortTvVideoItemView) {
        return shortTvVideoItemView.o;
    }

    public static final /* synthetic */ void access$onDoubleClick(ShortTvVideoItemView shortTvVideoItemView) {
        shortTvVideoItemView.O();
    }

    public static final /* synthetic */ void access$setHorizontalDragging$p(ShortTvVideoItemView shortTvVideoItemView, boolean bl) {
        shortTvVideoItemView.o = bl;
    }

    public static final /* synthetic */ void access$showRightMenu(ShortTvVideoItemView shortTvVideoItemView) {
        shortTvVideoItemView.Y();
    }

    public static final /* synthetic */ void access$updateProgress(ShortTvVideoItemView shortTvVideoItemView, long l8) {
        shortTvVideoItemView.d0(l8);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void b0() {
        int n8;
        Object object;
        Object object2 = this.d;
        if (object2 != null && (object2 = ((ShorttvModel$UGCVideo)object2).getCreator()) != null) {
            object2 = ((ShorttvModel$UGCVideoCreator)object2).getHasSubscribe();
            object = Boolean.TRUE;
            n8 = Intrinsics.c(object2, object);
        } else {
            n8 = 0;
            object2 = null;
        }
        object = this.c;
        AppCompatImageView appCompatImageView = ((j0)object).n;
        if (n8 == 0) {
            object2 = ((j0)object).f;
            object = "groupContent";
            Intrinsics.g(object2, (String)object);
            n8 = ((View)object2).getVisibility();
            if (n8 == 0) {
                Intrinsics.e(appCompatImageView);
                ct.b.d(appCompatImageView);
                return;
            }
        }
        Intrinsics.e(appCompatImageView);
        ct.b.b(appCompatImageView);
    }

    private final void c0() {
        boolean bl;
        Object object = this.d;
        long l8 = object != null && (object = ((ShorttvModel$UGCVideo)object).getInteractiveInfo()) != null && (object = ((ShorttvModel$UGCVideoInteractiveInfo)object).getLikeNum()) != null ? Long.parseLong((String)object) : 0L;
        object = ht.e.a(l8);
        Object object2 = this.c.B;
        object = ShortTvExtKt.t((String)object);
        ((TextView)object2).setText((CharSequence)object);
        object = this.c.B;
        object2 = this.d;
        if (object2 != null && (object2 = ((ShorttvModel$UGCVideo)object2).getInteractiveInfo()) != null && (object2 = ((ShorttvModel$UGCVideoInteractiveInfo)object2).getHasLike()) != null) {
            bl = (Boolean)object2;
        } else {
            bl = false;
            object2 = null;
        }
        ((View)object).setSelected(bl);
    }

    private final void d0(long l8) {
        Object object = this.c.u;
        int n8 = (int)l8;
        ((ProgressBar)object).setProgress(n8);
        this.c.r.setProgress(n8);
        TextView textView = this.c.D;
        String string2 = com.transsion.shorttv_pugc.utils.j.a(n8);
        object = com.transsion.shorttv_pugc.utils.j.a(this.c.r.getMax());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" / ");
        stringBuilder.append((String)object);
        string2 = stringBuilder.toString();
        textView.setText(string2);
    }

    private final void e0(long l8) {
        Object object = this.c.u;
        int n8 = (int)l8;
        ((ProgressBar)object).setMax(n8);
        this.c.r.setMax(n8);
        a$a a$a = lg.a.a;
        String string2 = this.a;
        object = new StringBuilder();
        ((StringBuilder)object).append("updateProgressMax: ");
        ((StringBuilder)object).append(l8);
        ((StringBuilder)object).append("  : ");
        ((StringBuilder)object).append(this);
        String string3 = ((StringBuilder)object).toString();
        a$a.f(a$a, string2, string3, false, 4, null);
    }

    private final void f0() {
        Object object = this.d;
        long l8 = object != null && (object = ((ShorttvModel$UGCVideo)object).getInteractiveInfo()) != null && (object = ((ShorttvModel$UGCVideoInteractiveInfo)object).getShareNum()) != null ? Long.parseLong((String)object) : 0L;
        ht.e.a(l8);
    }

    private final void g0(Long object) {
        if (object == null || (object = ((Long)object).toString()) == null) {
            object = this.d;
            long l8 = object != null && (object = ((ShorttvModel$UGCVideo)object).getInteractiveInfo()) != null && (object = ((ShorttvModel$UGCVideoInteractiveInfo)object).getShareNum()) != null ? Long.parseLong((String)object) : 0L;
            ht.e.a(l8);
        }
    }

    public static /* synthetic */ Unit h(ShortTvVideoItemView shortTvVideoItemView) {
        return ShortTvVideoItemView.M(shortTvVideoItemView);
    }

    private final void h0(Integer serializable, Integer n8) {
        int n9;
        if (serializable != null && n8 != null && (n9 = ((Integer)serializable).intValue()) != 0) {
            FrameLayout frameLayout = this.c.d;
            Intrinsics.g(frameLayout, "flContainer");
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                int n10;
                layoutParams = (ConstraintLayout$b)layoutParams;
                ((ViewGroup.MarginLayoutParams)layoutParams).width = n10 = com.blankj.utilcode.util.y.e();
                int n11 = n8;
                n10 = ((ViewGroup.MarginLayoutParams)layoutParams).width;
                n11 *= n10;
                int n12 = (Integer)serializable;
                ((ViewGroup.MarginLayoutParams)layoutParams).height = n11 /= n12;
                frameLayout.setLayoutParams(layoutParams);
                return;
            }
            serializable = new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            throw serializable;
        }
    }

    public static /* synthetic */ Unit i(ShortTvVideoItemView shortTvVideoItemView) {
        return ShortTvVideoItemView.K(shortTvVideoItemView);
    }

    private final void i0(ShorttvModel$UGCVideo object) {
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        int n8 = 1;
        long l8 = 0L;
        this.d0(l8);
        if (object != null) {
            int n9 = ((ShorttvModel$UGCVideo)object).videoUGCPosition();
            object5 = this.c.G;
            object4 = StringCompanionObject.a;
            object3 = ShortTvExtKt.n(n9);
            object4 = new Object[n8];
            object4[0] = object3;
            object2 = Arrays.copyOf(object4, n8);
            object2 = String.format("EP%s", (Object[])object2);
            object3 = "format(...)";
            Intrinsics.g(object2, (String)object3);
            ((TextView)object5).setText((CharSequence)object2);
        }
        if (object != null && (object = ((ShorttvModel$UGCVideo)object).getCover()) != null && (object3 = ((Cover)object).getUrl()) != null) {
            object2 = et.b.a;
            int n10 = this.b;
            int n11 = 120;
            int n12 = 0;
            object = b$a.e((b$a)object2, (String)object3, n10, n10, false, false, false, 0, n11, null);
            n8 = Intrinsics.c(object, object2 = this.c.i.getTag()) ? 1 : 0;
            if (n8 != 0) {
                return;
            }
            object2 = this.e;
            if (object2 != null && (object2 = ((Fragment)object2).getActivity()) != null) {
                object3 = lg.a.a;
                object5 = this.a;
                object4 = new StringBuilder();
                ((StringBuilder)object4).append("into  ");
                ((StringBuilder)object4).append(this);
                object4 = ((StringBuilder)object4).toString();
                n12 = 4;
                a$a.f((a$a)object3, (String)object5, (String)object4, false, n12, null);
                object3 = this.c.i;
                ((View)object3).setTag(object);
                object = Glide.with((FragmentActivity)object2).load((String)object);
                object2 = new ShortTvVideoItemView$e(this);
                object = ((RequestBuilder)object).addListener((RequestListener)object2);
                object2 = this.c.i;
                ((RequestBuilder)object).into((ImageView)object2);
            }
        } else {
            object = this.c.i;
            n8 = 0;
            object2 = null;
            ((AppCompatImageView)object).setImageDrawable(null);
        }
    }

    public static /* synthetic */ void j(ShortTvVideoItemView shortTvVideoItemView) {
        ShortTvVideoItemView.y(shortTvVideoItemView);
    }

    public static /* synthetic */ void k(ShortTvVideoItemView shortTvVideoItemView, Boolean bl) {
        ShortTvVideoItemView.z(shortTvVideoItemView, bl);
    }

    public static /* synthetic */ Unit l(ShortTvVideoItemView shortTvVideoItemView) {
        return ShortTvVideoItemView.L(shortTvVideoItemView);
    }

    public static /* synthetic */ void m(ShortTvVideoItemView shortTvVideoItemView) {
        ShortTvVideoItemView.x(shortTvVideoItemView);
    }

    public static /* synthetic */ boolean n(View view, MotionEvent motionEvent) {
        return ShortTvVideoItemView.H(view, motionEvent);
    }

    public static /* synthetic */ void o(ShortTvVideoItemView shortTvVideoItemView, boolean bl) {
        ShortTvVideoItemView.J(shortTvVideoItemView, bl);
    }

    public static /* synthetic */ void p(p p8, List list2, ShortTvVideoItemView shortTvVideoItemView, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTvVideoItemView.F(p8, list2, shortTvVideoItemView, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void q(ShortTvVideoItemView shortTvVideoItemView, Boolean bl) {
        ShortTvVideoItemView.I(shortTvVideoItemView, bl);
    }

    public static /* synthetic */ Unit r(ShortTvVideoItemView shortTvVideoItemView) {
        return ShortTvVideoItemView.N(shortTvVideoItemView);
    }

    public static /* synthetic */ void s(ShortTvVideoItemView shortTvVideoItemView, Boolean bl) {
        ShortTvVideoItemView.A(shortTvVideoItemView, bl);
    }

    private final void setLoading(boolean bl) {
        this.G = bl;
        String string2 = "null cannot be cast to non-null type com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment";
        if (bl) {
            ShortTvDetailListFragment shortTvDetailListFragment = this.e;
            Intrinsics.f(shortTvDetailListFragment, string2);
            shortTvDetailListFragment.startLoading();
        } else {
            ShortTvDetailListFragment shortTvDetailListFragment = this.e;
            Intrinsics.f(shortTvDetailListFragment, string2);
            shortTvDetailListFragment.hideLoading();
        }
    }

    public static /* synthetic */ void t(ShortTvVideoItemView shortTvVideoItemView, String string2) {
        ShortTvVideoItemView.V(shortTvVideoItemView, string2);
    }

    public static /* synthetic */ void u(ShortTvVideoItemView shortTvVideoItemView) {
        ShortTvVideoItemView.Q(shortTvVideoItemView);
    }

    private final void v(ORPlayerView object, Video serializable) {
        FrameLayout frameLayout;
        Object object2 = ((View)object).getParent();
        int n8 = Intrinsics.c(object2, frameLayout = this.c.d);
        if (n8 == 0) {
            n8 = object2 instanceof ViewGroup;
            if (n8 != 0) {
                object2 = (ViewGroup)object2;
                ((ViewGroup)object2).removeView((View)object);
            }
            n8 = -1;
            object2 = new FrameLayout.LayoutParams(n8, n8);
            frameLayout = this.c.d;
            frameLayout.addView((View)object, (ViewGroup.LayoutParams)object2);
        }
        if (serializable != null) {
            object = serializable.getWidth();
            serializable = serializable.getHeight();
            this.h0((Integer)object, (Integer)serializable);
        }
    }

    private final void w() {
        Object object = this.c.o;
        Object object2 = "layoutTvEpisode";
        Intrinsics.g(object, (String)object2);
        int n8 = ((View)object).getVisibility();
        if (n8 == 0) {
            object = this.H;
            object2 = this.I;
            ((Handler)object).removeCallbacks((Runnable)object2);
            object = this.H;
            object2 = this.I;
            long l8 = 3000L;
            ((Handler)object).postDelayed((Runnable)object2, l8);
        }
    }

    private static final void x(ShortTvVideoItemView shortTvVideoItemView) {
        shortTvVideoItemView.B();
    }

    private static final void y(ShortTvVideoItemView shortTvVideoItemView) {
        shortTvVideoItemView.X();
    }

    private static final void z(ShortTvVideoItemView shortTvVideoItemView, Boolean bl) {
        shortTvVideoItemView.a0();
    }

    public void app2Background() {
        ut.c c9 = this.m;
        if (c9 != null) {
            boolean bl = true;
            c9.d(bl);
        }
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, d d9) {
        f$a.a(this, bl, n8, n9, d9);
    }

    public FrameLayout getPlayerContainer() {
        FrameLayout frameLayout = this.c.d;
        Intrinsics.g(frameLayout, "flContainer");
        return frameLayout;
    }

    public long getProgress() {
        return this.c.u.getProgress();
    }

    public ShortTvViewModel getViewModel(FragmentActivity fragmentActivity) {
        Intrinsics.h(fragmentActivity, "activity");
        v0 v02 = new v0(fragmentActivity);
        return (ShortTvViewModel)v02.a(ShortTvViewModel.class);
    }

    public void initPlayer() {
        f$a.b(this);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e e9) {
        f$a.c(this, e9);
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        u u8 = this.e;
        if (u8 != null && (u8 = u8.getViewLifecycleOwner()) != null) {
            androidx.lifecycle.c0 c02;
            Object object = this.w;
            if (object != null && (object = ((ShortTvViewModel)object).S()) != null) {
                c02 = this.y;
                ((LiveData)object).j(u8, c02);
            }
            if ((object = this.w) != null && (object = ((ShortTvViewModel)object).y()) != null) {
                c02 = this.z;
                ((LiveData)object).j(u8, c02);
            }
            if ((object = this.w) != null && (object = ((ShortTvViewModel)object).E()) != null) {
                c02 = this.A;
                ((LiveData)object).j(u8, c02);
            }
            if ((object = this.w) != null && (object = ((ShortTvViewModel)object).B()) != null) {
                c02 = this.B;
                ((LiveData)object).j(u8, c02);
            }
            if ((object = this.w) != null && (object = ((ShortTvViewModel)object).J()) != null) {
                c02 = this.C;
                ((LiveData)object).j(u8, c02);
            }
        }
    }

    public void onAudioTrackChange() {
    }

    public void onBufferedPosition(long l8, ao.e e9) {
        f$a.d(this, l8, e9);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void onClick(View view) {
        int n8;
        int n9;
        Object object;
        int n10;
        ShortTvVideoItemView shortTvVideoItemView = this;
        Object object2 = view;
        Object object3 = ht.c.a;
        if (view != null) {
            n10 = view.getId();
        } else {
            n10 = 0;
            object = null;
        }
        long l8 = 500L;
        int n11 = ((ht.c)object3).a(n10, l8);
        if (n11 != 0) {
            return;
        }
        object = lg.a.a;
        Object object4 = shortTvVideoItemView.a;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("onclick, ");
        ((StringBuilder)object3).append(object2);
        Object object5 = ((StringBuilder)object3).toString();
        int n12 = 4;
        int n13 = 0;
        String string2 = null;
        Object object6 = null;
        a$a.f((a$a)object, (String)object4, (String)object5, false, n12, null);
        n11 = 0;
        object3 = null;
        if (object2 != null) {
            n9 = view.getId();
            object2 = n9;
        } else {
            n9 = 0;
            object2 = null;
        }
        n10 = R$id.iv_subscribe;
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == n10) {
            object2 = new g0(shortTvVideoItemView);
            shortTvVideoItemView.S((Function0)object2);
            object = ut.a.a;
            object5 = shortTvVideoItemView.d;
            object2 = shortTvVideoItemView.w;
            if (object2 != null) {
                object3 = ((ShortTvViewModel)object2).I();
            }
            Object object7 = object3;
            n13 = 4;
            Object var19_23 = null;
            object4 = "subscribe";
            object6 = null;
            ut.a.b((ut.a)object, (String)object4, (ShorttvModel$UGCVideo)object5, null, (String)object3, n13, null);
            return;
        }
        n10 = R$id.tv_episode;
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == n10) {
            this.showEpisodeListDialog();
            return;
        }
        n10 = R$id.tv_like;
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == n10) {
            object2 = new h0(shortTvVideoItemView);
            shortTvVideoItemView.S((Function0)object2);
            object = ut.a.a;
            object5 = shortTvVideoItemView.d;
            object2 = shortTvVideoItemView.w;
            if (object2 != null) {
                object3 = ((ShortTvViewModel)object2).I();
            }
            Object object8 = object3;
            n13 = 4;
            Object var19_24 = null;
            object4 = "like";
            object6 = null;
            ut.a.b((ut.a)object, (String)object4, (ShorttvModel$UGCVideo)object5, null, (String)object3, n13, null);
            return;
        }
        n10 = R$id.iv_share;
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == n10) {
            object2 = shortTvVideoItemView.w;
            if (object2 != null) {
                object = shortTvVideoItemView.d;
                ((ShortTvViewModel)object2).i0((ShorttvModel$UGCVideo)object);
            }
            this.P();
            object2 = shortTvVideoItemView.d;
            long l9 = object2 != null && (object2 = ((ShorttvModel$UGCVideo)object2).getInteractiveInfo()) != null && (object2 = ((ShorttvModel$UGCVideoInteractiveInfo)object2).getShareNum()) != null ? Long.parseLong((String)object2) : 1L;
            object2 = l9;
            shortTvVideoItemView.g0((Long)object2);
            object = ut.a.a;
            object5 = shortTvVideoItemView.d;
            object2 = shortTvVideoItemView.w;
            if (object2 != null) {
                object3 = ((ShortTvViewModel)object2).I();
            }
            Object object9 = object3;
            n13 = 4;
            Object var19_25 = null;
            object4 = "share";
            object6 = null;
            ut.a.b((ut.a)object, (String)object4, (ShorttvModel$UGCVideo)object5, null, (String)object3, n13, null);
            return;
        }
        n10 = R$id.tv_favorite;
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == n10) {
            object2 = new i0(shortTvVideoItemView);
            shortTvVideoItemView.S((Function0)object2);
            object = ut.a.a;
            object5 = shortTvVideoItemView.d;
            object2 = shortTvVideoItemView.w;
            if (object2 != null) {
                object3 = ((ShortTvViewModel)object2).I();
            }
            Object object10 = object3;
            n13 = 4;
            Object var19_26 = null;
            object4 = "favorite";
            object6 = null;
            ut.a.b((ut.a)object, (String)object4, (ShorttvModel$UGCVideo)object5, null, (String)object3, n13, null);
            return;
        }
        n10 = R$id.iv_play_status;
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == n10) {
            this.O();
            return;
        }
        n10 = R$id.iv_short_cover;
        if (object2 == null || (n8 = ((Integer)object2).intValue()) != n10) {
            n10 = R$id.tv_name;
            if (object2 == null || (n8 = ((Integer)object2).intValue()) != n10) {
                n10 = R$id.iv_download;
                if (object2 != null && (n8 = ((Integer)object2).intValue()) == n10) {
                    object2 = shortTvVideoItemView.w;
                    if (object2 != null && (object5 = ((ShortTvViewModel)object2).r()) != null && (object2 = shortTvVideoItemView.w) != null && (object = ((ShortTvViewModel)object2).L()) != null) {
                        object2 = this.getContext();
                        Intrinsics.f(object2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        object4 = object2;
                        object4 = (FragmentActivity)object2;
                        object2 = shortTvVideoItemView.d;
                        object6 = object2 != null && (object2 = ((ShorttvModel$UGCVideo)object2).getBelongToCollection()) != null ? (object2 = ((ShorttvModel$UGCVideoCollection)object2).getCollectionName()) : null;
                        object2 = shortTvVideoItemView.w;
                        Object object11 = object2 != null ? (object2 = ((ShortTvViewModel)object2).I()) : null;
                        object2 = shortTvVideoItemView.d;
                        Object object12 = object2 != null ? (object2 = ((ShorttvModel$UGCVideo)object2).getSubjectId()) : null;
                        String string3 = "ugc_video";
                        string2 = "/ugc_shorts/detail";
                        object.a((FragmentActivity)object4, (String)object5, (String)object6, string3, string2, (String)object11, (String)object12);
                    }
                    ut.a a9 = ut.a.a;
                    ShorttvModel$UGCVideo shorttvModel$UGCVideo = shortTvVideoItemView.d;
                    object2 = shortTvVideoItemView.w;
                    if (object2 != null) {
                        object3 = ((ShortTvViewModel)object2).I();
                    }
                    int n14 = 4;
                    String string4 = "saved";
                    ut.a.b(a9, string4, shorttvModel$UGCVideo, null, (String)object3, n14, null);
                    return;
                }
                n11 = R$id.iv_back;
                if (object2 == null) {
                    return;
                }
                n9 = (Integer)object2;
                if (n9 != n11) return;
                object2 = shortTvVideoItemView.e;
                if (object2 == null) return;
                if ((object2 = ((Fragment)object2).getActivity()) == null) return;
                ((Activity)object2).finish();
                return;
            }
        }
        object2 = new w(shortTvVideoItemView);
        shortTvVideoItemView.S((Function0)object2);
        object = ut.a.a;
        object5 = shortTvVideoItemView.d;
        object2 = shortTvVideoItemView.w;
        if (object2 != null) {
            object3 = ((ShortTvViewModel)object2).I();
        }
        Object object13 = object3;
        n13 = 4;
        Object var19_28 = null;
        object4 = "cover";
        object6 = null;
        ut.a.b((ut.a)object, (String)object4, (ShorttvModel$UGCVideo)object5, null, (String)object3, n13, null);
    }

    public void onComplete(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
    }

    public void onCompletion(ao.e object) {
        a$a a$a = lg.a.a;
        String string2 = this.a;
        String[] stringArray = new String[]{"onCompletion\uff0c play next"};
        int n8 = 4;
        a$a.r(a$a, string2, stringArray, false, n8, null);
        object = this.m;
        if (object != null) {
            int n9 = 1;
            string2 = null;
            f$a.f((f)object, null, n9, null);
        }
        this.d0(0L);
    }

    protected void onDetachedFromWindow() {
        androidx.lifecycle.c0 c02;
        super.onDetachedFromWindow();
        Object object = this.w;
        if (object != null && (object = ((ShortTvViewModel)object).S()) != null) {
            c02 = this.y;
            ((LiveData)object).o(c02);
        }
        if ((object = this.w) != null && (object = ((ShortTvViewModel)object).y()) != null) {
            c02 = this.z;
            ((LiveData)object).o(c02);
        }
        if ((object = this.w) != null && (object = ((ShortTvViewModel)object).J()) != null) {
            c02 = this.C;
            ((LiveData)object).o(c02);
        }
        if ((object = this.w) != null && (object = ((ShortTvViewModel)object).E()) != null) {
            c02 = this.A;
            ((LiveData)object).o(c02);
        }
        if ((object = this.w) != null && (object = ((ShortTvViewModel)object).B()) != null) {
            c02 = this.B;
            ((LiveData)object).o(c02);
        }
        this.H.removeCallbacksAndMessages(null);
    }

    public void onDownloading(int n8, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
    }

    public void onFail(Exception exception, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(exception, "e");
        Intrinsics.h(subtitleDownloadTable, "dbBean");
    }

    public void onFocusChange(boolean bl) {
        f$a.g(this, bl);
    }

    public void onGetDubsInfo() {
    }

    public void onIsPlayingChanged(boolean bl) {
        f$a.h(this, bl);
    }

    public void onLoadingBegin(ao.e object) {
        object = this.m;
        int n8 = 1;
        if (object != null) {
            f$a.j((f)object, null, n8, null);
        }
        this.setLoading(n8 != 0);
    }

    public void onLoadingEnd(ao.e object) {
        object = this.m;
        if (object != null) {
            int n8 = 1;
            f$a.l((f)object, null, n8, null);
        }
        this.setLoading(false);
        object = this.F;
        this.removeCallbacks((Runnable)object);
    }

    public void onLoadingProgress(int n8, float f9, ao.e e9) {
        f$a.m(this, n8, f9, e9);
    }

    public void onLoopingStart() {
    }

    public void onMediaItemTransition(String string2) {
        f$a.p(this, string2);
    }

    public final void onNetConnect() {
        a$a.f(lg.a.a, "ORSubtitle_v", "onNetConnect, \u7f51\u7edc\u6062\u590d\uff0c\u68c0\u6d4b\u5b57\u5e55", false, 4, null);
    }

    public void onPageRelease(int n8) {
        this.onPlayerReset();
    }

    public void onPageSelected(g g9, ORPlayerView oRPlayerView, ShorttvModel$UGCVideo shorttvModel$UGCVideo) {
        this.i = g9;
        this.j = oRPlayerView;
        Object object = this.m;
        if (object != null) {
            ((ut.c)object).p(g9);
        }
        if ((object = this.m) != null && g9 != null) {
            g9.addPlayerListener((f)object);
        }
        if (shorttvModel$UGCVideo != null && (object = this.w) != null) {
            int n8 = shorttvModel$UGCVideo.getEp();
            ((ShortTvViewModel)object).c0(n8);
        }
        this.updateShortTvInfo(g9, oRPlayerView, shorttvModel$UGCVideo);
    }

    public void onPlayError(PlayError object, ao.e object2) {
        int n8;
        int n9;
        Intrinsics.h(object, "errorInfo");
        Object object3 = this.m;
        boolean bl = false;
        String string2 = null;
        if (object3 != null) {
            int n10 = 2;
            f$a.r((f)object3, (PlayError)object, null, n10, null);
        }
        object3 = lg.a.a;
        String string3 = this.a;
        Integer n11 = ((PlayError)object).getErrorCode();
        String string4 = ((PlayError)object).getErrorMessage();
        if (object2 != null) {
            string2 = ((ao.e)object2).k();
        }
        object2 = new StringBuilder();
        ((StringBuilder)object2).append(string3);
        ((StringBuilder)object2).append(" --> IPlayerListener --> onPlayError()  errorCode:");
        ((StringBuilder)object2).append(n11);
        ((StringBuilder)object2).append(" errorMessage:");
        ((StringBuilder)object2).append(string4);
        ((StringBuilder)object2).append(" url:");
        ((StringBuilder)object2).append(string2);
        string2 = " --> \u77ed\u64ad\u653e\u5931\u8d25\u4e86";
        ((StringBuilder)object2).append(string2);
        object2 = ((StringBuilder)object2).toString();
        bl = true;
        string3 = "i_media";
        ((a$a)object3).i(string3, (String)object2, bl);
        int n12 = 0;
        this.setLoading(false);
        object2 = ((PlayError)object).getErrorCode();
        if (object2 != null && (n12 = ((Integer)object2).intValue()) == (n9 = 2001) || (object = ((PlayError)object).getErrorCode()) != null && (n8 = ((Integer)object).intValue()) == (n12 = 2002)) {
            this.X();
        }
    }

    public void onPlayErrorChangePayer(TnPlayerType tnPlayerType, ao.e e9) {
        f$a.s(this, tnPlayerType, e9);
    }

    public void onPlayerRelease(ao.e e9) {
        f$a.t(this, e9);
    }

    public void onPlayerReset() {
        long l8;
        a$a a$a = lg.a.a;
        Object object = this.a;
        Object object2 = this.d;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("player- onPlayerReset data: ");
        charSequence.append(object2);
        charSequence = charSequence.toString();
        int n8 = 4;
        object2 = a$a;
        a$a.f(a$a, (String)object, (String)charSequence, false, n8, null);
        object2 = null;
        this.setKeepScreenOn(false);
        this.n = false;
        object = this.e;
        if (object != null) {
            ((ShortTvDetailListFragment)object).P0(false);
        }
        this.D = false;
        this.E = false;
        object = this.m;
        if (object != null) {
            boolean bl = true;
            ((ut.c)object).e(bl, false);
        }
        object2 = this.c.i;
        Intrinsics.g(object2, "ivCover");
        ct.b.d((View)object2);
        object = this.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("onPlayerReset   visible  ");
        ((StringBuilder)object2).append(this);
        charSequence = ((StringBuilder)object2).toString();
        n8 = 4;
        object2 = a$a;
        a$a.f(a$a, (String)object, (String)charSequence, false, n8, null);
        object2 = this.c.k;
        object = "ivPlayStatus";
        Intrinsics.g(object2, (String)object);
        ct.b.b((View)object2);
        object2 = this.i;
        if (object2 != null) {
            object2.removePlayerListener(this);
        }
        if ((object2 = this.m) != null && (object = this.i) != null) {
            object.removePlayerListener((f)object2);
        }
        this.i = null;
        this.j = null;
        this.k = null;
        this.q = l8 = 0L;
        this.d0(l8);
        this.e0(100);
    }

    public void onPrepare(ao.e e9) {
        boolean bl = this.E;
        if (!bl) {
            int n8;
            int n9;
            ShorttvModel$UGCVideo shorttvModel$UGCVideo;
            this.E = bl = true;
            Object object = this.i;
            long l8 = 0L;
            long l9 = object != null ? object.getDuration() : l8;
            this.e0(l9);
            object = this.w;
            if (object != null && (object = ((ShortTvViewModel)object).D()) != null && (object = (ShortTvInnerPlayBean)((LiveData)object).f()) != null && (shorttvModel$UGCVideo = this.d) != null && (n9 = ((ShortTvInnerPlayBean)object).getPosition()) == (n8 = shorttvModel$UGCVideo.getEp())) {
                l9 = ((ShortTvInnerPlayBean)object).getProgress();
                a$a a$a = lg.a.a;
                String string2 = this.a;
                int n10 = this.c.u.getProgress();
                CharSequence charSequence = new StringBuilder();
                charSequence.append("player- onPrepare, duration = ");
                charSequence.append(n10);
                charSequence.append(", progress = ");
                charSequence.append(l9);
                object = "  this = ";
                charSequence.append((String)object);
                charSequence.append(this);
                charSequence = charSequence.toString();
                int n11 = 4;
                a$a.f(a$a, string2, (String)charSequence, false, n11, null);
                n10 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
                if (n10 > 0) {
                    this.q = l9;
                    object = this.i;
                    if (object != null) {
                        object.seekTo(l9);
                    }
                }
                if ((object = this.w) != null) {
                    ((ShortTvViewModel)object).m();
                }
            }
            this.setKeepScreenOn(bl);
        }
    }

    public void onProgress(long l8, ao.e e9) {
        ut.c c9;
        long l9;
        Object object;
        long l10;
        long l11;
        long l12;
        ShortTvVideoItemView shortTvVideoItemView = this;
        int n8 = this.o;
        if (n8 != 0) {
            return;
        }
        Object object2 = this.c.u;
        n8 = ((ProgressBar)object2).getMax();
        long l13 = n8;
        long l14 = l13 - (l12 = 0L);
        long l15 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
        if (l15 <= 0 || (l15 = (l11 = l13 - (l10 = (long)100)) == 0L ? 0 : (l11 < 0L ? -1 : 1)) == false || (object = this.i) == null || (n8 = (int)((l9 = l13 - (l10 = object.getDuration())) == 0L ? 0 : (l9 < 0L ? -1 : 1))) != 0) {
            object2 = shortTvVideoItemView.i;
            l13 = object2 != null ? object2.getDuration() : l12;
            long l16 = l13 - l12;
            l15 = l16 == 0L ? 0 : (l16 < 0L ? -1 : 1);
            if (l15 <= 0) {
                a$a a$a = lg.a.a;
                String string2 = shortTvVideoItemView.a;
                a$a.f(a$a, string2, "onProgress- duration <= 0, return", false, 4, null);
                return;
            }
            shortTvVideoItemView.e0(l13);
        }
        if ((c9 = shortTvVideoItemView.m) != null) {
            int n9 = 2;
            f$a.z(c9, l8, null, n9, null);
        }
        this.d0(l8);
        object2 = null;
        shortTvVideoItemView.setLoading(false);
        n8 = l8 == l12 ? 0 : (l8 < l12 ? -1 : 1);
        if (n8 > 0) {
            int n10;
            object2 = shortTvVideoItemView.c.i;
            String string3 = "ivCover";
            Intrinsics.g(object2, string3);
            n8 = ((View)object2).getVisibility();
            if (n8 == 0 && (object2 = shortTvVideoItemView.i) != null && (n8 = (int)(object2.isPlaying() ? 1 : 0)) == (n10 = 1)) {
                a$a a$a = lg.a.a;
                object = shortTvVideoItemView.a;
                int n11 = 4;
                String string4 = "onProgress-progress>= cover gone";
                Object var16_14 = null;
                a$a.f(a$a, (String)object, string4, false, n11, null);
                object2 = shortTvVideoItemView.c.i;
                Intrinsics.g(object2, string3);
                ct.b.b((View)object2);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public void onRenderFirstFrame() {
        void var5_8;
        Object object = lg.a.a;
        String string2 = this.a;
        Object object2 = this.c.i;
        String string3 = "ivCover";
        Intrinsics.g(object2, string3);
        int bl = ((View)object2).getVisibility();
        boolean bl2 = true;
        if (bl == 0) {
            boolean bl3 = bl2;
        } else {
            boolean bl4 = false;
            object2 = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string4 = "player-   viewBinding.ivCover.isVisible:";
        stringBuilder.append(string4);
        stringBuilder.append((boolean)var5_8);
        stringBuilder.append(" onRenderFirstFrame");
        stringBuilder.append(this);
        object2 = stringBuilder.toString();
        int n8 = 4;
        stringBuilder = null;
        a$a.f((a$a)object, string2, (String)object2, false, n8, null);
        boolean bl5 = this.D;
        if (!bl5) {
            this.D = bl2;
            object = this.m;
            if (object != null) {
                ((ut.c)object).onRenderFirstFrame();
            }
        }
        this.setLoading(false);
        object = this.c.i;
        Intrinsics.g(object, string3);
        ct.b.b((View)object);
    }

    public void onSaveDownload(SubtitleDownloadTable subtitleDownloadTable) {
        com.transsion.subtitle_download.a$a.a(this, subtitleDownloadTable);
    }

    public void onSetDataSource() {
    }

    public void onStateChanged(u object, Lifecycle$Event lifecycle$Event) {
        Object object2 = "source";
        Intrinsics.h(object, (String)object2);
        Intrinsics.h((Object)lifecycle$Event, "event");
        object = ShortTvVideoItemView$a.a;
        int n8 = lifecycle$Event.ordinal();
        Object object3 = object[n8];
        n8 = 1;
        if (object3 != n8) {
            int n9 = 2;
            if (object3 != n9) {
                n8 = 5;
                if (object3 == n8) {
                    object = this.e;
                    if (object != null && (object = ((Fragment)object).getLifecycle()) != null) {
                        ((Lifecycle)object).d(this);
                    }
                    if ((object = this.m) != null) {
                        ((ut.c)object).i();
                    }
                    if ((object = this.i) != null) {
                        object.removePlayerListener(this);
                    }
                }
            } else {
                object = null;
                this.p = false;
                object3 = this.n;
                if (object3 == false && (object = this.e) != null && (object3 = (Object)((Fragment)object).isVisible()) == n8) {
                    object2 = lg.a.a;
                    String string2 = this.a;
                    int n10 = 4;
                    String string3 = "ON_RESUME";
                    a$a.f((a$a)object2, string2, string3, false, n10, null);
                    object = new x(this);
                    this.post((Runnable)object);
                }
                this.U();
            }
        } else {
            this.p = n8;
            object2 = lg.a.a;
            String string4 = this.a;
            int n11 = 4;
            String string5 = "player- onPause";
            a$a.f((a$a)object2, string4, string5, false, n11, null);
            object = this.w;
            if ((object == null || (object = ((ShortTvViewModel)object).N()) == null || (object3 = (Object)object.f((g)(object2 = this.i))) != n8) && (object = this.i) != null) {
                object.pause();
            }
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean bl;
        boolean bl2;
        Intrinsics.h(motionEvent, "event");
        GestureDetector gestureDetector = this.l;
        if (gestureDetector == null || (bl2 = gestureDetector.onTouchEvent(motionEvent)) != (bl = true)) {
            bl = super.onTouchEvent(motionEvent);
        }
        return bl;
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

    public void onUnGzZip(SubtitleDownloadTable subtitleDownloadTable) {
        com.transsion.subtitle_download.a$a.b(this, subtitleDownloadTable);
    }

    public void onVideoPause(ao.e object) {
        a$a a$a = lg.a.a;
        String string2 = this.a;
        int n8 = 4;
        String string3 = "player- onVideoPause";
        a$a.f(a$a, string2, string3, false, n8, null);
        boolean bl = this.n;
        a$a = null;
        if (bl) {
            object = this.c.k;
            string2 = "ivPlayStatus";
            Intrinsics.g(object, string2);
            ((View)object).setVisibility(0);
        }
        if ((object = this.m) != null) {
            int n9 = 1;
            string3 = null;
            f$a.G((f)object, null, n9, null);
        }
        this.setKeepScreenOn(false);
        this.Y();
    }

    public void onVideoSizeChanged(int n8, int n9) {
        Comparable<Integer> comparable = n8;
        Integer n10 = n9;
        this.h0((Integer)comparable, n10);
        a$a a$a = lg.a.a;
        String string2 = this.a;
        comparable = new Comparable<Integer>();
        ((StringBuilder)comparable).append("onVideoSizeChanged ");
        ((StringBuilder)comparable).append(this);
        String string3 = ((StringBuilder)comparable).toString();
        a$a.f(a$a, string2, string3, false, 4, null);
    }

    public void onVideoStart(ao.e object) {
        a$a a$a = lg.a.a;
        String string2 = this.a;
        int n8 = 4;
        String string3 = "player- onVideoStart";
        a$a.f(a$a, string2, string3, false, n8, null);
        this.onPrepare((ao.e)object);
        object = this.m;
        boolean bl = true;
        if (object != null) {
            string2 = null;
            f$a.J((f)object, null, bl ? 1 : 0, null);
        }
        object = this.c.k;
        Intrinsics.g(object, "ivPlayStatus");
        ((View)object).setVisibility(8);
        this.setLoading(false);
        this.setKeepScreenOn(bl);
        this.w();
    }

    public final void reset() {
        long l8;
        Object object = lg.a.a;
        Object object2 = this.a;
        Object object3 = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "playNewMedia data: ";
        stringBuilder.append(string2);
        stringBuilder.append(object3);
        object3 = stringBuilder.toString();
        int n8 = 4;
        stringBuilder = null;
        a$a.f((a$a)object, (String)object2, (String)object3, false, n8, null);
        object = null;
        this.setKeepScreenOn(false);
        this.n = false;
        object2 = this.e;
        if (object2 != null) {
            ((ShortTvDetailListFragment)object2).P0(false);
        }
        this.D = false;
        object2 = this.m;
        if (object2 != null) {
            boolean bl = true;
            ((ut.c)object2).e(bl, false);
        }
        object = this.c.k;
        Intrinsics.g(object, "ivPlayStatus");
        ct.b.b((View)object);
        this.q = l8 = 0L;
        this.d0(l8);
        this.e0(100);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void setData(ShorttvModel$UGCVideo shorttvModel$UGCVideo, ShortTvDetailListFragment shortTvDetailListFragment, Integer n8, boolean bl, String string2, String string3, boolean bl2, boolean bl3) {
        int n9;
        int n10;
        ShortTvVideoItemView shortTvVideoItemView = this;
        ShorttvModel$UGCVideo shorttvModel$UGCVideo2 = shorttvModel$UGCVideo;
        Object object = shortTvDetailListFragment;
        Object object2 = n8;
        Object object3 = string2;
        int n11 = 0;
        int n12 = 1;
        Intrinsics.h(shorttvModel$UGCVideo, "item");
        Intrinsics.h(shortTvDetailListFragment, "fragment");
        Object object4 = lg.a.a;
        Object object5 = this.a;
        Object object6 = shorttvModel$UGCVideo.getBelongToCollection();
        Object object7 = null;
        if (object6 != null) {
            object6 = ((ShorttvModel$UGCVideoCollection)object6).getPosition();
        } else {
            n10 = 0;
            object6 = null;
        }
        Object object8 = new StringBuilder();
        ((StringBuilder)object8).append("setData position:");
        ((StringBuilder)object8).append(object2);
        ((StringBuilder)object8).append("  ep:");
        ((StringBuilder)object8).append(object6);
        ((StringBuilder)object8).append(" item:");
        ((StringBuilder)object8).append(shorttvModel$UGCVideo2);
        ((StringBuilder)object8).append(" ");
        ((StringBuilder)object8).append(shortTvVideoItemView);
        object8 = ((StringBuilder)object8).toString();
        int n13 = 4;
        int n14 = 0;
        Object object9 = null;
        a$a.f((a$a)object4, (String)object5, (String)object8, false, n13, null);
        shortTvVideoItemView.d = shorttvModel$UGCVideo2;
        shortTvVideoItemView.e = object;
        shortTvVideoItemView.f = object6 = Boolean.valueOf(bl);
        shortTvVideoItemView.h = object3;
        shortTvVideoItemView.g = object2;
        object2 = shortTvVideoItemView.c.f.getReferencedIds();
        object6 = shortTvVideoItemView.c.f;
        ((ConstraintHelper)object6).setReferencedIds((int[])object2);
        object2 = shortTvDetailListFragment.getActivity();
        if (object2 != null) {
            shortTvVideoItemView.w = object6 = shortTvVideoItemView.getViewModel((FragmentActivity)object2);
            object6 = new v0((y0)object2);
            shortTvVideoItemView.x = object2 = (xt.a)((v0)object6).a(xt.a.class);
        }
        object2 = shortTvDetailListFragment.getLifecycle();
        ((Lifecycle)object2).a(shortTvVideoItemView);
        if (!bl2) {
            object6 = shortTvVideoItemView.w;
            shortTvVideoItemView.m = object2 = new ut.c((Fragment)object, (ShortTvViewModel)object6);
        }
        if ((object2 = shortTvVideoItemView.m) != null) {
            ((ut.c)object2).l((String)object3);
        }
        if ((object2 = shortTvVideoItemView.m) != null) {
            object3 = string3;
            ((ut.c)object2).k(string3);
        }
        if ((object2 = shortTvVideoItemView.m) != null) {
            object3 = shortTvDetailListFragment.getPageName();
            ((ut.c)object2).r((String)object3);
        }
        if ((object2 = shortTvVideoItemView.d) != null && (n9 = ((ShorttvModel$UGCVideo)object2).isDataNotComplete()) == 0) {
            FragmentActivity fragmentActivity;
            object2 = shortTvVideoItemView.m;
            if (object2 != null) {
                object3 = shortTvVideoItemView.d;
                ((ut.c)object2).s((ShorttvModel$UGCVideo)object3);
            }
            object2 = shortTvVideoItemView.m;
            object3 = "";
            if (object2 != null) {
                object6 = shortTvVideoItemView.w;
                if (object6 == null || (object6 = ((ShortTvViewModel)object6).I()) == null) {
                    object6 = object3;
                }
                ((ut.c)object2).n((String)object6);
            }
            if ((object2 = shortTvVideoItemView.d) != null && (object2 = ((ShorttvModel$UGCVideo)object2).getBelongToCollection()) != null) {
                object2 = ((ShorttvModel$UGCVideoCollection)object2).getPosition();
            } else {
                n9 = 0;
                object2 = null;
            }
            object2 = ShortTvExtKt.n((Integer)object2);
            object6 = new SpannableStringBuilder();
            int n15 = Build.VERSION.SDK_INT;
            int n16 = 29;
            if (n15 >= n16) {
                object8 = this.getContext();
                object9 = ShorttvModel.a;
                n14 = ((ShorttvModel)object9).a();
                n13 = 2;
                object5 = new ImageSpan((Context)object8, n14, n13);
            } else {
                object8 = this.getContext();
                object9 = ShorttvModel.a;
                n14 = ((ShorttvModel)object9).a();
                object5 = new ImageSpan((Context)object8, n14, n12);
            }
            int n17 = 33;
            ((SpannableStringBuilder)object6).setSpan(object5, 0, 0, n17);
            object5 = shortTvVideoItemView.d;
            if (object5 != null) {
                object5 = ((ShorttvModel$UGCVideo)object5).getTitle();
            } else {
                n16 = 0;
                object5 = null;
            }
            object8 = shortTvVideoItemView.d;
            if (object8 != null) {
                n17 = ((ShorttvModel$UGCVideo)object8).videoUGCPosition();
                object8 = n17;
            } else {
                n17 = 0;
                object8 = null;
            }
            object9 = new StringBuilder();
            String string4 = "ShortTV \u2022 ";
            ((StringBuilder)object9).append(string4);
            ((StringBuilder)object9).append((String)object5);
            ((StringBuilder)object9).append(" / EP");
            ((StringBuilder)object9).append(object8);
            object5 = ((StringBuilder)object9).toString();
            ((SpannableStringBuilder)object6).append((CharSequence)object5);
            object5 = shortTvVideoItemView.c.y;
            ((TextView)object5).setText((CharSequence)object6);
            ((TextView)object5).setText((CharSequence)object6);
            object6 = shortTvVideoItemView.d;
            if (object6 != null && (object6 = ((ShorttvModel$UGCVideo)object6).getCreator()) != null && (fragmentActivity = shortTvDetailListFragment.getActivity()) != null) {
                b$a b$a = et.b.a;
                object = shortTvVideoItemView.c.m;
                Intrinsics.g(object, "ivShortCover");
                object5 = ((ShorttvModel$UGCVideoCreator)object6).getAvatar();
                Object object10 = object5 == null ? object3 : object5;
                int n18 = 4088;
                b$a.n(b$a, fragmentActivity, (ImageView)object, (String)object10, 0, 0, false, false, false, false, false, false, 0, n18, null);
                object = shortTvVideoItemView.c.C;
                object3 = ((ShorttvModel$UGCVideoCreator)object6).getNickname();
                ((TextView)object).setText((CharSequence)object3);
            }
            object = shortTvVideoItemView.d;
            Intrinsics.e(object);
            shortTvVideoItemView.T((String)object2, (ShorttvModel$UGCVideo)object);
            int n19 = 30;
            float f9 = 4.2E-44f;
            if (n15 >= n19) {
                int n20;
                object = this.getContext();
                object2 = "null cannot be cast to non-null type android.app.Activity";
                Intrinsics.f(object, (String)object2);
                object = ((Activity)object).getWindow();
                if (object != null && (object2 = ((Window)object).getDecorView().getRootWindowInsets()) != null && (object2 = g2.a((WindowInsets)object2, n20 = o2.a())) != null) {
                    Object object11;
                    n19 = com.blankj.utilcode.util.d.e((Window)object) ? 1 : 0;
                    if (n19 == 0 || (n19 = com.blankj.utilcode.util.d.a()) <= n12) {
                        n12 = 0;
                        object11 = null;
                    }
                    f9 = 16.0f;
                    n19 = com.blankj.utilcode.util.i.e(f9);
                    object3 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
                    object6 = "progressGuideline";
                    if (n12 == 0 && (n12 = androidx.appcompat.widget.v.a((Insets)object2)) > 0) {
                        object11 = shortTvVideoItemView.c.s;
                        Intrinsics.g(object11, (String)object6);
                        object6 = ((View)object11).getLayoutParams();
                        if (object6 == null) {
                            NullPointerException nullPointerException = new NullPointerException((String)object3);
                            throw nullPointerException;
                        }
                        object6 = (ConstraintLayout$b)object6;
                        object3 = this.getLayoutParams();
                        n15 = object3 instanceof ViewGroup.MarginLayoutParams;
                        if (n15 != 0) {
                            object3 = (ViewGroup.MarginLayoutParams)object3;
                        } else {
                            n20 = 0;
                            object3 = null;
                        }
                        if (object3 != null) {
                            n20 = ((ViewGroup.MarginLayoutParams)object3).leftMargin;
                        } else {
                            n20 = 0;
                            object3 = null;
                        }
                        object4 = this.getLayoutParams();
                        n16 = object4 instanceof ViewGroup.MarginLayoutParams;
                        if (n16 != 0) {
                            object4 = (ViewGroup.MarginLayoutParams)object4;
                        } else {
                            n15 = 0;
                            object4 = null;
                        }
                        if (object4 != null) {
                            n15 = ((ViewGroup.MarginLayoutParams)object4).topMargin;
                        } else {
                            n15 = 0;
                            object4 = null;
                        }
                        object5 = this.getLayoutParams();
                        n17 = object5 instanceof ViewGroup.MarginLayoutParams;
                        if (n17 != 0) {
                            object7 = object5;
                            object7 = (ViewGroup.MarginLayoutParams)object5;
                        }
                        if (object7 != null) {
                            n11 = ((ViewGroup.MarginLayoutParams)object7).rightMargin;
                        }
                        n9 = androidx.appcompat.widget.v.a((Insets)object2);
                        n19 = RangesKt.f(n19, n9);
                        ((ViewGroup.MarginLayoutParams)object6).setMargins(n20, n15, n11, n19);
                        ((View)object11).setLayoutParams((ViewGroup.LayoutParams)object6);
                    } else {
                        object2 = shortTvVideoItemView.c.s;
                        Intrinsics.g(object2, (String)object6);
                        object11 = ((View)object2).getLayoutParams();
                        if (object11 == null) {
                            NullPointerException nullPointerException = new NullPointerException((String)object3);
                            throw nullPointerException;
                        }
                        object11 = (ConstraintLayout$b)object11;
                        object3 = this.getLayoutParams();
                        n10 = object3 instanceof ViewGroup.MarginLayoutParams;
                        if (n10 != 0) {
                            object3 = (ViewGroup.MarginLayoutParams)object3;
                        } else {
                            n20 = 0;
                            object3 = null;
                        }
                        if (object3 != null) {
                            n20 = ((ViewGroup.MarginLayoutParams)object3).leftMargin;
                        } else {
                            n20 = 0;
                            object3 = null;
                        }
                        object6 = this.getLayoutParams();
                        n15 = object6 instanceof ViewGroup.MarginLayoutParams;
                        if (n15 != 0) {
                            object6 = (ViewGroup.MarginLayoutParams)object6;
                        } else {
                            n10 = 0;
                            object6 = null;
                        }
                        if (object6 != null) {
                            n10 = ((ViewGroup.MarginLayoutParams)object6).topMargin;
                        } else {
                            n10 = 0;
                            object6 = null;
                        }
                        object4 = this.getLayoutParams();
                        n16 = object4 instanceof ViewGroup.MarginLayoutParams;
                        if (n16 != 0) {
                            object7 = object4;
                            object7 = (ViewGroup.MarginLayoutParams)object4;
                        }
                        if (object7 != null) {
                            n11 = ((ViewGroup.MarginLayoutParams)object7).rightMargin;
                        }
                        ((ViewGroup.MarginLayoutParams)object11).setMargins(n20, n10, n11, n19);
                        ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object11);
                    }
                }
            }
            this.i0(shorttvModel$UGCVideo);
            this.f0();
            this.b0();
            this.c0();
            this.a0();
            this.E();
            return;
        }
        int n21 = shorttvModel$UGCVideo.videoUGCPosition();
        object = shortTvVideoItemView.c.G;
        object2 = StringCompanionObject.a;
        String string5 = ShortTvExtKt.n(n21);
        object2 = new Object[n12];
        object2[0] = string5;
        Object[] objectArray = Arrays.copyOf(object2, n12);
        String string6 = String.format("EP%s", objectArray);
        object2 = "format(...)";
        Intrinsics.g(string6, (String)object2);
        ((TextView)object).setText(string6);
    }

    public void setOnSeekCompleteListener() {
        f$a.K(this);
    }

    public void setPagerLayoutManager(PagerLayoutManager pagerLayoutManager) {
        Intrinsics.h(pagerLayoutManager, "pagerLayoutManager");
        this.k = pagerLayoutManager;
    }

    public final void setVideoUrl(String string2) {
        Intrinsics.h(string2, "url");
    }

    public final void showEpisodeListDialog() {
        ShortTvDetailListFragment shortTvDetailListFragment = this.e;
        Intrinsics.f(shortTvDetailListFragment, "null cannot be cast to non-null type com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment");
        shortTvDetailListFragment.Q0();
    }

    public void updateLockState(ShorttvModel$UGCVideo shorttvModel$UGCVideo) {
    }

    public void updateShortTvInfo(g g9, ORPlayerView object, ShorttvModel$UGCVideo object2) {
        int n8;
        boolean bl;
        a$a a$a = lg.a.a;
        Object object3 = this.a;
        Object object4 = this.g;
        Object object5 = this.d;
        if (object5 != null) {
            object5 = object5.getUgcVideoId();
        } else {
            bl = false;
            object5 = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "updateShortTvInfo:";
        stringBuilder.append(string2);
        stringBuilder.append(object4);
        stringBuilder.append(" ugcVideoId:");
        stringBuilder.append((String)object5);
        object4 = stringBuilder.toString();
        bl = true;
        a$a.u((String)object3, (String)object4, bl);
        object3 = object2 != null ? ((ShorttvModel$UGCVideo)object2).getPlayUrl() : null;
        if (object3 == null) {
            object = this.a;
            object2 = this.g;
            object3 = new StringBuilder();
            object4 = "onPageSelect position:";
            ((StringBuilder)object3).append((String)object4);
            ((StringBuilder)object3).append(object2);
            ((StringBuilder)object3).append(" item is null ");
            object2 = ((StringBuilder)object3).toString();
            a$a.c((String)object, (String)object2, bl);
            if (g9 != null) {
                g9.pause();
            }
            return;
        }
        if (g9 != null) {
            g9.setPlayerListener(this);
        }
        if (object != null) {
            this.v((ORPlayerView)object, null);
            object4 = this.a;
            n8 = 4;
            string2 = null;
            object5 = "addView-----";
            object3 = a$a;
            a$a.f(a$a, (String)object4, (String)object5, false, n8, null);
        }
        object = this.v;
        this.videoStartPrepare((String)object);
        object = ((ShorttvModel$UGCVideo)object2).getPlayUrl();
        if (object != null) {
            object4 = this.a;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("------seekTo url=");
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(" ");
            object2 = ((StringBuilder)object2).toString();
            object5 = new String[]{object2};
            n8 = 4;
            string2 = null;
            object3 = a$a;
            a$a.r(a$a, (String)object4, object5, false, n8, null);
            if (g9 != null) {
                long l8 = 0L;
                g9.seekTo((String)object, l8);
            }
            this.setVideoUrl((String)object);
        }
        if (g9 != null) {
            g9.play();
        }
    }

    public final void videoStartPrepare(String object) {
        Intrinsics.h(object, "pageFrom");
        int n8 = 0;
        this.D = false;
        this.v = object;
        Object object2 = this.m;
        if (object2 != null) {
            ((ut.c)object2).q((String)object);
        }
        if ((object = this.m) != null) {
            object2 = "immersive_play";
            ((ut.c)object).o((String)object2);
        }
        if ((object = this.m) != null) {
            object2 = this.d;
            if (object2 != null) {
                n8 = ((ShorttvModel$UGCVideo)object2).getEp();
                object2 = n8;
            } else {
                n8 = 0;
                object2 = null;
            }
            object2 = String.valueOf(object2);
            ((ut.c)object).m((String)object2);
        }
        if ((object = this.m) != null) {
            ((ut.c)object).g();
        }
        if ((object = this.m) != null) {
            ((ut.c)object).a();
        }
        boolean bl = true;
        this.setLoading(bl);
        object = this.w;
        if (object != null) {
            ((ShortTvViewModel)object).X();
        }
    }
}

