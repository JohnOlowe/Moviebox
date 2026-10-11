package com.transsion.ad.bidding.base;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.Utils;
import com.hisavana.mediation.ad.ViewBinder;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ti.b;

/* compiled from: source */
public abstract class r {

    /* renamed from: a  reason: collision with root package name */
    private final Context f51247a;

    public r(Context context) {
        Intrinsics.h(context, "context");
        this.f51247a = context;
    }

    private final void C(ViewBinder viewBinder) {
        b bVar = b.f63654a;
        View view = viewBinder.layout;
        Intrinsics.g(view, TtmlNode.TAG_LAYOUT);
        bVar.e(view, viewBinder.callToActionId);
    }

    private final View f(Context context) {
        if (context == null) {
            context = Utils.a();
        }
        View inflate = LayoutInflater.from(context).inflate(t(), (ViewGroup) null);
        Intrinsics.g(inflate, "inflate(...)");
        return inflate;
    }

    /* access modifiers changed from: private */
    public static final void r(AppCompatTextView appCompatTextView) {
        try {
            Result.Companion companion = Result.Companion;
            String lowerCase = appCompatTextView.getText().toString().toLowerCase(Locale.ROOT);
            Intrinsics.g(lowerCase, "toLowerCase(...)");
            if (b.f63654a.b(lowerCase)) {
                appCompatTextView.setText(StringsKt.z(lowerCase));
            }
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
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
        int t11 = t();
        View f11 = f(this.f51247a);
        Integer v11 = v();
        Integer z10 = z();
        Integer s11 = s();
        Integer l11 = l();
        Integer m11 = m();
        Integer c11 = c();
        Integer h11 = h();
        Integer d11 = d();
        return new w(Integer.valueOf(t11), f11, z10, s11, l11, v11, m11, x(), w(), y(), u(), o(), e(), b(), c11, d11, h11, n(), p(), j(), k(), i(), A());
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

    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00f2, code lost:
        if (r5 == null) goto L_0x0104;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0101, code lost:
        if (r4 == null) goto L_0x00f5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.hisavana.mediation.ad.ViewBinder q(com.transsion.ad.bidding.base.w r9, com.hisavana.common.bean.TAdNativeInfo r10) {
        /*
            r8 = this;
            java.lang.String r0 = "adLayoutProvider"
            kotlin.jvm.internal.Intrinsics.h(r9, r0)
            com.hisavana.mediation.ad.ViewBinder$Builder r0 = new com.hisavana.mediation.ad.ViewBinder$Builder
            android.view.View r1 = r9.i()
            r0.<init>((android.view.View) r1)
            r1 = 1
            r0.contextMode(r1)
            java.lang.Integer r2 = r9.l()
            if (r2 == 0) goto L_0x001f
            int r2 = r2.intValue()
            r0.titleId(r2)
        L_0x001f:
            java.lang.Integer r2 = r9.g()
            if (r2 == 0) goto L_0x002c
            int r2 = r2.intValue()
            r0.descriptionId(r2)
        L_0x002c:
            java.lang.Integer r2 = r9.j()
            if (r2 == 0) goto L_0x0039
            int r2 = r2.intValue()
            r0.mediaId(r2)
        L_0x0039:
            java.lang.Integer r2 = r9.h()
            if (r2 == 0) goto L_0x0046
            int r2 = r2.intValue()
            r0.iconId(r2)
        L_0x0046:
            java.lang.Integer r2 = r9.f()
            if (r2 == 0) goto L_0x0067
            int r2 = r2.intValue()
            r0.callToActionId(r2)
            android.view.View r3 = r9.i()
            android.view.View r2 = r3.findViewById(r2)
            androidx.appcompat.widget.AppCompatTextView r2 = (androidx.appcompat.widget.AppCompatTextView) r2
            if (r2 == 0) goto L_0x0067
            com.transsion.ad.bidding.base.q r3 = new com.transsion.ad.bidding.base.q
            r3.<init>(r2)
            r2.post(r3)
        L_0x0067:
            java.lang.Integer r2 = r9.a()
            if (r2 == 0) goto L_0x0074
            int r2 = r2.intValue()
            r0.adChoicesView(r2)
        L_0x0074:
            java.lang.Integer r2 = r9.b()
            if (r2 == 0) goto L_0x0081
            int r2 = r2.intValue()
            r0.storeMarkView(r2)
        L_0x0081:
            java.lang.Integer r2 = r9.c()
            if (r2 == 0) goto L_0x00a4
            int r2 = r2.intValue()
            android.view.View r3 = r9.i()
            android.view.View r2 = r3.findViewById(r2)
            com.transsion.ad.view.AdTagView r2 = (com.transsion.ad.view.AdTagView) r2
            com.transsion.ad.scene.b r3 = com.transsion.ad.scene.b.f51560a
            boolean r3 = r3.n()
            if (r3 == 0) goto L_0x009f
            r3 = 0
            goto L_0x00a1
        L_0x009f:
            r3 = 8
        L_0x00a1:
            r2.setVisibility(r3)
        L_0x00a4:
            java.lang.Integer r2 = r9.e()
            r3 = 0
            if (r2 == 0) goto L_0x0121
            int r2 = r2.intValue()
            android.view.View r4 = r9.i()
            android.view.View r2 = r4.findViewById(r2)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            if (r2 == 0) goto L_0x0121
            if (r10 == 0) goto L_0x00d0
            java.util.List r4 = r10.getImageList()
            if (r4 == 0) goto L_0x00d0
            java.lang.Object r4 = kotlin.collections.CollectionsKt.k0(r4)
            com.hisavana.common.bean.TAdNativeInfo$Image r4 = (com.hisavana.common.bean.TAdNativeInfo.Image) r4
            if (r4 == 0) goto L_0x00d0
            java.lang.String r4 = r4.getUrl()
            goto L_0x00d1
        L_0x00d0:
            r4 = r3
        L_0x00d1:
            if (r10 == 0) goto L_0x00de
            com.hisavana.common.bean.TAdNativeInfo$Image r5 = r10.getIcon()
            if (r5 == 0) goto L_0x00de
            java.lang.String r5 = r5.getUrl()
            goto L_0x00df
        L_0x00de:
            r5 = r3
        L_0x00df:
            if (r10 == 0) goto L_0x00f7
            int r6 = r10.getAdType()
            r7 = 6
            if (r6 != r7) goto L_0x00f7
            if (r5 == 0) goto L_0x0104
            int r6 = r5.length()
            if (r6 <= 0) goto L_0x00f1
            goto L_0x00f2
        L_0x00f1:
            r5 = r3
        L_0x00f2:
            if (r5 != 0) goto L_0x00f5
            goto L_0x0104
        L_0x00f5:
            r4 = r5
            goto L_0x0104
        L_0x00f7:
            if (r4 == 0) goto L_0x00f5
            int r6 = r4.length()
            if (r6 <= 0) goto L_0x0100
            goto L_0x0101
        L_0x0100:
            r4 = r3
        L_0x0101:
            if (r4 != 0) goto L_0x0104
            goto L_0x00f5
        L_0x0104:
            android.content.Context r5 = r2.getContext()
            com.bumptech.glide.RequestManager r5 = com.bumptech.glide.Glide.with((android.content.Context) r5)
            com.bumptech.glide.RequestBuilder r4 = r5.load((java.lang.String) r4)
            wi.a r5 = new wi.a
            r6 = 55
            r7 = 2
            r5.<init>(r6, r7, r1)
            com.bumptech.glide.request.BaseRequestOptions r4 = r4.transform((com.bumptech.glide.load.Transformation<android.graphics.Bitmap>) r5)
            com.bumptech.glide.RequestBuilder r4 = (com.bumptech.glide.RequestBuilder) r4
            r4.into((android.widget.ImageView) r2)
        L_0x0121:
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch:{ all -> 0x014e }
            if (r10 == 0) goto L_0x0173
            java.lang.String r10 = r10.getAppInfo()     // Catch:{ all -> 0x014e }
            if (r10 == 0) goto L_0x0173
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ all -> 0x014e }
            r2.<init>(r10)     // Catch:{ all -> 0x014e }
            java.lang.String r10 = "star"
            java.lang.String r10 = r2.getString(r10)     // Catch:{ all -> 0x014e }
            java.lang.Integer r4 = r9.k()     // Catch:{ all -> 0x014e }
            if (r4 == 0) goto L_0x0150
            int r4 = r4.intValue()     // Catch:{ all -> 0x014e }
            android.view.View r5 = r9.i()     // Catch:{ all -> 0x014e }
            android.view.View r4 = r5.findViewById(r4)     // Catch:{ all -> 0x014e }
            android.widget.TextView r4 = (android.widget.TextView) r4     // Catch:{ all -> 0x014e }
            r4.setText(r10)     // Catch:{ all -> 0x014e }
            goto L_0x0150
        L_0x014e:
            r9 = move-exception
            goto L_0x0177
        L_0x0150:
            java.lang.String r10 = "size"
            long r4 = r2.getLong(r10)     // Catch:{ all -> 0x014e }
            java.lang.Integer r10 = r9.d()     // Catch:{ all -> 0x014e }
            if (r10 == 0) goto L_0x0173
            int r10 = r10.intValue()     // Catch:{ all -> 0x014e }
            android.view.View r9 = r9.i()     // Catch:{ all -> 0x014e }
            android.view.View r9 = r9.findViewById(r10)     // Catch:{ all -> 0x014e }
            android.widget.TextView r9 = (android.widget.TextView) r9     // Catch:{ all -> 0x014e }
            java.lang.String r10 = com.blankj.utilcode.util.i.b(r4, r1)     // Catch:{ all -> 0x014e }
            r9.setText(r10)     // Catch:{ all -> 0x014e }
            kotlin.Unit r3 = kotlin.Unit.f74408a     // Catch:{ all -> 0x014e }
        L_0x0173:
            kotlin.Result.m1constructorimpl(r3)     // Catch:{ all -> 0x014e }
            goto L_0x0180
        L_0x0177:
            kotlin.Result$Companion r10 = kotlin.Result.Companion
            java.lang.Object r9 = kotlin.ResultKt.a(r9)
            kotlin.Result.m1constructorimpl(r9)
        L_0x0180:
            com.hisavana.mediation.ad.ViewBinder r9 = r0.build()
            java.lang.String r10 = "build(...)"
            kotlin.jvm.internal.Intrinsics.g(r9, r10)
            r8.C(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.bidding.base.r.q(com.transsion.ad.bidding.base.w, com.hisavana.common.bean.TAdNativeInfo):com.hisavana.mediation.ad.ViewBinder");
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
