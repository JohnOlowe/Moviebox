/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Insets;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.v;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.core.view.g2;
import androidx.core.view.o2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestListener;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.pager.PagerLayoutManager;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.j;
import com.transsion.baseui.util.m;
import com.transsion.moviedetailapi.bean.FirstFrame;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import com.transsion.player.orplayer.g;
import com.transsion.player.orplayer.global.TnPlayerType;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.ugcvideodetail.R$drawable;
import com.transsion.ugcvideodetail.R$layout;
import com.transsion.ugcvideodetail.R$string;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream;
import com.transsion.ugcvideodetail.dialog.UGCImmVideoSettingDialog;
import com.transsion.ugcvideodetail.dialog.UGCImmVideoSettingDialog$a;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import com.transsion.ugcvideodetail.widget.UGCImmVideoItemView$a;
import com.transsion.ugcvideodetail.widget.UGCImmVideoItemView$b;
import com.transsion.ugcvideodetail.widget.UGCImmVideoItemView$c;
import com.transsion.ugcvideodetail.widget.UGCImmVideoItemView$d;
import com.transsion.ugcvideodetail.widget.UGCImmVideoItemView$e;
import com.transsion.ugcvideodetail.widget.UGCImmVideoItemView$f;
import com.transsion.ugcvideodetail.widget.UGCImmVideoItemView$g;
import com.transsion.wrapperad.R$color;
import com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import lg.a$a;
import mo.c;
import mo.d;
import qv.r;
import sv.b;
import sv.k;
import sv.l;
import sv.o;
import sv.p;
import sv.q;
import tv.a;
import tv.e;
import tv.h;
import tv.i;
import tv.n;
import uh.b$a;

public final class UGCImmVideoItemView
extends ConstraintLayout
implements f,
View.OnClickListener {
    private final int A;
    private int B;
    private boolean C;
    private boolean D;
    private boolean E;
    private long F;
    private long G;
    private boolean H;
    private final Lazy I;
    private int J;
    private final c0 K;
    private boolean L;
    private boolean M;
    private boolean N;
    private final Runnable O;
    private long P;
    private boolean Q;
    private final String a;
    private final r b;
    private UGCImmVideoDetailFragment c;
    private UGCImmVideoDetailViewModel d;
    private com.transsion.ugcvideodetail.hepler.subtitle.a e;
    private UGCDownloadViewModel f;
    private com.transsion.ugcvideodetail.hepler.a g;
    private UGCImmVideo h;
    private String i;
    private String j;
    private String k;
    private g l;
    private ORPlayerView m;
    private PagerLayoutManager n;
    private final Lazy o;
    private final Lazy p;
    private final Lazy q;
    private final Lazy r;
    private final Lazy s;
    private final Lazy t;
    private final int u;
    private boolean v;
    private boolean w;
    private boolean x;
    private final int y;
    private final int z;

    public UGCImmVideoItemView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public UGCImmVideoItemView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public UGCImmVideoItemView(Context object, AttributeSet object2, int n8) {
        int n9;
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        this.a = "UGCImmVideoItemView";
        object = UUID.randomUUID().toString();
        Intrinsics.g(object, "toString(...)");
        this.i = object;
        object = LazyThreadSafetyMode.NONE;
        object2 = new sv.n(this);
        this.o = object2 = LazyKt.a((LazyThreadSafetyMode)((Object)object), (Function0)object2);
        object2 = new o(this);
        this.p = object2 = LazyKt.a((LazyThreadSafetyMode)((Object)object), (Function0)object2);
        object2 = new p(this);
        this.q = object2 = LazyKt.a((LazyThreadSafetyMode)((Object)object), (Function0)object2);
        object2 = new q(this);
        this.r = object2 = LazyKt.a((LazyThreadSafetyMode)((Object)object), (Function0)object2);
        object2 = new b(this);
        this.s = object2 = LazyKt.a((LazyThreadSafetyMode)((Object)object), (Function0)object2);
        object2 = new sv.c(this);
        object = LazyKt.a((LazyThreadSafetyMode)((Object)object), (Function0)object2);
        this.t = object;
        this.u = n9 = com.blankj.utilcode.util.y.e();
        this.y = n9 = 1;
        this.z = 2;
        this.A = 3;
        this.B = n9;
        object = new sv.d();
        object = LazyKt.b((Function0)object);
        this.I = object;
        object = this.getContext();
        int n10 = R$layout.view_ugc_imm_video_detail_item;
        View.inflate((Context)object, n10, this);
        object = qv.r.a(this);
        Intrinsics.g(object, "bind(...)");
        this.b = object;
        ((r)object).D.setOnClickListener(this);
        ((r)object).C.setOnClickListener(this);
        ((r)object).z.setOnClickListener(this);
        ((r)object).o.setOnClickListener(this);
        ((r)object).k.setOnClickListener(this);
        ((r)object).q.setOnClickListener(this);
        ((r)object).H.setOnClickListener(this);
        ((r)object).p.setOnClickListener(this);
        ((r)object).r.setOnClickListener(this);
        ((r)object).s.setOnClickListener(this);
        object = ((r)object).J;
        Intrinsics.g(object, "vTopStatus");
        jg.c.e((View)object);
        this.getGestureDelegate().i();
        this.D();
        this.J = -1;
        object = new sv.e(this);
        this.K = object;
        object = new sv.f(this);
        this.O = object;
    }

    private static final e A(UGCImmVideoItemView uGCImmVideoItemView) {
        UGCImmVideoItemView$b uGCImmVideoItemView$b = new UGCImmVideoItemView$b(uGCImmVideoItemView);
        e e9 = new e(uGCImmVideoItemView$b);
        return e9;
    }

    private static final tv.g B(UGCImmVideoItemView object) {
        UGCImmVideoItemView$c uGCImmVideoItemView$c = new UGCImmVideoItemView$c((UGCImmVideoItemView)object);
        object = ((UGCImmVideoItemView)object).getReportDelegate();
        tv.g g9 = new tv.g(uGCImmVideoItemView$c, (i)object);
        return g9;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void C(UGCVideo object) {
        int n8;
        int n9;
        int n10;
        block9: {
            block7: {
                int n11;
                block8: {
                    int n12;
                    n10 = ((UGCVideo)object).isCollection();
                    n9 = 0;
                    if (n10 != 0) break block7;
                    Integer n13 = ((UGCVideo)object).getDownloadStyle();
                    n8 = 1;
                    if (n13 == null) break block8;
                    if ((object = ((UGCVideo)object).getDownloadStyle()) == null || (n12 = ((Integer)object).intValue()) != n8) break block7;
                    break block9;
                }
                object = this.h;
                if (object != null && (object = ((UGCImmVideo)object).getPlayInfo()) != null && (object = ((UGCVideoPlayInfo)object).getResources()) != null) {
                    n11 = object.size();
                } else {
                    n11 = 0;
                    object = null;
                }
                if (n11 <= n8) break block9;
            }
            n8 = 0;
        }
        this.x = n8;
        if (n8 == 0) {
            this.setDownloadLoadingIconVisibility(false);
            object = this.b.k;
            n10 = R$drawable.ugc_imm_video_ic_download;
            ((AppCompatImageView)object).setImageResource(n10);
            return;
        }
        object = this.h;
        if (object != null) {
            n9 = ((UGCImmVideo)object).getDownloadStatus();
        }
        this.V(n9);
    }

    private final void D() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 30;
        if (n8 >= n9) {
            sv.g g9 = new sv.g(this);
            this.post(g9);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final void E(UGCImmVideoItemView object) {
        int n8;
        float f9;
        ViewGroup.LayoutParams layoutParams;
        int n9;
        Object object2 = ((View)object).getContext();
        Object object3 = "null cannot be cast to non-null type android.app.Activity";
        Intrinsics.f(object2, (String)object3);
        object2 = ((Activity)object2).getWindow();
        if (object2 == null) return;
        object3 = ((Window)object2).getDecorView().getRootWindowInsets();
        if (object3 == null) return;
        int n10 = o2.a();
        if ((object3 = g2.a((WindowInsets)object3, n10)) == null) return;
        int n11 = com.blankj.utilcode.util.d.e((Window)object2);
        n10 = 0;
        if (n11 == 0 || (n11 = com.blankj.utilcode.util.d.a()) <= (n9 = 1)) {
            n9 = 0;
            layoutParams = null;
        }
        float f10 = 24.0f;
        n11 = a0.a(f10);
        int n12 = Build.VERSION.SDK_INT;
        int n13 = 35;
        if (n12 >= n13) {
            f9 = 20.0f;
            n12 = a0.a(f9);
            n13 = androidx.appcompat.widget.v.a((Insets)object3);
            n13 = RangesKt.f(n11, n13);
            n12 += n13;
        } else {
            n12 = androidx.appcompat.widget.v.a((Insets)object3);
            n12 = RangesKt.f(n11, n12);
        }
        Object object4 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
        String string2 = "progressUgcImmGuideline";
        Object object5 = null;
        if (n9 == 0 && (n8 = androidx.appcompat.widget.v.a((Insets)object3)) > 0) {
            object2 = ((UGCImmVideoItemView)object).b.w;
            Intrinsics.g(object2, string2);
            object3 = ((View)object2).getLayoutParams();
            if (object3 == null) {
                object = new NullPointerException((String)object4);
                throw object;
            }
            object3 = (ConstraintLayout$b)object3;
            layoutParams = ((View)object).getLayoutParams();
            n13 = layoutParams instanceof ViewGroup.MarginLayoutParams;
            if (n13 != 0) {
                layoutParams = (ViewGroup.MarginLayoutParams)layoutParams;
            } else {
                n9 = 0;
                layoutParams = null;
            }
            if (layoutParams != null) {
                n9 = ((ViewGroup.MarginLayoutParams)layoutParams).leftMargin;
            } else {
                n9 = 0;
                layoutParams = null;
            }
            object4 = ((View)object).getLayoutParams();
            boolean bl = object4 instanceof ViewGroup.MarginLayoutParams;
            if (bl) {
                object4 = (ViewGroup.MarginLayoutParams)object4;
            } else {
                n13 = 0;
                object4 = null;
            }
            if (object4 != null) {
                n13 = ((ViewGroup.MarginLayoutParams)object4).topMargin;
            } else {
                n13 = 0;
                object4 = null;
            }
            object = ((View)object).getLayoutParams();
            bl = object instanceof ViewGroup.MarginLayoutParams;
            if (bl) {
                object5 = object;
                object5 = (ViewGroup.MarginLayoutParams)object;
            }
            if (object5 != null) {
                n10 = ((ViewGroup.MarginLayoutParams)object5).rightMargin;
            }
            ((ViewGroup.MarginLayoutParams)object3).setMargins(n9, n13, n10, n12);
            ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object3);
            return;
        }
        object3 = ((UGCImmVideoItemView)object).b.w;
        Intrinsics.g(object3, string2);
        layoutParams = ((View)object3).getLayoutParams();
        if (layoutParams == null) {
            object = new NullPointerException((String)object4);
            throw object;
        }
        layoutParams = (ConstraintLayout$b)layoutParams;
        ViewGroup.LayoutParams layoutParams2 = ((View)object).getLayoutParams();
        n13 = layoutParams2 instanceof ViewGroup.MarginLayoutParams;
        if (n13 != 0) {
            layoutParams2 = (ViewGroup.MarginLayoutParams)layoutParams2;
        } else {
            n12 = 0;
            layoutParams2 = null;
            f9 = 0.0f;
        }
        if (layoutParams2 != null) {
            n12 = ((ViewGroup.MarginLayoutParams)layoutParams2).leftMargin;
        } else {
            n12 = 0;
            layoutParams2 = null;
            f9 = 0.0f;
        }
        object4 = ((View)object).getLayoutParams();
        boolean bl = object4 instanceof ViewGroup.MarginLayoutParams;
        if (bl) {
            object4 = (ViewGroup.MarginLayoutParams)object4;
        } else {
            n13 = 0;
            object4 = null;
        }
        if (object4 != null) {
            n13 = ((ViewGroup.MarginLayoutParams)object4).topMargin;
        } else {
            n13 = 0;
            object4 = null;
        }
        object = ((View)object).getLayoutParams();
        bl = object instanceof ViewGroup.MarginLayoutParams;
        if (bl) {
            object5 = object;
            object5 = (ViewGroup.MarginLayoutParams)object;
        }
        if (object5 != null) {
            n10 = ((ViewGroup.MarginLayoutParams)object5).rightMargin;
        }
        ((ViewGroup.MarginLayoutParams)layoutParams).setMargins(n12, n13, n10, n11);
        ((View)object3).setLayoutParams(layoutParams);
    }

    private static final ILoginApi F() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private final void G(int n8) {
        block12: {
            Integer n9;
            int n10;
            String string2;
            Object object;
            Object object2;
            int n11;
            Object object3;
            block13: {
                boolean bl;
                block11: {
                    object3 = this.h;
                    if (object3 == null || (object3 = ((UGCImmVideo)object3).getPlayInfo()) == null) break block12;
                    object3 = ((Iterable)((UGCVideoPlayInfo)object3).getResources()).iterator();
                    do {
                        bl = object3.hasNext();
                        n10 = 0;
                        n9 = null;
                        if (!bl) break block11;
                        object2 = object = object3.next();
                    } while ((n11 = Intrinsics.c(object2 = ((UGCVideoPlayStream)object).getResolutions(), string2 = String.valueOf(n8))) == 0);
                    break block13;
                }
                bl = false;
                object = null;
            }
            object = (UGCVideoPlayStream)object;
            if (object == null) {
                return;
            }
            string2 = ((UGCVideoPlayStream)object).getUrl();
            Object object4 = ((UGCVideoPlayStream)object).getUrl();
            object2 = this.h;
            boolean bl = false;
            int n12 = object2 != null && (object2 = ((UGCImmVideo)object2).getUgcVideo()) != null ? (n11 = ((UGCVideo)object2).videoUGCPosition()) : 0;
            int n13 = 24;
            int n14 = 0;
            object2 = object3;
            object3 = new ao.e(string2, (String)object4, n12, null, null, n13, null);
            object2 = this.l;
            boolean bl2 = object2 instanceof lo.f;
            if (bl2) {
                object2 = (lo.f)object2;
            } else {
                n11 = 0;
                object2 = null;
            }
            if (object2 != null && (object2 = object2.a()) != null) {
                string2 = ((ao.e)object3).e();
                bl = object2.containsKey(string2);
            }
            object2 = lg.a.a;
            string2 = this.a;
            object4 = this.h;
            if (object4 != null && (object4 = ((UGCImmVideo)object4).getUgcVideo()) != null) {
                n10 = ((UGCVideo)object4).videoUGCPosition();
                n9 = n10;
            }
            object = ((UGCVideoPlayStream)object).getUrl();
            object4 = new StringBuilder();
            ((StringBuilder)object4).append("resolution play, resolution:");
            ((StringBuilder)object4).append(n8);
            ((StringBuilder)object4).append(", EP:");
            ((StringBuilder)object4).append(n9);
            ((StringBuilder)object4).append(", inList:");
            ((StringBuilder)object4).append(bl);
            ((StringBuilder)object4).append(", url:");
            ((StringBuilder)object4).append((String)object);
            object4 = ((StringBuilder)object4).toString();
            n14 = 4;
            n12 = 0;
            a$a.f((a$a)object2, string2, (String)object4, false, n14, null);
            g g9 = this.l;
            long l8 = g9 != null ? g9.getCurrentPosition() : 0L;
            if (!bl) {
                g9 = this.l;
                if (g9 != null) {
                    g9.addDataSource((ao.e)object3);
                }
                if ((g9 = this.l) != null) {
                    g9.prepare();
                }
            }
            if ((g9 = this.l) != null) {
                if ((object3 = ((ao.e)object3).e()) == null) {
                    object3 = "";
                }
                g9.seekTo((String)object3, l8);
            }
        }
    }

    private final void H() {
        this.getPlayerDelegate().e();
    }

    private static final h I(UGCImmVideoItemView uGCImmVideoItemView) {
        UGCImmVideoItemView$d uGCImmVideoItemView$d = new UGCImmVideoItemView$d(uGCImmVideoItemView);
        h h9 = new h(uGCImmVideoItemView$d);
        return h9;
    }

    private static final i J(UGCImmVideoItemView uGCImmVideoItemView) {
        UGCImmVideoItemView$e uGCImmVideoItemView$e = new UGCImmVideoItemView$e(uGCImmVideoItemView);
        i i8 = new i(uGCImmVideoItemView$e);
        return i8;
    }

    private static final void K(UGCVideo object, UGCImmVideoItemView object2, BaseQuickAdapter object3, View view, int n8) {
        Object object4;
        Object object5 = "<unused var>";
        Intrinsics.h(object3, (String)object5);
        Intrinsics.h(view, (String)object5);
        object3 = ((UGCVideo)object).getFilteredHashTags();
        view = null;
        object3 = object3 != null ? (UGCVideoHashTag)CollectionsKt.l0((List)object3, n8) : null;
        object5 = ((UGCImmVideoItemView)object2).getReportDelegate();
        Object object6 = ((UGCImmVideoItemView)object2).d;
        if (object6 != null) {
            boolean bl = ((UGCImmVideoDetailViewModel)object6).Y0();
            object4 = object6 = Boolean.valueOf(bl);
        } else {
            object4 = null;
        }
        Object object7 = object3 != null ? (object6 = ((UGCVideoHashTag)object3).getTag()) : null;
        Integer n9 = n8;
        ((i)object5).a("hash_tag", (UGCVideo)object, (Boolean)object4, (String)object7, n9);
        object3 = TheRouter.c("/home/hashtag").I("titleHashTag", (Parcelable)object3);
        object = ((UGCVideo)object).getUgcVideoId();
        object = ((Navigator)object3).K("UGCVideoId", (String)object);
        object2 = ((View)object2).getContext();
        Navigator.x((Navigator)object, (Context)object2, null, 2, null);
    }

    private final void L() {
        long l8 = System.currentTimeMillis();
        long l9 = this.P;
        long l10 = 3500L;
        long l11 = (l9 = l8 - l9) - l10;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 > 0) {
            this.P = l8;
            b$a b$a = uh.b.a;
            int n8 = com.tn.lib.widget.R$string.no_network_toast;
            b$a.d(n8);
        }
    }

    private final void M() {
        boolean bl;
        boolean bl2;
        Object object = this.c;
        if (object != null && (bl2 = ((Fragment)object).isAdded()) == (bl = true) && (object = this.c) != null && (object = ((Fragment)object).getChildFragmentManager()) != null) {
            Object object2 = Result.Companion;
            object2 = UGCImmVideoSettingDialog.l;
            object2 = ((UGCImmVideoSettingDialog$a)object2).a();
            Object object3 = new sv.a(this);
            ((UGCImmVideoSettingDialog)object2).u0((Function1)object3);
            object3 = new sv.i(this);
            ((UGCImmVideoSettingDialog)object2).t0((Function1)object3);
            object3 = new sv.j(this);
            ((UGCImmVideoSettingDialog)object2).v0((Function1)object3);
            object3 = new k(this);
            ((UGCImmVideoSettingDialog)object2).s0((Function0)object3);
            object3 = new l(this);
            ((UGCImmVideoSettingDialog)object2).r0((Function1)object3);
            object3 = "UGCImmVideoSettingDialog";
            try {
                ((BaseDialog)object2).show((FragmentManager)object, (String)object3);
                object = Result.constructor-impl(object2);
            }
            catch (Throwable throwable) {
                object2 = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable));
            }
            Result.box-impl(object);
        }
    }

    private static final Unit N(UGCImmVideoItemView object, float f9) {
        Object object2 = ((UGCImmVideoItemView)object).d;
        if (object2 != null) {
            ((UGCImmVideoDetailViewModel)object2).e1(f9);
        }
        if ((object2 = ((UGCImmVideoItemView)object).l) != null) {
            object2.setSpeed(f9);
        }
        a$a a$a = lg.a.a;
        String string2 = ((UGCImmVideoItemView)object).a;
        object = new StringBuilder();
        ((StringBuilder)object).append("setSpeed speed:");
        ((StringBuilder)object).append(f9);
        String string3 = ((StringBuilder)object).toString();
        a$a.f(a$a, string2, string3, false, 4, null);
        return Unit.a;
    }

    private static final Unit O(UGCImmVideoItemView uGCImmVideoItemView, int n8) {
        a$a a$a = lg.a.a;
        String string2 = uGCImmVideoItemView.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("resolution change:");
        charSequence.append(n8);
        charSequence = charSequence.toString();
        a$a.f(a$a, string2, (String)charSequence, false, 4, null);
        uGCImmVideoItemView.G(n8);
        return Unit.a;
    }

    private static final Unit P(UGCImmVideoItemView uGCImmVideoItemView, eu.a a9) {
        Intrinsics.h(a9, "subtitle");
        a$a a$a = lg.a.a;
        String string2 = uGCImmVideoItemView.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("subtitle change:");
        stringBuilder.append(a9);
        String string3 = stringBuilder.toString();
        a$a.f(a$a, string2, string3, false, 4, null);
        uGCImmVideoItemView.getSubtitleDelegate().o(a9);
        return Unit.a;
    }

    private static final Unit Q(UGCImmVideoItemView uGCImmVideoItemView) {
        uGCImmVideoItemView.Q = true;
        sv.h h9 = new sv.h(uGCImmVideoItemView);
        uGCImmVideoItemView.post(h9);
        uGCImmVideoItemView.setControlVisible(false);
        return Unit.a;
    }

    private static final void R(UGCImmVideoItemView object) {
        object = ((UGCImmVideoItemView)object).c;
        if (object != null) {
            object = ImmersionBar.with((Fragment)object);
            BarHide barHide = BarHide.FLAG_HIDE_BAR;
            object = ((ImmersionBar)object).hideBar(barHide);
            ((ImmersionBar)object).init();
        }
    }

    private static final Unit S(UGCImmVideoItemView object, boolean bl) {
        g g9 = ((UGCImmVideoItemView)object).l;
        if (g9 != null) {
            boolean bl2 = bl ^ true;
            g9.setLooping(bl2);
        }
        a$a a$a = lg.a.a;
        String string2 = ((UGCImmVideoItemView)object).a;
        object = new StringBuilder();
        ((StringBuilder)object).append("autoplay change:");
        ((StringBuilder)object).append(bl);
        String string3 = ((StringBuilder)object).toString();
        a$a.f(a$a, string2, string3, false, 4, null);
        return Unit.a;
    }

    /*
     * WARNING - void declaration
     */
    private static final void T(UGCImmVideoItemView object, Pair object2) {
        boolean bl;
        boolean n8 = false;
        Object object3 = null;
        Object object4 = object2 != null ? (String)((Pair)object2).getFirst() : null;
        Object object5 = ((UGCImmVideoItemView)object).h;
        if (object5 != null && (object5 = ((UGCImmVideo)object5).getUgcVideo()) != null && (object5 = ((UGCVideo)object5).getCreator()) != null) {
            object3 = ((UGCVideoCreator)object5).getUid();
        }
        if (!(bl = Intrinsics.c(object4, object3))) {
            return;
        }
        boolean bl2 = ((UGCImmVideoItemView)object).H;
        if (bl2) {
            ((UGCImmVideoItemView)object).H = false;
            object4 = ((UGCImmVideoItemView)object).b.u;
            object5 = "pbUgcImmSubscribeLoading";
            Intrinsics.g(object4, (String)object5);
            jg.c.g((View)object4);
        }
        object4 = "ivUgcImmSubscribe";
        if (object2 != null) {
            object5 = (Boolean)((Pair)object2).getSecond();
            boolean bl3 = (Boolean)object5;
            if (bl3) {
                object5 = ((UGCImmVideoItemView)object).b.p;
                Intrinsics.g(object5, (String)object4);
                jg.c.g((View)object5);
            }
            if ((object4 = ((UGCImmVideoItemView)object).h) != null && (object4 = ((UGCImmVideo)object4).getUgcVideo()) != null && (object4 = ((UGCVideo)object4).getCreator()) != null) {
                object5 = (Boolean)((Pair)object2).getSecond();
                ((UGCVideoCreator)object4).setHasSubscribe((Boolean)object5);
            }
            if (bl2) {
                void var2_8;
                object3 = (Boolean)((Pair)object2).getSecond();
                boolean bl4 = (Boolean)object3;
                if (bl4) {
                    int n9 = com.transsion.baseui.R$string.ugc_video_detail_followed;
                } else {
                    int n10 = com.transsion.baseui.R$string.ugc_video_detail_unfollowed;
                }
                com.transsion.baseui.util.m.c((int)var2_8);
                object = ((UGCImmVideoItemView)object).h;
                if (object != null && (object = ((UGCImmVideo)object).getUgcVideo()) != null && (object = ((UGCVideo)object).getCreator()) != null && (object = ((UGCVideoCreator)object).getUid()) != null) {
                    boolean bl5 = (Boolean)((Pair)object2).getSecond();
                    object3 = new ov.d((String)object, bl5);
                    object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
                    object2 = ov.d.class.getName();
                    object4 = "getName(...)";
                    Intrinsics.g(object2, (String)object4);
                    long l8 = 0L;
                    ((FlowEventBus)object).postEvent((String)object2, object3, l8);
                }
            }
        } else if (bl2) {
            object = ((UGCImmVideoItemView)object).b.p;
            Intrinsics.g(object, (String)object4);
            jg.c.k((View)object);
        }
    }

    private static final n U(UGCImmVideoItemView uGCImmVideoItemView) {
        UGCImmVideoItemView$g uGCImmVideoItemView$g = new UGCImmVideoItemView$g(uGCImmVideoItemView);
        n n8 = new n(uGCImmVideoItemView$g);
        return n8;
    }

    private final void V(int n8) {
        int n9 = 0;
        switch (n8) {
            default: {
                this.B = n8 = this.y;
                this.setDownloadLoadingIconVisibility(false);
                AppCompatImageView appCompatImageView = this.b.k;
                n9 = R$drawable.ugc_imm_video_ic_download;
                appCompatImageView.setImageResource(n9);
                break;
            }
            case 5: {
                this.B = n8 = this.A;
                this.setDownloadLoadingIconVisibility(false);
                AppCompatImageView appCompatImageView = this.b.k;
                n9 = R$drawable.ugc_imm_video_ic_downloaded;
                appCompatImageView.setImageResource(n9);
                break;
            }
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 6: {
                this.B = n8 = this.z;
                n8 = 1;
                this.setDownloadLoadingIconVisibility(n8 != 0);
            }
        }
    }

    private final void W(long l8) {
        this.getPlayerDelegate().g(l8);
    }

    private final void X(long l8) {
        this.getPlayerDelegate().h(l8);
    }

    private final void Y(Integer object, Integer object2) {
        int n8;
        if (object != null && object2 != null && (n8 = ((Integer)object).intValue()) != 0) {
            int n9;
            n8 = this.u;
            int n10 = (Integer)object;
            if (n10 > (n9 = ((Integer)object2).intValue())) {
                float f9 = com.blankj.utilcode.util.y.c();
                n9 = 1041194025;
                float f10 = 0.14f;
                n10 = (int)(f9 *= f10);
            } else {
                n10 = 0;
                float f11 = 0.0f;
            }
            FrameLayout frameLayout = this.b.d;
            Intrinsics.g(frameLayout, "flUgcImmContainer");
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            String string2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
            if (layoutParams != null) {
                layoutParams = (ConstraintLayout$b)layoutParams;
                int n11 = (Integer)object2;
                int n12 = this.u;
                n11 *= n12;
                int n13 = (Integer)object;
                n11 /= n13;
                n13 = ((ViewGroup.MarginLayoutParams)layoutParams).width;
                if (n8 != n13 || n11 != (n13 = ((ViewGroup.MarginLayoutParams)layoutParams).height)) {
                    ((ViewGroup.MarginLayoutParams)layoutParams).width = n8;
                    ((ViewGroup.MarginLayoutParams)layoutParams).height = n11;
                    a$a a$a = lg.a.a;
                    String string3 = this.a;
                    object = new StringBuilder();
                    ((StringBuilder)object).append("=====> updateSurface, w:");
                    ((StringBuilder)object).append(n8);
                    String string4 = ", h:";
                    ((StringBuilder)object).append(string4);
                    ((StringBuilder)object).append(n11);
                    String string5 = ((StringBuilder)object).toString();
                    int n14 = 4;
                    a$a.v(a$a, string3, string5, false, n14, null);
                }
                ((ViewGroup.MarginLayoutParams)layoutParams).bottomMargin = n10;
                frameLayout.setLayoutParams(layoutParams);
                object = this.b.j;
                Intrinsics.g(object, "ivUgcImmCover");
                object2 = ((View)object).getLayoutParams();
                if (object2 != null) {
                    object2 = (ConstraintLayout$b)object2;
                    ((ViewGroup.MarginLayoutParams)object2).bottomMargin = n10;
                    ((View)object).setLayoutParams((ViewGroup.LayoutParams)object2);
                    return;
                }
                object = new NullPointerException(string2);
                throw object;
            }
            object = new NullPointerException(string2);
            throw object;
        }
    }

    public static final /* synthetic */ UGCImmVideo access$getData$p(UGCImmVideoItemView uGCImmVideoItemView) {
        return uGCImmVideoItemView.h;
    }

    public static final /* synthetic */ UGCImmVideoDetailViewModel access$getDetailViewModel$p(UGCImmVideoItemView uGCImmVideoItemView) {
        return uGCImmVideoItemView.d;
    }

    public static final /* synthetic */ com.transsion.ugcvideodetail.hepler.a access$getDotLayer$p(UGCImmVideoItemView uGCImmVideoItemView) {
        return uGCImmVideoItemView.g;
    }

    public static final /* synthetic */ UGCDownloadViewModel access$getDownloadViewModel$p(UGCImmVideoItemView uGCImmVideoItemView) {
        return uGCImmVideoItemView.f;
    }

    public static final /* synthetic */ UGCImmVideoDetailFragment access$getFragment$p(UGCImmVideoItemView uGCImmVideoItemView) {
        return uGCImmVideoItemView.c;
    }

    public static final /* synthetic */ ILoginApi access$getLoginApi(UGCImmVideoItemView uGCImmVideoItemView) {
        return uGCImmVideoItemView.getLoginApi();
    }

    public static final /* synthetic */ g access$getOrPlayer$p(UGCImmVideoItemView uGCImmVideoItemView) {
        return uGCImmVideoItemView.l;
    }

    public static final /* synthetic */ PagerLayoutManager access$getPagerLayoutManager$p(UGCImmVideoItemView uGCImmVideoItemView) {
        return uGCImmVideoItemView.n;
    }

    public static final /* synthetic */ String access$getPreviousPageVideoId$p(UGCImmVideoItemView uGCImmVideoItemView) {
        return uGCImmVideoItemView.k;
    }

    public static final /* synthetic */ String access$getPreviousTrackId$p(UGCImmVideoItemView uGCImmVideoItemView) {
        return uGCImmVideoItemView.j;
    }

    public static final /* synthetic */ int access$getScreenWidth$p(UGCImmVideoItemView uGCImmVideoItemView) {
        return uGCImmVideoItemView.u;
    }

    public static final /* synthetic */ n access$getSubtitleDelegate(UGCImmVideoItemView uGCImmVideoItemView) {
        return uGCImmVideoItemView.getSubtitleDelegate();
    }

    public static final /* synthetic */ com.transsion.ugcvideodetail.hepler.subtitle.a access$getSubtitleViewModel$p(UGCImmVideoItemView uGCImmVideoItemView) {
        return uGCImmVideoItemView.e;
    }

    public static final /* synthetic */ String access$getTAG$p(UGCImmVideoItemView uGCImmVideoItemView) {
        return uGCImmVideoItemView.a;
    }

    public static final /* synthetic */ String access$getTrackId$p(UGCImmVideoItemView uGCImmVideoItemView) {
        return uGCImmVideoItemView.i;
    }

    public static final /* synthetic */ r access$getViewBinding$p(UGCImmVideoItemView uGCImmVideoItemView) {
        return uGCImmVideoItemView.b;
    }

    public static final /* synthetic */ boolean access$isDownloadImmediately$p(UGCImmVideoItemView uGCImmVideoItemView) {
        return uGCImmVideoItemView.x;
    }

    public static final /* synthetic */ boolean access$isLoading$p(UGCImmVideoItemView uGCImmVideoItemView) {
        return uGCImmVideoItemView.L;
    }

    public static final /* synthetic */ void access$playVideo(UGCImmVideoItemView uGCImmVideoItemView) {
        uGCImmVideoItemView.H();
    }

    public static final /* synthetic */ void access$setClickPause$p(UGCImmVideoItemView uGCImmVideoItemView, boolean bl) {
        uGCImmVideoItemView.v = bl;
    }

    public static final /* synthetic */ void access$setControlVisible(UGCImmVideoItemView uGCImmVideoItemView, boolean bl) {
        uGCImmVideoItemView.setControlVisible(bl);
    }

    public static final /* synthetic */ void access$setDownloadLoadingIconVisibility(UGCImmVideoItemView uGCImmVideoItemView, boolean bl) {
        uGCImmVideoItemView.setDownloadLoadingIconVisibility(bl);
    }

    public static final /* synthetic */ void access$setSubscriptionInitiatedByThisView$p(UGCImmVideoItemView uGCImmVideoItemView, boolean bl) {
        uGCImmVideoItemView.H = bl;
    }

    public static final /* synthetic */ void access$showSettingDialog(UGCImmVideoItemView uGCImmVideoItemView) {
        uGCImmVideoItemView.M();
    }

    public static final /* synthetic */ void access$updateProgress(UGCImmVideoItemView uGCImmVideoItemView, long l8) {
        uGCImmVideoItemView.W(l8);
    }

    private final a getActionDelegate() {
        return (a)this.r.getValue();
    }

    private final e getDownloadDelegate() {
        return (e)this.p.getValue();
    }

    private final tv.g getGestureDelegate() {
        return (tv.g)this.t.getValue();
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi)this.I.getValue();
    }

    private final h getPlayerDelegate() {
        return (h)this.q.getValue();
    }

    private final i getReportDelegate() {
        return (i)this.o.getValue();
    }

    private final n getSubtitleDelegate() {
        return (n)this.s.getValue();
    }

    public static /* synthetic */ Unit h(UGCImmVideoItemView uGCImmVideoItemView, eu.a a9) {
        return UGCImmVideoItemView.P(uGCImmVideoItemView, a9);
    }

    public static /* synthetic */ Unit i(UGCImmVideoItemView uGCImmVideoItemView, boolean bl) {
        return UGCImmVideoItemView.S(uGCImmVideoItemView, bl);
    }

    public static /* synthetic */ void j(UGCImmVideoItemView uGCImmVideoItemView) {
        UGCImmVideoItemView.z(uGCImmVideoItemView);
    }

    public static /* synthetic */ tv.g k(UGCImmVideoItemView uGCImmVideoItemView) {
        return UGCImmVideoItemView.B(uGCImmVideoItemView);
    }

    public static /* synthetic */ void l(UGCImmVideoItemView uGCImmVideoItemView, Pair pair) {
        UGCImmVideoItemView.T(uGCImmVideoItemView, pair);
    }

    public static /* synthetic */ e m(UGCImmVideoItemView uGCImmVideoItemView) {
        return UGCImmVideoItemView.A(uGCImmVideoItemView);
    }

    public static /* synthetic */ ILoginApi n() {
        return UGCImmVideoItemView.F();
    }

    public static /* synthetic */ Unit o(UGCImmVideoItemView uGCImmVideoItemView) {
        return UGCImmVideoItemView.Q(uGCImmVideoItemView);
    }

    public static /* synthetic */ void p(UGCImmVideoItemView uGCImmVideoItemView) {
        UGCImmVideoItemView.E(uGCImmVideoItemView);
    }

    public static /* synthetic */ h q(UGCImmVideoItemView uGCImmVideoItemView) {
        return UGCImmVideoItemView.I(uGCImmVideoItemView);
    }

    public static /* synthetic */ a r(UGCImmVideoItemView uGCImmVideoItemView) {
        return UGCImmVideoItemView.y(uGCImmVideoItemView);
    }

    public static /* synthetic */ void s(UGCVideo uGCVideo, UGCImmVideoItemView uGCImmVideoItemView, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCImmVideoItemView.K(uGCVideo, uGCImmVideoItemView, baseQuickAdapter, view, n8);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void setContent(UGCImmVideo var1_1) {
        block59: {
            block58: {
                block61: {
                    block57: {
                        block56: {
                            block55: {
                                block54: {
                                    block60: {
                                        var2_2 = this;
                                        var3_3 = 2;
                                        var4_4 = 0;
                                        var5_5 = null;
                                        var6_6 = 1;
                                        var7_7 = var1_1.getUgcVideo();
                                        if (var7_7 == null) {
                                            return;
                                        }
                                        var8_8 = var7_7.getCreator();
                                        var9_9 = "";
                                        if (var8_8 != null) {
                                            var10_10 = ej.f.a;
                                            var11_11 = this.getContext();
                                            var12_12 = "getContext(...)";
                                            Intrinsics.g(var11_11, (String)var12_12);
                                            var10_10 = var10_10.m((Context)var11_11);
                                            var11_11 = var8_8.getAvatar();
                                            if (var11_11 == null) {
                                                var11_11 = var9_9;
                                            }
                                            var10_10 = var10_10.g((String)var11_11);
                                            var13_13 = R$color.white_20;
                                            var10_10 = var10_10.i(var13_13);
                                            var11_11 = var2_2.b.q;
                                            var12_12 = "ivUgcImmUserCover";
                                            Intrinsics.g(var11_11, (String)var12_12);
                                            var10_10.d((ImageView)var11_11);
                                            var10_10 = var2_2.b.H;
                                            var8_8 = var8_8.getNickname();
                                            var10_10.setText((CharSequence)var8_8);
                                        }
                                        var8_8 = var2_2.d;
                                        var10_10 = null;
                                        if (var8_8 == null || (var14_14 = var8_8.Y0()) != var6_6) break block60;
                                        var8_8 = var2_2.d;
                                        if (var8_8 != null && (var8_8 = var8_8.I0()) != null) {
                                            var8_8 = (UGCImmVideo)var8_8.f();
                                        } else {
                                            var14_14 = 0;
                                            var8_8 = null;
                                        }
                                        if (var8_8 != null && (var8_8 = var8_8.getUgcVideo()) != null && (var8_8 = var8_8.getCreator()) != null) {
                                            var8_8 = var8_8.getHasSubscribe();
                                            var11_11 = Boolean.TRUE;
                                            var14_14 = Intrinsics.c(var8_8, var11_11);
                                            break block54;
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            while (true) {
                                                var14_14 = 0;
                                                var8_8 = null;
                                                break block54;
                                                break;
                                            }
                                        }
                                    }
                                    ** while ((var8_8 = var7_7.getCreator()) == null)
lbl50:
                                    // 1 sources

                                    var8_8 = var8_8.getHasSubscribe();
                                    var11_11 = Boolean.TRUE;
                                    var14_14 = Intrinsics.c(var8_8, var11_11);
                                }
                                var11_11 = var2_2.b.p;
                                var12_12 = "ivUgcImmSubscribe";
                                Intrinsics.g(var11_11, (String)var12_12);
                                var15_15 = 8;
                                if (var14_14 == 0) {
                                    var16_16 = 0;
                                    var17_17 /* !! */  = null;
                                } else {
                                    var16_16 = var15_15;
                                }
                                var11_11.setVisibility(var16_16);
                                var11_11 = var2_2.b.H;
                                var16_16 = var2_2.u;
                                var14_14 = var14_14 != 0 ? 118 : 142;
                                var14_14 = dk.a.b(var14_14);
                                var11_11.setMaxWidth(var16_16 -= var14_14);
                                var8_8 = var7_7.getDescription();
                                var11_11 = "nsUgcImmPostDes";
                                if (var8_8 != null && (var14_14 = var8_8.length()) != 0) {
                                    var8_8 = var2_2.b.c;
                                    var17_17 /* !! */  = var7_7.getDescription();
                                    var8_8.setText((CharSequence)var17_17 /* !! */ );
                                    var14_14 = var7_7.videoUGCPosition();
                                    if (var14_14 > 0) {
                                        var8_8 = StringCompanionObject.a;
                                        var14_14 = var7_7.videoUGCPosition();
                                        var8_8 = var14_14;
                                        var17_17 /* !! */  = var7_7.getDescription();
                                        var18_18 = new Object[var3_3];
                                        var18_18[0] = var8_8;
                                        var18_18[var6_6] = var17_17 /* !! */ ;
                                        var8_8 = Arrays.copyOf(var18_18, var3_3);
                                        var8_8 = String.format("EP%s | %s", (Object[])var8_8);
                                        var17_17 /* !! */  = "format(...)";
                                        Intrinsics.g(var8_8, (String)var17_17 /* !! */ );
                                    } else {
                                        var8_8 = var7_7.getDescription();
                                    }
                                    var17_17 /* !! */  = var2_2.b.c;
                                    var17_17 /* !! */ .setTitle((CharSequence)var8_8);
                                    var8_8 = var2_2.b.t;
                                    Intrinsics.g(var8_8, (String)var11_11);
                                    jg.c.k((View)var8_8);
                                } else {
                                    var8_8 = var2_2.b.t;
                                    Intrinsics.g(var8_8, (String)var11_11);
                                    jg.c.g((View)var8_8);
                                }
                                var8_8 = var2_2.b.x;
                                var17_17 /* !! */  = var8_8.getContext();
                                var11_11 = new LinearLayoutManager((Context)var17_17 /* !! */ , 0, false);
                                var8_8.setLayoutManager((RecyclerView$m)var11_11);
                                var11_11 = var2_2.b.x;
                                var13_13 = var11_11.getItemDecorationCount();
                                if (var13_13 == 0) {
                                    var16_16 = dk.a.b(12);
                                    var15_15 = dk.a.b(var15_15);
                                    var11_11 = new ig.c(var16_16, var15_15);
                                    var8_8.addItemDecoration((RecyclerView$l)var11_11);
                                }
                                var2_2.setupHashTags(var7_7);
                                var8_8 = var7_7.getInteractiveInfo();
                                if (var8_8 != null) {
                                    var11_11 = var2_2.b.D;
                                    var12_12 = var8_8.getLikeNum();
                                    var17_17 /* !! */  = "0";
                                    if (var12_12 == null) {
                                        var12_12 = var17_17 /* !! */ ;
                                    }
                                    var12_12 = StringsKt.x((String)var12_12);
                                    var19_19 = 0L;
                                    var21_20 = var12_12 != null ? var12_12.longValue() : var19_19;
                                    var12_12 = com.transsion.baseui.util.j.a(var21_20);
                                    var11_11.setText((CharSequence)var12_12);
                                    var11_11 = var2_2.b.D;
                                    var12_12 = var8_8.getHasLike();
                                    var23_21 = Boolean.TRUE;
                                    var15_15 = (int)Intrinsics.c(var12_12, var23_21);
                                    var11_11.setSelected((boolean)var15_15);
                                    var11_11 = var2_2.b.C;
                                    var12_12 = var8_8.getFavoriteNum();
                                    if (var12_12 == null) {
                                        var12_12 = var17_17 /* !! */ ;
                                    }
                                    var24_22 = (var12_12 = StringsKt.x((String)var12_12)) != null ? var12_12.longValue() : var19_19;
                                    var12_12 = com.transsion.baseui.util.j.a(var24_22);
                                    var11_11.setText((CharSequence)var12_12);
                                    var11_11 = var2_2.b.C;
                                    var12_12 = var8_8.getHasFavorite();
                                    var15_15 = (int)Intrinsics.c(var12_12, var23_21);
                                    var11_11.setSelected((boolean)var15_15);
                                    var11_11 = var2_2.b.z;
                                    var8_8 = var8_8.getCommentNum();
                                    if (var8_8 != null) {
                                        var17_17 /* !! */  = var8_8;
                                    }
                                    var8_8 = StringsKt.x((String)var17_17 /* !! */ );
                                    if (var8_8 != null) {
                                        var19_19 = var8_8.longValue();
                                    }
                                    var8_8 = com.transsion.baseui.util.j.a(var19_19);
                                    var11_11.setText((CharSequence)var8_8);
                                }
                                var14_14 = (int)var7_7.isCollection();
                                var11_11 = " ";
                                var12_12 = "layoutUgcImmTvEpisode";
                                if (var14_14 != 0) {
                                    var2_2.D = var6_6;
                                    var8_8 = var2_2.b.r;
                                    Intrinsics.g(var8_8, (String)var12_12);
                                    jg.c.k((View)var8_8);
                                    var8_8 = var2_2.b.B;
                                    var15_15 = (int)var7_7.isShortTv();
                                    if (var15_15 != 0) {
                                        var9_9 = this.getContext();
                                        var15_15 = R$string.ugc_video_detail_short_tv_prefix;
                                        var17_17 /* !! */  = var7_7.getTitle();
                                        if (var17_17 /* !! */  == null) {
                                            var17_17 /* !! */  = var11_11;
                                        }
                                        var18_18 = new Object[var6_6];
                                        var18_18[0] = var17_17 /* !! */ ;
                                        var9_9 = var9_9.getString(var15_15, var18_18);
                                    } else {
                                        var12_12 = var7_7.getTitle();
                                        if (var12_12 != null) {
                                            var9_9 = var12_12;
                                        }
                                    }
                                    var8_8.setText((CharSequence)var9_9);
                                    var14_14 = var7_7.videoUGCPosition();
                                    if (var14_14 > 0) {
                                        var9_9 = var2_2.b.A;
                                        var12_12 = new StringBuilder();
                                        var17_17 /* !! */  = "/EP";
                                        var12_12.append((String)var17_17 /* !! */ );
                                        var12_12.append(var14_14);
                                        var8_8 = var12_12.toString();
                                        var9_9.setText((CharSequence)var8_8);
                                    }
                                    var8_8 = var2_2.b.m;
                                    Intrinsics.g(var8_8, "ivUgcImmEpTitleIc");
                                    var26_23 = dk.a.b(16);
                                    var9_9 = var26_23;
                                    UGCVideoTypeKt.h((ImageView)var8_8, var7_7, (Integer)var9_9);
                                } else {
                                    var2_2.D = false;
                                    var8_8 = var2_2.b.r;
                                    Intrinsics.g(var8_8, (String)var12_12);
                                    jg.c.g((View)var8_8);
                                }
                                var8_8 = var7_7.getSearchWord();
                                var9_9 = "layoutUgcImmTvSearch";
                                if (var8_8 != null && (var14_14 = (int)var8_8.isEmpty()) == 0) {
                                    var2_2.C = var6_6;
                                    var8_8 = var2_2.b.s;
                                    Intrinsics.g(var8_8, (String)var9_9);
                                    jg.c.k((View)var8_8);
                                    var8_8 = var2_2.b.G;
                                    var9_9 = this.getContext();
                                    var15_15 = R$string.ugc_video_detail_search_prefix;
                                    var17_17 /* !! */  = var7_7.getSearchWord();
                                    if (var17_17 /* !! */  != null && (var17_17 /* !! */  = (String)CollectionsKt.k0((List)var17_17 /* !! */ )) != null) {
                                        var11_11 = var17_17 /* !! */ ;
                                    }
                                    var17_17 /* !! */  = new Object[var6_6];
                                    var17_17 /* !! */ [0] = var11_11;
                                    var9_9 = var9_9.getString(var15_15, var17_17 /* !! */ );
                                    var8_8.setText((CharSequence)var9_9);
                                } else {
                                    var2_2.C = false;
                                    var8_8 = var2_2.b.s;
                                    Intrinsics.g(var8_8, (String)var9_9);
                                    jg.c.g((View)var8_8);
                                }
                                var8_8 = var1_1.getPlayInfo();
                                if (var8_8 != null && (var8_8 = var8_8.getFirstImage()) != null && (var8_8 = var8_8.getUrl()) != null) lbl-1000:
                                // 3 sources

                                {
                                    while (true) {
                                        var12_12 = var8_8;
                                        break block55;
                                        break;
                                    }
                                }
                                var8_8 = var7_7.getCoverVertical();
                                if (var8_8 != null) {
                                    var8_8 = var8_8.getUrl();
                                } else {
                                    var14_14 = 0;
                                    var8_8 = null;
                                }
                                if (var8_8 != null) ** GOTO lbl-1000
                                var8_8 = var7_7.getCover();
                                if (var8_8 != null) {
                                    var8_8 = var8_8.getUrl();
                                    ** continue;
                                }
                                var15_15 = 0;
                                var12_12 = null;
                            }
                            var14_14 = var2_2.u;
                            var16_16 = var14_14 / 2;
                            try {
                                var27_24 = Result.Companion;
                                var27_24 = var1_1.getPlayInfo();
                                if (var27_24 == null) break block56;
                                var27_24 = var27_24.getFirstImage();
                                break block57;
                            }
                            catch (Throwable var27_25) {
                                break block58;
                            }
                        }
                        var3_3 = 0;
                        var27_24 = null;
                    }
                    if (var27_24 == null) break block61;
                    var27_24 = var1_1.getPlayInfo();
                    if (var27_24 != null && (var27_24 = var27_24.getFirstImage()) != null && (var27_24 = var27_24.getHeight()) != null) {
                        var3_3 = var27_24.intValue();
                    } else {
                        var3_3 = 0;
                        var27_24 = null;
                    }
                    var3_3 *= var16_16;
                    var8_8 = var1_1.getPlayInfo();
                    if (var8_8 != null && (var8_8 = var8_8.getFirstImage()) != null && (var8_8 = var8_8.getWidth()) != null) {
                        var6_6 = var8_8.intValue();
                    }
                    var3_3 /= var6_6;
                    ** GOTO lbl287
                }
                var27_24 = var7_7.getCoverVertical();
                if (var27_24 == null) ** GOTO lbl276
                var27_24 = var7_7.getCoverVertical();
                if (var27_24 != null && (var27_24 = var27_24.getHeight()) != null) {
                    var3_3 = var27_24.intValue();
                } else {
                    var3_3 = 0;
                    var27_24 = null;
                }
                var3_3 *= var16_16;
                {
                    var8_8 = var7_7.getCoverVertical();
                    if (var8_8 != null && (var8_8 = var8_8.getWidth()) != null) {
                        var6_6 = var8_8.intValue();
                    }
                    var3_3 /= var6_6;
                    ** GOTO lbl287
lbl276:
                    // 1 sources

                    var27_24 = var7_7.getCover();
                    if (var27_24 != null && (var27_24 = var27_24.getHeight()) != null) {
                        var3_3 = var27_24.intValue();
                    } else {
                        var3_3 = 0;
                        var27_24 = null;
                    }
                    var3_3 *= var16_16;
                }
                {
                    var8_8 = var7_7.getCover();
                    if (var8_8 != null && (var8_8 = var8_8.getWidth()) != null) {
                        var6_6 = var8_8.intValue();
                    }
                    var3_3 /= var6_6;
lbl287:
                    // 3 sources

                    var27_24 = var3_3;
                    var27_24 = Result.constructor-impl(var27_24);
                    break block59;
                }
            }
            var28_26 = Result.Companion;
            var27_24 = Result.constructor-impl(ResultKt.a(var27_25));
        }
        var6_6 = (int)Result.isFailure-impl(var27_24);
        if (var6_6 == 0) {
            var10_10 = var27_24;
        }
        var10_10 = (Integer)var10_10;
        if (var10_10 != null) {
            var4_4 = var10_10.intValue();
        }
        if (var12_12 != null) {
            var11_11 = as.b.a;
            var29_27 = 120;
            var23_21 = null;
            var27_24 = as.b$a.e((as.b$a)var11_11, (String)var12_12, var16_16, var4_4, false, false, false, 0, var29_27, null);
            if ((var4_4 = (int)Intrinsics.c(var27_24, var5_5 = var2_2.b.j.getTag())) != 0) {
                return;
            }
            var5_5 = var2_2.c;
            if (var5_5 != null && (var5_5 = var5_5.getActivity()) != null) {
                var28_26 = var2_2.b.j;
                var28_26.setTag(var27_24);
                var27_24 = Glide.with((FragmentActivity)var5_5).load((String)var27_24);
                var5_5 = new UGCImmVideoItemView$f(var2_2);
                var27_24 = var27_24.addListener((RequestListener)var5_5);
                var5_5 = var2_2.b.j;
                var27_24.into((ImageView)var5_5);
            }
        }
        var2_2.C(var7_7);
    }

    private final void setControlVisible(boolean bl) {
        String string2;
        int n8;
        String string3;
        int n9;
        Object object;
        boolean bl2;
        int n10 = 0;
        if (bl && (bl2 = this.Q) && (object = this.c) != null) {
            this.Q = false;
            object = ImmersionBar.with((Fragment)object);
            BarHide barHide = BarHide.FLAG_SHOW_BAR;
            object = ((ImmersionBar)object).hideBar(barHide);
            ((ImmersionBar)object).init();
        }
        object = this.c;
        int n11 = 8;
        float f9 = 1.1E-44f;
        if (object != null && (object = ((UGCImmVideoDetailFragment)object).L0()) != null) {
            if (bl) {
                n9 = 0;
                string3 = null;
            } else {
                n9 = n11;
            }
            ((View)object).setVisibility(n9);
        }
        object = this.b.i;
        string3 = "groupUgcImmControl";
        Intrinsics.g(object, string3);
        if (bl) {
            n9 = 0;
            string3 = null;
        } else {
            n9 = n11;
        }
        ((View)object).setVisibility(n9);
        object = this.b.s;
        string3 = "layoutUgcImmTvSearch";
        Intrinsics.g(object, string3);
        n9 = 1;
        if (bl && (n8 = this.C) != 0) {
            n8 = n9;
        } else {
            n8 = 0;
            string2 = null;
        }
        if (n8 != 0) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = n11;
        }
        ((View)object).setVisibility(n8);
        object = this.b.r;
        string2 = "layoutUgcImmTvEpisode";
        Intrinsics.g(object, string2);
        if (bl && (n8 = (int)(this.D ? 1 : 0)) != 0) {
            n8 = n9;
        } else {
            n8 = 0;
            string2 = null;
        }
        if (n8 != 0) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = n11;
        }
        ((View)object).setVisibility(n8);
        object = this.b.x;
        string2 = "rvUgcImmTags";
        Intrinsics.g(object, string2);
        if (!bl || !(bl = this.E)) {
            n9 = 0;
            string3 = null;
        }
        if (n9 == 0) {
            n10 = n11;
        }
        ((View)object).setVisibility(n10);
    }

    public static /* synthetic */ void setData$default(UGCImmVideoItemView uGCImmVideoItemView, Integer n8, UGCImmVideoDetailFragment uGCImmVideoDetailFragment, String string2, String string3, String string4, UGCImmVideo uGCImmVideo, int n9, Object object) {
        int n10 = n9 & 8;
        String string5 = n10 != 0 ? null : string3;
        n10 = n9 & 0x10;
        String string6 = n10 != 0 ? null : string4;
        uGCImmVideoItemView.setData(n8, uGCImmVideoDetailFragment, string2, string5, string6, uGCImmVideo);
    }

    private final void setDownloadLoadingIconVisibility(boolean bl) {
        String string2 = "vUgcImmDownloadLoading";
        String string3 = "ivUgcImmDownload";
        if (bl) {
            View view = this.b.k;
            Intrinsics.g(view, string3);
            jg.c.h(view);
            view = this.b.K;
            Intrinsics.g(view, string2);
            jg.c.k(view);
        } else {
            View view = this.b.k;
            Intrinsics.g(view, string3);
            jg.c.k(view);
            view = this.b.K;
            Intrinsics.g(view, string2);
            jg.c.g(view);
        }
    }

    private final void setLoading(boolean bl) {
        this.L = bl;
        this.getPlayerDelegate().f(bl);
    }

    private final void setupHashTags(UGCVideo object) {
        boolean bl;
        Object object2 = ((UGCVideo)object).getFilteredHashTags();
        Object object3 = "rvUgcImmTags";
        if (object2 != null && !(bl = object2.isEmpty())) {
            this.E = bl = true;
            Object object4 = this.b.x;
            Intrinsics.g(object4, (String)object3);
            jg.c.k((View)object4);
            object4 = ((UGCVideo)object).getFilteredHashTags();
            Intrinsics.e(object4);
            object3 = new com.transsion.ugcvideodetail.adapter.i((List)object4, bl);
            this.b.x.setAdapter((RecyclerView$Adapter)object3);
            object2 = new sv.m((UGCVideo)object, this);
            ((BaseQuickAdapter)object3).w1((p6.d)object2);
            return;
        }
        this.E = false;
        object = this.b.x;
        Intrinsics.g(object, (String)object3);
        jg.c.g((View)object);
    }

    public static /* synthetic */ Unit t(UGCImmVideoItemView uGCImmVideoItemView, float f9) {
        return UGCImmVideoItemView.N(uGCImmVideoItemView, f9);
    }

    public static /* synthetic */ Unit u(UGCImmVideoItemView uGCImmVideoItemView, int n8) {
        return UGCImmVideoItemView.O(uGCImmVideoItemView, n8);
    }

    public static /* synthetic */ n v(UGCImmVideoItemView uGCImmVideoItemView) {
        return UGCImmVideoItemView.U(uGCImmVideoItemView);
    }

    public static /* synthetic */ void w(UGCImmVideoItemView uGCImmVideoItemView) {
        UGCImmVideoItemView.R(uGCImmVideoItemView);
    }

    public static /* synthetic */ i x(UGCImmVideoItemView uGCImmVideoItemView) {
        return UGCImmVideoItemView.J(uGCImmVideoItemView);
    }

    private static final a y(UGCImmVideoItemView object) {
        UGCImmVideoItemView$a uGCImmVideoItemView$a = new UGCImmVideoItemView$a((UGCImmVideoItemView)object);
        i i8 = ((UGCImmVideoItemView)object).getReportDelegate();
        object = ((UGCImmVideoItemView)object).getDownloadDelegate();
        a a9 = new a(uGCImmVideoItemView$a, i8, (e)object);
        return a9;
    }

    private static final void z(UGCImmVideoItemView uGCImmVideoItemView) {
        uGCImmVideoItemView.L();
    }

    public final void addVideoView(View object, FirstFrame serializable) {
        Object object2 = this.m;
        int n8 = 0;
        Object object3 = null;
        if ((object2 = object2 != null ? ((View)object2).getParent() : null) != null) {
            object2 = this.m;
            object2 = object2 != null ? ((View)object2).getParent() : null;
            boolean bl = object2 instanceof ViewGroup;
            if (bl) {
                object3 = object2;
                object3 = (ViewGroup)object2;
            }
            if (object3 != null) {
                object2 = this.m;
                ((ViewGroup)object3).removeView((View)object2);
            }
        }
        n8 = -1;
        object2 = new FrameLayout.LayoutParams(n8, n8);
        object3 = this.b.d;
        ((ViewGroup)object3).addView((View)object, (ViewGroup.LayoutParams)object2);
        if (serializable != null) {
            object = serializable.getWidth();
            serializable = serializable.getHeight();
            this.Y((Integer)object, (Integer)serializable);
        }
    }

    public final void app2Background() {
        boolean bl;
        UGCImmVideo uGCImmVideo = this.h;
        if (uGCImmVideo != null) {
            bl = uGCImmVideo.isFree();
        } else {
            bl = false;
            uGCImmVideo = null;
        }
        com.transsion.ugcvideodetail.hepler.a a9 = this.g;
        if (a9 != null) {
            boolean bl2 = true;
            a9.c(bl, bl2);
        }
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, d d9) {
        f$a.a(this, bl, n8, n9, d9);
    }

    public final long getProgress() {
        return this.b.y.getProgress();
    }

    public void initPlayer() {
        f$a.b(this);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e e9) {
        f$a.c(this, e9);
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        u u8 = this.c;
        if (u8 != null && (u8 = u8.getViewLifecycleOwner()) != null) {
            Object object = this.d;
            if (object != null && (object = ((UGCVideoDetailViewModel)object).R()) != null) {
                c0 c02 = this.K;
                ((LiveData)object).j(u8, c02);
            }
            object = this.getDownloadDelegate();
            ((e)object).j(u8);
        }
        this.getSubtitleDelegate().e();
    }

    public void onBufferedPosition(long l8, ao.e e9) {
        f$a.d(this, l8, e9);
    }

    public void onClick(View view) {
        this.getActionDelegate().a(view);
    }

    public void onCompletion(ao.e object) {
        a$a a$a = lg.a.a;
        String string2 = this.a;
        String[] stringArray = new String[]{"onCompletion\uff0c play next"};
        int n8 = 4;
        a$a.r(a$a, string2, stringArray, false, n8, null);
        object = this.g;
        if (object != null) {
            ((com.transsion.ugcvideodetail.hepler.a)object).g();
        }
        this.W(0L);
    }

    protected void onDetachedFromWindow() {
        Object object;
        super.onDetachedFromWindow();
        Object object2 = this.d;
        if (object2 != null && (object2 = ((UGCVideoDetailViewModel)object2).R()) != null) {
            object = this.K;
            ((LiveData)object2).o((c0)object);
        }
        if ((object2 = this.c) != null && (object2 = ((Fragment)object2).getViewLifecycleOwner()) != null) {
            object = this.getDownloadDelegate();
            ((e)object).k((u)object2);
        }
        this.getSubtitleDelegate().g();
    }

    public void onFocusChange(boolean bl) {
        f$a.g(this, bl);
    }

    public void onIsPlayingChanged(boolean bl) {
        f$a.h(this, bl);
    }

    public final void onItemViewMediaItemTransition() {
        Object object = lg.a.a;
        String string2 = this.a;
        long l8 = this.b.y.getMaxProgress();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onMediaItemTransition: ");
        stringBuilder.append(l8);
        stringBuilder.append("  : ");
        stringBuilder.append(this);
        String string3 = stringBuilder.toString();
        int n8 = 4;
        a$a.f((a$a)object, string2, string3, false, n8, null);
        object = this.g;
        if (object != null) {
            ((com.transsion.ugcvideodetail.hepler.a)object).g();
        }
        this.reset();
    }

    public void onLoadingBegin(ao.e object) {
        object = this.g;
        if (object != null) {
            ((com.transsion.ugcvideodetail.hepler.a)object).h();
        }
        this.setLoading(true);
    }

    public void onLoadingEnd(ao.e object) {
        object = this.g;
        if (object != null) {
            ((com.transsion.ugcvideodetail.hepler.a)object).i();
        }
        this.setLoading(false);
        object = this.O;
        this.removeCallbacks((Runnable)object);
    }

    public void onLoadingProgress(int n8, float f9, ao.e e9) {
        f$a.m(this, n8, f9, e9);
    }

    public void onLoopingStart() {
        Object object = lg.a.a;
        String string2 = this.a;
        String[] stringArray = new String[]{"onLoopingStart"};
        int n8 = 4;
        a$a.r((a$a)object, string2, stringArray, false, n8, null);
        object = this.g;
        if (object != null) {
            ((com.transsion.ugcvideodetail.hepler.a)object).j();
        }
    }

    public void onMediaItemTransition(String string2) {
        f$a.p(this, string2);
    }

    public final void onNetConnect() {
        a$a.f(lg.a.a, "ORSubtitle_v", "onNetConnect, \u7f51\u7edc\u6062\u590d\uff0c\u68c0\u6d4b\u5b57\u5e55", false, 4, null);
        this.getSubtitleDelegate().f();
    }

    public final void onPageDestroy() {
        Object object = this.g;
        if (object != null) {
            ((com.transsion.ugcvideodetail.hepler.a)object).p();
        }
        if ((object = this.l) != null) {
            object.removePlayerListener(this);
        }
    }

    public final void onPagePause() {
        this.w = true;
        Object object = lg.a.a;
        String string2 = this.a;
        int n8 = 4;
        String string3 = "player- onPause";
        a$a.f((a$a)object, string2, string3, false, n8, null);
        Object object2 = ox.c.a;
        object = this.l;
        boolean bl = ((ox.c)object2).c((g)object);
        if (!bl && (object2 = this.l) != null) {
            object2.pause();
        }
    }

    public final void onPageRelease(int n8) {
        this.onPlayerReset();
    }

    public final void onPageResume() {
        boolean bl;
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment = null;
        this.w = false;
        boolean bl2 = this.v;
        if (!bl2 && (uGCImmVideoDetailFragment = this.c) != null && (bl2 = uGCImmVideoDetailFragment.isVisible()) == (bl = true)) {
            a$a a$a = lg.a.a;
            String string2 = this.a;
            int n8 = 4;
            String string3 = "ON_RESUME";
            a$a.f(a$a, string2, string3, false, n8, null);
            this.H();
        }
    }

    public final void onPageSelected(g g9, ORPlayerView object, UGCImmVideo object2) {
        CharSequence charSequence;
        int n8;
        String string2;
        Object object3;
        Object object4;
        this.l = g9;
        this.m = object;
        Object object5 = this.g;
        if (object5 != null) {
            ((com.transsion.ugcvideodetail.hepler.a)object5).t(g9);
        }
        if ((object5 = this.d) != null && (object5 = ((UGCImmVideoDetailViewModel)object5).L0()) != null) {
            object4 = this.h;
            ((b0)object5).q(object4);
        }
        object5 = this.d;
        object4 = null;
        if (object5 != null && (object5 = ((UGCVideoDetailViewModel)object5).D()) != null) {
            object3 = this.h;
            object3 = object3 != null && (object3 = ((UGCImmVideo)object3).getUgcVideo()) != null ? ((UGCVideo)object3).getUgcVideoId() : null;
            ((b0)object5).q(object3);
        }
        if ((object5 = this.d) != null && (object5 = ((UGCVideoDetailViewModel)object5).B()) != null) {
            object3 = this.h;
            object3 = object3 != null && (object3 = ((UGCImmVideo)object3).getUgcVideo()) != null && (object3 = ((UGCVideo)object3).getBelongToCollection()) != null ? ((UGCVideoBelongToCollection)object3).getCollectionId() : null;
            ((b0)object5).q(object3);
        }
        if (g9 != null) {
            g9.addPlayerListener(this);
        }
        object5 = object2 != null && (object5 = ((UGCImmVideo)object2).getPlayInfo()) != null ? ((UGCVideoPlayInfo)object5).getFirstImage() : null;
        if (object != null) {
            this.addVideoView((View)object, (FirstFrame)object5);
            object3 = lg.a.a;
            string2 = this.a;
            n8 = 4;
            charSequence = "addView-----";
            a$a.f((a$a)object3, string2, (String)charSequence, false, n8, null);
        }
        object = pv.a.a;
        object2 = object2 != null ? ((UGCImmVideo)object2).getPlayInfo() : null;
        object = ((pv.a)object).a((UGCVideoPlayInfo)object2);
        object2 = this.d;
        if (object2 != null && (object2 = ((UGCImmVideoDetailViewModel)object2).M0()) != null) {
            object5 = object != null ? ((UGCVideoPlayStream)object).getResolutions() : null;
            ((b0)object2).q(object5);
        }
        object3 = lg.a.a;
        string2 = this.a;
        object2 = object != null ? ((UGCVideoPlayStream)object).getUrl() : null;
        object5 = object != null ? ((UGCVideoPlayStream)object).getDuration() : null;
        if (object != null) {
            object4 = ((UGCVideoPlayStream)object).getResolutions();
        }
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("play url=");
        ((StringBuilder)charSequence).append((String)object2);
        ((StringBuilder)charSequence).append(" , duration: ");
        ((StringBuilder)charSequence).append((String)object5);
        ((StringBuilder)charSequence).append(", resolutions:");
        ((StringBuilder)charSequence).append((String)object4);
        charSequence = ((StringBuilder)charSequence).toString();
        n8 = 4;
        a$a.f((a$a)object3, string2, (String)charSequence, false, n8, null);
        object2 = this.getSubtitleDelegate();
        ((n)object2).i((UGCVideoPlayStream)object);
        this.videoStartPrepare();
        if (object != null && (object = ((UGCVideoPlayStream)object).getUrl()) != null) {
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

    public final void onPageStop() {
        Object object;
        long l8 = this.F;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 == false) {
            object = this.l;
            if (object != null) {
                l9 = object.getDuration();
            }
            this.F = l9;
        }
        a$a a$a = lg.a.a;
        String string2 = this.a;
        l8 = this.F;
        l9 = this.G;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("onPageStop: totalDuration:");
        charSequence.append(l8);
        charSequence.append(",playProgress:");
        charSequence.append(l9);
        charSequence = charSequence.toString();
        a$a.f(a$a, string2, (String)charSequence, false, 4, null);
        object = this.getPlayerDelegate();
        long l12 = this.F;
        long l13 = this.G;
        ((h)object).a(l12, l13);
    }

    public void onPlayError(PlayError object, ao.e object2) {
        int n8;
        int n9;
        int n10;
        Intrinsics.h(object, "errorInfo");
        Object object3 = this.g;
        if (object3 != null) {
            ((com.transsion.ugcvideodetail.hepler.a)object3).k((PlayError)object);
        }
        object3 = lg.a.a;
        String string2 = this.a;
        Object object4 = ((PlayError)object).getErrorCode();
        String string3 = ((PlayError)object).getErrorMessage();
        if (object2 != null) {
            object2 = ((ao.e)object2).k();
        } else {
            n10 = 0;
            object2 = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> IPlayerListener --> onPlayError()  errorCode:");
        stringBuilder.append(object4);
        stringBuilder.append(" errorMessage:");
        stringBuilder.append(string3);
        string2 = " url:";
        stringBuilder.append(string2);
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> \u77ed\u64ad\u653e\u5931\u8d25\u4e86");
        object2 = stringBuilder.toString();
        boolean bl = true;
        object4 = "i_media";
        ((a$a)object3).i((String)object4, (String)object2, bl);
        n10 = 0;
        this.setLoading(false);
        object2 = ((PlayError)object).getErrorCode();
        if (object2 != null && (n10 = ((Integer)object2).intValue()) == (n9 = 2001) || (object = ((PlayError)object).getErrorCode()) != null && (n8 = ((Integer)object).intValue()) == (n10 = 2002)) {
            this.L();
        }
    }

    public void onPlayErrorChangePayer(TnPlayerType tnPlayerType, ao.e e9) {
        f$a.s(this, tnPlayerType, e9);
    }

    public void onPlayerRelease(ao.e e9) {
        f$a.t(this, e9);
    }

    public void onPlayerReset() {
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel;
        boolean bl;
        a$a a$a = lg.a.a;
        Object object = this.a;
        Object object2 = this.h;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("player- onPlayerReset data: ");
        ((StringBuilder)object3).append(object2);
        object3 = ((StringBuilder)object3).toString();
        int n8 = 4;
        object2 = a$a;
        a$a.f(a$a, (String)object, (String)object3, false, n8, null);
        this.getSubtitleDelegate().n();
        object2 = null;
        this.setKeepScreenOn(false);
        this.v = false;
        object = this.c;
        if (object != null) {
            ((UGCImmVideoDetailFragment)object).b1(false);
        }
        this.M = false;
        this.N = false;
        object = this.h;
        if (object != null) {
            bl = ((UGCImmVideo)object).isFree();
        } else {
            bl = false;
            object = null;
        }
        object3 = this.g;
        if (object3 != null) {
            ((com.transsion.ugcvideodetail.hepler.a)object3).c(bl, false);
        }
        if (bl && (uGCImmVideoDetailViewModel = this.d) != null) {
            UGCImmVideo uGCImmVideo = this.h;
            long l8 = this.G;
            long l9 = this.F;
            uGCImmVideoDetailViewModel.f1(uGCImmVideo, l8, l9);
        }
        object2 = this.b.j;
        Intrinsics.g(object2, "ivUgcImmCover");
        jg.c.k((View)object2);
        object = this.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("onPlayerReset   visible  ");
        ((StringBuilder)object2).append(this);
        object3 = ((StringBuilder)object2).toString();
        n8 = 4;
        object2 = a$a;
        a$a.f(a$a, (String)object, (String)object3, false, n8, null);
        object2 = this.b.n;
        object = "ivUgcImmPlayStatus";
        Intrinsics.g(object2, (String)object);
        jg.c.g((View)object2);
        object2 = this.l;
        if (object2 != null) {
            object2.removePlayerListener(this);
        }
        this.l = null;
        this.m = null;
        this.n = null;
        this.W(0L);
        this.X(100);
    }

    public void onPrepare(ao.e e9) {
        boolean bl = this.N;
        if (!bl) {
            Object object;
            String string2;
            boolean bl2;
            this.N = bl = true;
            Object object2 = this.l;
            long l8 = 0L;
            long l9 = object2 != null ? object2.getDuration() : l8;
            this.F = l9;
            this.X(l9);
            object2 = this.d;
            if (object2 != null && (object2 = ((UGCVideoDetailViewModel)object2).H()) != null && (object2 = (UGCVideoDetailPlayBean)((LiveData)object2).f()) != null && (bl2 = Intrinsics.c(string2 = ((UGCVideoDetailPlayBean)object2).getUgcVideoId(), object = (object = this.h) != null && (object = ((UGCImmVideo)object).getUgcVideo()) != null ? ((UGCVideo)object).getUgcVideoId() : null))) {
                long l10;
                long l11;
                long l12;
                long l13;
                long l14 = ((UGCVideoDetailPlayBean)object2).getProgress();
                a$a a$a = lg.a.a;
                String string3 = this.a;
                long l15 = this.b.y.getProgress();
                object2 = new StringBuilder();
                String string4 = "player- onPrepare, duration = ";
                ((StringBuilder)object2).append(string4);
                ((StringBuilder)object2).append(l15);
                ((StringBuilder)object2).append(", progress = ");
                ((StringBuilder)object2).append(l14);
                ((StringBuilder)object2).append("  duration = ");
                ((StringBuilder)object2).append(l9);
                String string5 = ((StringBuilder)object2).toString();
                int n8 = 4;
                a$a.f(a$a, string3, string5, false, n8, null);
                object2 = this.d;
                if (object2 != null && (object2 = ((UGCVideoDetailViewModel)object2).H()) != null) {
                    ((b0)object2).q(null);
                }
                if ((l13 = l14 == l8 ? 0 : (l14 < l8 ? -1 : 1)) > 0 && (l13 = (l12 = (l11 = Math.abs(l9 -= l14)) - (l10 = 2000L)) == 0L ? 0 : (l12 < 0L ? -1 : 1)) > 0 && (object2 = this.l) != null) {
                    object2.seekTo(l14);
                }
            }
            this.setKeepScreenOn(bl);
        }
    }

    public void onProgress(long l8, ao.e object) {
        this.G = l8;
        object = this.getPlayerDelegate();
        boolean bl = this.getGestureDelegate().k();
        ((h)object).b(l8, bl);
    }

    /*
     * WARNING - void declaration
     */
    public void onRenderFirstFrame() {
        void var5_8;
        Object object = lg.a.a;
        String string2 = this.a;
        Object object2 = this.b.j;
        String string3 = "ivUgcImmCover";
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
        String string4 = "player-onRenderFirstFrame   viewBinding.ivCover.isVisible:";
        stringBuilder.append(string4);
        stringBuilder.append((boolean)var5_8);
        stringBuilder.append(" ");
        object2 = stringBuilder.toString();
        int n8 = 4;
        stringBuilder = null;
        a$a.f((a$a)object, string2, (String)object2, false, n8, null);
        boolean bl5 = this.M;
        if (!bl5) {
            this.M = bl2;
            object = this.g;
            if (object != null) {
                ((com.transsion.ugcvideodetail.hepler.a)object).m();
            }
        }
        this.setLoading(false);
        object = this.b.j;
        Intrinsics.g(object, string3);
        jg.c.g((View)object);
    }

    public void onSetDataSource() {
        com.transsion.ugcvideodetail.hepler.a a9 = this.g;
        if (a9 != null) {
            a9.f();
        }
        if ((a9 = this.g) != null) {
            a9.a();
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "event");
        tv.g g9 = this.getGestureDelegate();
        boolean bl = g9.m(motionEvent);
        boolean bl2 = bl ? true : super.onTouchEvent(motionEvent);
        return bl2;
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

    public void onVideoPause(ao.e e9) {
        a$a a$a = lg.a.a;
        String string2 = this.a;
        a$a.f(a$a, string2, "player- onVideoPause", false, 4, null);
        this.getPlayerDelegate().c();
    }

    public void onVideoSizeChanged(int n8, int n9) {
        f$a.H(this, n8, n9);
        Integer n10 = n8;
        Integer n11 = n9;
        this.Y(n10, n11);
    }

    public void onVideoStart(ao.e e9) {
        a$a a$a = lg.a.a;
        String string2 = this.a;
        a$a.f(a$a, string2, "player- onVideoStart", false, 4, null);
        this.onPrepare(e9);
        this.getPlayerDelegate().d();
    }

    public final void reset() {
        boolean bl;
        Object object = lg.a.a;
        Object object2 = this.a;
        Object object3 = this.h;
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
        this.v = false;
        object2 = this.c;
        if (object2 != null) {
            ((UGCImmVideoDetailFragment)object2).b1(false);
        }
        this.M = false;
        object2 = this.h;
        if (object2 != null) {
            bl = ((UGCImmVideo)object2).isFree();
        } else {
            bl = false;
            object2 = null;
        }
        object3 = this.g;
        if (object3 != null) {
            ((com.transsion.ugcvideodetail.hepler.a)object3).c(bl, false);
        }
        object = this.b.n;
        Intrinsics.g(object, "ivUgcImmPlayStatus");
        jg.c.g((View)object);
        this.W(0L);
        this.X(100);
    }

    public final void setData(Integer object, UGCImmVideoDetailFragment object2, String clazz, String object3, String string2, UGCImmVideo uGCImmVideo) {
        Intrinsics.h(clazz, "trackId");
        Intrinsics.h(uGCImmVideo, "data");
        a$a a$a = lg.a.a;
        String string3 = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("--------------------------setData position:");
        stringBuilder.append(object);
        String string4 = stringBuilder.toString();
        int n8 = 4;
        a$a.f(a$a, string3, string4, false, n8, null);
        this.h = uGCImmVideo;
        this.i = clazz;
        this.j = object3;
        this.k = string2;
        this.c = object2;
        this.H = false;
        object3 = object2 != null ? ((UGCImmVideoDetailFragment)object2).F0() : null;
        string2 = "/ugc_video/immersive_detail";
        clazz = new Class<com.transsion.ugcvideodetail.hepler.subtitle.a>(string2, (String)object3);
        this.g = clazz;
        object3 = uGCImmVideo.getUgcVideo();
        ((com.transsion.ugcvideodetail.hepler.a)((Object)clazz)).s((UGCVideo)object3);
        clazz = this.g;
        if (clazz != null) {
            ((com.transsion.ugcvideodetail.hepler.a)((Object)clazz)).r((Integer)object);
        }
        if (object2 != null && (object = ((Fragment)object2).getActivity()) != null) {
            object2 = new v0((y0)object);
            this.d = object2 = (UGCImmVideoDetailViewModel)((v0)object2).a(UGCImmVideoDetailViewModel.class);
            object2 = new v0((y0)object);
            clazz = com.transsion.ugcvideodetail.hepler.subtitle.a.class;
            this.e = object2 = (com.transsion.ugcvideodetail.hepler.subtitle.a)((v0)object2).a(clazz);
            object2 = new v0((y0)object);
            this.f = object = (UGCDownloadViewModel)((v0)object2).a(UGCDownloadViewModel.class);
        }
        this.setContent(uGCImmVideo);
    }

    public final void setDownloadStatus(int n8) {
        int n9 = this.x;
        if (n9 == 0) {
            return;
        }
        n9 = this.J;
        if (n8 == n9) {
            return;
        }
        this.J = n8;
        UGCImmVideo uGCImmVideo = this.h;
        if (uGCImmVideo != null) {
            uGCImmVideo.setDownloadStatus(n8);
        }
        this.V(n8);
    }

    public void setOnSeekCompleteListener() {
        f$a.K(this);
    }

    public final void setVideoUrl(String string2) {
        Intrinsics.h(string2, "url");
        com.transsion.ugcvideodetail.hepler.a a9 = this.g;
        if (a9 != null) {
            a9.u(string2);
        }
    }

    public final void videoStartPrepare() {
        this.M = false;
        com.transsion.ugcvideodetail.hepler.a a9 = this.g;
        if (a9 != null) {
            a9.f();
        }
        if ((a9 = this.g) != null) {
            a9.a();
        }
        this.setLoading(true);
    }
}

