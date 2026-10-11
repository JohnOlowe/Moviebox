/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.r;
import androidx.lifecycle.u;
import ao.e;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.therouter.TheRouter;
import com.transsion.baseui.util.j;
import com.transsion.baseui.widget.f$a;
import com.transsion.baseui.widget.jumpingbeans.a;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.orplayer.global.TnPlayerType;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.helper.ShortTvImmVideoHelper;
import com.transsion.postdetail.helper.ShortTvImmVideoHelper$a;
import com.transsion.postdetail.layer.b;
import com.transsion.postdetail.shorttv.ShortTvPlayListViewModel;
import com.transsion.postdetail.shorttv.k;
import com.transsion.postdetail.ui.view.ClipLoading;
import com.transsion.postdetail.ui.view.ImmVideoGuideView;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView$a;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView$b;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView$c;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView$d;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView$e;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView$setData$$inlined$viewModels$default$1;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView$setData$$inlined$viewModels$default$2;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView$setData$$inlined$viewModels$default$3;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView$setData$$inlined$viewModels$default$4;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView$setData$$inlined$viewModels$default$5;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView$setData$$inlined$viewModels$default$6;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView$updateShortTVInfo$1;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView$updateVideoInfo$1;
import com.transsion.postdetail.ui.view.VideoProgressDragGestureView;
import com.transsion.postdetail.ui.view.a2;
import com.transsion.postdetail.ui.view.b2;
import com.transsion.postdetail.ui.view.c2;
import com.transsion.postdetail.ui.view.d2;
import com.transsion.postdetail.ui.view.y1;
import com.transsion.postdetail.ui.view.z1;
import com.transsion.postdetail.util.t;
import com.transsion.postdetail.viewmodel.x;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.ShareDialogFragment$a;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import com.transsion.usercenterapi.ReportType;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import ej.f$b;
import java.util.concurrent.atomic.AtomicBoolean;
import jn.b$a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import mo.c;
import mo.d;
import so.l0;

public final class ShortTvImmVideoItemView
extends ConstraintLayout
implements f,
View.OnClickListener,
r {
    private final int A;
    private String B;
    private final AtomicBoolean C;
    private long D;
    private boolean E;
    private boolean F;
    private final ShortTvImmVideoItemView$b G;
    private boolean H;
    private final String a;
    private final l0 b;
    private x c;
    private ShortTvPlayListViewModel d;
    private ShareDialogFragment e;
    private Subject f;
    private Fragment g;
    private Boolean h;
    private Integer i;
    private String j;
    private g k;
    private ORPlayerView l;
    private PagerLayoutManager m;
    private ImmVideoGuideView n;
    private GestureDetector o;
    private final Lazy p;
    private b q;
    private boolean r;
    private boolean s;
    private boolean t;
    private long u;
    private final int v;
    private final int w;
    private final int x;
    private final int y;
    private final int z;

    public ShortTvImmVideoItemView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public ShortTvImmVideoItemView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public ShortTvImmVideoItemView(Context object, AttributeSet object2, int n8) {
        int n9;
        String string2 = "context";
        Intrinsics.h(object, string2);
        super((Context)object, (AttributeSet)object2, n8);
        this.a = "ImmVideoPlayer";
        object2 = new b2();
        this.p = object2 = LazyKt.b((Function0)object2);
        this.z = n9 = com.blankj.utilcode.util.y.c();
        float f9 = 170.0f;
        this.A = n9 = a0.a(f9);
        this.B = "";
        n8 = 1;
        this.C = object2 = new AtomicBoolean(n8 != 0);
        this.E = n8;
        this.G = object2 = new ShortTvImmVideoItemView$b(this);
        object2 = this.getContext();
        n8 = R$layout.layout_short_tv_immersion_video_item_view;
        View.inflate((Context)object2, n8, this);
        object2 = l0.a(this);
        Intrinsics.g(object2, "bind(...)");
        this.b = object2;
        ((l0)object2).s.setOnClickListener(this);
        ((l0)object2).i.setOnClickListener(this);
        ((l0)object2).k.setOnClickListener(this);
        ((l0)object2).u.setOnClickListener(this);
        ((l0)object2).g.setOnClickListener(this);
        ((l0)object2).j.setOnClickListener(this);
        ((l0)object2).v.setOnClickListener(this);
        Object object3 = ((l0)object2).q;
        ((View)object3).setOnClickListener(this);
        this.v = n8 = a0.a(48.0f);
        this.w = n8 = a0.a(64.0f);
        this.x = n8 = a0.a(24.0f);
        float f10 = 32.0f;
        this.y = n8 = a0.a(f10);
        this.p((Context)object);
        object = ShortTvImmVideoHelper.k.a();
        int n10 = ((ShortTvImmVideoHelper)object).m();
        if (n10 > 0) {
            object = ((l0)object2).n.getLayoutParams();
            object3 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
            Intrinsics.f(object, (String)object3);
            object = (ConstraintLayout$b)object;
            n8 = ((ViewGroup.MarginLayoutParams)object).bottomMargin;
            float f11 = 35.0f;
            int n11 = a0.a(f11);
            if (n8 < n11) {
                n8 = ((ViewGroup.MarginLayoutParams)object).bottomMargin;
                f11 = 10.0f;
                n11 = a0.a(f11);
                ((ViewGroup.MarginLayoutParams)object).bottomMargin = n8 += n11;
                object2 = ((l0)object2).n;
                ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void A() {
        int n8;
        ShortTvImmVideoItemView$updateShortTVInfo$1 shortTvImmVideoItemView$updateShortTVInfo$1;
        Object object;
        void var9_12;
        boolean bl2 = true;
        boolean bl3 = false;
        Object object2 = null;
        Object object3 = this.b.k;
        Intrinsics.g(object3, "ivVideoAvatar");
        jg.c.g((View)object3);
        object3 = this.b.g;
        Intrinsics.g(object3, "ivDownload");
        jg.c.k((View)object3);
        object3 = this.b.v;
        Intrinsics.g(object3, "tvTitle");
        jg.c.k((View)object3);
        object3 = this.b.u;
        Intrinsics.g(object3, "tvShortTvEp");
        jg.c.k((View)object3);
        object3 = this.b.j;
        Object object4 = "ivShortCover";
        Intrinsics.g(object3, (String)object4);
        jg.c.k((View)object3);
        object3 = this.b.v;
        Object object5 = this.f;
        int n9 = 0;
        Object object6 = null;
        if (object5 != null) {
            object5 = ((Subject)object5).getTitle();
        } else {
            boolean bl = false;
            object5 = null;
        }
        ((TextView)object3).setText((CharSequence)object5);
        object3 = com.transsion.postdetail.util.t.a;
        object5 = this.f;
        if (object5 != null) {
            int n10 = ((Subject)object5).getTotalEpisode();
        } else {
            boolean bl = false;
            object5 = null;
        }
        object5 = (int)var9_12;
        object3 = ((t)object3).a((Integer)object5);
        object5 = this.b.q;
        Object object7 = this.f;
        object7 = object7 != null ? ((Subject)object7).getDescription() : null;
        ((TextView)object5).setText((CharSequence)object7);
        object5 = this.b.u;
        object7 = this.getContext();
        int n11 = R$string.short_tv_play_all;
        Object object8 = new Object[bl2];
        object8[0] = object3;
        object3 = ((Context)object7).getString(n11, object8);
        ((TextView)object5).setText((CharSequence)object3);
        object3 = com.transsion.baseui.widget.jumpingbeans.a.a(this.b.u);
        object5 = ((Object)this.b.u.getText()).toString();
        int n12 = ((String)object5).length();
        object2 = ((com.transsion.baseui.widget.jumpingbeans.a$a)object3).e(0, n12).g(bl2).i(100).f(0.05f);
        int n13 = 10000;
        float f9 = 1.4013E-41f;
        ((com.transsion.baseui.widget.jumpingbeans.a$a)object2).h(n13).a();
        object2 = this.b.j;
        object2 = this.f;
        if (object2 != null && (bl3 = ((Subject)object2).getBuiltIn()) == bl2) {
            object = y0.c();
            object7 = o0.a((CoroutineContext)object);
            shortTvImmVideoItemView$updateShortTVInfo$1 = new ShortTvImmVideoItemView$updateShortTVInfo$1(this, null);
            n8 = 3;
            n11 = 0;
            object8 = null;
            kotlinx.coroutines.i.d((n0)object7, null, null, shortTvImmVideoItemView$updateShortTVInfo$1, n8, null);
        } else {
            boolean bl;
            object2 = this.f;
            if (object2 != null && (object2 = ((Subject)object2).getCover()) != null && (object2 = ((Cover)object2).getUrl()) != null && (object3 = this.g) != null && (object3 = ((Fragment)object3).getActivity()) != null && (bl = ((Activity)object3).isFinishing()) != bl2) {
                object5 = ej.f.a;
                object2 = ((ej.f$a)object5).m((Context)object3).g((String)object2);
                n13 = com.blankj.utilcode.util.i.e(21.0f);
                object2 = ((f$b)object2).m(n13);
                f9 = 30.0f;
                n13 = com.blankj.utilcode.util.i.e(f9);
                object2 = ((f$b)object2).c(n13);
                object3 = this.f;
                if (object3 == null || (object3 = ((Subject)object3).getCover()) == null || (object3 = ((Cover)object3).getThumbnail()) == null) {
                    object3 = "";
                }
                object = ((f$b)object2).l((String)object3).h(bl2);
                object2 = this.b.j;
                Intrinsics.g(object2, (String)object4);
                ((f$b)object).d((ImageView)object2);
            }
        }
        object = new Ref$ObjectRef();
        object2 = this.f;
        if (object2 != null) {
            object6 = ((Subject)object2).getShortTVFavInfo();
        }
        ((Ref$ObjectRef)object).element = object6;
        object2 = "0";
        if (object6 == null) {
            n8 = 7;
            n11 = 0;
            object8 = null;
            shortTvImmVideoItemView$updateShortTVInfo$1 = null;
            object7 = object3;
            object3 = new ShortTVFavInfo(null, false, null, n8, null);
            ((ShortTVFavInfo)object3).setFavoriteNum((String)object2);
            ((Ref$ObjectRef)object).element = object3;
            object4 = this.f;
            if (object4 != null) {
                ((Subject)object4).setShortTVFavInfo((ShortTVFavInfo)object3);
            }
        }
        object3 = this.b.r;
        Intrinsics.g(object3, "tvFavorite");
        jg.c.k((View)object3);
        object3 = this.b.r;
        boolean bl = ((ShortTVFavInfo)((Ref$ObjectRef)object).element).getHasFavorite();
        ((View)object3).setSelected(bl);
        object3 = this.b.r;
        object4 = ((ShortTVFavInfo)((Ref$ObjectRef)object).element).getFavoriteNum();
        if (object4 != null) {
            object2 = object4;
        }
        long l8 = Long.parseLong((String)object2);
        object2 = com.transsion.baseui.util.j.a(l8);
        ((TextView)object3).setText((CharSequence)object2);
        object2 = this.b.r;
        object3 = new y1(this, (Ref$ObjectRef)object);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object = this.getContext();
        Intrinsics.f(object, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        object4 = object;
        object4 = (AppCompatActivity)object;
        object8 = new z1(this);
        object = AppScopeVMlProvider.INSTANCE;
        object2 = FlowEventBus.class;
        object3 = object = ((AppScopeVMlProvider)object).getApplicationScopeViewModel((Class)object2);
        object3 = (FlowEventBus)object;
        object5 = uy.c.class.getName();
        Intrinsics.g(object5, "getName(...)");
        object6 = Lifecycle$State.CREATED;
        object7 = y0.c().d();
        n11 = 0;
        ((FlowEventBus)object3).observeEvent((u)object4, (String)object5, (Lifecycle$State)((Object)object6), (i0)object7, false, (Function1)object8);
        object = this.f;
        if (object != null && (object = ((Subject)object).getShortTVFirstEp()) != null && (object = ((ShortTVItem)object).getVideo()) != null && (object = ((Media)object).getVideoAddress()) != null) {
            object3 = ((Video)object).getWidth();
            object4 = ((Video)object).getHeight();
            n9 = 4;
            object7 = null;
            boolean bl4 = false;
            object5 = null;
            object2 = this;
            ShortTvImmVideoItemView.E(this, (Integer)object3, (Integer)object4, null, n9, null);
        }
    }

    private static final void B(ShortTvImmVideoItemView object, Ref$ObjectRef serializable, View object2) {
        k k8 = com.transsion.postdetail.shorttv.k.a;
        object2 = ((ShortTvImmVideoItemView)object).f;
        Object object3 = null;
        object2 = object2 != null ? ((Subject)object2).getSubjectId() : null;
        Subject subject = ((ShortTvImmVideoItemView)object).f;
        if (subject != null) {
            object3 = subject.getOps();
        }
        subject = object3;
        boolean bl = ((ShortTVFavInfo)serializable.element).getHasFavorite();
        int n8 = 32;
        String string2 = "";
        String string3 = "shorttv_detail_video";
        object3 = object2;
        com.transsion.postdetail.shorttv.k.d(k8, (String)object2, (String)((Object)subject), string2, bl, string3, null, n8, null);
        serializable = ((ShortTvImmVideoItemView)object).f;
        if (serializable != null && (object = ((ShortTvImmVideoItemView)object).d) != null) {
            ((ShortTvPlayListViewModel)object).d((Subject)serializable);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit C(ShortTvImmVideoItemView object, uy.c c9) {
        Intrinsics.h(c9, "value");
        try {
            Object object2 = c9.c();
            Object object3 = ((ShortTvImmVideoItemView)object).f;
            object3 = object3 != null ? ((Subject)object3).getSubjectId() : null;
            boolean bl = Intrinsics.c(object2, object3);
            if (!bl) {
                return Unit.a;
            }
            object2 = ((ShortTvImmVideoItemView)object).f;
            if (object2 != null && (object2 = ((Subject)object2).getShortTVFavInfo()) != null) {
                ((ShortTVFavInfo)object2).update(c9);
            }
            object2 = ((ShortTvImmVideoItemView)object).b;
            object2 = ((l0)object2).r;
            object3 = ((ShortTvImmVideoItemView)object).f;
            if (object3 == null || (object3 = ((Subject)object3).getShortTVFavInfo()) == null || (object3 = ((ShortTVFavInfo)object3).getFavoriteNum()) == null) {
                object3 = "0";
            }
            long l8 = Long.parseLong((String)object3);
            object3 = com.transsion.baseui.util.j.a(l8);
            ((TextView)object2).setText((CharSequence)object3);
            object = ((ShortTvImmVideoItemView)object).b;
            object = ((l0)object).r;
            boolean bl2 = c9.a();
            ((View)object).setSelected(bl2);
            return Unit.a;
        }
        catch (Exception exception) {
            object = lg.a.a;
            boolean bl = false;
            c9 = null;
            int n8 = 2;
            String string2 = " callback change data fail";
            a$a.g((a$a)object, string2, false, n8, null);
        }
        return Unit.a;
    }

    private final void D(Integer serializable, Integer n8, Integer n9) {
        int n10;
        if (serializable != null && n9 != null && n8 != null && (n10 = ((Integer)serializable).intValue()) != 0) {
            FrameLayout frameLayout = this.b.d;
            Intrinsics.g(frameLayout, "flContainer");
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                int n11;
                int n12;
                layoutParams = (ConstraintLayout$b)layoutParams;
                int n13 = com.blankj.utilcode.util.y.e();
                int n14 = n8 * n13;
                n13 = (Integer)serializable;
                IntRange intRange = RangesKt.t(1, n14 /= n13);
                if ((n13 = (int)(intRange.o(n12 = n9.intValue()) ? 1 : 0)) != 0) {
                    n13 = n9;
                    n11 = (Integer)serializable;
                    n13 *= n11;
                    n11 = n8;
                    n13 /= n11;
                    n14 = n9;
                } else {
                    n13 = com.blankj.utilcode.util.y.e();
                }
                n11 = ((ViewGroup.MarginLayoutParams)layoutParams).width;
                if (n13 != n11 || n14 != (n11 = ((ViewGroup.MarginLayoutParams)layoutParams).height)) {
                    ((ViewGroup.MarginLayoutParams)layoutParams).width = n13;
                    ((ViewGroup.MarginLayoutParams)layoutParams).height = n14;
                }
                frameLayout.setLayoutParams(layoutParams);
                return;
            }
            serializable = new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            throw serializable;
        }
    }

    static /* synthetic */ void E(ShortTvImmVideoItemView shortTvImmVideoItemView, Integer n8, Integer n9, Integer object, int n10, Object object2) {
        if ((n10 &= 4) != 0) {
            object = (ViewGroup)shortTvImmVideoItemView.b.getRoot().getParent();
            if (object != null) {
                int n11 = ((View)object).getHeight();
                object = n11;
            } else {
                boolean bl = false;
                object = null;
            }
        }
        shortTvImmVideoItemView.D(n8, n9, (Integer)object);
    }

    private final void F(Subject object) {
        int n8;
        int n9;
        String string2;
        boolean n92 = ((Subject)object).getBuiltIn();
        if (n92) {
            Object object2 = o0.a(y0.c());
            boolean bl = false;
            String string3 = null;
            ShortTvImmVideoItemView$updateVideoInfo$1 shortTvImmVideoItemView$updateVideoInfo$1 = new ShortTvImmVideoItemView$updateVideoInfo$1((Subject)object, this, null);
            int n10 = 3;
            boolean bl2 = false;
            Object var8_15 = null;
            kotlinx.coroutines.i.d((n0)object2, null, null, shortTvImmVideoItemView$updateVideoInfo$1, n10, null);
            a$a a$a = lg.a.a;
            String string4 = this.a;
            object = ((Subject)object).getShortTVFirstEp();
            if (object != null && (object = ((ShortTVItem)object).getVideo()) != null && (object = ((Media)object).getCover()) != null) {
                string3 = ((Cover)object).getUrl();
            }
            object = new StringBuilder();
            object2 = "set info - cover = ";
            ((StringBuilder)object).append((String)object2);
            ((StringBuilder)object).append(string3);
            String string5 = ((StringBuilder)object).toString();
            int n11 = 4;
            a$a.f(a$a, string4, string5, false, n11, null);
        } else if ((object = ((Subject)object).getShortTVFirstEp()) != null && (object = ((ShortTVItem)object).getVideo()) != null && (object = ((Media)object).getCover()) != null && (string2 = ((Cover)object).getUrl()) != null && (object = this.g) != null && (object = ((Fragment)object).getActivity()) != null && (n9 = ((Activity)object).isFinishing()) != (n8 = 1)) {
            Object object3 = ej.f.a;
            b$a b$a = jn.b.e;
            n8 = b$a.a();
            int n12 = 12;
            Object var4_8 = null;
            object3 = ej.f$a.e((ej.f$a)object3, string2, n8, false, false, n12, null);
            object = Glide.with((FragmentActivity)object).load((String)object3);
            object3 = this.b.f;
            ((RequestBuilder)object).into((ImageView)object3);
        }
    }

    public static final /* synthetic */ void access$favoriteResultToast(ShortTvImmVideoItemView shortTvImmVideoItemView, String string2) {
        shortTvImmVideoItemView.n(string2);
    }

    public static final /* synthetic */ void access$finishAfterReport(ShortTvImmVideoItemView shortTvImmVideoItemView, String string2) {
        shortTvImmVideoItemView.o(string2);
    }

    public static final /* synthetic */ Subject access$getData$p(ShortTvImmVideoItemView shortTvImmVideoItemView) {
        return shortTvImmVideoItemView.f;
    }

    public static final /* synthetic */ g access$getOrPlayer$p(ShortTvImmVideoItemView shortTvImmVideoItemView) {
        return shortTvImmVideoItemView.k;
    }

    public static final /* synthetic */ PagerLayoutManager access$getPagerLayoutManager$p(ShortTvImmVideoItemView shortTvImmVideoItemView) {
        return shortTvImmVideoItemView.m;
    }

    public static final /* synthetic */ l0 access$getViewBinding$p(ShortTvImmVideoItemView shortTvImmVideoItemView) {
        return shortTvImmVideoItemView.b;
    }

    public static final /* synthetic */ boolean access$isHorizontalDragging$p(ShortTvImmVideoItemView shortTvImmVideoItemView) {
        return shortTvImmVideoItemView.s;
    }

    public static final /* synthetic */ AtomicBoolean access$isSeekToFinish$p(ShortTvImmVideoItemView shortTvImmVideoItemView) {
        return shortTvImmVideoItemView.C;
    }

    public static final /* synthetic */ void access$onSingleClick(ShortTvImmVideoItemView shortTvImmVideoItemView) {
        shortTvImmVideoItemView.w();
    }

    public static final /* synthetic */ void access$setContentVisibility(ShortTvImmVideoItemView shortTvImmVideoItemView, boolean bl) {
        shortTvImmVideoItemView.setContentVisibility(bl);
    }

    public static final /* synthetic */ void access$setHorizontalDragging$p(ShortTvImmVideoItemView shortTvImmVideoItemView, boolean bl) {
        shortTvImmVideoItemView.s = bl;
    }

    public static final /* synthetic */ void access$setNextSeekTo$p(ShortTvImmVideoItemView shortTvImmVideoItemView, long l8) {
        shortTvImmVideoItemView.D = l8;
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi)this.p.getValue();
    }

    public static /* synthetic */ boolean h(View view, MotionEvent motionEvent) {
        return ShortTvImmVideoItemView.r(view, motionEvent);
    }

    public static /* synthetic */ void i(ShortTvImmVideoItemView shortTvImmVideoItemView) {
        ShortTvImmVideoItemView.u(shortTvImmVideoItemView);
    }

    public static /* synthetic */ Unit j(ShortTvImmVideoItemView shortTvImmVideoItemView, uy.c c9) {
        return ShortTvImmVideoItemView.C(shortTvImmVideoItemView, c9);
    }

    public static /* synthetic */ void k(ShortTvImmVideoItemView shortTvImmVideoItemView, Ref$ObjectRef ref$ObjectRef, View view) {
        ShortTvImmVideoItemView.B(shortTvImmVideoItemView, ref$ObjectRef, view);
    }

    public static /* synthetic */ ILoginApi l() {
        return ShortTvImmVideoItemView.s();
    }

    public static /* synthetic */ void m(ShortTvImmVideoItemView shortTvImmVideoItemView) {
        ShortTvImmVideoItemView.x(shortTvImmVideoItemView);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final void n(String object) {
        Object object2;
        int n8;
        int n9;
        if (object == null) return;
        int n10 = ((String)object).hashCode();
        if (n10 != (n9 = -1550083459)) {
            n9 = -877500447;
            if (n10 != n9) {
                n9 = 525878142;
                if (n10 != n9 || (n8 = (int)(((String)object).equals(object2 = "favorite_add") ? 1 : 0)) == 0) return;
                n8 = com.transsnet.downloader.R$string.short_tv_favorite_toast;
                object = n8;
            } else {
                object2 = "favorite_fail";
                n8 = ((String)object).equals(object2) ? 1 : 0;
                if (n8 == 0) return;
                n8 = com.tn.lib.widget.R$string.failed_toast;
                object = n8;
            }
        } else {
            object2 = "favorite_cancel";
            n8 = ((String)object).equals(object2) ? 1 : 0;
            if (n8 == 0) return;
            n8 = com.transsnet.downloader.R$string.short_tv_favorite_remove_toast;
            object = n8;
        }
        if (object == null) return;
        n8 = ((Number)object).intValue();
        object2 = uh.b.a;
        ((uh.b$a)object2).d(n8);
    }

    private final void o(String object) {
        Object object2 = lg.a.a;
        String string2 = this.a;
        object = this.i;
        String[] stringArray = new StringBuilder();
        stringArray.append("finishAfterReport, position = ");
        stringArray.append(object);
        object = stringArray.toString();
        stringArray = new String[]{object};
        int n8 = 4;
        a$a.r((a$a)object2, string2, stringArray, false, n8, null);
        object = this.c;
        if (object != null && (object = ((x)object).o()) != null) {
            object2 = this.i;
            ((b0)object).q(object2);
        }
    }

    private final void p(Context context) {
        GestureDetector gestureDetector;
        ShortTvImmVideoItemView$c shortTvImmVideoItemView$c = new ShortTvImmVideoItemView$c(this);
        this.o = gestureDetector = new GestureDetector(context, shortTvImmVideoItemView$c);
        this.q();
    }

    private final void q() {
        Object object = this.getContext();
        VideoProgressDragGestureView videoProgressDragGestureView = this.b.x;
        Object object2 = new com.transsion.baseui.widget.f((Context)object, videoProgressDragGestureView);
        object = new ShortTvImmVideoItemView$d(this);
        ((com.transsion.baseui.widget.f)object2).s((f$a)object);
        object2 = this.b.o;
        object = new d2();
        ((View)object2).setOnTouchListener((View.OnTouchListener)object);
    }

    private static final boolean r(View view, MotionEvent motionEvent) {
        return true;
    }

    private static final ILoginApi s() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private final void setContentVisibility(boolean n8) {
        Group group = this.b.e;
        String string2 = "groupContent";
        Intrinsics.g(group, string2);
        n8 = n8 != 0 ? 0 : 8;
        ((View)group).setVisibility(n8);
    }

    public static /* synthetic */ void setData$default(ShortTvImmVideoItemView shortTvImmVideoItemView, Subject subject, Fragment fragment, Integer n8, String string2, String string3, boolean bl, int n9, Object object) {
        if ((n9 &= 0x20) != 0) {
            bl = false;
        }
        shortTvImmVideoItemView.setData(subject, fragment, n8, string2, string3, bl);
    }

    private final void setLoading(boolean bl) {
        Object object = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("setLoading:");
        charSequence.append(bl);
        charSequence.append("  ");
        charSequence.append(this);
        String string2 = charSequence.toString();
        int n8 = 4;
        a$a.l((a$a)object, "yy", string2, false, n8, null);
        object = "progressBar";
        charSequence = "clLoading";
        if (bl) {
            View view = this.b.c;
            Intrinsics.g(view, (String)charSequence);
            jg.c.k(view);
            view = this.b.m;
            Intrinsics.g(view, (String)object);
            jg.c.g(view);
            view = this.b.c;
            ((ClipLoading)view).start();
        } else {
            View view = this.b.m;
            Intrinsics.g(view, (String)object);
            jg.c.k(view);
            view = this.b.c;
            Intrinsics.g(view, (String)charSequence);
            jg.c.g(view);
            view = this.b.c;
            ((ClipLoading)view).stop();
        }
    }

    private final void t(long l8) {
        long l9;
        long l10;
        long l11;
        boolean bl;
        Object object = this.h;
        Object object2 = Boolean.TRUE;
        boolean bl2 = Intrinsics.c(object, object2);
        if (bl2 && (bl = ((ShortTvImmVideoHelper)(object2 = ((ShortTvImmVideoHelper$a)(object = ShortTvImmVideoHelper.k)).a())).s()) && (l11 = (l10 = l8 - (l9 = 1000L)) == 0L ? 0 : (l10 < 0L ? -1 : 1)) >= 0) {
            ((ShortTvImmVideoHelper$a)object).a().A();
            ImmVideoGuideView immVideoGuideView = ImmVideoGuideView.Companion.a(this);
            c2 c22 = new c2(this);
            long l12 = 5000L;
            immVideoGuideView.postDelayed(c22, l12);
            this.n = immVideoGuideView;
        }
    }

    private static final void u(ShortTvImmVideoItemView viewGroup) {
        viewGroup = ((ShortTvImmVideoItemView)viewGroup).n;
        if (viewGroup != null) {
            ((ImmVideoGuideView)viewGroup).removeGuide();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void v(View view) {
        Exception exception2;
        block11: {
            Object object;
            Object object2;
            long l8;
            ShortTvImmVideoItemView shortTvImmVideoItemView = this;
            String string2 = "share";
            Object object3 = com.transsion.baseui.util.c.a;
            int n8 = view.getId();
            int n9 = ((com.transsion.baseui.util.c)object3).a(n8, l8 = 500L);
            if (n9 != 0) {
                return;
            }
            object3 = this.e;
            if (object3 == null) {
                object3 = this.getLoginApi();
                if (object3 != null) {
                    object3.i();
                }
                object2 = ShareDialogFragment.s;
                object = PostType.SHORT_TV_TYPE;
                object3 = shortTvImmVideoItemView.f;
                Object object4 = null;
                if (object3 != null) {
                    object3 = ((Subject)object3).getSubjectId();
                } else {
                    n9 = 0;
                    object3 = null;
                }
                String string3 = ReportType.SUBJECT.getValue();
                Object object5 = shortTvImmVideoItemView.f;
                Object object6 = object5 != null ? (object5 = ((Subject)object5).getTitle()) : null;
                object5 = shortTvImmVideoItemView.f;
                if (object5 != null) {
                    object4 = ((Subject)object5).getOps();
                }
                String string4 = object4;
                object4 = view.getContext();
                int n10 = R$string.save_video;
                String string5 = ((Context)object4).getString(n10);
                object5 = "";
                String string6 = "";
                String string7 = "postdetail";
                object4 = object3;
                shortTvImmVideoItemView.e = object3 = ((ShareDialogFragment$a)object2).a((PostType)((Object)object), (String)object3, (String)object5, string3, (String)object6, string6, false, false, false, string7, string4, string5);
                if (object3 != null) {
                    object2 = new ShortTvImmVideoItemView$e(shortTvImmVideoItemView);
                    ((ShareDialogFragment)object3).G0((com.transsion.share.share.a)object2);
                }
            }
            try {
                int n11;
                object3 = shortTvImmVideoItemView.g;
                if (object3 == null) return;
                n9 = ((Fragment)object3).isAdded();
                if (n9 != (n8 = 1)) return;
                object3 = shortTvImmVideoItemView.g;
                if (object3 == null) return;
                if ((object3 = ((Fragment)object3).getChildFragmentManager()) == null) return;
                ((FragmentManager)object3).g0();
                object = shortTvImmVideoItemView.e;
                if (object != null && (n11 = ((Fragment)object).isAdded()) == n8) {
                    return;
                }
            }
            catch (Exception exception2) {
                break block11;
            }
            object2 = ((FragmentManager)object3).k0(string2);
            if (object2 != null) {
                return;
            }
            object2 = shortTvImmVideoItemView.e;
            if (object2 == null) return;
            ((DialogFragment)object2).show((FragmentManager)object3, string2);
            return;
        }
        exception2.printStackTrace();
    }

    private final void w() {
        int n8;
        Object object = this.b.c;
        String string2 = "clLoading";
        Intrinsics.g(object, string2);
        int n9 = ((View)object).getVisibility();
        if (n9 == 0) {
            return;
        }
        object = this.k;
        if (object != null && (n9 = (int)(object.isPlaying() ? 1 : 0)) == (n8 = 1)) {
            object = this.q;
            if (object != null) {
                ((b)object).b();
            }
            if ((object = this.k) != null) {
                object.pause();
            }
            this.r = n8;
        } else {
            object = this.q;
            if (object != null) {
                ((b)object).c();
            }
            if ((object = this.k) != null) {
                object.play();
            }
            n9 = 0;
            object = null;
            this.r = false;
        }
    }

    private static final void x(ShortTvImmVideoItemView object) {
        boolean bl;
        boolean bl2;
        Fragment fragment = ((ShortTvImmVideoItemView)object).g;
        if (fragment != null && (bl2 = fragment.isVisible()) == (bl = true) && (object = ((ShortTvImmVideoItemView)object).k) != null) {
            object.play();
        }
    }

    private static final x y(Lazy lazy) {
        return (x)lazy.getValue();
    }

    private static final ShortTvPlayListViewModel z(Lazy lazy) {
        return (ShortTvPlayListViewModel)lazy.getValue();
    }

    public final void addVideoView(View object, Video serializable, int n8) {
        if (object == null) {
            return;
        }
        int n9 = -1;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(n9, n9);
        FrameLayout frameLayout = this.b.d;
        frameLayout.addView((View)object, layoutParams);
        if (serializable != null) {
            object = serializable.getWidth();
            serializable = serializable.getHeight();
            Integer n10 = n8;
            this.D((Integer)object, (Integer)serializable, n10);
        }
    }

    public final void app2Background() {
        b b9 = this.q;
        if (b9 != null) {
            boolean bl = true;
            b9.d(bl);
        }
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, d d9) {
        com.transsion.player.orplayer.f$a.a(this, bl, n8, n9, d9);
    }

    public final Integer getPosition() {
        return this.i;
    }

    public void initPlayer() {
        com.transsion.player.orplayer.f$a.b(this);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e e9) {
        com.transsion.player.orplayer.f$a.c(this, e9);
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        u u8 = this.g;
        if (u8 != null && (u8 = u8.getViewLifecycleOwner()) != null) {
            Object object = this.G;
            Object object2 = this.d;
            object2 = object2 != null && (object2 = ((ShortTvPlayListViewModel)object2).f()) != null ? (String)((LiveData)object2).f() : null;
            ((ShortTvImmVideoItemView$b)object).b((String)object2);
            object = this.d;
            if (object != null && (object = ((ShortTvPlayListViewModel)object).f()) != null) {
                object2 = this.G;
                ((LiveData)object).j(u8, (c0)object2);
            }
        }
    }

    public void onBufferedPosition(long l8, e e9) {
        com.transsion.player.orplayer.f$a.d(this, l8, e9);
    }

    public void onClick(View object) {
        block10: {
            Object object2;
            int n8;
            String string2;
            int n9;
            block12: {
                int n10;
                int n11;
                block11: {
                    block9: {
                        n9 = 0;
                        string2 = null;
                        if (object != null) {
                            n8 = ((View)object).getId();
                            object2 = n8;
                        } else {
                            n8 = 0;
                            object2 = null;
                        }
                        n11 = R$id.iv_share;
                        if (object2 == null || (n10 = ((Integer)object2).intValue()) != n11) break block9;
                        this.v((View)object);
                        break block10;
                    }
                    n11 = R$id.tv_short_tv_ep;
                    if (object2 == null || (n10 = ((Integer)object2).intValue()) != n11) break block11;
                    object = this.g;
                    if (object != null) {
                        ((Fragment)object).getContext();
                    }
                    break block10;
                }
                n11 = R$id.iv_download;
                if (object2 != null && (n10 = ((Integer)object2).intValue()) == n11) break block12;
                n11 = R$id.iv_short_cover;
                if (object2 != null && (n10 = ((Integer)object2).intValue()) == n11) break block12;
                n11 = R$id.tv_title;
                if (object2 != null && (n10 = ((Integer)object2).intValue()) == n11) break block12;
                n11 = R$id.tv_desc;
                if (object2 == null || (n8 = ((Integer)object2).intValue()) != n11) break block10;
            }
            DownloadManagerApi downloadManagerApi = DownloadManagerApi.j.a();
            object2 = this.getContext();
            Intrinsics.f(object2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            Object object3 = object2;
            object3 = (FragmentActivity)object2;
            object2 = this.f;
            if (object2 != null) {
                string2 = ((Subject)object2).getOps();
            }
            String string3 = string2;
            n9 = ((View)object).getId();
            n8 = R$id.iv_download;
            boolean bl = false;
            String string4 = null;
            boolean bl2 = true;
            boolean bl3 = n9 == n8 ? bl2 : false;
            Subject subject = this.f;
            int n12 = ((View)object).getId();
            if (n12 != (n9 = R$id.iv_download)) {
                bl = bl2;
            }
            Boolean bl4 = bl;
            int n13 = 128;
            string4 = "shorttv_detail_video";
            String string5 = "";
            String string6 = "download_subject";
            DownloadManagerApi.e0(downloadManagerApi, (FragmentActivity)object3, string4, string5, string3, string6, bl3, subject, null, bl4, n13, null);
        }
    }

    public void onCompletion(e object) {
        Object object2 = lg.a.a;
        String string2 = this.a;
        String[] stringArray = new String[]{"player- onCompletion"};
        int n8 = 4;
        a$a.r((a$a)object2, string2, stringArray, false, n8, null);
        object = this.f;
        if (object != null) {
            int n9;
            object = ((Subject)object).getSubjectType();
            object2 = SubjectType.SHORT_TV;
            int n10 = ((SubjectType)((Object)object2)).getValue();
            if (object != null && (n9 = ((Integer)object).intValue()) == n10 && (object = this.g) != null && (object = ((Fragment)object).getContext()) != null && (object = this.f) != null && (n10 = (int)(((Subject)object).getDeleted() ? 1 : 0)) == 0) {
                object2 = this.q;
                if (object2 != null) {
                    string2 = null;
                    ((b)object2).d(false);
                }
                if ((object2 = ((Subject)object).getTrailer()) != null) {
                    object2 = ((Trailer)object2).getVideoAddress();
                } else {
                    n10 = 0;
                    object2 = null;
                }
                if (object2 == null && (object = ((Subject)object).getShortTVFirstEp()) != null) {
                    ((ShortTVItem)object).getEp();
                }
                if ((object = this.k) != null) {
                    long l8 = 0L;
                    object.seekTo(l8);
                }
            }
        }
    }

    protected void onDetachedFromWindow() {
        ShortTvImmVideoItemView$b shortTvImmVideoItemView$b;
        super.onDetachedFromWindow();
        Object object = this.d;
        if (object != null && (object = ((ShortTvPlayListViewModel)object).f()) != null) {
            shortTvImmVideoItemView$b = null;
            ((b0)object).q(null);
        }
        if ((object = this.d) != null && (object = ((ShortTvPlayListViewModel)object).f()) != null) {
            shortTvImmVideoItemView$b = this.G;
            ((LiveData)object).o(shortTvImmVideoItemView$b);
        }
    }

    public void onFocusChange(boolean bl) {
        com.transsion.player.orplayer.f$a.g(this, bl);
    }

    public void onIsPlayingChanged(boolean bl) {
        com.transsion.player.orplayer.f$a.h(this, bl);
    }

    public void onLoadingBegin(e object) {
        object = this.q;
        if (object != null) {
            ((b)object).h();
        }
        this.setLoading(true);
    }

    public void onLoadingEnd(e object) {
        object = this.q;
        if (object != null) {
            ((b)object).i();
        }
        this.setLoading(false);
    }

    public void onLoadingProgress(int n8, float f9, e e9) {
        com.transsion.player.orplayer.f$a.m(this, n8, f9, e9);
    }

    public void onLoopingStart() {
        b b9 = this.q;
        if (b9 != null) {
            b9.j();
        }
    }

    public void onMediaItemTransition(String object) {
        com.transsion.player.orplayer.f$a.p(this, (String)object);
        object = this.f;
        if (object != null) {
            int n8;
            object = ((Subject)object).getSubjectType();
            Object object2 = SubjectType.SHORT_TV;
            int n9 = ((SubjectType)((Object)object2)).getValue();
            if (object != null && (n8 = ((Integer)object).intValue()) == n9 && (object = this.g) != null && (object = ((Fragment)object).getContext()) != null && (object = this.f) != null) {
                object2 = this.q;
                if (object2 != null) {
                    ((b)object2).d(false);
                }
                if ((object2 = ((Subject)object).getTrailer()) != null) {
                    object2 = ((Trailer)object2).getVideoAddress();
                } else {
                    n9 = 0;
                    object2 = null;
                }
                if (object2 == null && (object = ((Subject)object).getShortTVFirstEp()) != null) {
                    ((ShortTVItem)object).getEp();
                }
                if ((object = this.k) != null) {
                    object.pause();
                }
            }
        }
    }

    public void onPlayError(PlayError object, e object2) {
        long l8;
        Intrinsics.h(object, "errorInfo");
        Object object3 = this.C;
        boolean bl = true;
        ((AtomicBoolean)object3).set(bl);
        this.D = l8 = 0L;
        object3 = this.q;
        if (object3 != null) {
            ((b)object3).k((PlayError)object);
        }
        object3 = lg.a.a;
        String string2 = this.a;
        Integer n8 = ((PlayError)object).getErrorCode();
        object = ((PlayError)object).getErrorMessage();
        object2 = object2 != null ? ((e)object2).k() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> IPlayerListener --> onPlayError()  errorCode:");
        stringBuilder.append(n8);
        stringBuilder.append(" errorMessage:");
        stringBuilder.append((String)object);
        stringBuilder.append(" url:");
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> \u77ed\u64ad\u653e\u5931\u8d25\u4e86");
        object = stringBuilder.toString();
        ((a$a)object3).i("i_media", (String)object, bl);
    }

    public void onPlayErrorChangePayer(TnPlayerType tnPlayerType, e e9) {
        com.transsion.player.orplayer.f$a.s(this, tnPlayerType, e9);
    }

    public void onPlayerRelease(e e9) {
        this.C.set(true);
        this.D = 0L;
    }

    public void onPlayerReset() {
        String string2;
        long l8;
        Object object = lg.a.a;
        Object object2 = this.a;
        int n8 = 4;
        a$a.f((a$a)object, (String)object2, "player- onPlayerReset", false, n8, null);
        object = null;
        this.H = false;
        int n9 = 1;
        this.F = n9;
        AtomicBoolean atomicBoolean = this.C;
        atomicBoolean.set(n9 != 0);
        this.D = l8 = 0L;
        this.setKeepScreenOn(false);
        this.r = false;
        Object object3 = this.q;
        if (object3 != null) {
            com.transsion.postdetail.layer.b.e((b)object3, false, n9, null);
        }
        if ((object = this.f) != null && (object = ((Subject)object).getShortTVFirstEp()) != null && (object = ((ShortTVItem)object).getVideo()) != null && (object = ((Media)object).getVideoAddress()) != null && (object = ((Video)object).getUrl()) != null) {
            object2 = ShortTvImmVideoHelper.k.a().o();
            n8 = this.b.m.getProgress();
            long l9 = n8;
            object3 = l9;
            object = (Long)object2.put(object, object3);
        }
        if ((object = this.k) != null) {
            object.removePlayerListener(this);
        }
        if ((object = this.f) != null && (n9 = (int)(((Subject)object).getDeleted() ? 1 : 0)) != 0 && (string2 = ((com.transsion.postdetail.control.a$a)(object2 = com.transsion.postdetail.control.a.o)).a((Subject)object)) != null && (object2 = this.k) != null) {
            Object object4 = (object = ((Subject)object).getShortTVFirstEp()) != null ? (object = ((ShortTVItem)object).getId()) : null;
            int n10 = 24;
            object3 = new e((String)object4, string2, 0, null, null, n10, null);
            object2.removeDataSource((e)object3);
        }
        object = this.b.f;
        Intrinsics.g(object, "ivCover");
        jg.c.k((View)object);
        object = this.b.h;
        Intrinsics.g(object, "ivPause");
        jg.c.g((View)object);
        object = this.b.o;
        object2 = "seekBar";
        Intrinsics.g(object, (String)object2);
        jg.c.g((View)object);
        object = this.n;
        if (object != null) {
            ((ImmVideoGuideView)object).removeGuide();
        }
        this.k = null;
        this.l = null;
        this.m = null;
        this.u = l8;
    }

    public void onPrepare(e e9) {
        int n8 = this.H;
        if (n8 == 0) {
            int n9;
            int n10;
            this.H = n8 = 1;
            Object object = this.k;
            Object object2 = null;
            if (object != null) {
                long l8 = object.getDuration();
                n10 = (int)l8;
            } else {
                n10 = 0;
                object = null;
            }
            a$a a$a = lg.a.a;
            Object object3 = new StringBuilder();
            String string2 = "shorttv.here.duration: ";
            ((StringBuilder)object3).append(string2);
            ((StringBuilder)object3).append(n10);
            object3 = ((StringBuilder)object3).toString();
            int n11 = 2;
            CharSequence charSequence = null;
            a$a.g(a$a, (String)object3, false, n11, null);
            this.b.m.setMax(n10);
            object2 = this.b.o;
            ((ProgressBar)object2).setMax(n10);
            object = this.f;
            if (object != null && (object = ((Subject)object).getShortTVFirstEp()) != null && (object = ((ShortTVItem)object).getVideo()) != null && (object = ((Media)object).getVideoAddress()) != null && (object = ((Video)object).getUrl()) != null) {
                object2 = ShortTvImmVideoHelper.k.a().o();
                object = (Long)object2.get(object);
                long l9 = 0L;
                long l10 = object != null ? (Long)object : l9;
                string2 = this.a;
                int n12 = this.b.m.getMax();
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append("player- onPrepare, duration = ");
                ((StringBuilder)charSequence).append(n12);
                ((StringBuilder)charSequence).append(", progress = ");
                ((StringBuilder)charSequence).append(l10);
                charSequence = ((StringBuilder)charSequence).toString();
                n9 = 4;
                object3 = a$a;
                a$a.f(a$a, string2, (String)charSequence, false, n9, null);
                n12 = l10 == l9 ? 0 : (l10 < l9 ? -1 : 1);
                if (n12 >= 0) {
                    this.u = l10;
                    object3 = this.b.m;
                    n11 = (int)l10;
                    ((ProgressBar)object3).setProgress(n11);
                    this.b.o.setProgress(n11);
                    object3 = this.k;
                    if (object3 != null) {
                        object3.seekTo(l10);
                    }
                }
            }
            if ((n10 = (int)(this.r ? 1 : 0)) == 0 && (n10 = (int)(this.t ? 1 : 0)) == 0 && (object = this.g) != null && (n10 = (int)(((Fragment)object).isVisible() ? 1 : 0)) == n8) {
                string2 = this.a;
                n9 = 4;
                charSequence = "player- onPrepare\uff0c play~";
                object3 = a$a;
                a$a.f(a$a, string2, (String)charSequence, false, n9, null);
                object = this.k;
                if (object != null) {
                    object.play();
                }
            }
            this.setKeepScreenOn(n8 != 0);
        }
    }

    public void onProgress(long l8, e object) {
        Object object2 = this.C;
        boolean n8 = ((AtomicBoolean)object2).get();
        if (!n8) {
            return;
        }
        boolean bl = this.s;
        if (bl) {
            return;
        }
        object2 = ap.b.a;
        boolean bl2 = ((ap.b)object2).b();
        if (bl2 && object != null) {
            object = ((e)object).e();
            object2 = this.f;
            if (object2 != null && (object2 = ((Subject)object2).getShortTVFirstEp()) != null) {
                object2 = ((ShortTVItem)object2).getId();
            } else {
                boolean bl3 = false;
                object2 = null;
            }
            boolean bl4 = Intrinsics.c(object, object2);
            if (!bl4) {
                object2 = lg.a.a;
                String string2 = this.a;
                a$a.f((a$a)object2, string2, "onProgress- vid \u4e0d\u540c, return", false, 4, null);
                return;
            }
        }
        if ((object = this.q) != null) {
            ((b)object).l(l8);
        }
        object = this.b.m;
        int n9 = (int)l8;
        ((ProgressBar)object).setProgress(n9);
        this.b.o.setProgress(n9);
        this.t(l8);
    }

    public void onRenderFirstFrame() {
        Object object = lg.a.a;
        String string2 = this.a;
        int n8 = 4;
        String string3 = "player- onRenderFirstFrame";
        a$a.f((a$a)object, string2, string3, false, n8, null);
        object = this.b.f;
        string2 = "ivCover";
        Intrinsics.g(object, string2);
        jg.c.g((View)object);
        object = this.q;
        if (object != null) {
            ((b)object).m();
        }
        this.setLoading(false);
    }

    public void onSetDataSource() {
        this.F = false;
        AtomicBoolean atomicBoolean = this.C;
        boolean bl = true;
        atomicBoolean.set(bl);
        this.D = 0L;
        this.setLoading(bl);
    }

    public void onStateChanged(u object, Lifecycle$Event object2) {
        Object object3 = "source";
        Intrinsics.h(object, (String)object3);
        Intrinsics.h(object2, "event");
        object = ShortTvImmVideoItemView$a.a;
        int n8 = ((Enum)object2).ordinal();
        Object object4 = object[n8];
        n8 = 1;
        if (object4 != n8) {
            n8 = 2;
            if (object4 != n8) {
                n8 = 3;
                if (object4 != n8) {
                    n8 = 5;
                    if (object4 == n8) {
                        object = this.g;
                        if (object != null && (object = ((Fragment)object).getLifecycle()) != null) {
                            ((Lifecycle)object).d(this);
                        }
                        if ((object = this.q) != null) {
                            ((b)object).p();
                        }
                    }
                } else {
                    object = this.f;
                    if (object != null && (object = ((Subject)object).getShortTVFirstEp()) != null && (object = ((ShortTVItem)object).getVideo()) != null && (object = ((Media)object).getVideoAddress()) != null && (object = ((Video)object).getUrl()) != null) {
                        object2 = ShortTvImmVideoHelper.k.a().o();
                        int n9 = this.b.m.getProgress();
                        long l8 = n9;
                        object3 = l8;
                        object = (Long)object2.put(object, object3);
                    }
                }
            } else {
                object = null;
                this.t = false;
                object4 = this.r;
                if (object4 == false) {
                    object = this.g;
                    if (object != null && (object4 = (Object)((Fragment)object).isVisible()) == false) {
                        object = new a2(this);
                        this.post((Runnable)object);
                    } else {
                        object = this.k;
                        if (object != null) {
                            object.play();
                        }
                    }
                }
            }
        } else {
            this.t = n8;
            object3 = lg.a.a;
            String string2 = this.a;
            int n10 = 4;
            String string3 = "player- onPause";
            a$a.f((a$a)object3, string2, string3, false, n10, null);
            object = this.k;
            if (object != null) {
                object.pause();
            }
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean bl;
        boolean bl2;
        Intrinsics.h(motionEvent, "event");
        GestureDetector gestureDetector = this.o;
        if (gestureDetector == null || (bl2 = gestureDetector.onTouchEvent(motionEvent)) != (bl = true)) {
            bl = super.onTouchEvent(motionEvent);
        }
        return bl;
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

    public void onVideoPause(e object) {
        Object object2 = lg.a.a;
        String string2 = this.a;
        int n8 = 4;
        String string3 = "player- onVideoPause";
        a$a.f((a$a)object2, string2, string3, false, n8, null);
        object = this.b.h;
        Intrinsics.g(object, "ivPause");
        jg.c.k((View)object);
        object = this.b.o;
        Intrinsics.g(object, "seekBar");
        jg.c.k((View)object);
        object = this.b.m;
        object2 = "progressBar";
        Intrinsics.g(object, (String)object2);
        jg.c.g((View)object);
        object = this.q;
        if (object != null) {
            ((b)object).n();
        }
        this.setKeepScreenOn(false);
    }

    public void onVideoSizeChanged(int n8, int n9) {
        com.transsion.player.orplayer.f$a.H(this, n8, n9);
        Integer n10 = n8;
        Integer n11 = n9;
        ShortTvImmVideoItemView.E(this, n10, n11, null, 4, null);
    }

    public void onVideoStart(e object) {
        a$a a$a = lg.a.a;
        String string2 = this.a;
        int n8 = 4;
        String string3 = "player- onVideoStart";
        a$a.f(a$a, string2, string3, false, n8, null);
        object = this.q;
        if (object != null) {
            ((b)object).o();
        }
        object = this.b.h;
        Intrinsics.g(object, "ivPause");
        jg.c.g((View)object);
        object = this.b.o;
        Intrinsics.g(object, "seekBar");
        jg.c.g((View)object);
        this.setLoading(false);
        this.setKeepScreenOn(true);
    }

    public final void setData(Subject subject, Fragment fragment, Integer n8, String string2, String string3, boolean bl) {
        int n9;
        Object object;
        ShortTvImmVideoItemView shortTvImmVideoItemView = this;
        Object object2 = subject;
        Object object3 = fragment;
        Object object4 = string2;
        boolean bl2 = bl;
        Intrinsics.h(subject, "item");
        Intrinsics.h(fragment, "fragment");
        Object object5 = new b();
        this.q = object5;
        ((b)object5).s(string2);
        object5 = this.q;
        if (object5 != null) {
            object = string3;
            ((b)object5).r(string3);
        }
        if ((object5 = shortTvImmVideoItemView.q) != null) {
            object = SubjectType.SHORT_TV;
            int n10 = ((SubjectType)((Object)object)).getValue();
            ((b)object5).y(n10);
        }
        Object object6 = object5;
        int n11 = 1;
        int n12 = -1;
        object5 = new PostSubjectItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, false, null, false, null, false, false, false, false, null, n12, n11, null);
        ((PostSubjectItem)object5).setSubject((Subject)object2);
        object = subject.getOps();
        ((PostSubjectItem)object5).setOps((String)object);
        ((PostSubjectItem)object5).setItemType("7");
        object = shortTvImmVideoItemView.q;
        if (object != null) {
            object6 = "";
            ((b)object).x((String)object6, (PostSubjectItem)object5);
        }
        shortTvImmVideoItemView.g = object3;
        shortTvImmVideoItemView.h = object5 = shortTvImmVideoItemView.h;
        shortTvImmVideoItemView.j = object4;
        object4 = n8;
        shortTvImmVideoItemView.i = n8;
        shortTvImmVideoItemView.E = bl2;
        fragment.getLifecycle().a(shortTvImmVideoItemView);
        object4 = new ShortTvImmVideoItemView$setData$$inlined$viewModels$default$1((Fragment)object3);
        object5 = Reflection.b(x.class);
        object = new ShortTvImmVideoItemView$setData$$inlined$viewModels$default$2((Function0)object4);
        object6 = new ShortTvImmVideoItemView$setData$$inlined$viewModels$default$3((Function0)object4, (Fragment)object3);
        shortTvImmVideoItemView.c = object4 = ShortTvImmVideoItemView.y(FragmentViewModelLazyKt.a((Fragment)object3, (KClass)object5, (Function0)object, (Function0)object6));
        object4 = new ShortTvImmVideoItemView$setData$$inlined$viewModels$default$4((Fragment)object3);
        object5 = Reflection.b(ShortTvPlayListViewModel.class);
        object = new ShortTvImmVideoItemView$setData$$inlined$viewModels$default$5((Function0)object4);
        object6 = new ShortTvImmVideoItemView$setData$$inlined$viewModels$default$6((Function0)object4, (Fragment)object3);
        shortTvImmVideoItemView.d = object3 = ShortTvImmVideoItemView.z(FragmentViewModelLazyKt.a((Fragment)object3, (KClass)object5, (Function0)object, (Function0)object6));
        shortTvImmVideoItemView.f = object2;
        this.F(subject);
        if (bl2 && (n9 = (object2 = shortTvImmVideoItemView.b.n.getLayoutParams()) instanceof ConstraintLayout$b) != 0) {
            object2 = (ConstraintLayout$b)object2;
            float f9 = 16.0f;
            ((ViewGroup.MarginLayoutParams)object2).bottomMargin = n9 = a0.a(f9);
        }
        this.A();
    }

    public void setOnSeekCompleteListener() {
        com.transsion.player.orplayer.f$a.K(this);
        Object object = this.C;
        boolean bl = true;
        ((AtomicBoolean)object).set(bl);
        long l8 = this.D;
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 > 0) {
            a$a a$a = lg.a.a;
            String string2 = this.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("seek OnSeekComplete\uff0cnextSeekTo:");
            stringBuilder.append(l8);
            object = stringBuilder.toString();
            String[] stringArray = new String[]{object};
            int n8 = 4;
            a$a.r(a$a, string2, stringArray, false, n8, null);
            object = this.k;
            if (object != null) {
                long l11 = this.D;
                object.seekTo(l11);
            }
            this.D = l9;
        }
    }

    public final void setPagerLayoutManager(PagerLayoutManager pagerLayoutManager) {
        Intrinsics.h(pagerLayoutManager, "pagerLayoutManager");
        this.m = pagerLayoutManager;
    }

    public final void setPlayer(g g9, ORPlayerView object) {
        Intrinsics.h(g9, "orPlayer");
        String string2 = "orPlayerView";
        Intrinsics.h(object, string2);
        this.k = g9;
        this.l = object;
        object = this.q;
        if (object != null) {
            ((b)object).v(g9);
        }
    }

    public final void setPosition(Integer n8) {
        this.i = n8;
    }

    public final void setVideoUrl(String string2) {
        Intrinsics.h(string2, "url");
        b b9 = this.q;
        if (b9 != null) {
            b9.A(string2);
        }
    }

    public final void videoStartPrepare(String object) {
        Intrinsics.h(object, "pageFrom");
        this.B = object;
        Object object2 = this.q;
        if (object2 != null) {
            ((b)object2).t((String)object);
        }
        if ((object = this.q) != null) {
            ((b)object).g();
        }
        if ((object = this.q) != null) {
            object2 = null;
            ((b)object).a(0, 0);
        }
        if ((object = this.q) != null) {
            object2 = this.i;
            ((b)object).w((Integer)object2);
        }
    }
}

