/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.a0;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$layout;
import com.transsion.publish.adapter.b;
import com.transsion.publish.adapter.c;
import com.transsion.publish.adapter.h;
import com.transsion.publish.adapter.i;
import com.transsion.publish.adapter.j;
import com.transsion.publish.adapter.k;
import com.transsion.publish.adapter.l;
import com.transsion.publish.adapter.m;
import com.transsion.publish.adapter.n;
import com.transsion.publish.adapter.n0;
import com.transsion.publish.adapter.o;
import com.transsion.publish.adapter.p;
import com.transsion.publish.adapter.q;
import com.transsion.publish.adapter.w;
import com.transsion.publish.adapter.y;
import com.transsion.publish.adapter.z;
import com.transsion.publish.api.AudioEntity;
import com.transsion.publish.api.GroupBean;
import com.transsion.publish.api.LinkEntity;
import com.transsion.publish.ui.SelectLocationActivity;
import com.transsion.room.api.bean.LocationPlace;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import ej.f;
import ej.f$a;
import ej.f$b;
import in.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jn.e;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import mp.d;
import yj.a$a;

public final class r
extends RecyclerView$Adapter {
    private List a;
    private d b;

    public r() {
        ArrayList arrayList;
        this.a = arrayList = new ArrayList();
    }

    private final void C(RecyclerView$b0 object, int n8, a object2) {
        String string2;
        String string3;
        String string4;
        int n9;
        int n10;
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.publish.adapter.SelectLinksHolder");
        object = (y)object;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Intrinsics.f(object2, "null cannot be cast to non-null type com.transsion.publish.api.LinkEntity");
        ref$ObjectRef.element = object2 = (LinkEntity)object2;
        String string5 = ((LinkEntity)object2).getUrl();
        object2 = null;
        if (string5 != null) {
            n10 = 4;
            n9 = 0;
            string4 = "";
            string3 = null;
            string2 = string5 = StringsKt.S(string5, "https://www.", string4, false, n10, null);
        } else {
            string2 = null;
        }
        if (string2 != null) {
            n9 = 4;
            string4 = "http://www.";
            string3 = "";
            n10 = 0;
            string2 = string5 = StringsKt.S(string2, string4, string3, false, n9, null);
        } else {
            string2 = null;
        }
        if (string2 != null) {
            n9 = 4;
            string4 = "www.";
            string3 = "";
            n10 = 0;
            string2 = string5 = StringsKt.S(string2, string4, string3, false, n9, null);
        } else {
            string2 = null;
        }
        if (string2 != null) {
            n9 = 4;
            string4 = "https://";
            string3 = "";
            n10 = 0;
            string2 = string5 = StringsKt.S(string2, string4, string3, false, n9, null);
        } else {
            string2 = null;
        }
        if (string2 != null) {
            n9 = 4;
            string4 = "http://";
            string3 = "";
            n10 = 0;
            object2 = StringsKt.S(string2, string4, string3, false, n9, null);
        }
        ((y)object).g().setText((CharSequence)object2);
        object = ((y)object).f();
        object2 = new n(this, ref$ObjectRef);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    private static final void D(r object, Ref$ObjectRef object2, View object3) {
        boolean bl;
        object3 = ((r)object).a;
        object2 = ((Ref$ObjectRef)object2).element;
        object3.remove(object2);
        ((RecyclerView$Adapter)object).notifyDataSetChanged();
        object = ((r)object).a;
        if (object == null || (bl = object.isEmpty())) {
            object = new fp.a();
            object2 = 4;
            ((fp.a)object).o((Integer)object2);
            int n8 = 2;
            object2 = n8;
            ((fp.a)object).n((Integer)object2);
            object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            object3 = fp.a.class.getName();
            String string2 = "getName(...)";
            Intrinsics.g(object3, string2);
            long l8 = 0L;
            ((FlowEventBus)object2).postEvent((String)object3, object, l8);
        }
    }

    private final void E(RecyclerView$b0 object, int n8, a object2) {
        Object object3 = new Ref$ObjectRef();
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.publish.adapter.SelectLocationHolder");
        ((Ref$ObjectRef)object3).element = object = (z)object;
        object = new Ref$ObjectRef();
        Intrinsics.f(object2, "null cannot be cast to non-null type com.transsion.room.api.bean.LocationPlace");
        ((Ref$ObjectRef)object).element = object2 = (LocationPlace)object2;
        object2 = ((z)((Ref$ObjectRef)object3).element).g();
        Object object4 = ((LocationPlace)((Ref$ObjectRef)object).element).getName();
        String string2 = ((LocationPlace)((Ref$ObjectRef)object).element).getDistance();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object4);
        stringBuilder.append(" ");
        stringBuilder.append(string2);
        object4 = stringBuilder.toString();
        ((TextView)object2).setText((CharSequence)object4);
        object2 = ((z)((Ref$ObjectRef)object3).element).itemView;
        object4 = new o(this, (Ref$ObjectRef)object3);
        ((View)object2).setOnClickListener((View.OnClickListener)object4);
        object3 = ((z)((Ref$ObjectRef)object3).element).f();
        object2 = new p((Ref$ObjectRef)object);
        ((View)object3).setOnClickListener((View.OnClickListener)object2);
    }

    private static final void F(r r8, Ref$ObjectRef object, View view) {
        object = ((z)((Ref$ObjectRef)object).element).itemView.getContext();
        Intrinsics.g(object, "getContext(...)");
        r8.L((Context)object);
    }

    private static final void G(Ref$ObjectRef object, View object2) {
        object2 = new fp.a();
        Object object3 = 8;
        ((fp.a)object2).o((Integer)object3);
        object3 = 2;
        ((fp.a)object2).n((Integer)object3);
        object = (LocationPlace)((Ref$ObjectRef)object).element;
        ((fp.a)object2).q((LocationPlace)object);
        object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object3 = fp.a.class.getName();
        Intrinsics.g(object3, "getName(...)");
        ((FlowEventBus)object).postEvent((String)object3, object2, 0L);
    }

    private final void K(Context context) {
        Navigator navigator = TheRouter.c("/room/list");
        int n8 = 1;
        Navigator.x(navigator.z("is_select_room", n8 != 0).F("index", n8), context, null, 2, null);
    }

    private final void L(Context context) {
        Object object = ye.c.a;
        Object object2 = "android.permission.ACCESS_FINE_LOCATION";
        boolean bl = ((ye.c)object).f(context, (String)object2);
        if (bl) {
            object2 = SelectLocationActivity.class;
            object = new Intent(context, (Class<?>)object2);
            int n8 = 0x10000000;
            ((Intent)object).setFlags(n8);
            context.startActivity((Intent)object);
        }
    }

    private final void M(Context context) {
        Object object = yj.a.a;
        Class<yj.b> clazz = yj.b.class;
        if ((object = (yj.b)((a$a)object).a(clazz)) != null) {
            object.e(context);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void N(RecyclerView$b0 object, int n8, a object2) {
        int n9;
        Object object3;
        Ref$ObjectRef ref$ObjectRef;
        block7: {
            Throwable throwable2;
            Object object4;
            block6: {
                Object object5;
                block5: {
                    ref$ObjectRef = new Ref$ObjectRef();
                    Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.publish.adapter.SelectWorkHolder");
                    ref$ObjectRef.element = object = (n0)object;
                    object = new Ref$ObjectRef();
                    Intrinsics.f(object2, "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.Subject");
                    ((Ref$ObjectRef)object).element = object2 = (Subject)object2;
                    object3 = ((n0)ref$ObjectRef.element).f();
                    float f9 = 42.0f;
                    int n10 = a0.a(f9);
                    Object object6 = f.a;
                    object5 = ((View)object3).getContext();
                    String string2 = "getContext(...)";
                    Intrinsics.g(object5, string2);
                    object6 = ((f$a)object6).m((Context)object5);
                    object5 = ((Subject)object2).getCover();
                    if (object5 == null || (object5 = ((Cover)object5).getUrl()) == null) {
                        object5 = "";
                    }
                    object6 = ((f$b)object6).g((String)object5);
                    int n11 = R$mipmap.home_ic_default_res;
                    object6 = ((f$b)object6).i(n11).m(n10);
                    ((f$b)object6).c(n10).d((ImageView)object3);
                    object3 = ((n0)ref$ObjectRef.element).i();
                    object4 = ((Subject)object2).getTitle();
                    ((TextView)object3).setText((CharSequence)object4);
                    object3 = null;
                    try {
                        object4 = Result.Companion;
                        object4 = ref$ObjectRef.element;
                        object4 = (n0)object4;
                        object4 = ((n0)object4).h();
                        object6 = e.a;
                        object5 = ((e)object6).e((Subject)object2);
                        int n12 = object5.length();
                        if (n12 != 0) break block5;
                        n11 = ((a)object2).getType();
                        object5 = n11;
                        object5 = ((e)object6).g((Integer)object5);
                    }
                    catch (Throwable throwable2) {
                        break block6;
                    }
                }
                ((TextView)object4).setText((CharSequence)object5);
                object2 = ((Subject)object2).getSubjectType();
                n9 = g.a((Integer)object2);
                ((AppCompatTextView)object4).setCompoundDrawablesWithIntrinsicBounds(n9, 0, 0, 0);
                Result.constructor-impl(object4);
                break block7;
            }
            object4 = Result.Companion;
            object2 = ResultKt.a(throwable2);
            Result.constructor-impl(object2);
        }
        object2 = (Subject)((Ref$ObjectRef)object).element;
        n9 = ((Subject)object2).getCorrelation();
        if (n9 == 0) {
            ((View)((n0)ref$ObjectRef.element).g()).setVisibility(0);
            object2 = ((n0)ref$ObjectRef.element).g();
            object3 = new j(this, (Ref$ObjectRef)object);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
        } else {
            object = ((n0)ref$ObjectRef.element).g();
            n9 = 4;
            ((View)object).setVisibility(n9);
        }
        object = ((n0)ref$ObjectRef.element).itemView;
        object2 = new k(this, ref$ObjectRef);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    private static final void O(r object, Ref$ObjectRef object2, View object3) {
        object3 = ((r)object).a;
        object2 = ((Ref$ObjectRef)object2).element;
        object3.remove(object2);
        ((RecyclerView$Adapter)object).notifyDataSetChanged();
        object = ((r)object).a;
        boolean bl = object.isEmpty();
        if (bl) {
            object = new fp.a();
            object2 = 3;
            ((fp.a)object).o((Integer)object2);
            int n8 = 2;
            object2 = n8;
            ((fp.a)object).n((Integer)object2);
            object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            object3 = fp.a.class.getName();
            String string2 = "getName(...)";
            Intrinsics.g(object3, string2);
            long l8 = 0L;
            ((FlowEventBus)object2).postEvent((String)object3, object, l8);
        }
    }

    private static final void P(r r8, Ref$ObjectRef object, View view) {
        object = ((n0)((Ref$ObjectRef)object).element).itemView.getContext();
        Intrinsics.g(object, "getContext(...)");
        r8.M((Context)object);
    }

    public static /* synthetic */ void g(Ref$ObjectRef ref$ObjectRef, View view) {
        r.G(ref$ObjectRef, view);
    }

    public static /* synthetic */ void h(r r8, Ref$ObjectRef ref$ObjectRef, View view) {
        r.P(r8, ref$ObjectRef, view);
    }

    public static /* synthetic */ void i(r r8, Ref$ObjectRef ref$ObjectRef, View view) {
        r.O(r8, ref$ObjectRef, view);
    }

    public static /* synthetic */ void j(r r8, Ref$ObjectRef ref$ObjectRef, View view) {
        r.F(r8, ref$ObjectRef, view);
    }

    public static /* synthetic */ void k(r r8, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, View view) {
        r.r(r8, ref$ObjectRef, ref$ObjectRef2, view);
    }

    public static /* synthetic */ void l(r r8, Ref$ObjectRef ref$ObjectRef, View view) {
        r.y(r8, ref$ObjectRef, view);
    }

    public static /* synthetic */ void m(r r8, Ref$ObjectRef ref$ObjectRef, View view) {
        r.D(r8, ref$ObjectRef, view);
    }

    public static /* synthetic */ void n(Ref$ObjectRef ref$ObjectRef, View view) {
        r.z(ref$ObjectRef, view);
    }

    public static /* synthetic */ void o(Ref$ObjectRef ref$ObjectRef, View view) {
        r.t(ref$ObjectRef, view);
    }

    public static /* synthetic */ void p(Ref$ObjectRef ref$ObjectRef, MediaPlayer mediaPlayer) {
        r.s(ref$ObjectRef, mediaPlayer);
    }

    private final void q(RecyclerView$b0 object, int n8, a object2) {
        int n9;
        int n10;
        Object object3 = new Ref$ObjectRef();
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.publish.adapter.SelectAudioHolder");
        ((Ref$ObjectRef)object3).element = object = (b)object;
        object = new Ref$ObjectRef();
        Intrinsics.f(object2, "null cannot be cast to non-null type com.transsion.publish.api.AudioEntity");
        ((Ref$ObjectRef)object).element = object2 = (AudioEntity)object2;
        object2 = ((b)((Ref$ObjectRef)object3).element).i();
        Object object4 = ((AudioEntity)((Ref$ObjectRef)object).element).getImageTitle();
        ((TextView)object2).setText((CharSequence)object4);
        object2 = ((b)((Ref$ObjectRef)object3).element).h();
        object4 = ((AudioEntity)((Ref$ObjectRef)object).element).getDuration();
        if (object4 != null) {
            long l8 = (Long)object4;
            int n11 = 1000;
            long l9 = n11;
            object4 = TimeUtilKt.o(l8 /= l9);
        } else {
            n10 = 0;
            object4 = null;
        }
        ((TextView)object2).setText((CharSequence)object4);
        object2 = this.b;
        if (object2 != null && (n9 = ((d)object2).b()) == (n10 = 1)) {
            object2 = ((b)((Ref$ObjectRef)object3).element).f();
            n10 = R$drawable.ic_audio_pause;
            ((ImageView)object2).setImageResource(n10);
        } else {
            object2 = ((b)((Ref$ObjectRef)object3).element).f();
            n10 = R$drawable.ic_audio_play;
            ((ImageView)object2).setImageResource(n10);
        }
        object2 = ((b)((Ref$ObjectRef)object3).element).itemView;
        object4 = new h(this, (Ref$ObjectRef)object3, (Ref$ObjectRef)object);
        ((View)object2).setOnClickListener((View.OnClickListener)object4);
        object3 = ((b)((Ref$ObjectRef)object3).element).g();
        object2 = new i((Ref$ObjectRef)object);
        ((View)object3).setOnClickListener((View.OnClickListener)object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void r(r object, Ref$ObjectRef object2, Ref$ObjectRef object3, View object4) {
        try {
            int n8;
            int n9;
            object4 = ((r)object).b;
            if (object4 == null) {
                ((r)object).b = object4 = new d();
            }
            if ((object4 = ((r)object).b) != null && (n9 = ((d)object4).b()) == (n8 = 1)) {
                object2 = ((Ref$ObjectRef)object2).element;
                object2 = (b)object2;
                object2 = ((b)object2).f();
                int n10 = R$drawable.ic_audio_pause;
                ((ImageView)object2).setImageResource(n10);
                object = ((r)object).b;
                if (object == null) return;
                ((d)object).c();
                return;
            }
            object4 = ((Ref$ObjectRef)object2).element;
            object4 = (b)object4;
            object4 = ((b)object4).f();
            n8 = R$drawable.ic_audio_play;
            ((ImageView)object4).setImageResource(n8);
            object3 = ((Ref$ObjectRef)object3).element;
            object3 = (AudioEntity)object3;
            object3 = ((AudioEntity)object3).getLocalPath();
            if (object3 != null && (object = ((r)object).b) != null) {
                object4 = ((Ref$ObjectRef)object2).element;
                object4 = (b)object4;
                object4 = ((RecyclerView$b0)object4).itemView;
                object4 = ((View)object4).getContext();
                Object object5 = "getContext(...)";
                Intrinsics.g(object4, (String)object5);
                object5 = new q((Ref$ObjectRef)object2);
                ((d)object).d((Context)object4, (String)object3, false, (MediaPlayer.OnCompletionListener)object5);
            }
            object = ((Ref$ObjectRef)object2).element;
            object = (b)object;
            object = ((b)object).f();
            int n11 = R$drawable.ic_audio_pause;
            ((ImageView)object).setImageResource(n11);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static final void s(Ref$ObjectRef object, MediaPlayer mediaPlayer) {
        object = ((b)((Ref$ObjectRef)object).element).f();
        int n8 = R$drawable.ic_audio_play;
        ((ImageView)object).setImageResource(n8);
    }

    private static final void t(Ref$ObjectRef object, View object2) {
        object2 = new fp.a();
        Object object3 = 2;
        ((fp.a)object2).o((Integer)object3);
        ((fp.a)object2).n((Integer)object3);
        object = (AudioEntity)((Ref$ObjectRef)object).element;
        ((fp.a)object2).k((AudioEntity)object);
        object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object3 = fp.a.class.getName();
        Intrinsics.g(object3, "getName(...)");
        ((FlowEventBus)object).postEvent((String)object3, object2, 0L);
    }

    private final void x(RecyclerView$b0 object, int n8, a object2) {
        Object object3 = new Ref$ObjectRef();
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.publish.adapter.SelectGroupHolder");
        ((Ref$ObjectRef)object3).element = object = (w)object;
        object = new Ref$ObjectRef();
        Intrinsics.f(object2, "null cannot be cast to non-null type com.transsion.publish.api.GroupBean");
        ((Ref$ObjectRef)object).element = object2 = (GroupBean)object2;
        object2 = ((w)((Ref$ObjectRef)object3).element).g();
        Object object4 = ((GroupBean)((Ref$ObjectRef)object).element).getName();
        ((TextView)object2).setText((CharSequence)object4);
        object2 = ((w)((Ref$ObjectRef)object3).element).itemView;
        object4 = new l(this, (Ref$ObjectRef)object3);
        ((View)object2).setOnClickListener((View.OnClickListener)object4);
        object3 = ((w)((Ref$ObjectRef)object3).element).f();
        object2 = new m((Ref$ObjectRef)object);
        ((View)object3).setOnClickListener((View.OnClickListener)object2);
    }

    private static final void y(r r8, Ref$ObjectRef object, View view) {
        object = ((w)((Ref$ObjectRef)object).element).itemView.getContext();
        Intrinsics.g(object, "getContext(...)");
        r8.K((Context)object);
    }

    private static final void z(Ref$ObjectRef object, View object2) {
        object2 = new fp.a();
        Object object3 = 6;
        ((fp.a)object2).o((Integer)object3);
        object3 = 2;
        ((fp.a)object2).n((Integer)object3);
        object = (GroupBean)((Ref$ObjectRef)object).element;
        ((fp.a)object2).m((GroupBean)object);
        object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object3 = fp.a.class.getName();
        Intrinsics.g(object3, "getName(...)");
        ((FlowEventBus)object).postEvent((String)object3, object2, 0L);
    }

    public final boolean A() {
        boolean bl;
        Collection collection = this.a;
        if (collection != null && !(bl = collection.isEmpty())) {
            bl = false;
            collection = null;
        } else {
            bl = true;
        }
        return bl;
    }

    public final boolean B() {
        boolean bl;
        Object object = this.a;
        boolean bl2 = false;
        if (object != null && !(bl = object.isEmpty())) {
            object = this.a;
            boolean bl3 = 3 != 0;
            boolean bl4 = true;
            if (object != null && (bl = object.size()) == bl4 && (bl = ((a)(object = (a)this.a.get(0))).getType()) != bl3) {
                return bl4;
            }
            object = this.a;
            bl = object.size();
            if (bl == bl4 && (bl = ((a)(object = (a)this.a.get(0))).getType()) == bl3) {
                bl2 = bl4;
            }
        }
        return bl2;
    }

    public final void H() {
        int n8;
        Iterator iterator = ((Iterable)this.a).iterator();
        while ((n8 = iterator.hasNext()) != 0) {
            int n9;
            Object object = (a)iterator.next();
            n8 = ((a)object).getType();
            if (n8 != (n9 = 2)) continue;
            object = this.b;
            if (object != null) {
                ((d)object).c();
            }
            this.notifyDataSetChanged();
        }
    }

    public final void I(a a9) {
        Intrinsics.h(a9, "entity");
        this.a.remove(a9);
        this.notifyDataSetChanged();
    }

    public final void J(a arrayList) {
        Object object;
        if (arrayList == null) {
            return;
        }
        int n8 = ((a)((Object)arrayList)).getType();
        int n9 = 2;
        int n10 = -1;
        int n11 = 0;
        if (n8 != n9) {
            n9 = 3;
            if (n8 != n9) {
                n9 = 4;
                if (n8 != n9) {
                    n9 = 6;
                    if (n8 != n9) {
                        n9 = 8;
                        if (n8 != n9) {
                            n9 = n10;
                        } else {
                            boolean bl;
                            object = ((Iterable)this.a).iterator();
                            n9 = n10;
                            while (bl = object.hasNext()) {
                                Object object2 = object.next();
                                int n12 = n11 + 1;
                                if (n11 < 0) {
                                    CollectionsKt.u();
                                }
                                if (bl = (object2 = (a)object2) instanceof LocationPlace) {
                                    n9 = n11;
                                }
                                n11 = n12;
                            }
                        }
                    } else {
                        boolean bl;
                        object = ((Iterable)this.a).iterator();
                        n9 = n10;
                        while (bl = object.hasNext()) {
                            Object object3 = object.next();
                            int n13 = n11 + 1;
                            if (n11 < 0) {
                                CollectionsKt.u();
                            }
                            if (bl = (object3 = (a)object3) instanceof GroupBean) {
                                n9 = n11;
                            }
                            n11 = n13;
                        }
                    }
                } else {
                    boolean bl;
                    object = ((Iterable)this.a).iterator();
                    n9 = n10;
                    while (bl = object.hasNext()) {
                        Object object4 = object.next();
                        int n14 = n11 + 1;
                        if (n11 < 0) {
                            CollectionsKt.u();
                        }
                        if (bl = (object4 = (a)object4) instanceof LinkEntity) {
                            n9 = n11;
                        }
                        n11 = n14;
                    }
                }
            } else {
                boolean bl;
                object = ((Iterable)this.a).iterator();
                n9 = n10;
                while (bl = object.hasNext()) {
                    Object object5 = object.next();
                    int n15 = n11 + 1;
                    if (n11 < 0) {
                        CollectionsKt.u();
                    }
                    if (bl = (object5 = (a)object5) instanceof Subject) {
                        n9 = n11;
                    }
                    n11 = n15;
                }
            }
        } else {
            boolean bl;
            object = ((Iterable)this.a).iterator();
            n9 = n10;
            while (bl = object.hasNext()) {
                Object object6 = object.next();
                int n16 = n11 + 1;
                if (n11 < 0) {
                    CollectionsKt.u();
                }
                if (bl = (object6 = (a)object6) instanceof AudioEntity) {
                    n9 = n11;
                }
                n11 = n16;
            }
            object = this.b;
            if (object != null) {
                ((d)object).f();
            }
            n8 = 0;
            object = null;
            this.b = null;
        }
        if (n9 != n10) {
            this.a.set(n9, arrayList);
            arrayList = new ArrayList();
            object = this.a;
            arrayList.addAll(object);
            this.setData(arrayList);
        } else {
            object = new ArrayList();
            object.add(arrayList);
            this.addData((List)object);
        }
    }

    public final void addData(List list2) {
        Intrinsics.h(list2, "data");
        int n8 = this.a.size();
        List list3 = this.a;
        Collection collection = list2;
        collection = list2;
        list3.addAll(collection);
        int n9 = list2.size();
        this.notifyItemRangeInserted(n8, n9);
    }

    public int getItemCount() {
        return this.a.size();
    }

    public int getItemViewType(int n8) {
        int n9;
        List list2 = this.a;
        a a9 = (a)list2.get(n8);
        if ((n8 = a9.getType()) != (n9 = 2) && n8 != (n9 = 3) && n8 != (n9 = 4) && n8 != (n9 = 6) && n8 != (n9 = 8)) {
            return 0;
        }
        return n9;
    }

    public void onBindViewHolder(RecyclerView$b0 recyclerView$b0, int n8) {
        Intrinsics.h(recyclerView$b0, "holder");
        a a9 = (a)this.a.get(n8);
        int n9 = a9.getType();
        int n10 = 2;
        if (n9 != n10) {
            n10 = 3;
            if (n9 != n10) {
                n10 = 4;
                if (n9 != n10) {
                    n10 = 6;
                    if (n9 != n10) {
                        n10 = 8;
                        if (n9 == n10) {
                            this.E(recyclerView$b0, n8, a9);
                        }
                    } else {
                        this.x(recyclerView$b0, n8, a9);
                    }
                } else {
                    this.C(recyclerView$b0, n8, a9);
                }
            } else {
                this.N(recyclerView$b0, n8, a9);
            }
        } else {
            this.q(recyclerView$b0, n8, a9);
        }
    }

    public RecyclerView$b0 onCreateViewHolder(ViewGroup object, int n8) {
        String string2 = "parent";
        Intrinsics.h(object, string2);
        int n9 = 2;
        if (n8 != n9) {
            n9 = 3;
            if (n8 != n9) {
                n9 = 4;
                if (n8 != n9) {
                    n9 = 6;
                    if (n8 != n9) {
                        n9 = 8;
                        if (n8 != n9) {
                            object = new c(null);
                            return object;
                        }
                        Object object2 = LayoutInflater.from(((View)object).getContext());
                        n9 = R$layout.item_publish_location;
                        object = ((LayoutInflater)object2).inflate(n9, (ViewGroup)object, false);
                        Intrinsics.e(object);
                        object2 = new z((View)object);
                        return object2;
                    }
                    Object object3 = LayoutInflater.from(((View)object).getContext());
                    n9 = R$layout.item_publish_group;
                    object = ((LayoutInflater)object3).inflate(n9, (ViewGroup)object, false);
                    Intrinsics.e(object);
                    object3 = new w((View)object);
                    return object3;
                }
                Object object4 = LayoutInflater.from(((View)object).getContext());
                n9 = R$layout.item_publish_link;
                object = ((LayoutInflater)object4).inflate(n9, (ViewGroup)object, false);
                Intrinsics.e(object);
                object4 = new y((View)object);
                return object4;
            }
            Object object5 = LayoutInflater.from(((View)object).getContext());
            n9 = R$layout.item_publish_work;
            object = ((LayoutInflater)object5).inflate(n9, (ViewGroup)object, false);
            Intrinsics.e(object);
            object5 = new n0((View)object);
            return object5;
        }
        Object object6 = LayoutInflater.from(((View)object).getContext());
        n9 = R$layout.item_publish_music;
        object = ((LayoutInflater)object6).inflate(n9, (ViewGroup)object, false);
        Intrinsics.e(object);
        object6 = new b((View)object);
        return object6;
    }

    public final void setData(List collection) {
        Intrinsics.h(collection, "data");
        this.a.clear();
        List list2 = this.a;
        collection = collection;
        list2.addAll(collection);
        this.notifyDataSetChanged();
    }

    public final void u() {
        d d9 = this.b;
        if (d9 != null) {
            d9.f();
        }
    }

    public final List v() {
        return this.a;
    }

    public final String w() {
        boolean bl;
        Iterator iterator = ((Iterable)this.a).iterator();
        String string2 = "";
        while (bl = iterator.hasNext()) {
            int n8;
            a a9 = (a)iterator.next();
            int n9 = a9.getType();
            if (n9 != (n8 = 3)) continue;
            Intrinsics.f(a9, "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.Subject");
            a9 = (Subject)a9;
            string2 = String.valueOf(((Subject)a9).getSubjectId());
        }
        return string2;
    }
}

