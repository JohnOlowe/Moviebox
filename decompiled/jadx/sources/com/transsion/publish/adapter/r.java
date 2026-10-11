package com.transsion.publish.adapter;

import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import bg.c;
import com.blankj.utilcode.util.a0;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$layout;
import com.transsion.publish.api.AudioEntity;
import com.transsion.publish.api.GroupBean;
import com.transsion.publish.api.LinkEntity;
import com.transsion.publish.ui.SelectLocationActivity;
import com.transsion.room.api.bean.LocationPlace;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import ej.f;
import in.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jn.e;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import mp.d;
import org.mvel2.ast.ASTNode;
import yj.b;

/* compiled from: source */
public final class r extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    private List f59312a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private d f59313b;

    private final void C(RecyclerView.b0 b0Var, int i11, a aVar) {
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.f(b0Var, "null cannot be cast to non-null type com.transsion.publish.adapter.SelectLinksHolder");
        y yVar = (y) b0Var;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Intrinsics.f(aVar, "null cannot be cast to non-null type com.transsion.publish.api.LinkEntity");
        T t11 = (LinkEntity) aVar;
        objectRef.element = t11;
        String url = t11.getUrl();
        String str5 = null;
        if (url != null) {
            str = StringsKt.S(url, "https://www.", "", false, 4, (Object) null);
        } else {
            str = null;
        }
        if (str != null) {
            str2 = StringsKt.S(str, "http://www.", "", false, 4, (Object) null);
        } else {
            str2 = null;
        }
        if (str2 != null) {
            str3 = StringsKt.S(str2, "www.", "", false, 4, (Object) null);
        } else {
            str3 = null;
        }
        if (str3 != null) {
            str4 = StringsKt.S(str3, "https://", "", false, 4, (Object) null);
        } else {
            str4 = null;
        }
        if (str4 != null) {
            str5 = StringsKt.S(str4, "http://", "", false, 4, (Object) null);
        }
        yVar.g().setText(str5);
        yVar.f().setOnClickListener(new n(this, objectRef));
    }

    /* access modifiers changed from: private */
    public static final void D(r rVar, Ref.ObjectRef objectRef, View view) {
        rVar.f59312a.remove(objectRef.element);
        rVar.notifyDataSetChanged();
        Collection collection = rVar.f59312a;
        if (collection == null || collection.isEmpty()) {
            fp.a aVar = new fp.a();
            aVar.o(4);
            aVar.n(2);
            String name = fp.a.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar, 0);
        }
    }

    private final void E(RecyclerView.b0 b0Var, int i11, a aVar) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Intrinsics.f(b0Var, "null cannot be cast to non-null type com.transsion.publish.adapter.SelectLocationHolder");
        objectRef.element = (z) b0Var;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Intrinsics.f(aVar, "null cannot be cast to non-null type com.transsion.room.api.bean.LocationPlace");
        objectRef2.element = (LocationPlace) aVar;
        TextView g11 = ((z) objectRef.element).g();
        String name = ((LocationPlace) objectRef2.element).getName();
        String distance = ((LocationPlace) objectRef2.element).getDistance();
        g11.setText(name + " " + distance);
        ((z) objectRef.element).itemView.setOnClickListener(new o(this, objectRef));
        ((z) objectRef.element).f().setOnClickListener(new p(objectRef2));
    }

    /* access modifiers changed from: private */
    public static final void F(r rVar, Ref.ObjectRef objectRef, View view) {
        Context context = ((z) objectRef.element).itemView.getContext();
        Intrinsics.g(context, "getContext(...)");
        rVar.L(context);
    }

    /* access modifiers changed from: private */
    public static final void G(Ref.ObjectRef objectRef, View view) {
        fp.a aVar = new fp.a();
        aVar.o(8);
        aVar.n(2);
        aVar.q((LocationPlace) objectRef.element);
        String name = fp.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar, 0);
    }

    private final void K(Context context) {
        Navigator.x(TheRouter.c("/room/list").z("is_select_room", true).F("index", 1), context, (c) null, 2, (Object) null);
    }

    private final void L(Context context) {
        if (ye.c.f50041a.f(context, "android.permission.ACCESS_FINE_LOCATION")) {
            Intent intent = new Intent(context, SelectLocationActivity.class);
            intent.setFlags(ASTNode.DEOP);
            context.startActivity(intent);
        }
    }

    private final void M(Context context) {
        b bVar = (b) yj.a.f64358a.a(b.class);
        if (bVar != null) {
            bVar.e(context);
        }
    }

    private final void N(RecyclerView.b0 b0Var, int i11, a aVar) {
        String str;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Intrinsics.f(b0Var, "null cannot be cast to non-null type com.transsion.publish.adapter.SelectWorkHolder");
        objectRef.element = (n0) b0Var;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Intrinsics.f(aVar, "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.Subject");
        T t11 = (Subject) aVar;
        objectRef2.element = t11;
        ShapeableImageView f11 = ((n0) objectRef.element).f();
        int a11 = a0.a(42.0f);
        f.a aVar2 = f.f61182a;
        Context context = f11.getContext();
        Intrinsics.g(context, "getContext(...)");
        f.b m11 = aVar2.m(context);
        Cover cover = t11.getCover();
        if (cover == null || (str = cover.getUrl()) == null) {
            str = "";
        }
        m11.g(str).i(R$mipmap.home_ic_default_res).m(a11).c(a11).d(f11);
        ((n0) objectRef.element).i().setText(t11.getTitle());
        try {
            Result.Companion companion = Result.Companion;
            AppCompatTextView h11 = ((n0) objectRef.element).h();
            e eVar = e.f62268a;
            CharSequence e11 = eVar.e(t11);
            if (e11.length() == 0) {
                e11 = eVar.g(Integer.valueOf(t11.getType()));
            }
            h11.setText(e11);
            h11.setCompoundDrawablesWithIntrinsicBounds(g.a(t11.getSubjectType()), 0, 0, 0);
            Result.m1constructorimpl(h11);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (!((Subject) objectRef2.element).getCorrelation()) {
            ((n0) objectRef.element).g().setVisibility(0);
            ((n0) objectRef.element).g().setOnClickListener(new j(this, objectRef2));
        } else {
            ((n0) objectRef.element).g().setVisibility(4);
        }
        ((n0) objectRef.element).itemView.setOnClickListener(new k(this, objectRef));
    }

    /* access modifiers changed from: private */
    public static final void O(r rVar, Ref.ObjectRef objectRef, View view) {
        rVar.f59312a.remove(objectRef.element);
        rVar.notifyDataSetChanged();
        if (rVar.f59312a.isEmpty()) {
            fp.a aVar = new fp.a();
            aVar.o(3);
            aVar.n(2);
            String name = fp.a.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar, 0);
        }
    }

    /* access modifiers changed from: private */
    public static final void P(r rVar, Ref.ObjectRef objectRef, View view) {
        Context context = ((n0) objectRef.element).itemView.getContext();
        Intrinsics.g(context, "getContext(...)");
        rVar.M(context);
    }

    private final void q(RecyclerView.b0 b0Var, int i11, a aVar) {
        String str;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Intrinsics.f(b0Var, "null cannot be cast to non-null type com.transsion.publish.adapter.SelectAudioHolder");
        objectRef.element = (b) b0Var;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Intrinsics.f(aVar, "null cannot be cast to non-null type com.transsion.publish.api.AudioEntity");
        objectRef2.element = (AudioEntity) aVar;
        ((b) objectRef.element).i().setText(((AudioEntity) objectRef2.element).getImageTitle());
        TextView h11 = ((b) objectRef.element).h();
        Long duration = ((AudioEntity) objectRef2.element).getDuration();
        if (duration != null) {
            str = TimeUtilKt.o(duration.longValue() / ((long) 1000));
        } else {
            str = null;
        }
        h11.setText(str);
        d dVar = this.f59313b;
        if (dVar == null || !dVar.b()) {
            ((b) objectRef.element).f().setImageResource(R$drawable.ic_audio_play);
        } else {
            ((b) objectRef.element).f().setImageResource(R$drawable.ic_audio_pause);
        }
        ((b) objectRef.element).itemView.setOnClickListener(new h(this, objectRef, objectRef2));
        ((b) objectRef.element).g().setOnClickListener(new i(objectRef2));
    }

    /* access modifiers changed from: private */
    public static final void r(r rVar, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, View view) {
        d dVar;
        try {
            if (rVar.f59313b == null) {
                rVar.f59313b = new d();
            }
            d dVar2 = rVar.f59313b;
            if (dVar2 == null || !dVar2.b()) {
                ((b) objectRef.element).f().setImageResource(R$drawable.ic_audio_play);
                String localPath = ((AudioEntity) objectRef2.element).getLocalPath();
                if (!(localPath == null || (dVar = rVar.f59313b) == null)) {
                    Context context = ((b) objectRef.element).itemView.getContext();
                    Intrinsics.g(context, "getContext(...)");
                    dVar.d(context, localPath, false, new q(objectRef));
                }
                ((b) objectRef.element).f().setImageResource(R$drawable.ic_audio_pause);
                return;
            }
            ((b) objectRef.element).f().setImageResource(R$drawable.ic_audio_pause);
            d dVar3 = rVar.f59313b;
            if (dVar3 != null) {
                dVar3.c();
            }
        } catch (Exception unused) {
        }
    }

    /* access modifiers changed from: private */
    public static final void s(Ref.ObjectRef objectRef, MediaPlayer mediaPlayer) {
        ((b) objectRef.element).f().setImageResource(R$drawable.ic_audio_play);
    }

    /* access modifiers changed from: private */
    public static final void t(Ref.ObjectRef objectRef, View view) {
        fp.a aVar = new fp.a();
        aVar.o(2);
        aVar.n(2);
        aVar.k((AudioEntity) objectRef.element);
        String name = fp.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar, 0);
    }

    private final void x(RecyclerView.b0 b0Var, int i11, a aVar) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Intrinsics.f(b0Var, "null cannot be cast to non-null type com.transsion.publish.adapter.SelectGroupHolder");
        objectRef.element = (w) b0Var;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Intrinsics.f(aVar, "null cannot be cast to non-null type com.transsion.publish.api.GroupBean");
        objectRef2.element = (GroupBean) aVar;
        ((w) objectRef.element).g().setText(((GroupBean) objectRef2.element).getName());
        ((w) objectRef.element).itemView.setOnClickListener(new l(this, objectRef));
        ((w) objectRef.element).f().setOnClickListener(new m(objectRef2));
    }

    /* access modifiers changed from: private */
    public static final void y(r rVar, Ref.ObjectRef objectRef, View view) {
        Context context = ((w) objectRef.element).itemView.getContext();
        Intrinsics.g(context, "getContext(...)");
        rVar.K(context);
    }

    /* access modifiers changed from: private */
    public static final void z(Ref.ObjectRef objectRef, View view) {
        fp.a aVar = new fp.a();
        aVar.o(6);
        aVar.n(2);
        aVar.m((GroupBean) objectRef.element);
        String name = fp.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar, 0);
    }

    public final boolean A() {
        Collection collection = this.f59312a;
        if (collection == null || collection.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean B() {
        Collection collection = this.f59312a;
        if (collection == null || collection.isEmpty()) {
            return false;
        }
        List list = this.f59312a;
        if (list != null && list.size() == 1 && ((a) this.f59312a.get(0)).getType() != 3) {
            return true;
        }
        if (this.f59312a.size() == 1 && ((a) this.f59312a.get(0)).getType() == 3) {
            return true;
        }
        return false;
    }

    public final void H() {
        for (a type : this.f59312a) {
            if (type.getType() == 2) {
                d dVar = this.f59313b;
                if (dVar != null) {
                    dVar.c();
                }
                notifyDataSetChanged();
            }
        }
    }

    public final void I(a aVar) {
        Intrinsics.h(aVar, "entity");
        this.f59312a.remove(aVar);
        notifyDataSetChanged();
    }

    public final void J(a aVar) {
        int i11;
        if (aVar != null) {
            int type = aVar.getType();
            int i12 = 0;
            if (type == 2) {
                i11 = -1;
                for (Object next : this.f59312a) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        CollectionsKt.u();
                    }
                    if (((a) next) instanceof AudioEntity) {
                        i11 = i12;
                    }
                    i12 = i13;
                }
                d dVar = this.f59313b;
                if (dVar != null) {
                    dVar.f();
                }
                this.f59313b = null;
            } else if (type == 3) {
                i11 = -1;
                for (Object next2 : this.f59312a) {
                    int i14 = i12 + 1;
                    if (i12 < 0) {
                        CollectionsKt.u();
                    }
                    if (((a) next2) instanceof Subject) {
                        i11 = i12;
                    }
                    i12 = i14;
                }
            } else if (type == 4) {
                i11 = -1;
                for (Object next3 : this.f59312a) {
                    int i15 = i12 + 1;
                    if (i12 < 0) {
                        CollectionsKt.u();
                    }
                    if (((a) next3) instanceof LinkEntity) {
                        i11 = i12;
                    }
                    i12 = i15;
                }
            } else if (type == 6) {
                i11 = -1;
                for (Object next4 : this.f59312a) {
                    int i16 = i12 + 1;
                    if (i12 < 0) {
                        CollectionsKt.u();
                    }
                    if (((a) next4) instanceof GroupBean) {
                        i11 = i12;
                    }
                    i12 = i16;
                }
            } else if (type != 8) {
                i11 = -1;
            } else {
                i11 = -1;
                for (Object next5 : this.f59312a) {
                    int i17 = i12 + 1;
                    if (i12 < 0) {
                        CollectionsKt.u();
                    }
                    if (((a) next5) instanceof LocationPlace) {
                        i11 = i12;
                    }
                    i12 = i17;
                }
            }
            if (i11 != -1) {
                this.f59312a.set(i11, aVar);
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.f59312a);
                setData(arrayList);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(aVar);
            addData(arrayList2);
        }
    }

    public final void addData(List list) {
        Intrinsics.h(list, "data");
        int size = this.f59312a.size();
        this.f59312a.addAll(list);
        notifyItemRangeInserted(size, list.size());
    }

    public int getItemCount() {
        return this.f59312a.size();
    }

    public int getItemViewType(int i11) {
        int type = ((a) this.f59312a.get(i11)).getType();
        int i12 = 2;
        if (type != 2) {
            i12 = 3;
            if (type != 3) {
                i12 = 4;
                if (type != 4) {
                    i12 = 6;
                    if (type != 6) {
                        i12 = 8;
                        if (type != 8) {
                            return 0;
                        }
                    }
                }
            }
        }
        return i12;
    }

    public void onBindViewHolder(RecyclerView.b0 b0Var, int i11) {
        Intrinsics.h(b0Var, "holder");
        a aVar = (a) this.f59312a.get(i11);
        int type = aVar.getType();
        if (type == 2) {
            q(b0Var, i11, aVar);
        } else if (type == 3) {
            N(b0Var, i11, aVar);
        } else if (type == 4) {
            C(b0Var, i11, aVar);
        } else if (type == 6) {
            x(b0Var, i11, aVar);
        } else if (type == 8) {
            E(b0Var, i11, aVar);
        }
    }

    public RecyclerView.b0 onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        if (i11 == 2) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_publish_music, viewGroup, false);
            Intrinsics.e(inflate);
            return new b(inflate);
        } else if (i11 == 3) {
            View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_publish_work, viewGroup, false);
            Intrinsics.e(inflate2);
            return new n0(inflate2);
        } else if (i11 == 4) {
            View inflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_publish_link, viewGroup, false);
            Intrinsics.e(inflate3);
            return new y(inflate3);
        } else if (i11 == 6) {
            View inflate4 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_publish_group, viewGroup, false);
            Intrinsics.e(inflate4);
            return new w(inflate4);
        } else if (i11 != 8) {
            return new c((View) null);
        } else {
            View inflate5 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_publish_location, viewGroup, false);
            Intrinsics.e(inflate5);
            return new z(inflate5);
        }
    }

    public final void setData(List list) {
        Intrinsics.h(list, "data");
        this.f59312a.clear();
        this.f59312a.addAll(list);
        notifyDataSetChanged();
    }

    public final void u() {
        d dVar = this.f59313b;
        if (dVar != null) {
            dVar.f();
        }
    }

    public final List v() {
        return this.f59312a;
    }

    public final String w() {
        String str = "";
        for (a aVar : this.f59312a) {
            if (aVar.getType() == 3) {
                Intrinsics.f(aVar, "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.Subject");
                str = String.valueOf(((Subject) aVar).getSubjectId());
            }
        }
        return str;
    }
}
