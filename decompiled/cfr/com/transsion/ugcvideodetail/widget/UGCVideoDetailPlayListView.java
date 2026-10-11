/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.widget;

import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.R$layout;
import com.transsion.ugcvideodetail.adapter.g;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListTabFragment;
import com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom;
import com.transsion.ugcvideodetail.viewmodel.UGCLocalVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import com.transsion.ugcvideodetail.widget.UGCVideoDetailHorLoadMoreView;
import com.transsion.ugcvideodetail.widget.UGCVideoDetailPlayListView$a;
import com.transsion.ugcvideodetail.widget.UGCVideoDetailPlayListView$b;
import ig.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import lg.a$a;
import lj.i1;
import nh.m;
import p6.d;
import q6.a;
import qv.q;
import r6.f;
import sj.b;
import sv.a1;
import sv.b1;
import sv.c1;
import sv.q0;
import sv.t0;
import sv.u0;
import sv.v0;
import sv.w0;
import sv.x0;
import sv.y0;
import sv.z0;

public final class UGCVideoDetailPlayListView
extends ConstraintLayout {
    private final String a;
    private final q b;
    private g c;
    private Fragment d;
    private final int e;
    private UGCVideoPlayFrom f;
    private final Lazy g;
    private final Lazy h;
    private String i;
    private b j;
    private String k;
    private String l;

    public UGCVideoDetailPlayListView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public UGCVideoDetailPlayListView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public UGCVideoDetailPlayListView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        this.a = "UGCVideoDetailPlayListView";
        int n9 = y.e() / 2;
        n8 = dk.a.b(80);
        this.e = n9 -= n8;
        object2 = UGCVideoPlayFrom.ON_LINE_VIDEO;
        this.f = object2;
        super(this);
        object2 = LazyKt.b((Function0)object2);
        this.g = object2;
        super(this);
        object2 = LazyKt.b((Function0)object2);
        this.h = object2;
        n9 = R$layout.layout_ugc_video_detail_play_list;
        View.inflate((Context)object, n9, this);
        object = q.a(this);
        Intrinsics.g(object, "bind(...)");
        this.b = object;
    }

    private static final void A(UGCVideoDetailPlayListView uGCVideoDetailPlayListView) {
        m m8 = m.a;
        boolean bl = m8.e();
        if (bl) {
            uGCVideoDetailPlayListView.J();
        }
    }

    private static final void B(UGCVideoDetailPlayListView uGCVideoDetailPlayListView) {
        m m8 = m.a;
        boolean bl = m8.e();
        if (bl) {
            uGCVideoDetailPlayListView.M();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void C() {
        Object object = this.f;
        int[] nArray = UGCVideoDetailPlayListView$a.a;
        int n8 = ((Enum)object).ordinal();
        int n9 = 1;
        if ((n8 = nArray[n8]) == n9) {
            object = this.getLocalViewModel().k();
            Fragment fragment = this.d;
            Intrinsics.e(fragment);
            v0 v02 = new v0(this);
            UGCVideoDetailPlayListView$b uGCVideoDetailPlayListView$b = new UGCVideoDetailPlayListView$b(v02);
            ((LiveData)object).j(fragment, uGCVideoDetailPlayListView$b);
            object = this.getLocalViewModel().i();
            Fragment fragment2 = this.d;
            Intrinsics.e(fragment2);
            w0 w02 = new w0(this);
            uGCVideoDetailPlayListView$b = new UGCVideoDetailPlayListView$b(w02);
            ((LiveData)object).j(fragment2, uGCVideoDetailPlayListView$b);
            return;
        }
        n9 = 2;
        if (n8 == n9) {
            object = this.getViewModel().M();
            Fragment fragment = this.d;
            Intrinsics.e(fragment);
            q0 q02 = new q0(this);
            UGCVideoDetailPlayListView$b uGCVideoDetailPlayListView$b = new UGCVideoDetailPlayListView$b(q02);
            ((LiveData)object).j(fragment, uGCVideoDetailPlayListView$b);
            object = this.getViewModel().G();
            Fragment fragment3 = this.d;
            Intrinsics.e(fragment3);
            u0 u02 = new u0(this);
            uGCVideoDetailPlayListView$b = new UGCVideoDetailPlayListView$b(u02);
            ((LiveData)object).j(fragment3, uGCVideoDetailPlayListView$b);
            return;
        }
        object = new NoWhenBranchMatchedException();
        throw object;
    }

    private static final Unit D(UGCVideoDetailPlayListView object, UGCVideoList object2) {
        Object object3;
        if (object2 != null && (object3 = ((UGCVideoList)object2).getItems()) != null) {
            Iterator iterator = object3;
            iterator = (Collection)object3;
            boolean bl = iterator.isEmpty();
            int n8 = 1;
            Object object4 = "playListAdapter";
            Object object5 = null;
            if (!bl) {
                Object object6;
                int n9;
                jg.c.k((View)object);
                iterator = (String)((UGCVideoDetailPlayListView)object).getViewModel().B().f();
                Object object7 = ((UGCVideoDetailPlayListView)object).l;
                if (object7 != null && (n9 = Intrinsics.c(object7, iterator)) == 0 && iterator != null && (n9 = iterator.length()) != 0) {
                    object6 = lg.a.a;
                    String string2 = ((UGCVideoDetailPlayListView)object).a;
                    object7 = ((UGCVideoDetailPlayListView)object).l;
                    CharSequence charSequence = new StringBuilder();
                    charSequence.append("Collection changed: ");
                    charSequence.append((String)object7);
                    charSequence.append(" -> ");
                    charSequence.append((String)((Object)iterator));
                    charSequence.append(", clearing list");
                    charSequence = charSequence.toString();
                    int n10 = 4;
                    boolean bl2 = false;
                    a$a.f((a$a)object6, string2, (String)charSequence, false, n10, null);
                    object7 = ((UGCVideoDetailPlayListView)object).c;
                    if (object7 == null) {
                        Intrinsics.z((String)object4);
                        n9 = 0;
                        object7 = null;
                    }
                    object4 = CollectionsKt.l();
                    ((BaseQuickAdapter)object7).n1((Collection)object4);
                    ((UGCVideoDetailPlayListView)object).l = iterator;
                } else {
                    object4 = ((UGCVideoDetailPlayListView)object).l;
                    if (object4 == null) {
                        ((UGCVideoDetailPlayListView)object).l = iterator;
                    }
                }
                iterator = ((UGCVideoDetailPlayListView)object).i;
                if (iterator != null && (iterator = ((UGCVideoList)object2).getItems()) != null) {
                    boolean bl3;
                    iterator = ((Iterable)((Object)iterator)).iterator();
                    while (bl3 = iterator.hasNext()) {
                        object7 = object4 = iterator.next();
                        object7 = ((UGCVideo)object4).videoUGCId();
                        n9 = Intrinsics.c(object7, object6 = ((UGCVideoDetailPlayListView)object).i) ? 1 : 0;
                        if (n9 == 0) continue;
                        object5 = object4;
                        break;
                    }
                    if ((object5 = (UGCVideo)object5) != null) {
                        ((UGCVideo)object5).setVideoIsPlaying(n8 != 0);
                    }
                }
                bl = ((UGCVideoList)object2).isLoadDown();
                object3 = TypeIntrinsics.c(object3);
                ((UGCVideoDetailPlayListView)object).N(bl, (List)object3, (UGCVideoList)object2);
            } else {
                boolean bl4;
                object3 = ((UGCVideoDetailPlayListView)object).c;
                if (object3 == null) {
                    Intrinsics.z((String)object4);
                    bl4 = false;
                    object3 = null;
                }
                if (!(bl4 = (object3 = (Collection)((BaseQuickAdapter)object3).getData()).isEmpty())) {
                    boolean bl5;
                    object2 = ((UGCVideoList)object2).getPager();
                    bl4 = false;
                    object3 = null;
                    if (object2 != null) {
                        object2 = ((Pager)object2).getHasMore();
                        iterator = Boolean.TRUE;
                        bl5 = Intrinsics.c(object2, iterator);
                    } else {
                        bl5 = false;
                        object2 = null;
                    }
                    if (bl5) {
                        object = ((UGCVideoDetailPlayListView)object).c;
                        if (object == null) {
                            Intrinsics.z((String)object4);
                        } else {
                            object5 = object;
                        }
                        object = ((BaseQuickAdapter)object5).h0();
                        ((f)object).s();
                    } else {
                        a$a a$a = lg.a.a;
                        String string3 = ((UGCVideoDetailPlayListView)object).a;
                        int n11 = 4;
                        boolean bl6 = false;
                        String string4 = "updateData , no more data==============";
                        Object var12_16 = null;
                        a$a.z(a$a, string3, string4, false, n11, null);
                        object2 = ((UGCVideoDetailPlayListView)object).c;
                        if (object2 == null) {
                            Intrinsics.z((String)object4);
                            bl5 = false;
                            object2 = null;
                        }
                        object2 = ((BaseQuickAdapter)object2).h0();
                        r6.f.u((f)object2, false, n8, null);
                        object = ((UGCVideoDetailPlayListView)object).c;
                        if (object == null) {
                            Intrinsics.z((String)object4);
                        } else {
                            object5 = object;
                        }
                        object = ((BaseQuickAdapter)object5).h0();
                        ((f)object).z(false);
                    }
                }
            }
        }
        return Unit.a;
    }

    private static final Unit E(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, UGCVideo object) {
        if (object != null && (object = ((UGCVideo)object).getUgcVideoId()) != null) {
            int n8 = 2;
            UGCVideoDetailPlayListView.R(uGCVideoDetailPlayListView, (String)object, null, n8, null);
            uGCVideoDetailPlayListView.H((String)object);
        }
        return Unit.a;
    }

    private static final Unit F(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, List list2) {
        boolean bl;
        Object object = list2;
        object = list2;
        if (object != null && !(bl = object.isEmpty())) {
            jg.c.k(uGCVideoDetailPlayListView);
            object = "null cannot be cast to non-null type kotlin.collections.MutableList<com.transsion.baselib.db.download.UGCVideoPlayable>";
            Intrinsics.f(list2, (String)object);
            List list3 = TypeIntrinsics.c(list2);
            int n8 = 4;
            boolean bl2 = true;
            UGCVideoDetailPlayListView.O(uGCVideoDetailPlayListView, bl2, list3, null, n8, null);
        }
        return Unit.a;
    }

    private static final Unit G(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, DownloadBean object) {
        if (object != null && (object = ((DownloadBean)object).getUgcVideoId()) != null) {
            int n8 = 2;
            UGCVideoDetailPlayListView.R(uGCVideoDetailPlayListView, (String)object, null, n8, null);
            uGCVideoDetailPlayListView.H((String)object);
        }
        return Unit.a;
    }

    private final void H(String string2) {
        int n8;
        if (string2 != null && (n8 = string2.length()) != 0) {
            RecyclerView recyclerView = this.b.d;
            t0 t02 = new t0(this, string2);
            long l8 = 500L;
            recyclerView.postDelayed(t02, l8);
        }
    }

    private static final void I(UGCVideoDetailPlayListView object, String object2) {
        int n8;
        int n9;
        block16: {
            Object object3;
            int n10;
            String string2;
            Object object4;
            Object object5;
            block15: {
                boolean bl;
                object5 = ((UGCVideoDetailPlayListView)object).c;
                object4 = null;
                string2 = "playListAdapter";
                if (object5 == null) {
                    Intrinsics.z(string2);
                    n10 = 0;
                    object5 = null;
                }
                object5 = ((BaseQuickAdapter)object5).getData().iterator();
                n9 = 0;
                n8 = 0;
                while (bl = object5.hasNext()) {
                    object3 = ((i1)object5.next()).videoUGCId();
                    bl = Intrinsics.c(object3, object2);
                    if (!bl) {
                        ++n8;
                        continue;
                    }
                    break block15;
                }
                n8 = -1;
            }
            object3 = lg.a.a;
            String string3 = ((UGCVideoDetailPlayListView)object).a;
            object5 = ((UGCVideoDetailPlayListView)object).c;
            if (object5 == null) {
                Intrinsics.z(string2);
            } else {
                object4 = object5;
            }
            object5 = ((BaseQuickAdapter)object4).getData();
            n10 = object5.size();
            object4 = new StringBuilder();
            string2 = "listScrollToPosition id:";
            ((StringBuilder)object4).append(string2);
            ((StringBuilder)object4).append((String)object2);
            ((StringBuilder)object4).append(", position:");
            ((StringBuilder)object4).append(n8);
            object2 = ", dataSize:";
            ((StringBuilder)object4).append((String)object2);
            ((StringBuilder)object4).append(n10);
            String string4 = ((StringBuilder)object4).toString();
            int n11 = 4;
            a$a.f((a$a)object3, string3, string4, false, n11, null);
            if (n8 < 0) {
                return;
            }
            object2 = Result.Companion;
            object2 = ((UGCVideoDetailPlayListView)object).b;
            object2 = ((q)object2).d;
            object2 = ((RecyclerView)object2).getLayoutManager();
            object5 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager";
            Intrinsics.f(object2, (String)object5);
            object2 = (LinearLayoutManager)object2;
            int n12 = ((UGCVideoDetailPlayListView)object).e;
            if (n12 <= 0) break block16;
            n9 = n12;
        }
        ((LinearLayoutManager)object2).scrollToPositionWithOffset(n8, n9);
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            Object object6 = ResultKt.a(throwable);
            Result.constructor-impl(object6);
        }
    }

    private final void J() {
        boolean bl;
        a$a a$a = lg.a.a;
        Object object = this.a;
        Object object2 = new String[]{"loadMoreData ------"};
        int n8 = 4;
        g g9 = null;
        Object object3 = a$a;
        a$a.r(a$a, (String)object, object2, false, n8, null);
        object3 = this.c;
        int n9 = 0;
        object = null;
        object2 = "playListAdapter";
        if (object3 == null) {
            Intrinsics.z((String)object2);
            bl = false;
            object3 = null;
        }
        if (!(bl = ((f)(object3 = ((BaseQuickAdapter)object3).h0())).p())) {
            object = this.a;
            object3 = a$a;
            a$a.z(a$a, (String)object, "loadMoreData , unable to load more", false, 4, null);
            return;
        }
        object3 = (String)this.getViewModel().B().f();
        if (object3 == null) {
            return;
        }
        g9 = this.c;
        if (g9 == null) {
            Intrinsics.z((String)object2);
        } else {
            object = g9;
        }
        object = (i1)CollectionsKt.v0(((BaseQuickAdapter)object).getData());
        if (object != null) {
            n9 = object.videoUGCPosition();
        } else {
            n9 = 0;
            object = null;
        }
        int n10 = n9 + 1;
        this.getViewModel().X((String)object3, n10, n9 += 9, true);
    }

    private static final UGCLocalVideoDetailViewModel K(UGCVideoDetailPlayListView object) {
        object = ((View)object).getContext();
        Intrinsics.f(object, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        object = (FragmentActivity)object;
        androidx.lifecycle.v0 v02 = new androidx.lifecycle.v0((androidx.lifecycle.y0)object);
        return (UGCLocalVideoDetailViewModel)v02.a(UGCLocalVideoDetailViewModel.class);
    }

    private static final void L(RecyclerView$m recyclerView$m, UGCVideoDetailPlayListView uGCVideoDetailPlayListView, boolean bl) {
        int n8 = recyclerView$m.getChildCount();
        for (int i8 = 0; i8 < n8; ++i8) {
            CharSequence charSequence;
            int n9;
            View view;
            TextView textView;
            Object object;
            RecyclerView$b0 recyclerView$b0;
            View view2 = recyclerView$m.getChildAt(i8);
            if (view2 == null || (recyclerView$b0 = ((RecyclerView)(object = uGCVideoDetailPlayListView.b.d)).getChildViewHolder(view2)) == null || (textView = (TextView)(view = recyclerView$b0.itemView).findViewById(n9 = R$id.tvTitleGradient)) == null || (n9 = textView.getVisibility()) != 0 || (n9 = (charSequence = textView.getText()) instanceof Spanned) == 0) continue;
            Spanned spanned = (Spanned)charSequence;
            n9 = spanned.length();
            com.transsion.baseui.widget.c[] cArray = spanned.getSpans(0, n9, com.transsion.baseui.widget.c.class);
            object = "getSpans(...)";
            Intrinsics.g(cArray, (String)object);
            n9 = cArray.length;
            for (int i9 = 0; i9 < n9; ++i9) {
                com.transsion.baseui.widget.c c9 = cArray[i9];
                if (bl) {
                    c9.m();
                    continue;
                }
                c9.k();
            }
        }
    }

    private final void M() {
        int n8;
        int n9;
        Object object = (String)this.getViewModel().B().f();
        if (object == null) {
            return;
        }
        Object object2 = this.c;
        int n10 = 0;
        Object object3 = null;
        String string2 = "playListAdapter";
        if (object2 == null) {
            Intrinsics.z(string2);
            n9 = 0;
            object2 = null;
        }
        if ((n9 = (object2 = (i1)CollectionsKt.k0(((BaseQuickAdapter)object2).getData())) != null ? object2.videoUGCPosition() : n8) <= (n8 = 1)) {
            object = this.c;
            if (object == null) {
                Intrinsics.z(string2);
            } else {
                object3 = object;
            }
            ((BaseQuickAdapter)object3).o0().d(false);
            return;
        }
        g g9 = this.c;
        if (g9 == null) {
            Intrinsics.z(string2);
        } else {
            object3 = g9;
        }
        ((BaseQuickAdapter)object3).o0().e(n8 != 0);
        n10 = n9 + -1;
        n9 = Math.max(n9 + -9, n8);
        this.getViewModel().X((String)object, n9, n10, false);
    }

    private final void N(boolean bl, List object, UGCVideoList object2) {
        Object object3;
        int n8;
        int n9;
        Object object4 = this.c;
        CharSequence charSequence = "playListAdapter";
        if (object4 == null) {
            Intrinsics.z((String)charSequence);
            n9 = 0;
            object4 = null;
        }
        if ((n9 = (object4 = ((BaseQuickAdapter)object4).getData()).isEmpty()) != 0 && (object4 = this.i) != null) {
            n8 = 2;
            UGCVideoDetailPlayListView.R(this, (String)object4, null, n8, null);
        }
        if ((object4 = this.c) == null) {
            Intrinsics.z((String)charSequence);
            n9 = 0;
            object4 = null;
        }
        object4 = ((BaseQuickAdapter)object4).getData();
        Object object5 = object4;
        object5 = (Collection)object4;
        n8 = object5.isEmpty() ? 1 : 0;
        if (n8 == 0) {
            object5 = object;
            object5 = (Collection)object;
            n8 = object5.isEmpty() ? 1 : 0;
            if (n8 == 0 && (n8 = (int)(this.u((List)object4, (List)object, bl, (UGCVideoList)object2) ? 1 : 0)) != 0) {
                a$a a$a = lg.a.a;
                String string2 = this.a;
                n9 = object4.size();
                int n10 = object.size();
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append("updateData: Ignoring non-continuous data. Current list size: ");
                ((StringBuilder)charSequence).append(n9);
                ((StringBuilder)charSequence).append(", New items: ");
                ((StringBuilder)charSequence).append(n10);
                ((StringBuilder)charSequence).append(", isLoadDown: ");
                ((StringBuilder)charSequence).append(bl);
                String string3 = ((StringBuilder)charSequence).toString();
                a$a.f(a$a, string2, string3, false, 4, null);
                this.P(bl, (UGCVideoList)object2);
                return;
            }
        }
        if ((n8 = (object4 = this.d) instanceof UGCVideoDetailBaseFragment) != 0) {
            object4 = (UGCVideoDetailBaseFragment)object4;
        } else {
            n9 = 0;
            object4 = null;
        }
        if (object4 != null) {
            object4 = ((UGCVideoDetailBaseFragment)object4).w0();
        } else {
            n9 = 0;
            object4 = null;
        }
        if (object4 != null && (n8 = object4.length()) != 0) {
            boolean bl2;
            object5 = object;
            object5 = ((Iterable)object).iterator();
            while (bl2 = object5.hasNext()) {
                String string4;
                object3 = (i1)object5.next();
                int n11 = object3 instanceof UGCVideo;
                if (n11 == 0 || (string4 = ((UGCVideo)(object3 = (UGCVideo)object3)).getOps()) != null && (n11 = string4.length()) != 0) continue;
                ((UGCVideo)object3).setOps((String)object4);
            }
        }
        a$a a$a = lg.a.a;
        String string5 = this.a;
        n9 = object.size();
        object5 = new Object();
        ((StringBuilder)object5).append("updateData , isLoadDown\uff1a");
        ((StringBuilder)object5).append(bl);
        object3 = ", items:";
        ((StringBuilder)object5).append((String)object3);
        ((StringBuilder)object5).append(n9);
        String string6 = ((StringBuilder)object5).toString();
        int n12 = 4;
        a$a.v(a$a, string5, string6, false, n12, null);
        if (bl) {
            this.P(bl, (UGCVideoList)object2);
            object2 = this.c;
            if (object2 == null) {
                Intrinsics.z((String)charSequence);
                object2 = null;
            }
            object4 = object;
            object4 = (Collection)object;
            ((BaseQuickAdapter)object2).q((Collection)object4);
        } else {
            object2 = this.c;
            if (object2 == null) {
                Intrinsics.z((String)charSequence);
                object2 = null;
            }
            object4 = object;
            object4 = (Collection)object;
            n8 = 0;
            object5 = null;
            ((BaseQuickAdapter)object2).o(0, (Collection)object4);
            object2 = this.c;
            if (object2 == null) {
                Intrinsics.z((String)charSequence);
                object2 = null;
            }
            object2 = ((BaseQuickAdapter)object2).o0();
            ((r6.g)object2).e(false);
        }
        object2 = this.f;
        object4 = UGCVideoPlayFrom.ON_LINE_VIDEO;
        if (object2 == object4) {
            object = (Iterable)object;
            object2 = new ArrayList();
            object = object.iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                object4 = (i1)object.next();
                boolean bl3 = object4 instanceof UGCVideo;
                if (bl3) {
                    object4 = (UGCVideo)object4;
                } else {
                    n9 = 0;
                    object4 = null;
                }
                if (object4 == null) continue;
                object2.add(object4);
            }
            object = this.getViewModel();
            ((UGCVideoDetailViewModel)object).u((List)object2, bl);
        }
    }

    static /* synthetic */ void O(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, boolean bl, List list2, UGCVideoList uGCVideoList, int n8, Object object) {
        if ((n8 &= 4) != 0) {
            uGCVideoList = null;
        }
        uGCVideoDetailPlayListView.N(bl, list2, uGCVideoList);
    }

    private final void P(boolean bl, UGCVideoList object) {
        boolean bl2;
        Object object2;
        if (!bl) {
            return;
        }
        bl = false;
        Object object3 = null;
        if (object != null && (object = ((UGCVideoList)object).getPager()) != null) {
            object = ((Pager)object).getHasMore();
            object2 = Boolean.TRUE;
            bl2 = Intrinsics.c(object, object2);
        } else {
            bl2 = false;
            object = null;
        }
        object2 = lg.a.a;
        Object object4 = this.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("updateLoadMoreState , hasMore:");
        charSequence.append(bl2);
        charSequence = charSequence.toString();
        int n8 = 4;
        a$a.z((a$a)object2, (String)object4, (String)charSequence, false, n8, null);
        object2 = "playListAdapter";
        object4 = null;
        if (bl2) {
            object3 = this.c;
            if (object3 == null) {
                Intrinsics.z((String)object2);
            } else {
                object4 = object3;
            }
            object3 = ((BaseQuickAdapter)object4).h0();
            ((f)object3).s();
        } else {
            object = this.c;
            if (object == null) {
                Intrinsics.z((String)object2);
                bl2 = false;
                object = null;
            }
            object = ((BaseQuickAdapter)object).h0();
            int n9 = 1;
            r6.f.u((f)object, false, n9, null);
            object = this.c;
            if (object == null) {
                Intrinsics.z((String)object2);
            } else {
                object4 = object;
            }
            object = ((BaseQuickAdapter)object4).h0();
            ((f)object).z(false);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void Q(String object, String object2) {
        Object object3;
        Object object4;
        int n8 = 2;
        int n9 = 1;
        if (object2 == null) {
            object4 = UGCVideoDetailPlayListView$a.a;
            object2 = this.f;
            int n10 = ((Enum)object2).ordinal();
            Object object5 = object4[n10];
            if (object5 != n9) {
                if (object5 != n8) {
                    object = new NoWhenBranchMatchedException();
                    throw object;
                }
                object2 = this.getViewModel().E();
            } else {
                object2 = this.i;
            }
        }
        object4 = this.f;
        int[] nArray = UGCVideoDetailPlayListView$a.a;
        int n11 = ((Enum)object4).ordinal();
        if ((n11 = nArray[n11]) != n9) {
            if (n11 != n8) {
                object = new NoWhenBranchMatchedException();
                throw object;
            }
            object3 = this.getViewModel();
            ((UGCVideoDetailViewModel)object3).f0((String)object);
        } else {
            object3 = this.getLocalViewModel().f();
            ((b0)object3).q(object);
        }
        this.i = object;
        object3 = this.c;
        if (object3 == null) {
            Intrinsics.z("playListAdapter");
            n8 = 0;
            object3 = null;
        }
        ((g)object3).E1((String)object, (String)object2);
    }

    static /* synthetic */ void R(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, String string2, String string3, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            string3 = null;
        }
        uGCVideoDetailPlayListView.Q(string2, string3);
    }

    private static final UGCVideoDetailViewModel S(UGCVideoDetailPlayListView object) {
        object = ((View)object).getContext();
        Intrinsics.f(object, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        object = (FragmentActivity)object;
        androidx.lifecycle.v0 v02 = new androidx.lifecycle.v0((androidx.lifecycle.y0)object);
        return (UGCVideoDetailViewModel)v02.a(UGCVideoDetailViewModel.class);
    }

    private final UGCLocalVideoDetailViewModel getLocalViewModel() {
        return (UGCLocalVideoDetailViewModel)this.h.getValue();
    }

    private final UGCVideoDetailViewModel getViewModel() {
        return (UGCVideoDetailViewModel)this.g.getValue();
    }

    public static /* synthetic */ Unit h(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, List list2) {
        return UGCVideoDetailPlayListView.F(uGCVideoDetailPlayListView, list2);
    }

    public static /* synthetic */ Unit i(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, UGCVideoList uGCVideoList) {
        return UGCVideoDetailPlayListView.D(uGCVideoDetailPlayListView, uGCVideoList);
    }

    public static /* synthetic */ Unit j(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, DownloadBean downloadBean) {
        return UGCVideoDetailPlayListView.G(uGCVideoDetailPlayListView, downloadBean);
    }

    public static /* synthetic */ void k(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, View view) {
        UGCVideoDetailPlayListView.y(uGCVideoDetailPlayListView, view);
    }

    public static /* synthetic */ void l(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, String string2) {
        UGCVideoDetailPlayListView.I(uGCVideoDetailPlayListView, string2);
    }

    public static /* synthetic */ Unit m(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, UGCVideo uGCVideo) {
        return UGCVideoDetailPlayListView.E(uGCVideoDetailPlayListView, uGCVideo);
    }

    public static /* synthetic */ UGCVideoDetailViewModel n(UGCVideoDetailPlayListView uGCVideoDetailPlayListView) {
        return UGCVideoDetailPlayListView.S(uGCVideoDetailPlayListView);
    }

    public static /* synthetic */ void o(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, g g9, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCVideoDetailPlayListView.z(uGCVideoDetailPlayListView, g9, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void p(UGCVideoDetailPlayListView uGCVideoDetailPlayListView) {
        UGCVideoDetailPlayListView.B(uGCVideoDetailPlayListView);
    }

    public static /* synthetic */ void q(UGCVideoDetailPlayListView uGCVideoDetailPlayListView) {
        UGCVideoDetailPlayListView.A(uGCVideoDetailPlayListView);
    }

    public static /* synthetic */ UGCLocalVideoDetailViewModel r(UGCVideoDetailPlayListView uGCVideoDetailPlayListView) {
        return UGCVideoDetailPlayListView.K(uGCVideoDetailPlayListView);
    }

    public static /* synthetic */ UGCVideo s(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, int n8) {
        return UGCVideoDetailPlayListView.w(uGCVideoDetailPlayListView, n8);
    }

    public static /* synthetic */ void t(RecyclerView$m recyclerView$m, UGCVideoDetailPlayListView uGCVideoDetailPlayListView, boolean bl) {
        UGCVideoDetailPlayListView.L(recyclerView$m, uGCVideoDetailPlayListView, bl);
    }

    private final boolean u(List object, List object2, boolean bl, UGCVideoList serializable) {
        int n8;
        if (serializable != null && (serializable = ((UGCVideoList)serializable).getPager()) != null) {
            serializable = ((Pager)serializable).getHasMore();
            Boolean bl2 = Boolean.TRUE;
            n8 = Intrinsics.c(serializable, bl2);
        } else {
            n8 = 0;
            serializable = null;
        }
        if (n8 == 0) {
            return false;
        }
        n8 = 1;
        if (bl) {
            int n9;
            int n10;
            if ((object = (i1)CollectionsKt.v0((List)object)) != null) {
                n10 = object.videoUGCPosition();
            } else {
                n10 = 0;
                object = null;
            }
            object2 = (i1)CollectionsKt.k0((List)object2);
            if (object2 != null) {
                n9 = object2.videoUGCPosition();
            } else {
                n9 = 0;
                object2 = null;
            }
            if (n9 != (n10 += n8)) {
                return n8 != 0;
            }
        } else {
            int n11;
            int n12;
            if ((object = (i1)CollectionsKt.k0((List)object)) != null) {
                n12 = object.videoUGCPosition();
            } else {
                n12 = 0;
                object = null;
            }
            object2 = (i1)CollectionsKt.v0((List)object2);
            if (object2 != null) {
                n11 = object2.videoUGCPosition();
            } else {
                n11 = 0;
                object2 = null;
            }
            if (n11 != (n12 -= n8)) {
                return n8 != 0;
            }
        }
        return false;
    }

    private final void v() {
        Object object = this.f;
        Object object2 = UGCVideoPlayFrom.ON_LINE_VIDEO;
        if (object != object2) {
            return;
        }
        object = this.d;
        boolean bl = object instanceof UGCVideoDetailBaseFragment;
        String string2 = null;
        object = bl ? (UGCVideoDetailBaseFragment)object : null;
        com.transsion.ugcvideodetail.hepler.g g9 = com.transsion.ugcvideodetail.hepler.g.a;
        RecyclerView recyclerView = this.b.d;
        object2 = "ugcDetailPlayListRv";
        Intrinsics.g(recyclerView, (String)object2);
        UGCVideoDetailViewModel uGCVideoDetailViewModel = this.getViewModel();
        String string3 = this.k;
        x0 x02 = new x0(this);
        Object object3 = object != null ? (object2 = ((UGCVideoDetailBaseFragment)object).C0()) : null;
        UGCVideoPlayFrom uGCVideoPlayFrom = object != null ? (object2 = ((UGCVideoDetailBaseFragment)object).A0()) : null;
        if (object != null) {
            string2 = ((UGCVideoDetailBaseFragment)object).z0();
        }
        this.j = object = com.transsion.ugcvideodetail.hepler.g.b(g9, recyclerView, uGCVideoDetailViewModel, string3, x02, (String)object3, (String)((Object)uGCVideoPlayFrom), string2, null, 128, null);
    }

    private static final UGCVideo w(UGCVideoDetailPlayListView object, int n8) {
        object = ((UGCVideoDetailPlayListView)object).c;
        Object object2 = null;
        if (object == null) {
            Intrinsics.z("playListAdapter");
            object = null;
        }
        if ((n8 = (object = CollectionsKt.l0(((BaseQuickAdapter)object).getData(), n8)) instanceof UGCVideo) != 0) {
            object2 = object;
            object2 = (UGCVideo)object;
        }
        return object2;
    }

    private final void x() {
        Object object;
        Object object2 = null;
        int n8 = 1;
        int n9 = 0;
        g g9 = null;
        Object object3 = new g(false, n8, null);
        Object object4 = new z0(this, (g)object3);
        ((BaseQuickAdapter)object3).w1((d)object4);
        object4 = this.f;
        Object object5 = UGCVideoPlayFrom.ON_LINE_VIDEO;
        if (object4 == object5) {
            ((BaseQuickAdapter)object3).h0().z(n8 != 0);
            ((BaseQuickAdapter)object3).h0().y(n8 != 0);
            object4 = ((BaseQuickAdapter)object3).h0();
            int n10 = 3;
            ((f)object4).E(n10);
            object4 = ((BaseQuickAdapter)object3).h0();
            object5 = new a1(this);
            ((f)object4).D((p6.f)object5);
            object4 = ((BaseQuickAdapter)object3).h0();
            object5 = new UGCVideoDetailHorLoadMoreView();
            ((f)object4).C((a)object5);
            ((BaseQuickAdapter)object3).o0().d(n8 != 0);
            object = ((BaseQuickAdapter)object3).o0();
            int n11 = 2;
            ((r6.g)object).c(n11);
            object = ((BaseQuickAdapter)object3).o0();
            object4 = new b1(this);
            ((r6.g)object).b((p6.g)object4);
        }
        this.c = object3;
        object3 = this.b.d;
        object4 = ((View)object3).getContext();
        object = new NpaLinearLayoutManager((Context)object4, 0, false);
        ((RecyclerView)object3).setLayoutManager((RecyclerView$m)object);
        object2 = this.c;
        if (object2 == null) {
            object2 = "playListAdapter";
            Intrinsics.z((String)object2);
        } else {
            g9 = object2;
        }
        ((RecyclerView)object3).setAdapter(g9);
        n8 = dk.a.b(12);
        n9 = dk.a.b(8);
        object2 = new c(n8, n9);
        ((RecyclerView)object3).addItemDecoration((RecyclerView$l)object2);
        object3 = this.b.b;
        object2 = new c1(this);
        ((View)object3).setOnClickListener((View.OnClickListener)object2);
    }

    private static final void y(UGCVideoDetailPlayListView object, View object2) {
        object2 = ((UGCVideoDetailPlayListView)object).d;
        if (object2 != null) {
            UGCVideoDialogPlayListTabFragment uGCVideoDialogPlayListTabFragment = UGCVideoDialogPlayListTabFragment.j.a();
            object = ((UGCVideoDetailPlayListView)object).f.getValue();
            object = TuplesKt.a("VIDEO_FROM", object);
            int n8 = 1;
            Pair[] pairArray = new Pair[n8];
            pairArray[0] = object;
            object = androidx.core.os.d.b(pairArray);
            uGCVideoDialogPlayListTabFragment.setArguments((Bundle)object);
            int n9 = R$id.flBottomDialogContainer;
            uGCVideoDialogPlayListTabFragment.n0((Fragment)object2, n9);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final void z(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, g g9, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        int n9;
        Object object = uGCVideoDetailPlayListView;
        Object object2 = baseQuickAdapter;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        object2 = view;
        Intrinsics.h(view, "view");
        Object object3 = com.transsion.baseui.util.c.a;
        int n10 = view.getId();
        long l8 = 2000L;
        boolean bl = ((com.transsion.baseui.util.c)object3).a(n10, l8);
        if (bl) {
            return;
        }
        object3 = uGCVideoDetailPlayListView.c;
        n10 = 0;
        object2 = null;
        if (object3 == null) {
            Intrinsics.z("playListAdapter");
            bl = false;
            object3 = null;
        }
        if ((object3 = (i1)CollectionsKt.l0(((BaseQuickAdapter)object3).getData(), n8)) == null) {
            return;
        }
        Object object4 = object3.videoUGCId();
        Object object5 = ((UGCVideoDetailPlayListView)object).f;
        int[] nArray = UGCVideoDetailPlayListView$a.a;
        int n11 = ((Enum)object5).ordinal();
        n11 = nArray[n11];
        int n12 = 2;
        int n13 = 1;
        if (n11 != n13) {
            if (n11 != n12) {
                object = new NoWhenBranchMatchedException();
                throw object;
            }
            object5 = uGCVideoDetailPlayListView.getViewModel().E();
        } else {
            object5 = ((UGCVideoDetailPlayListView)object).i;
        }
        boolean bl2 = Intrinsics.c(object4, object5);
        if (bl2 && object4 != null && (n9 = object4.length()) != 0) {
            return;
        }
        object4 = ((UGCVideoDetailPlayListView)object).d;
        bl2 = object4 instanceof UGCVideoDetailBaseFragment;
        if (bl2) {
            object4 = (UGCVideoDetailBaseFragment)object4;
        } else {
            n9 = 0;
            object4 = null;
        }
        if (object5 != null && (n11 = object5.length()) != 0 && object4 != null) {
            ((UGCVideoDetailBaseFragment)object4).M0();
        }
        object5 = ((UGCVideoDetailPlayListView)object).f;
        n11 = ((Enum)object5).ordinal();
        if ((n11 = nArray[n11]) != n13) {
            if (n11 != n12) {
                object = new NoWhenBranchMatchedException();
                throw object;
            }
            object5 = uGCVideoDetailPlayListView.getViewModel();
            Object object6 = object3.videoUGCId();
            if (object6 == null) {
                object6 = "";
            }
            String string2 = (String)uGCVideoDetailPlayListView.getViewModel().B().f();
            ((UGCVideoDetailViewModel)object5).c0((String)object6, string2);
            n11 = object3 instanceof UGCVideo;
            if (n11 != 0) {
                object5 = com.transsion.ugcvideodetail.hepler.g.a;
                object6 = object3;
                object6 = (UGCVideo)object3;
                string2 = ((UGCVideoDetailPlayListView)object).k;
                String string3 = object4 != null ? ((UGCVideoDetailBaseFragment)object4).C0() : null;
                Object object7 = object4 != null ? ((UGCVideoDetailBaseFragment)object4).A0() : null;
                if (object4 != null) {
                    object2 = ((UGCVideoDetailBaseFragment)object4).z0();
                }
                object4 = object5;
                object5 = object6;
                object6 = string2;
                string2 = string3;
                string3 = object7;
                object7 = object2;
                ((com.transsion.ugcvideodetail.hepler.g)object4).c((UGCVideo)object5, n8, (String)object6, string2, string3, (String)object2);
            }
        } else {
            object2 = object3.videoResourceId();
            if (object2 != null) {
                object4 = uGCVideoDetailPlayListView.getLocalViewModel();
                ((UGCLocalVideoDetailViewModel)object4).h((String)object2);
            }
        }
        object2 = ((UGCVideoDetailPlayListView)object).f;
        n10 = ((Enum)object2).ordinal();
        if ((n10 = nArray[n10]) != n13) {
            if (n10 != n12) {
                object = new NoWhenBranchMatchedException();
                throw object;
            }
            object2 = uGCVideoDetailPlayListView.getViewModel().E();
        } else {
            object2 = ((UGCVideoDetailPlayListView)object).i;
        }
        object4 = ((i1)object3).videoUGCId();
        object5 = g9;
        g9.E1((String)object4, (String)object2);
        object3 = ((i1)object3).videoUGCId();
        uGCVideoDetailPlayListView.H((String)object3);
    }

    public final void clearExposureCache() {
        b b9 = this.j;
        if (b9 != null) {
            b9.f();
        }
    }

    public final List getPlayListData() {
        g g9 = this.c;
        if (g9 == null) {
            Intrinsics.z("playListAdapter");
            g9 = null;
        }
        return g9.getData();
    }

    public final void pauseAnimatedImageSpans(boolean bl) {
        RecyclerView$m recyclerView$m = this.b.d.getLayoutManager();
        if (recyclerView$m == null) {
            return;
        }
        RecyclerView recyclerView = this.b.d;
        y0 y02 = new y0(recyclerView$m, this, bl);
        recyclerView.post(y02);
    }

    public final void replacePlayListData(List object) {
        boolean bl;
        Intrinsics.h(object, "items");
        Object object2 = lg.a.a;
        String string2 = this.a;
        int bl2 = object.size();
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("replacePlayListData: Replacing list with ");
        ((StringBuilder)object3).append(bl2);
        ((StringBuilder)object3).append(" items");
        object3 = ((StringBuilder)object3).toString();
        int n8 = 4;
        int n9 = 0;
        String string3 = null;
        a$a.f((a$a)object2, string2, (String)object3, false, n8, null);
        Object object4 = this.d;
        int n10 = object4 instanceof UGCVideoDetailBaseFragment;
        string2 = null;
        if (n10 != 0) {
            object4 = (UGCVideoDetailBaseFragment)object4;
        } else {
            boolean bl3 = false;
            object4 = null;
        }
        if (object4 != null) {
            object4 = ((UGCVideoDetailBaseFragment)object4).w0();
        } else {
            boolean bl4 = false;
            object4 = null;
        }
        object = CollectionsKt.U0((Collection)object);
        if (object4 != null && (n10 = object4.length()) != 0) {
            object2 = object;
            object2 = ((Iterable)object).iterator();
            while (bl = object2.hasNext()) {
                object3 = (i1)object2.next();
                n9 = object3 instanceof UGCVideo;
                if (n9 == 0 || (string3 = ((UGCVideo)(object3 = (UGCVideo)object3)).getOps()) != null && (n9 = string3.length()) != 0) continue;
                ((UGCVideo)object3).setOps((String)object4);
            }
        }
        if ((object4 = this.i) != null) {
            block16: {
                object4 = object;
                object4 = ((Iterable)object).iterator();
                while ((n10 = (int)(object4.hasNext() ? 1 : 0)) != 0) {
                    object3 = object2 = object4.next();
                    object3 = ((i1)object2).videoUGCId();
                    bl = Intrinsics.c(object3, string3 = this.i);
                    if (!bl) continue;
                    break block16;
                }
                n10 = 0;
                object2 = null;
            }
            object2 = (i1)object2;
            if (object2 != null) {
                boolean bl5 = true;
                object2.setVideoIsPlaying(bl5);
            }
        }
        if ((object4 = this.c) == null) {
            Intrinsics.z("playListAdapter");
            boolean bl6 = false;
            object4 = null;
        }
        object2 = object;
        object2 = (Collection)object;
        ((BaseQuickAdapter)object4).n1((Collection)object2);
        object4 = this.f;
        object2 = UGCVideoPlayFrom.ON_LINE_VIDEO;
        if (object4 == object2) {
            object = (Iterable)object;
            object4 = new ArrayList();
            object = object.iterator();
            while ((n10 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                object2 = (i1)object.next();
                bl = object2 instanceof UGCVideo;
                if (bl) {
                    object2 = (UGCVideo)object2;
                } else {
                    n10 = 0;
                    object2 = null;
                }
                if (object2 == null) continue;
                object4.add(object2);
            }
            boolean bl7 = object4.isEmpty();
            if (!bl7) {
                object = this.getViewModel().C();
                object4 = CollectionsKt.U0((Collection)object4);
                ((b0)object).q(object4);
            }
        }
        if ((object = this.i) != null) {
            this.H((String)object);
        }
    }

    public final void setParentFragment(Fragment object, UGCVideoPlayFrom uGCVideoPlayFrom) {
        Intrinsics.h(object, "fragment");
        String string2 = "videoPlayFrom";
        Intrinsics.h((Object)uGCVideoPlayFrom, string2);
        this.f = uGCVideoPlayFrom;
        this.d = object;
        boolean bl = object instanceof UGCVideoDetailBaseFragment;
        object = bl ? ((UGCVideoDetailBaseFragment)object).x0() : null;
        this.k = object;
        this.x();
        this.C();
        this.v();
    }
}

