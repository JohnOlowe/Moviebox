/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.i;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.request.BaseRequestOptions;
import com.hisavana.common.bean.TAdNativeInfo;
import com.hisavana.common.bean.TAdNativeInfo$Image;
import com.hisavana.mediation.ad.ViewBinder;
import com.hisavana.mediation.ad.ViewBinder$Builder;
import com.transsion.ad.bidding.base.q;
import com.transsion.ad.bidding.base.w;
import com.transsion.ad.scene.b;
import com.transsion.ad.view.AdTagView;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import wi.a;

public abstract class r {
    private final Context a;

    public r(Context context) {
        Intrinsics.h(context, "context");
        this.a = context;
    }

    private final void C(ViewBinder viewBinder) {
        ti.b b9 = ti.b.a;
        View view = viewBinder.layout;
        Intrinsics.g(view, "layout");
        int n8 = viewBinder.callToActionId;
        b9.e(view, n8);
    }

    public static /* synthetic */ void a(AppCompatTextView appCompatTextView) {
        r.r(appCompatTextView);
    }

    private final View f(Context object) {
        if (object == null) {
            object = Utils.a();
        }
        object = LayoutInflater.from((Context)object);
        int n8 = this.t();
        object = ((LayoutInflater)object).inflate(n8, null);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void r(AppCompatTextView object) {
        Throwable throwable2;
        block3: {
            block2: {
                try {
                    Object object2 = Result.Companion;
                    object2 = ((AppCompatTextView)object).getText();
                    object2 = object2.toString();
                    Object object3 = Locale.ROOT;
                    object2 = ((String)object2).toLowerCase((Locale)object3);
                    object3 = "toLowerCase(...)";
                    Intrinsics.g(object2, (String)object3);
                    object3 = ti.b.a;
                    boolean bl = ((ti.b)object3).b((String)object2);
                    if (!bl) break block2;
                    object2 = StringsKt.z((String)object2);
                    ((TextView)object).setText((CharSequence)object2);
                }
                catch (Throwable throwable2) {
                    break block3;
                }
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object4 = ResultKt.a(throwable2);
        Result.constructor-impl(object4);
    }

    public Integer A() {
        return null;
    }

    public boolean B() {
        return true;
    }

    public Integer b() {
        return null;
    }

    public abstract Integer c();

    public Integer d() {
        return null;
    }

    public Integer e() {
        return null;
    }

    public final w g() {
        int n8 = this.t();
        Object object = this.a;
        View view = this.f((Context)object);
        Integer n9 = this.v();
        Integer n10 = this.z();
        Integer n11 = this.s();
        Integer n12 = this.l();
        Integer n13 = this.m();
        Integer n14 = this.c();
        Integer n15 = this.h();
        Integer n16 = this.d();
        Integer n17 = this.x();
        Integer n18 = this.w();
        Integer n19 = this.y();
        Integer n20 = this.u();
        Integer n21 = this.o();
        Integer n22 = this.e();
        Integer n23 = this.b();
        Integer n24 = this.n();
        Integer n25 = this.p();
        Integer n26 = this.j();
        Integer n27 = this.k();
        Integer n28 = this.i();
        Integer n29 = this.A();
        Integer n30 = n8;
        object = new w(n30, view, n10, n11, n12, n9, n13, n17, n18, n19, n20, n21, n22, n23, n14, n16, n15, n24, n25, n26, n27, n28, n29);
        return object;
    }

    public abstract Integer h();

    public abstract Integer i();

    public Integer j() {
        return null;
    }

    public Integer k() {
        return null;
    }

    public abstract Integer l();

    public abstract Integer m();

    public Integer n() {
        return null;
    }

    public Integer o() {
        return null;
    }

    public Integer p() {
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ViewBinder q(w object, TAdNativeInfo object2) {
        ViewBinder$Builder viewBinder$Builder;
        block29: {
            Throwable throwable2;
            block24: {
                Object object3;
                block22: {
                    Object object4;
                    int n8;
                    block23: {
                        Object object5;
                        int n9;
                        Object object6;
                        block25: {
                            int n10;
                            int n11;
                            block27: {
                                block28: {
                                    block26: {
                                        int n12;
                                        int n13;
                                        Intrinsics.h(object, "adLayoutProvider");
                                        View view = ((w)object).i();
                                        viewBinder$Builder = new ViewBinder$Builder(view);
                                        n8 = 1;
                                        viewBinder$Builder.contextMode(n8);
                                        object4 = ((w)object).l();
                                        if (object4 != null) {
                                            n13 = ((Number)object4).intValue();
                                            viewBinder$Builder.titleId(n13);
                                        }
                                        if ((object4 = ((w)object).g()) != null) {
                                            n13 = ((Number)object4).intValue();
                                            viewBinder$Builder.descriptionId(n13);
                                        }
                                        if ((object4 = ((w)object).j()) != null) {
                                            n13 = ((Number)object4).intValue();
                                            viewBinder$Builder.mediaId(n13);
                                        }
                                        if ((object4 = ((w)object).h()) != null) {
                                            n13 = ((Number)object4).intValue();
                                            viewBinder$Builder.iconId(n13);
                                        }
                                        if ((object4 = ((w)object).f()) != null) {
                                            n13 = ((Number)object4).intValue();
                                            viewBinder$Builder.callToActionId(n13);
                                            object3 = ((w)object).i();
                                            object4 = (AppCompatTextView)((View)object3).findViewById(n13);
                                            if (object4 != null) {
                                                object3 = new q((AppCompatTextView)object4);
                                                ((View)object4).post((Runnable)object3);
                                            }
                                        }
                                        if ((object4 = ((w)object).a()) != null) {
                                            n13 = ((Number)object4).intValue();
                                            viewBinder$Builder.adChoicesView(n13);
                                        }
                                        if ((object4 = ((w)object).b()) != null) {
                                            n13 = ((Number)object4).intValue();
                                            viewBinder$Builder.storeMarkView(n13);
                                        }
                                        if ((object4 = ((w)object).c()) != null) {
                                            n13 = ((Number)object4).intValue();
                                            object4 = (AdTagView)((w)object).i().findViewById(n13);
                                            object3 = b.a;
                                            n12 = ((b)object3).n();
                                            if (n12 != 0) {
                                                n12 = 0;
                                                object3 = null;
                                            } else {
                                                n12 = 8;
                                            }
                                            ((View)object4).setVisibility(n12);
                                        }
                                        object4 = ((w)object).e();
                                        n12 = 0;
                                        object3 = null;
                                        if (object4 == null) break block25;
                                        n13 = ((Number)object4).intValue();
                                        object6 = ((w)object).i();
                                        object4 = (ImageView)((View)object6).findViewById(n13);
                                        if (object4 == null) break block25;
                                        if (object2 != null && (object6 = ((TAdNativeInfo)object2).getImageList()) != null && (object6 = (TAdNativeInfo$Image)CollectionsKt.k0((List)object6)) != null) {
                                            object6 = ((TAdNativeInfo$Image)object6).getUrl();
                                        } else {
                                            n9 = 0;
                                            object6 = null;
                                        }
                                        object5 = object2 != null && (object5 = ((TAdNativeInfo)object2).getIcon()) != null ? ((TAdNativeInfo$Image)object5).getUrl() : null;
                                        if (object2 == null || (n11 = object2.getAdType()) != (n10 = 6)) break block26;
                                        if (object5 == null) break block27;
                                        n11 = object5.length();
                                        if (n11 <= 0) {
                                            object5 = null;
                                        }
                                        if (object5 != null) break block28;
                                        break block27;
                                    }
                                    if (object6 == null) break block28;
                                    n11 = object6.length();
                                    if (n11 <= 0) {
                                        n9 = 0;
                                        object6 = null;
                                    }
                                    if (object6 != null) break block27;
                                }
                                object6 = object5;
                            }
                            object6 = Glide.with(((View)object4).getContext()).load((String)object6);
                            n11 = 55;
                            n10 = 2;
                            object5 = new a(n11, n10, n8 != 0);
                            object6 = (RequestBuilder)((BaseRequestOptions)object6).transform((Transformation)object5);
                            ((RequestBuilder)object6).into((ImageView)object4);
                        }
                        try {
                            object4 = Result.Companion;
                            if (object2 == null || (object2 = ((TAdNativeInfo)object2).getAppInfo()) == null) break block22;
                            object4 = new JSONObject((String)object2);
                            object2 = "star";
                            object2 = ((JSONObject)object4).getString((String)object2);
                            object6 = ((w)object).k();
                            if (object6 == null) break block23;
                            n9 = ((Number)object6).intValue();
                            object5 = ((w)object).i();
                            object6 = ((View)object5).findViewById(n9);
                            object6 = (TextView)object6;
                            ((TextView)object6).setText((CharSequence)object2);
                        }
                        catch (Throwable throwable2) {
                            break block24;
                        }
                    }
                    object2 = "size";
                    long l8 = ((JSONObject)object4).getLong((String)object2);
                    object2 = ((w)object).d();
                    if (object2 != null) {
                        int n14 = ((Number)object2).intValue();
                        object = ((w)object).i();
                        object = ((View)object).findViewById(n14);
                        object = (TextView)object;
                        object2 = i.b(l8, n8);
                        ((TextView)object).setText((CharSequence)object2);
                        object3 = Unit.a;
                    }
                }
                Result.constructor-impl(object3);
                break block29;
            }
            object2 = Result.Companion;
            object = ResultKt.a(throwable2);
            Result.constructor-impl(object);
        }
        object = viewBinder$Builder.build();
        Intrinsics.g(object, "build(...)");
        this.C((ViewBinder)object);
        return object;
    }

    public abstract Integer s();

    public abstract int t();

    public Integer u() {
        return null;
    }

    public abstract Integer v();

    public Integer w() {
        return null;
    }

    public Integer x() {
        return null;
    }

    public Integer y() {
        return null;
    }

    public abstract Integer z();
}

