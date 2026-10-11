package com.transsion.usercenter.devicemanagement.adapter;

import ak.k;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.base.report.athena.ClickType;
import com.transsion.usercenter.R$drawable;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.web.api.WebConstants;
import ej.f;
import hj.i;
import java.util.List;
import jw.e;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@SourceDebugExtension
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 \u00142\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J'\u0010\u000e\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/transsion/usercenter/devicemanagement/adapter/d;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Ljw/e;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "<init>", "()V", "", "F1", "Landroid/widget/TextView;", "countView", "Landroid/widget/ImageView;", "unavailableView", "", "count", "C1", "(Landroid/widget/TextView;Landroid/widget/ImageView;I)V", "holder", "item", "D1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ljw/e;)V", "F", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class d extends BaseQuickAdapter {
    public static final a F = new a((DefaultConstructorMarker) null);
    private static final String G = "/profile/device_management";
    private static final String H = "module_name";
    private static final String I = "type";
    private static final String J = "link_device";
    private static final String K = "button";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public d() {
        super(R$layout.item_upgrade_right, (List) null, 2, (DefaultConstructorMarker) null);
    }

    private final void C1(TextView textView, ImageView imageView, int i11) {
        boolean z10;
        int i12 = 0;
        if (i11 <= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Integer valueOf = Integer.valueOf(i11);
        String str = null;
        if (z10) {
            valueOf = null;
        }
        if (valueOf != null) {
            str = valueOf.toString();
        }
        textView.setText(str);
        if (!z10) {
            i12 = 8;
        }
        imageView.setVisibility(i12);
    }

    /* access modifiers changed from: private */
    public static final void E1(d dVar, String str, View view) {
        dVar.F1();
        k.g(str, "&pageFrom=/profile/device_management");
    }

    private final void F1() {
        i.f61672a.q(G, MapsKt.j(TuplesKt.a(H, J), TuplesKt.a("type", K)), ClickType.FEATURE);
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public void F(BaseViewHolder baseViewHolder, e eVar) {
        int i11;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(eVar, WebConstants.FIELD_ITEM);
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.featureIcon);
        String c11 = eVar.c();
        if (c11 == null || StringsKt.q0(c11)) {
            imageView.setImageResource(R$drawable.ic_feature_phone);
        } else {
            f.a aVar = f.f61182a;
            Context context = imageView.getContext();
            Intrinsics.g(context, "getContext(...)");
            aVar.m(context).g(eVar.c()).i(R$color.transparent).d(imageView);
        }
        baseViewHolder.setText(R$id.featureName, (CharSequence) eVar.d());
        C1((TextView) baseViewHolder.getView(R$id.basicCount), (ImageView) baseViewHolder.getView(R$id.basicUnavailable), eVar.a());
        C1((TextView) baseViewHolder.getView(R$id.proCount), (ImageView) baseViewHolder.getView(R$id.proUnavailable), eVar.e());
        View view = baseViewHolder.getView(R$id.featureInfo);
        String b11 = eVar.b();
        c cVar = null;
        if (b11 == null || StringsKt.q0(b11)) {
            b11 = null;
        }
        if (b11 == null) {
            i11 = 8;
        } else {
            i11 = 0;
        }
        view.setVisibility(i11);
        if (b11 != null) {
            cVar = new c(this, b11);
        }
        view.setOnClickListener(cVar);
    }
}
