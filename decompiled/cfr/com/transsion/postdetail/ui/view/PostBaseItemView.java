/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$s;
import com.blankj.utilcode.util.c0;
import com.blankj.utilcode.util.y;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.widget.R$drawable;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.b;
import com.transsion.baseui.util.j;
import com.transsion.baseui.util.l;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.FirstFrame;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.moviedetailapi.g;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.bean.CommentLikeBody;
import com.transsion.postdetail.helper.NegativeFeedbackHelper;
import com.transsion.postdetail.ui.adapter.RoomPostContentImageAdapter;
import com.transsion.postdetail.ui.view.PostBaseItemView$a;
import com.transsion.postdetail.ui.view.PostBaseItemView$setBottomRoomModuleData$1;
import com.transsion.postdetail.ui.view.PostBaseItemView$setBottomSubjectModuleData$1;
import com.transsion.postdetail.ui.view.PostBaseItemView$setHeaderPostData$1;
import com.transsion.postdetail.ui.view.PostBaseItemView$setPostVideo$2$1$1;
import com.transsion.postdetail.ui.view.PostDetailItemView;
import com.transsion.postdetail.ui.view.a1;
import com.transsion.postdetail.ui.view.e0;
import com.transsion.postdetail.ui.view.f0;
import com.transsion.postdetail.ui.view.g0;
import com.transsion.postdetail.ui.view.h0;
import com.transsion.postdetail.ui.view.i0;
import com.transsion.postdetail.ui.view.j0;
import com.transsion.postdetail.ui.view.k0;
import com.transsion.postdetail.ui.view.l0;
import com.transsion.postdetail.ui.view.m0;
import com.transsion.postdetail.ui.view.n0;
import com.transsion.postdetail.ui.view.o0;
import com.transsion.postdetail.ui.view.p0;
import com.transsion.postdetail.ui.view.q0;
import com.transsion.postdetail.ui.view.r0;
import com.transsion.postdetail.ui.view.s0;
import com.transsion.postdetail.ui.view.t0;
import com.transsion.postdetail.ui.view.u0;
import com.transsion.postdetail.ui.view.v0;
import com.transsion.postdetail.ui.view.w0;
import com.transsion.postdetail.ui.view.x0;
import com.transsion.postdetail.ui.view.y0;
import com.transsion.postdetail.ui.view.z0;
import com.transsion.postdetail.util.n;
import com.transsion.postdetail.video.PostFeedVideoView;
import com.transsion.postdetail.viewmodel.CommentViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import lg.a$a;
import nh.m;
import so.w;
import uh.b$a;

public abstract class PostBaseItemView
extends ConstraintLayout {
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final w g;
    private RecyclerView$s h;
    private CommentViewModel i;
    private boolean j;
    private String k;
    private String l;
    private String m;
    private String n;
    private Function0 o;
    private Function0 p;

    public PostBaseItemView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public PostBaseItemView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public PostBaseItemView(Context object, AttributeSet object2, int n8) {
        int n9;
        int n10;
        String string2 = "context";
        Intrinsics.h(object, string2);
        super((Context)object, (AttributeSet)object2, n8);
        this.a = n10 = dk.a.b(36);
        this.b = n10 = dk.a.b(16);
        this.c = n10 = dk.a.b(32);
        object = this.getContext();
        object2 = "getContext(...)";
        Intrinsics.g(object, (String)object2);
        n10 = com.transsion.baseui.util.b.a((Context)object) ? 1 : 0;
        if (n10 != 0) {
            n10 = dk.a.b(300);
        } else {
            n10 = y.e();
            n9 = dk.a.b(72);
            n10 -= n9;
        }
        this.d = n10;
        this.e = n10 = dk.a.b(78);
        this.f = n10 = dk.a.b(280);
        object = this.getContext();
        n9 = R$layout.item_provider_room_post_base_layout;
        View.inflate((Context)object, n9, this);
        n10 = dk.a.b(4);
        this.setPadding(0, 0, 0, n10);
        object = w.a(this);
        Intrinsics.g(object, "bind(...)");
        this.g = object;
    }

    public static /* synthetic */ void A(Function0 function0, View view) {
        PostBaseItemView.b0(function0, view);
    }

    public static /* synthetic */ void B(Function0 function0, View view) {
        PostBaseItemView.j0(function0, view);
    }

    public static /* synthetic */ void C(Function0 function0, View view) {
        PostBaseItemView.n0(function0, view);
    }

    public static /* synthetic */ void D(Function0 function0, View view) {
        PostBaseItemView.f0(function0, view);
    }

    private final void F(CommentBean object, PostSubjectItem object2) {
        Object object3 = nh.m.a;
        boolean bl = ((m)object3).e();
        if (!bl) {
            object = uh.b.a;
            int n8 = R$string.base_net_err;
            ((b$a)object).d(n8);
            return;
        }
        object3 = ((CommentBean)object).getLikeStatu();
        Object object4 = Boolean.TRUE;
        bl = Intrinsics.c(object3, object4);
        Object object5 = this.g.h;
        int n9 = 1;
        if (object5 != null) {
            boolean bl2 = ((View)object5).isEnabled();
            if (bl2) {
                ((View)object5).setEnabled(false);
                object4 = Boolean.FALSE;
                ((CommentBean)object).setLikeStatu((Boolean)object4);
                int n10 = ((CommentBean)object).getLikeCnt();
                if (n10 > 0) {
                    n10 = ((CommentBean)object).getLikeCnt() + -1;
                    ((CommentBean)object).setLikeCnt(n10);
                }
            } else {
                ((View)object5).setEnabled(n9 != 0);
                ((CommentBean)object).setLikeStatu((Boolean)object4);
                int n11 = ((CommentBean)object).getLikeCnt() + n9;
                ((CommentBean)object).setLikeCnt(n11);
            }
        }
        if ((object4 = this.g.t) != null) {
            int n12 = ((CommentBean)object).getLikeCnt();
            if (n12 == 0) {
                object5 = "";
            } else {
                n12 = ((CommentBean)object).getLikeCnt();
                long l8 = n12;
                object5 = com.transsion.baseui.util.j.a(l8);
            }
            ((TextView)object4).setText((CharSequence)object5);
        }
        if ((object4 = ((CommentBean)object).getCommentId()) != null) {
            object5 = this.i;
            if (object5 == null) {
                this.G();
            }
            Object object6 = bl ? 1 : 0;
            object5 = new CommentLikeBody((String)object4, (Integer)object6);
            object6 = bl ? "dislike_hot_comment" : "like_hot_comment";
            this.I((String)object6, (PostSubjectItem)object2);
            int n13 = ((CommentBean)object).getLikeCnt();
            object2 = new in.b(bl ^= n9, (String)object4, n13);
            object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            object3 = in.b.class.getName();
            object4 = "getName(...)";
            Intrinsics.g(object3, (String)object4);
            long l9 = 0L;
            ((FlowEventBus)object).postEvent((String)object3, object2, l9);
            object = this.i;
            if (object != null) {
                ((CommentViewModel)object).q((CommentLikeBody)object5);
            }
        }
    }

    private final void G() {
        Object object = this.i;
        if (object != null) {
            return;
        }
        object = this.getContext();
        boolean bl = object instanceof androidx.lifecycle.y0;
        Object object2 = null;
        object = bl ? (androidx.lifecycle.y0)object : null;
        if (object != null || (bl = (object = this.E()) instanceof androidx.lifecycle.y0)) {
            object2 = object;
        }
        if (object2 != null) {
            object = new androidx.lifecycle.v0((androidx.lifecycle.y0)object2);
            Class<CommentViewModel> clazz = CommentViewModel.class;
            this.i = object = (CommentViewModel)((androidx.lifecycle.v0)object).a(clazz);
        }
    }

    private final void H(PostSubjectItem object) {
        Object object2 = ((PostSubjectItem)object).getPostId();
        Object object3 = "";
        if (object2 == null) {
            object2 = object3;
        }
        object2 = TuplesKt.a("post_id", object2);
        Object object4 = this.l;
        Pair pair = TuplesKt.a("page_from", object4);
        object4 = TuplesKt.a("module_name", "hot_comment");
        boolean bl = ((PostSubjectItem)object).isRoomCache();
        Object object5 = String.valueOf(bl);
        object5 = TuplesKt.a("is_cache_post", object5);
        Object object6 = ((PostSubjectItem)object).getUser();
        if (object6 == null || (object6 = ((User)object6).getUserId()) == null) {
            object6 = object3;
        }
        object6 = TuplesKt.a("user_id", object6);
        Object object7 = ((PostSubjectItem)object).getGroup();
        if (object7 == null || (object7 = ((Group)object7).getGroupId()) == null) {
            object7 = object3;
        }
        object7 = TuplesKt.a("group_id", object7);
        Object object8 = ((PostSubjectItem)object).getSubject();
        if (object8 == null || (object8 = ((Subject)object8).getSubjectId()) == null) {
            object8 = object3;
        }
        object8 = TuplesKt.a("subject_id", object8);
        Object object9 = ((PostSubjectItem)object).getSubject();
        if (object9 == null || (object9 = ((Subject)object9).getSubjectType()) == null || (object9 = ((Integer)object9).toString()) == null) {
            object9 = object3;
        }
        Object object10 = "subject_type";
        object9 = TuplesKt.a(object10, object9);
        boolean bl2 = ((PostSubjectItem)object).getBuiltIn();
        object10 = bl2 ? "1" : "0";
        object10 = TuplesKt.a("builtin", object10);
        Object object11 = ((PostSubjectItem)object).getMedia();
        if (object11 == null || (object11 = ((Media)object11).getMediaType()) == null) {
            object11 = MediaType.TEXT.getValue();
        }
        String string2 = "post_media_type";
        object11 = TuplesKt.a(string2, object11);
        if ((object = ((PostSubjectItem)object).getOps()) != null) {
            object3 = object;
        }
        object = TuplesKt.a("ops", object3);
        int n8 = 11;
        object3 = new Pair[n8];
        string2 = null;
        object3[0] = object2;
        object3[1] = pair;
        object3[2] = object4;
        object3[3] = object5;
        object3[4] = object6;
        object3[5] = object7;
        object3[6] = object8;
        object3[7] = object9;
        object3[8] = object10;
        object3[9] = object11;
        int n9 = 10;
        object3[n9] = object;
        object = MapsKt.m((Pair[])object3);
        object2 = this.k;
        if (object2 != null) {
            object3 = hj.i.a;
            ((hj.i)object3).D((String)object2, (Map)object);
        }
    }

    private final void I(String object, PostSubjectItem object2) {
        int n8;
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        hashMap.put("module_name", object);
        object = ((PostSubjectItem)object2).getHotComment();
        Object object3 = "";
        if (object == null || (object = ((CommentBean)object).getCommentId()) == null) {
            object = object3;
        }
        String string2 = "comment_id";
        hashMap.put(string2, object);
        object = ((PostSubjectItem)object2).getPostId();
        if (object == null) {
            object = object3;
        }
        string2 = "post_id";
        hashMap.put(string2, object);
        object = ((PostSubjectItem)object2).getOps();
        if (object == null) {
            object = object3;
        }
        string2 = "ops";
        hashMap.put(string2, object);
        object = ((PostSubjectItem)object2).getGroup();
        if (object != null && (object = ((Group)object).getGroupId()) != null) {
            object3 = object;
        }
        hashMap.put("group_id", object3);
        object = ((PostSubjectItem)object2).getMedia();
        if (object == null || (object = ((Media)object).getMediaType()) == null) {
            object = MediaType.TEXT.getValue();
        }
        object2 = "post_media_type";
        hashMap.put(object2, object);
        object = this.l;
        if (object != null && (n8 = object.length()) != 0) {
            object = this.l;
            Intrinsics.e(object);
            object2 = "page_from";
            hashMap.put(object2, object);
        }
        if ((object = this.k) != null) {
            object2 = com.transsion.baselib.helper.a.a;
            ((a)object2).i((String)object, hashMap);
        }
    }

    private static final Unit J() {
        return Unit.a;
    }

    private static final Unit K() {
        return Unit.a;
    }

    private static final Unit L() {
        return Unit.a;
    }

    private static final Unit M() {
        return Unit.a;
    }

    private static final Unit N() {
        return Unit.a;
    }

    private static final Unit O() {
        return Unit.a;
    }

    private static final Unit P() {
        return Unit.a;
    }

    private static final Unit Q() {
        return Unit.a;
    }

    private static final void R(PostBaseItemView postBaseItemView, CommentBean commentBean, PostSubjectItem postSubjectItem, View view) {
        postBaseItemView.F(commentBean, postSubjectItem);
    }

    private static final Unit S(CommentBean object, PostBaseItemView postBaseItemView, in.b b9) {
        Intrinsics.h(b9, "value");
        Object object2 = b9.a();
        Object object3 = ((CommentBean)object).getCommentId();
        int n8 = Intrinsics.c(object2, object3);
        if (n8 != 0) {
            object3 = lg.a.a;
            object2 = b9.a();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("commentId=");
            charSequence.append((String)object2);
            object2 = charSequence.toString();
            String[] stringArray = new String[]{object2};
            int n9 = 4;
            charSequence = "hotCommentLikeEvent";
            a$a.r((a$a)object3, (String)charSequence, stringArray, false, n9, null);
            object2 = b9.c();
            ((CommentBean)object).setLikeStatu((Boolean)object2);
            n8 = b9.b();
            ((CommentBean)object).setLikeCnt(n8);
            object = postBaseItemView.g.t;
            if (object != null) {
                n8 = b9.b();
                if (n8 == 0) {
                    object2 = "";
                } else {
                    n8 = b9.b();
                    long l8 = n8;
                    object2 = com.transsion.baseui.util.j.a(l8);
                }
                ((TextView)object).setText((CharSequence)object2);
            }
            if ((object = postBaseItemView.g.h) != null) {
                boolean bl = b9.c();
                ((View)object).setEnabled(bl);
            }
        }
        return Unit.a;
    }

    private static final void T(PostBaseItemView postBaseItemView, String string2) {
        AppCompatTextView appCompatTextView = postBaseItemView.g.v;
        Intrinsics.e(appCompatTextView);
        com.transsion.baseui.util.l.h(appCompatTextView, string2, 3, null, 4, null);
    }

    /*
     * WARNING - void declaration
     */
    private static final void U(PostSubjectItem object, PostBaseItemView view, boolean bl) {
        Object object2 = ((PostSubjectItem)object).getMedia();
        if (object2 != null && (object2 = ((Media)object2).getFirstFrame()) != null && (object2 = ((FirstFrame)object2).getUrl()) != null) {
            boolean bl2 = ((PostSubjectItem)object).getBuiltIn();
            if (bl2) {
                kotlinx.coroutines.n0 n02 = kotlinx.coroutines.o0.a(kotlinx.coroutines.y0.b());
                object = null;
                PostBaseItemView$setPostVideo$2$1$1 postBaseItemView$setPostVideo$2$1$1 = new PostBaseItemView$setPostVideo$2$1$1((PostBaseItemView)view, (String)object2, null);
                int n8 = 3;
                boolean bl3 = false;
                Object var9_15 = null;
                Object var10_17 = null;
                kotlinx.coroutines.i.d(n02, null, null, postBaseItemView$setPostVideo$2$1$1, n8, null);
            } else {
                void var2_5;
                Object object3 = ej.f.a;
                Context context = view.getContext();
                String string2 = "getContext(...)";
                Intrinsics.g(context, string2);
                object3 = ((f$a)object3).m(context);
                object2 = ((f$b)object3).g((String)object2);
                int n9 = 280;
                int n10 = bl ? dk.a.b(n9) : dk.a.b(162);
                object2 = ((f$b)object2).c(n10);
                if (bl) {
                    int n11 = dk.a.b(218);
                } else {
                    int n12 = dk.a.b(n9);
                }
                Object object4 = ((f$b)object2).m((int)var2_5);
                object = ((PostSubjectItem)object).getMedia();
                if (object == null || (object = ((Media)object).getCover()) == null || (object = ((Cover)object).getThumbnail()) == null) {
                    object = "";
                }
                object = ((f$b)object4).l((String)object);
                view = ((PostBaseItemView)view).g.p.d;
                object4 = "ivCover";
                Intrinsics.g(view, (String)object4);
                ((f$b)object).d((ImageView)view);
            }
        }
    }

    private final void V() {
        AppCompatImageView appCompatImageView = this.g.j;
        if (appCompatImageView != null) {
            w0 w02 = new w0(this);
            appCompatImageView.setOnClickListener(w02);
        }
    }

    private static final void W(PostBaseItemView postBaseItemView, View object) {
        Object object2 = com.transsion.baseui.util.c.a;
        int n8 = ((View)object).getId();
        long l8 = 500L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        FragmentActivity fragmentActivity = postBaseItemView.E();
        if (fragmentActivity == null) {
            return;
        }
        String string2 = postBaseItemView.m;
        if (string2 == null) {
            return;
        }
        object = postBaseItemView.n;
        object2 = "";
        Object object3 = object == null ? object2 : object;
        object = postBaseItemView.p;
        if (object != null) {
            object.invoke();
        }
        object = NegativeFeedbackHelper.a;
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(fragmentActivity);
        Object object4 = postBaseItemView.k;
        if (object4 == null) {
            object4 = object2;
        }
        s0 s02 = new s0(postBaseItemView);
        object2 = object;
        ((NegativeFeedbackHelper)object).k(string2, (String)object3, fragmentActivity, lifecycleCoroutineScope, (String)object4, s02);
    }

    private static final Unit X(PostBaseItemView object) {
        object = ((PostBaseItemView)object).o;
        if (object != null) {
            object.invoke();
        }
        return Unit.a;
    }

    private final void Y(Function0 function0, PostSubjectItem object) {
        object = this.g.E;
        t0 t02 = new t0(function0);
        ((View)object).setOnClickListener(t02);
    }

    private static final void Z(Function0 function0, View view) {
        function0.invoke();
    }

    private static final void b0(Function0 function0, View view) {
        function0.invoke();
    }

    private final void c0(Function0 function0, Function0 object) {
        object = this.g.z;
        View.OnClickListener onClickListener = new n0(function0);
        ((View)object).setOnClickListener(onClickListener);
        object = this.g.e;
        onClickListener = new o0(function0);
        ((View)object).setOnClickListener(onClickListener);
        object = this.g.w;
        onClickListener = new q0(function0);
        ((View)object).setOnClickListener(onClickListener);
    }

    private static final void d0(Function0 function0, View view) {
        function0.invoke();
    }

    private static final void e0(Function0 function0, View view) {
        function0.invoke();
    }

    private static final void f0(Function0 function0, View view) {
        function0.invoke();
    }

    private final void g0(Function0 function0, PostSubjectItem postSubjectItem) {
        View view = this.g.G;
        z0 z02 = new z0(function0);
        view.setOnClickListener(z02);
        if (postSubjectItem != null) {
            this.setBottomBarContent(postSubjectItem);
        }
    }

    public static /* synthetic */ Unit h() {
        return PostBaseItemView.K();
    }

    private static final void h0(Function0 function0, View view) {
        com.transsion.baseui.util.c c9 = com.transsion.baseui.util.c.a;
        int n8 = view.getId();
        long l8 = 2000L;
        if ((n8 = (int)(c9.a(n8, l8) ? 1 : 0)) == 0) {
            function0.invoke();
        }
    }

    public static /* synthetic */ Unit i() {
        return PostBaseItemView.Q();
    }

    private final void i0(Function0 function0, PostSubjectItem object) {
        object = this.g.o.f;
        e0 e02 = new e0(function0);
        ((View)object).setOnClickListener(e02);
    }

    public static /* synthetic */ void j(Function0 function0, View view) {
        PostBaseItemView.l0(function0, view);
    }

    private static final void j0(Function0 function0, View view) {
        function0.invoke();
    }

    public static /* synthetic */ Unit k(CommentBean commentBean, PostBaseItemView postBaseItemView, in.b b9) {
        return PostBaseItemView.S(commentBean, postBaseItemView, b9);
    }

    private final void k0(Function0 function0) {
        Object object = this.g;
        if (object != null && (object = ((w)object).H) != null) {
            v0 v02 = new v0(function0);
            ((View)object).setOnClickListener(v02);
        }
    }

    public static /* synthetic */ void l(Function0 function0, View view) {
        PostBaseItemView.d0(function0, view);
    }

    private static final void l0(Function0 function0, View view) {
        function0.invoke();
    }

    public static /* synthetic */ Unit m() {
        return PostBaseItemView.L();
    }

    private final void m0(Function0 function0, PostSubjectItem object) {
        object = this.g.o.b;
        p0 p02 = new p0(function0);
        ((View)object).setOnClickListener(p02);
    }

    public static /* synthetic */ void n(Function0 function0, View view) {
        PostBaseItemView.h0(function0, view);
    }

    private static final void n0(Function0 function0, View view) {
        function0.invoke();
    }

    public static /* synthetic */ Unit o() {
        return PostBaseItemView.P();
    }

    public static /* synthetic */ Unit p(PostBaseItemView postBaseItemView) {
        return PostBaseItemView.X(postBaseItemView);
    }

    public static /* synthetic */ void q(PostBaseItemView postBaseItemView, View view) {
        PostBaseItemView.W(postBaseItemView, view);
    }

    public static /* synthetic */ void r(PostBaseItemView postBaseItemView, CommentBean commentBean, PostSubjectItem postSubjectItem, View view) {
        PostBaseItemView.R(postBaseItemView, commentBean, postSubjectItem, view);
    }

    public static /* synthetic */ void s(Function0 function0, View view) {
        PostBaseItemView.e0(function0, view);
    }

    public static /* synthetic */ void setBottomBarClick$default(PostBaseItemView postBaseItemView, PostSubjectItem postSubjectItem, Function0 object, Function0 object2, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, int n8, Object object3) {
        int n9 = n8;
        if (object3 == null) {
            int n10 = n8 & 2;
            Object object4 = n10 != 0 ? new a1() : object;
            int n11 = n9 & 4;
            Object object5 = n11 != 0 ? new f0() : object2;
            int n12 = n9 & 8;
            Function0 function07 = n12 != 0 ? new g0() : function0;
            int n13 = n9 & 0x10;
            Function0 function08 = n13 != 0 ? new h0() : function02;
            int n14 = n9 & 0x20;
            Function0 function09 = n14 != 0 ? new i0() : function03;
            int n15 = n9 & 0x40;
            Function0 function010 = n15 != 0 ? new j0() : function04;
            int n16 = n9 & 0x80;
            Function0 function011 = n16 != 0 ? new k0() : function05;
            Function0 function012 = (n9 &= 0x100) != 0 ? new l0() : function06;
            object = postBaseItemView;
            object2 = postSubjectItem;
            function0 = object4;
            function02 = object5;
            function03 = function07;
            function04 = function08;
            function05 = function09;
            function06 = function010;
            object3 = function012;
            postBaseItemView.setBottomBarClick(postSubjectItem, (Function0)object4, (Function0)object5, function07, function08, function09, function010, function011, function012);
            return;
        }
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setBottomBarClick");
        throw unsupportedOperationException;
    }

    private final void setBottomBarContent(PostSubjectItem object) {
        long l8;
        boolean bl;
        long l9;
        long l10;
        long l11;
        int n8;
        Object object2 = this.g.x;
        Object object3 = ((PostSubjectItem)object).getStat();
        Long l12 = null;
        if (object3 != null) {
            object3 = ((Stat)object3).getLikeCount();
        } else {
            n8 = 0;
            object3 = null;
        }
        String string2 = "";
        long l13 = 0L;
        if (object3 != null && (l11 = (l10 = (l9 = ((Long)object3).longValue()) - l13) == 0L ? 0 : (l10 < 0L ? -1 : 1)) != false) {
            l9 = (Long)object3;
            object3 = com.transsion.baseui.util.j.a(l9);
        } else {
            object3 = string2;
        }
        ((TextView)object2).setText((CharSequence)object3);
        object3 = ((PostSubjectItem)object).getHasLike();
        Boolean bl2 = Boolean.TRUE;
        n8 = Intrinsics.c(object3, bl2);
        l11 = 0;
        bl2 = null;
        if (n8 != 0) {
            n8 = R$drawable.ic_post_like_select;
            ((AppCompatTextView)object2).setCompoundDrawablesWithIntrinsicBounds(n8, 0, 0, 0);
        } else {
            n8 = R$drawable.ic_post_like;
            ((AppCompatTextView)object2).setCompoundDrawablesWithIntrinsicBounds(n8, 0, 0, 0);
        }
        object2 = ((PostSubjectItem)object).getStat();
        if (object2 != null) {
            object2 = ((Stat)object2).getCommentCount();
        } else {
            bl = false;
            object2 = null;
        }
        object3 = this.g.u;
        if (object2 != null && (l11 = (l8 = (l9 = ((Long)object2).longValue()) - l13) == 0L ? 0 : (l8 < 0L ? -1 : 1)) != false) {
            l9 = (Long)object2;
            object2 = com.transsion.baseui.util.j.a(l9);
        } else {
            object2 = string2;
        }
        ((TextView)object3).setText((CharSequence)object2);
        object = ((PostSubjectItem)object).getStat();
        if (object != null) {
            l12 = ((Stat)object).getShareCount();
        }
        if ((object = this.g.y) != null) {
            long l14;
            long l15;
            if (l12 != null && (bl = (l15 = (l14 = l12.longValue()) - l13) == 0L ? 0 : (l15 < 0L ? -1 : 1))) {
                l14 = l12;
                string2 = com.transsion.baseui.util.j.a(l14);
            }
            ((TextView)object).setText(string2);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void setBottomDownLoadStatus(PostSubjectItem object) {
        boolean bl;
        Object object2 = ((PostSubjectItem)object).getMedia();
        String string2 = null;
        if (object2 != null) {
            object2 = ((Media)object2).getMediaType();
        } else {
            bl = false;
            object2 = null;
        }
        String string3 = MediaType.VIDEO.getValue();
        bl = Intrinsics.c(object2, string3);
        if (!bl) {
            object2 = ((PostSubjectItem)object).getMedia();
            if (object2 != null) {
                object2 = ((Media)object2).getMediaType();
            } else {
                bl = false;
                object2 = null;
            }
            string3 = MediaType.IMAGE.getValue();
            bl = Intrinsics.c(object2, string3);
            if (!bl) {
                boolean bl2;
                if ((object = ((PostSubjectItem)object).getMedia()) != null) {
                    string2 = ((Media)object).getMediaType();
                }
                if (!(bl2 = Intrinsics.c(string2, object = MediaType.IMAGE_SINGLE.getValue()))) {
                    object = this.g.F;
                    if (object != null) {
                        jg.c.g((View)object);
                    }
                    if ((object = this.g.k) == null) return;
                    jg.c.g((View)object);
                    return;
                }
            }
        }
        if ((object = this.g.F) != null) {
            jg.c.k((View)object);
        }
        if ((object = this.g.k) == null) return;
        jg.c.k((View)object);
    }

    public static /* synthetic */ void setHeaderPostData$default(PostBaseItemView object, PostSubjectItem postSubjectItem, boolean bl, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                bl = false;
            }
            ((PostBaseItemView)object).setHeaderPostData(postSubjectItem, bl);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setHeaderPostData");
        throw object;
    }

    private final void setHotComment(PostSubjectItem object) {
        boolean bl;
        boolean bl2;
        Object object2;
        CommentBean commentBean = ((PostSubjectItem)object).getHotComment();
        if (commentBean != null) {
            object2 = commentBean.getContent();
        } else {
            bl2 = false;
            object2 = null;
        }
        if (object2 != null && (bl = object2.length()) && !(bl = this instanceof PostDetailItemView)) {
            Context context;
            Object object3;
            Object object4;
            this.H((PostSubjectItem)object);
            Object object5 = this.g.b;
            if (object5 != null) {
                jg.c.k((View)object5);
            }
            if ((object5 = this.g.r) != null) {
                ((TextView)object5).setText((CharSequence)object2);
            }
            object2 = commentBean.getAvatarUrl();
            object5 = "";
            if (object2 == null) {
                object2 = object5;
            }
            int n8 = object2.length();
            Object object6 = "getContext(...)";
            int n9 = 20;
            if (n8 > 0 && (object4 = this.g.f) != null) {
                object3 = ej.f.a;
                context = this.getContext();
                Intrinsics.g(context, (String)object6);
                object3 = ((f$a)object3).m(context);
                object2 = ((f$b)object3).g((String)object2);
                int n10 = dk.a.b(n9);
                object2 = ((f$b)object2).m(n10);
                n10 = dk.a.b(n9);
                object2 = ((f$b)object2).c(n10);
                ((f$b)object2).d((ImageView)object4);
            }
            if ((object2 = (Collection)commentBean.getImageList()) != null && !(bl2 = object2.isEmpty())) {
                object2 = this.g.c;
                if (object2 != null) {
                    n8 = 0;
                    ((View)object2).setVisibility(0);
                    object3 = ej.f.a;
                    context = ((View)object2).getContext();
                    Intrinsics.g(context, (String)object6);
                    object6 = ((f$a)object3).m(context);
                    object3 = commentBean.getImageList();
                    Intrinsics.e(object3);
                    object4 = (Cover)object3.get(0);
                    if (object4 == null || (object4 = ((Cover)object4).getUrl()) == null) {
                        object4 = object5;
                    }
                    object4 = ((f$b)object6).g((String)object4);
                    int n11 = dk.a.b(n9);
                    object4 = ((f$b)object4).m(n11);
                    n11 = dk.a.b(n9);
                    object4 = ((f$b)object4).c(n11);
                    ((f$b)object4).d((ImageView)object2);
                }
            } else {
                object2 = this.g.c;
                if (object2 != null) {
                    jg.c.g((View)object2);
                }
            }
            if ((object2 = this.g.t) != null) {
                n8 = commentBean.getLikeCnt();
                if (n8 != 0) {
                    bl = commentBean.getLikeCnt();
                    long l8 = (long)bl;
                    object5 = com.transsion.baseui.util.j.a(l8);
                }
                ((TextView)object2).setText((CharSequence)object5);
            }
            if ((object2 = this.g.h) != null) {
                object5 = commentBean.getLikeStatu();
                object4 = Boolean.TRUE;
                bl = Intrinsics.c(object5, object4);
                ((View)object2).setEnabled(bl);
            }
            if ((object2 = this.g.C) != null) {
                object5 = new x0(this, commentBean, (PostSubjectItem)object);
                ((View)object2).setOnClickListener((View.OnClickListener)object5);
            }
            object = this.getContext();
            Intrinsics.f(object, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            object4 = object;
            object4 = (AppCompatActivity)object;
            y0 y02 = new y0(commentBean, this);
            object5 = object = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            object5 = (FlowEventBus)object;
            object6 = in.b.class.getName();
            Intrinsics.g(object6, "getName(...)");
            Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
            object3 = kotlinx.coroutines.y0.c().d();
            ((FlowEventBus)object5).observeEvent((u)object4, (String)object6, lifecycle$State, (kotlinx.coroutines.i0)object3, false, y02);
            return;
        }
        object = this.g.b;
        if (object != null) {
            jg.c.g((View)object);
        }
    }

    private final void setPostContent(PostSubjectItem postSubjectItem) {
        boolean bl;
        this.setPostContentDes(postSubjectItem);
        Object object = postSubjectItem.getMedia();
        if (object != null) {
            object = ((Media)object).getMediaType();
        } else {
            bl = false;
            object = null;
        }
        Object object2 = MediaType.TEXT.getValue();
        int n8 = Intrinsics.c(object, object2);
        String string2 = "flContent";
        if (n8 != 0) {
            object = this.g.d;
            Intrinsics.g(object, string2);
            jg.c.g((View)object);
        } else {
            object2 = MediaType.IMAGE.getValue();
            n8 = Intrinsics.c(object, object2);
            if (n8 != 0) {
                object = this.g.d;
                Intrinsics.g(object, string2);
                object2 = postSubjectItem.getMedia();
                int n9 = 0;
                string2 = null;
                if (object2 != null && (object2 = ((Media)object2).getImage()) != null) {
                    n8 = object2.size();
                } else {
                    n8 = 0;
                    object2 = null;
                }
                if (n8 > 0) {
                    n8 = 1;
                } else {
                    n8 = 0;
                    object2 = null;
                }
                if (n8 == 0) {
                    n9 = 8;
                }
                ((View)object).setVisibility(n9);
                this.setPostImage(postSubjectItem);
            } else {
                object2 = MediaType.AUDIO.getValue();
                n8 = Intrinsics.c(object, object2);
                if (n8 != 0) {
                    object = this.g.d;
                    Intrinsics.g(object, string2);
                    jg.c.g((View)object);
                } else {
                    object2 = MediaType.VIDEO.getValue();
                    bl = Intrinsics.c(object, object2);
                    if (bl) {
                        object = this.g.d;
                        Intrinsics.g(object, string2);
                        jg.c.k((View)object);
                        this.setPostVideo(postSubjectItem);
                    } else {
                        object = this.g.d;
                        Intrinsics.g(object, string2);
                        jg.c.g((View)object);
                    }
                }
            }
        }
        this.setHotComment(postSubjectItem);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void setPostContentDes(PostSubjectItem object) {
        String string2;
        block7: {
            Object object2;
            Object object3;
            block6: {
                block5: {
                    int n8;
                    block4: {
                        object3 = ((PostSubjectItem)object).getContent();
                        object2 = "";
                        string2 = "tvPostContent";
                        if (object3 == null || (n8 = object3.length()) == 0) break block4;
                        if ((object = ((PostSubjectItem)object).getContent()) != null) break block5;
                        break block6;
                    }
                    object3 = ((PostSubjectItem)object).getTitle();
                    if (object3 == null || (n8 = object3.length()) == 0) break block7;
                    if ((object = ((PostSubjectItem)object).getTitle()) == null) break block6;
                }
                object2 = object;
            }
            object = this.g.v;
            Intrinsics.g(object, string2);
            jg.c.k((View)object);
            boolean bl = this.j;
            if (bl) {
                object = this.g.v;
                Intrinsics.e(object);
                com.transsion.baseui.util.l.e((TextView)object, (CharSequence)object2, null);
                return;
            }
            object = this.g.v;
            object3 = new r0(this, (String)object2);
            ((View)object).post((Runnable)object3);
            return;
        }
        object = this.g.v;
        Intrinsics.g(object, string2);
        jg.c.g((View)object);
    }

    private final void setPostImage(PostSubjectItem object) {
        int n8;
        int n9;
        Object object2 = ((PostSubjectItem)object).getMedia();
        if (object2 != null && (object2 = ((Media)object2).getImage()) != null) {
            n9 = object2.size();
        } else {
            n9 = 0;
            object2 = null;
        }
        Object object3 = this.g.p.c;
        Object object4 = "flVideo";
        Intrinsics.g(object3, (String)object4);
        jg.c.g((View)object3);
        object3 = "recyclerViewPost";
        if (n9 == 0) {
            object = this.g.q;
            Intrinsics.g(object, (String)object3);
            jg.c.g((View)object);
            return;
        }
        object4 = this.g.q;
        Intrinsics.g(object4, (String)object3);
        jg.c.k((View)object4);
        int n10 = 1;
        int n11 = 3;
        float f9 = 4.2E-45f;
        if (n9 != n10 && n9 != (n10 = 2) && n9 != (n8 = 4)) {
            n10 = n11;
        }
        if ((object2 = ((PostSubjectItem)object).getMedia()) != null && (object2 = ((Media)object2).getImage()) != null) {
            RoomPostContentImageAdapter roomPostContentImageAdapter;
            Object object5 = this.getContext();
            Object object6 = "getContext(...)";
            Intrinsics.g(object5, (String)object6);
            boolean bl = com.transsion.baseui.util.b.a((Context)object5);
            String string2 = this.k;
            String string3 = this.l;
            object5 = roomPostContentImageAdapter;
            roomPostContentImageAdapter = new RoomPostContentImageAdapter(n10, bl, string2, string3, (PostSubjectItem)object);
            object = new PostBaseItemView$a();
            roomPostContentImageAdapter.R0((DiffUtil$e)object);
            object = this.g.q;
            object5 = this.h;
            if (object5 != null) {
                ((RecyclerView)object).setRecycledViewPool((RecyclerView$s)object5);
            }
            object6 = ((View)object).getContext();
            object5 = new NpaGridLayoutManager((Context)object6, n10);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object5);
            n10 = ((RecyclerView)object).getItemDecorationCount();
            if (n10 == 0) {
                int n12 = dk.a.b(n11);
                n11 = dk.a.b(n11);
                object3 = new ig.a(n12, n11, 0, 0);
                ((RecyclerView)object).addItemDecoration((RecyclerView$l)object3);
            }
            ((RecyclerView)object).setAdapter(roomPostContentImageAdapter);
            object2 = (Collection)object2;
            roomPostContentImageAdapter.n1((Collection)object2);
        }
    }

    private final void setPostVideo(PostSubjectItem object) {
        int n8;
        int n9;
        int n10;
        int n11;
        int n12;
        int n13;
        Object object2 = this.g.q;
        Intrinsics.g(object2, "recyclerViewPost");
        jg.c.g((View)object2);
        object2 = this.g.p.c;
        Intrinsics.g(object2, "flVideo");
        jg.c.k((View)object2);
        object2 = this.g.p.d;
        Intrinsics.g(object2, "ivCover");
        jg.c.k((View)object2);
        object2 = this.g.p.f;
        Intrinsics.g(object2, "tvVideoDuration");
        jg.c.k((View)object2);
        object2 = this.g.p.e;
        Intrinsics.g(object2, "ivVideoPlay");
        jg.c.k((View)object2);
        object2 = this.g.p.b;
        Intrinsics.g(object2, "flPlayer");
        int n14 = ((ViewGroup)object2).getChildCount();
        List list2 = null;
        int n15 = 0;
        if (n14 != 0) {
            object2 = this.g.p.b.getChildAt(0);
            n13 = object2 instanceof PostFeedVideoView;
            if (n13 != 0) {
                object2 = (PostFeedVideoView)object2;
            } else {
                n14 = 0;
                object2 = null;
            }
            if (object2 != null) {
                ((PostFeedVideoView)object2).removePlayer();
            }
        }
        if ((object2 = ((PostSubjectItem)object).getMedia()) != null && (object2 = ((Media)object2).getCover()) != null && (object2 = ((Cover)object2).getWidth()) != null) {
            n14 = (Integer)object2;
        } else {
            n14 = 0;
            object2 = null;
        }
        Serializable serializable = ((PostSubjectItem)object).getMedia();
        if (serializable != null && (serializable = ((Media)serializable).getFirstFrame()) != null && (serializable = ((FirstFrame)serializable).getWidth()) != null) {
            n13 = (Integer)serializable;
        } else {
            n13 = 0;
            serializable = null;
        }
        Object object3 = ((PostSubjectItem)object).getMedia();
        if (object3 != null && (object3 = ((Media)object3).getVideo()) != null && (object3 = (Video)CollectionsKt.k0((List)object3)) != null && (object3 = ((Video)object3).getWidth()) != null) {
            n12 = (Integer)object3;
        } else {
            n12 = 0;
            object3 = null;
        }
        int n16 = n14 > 0 ? n14 : (n13 > 0 ? n13 : (n12 > 0 ? n12 : 0));
        Serializable serializable2 = ((PostSubjectItem)object).getMedia();
        if (serializable2 != null && (serializable2 = ((Media)serializable2).getCover()) != null && (serializable2 = ((Cover)serializable2).getHeight()) != null) {
            n11 = (Integer)serializable2;
        } else {
            n11 = 0;
            serializable2 = null;
        }
        Object object4 = ((PostSubjectItem)object).getMedia();
        if (object4 != null && (object4 = ((Media)object4).getFirstFrame()) != null && (object4 = ((FirstFrame)object4).getHeight()) != null) {
            n10 = (Integer)object4;
        } else {
            n10 = 0;
            object4 = null;
        }
        Object object5 = ((PostSubjectItem)object).getMedia();
        if (object5 != null && (object5 = ((Media)object5).getVideo()) != null && (object5 = (Video)CollectionsKt.k0((List)object5)) != null && (object5 = ((Video)object5).getHeight()) != null) {
            n9 = (Integer)object5;
        } else {
            n9 = 0;
            object5 = null;
        }
        if (n14 <= 0) {
            if (n13 > 0) {
                n11 = n10;
            } else if (n12 > 0) {
                n11 = n9;
            } else {
                n11 = 0;
                serializable2 = null;
            }
        }
        n14 = 1;
        if (n11 > n16) {
            n13 = n14;
        } else {
            n13 = 0;
            serializable = null;
        }
        object3 = this.g.p.c.getLayoutParams();
        object4 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams";
        Intrinsics.f(object3, (String)object4);
        object3 = (ViewGroup.MarginLayoutParams)object3;
        n10 = n16 / n11;
        if (n10 < n14) {
            n14 = this.d;
            n10 = dk.a.b(38);
            n14 -= n10;
        } else {
            n14 = this.d;
        }
        ((ViewGroup.MarginLayoutParams)object3).width = n14;
        n11 = n11 * n14 / n16;
        n16 = n14 * 36 / 26;
        if (n11 > n16) {
            n11 = (n14 *= 36) / 26;
        }
        ((ViewGroup.MarginLayoutParams)object3).height = n11;
        this.g.p.c.setLayoutParams((ViewGroup.LayoutParams)object3);
        object2 = this.g.p.c;
        object3 = new m0((PostSubjectItem)object, this, n13 != 0);
        ((View)object2).post((Runnable)object3);
        object2 = this.g.p.f;
        object = ((PostSubjectItem)object).getMedia();
        if (object != null) {
            list2 = ((Media)object).getVideo();
        }
        if (list2 != null) {
            n8 = list2.size();
        } else {
            n8 = 0;
            object = null;
        }
        if (n8 > 0) {
            if (list2 != null && (object = (Video)list2.get(0)) != null && (object = ((Video)object).getDuration()) != null) {
                n15 = (Integer)object;
            }
            if (n15 > 0) {
                long l8 = n15;
                object = TimeUtilKt.o(l8);
                ((TextView)object2).setText((CharSequence)object);
                Intrinsics.e(object2);
                jg.c.k((View)object2);
            } else {
                Intrinsics.e(object2);
                jg.c.g((View)object2);
            }
        } else {
            Intrinsics.e(object2);
            jg.c.g((View)object2);
        }
    }

    public static /* synthetic */ Unit t() {
        return PostBaseItemView.M();
    }

    public static /* synthetic */ Unit u() {
        return PostBaseItemView.J();
    }

    public static /* synthetic */ void v(PostBaseItemView postBaseItemView, String string2) {
        PostBaseItemView.T(postBaseItemView, string2);
    }

    public static /* synthetic */ Unit w() {
        return PostBaseItemView.O();
    }

    public static /* synthetic */ void x(PostSubjectItem postSubjectItem, PostBaseItemView postBaseItemView, boolean bl) {
        PostBaseItemView.U(postSubjectItem, postBaseItemView, bl);
    }

    public static /* synthetic */ Unit y() {
        return PostBaseItemView.N();
    }

    public static /* synthetic */ void z(Function0 function0, View view) {
        PostBaseItemView.Z(function0, view);
    }

    protected final FragmentActivity E() {
        boolean bl;
        Context context = this.getContext();
        while (bl = context instanceof ContextWrapper) {
            bl = context instanceof FragmentActivity;
            if (bl) {
                return (FragmentActivity)context;
            }
            context = ((ContextWrapper)context).getBaseContext();
        }
        return null;
    }

    protected void a0(Function0 function0, PostSubjectItem object) {
        Intrinsics.h(function0, "onClickDownload");
        object = this.g.F;
        if (object != null) {
            u0 u02 = new u0(function0);
            ((View)object).setOnClickListener(u02);
        }
    }

    protected final int getDp16() {
        return this.b;
    }

    protected final int getDp32() {
        return this.c;
    }

    protected final int getDp36() {
        return this.a;
    }

    public final Function0 getOnNegativeFeedbackClick() {
        return this.p;
    }

    public final Function0 getOnNegativeFeedbackSuccess() {
        return this.o;
    }

    protected final String getPageFrom() {
        return this.l;
    }

    protected final String getPageName() {
        return this.k;
    }

    protected final w getViewBinding() {
        return this.g;
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final void refreshLike(boolean var1_1, PostSubjectItem var2_2) {
        Intrinsics.h(var2_2, "item");
        var3_3 = this.g.x;
        var2_2 = var2_2.getStat();
        var2_2 = var2_2 != null ? var2_2.getLikeCount() : null;
        if (var2_2 == null) ** GOTO lbl-1000
        var4_4 = 0L;
        var6_5 = var2_2.longValue();
        cfr_temp_0 = var6_5 - var4_4;
        var8_6 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
        if (var8_6 != false) {
            var4_4 = var2_2.longValue();
            var2_2 = com.transsion.baseui.util.j.a(var4_4);
        } else lbl-1000:
        // 2 sources

        {
            var2_2 = "";
        }
        var3_3.setText((CharSequence)var2_2);
        var2_2 = null;
        if (var1_1) {
            var1_1 = R$drawable.ic_post_like_select;
            var3_3.setCompoundDrawablesWithIntrinsicBounds((int)var1_1, 0, 0, 0);
        } else {
            var1_1 = R$drawable.ic_post_like;
            var3_3.setCompoundDrawablesWithIntrinsicBounds((int)var1_1, 0, 0, 0);
        }
    }

    public final void setBottomBarClick(PostSubjectItem postSubjectItem, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07, Function0 function08) {
        Intrinsics.h(function0, "onCLickLike");
        Intrinsics.h(function02, "onCLickComment");
        Intrinsics.h(function03, "onCLickShare");
        Intrinsics.h(function04, "onCLickSubject");
        Intrinsics.h(function05, "onCLickGroup");
        Intrinsics.h(function06, "onClickDownload");
        Intrinsics.h(function07, "onCLickHeader");
        Intrinsics.h(function08, "onClickNegativeFeedback");
        this.g0(function0, postSubjectItem);
        this.Y(function02, postSubjectItem);
        this.k0(function03);
        this.a0(function06, postSubjectItem);
        this.m0(function04, postSubjectItem);
        this.i0(function05, postSubjectItem);
        this.c0(function07, function08);
    }

    public void setBottomRoomModuleData(PostSubjectItem object) {
        Intrinsics.h(object, "item");
        Object object2 = this.g.o.g;
        Object object3 = ((PostSubjectItem)object).getGroup();
        String string2 = null;
        object3 = object3 != null ? ((Group)object3).getName() : null;
        ((TextView)object2).setText((CharSequence)object3);
        boolean n8 = ((PostSubjectItem)object).getBuiltIn();
        if (n8) {
            object2 = kotlinx.coroutines.y0.b();
            kotlinx.coroutines.n0 n02 = kotlinx.coroutines.o0.a((CoroutineContext)object2);
            PostBaseItemView$setBottomRoomModuleData$1 postBaseItemView$setBottomRoomModuleData$1 = new PostBaseItemView$setBottomRoomModuleData$1((PostSubjectItem)object, this, null);
            int n9 = 3;
            kotlinx.coroutines.i.d(n02, null, null, postBaseItemView$setBottomRoomModuleData$1, n9, null);
        } else {
            object2 = ej.f.a;
            object3 = this.getContext();
            String string3 = "getContext(...)";
            Intrinsics.g(object3, string3);
            object2 = ((f$a)object2).m((Context)object3);
            object3 = ((PostSubjectItem)object).getGroup();
            if (object3 == null || (object3 = ((Group)object3).getAvatar()) == null) {
                if ((object = ((PostSubjectItem)object).getGroup()) != null && (object = ((Group)object).getCover()) != null) {
                    string2 = ((Cover)object).getUrl();
                }
                object3 = string2 == null ? "" : string2;
            }
            object = ((f$b)object2).g((String)object3);
            int n10 = this.c;
            object = ((f$b)object).m(n10);
            int n11 = this.c;
            object = ((f$b)object).c(n11);
            object2 = this.g.o.c;
            object3 = "ivRoomCover";
            Intrinsics.g(object2, (String)object3);
            ((f$b)object).d((ImageView)object2);
        }
    }

    public void setBottomSubjectAndRoomVisibility(boolean bl, boolean bl2) {
        ak.g g9 = ak.g.a;
        int n8 = g9.b();
        String string2 = "llRoomTag";
        String string3 = "vSubjectRoomLine";
        String string4 = "clSubjectContent";
        String string5 = "getRoot(...)";
        int n9 = 8;
        if (n8 != 0) {
            View view = this.g.o.b();
            Intrinsics.g(view, string5);
            if (bl2) {
                n8 = 0;
                g9 = null;
            } else {
                n8 = n9;
            }
            view.setVisibility(n8);
            view = this.g.o.b;
            Intrinsics.g(view, string4);
            jg.c.g(view);
            view = this.g.o.m;
            Intrinsics.g(view, string3);
            jg.c.g(view);
            view = this.g.o.f;
            Intrinsics.g(view, string2);
            if (bl2) {
                n9 = 0;
            }
            view.setVisibility(n9);
            return;
        }
        if (bl) {
            View view = this.g.o.b();
            Intrinsics.g(view, string5);
            jg.c.k(view);
            view = this.g.o.b;
            Intrinsics.g(view, string4);
            jg.c.k(view);
            view = this.g.o.m;
            Intrinsics.g(view, string3);
            if (bl2) {
                n8 = 0;
                g9 = null;
            } else {
                n8 = n9;
            }
            view.setVisibility(n8);
            view = this.g.o.f;
            Intrinsics.g(view, string2);
            if (bl2) {
                n9 = 0;
            }
            view.setVisibility(n9);
        } else {
            View view = this.g.o.b();
            Intrinsics.g(view, string5);
            if (bl2) {
                n8 = 0;
                g9 = null;
            } else {
                n8 = n9;
            }
            view.setVisibility(n8);
            view = this.g.o.b;
            Intrinsics.g(view, string4);
            jg.c.g(view);
            view = this.g.o.m;
            Intrinsics.g(view, string3);
            jg.c.g(view);
            view = this.g.o.f;
            Intrinsics.g(view, string2);
            if (bl2) {
                n9 = 0;
            }
            view.setVisibility(n9);
        }
    }

    public void setBottomSubjectModuleData(PostSubjectItem object) {
        int n8;
        int n9;
        String string2;
        int n10;
        String string3;
        int n11;
        int n12;
        String[] stringArray;
        Object object2;
        Object object3 = "item";
        Intrinsics.h(object, (String)object3);
        boolean n122 = ((PostSubjectItem)object).getBuiltIn();
        int n13 = 0;
        String string4 = null;
        Object object4 = "";
        if (n122) {
            object3 = kotlinx.coroutines.y0.b();
            object2 = kotlinx.coroutines.o0.a((CoroutineContext)object3);
            stringArray = new PostBaseItemView$setBottomSubjectModuleData$1((PostSubjectItem)object, this, null);
            n12 = 3;
            n11 = 0;
            string3 = null;
            n10 = 0;
            string2 = null;
            kotlinx.coroutines.i.d((kotlinx.coroutines.n0)object2, null, null, (Function2)stringArray, n12, null);
        } else {
            object3 = ej.f.a;
            object2 = this.getContext();
            string3 = "getContext(...)";
            Intrinsics.g(object2, string3);
            object3 = ((f$a)object3).m((Context)object2);
            object2 = ((PostSubjectItem)object).getSubject();
            if (object2 == null || (object2 = ((Subject)object2).getCover()) == null || (object2 = ((Cover)object2).getUrl()) == null) {
                object2 = object4;
            }
            object3 = ((f$b)object3).g((String)object2);
            n9 = this.c;
            object3 = ((f$b)object3).m(n9);
            n9 = this.c;
            object3 = ((f$b)object3).c(n9);
            object2 = ((PostSubjectItem)object).getSubject();
            if (object2 == null || (object2 = ((Subject)object2).getCover()) == null || (object2 = ((Cover)object2).getThumbnail()) == null) {
                object2 = object4;
            }
            object3 = ((f$b)object3).l((String)object2);
            object2 = this.g.o.d;
            string3 = "ivSubjectCover";
            Intrinsics.g(object2, string3);
            ((f$b)object3).d((ImageView)object2);
        }
        object3 = this.g.o.j;
        object2 = ((PostSubjectItem)object).getSubject();
        if (object2 == null || (object2 = ((Subject)object2).getTitle()) == null) {
            object2 = object4;
        }
        ((TextView)object3).setText((CharSequence)object2);
        object3 = ((PostSubjectItem)object).getSubject();
        if (object3 != null) {
            object3 = ((Subject)object3).getSubjectType();
        } else {
            boolean bl = false;
            object3 = null;
        }
        int n14 = com.transsion.moviedetailapi.g.a((Integer)object3);
        object2 = this.g.o.e;
        ((AppCompatImageView)object2).setImageResource(n14);
        object3 = ((PostSubjectItem)object).getSubject();
        if (object3 != null) {
            object3 = ((Subject)object3).getReleaseDate();
        } else {
            boolean bl = false;
            object3 = null;
        }
        object3 = c0.l((String)object3, "yyyy-MM-dd");
        object2 = Calendar.getInstance();
        ((Calendar)object2).setTime((Date)object3);
        object3 = this.g.o.h;
        n11 = 1;
        n9 = ((Calendar)object2).get(n11);
        object2 = String.valueOf(n9);
        ((TextView)object3).setText((CharSequence)object2);
        object3 = ((PostSubjectItem)object).getSubject();
        if (object3 != null) {
            string4 = ((Subject)object3).getGenre();
        }
        if (string4 != null && (n8 = string4.length()) != 0 && (object = ((PostSubjectItem)object).getSubject()) != null && (string2 = ((Subject)object).getGenre()) != null) {
            stringArray = new String[]{", "};
            int n15 = 6;
            n12 = 0;
            object = StringsKt.S0(string2, stringArray, false, 0, n15, null);
            if (object != null && (object = (String)CollectionsKt.k0((List)object)) != null) {
                object4 = object;
            }
        }
        object = this.g.o.i;
        object3 = "tvSubjectGenre";
        Intrinsics.g(object, (String)object3);
        n13 = object4.length();
        n9 = 0;
        object2 = null;
        if (n13 > 0) {
            n13 = n11;
        } else {
            n13 = 0;
            string4 = null;
        }
        n10 = 8;
        if (n13 != 0) {
            n13 = 0;
            string4 = null;
        } else {
            n13 = n10;
        }
        ((View)object).setVisibility(n13);
        object = this.g.o.i;
        Intrinsics.g(object, (String)object3);
        int n16 = object4.length();
        if (n16 <= 0) {
            n11 = 0;
            string3 = null;
        }
        if (n11 == 0) {
            n9 = n10;
        }
        ((View)object).setVisibility(n9);
        this.g.o.i.setText((CharSequence)object4);
    }

    public final void setCommentCount(long l8) {
        Object object = this.g;
        if (object != null && (object = ((w)object).u) != null) {
            long l9 = 0L;
            long l10 = l8 - l9;
            long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            String string2 = l11 == false ? "" : com.transsion.baseui.util.j.a(l8);
            ((TextView)object).setText(string2);
        }
    }

    public final void setCommentViewModel(CommentViewModel commentViewModel) {
        this.i = commentViewModel;
    }

    public final void setContentMaxLine() {
        this.g.v.setMaxLines(-1 >>> 1);
    }

    public final void setData(PostSubjectItem postSubjectItem) {
        Intrinsics.h(postSubjectItem, "item");
        Object object = postSubjectItem.getPostId();
        this.m = object;
        object = postSubjectItem.getUser();
        object = object != null ? ((User)object).getUserId() : null;
        this.n = object;
        this.setBottomDownLoadStatus(postSubjectItem);
        this.setHeaderData(postSubjectItem);
        this.setPostContent(postSubjectItem);
        this.setSubjectAndRoomContent(postSubjectItem);
        this.setBottomBarContent(postSubjectItem);
        this.V();
    }

    public abstract void setHeaderData(PostSubjectItem var1);

    public void setHeaderPostData(PostSubjectItem object, boolean bl) {
        int n8;
        Object object2;
        Object object3 = "item";
        Intrinsics.h(object, (String)object3);
        boolean n82 = ((PostSubjectItem)object).getBuiltIn();
        Object object4 = "";
        if (n82) {
            object2 = kotlinx.coroutines.o0.a(kotlinx.coroutines.y0.b());
            boolean bl2 = false;
            object3 = null;
            PostBaseItemView$setHeaderPostData$1 postBaseItemView$setHeaderPostData$1 = new PostBaseItemView$setHeaderPostData$1((PostSubjectItem)object, this, null);
            int n9 = 3;
            Object var9_13 = null;
            kotlinx.coroutines.i.d((kotlinx.coroutines.n0)object2, null, null, postBaseItemView$setHeaderPostData$1, n9, null);
        } else {
            object3 = ej.f.a;
            object2 = this.getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object2, string2);
            object3 = ((f$a)object3).m((Context)object2);
            object2 = ((PostSubjectItem)object).getUser();
            if (object2 == null || (object2 = ((User)object2).getAvatar()) == null) {
                object2 = object4;
            }
            object3 = ((f$b)object3).g((String)object2);
            int n10 = this.b;
            object3 = ((f$b)object3).m(n10);
            n10 = this.b;
            object3 = ((f$b)object3).c(n10);
            object2 = this.g.n;
            string2 = "ivUserAvatar2";
            Intrinsics.g(object2, string2);
            ((f$b)object3).d((ImageView)object2);
        }
        object3 = this.g.z;
        object2 = ((PostSubjectItem)object).getUser();
        if (object2 != null && (object2 = ((User)object2).getNickname()) != null) {
            object4 = object2;
        }
        ((TextView)object3).setText((CharSequence)object4);
        object3 = this.g.w;
        object4 = ((PostSubjectItem)object).getCreatedAt();
        long l8 = object4 != null && (object4 = StringsKt.x((String)object4)) != null ? (Long)object4 : 0L;
        object4 = com.transsion.postdetail.util.n.b(l8);
        ((TextView)object3).setText((CharSequence)object4);
        boolean bl3 = this.j;
        if (!bl3) {
            object3 = this.g.j;
            if (object3 != null) {
                jg.c.k((View)object3);
            }
        } else {
            object3 = this.g.j;
            if (object3 != null) {
                jg.c.g((View)object3);
            }
        }
        object3 = this.g.D;
        Intrinsics.g(object3, "vLocationLine");
        jg.c.g((View)object3);
        object3 = ((PostSubjectItem)object).getPoiName();
        object4 = "tvUserNameOrLocation";
        object2 = "ivLocationIcon";
        if (object3 != null && (n8 = object3.length()) != 0) {
            Object object5;
            int n11;
            object3 = this.g.A;
            Intrinsics.g(object3, (String)object4);
            jg.c.k((View)object3);
            object3 = this.g.i;
            Intrinsics.g(object3, (String)object2);
            jg.c.k((View)object3);
            object3 = ((PostSubjectItem)object).getDistanceStr();
            if (object3 != null && (n11 = object3.length()) != 0 && bl) {
                object5 = ((PostSubjectItem)object).getPoiName();
                object = ((PostSubjectItem)object).getDistanceStr();
                object3 = new StringBuilder();
                ((StringBuilder)object3).append((String)object5);
                object5 = " ";
                ((StringBuilder)object3).append((String)object5);
                ((StringBuilder)object3).append((String)object);
                object = ((StringBuilder)object3).toString();
            } else {
                object = ((PostSubjectItem)object).getPoiName();
            }
            object5 = this.g.A;
            ((TextView)object5).setText((CharSequence)object);
        } else {
            object = this.g.i;
            Intrinsics.g(object, (String)object2);
            jg.c.g((View)object);
            object = this.g.A;
            Intrinsics.g(object, (String)object4);
            jg.c.g((View)object);
        }
    }

    public final void setIsDetail(boolean bl) {
        this.j = bl;
    }

    public final void setOnNegativeFeedbackClick(Function0 function0) {
        this.p = function0;
    }

    public final void setOnNegativeFeedbackSuccess(Function0 function0) {
        this.o = function0;
    }

    public final void setPage(String string2, String string3) {
        this.k = string2;
        this.l = string3;
    }

    protected final void setPageFrom(String string2) {
        this.l = string2;
    }

    protected final void setPageName(String string2) {
        this.k = string2;
    }

    public final void setRecycledViewPool(RecyclerView$s recyclerView$s) {
        Intrinsics.h(recyclerView$s, "rvPool");
        this.h = recyclerView$s;
    }

    public abstract void setSubjectAndRoomContent(PostSubjectItem var1);
}

