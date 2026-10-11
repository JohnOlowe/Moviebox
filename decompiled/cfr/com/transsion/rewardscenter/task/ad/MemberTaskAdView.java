/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.ad.bidding.video.BiddingVideoManager$Companion;
import com.transsion.rewardscenter.task.ad.AdTaskState;
import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper;
import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper$a;
import com.transsion.rewardscenter.task.ad.MemberTaskAdHelper;
import com.transsion.rewardscenter.task.ad.MemberTaskAdHelper$a;
import com.transsion.rewardscenter.task.ad.d;
import com.transsion.rewardscenter.task.ad.d$a;
import com.transsion.rewardscenter.task.ad.g;
import com.transsion.rewardscenter.task.ad.h;
import com.transsion.rewardscenter.task.ad.i;
import com.transsion.rewardscenter.task.ad.u;
import com.transsion.rewardscenter.task.ad.v;
import com.transsion.rewardscenter.task.ad.v$a;
import com.transsion.rewardscenter.task.ad.v$b;
import com.transsion.rewardscenter.task.ad.v$c;
import com.transsion.rewardscenter.utils.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import wp.a;

public final class MemberTaskAdView
extends ConstraintLayout {
    public static final int $stable = 8;
    private MemberTaskAdHelper a;
    private d b;
    private RecyclerView c;

    public MemberTaskAdView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public MemberTaskAdView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public MemberTaskAdView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
        this.r();
    }

    public /* synthetic */ MemberTaskAdView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    private final List getFullList() {
        Collection<Object> collection;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Object object = u.a.e();
        int n8 = CollectionsKt.v((Iterable)object, 10);
        Object object2 = new Object(n8);
        object = object.iterator();
        while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            collection = ((v$c)object.next()).i();
            object2.add(collection);
        }
        object = CollectionsKt.W0(object2);
        object2 = u.a;
        collection = ((u)object2).e();
        n8 = collection.isEmpty() ? 1 : 0;
        if (n8 == 0) {
            collection = ((u)object2).e();
            arrayList.addAll(collection);
        }
        if ((n8 = (int)((collection = (Collection)((u)object2).d()).isEmpty() ? 1 : 0)) == 0) {
            boolean bl;
            object2 = ((u)object2).d();
            collection = new Collection<Object>();
            object2 = object2.iterator();
            while (bl = object2.hasNext()) {
                Object t8;
                Object object3 = t8 = object2.next();
                object3 = ((v$a)t8).i();
                boolean bl2 = object.contains(object3);
                if (bl2) continue;
                collection.add(t8);
            }
            arrayList.addAll(collection);
        }
        object = new v$b(null, 1, null);
        arrayList.add(object);
        return arrayList;
    }

    public static /* synthetic */ Unit h(MemberTaskAdView memberTaskAdView) {
        return MemberTaskAdView.t(memberTaskAdView);
    }

    public static /* synthetic */ Unit i(MemberTaskAdView memberTaskAdView, List list2) {
        return MemberTaskAdView.q(memberTaskAdView, list2);
    }

    public static /* synthetic */ Unit j(MemberTaskAdView memberTaskAdView, List list2) {
        return MemberTaskAdView.o(memberTaskAdView, list2);
    }

    private final void k() {
        int n8;
        Object object = this.b;
        if (object == null || (object = ((BaseQuickAdapter)object).getData()) == null) {
            object = CollectionsKt.l();
        }
        object = ((Iterable)object).iterator();
        int n9 = 0;
        while ((n8 = object.hasNext()) != 0) {
            String string2;
            int n10;
            String string3;
            a$a a$a;
            Object object2;
            n8 = n9 + 1;
            Object object3 = (v)object.next();
            boolean bl = object3 instanceof v$c;
            String string4 = " state: ";
            if (bl) {
                object2 = this.a;
                if (object2 != null && (bl = ((BaseStageTaskAdHelper)object2).n((v$c)(object3 = (v$c)object3)))) {
                    a$a = lg.a.a;
                    object3 = ((v$c)object3).e();
                    object2 = new StringBuilder();
                    ((StringBuilder)object2).append("MemberTaskAdView----> update stage index: ");
                    ((StringBuilder)object2).append(n9);
                    ((StringBuilder)object2).append(string4);
                    ((StringBuilder)object2).append(object3);
                    string3 = ((StringBuilder)object2).toString();
                    n10 = 4;
                    string2 = "StageTaskAd";
                    a$a.f(a$a, string2, string3, false, n10, null);
                    object3 = this.b;
                    if (object3 != null) {
                        ((RecyclerView$Adapter)object3).notifyItemChanged(n9);
                    }
                }
            } else {
                bl = object3 instanceof v$a;
                if (bl && (object2 = this.a) != null && (bl = ((BaseStageTaskAdHelper)object2).m((v$a)(object3 = (v$a)object3)))) {
                    a$a = lg.a.a;
                    object3 = ((v$a)object3).e();
                    object2 = new StringBuilder();
                    ((StringBuilder)object2).append("MemberTaskAdView----> update regular index: ");
                    ((StringBuilder)object2).append(n9);
                    ((StringBuilder)object2).append(string4);
                    ((StringBuilder)object2).append(object3);
                    string3 = ((StringBuilder)object2).toString();
                    n10 = 4;
                    string2 = "StageTaskAd";
                    a$a.f(a$a, string2, string3, false, n10, null);
                    object3 = this.b;
                    if (object3 != null) {
                        ((RecyclerView$Adapter)object3).notifyItemChanged(n9);
                    }
                }
            }
            n9 = n8;
        }
    }

    private final void l() {
        int n8;
        long l8;
        long l9;
        long l10;
        long l11;
        Object object = this.a;
        if (object != null && (l11 = (l10 = (l9 = ((BaseStageTaskAdHelper)object).h()) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1)) == false) {
            return;
        }
        object = this.b;
        if (object == null || (object = ((BaseQuickAdapter)object).getData()) == null) {
            object = CollectionsKt.l();
        }
        object = ((Iterable)object).iterator();
        int n9 = 0;
        while ((n8 = object.hasNext()) != 0) {
            Object object2;
            n8 = n9 + 1;
            Object object3 = (v)object.next();
            boolean bl = object3 instanceof v$c;
            if (bl) {
                boolean bl2;
                object2 = this.a;
                if (object2 != null && (bl2 = object2.l((v$c)(object3 = (v$c)object3))) && (object3 = this.b) != null) {
                    ((RecyclerView$Adapter)object3).notifyItemChanged(n9);
                }
            } else {
                AdTaskState adTaskState;
                bl = object3 instanceof v$a;
                if (bl && (object2 = ((v$a)(object3 = (v$a)object3)).e()) == (adTaskState = AdTaskState.PLAYING)) {
                    object2 = AdTaskState.PLAYED;
                    ((v$a)object3).m((AdTaskState)((Object)object2));
                    object3 = this.b;
                    if (object3 != null) {
                        ((RecyclerView$Adapter)object3).notifyItemChanged(n9);
                    }
                }
            }
            n9 = n8;
        }
    }

    private final void m(String string2) {
        int n8;
        Iterator iterator = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("MemberTaskAdView --> checkAdsInstallStatus packageName = ");
        charSequence.append(string2);
        String string3 = charSequence.toString();
        int n9 = 4;
        charSequence = "StageTaskAd";
        v v8 = null;
        a$a.f((a$a)((Object)iterator), (String)charSequence, string3, false, n9, null);
        iterator = this.b;
        if (iterator == null || (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) == null) {
            iterator = CollectionsKt.l();
        }
        iterator = ((Iterable)((Object)iterator)).iterator();
        int n10 = 0;
        charSequence = null;
        while ((n8 = iterator.hasNext()) != 0) {
            String string4;
            n8 = n10 + 1;
            v8 = (v)iterator.next();
            n9 = v8 instanceof v$c;
            if (n9 != 0) {
                string4 = ((v$c)(v8 = (v$c)v8)).i();
                n9 = Intrinsics.c(string4, string2) ? 1 : 0;
                if (n9 != 0) {
                    this.w((v$c)v8, n10);
                }
            } else {
                n9 = v8 instanceof v$a;
                if (n9 != 0 && (n9 = (int)(Intrinsics.c(string4 = ((v$a)(v8 = (v$a)v8)).i(), string2) ? 1 : 0)) != 0) {
                    this.v((v$a)v8, n10);
                }
            }
            n10 = n8;
        }
    }

    private final void n() {
        MemberTaskAdHelper memberTaskAdHelper = this.a;
        if (memberTaskAdHelper != null) {
            i i8 = new i(this);
            memberTaskAdHelper.X(i8);
        }
    }

    private static final Unit o(MemberTaskAdView memberTaskAdView, List list2) {
        boolean bl;
        CharSequence charSequence;
        String string2;
        boolean bl2;
        boolean bl3;
        boolean bl4;
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        Object object6 = list2;
        Intrinsics.h(list2, "newRegularItems");
        object6 = list2;
        int n8 = CollectionsKt.v((Iterable)object6, 10);
        Collection<String> collection = new Collection<String>(n8);
        object6 = object6.iterator();
        while ((n8 = (int)(object6.hasNext() ? 1 : 0)) != 0) {
            object4 = object5 = object6.next();
            object5 = u.a;
            object4 = (v$a)object5;
            object3 = ((v$a)object4).i();
            object2 = ((u)object5).l((String)object3);
            if (object2 != null) {
                int n9 = 495;
                boolean bl6 = false;
                object3 = null;
                boolean bl5 = false;
                object = null;
                bl4 = false;
                bl3 = false;
                bl2 = false;
                string2 = null;
                charSequence = null;
                long l8 = 0L;
                object4 = v$a.b((v$a)object4, null, null, null, null, object2, null, false, false, l8, n9, null);
            }
            collection.add((String)object4);
        }
        object6 = new ArrayList();
        collection = collection.iterator();
        while ((n8 = (int)(collection.hasNext() ? 1 : 0)) != 0) {
            block13: {
                block12: {
                    object4 = object5 = collection.next();
                    object4 = (v$a)object5;
                    object3 = ((v$a)object4).e();
                    boolean bl6 = ((Enum)object3).ordinal();
                    object = AdTaskState.NORMAL;
                    boolean bl7 = ((Enum)object).ordinal();
                    bl4 = false;
                    bl3 = true;
                    if (bl6 > bl7) {
                        bl6 = bl3;
                    } else {
                        bl6 = false;
                        object3 = null;
                    }
                    object = o.a;
                    object2 = memberTaskAdView.getContext();
                    Intrinsics.g(object2, "getContext(...)");
                    string2 = ((v$a)object4).i();
                    bl7 = ((o)object).a((Context)object2, string2);
                    object2 = lg.a.a;
                    bl2 = ((v$a)object4).k();
                    charSequence = new StringBuilder();
                    charSequence.append("Regular ----> restoreItem: ");
                    charSequence.append(bl6);
                    charSequence.append(", isPullNewAd: ");
                    charSequence.append(bl2);
                    charSequence.append(", isAppInstalled: ");
                    charSequence.append(bl7);
                    charSequence = charSequence.toString();
                    int n9 = 4;
                    string2 = "StageTaskAd";
                    a$a.f((a$a)object2, string2, (String)charSequence, false, n9, null);
                    if (bl6) break block12;
                    bl = ((v$a)object4).k();
                    if (bl) {
                        if (!bl7) {
                            bl7 = bl3;
                        } else {
                            bl7 = false;
                            object = null;
                        }
                    }
                    if (!bl7) break block13;
                }
                bl4 = bl3;
            }
            if (!bl4) continue;
            object6.add(object5);
        }
        object6 = CollectionsKt.B0(u.a.d(), object6);
        collection = new Collection<String>();
        object5 = new ArrayList();
        object6 = object6.iterator();
        while (bl = object6.hasNext()) {
            object4 = object6.next();
            object3 = object4;
            object3 = ((v$a)object4).i();
            boolean bl8 = ((HashSet)collection).add(object3);
            if (!bl8) continue;
            ((ArrayList)object5).add(object4);
        }
        object6 = u.a;
        int n10 = MemberTaskAdHelper.r.a();
        collection = CollectionsKt.K0((Iterable)object5, n10);
        ((u)object6).s((List)collection);
        memberTaskAdView.u();
        return Unit.a;
    }

    private final void p() {
        MemberTaskAdHelper memberTaskAdHelper = this.a;
        if (memberTaskAdHelper != null) {
            h h9 = new h(this);
            memberTaskAdHelper.Z(h9);
        }
    }

    private static final Unit q(MemberTaskAdView memberTaskAdView, List list2) {
        boolean bl;
        int n8;
        String string2;
        Object object;
        Object object2;
        int n9;
        int n10;
        AdTaskState adTaskState;
        Object object3;
        Object object4;
        Object object5;
        Object object6 = list2;
        Intrinsics.h(list2, "newStageItems");
        object6 = list2;
        int n11 = CollectionsKt.v((Iterable)object6, 10);
        Collection<String> collection = new Collection<String>(n11);
        object6 = object6.iterator();
        while ((n11 = (int)(object6.hasNext() ? 1 : 0)) != 0) {
            object4 = object5 = object6.next();
            object5 = u.a;
            object4 = (v$c)object5;
            object3 = ((v$c)object4).i();
            adTaskState = ((u)object5).l((String)object3);
            if (adTaskState != null) {
                int n12 = 495;
                n10 = 0;
                object3 = null;
                n9 = 0;
                object2 = null;
                object = null;
                string2 = null;
                n8 = 0;
                long l8 = 0L;
                long l9 = 0L;
                object4 = v$c.b((v$c)object4, null, null, null, null, adTaskState, null, false, l8, l9, n12, null);
            }
            collection.add((String)object4);
        }
        object6 = new ArrayList();
        collection = collection.iterator();
        while ((n11 = (int)(collection.hasNext() ? 1 : 0)) != 0) {
            object4 = object5 = collection.next();
            object4 = (v$c)object5;
            object3 = ((v$c)object4).e();
            n10 = ((Enum)object3).ordinal();
            if (n10 > (n9 = ((Enum)(object2 = AdTaskState.NORMAL)).ordinal())) {
                n10 = 1;
            } else {
                n10 = 0;
                object3 = null;
            }
            object2 = o.a;
            object = memberTaskAdView.getContext();
            Intrinsics.g(object, "getContext(...)");
            object4 = ((v$c)object4).i();
            bl = ((o)object2).a((Context)object, (String)object4);
            object2 = lg.a.a;
            object = new StringBuilder();
            ((StringBuilder)object).append("Stage ----> restoreItem: ");
            ((StringBuilder)object).append(n10 != 0);
            ((StringBuilder)object).append(", isAppInstalled: ");
            ((StringBuilder)object).append(bl);
            string2 = ((StringBuilder)object).toString();
            n8 = 4;
            object = "StageTaskAd";
            adTaskState = null;
            a$a.f((a$a)object2, (String)object, string2, false, n8, null);
            if (!n10 && bl) continue;
            object6.add(object5);
        }
        object6 = CollectionsKt.B0(u.a.e(), object6);
        collection = new Collection<String>();
        object5 = new ArrayList();
        object6 = object6.iterator();
        while (bl = object6.hasNext()) {
            object4 = object6.next();
            object3 = object4;
            object3 = ((v$c)object4).i();
            n10 = ((HashSet)collection).add(object3) ? 1 : 0;
            if (!n10) continue;
            ((ArrayList)object5).add(object4);
        }
        object6 = u.a;
        int n13 = MemberTaskAdHelper.r.b();
        collection = CollectionsKt.K0((Iterable)object5, n13);
        ((u)object6).t((List)collection);
        memberTaskAdView.u();
        return Unit.a;
    }

    private final void r() {
        Object object = this.getContext();
        RecyclerView recyclerView = new RecyclerView((Context)object);
        int n8 = -1;
        object = new ConstraintLayout$b(n8, n8);
        this.addView((View)recyclerView, (ViewGroup.LayoutParams)object);
        Context context = this.getContext();
        object = new LinearLayoutManager(context);
        recyclerView.setLayoutManager((RecyclerView$m)object);
        object = new d$a(16, 0, 2, null);
        recyclerView.addItemDecoration((RecyclerView$l)object);
        this.c = recyclerView;
    }

    private final void s() {
        Object object = this.a;
        if (object != null) {
            int n8;
            int n9;
            Object object2;
            boolean bl;
            Object object3;
            Object object4;
            Object object5;
            Object object6;
            Collection collection;
            int n10 = ((BaseStageTaskAdHelper)object).v();
            int n11 = 0;
            int n12 = 1;
            if (n10 <= 0) {
                n10 = n12;
            } else {
                n10 = 0;
                collection = null;
            }
            int n13 = ((BaseStageTaskAdHelper)object).w();
            if (n13 <= 0) {
                n13 = n12;
            } else {
                n13 = 0;
                object6 = null;
            }
            int n14 = ((BaseStageTaskAdHelper)object).u();
            n14 = n14 <= 0 ? n12 : 0;
            int n15 = ((BaseStageTaskAdHelper)object).t();
            if (n15 <= 0) {
                n15 = n12;
            } else {
                n15 = 0;
                object = null;
            }
            if (n10 != 0) {
                object5 = u.a;
                object4 = ((u)object5).e();
                object3 = new ArrayList();
                object4 = object4.iterator();
                while (bl = object4.hasNext()) {
                    AdTaskState adTaskState;
                    int n16;
                    Object object7 = object2 = object4.next();
                    object7 = ((v$c)object2).e();
                    int n17 = ((Enum)object7).ordinal();
                    if (n17 < (n16 = (adTaskState = AdTaskState.CLAIMED_STAGE1).ordinal())) continue;
                    object3.add(object2);
                }
                ((u)object5).t((List)object3);
            }
            if (n13 != 0) {
                object6 = u.a;
                object5 = CollectionsKt.l();
                ((u)object6).t((List)object5);
            }
            object6 = ((Iterable)u.a.e()).iterator();
            while ((n9 = object6.hasNext()) != 0) {
                object5 = (v$c)object6.next();
                object4 = u.a;
                object3 = ((v$c)object5).i();
                if ((object4 = ((u)object4).l((String)object3)) == null || (object3 = ((v$c)object5).e()) == object4) continue;
                ((v$c)object5).m((AdTaskState)((Object)object4));
            }
            if (n14 != 0) {
                object6 = u.a;
                object5 = ((u)object6).d();
                object4 = new ArrayList();
                object5 = object5.iterator();
                while ((n8 = object5.hasNext()) != 0) {
                    object2 = object3 = object5.next();
                    object2 = (v$a)object3;
                    bl = ((v$a)object2).k();
                    if (bl) continue;
                    object4.add(object3);
                }
                ((u)object6).s((List)object4);
            }
            if (n15 != 0) {
                object6 = u.a;
                object5 = ((u)object6).d();
                object4 = new ArrayList();
                object5 = object5.iterator();
                while ((n8 = object5.hasNext()) != 0) {
                    object2 = object3 = object5.next();
                    object2 = (v$a)object3;
                    bl = ((v$a)object2).k();
                    if (!bl) continue;
                    object4.add(object3);
                }
                ((u)object6).s((List)object4);
            }
            object6 = ((Iterable)u.a.d()).iterator();
            while ((n9 = object6.hasNext()) != 0) {
                object5 = (v$a)object6.next();
                object4 = u.a;
                object3 = ((v$a)object5).i();
                if ((object4 = ((u)object4).l((String)object3)) == null || (object3 = ((v$a)object5).e()) == object4) continue;
                ((v$a)object5).m((AdTaskState)((Object)object4));
            }
            object6 = u.a;
            object5 = ((u)object6).e();
            n9 = object5.size();
            if (n9 < (n8 = ((MemberTaskAdHelper$a)(object4 = MemberTaskAdHelper.r)).b())) {
                n9 = n12;
            } else {
                n9 = 0;
                object5 = null;
            }
            object6 = ((u)object6).d();
            n13 = object6.size();
            int n18 = ((MemberTaskAdHelper$a)object4).a();
            if (n13 < n18) {
                n11 = n12;
            }
            if (n10 == 0 && n9 != 0) {
                this.p();
            }
            if ((n14 == 0 || n15 == 0) && n11 != 0) {
                this.n();
            }
            if ((object = this.b) != null) {
                collection = this.getFullList();
                ((BaseQuickAdapter)object).n1(collection);
            }
        }
    }

    private static final Unit t(MemberTaskAdView memberTaskAdView) {
        memberTaskAdView.s();
        BiddingVideoManager$Companion.b(BiddingVideoManager.w, "MemberTaskRewardedScene", null, 2, null);
        return Unit.a;
    }

    private final void u() {
        d d9 = this.b;
        if (d9 != null) {
            Collection collection = this.getFullList();
            d9.n1(collection);
        }
    }

    private final void v(v$a object, int n8) {
        Object object2;
        Object object3 = ((v$a)object).e();
        if (object3 == (object2 = AdTaskState.NORMAL) || (object3 = ((v$a)object).e()) == (object2 = AdTaskState.DOWNLOADING)) {
            object3 = AdTaskState.INSTALLED;
            ((v$a)object).m((AdTaskState)((Object)object3));
            object3 = u.a;
            object2 = ((v$a)object).i();
            object = ((v$a)object).e();
            ((u)object3).v((String)object2, (AdTaskState)((Object)object));
            a$a a$a = lg.a.a;
            object = new StringBuilder();
            ((StringBuilder)object).append("MemberTaskAdView --> update regular index:");
            ((StringBuilder)object).append(n8);
            object3 = " installed";
            ((StringBuilder)object).append((String)object3);
            String string2 = ((StringBuilder)object).toString();
            int n9 = 4;
            String string3 = "StageTaskAd";
            a$a.f(a$a, string3, string2, false, n9, null);
            object = this.b;
            if (object != null) {
                ((RecyclerView$Adapter)object).notifyItemChanged(n8);
            }
        }
    }

    private final void w(v$c object, int n8) {
        Object object2;
        Object object3 = ((v$c)object).e();
        if (object3 == (object2 = AdTaskState.NORMAL) || (object3 = ((v$c)object).e()) == (object2 = AdTaskState.DOWNLOADING)) {
            object3 = AdTaskState.INSTALLED;
            ((v$c)object).m((AdTaskState)((Object)object3));
            object3 = u.a;
            object2 = ((v$c)object).i();
            object = ((v$c)object).e();
            ((u)object3).v((String)object2, (AdTaskState)((Object)object));
            a$a a$a = lg.a.a;
            object = new StringBuilder();
            ((StringBuilder)object).append("MemberTaskAdView --> update stage index:");
            ((StringBuilder)object).append(n8);
            object3 = " installed";
            ((StringBuilder)object).append((String)object3);
            String string2 = ((StringBuilder)object).toString();
            int n9 = 4;
            String string3 = "StageTaskAd";
            a$a.f(a$a, string3, string2, false, n9, null);
            object = this.b;
            if (object != null) {
                ((RecyclerView$Adapter)object).notifyItemChanged(n8);
            }
        }
    }

    public final void destroy() {
        v v8;
        boolean bl;
        Object object = ((Iterable)u.a.e()).iterator();
        while (bl = object.hasNext()) {
            v8 = (v$c)object.next();
            ((v$c)v8).n(false);
            ((v$c)v8).p(null);
            ((v$c)v8).l(null);
            ((v$c)v8).r(null);
        }
        object = ((Iterable)u.a.d()).iterator();
        while (bl = object.hasNext()) {
            v8 = (v$a)object.next();
            ((v$a)v8).n(false);
            ((v$a)v8).p(null);
            ((v$a)v8).l(null);
            ((v$a)v8).q(null);
        }
        object = this.a;
        if (object != null) {
            ((MemberTaskAdHelper)object).d();
        }
        this.a = null;
    }

    public final void onPackageInstall(String string2) {
        Intrinsics.h(string2, "packageName");
        this.m(string2);
    }

    public final void onPause() {
        MemberTaskAdHelper memberTaskAdHelper = this.a;
        if (memberTaskAdHelper != null) {
            memberTaskAdHelper.o();
        }
    }

    public final void onResume() {
        MemberTaskAdHelper memberTaskAdHelper = this.a;
        if (memberTaskAdHelper != null) {
            memberTaskAdHelper.p();
        }
        this.k();
        this.l();
    }

    public final void setClaimListener(BaseStageTaskAdHelper$a baseStageTaskAdHelper$a) {
        MemberTaskAdHelper memberTaskAdHelper = this.a;
        if (memberTaskAdHelper != null) {
            memberTaskAdHelper.x(baseStageTaskAdHelper$a);
        }
    }

    public final void setCtxConfig(a object) {
        Intrinsics.h(object, "config");
        Context context = this.getContext();
        String string2 = "getContext(...)";
        Intrinsics.g(context, string2);
        object = ((a)object).b();
        Object object2 = new MemberTaskAdHelper(context, (n0)object);
        this.a = object2;
        object2 = this.a;
        this.b = object = new d((MemberTaskAdHelper)object2);
        object2 = this.c;
        if (object2 != null) {
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
        if ((object = this.a) != null) {
            object2 = new g(this);
            ((BaseStageTaskAdHelper)object).f((Function0)object2);
        }
    }
}

