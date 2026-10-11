package com.transsion.shorttv_pugc.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.a0;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.strategy.b;
import com.transsion.shorttv.R$drawable;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.bean.Link;
import com.transsion.shorttv_pugc.bean.ShortTVItem;
import et.b;
import hj.i;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import ms.p0;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/widget/ShortTvAdView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/transsion/shorttv_pugc/bean/ShortTVItem;", "item", "", "setData", "(Lcom/transsion/shorttv_pugc/bean/ShortTVItem;)V", "show", "()V", "hide", "", "a", "Z", "isNeedShowShortTvAdView", "Lms/p0;", "b", "Lms/p0;", "bind", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvAdView extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private boolean f66520a;

    /* renamed from: b  reason: collision with root package name */
    private p0 f66521b;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTvAdView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void b(ShortTVItem shortTVItem, View view) {
        String str;
        String str2;
        i.f61672a.p("short_tv_ad_btn", new LinkedHashMap());
        b bVar = b.f51585a;
        Link link = shortTVItem.getLink();
        if (link != null) {
            str = link.getDeeplink();
        } else {
            str = null;
        }
        Link link2 = shortTVItem.getLink();
        if (link2 != null) {
            str2 = link2.getUrl();
        } else {
            str2 = null;
        }
        bVar.a(str, str2, (AdPlans) null);
    }

    public final void hide() {
        setVisibility(8);
    }

    public final void setData(ShortTVItem shortTVItem) {
        Link link;
        Link link2;
        ShapeableImageView shapeableImageView;
        String str;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        String str2;
        ShortTVItem shortTVItem2 = shortTVItem;
        a.C0299a aVar = a.f27369a;
        String str3 = null;
        if (shortTVItem2 != null) {
            link = shortTVItem.getLink();
        } else {
            link = null;
        }
        aVar.c("ShortTvAdView", "ShortTvAdView --> setData() --> link = " + link, false);
        if (shortTVItem2 != null) {
            link2 = shortTVItem.getLink();
        } else {
            link2 = null;
        }
        if (link2 == null) {
            this.f66520a = false;
            setVisibility(8);
            return;
        }
        this.f66520a = true;
        setVisibility(0);
        p0 p0Var = this.f66521b;
        if (!(p0Var == null || (appCompatTextView3 = p0Var.f75894d) == null)) {
            Link link3 = shortTVItem.getLink();
            if (link3 != null) {
                str2 = link3.getTitle();
            } else {
                str2 = null;
            }
            appCompatTextView3.setText(str2);
        }
        p0 p0Var2 = this.f66521b;
        if (!(p0Var2 == null || (appCompatTextView2 = p0Var2.f75893c) == null)) {
            Link link4 = shortTVItem.getLink();
            if (link4 != null) {
                str3 = link4.getBtn();
            }
            appCompatTextView2.setText(str3);
        }
        p0 p0Var3 = this.f66521b;
        if (!(p0Var3 == null || (appCompatTextView = p0Var3.f75893c) == null)) {
            appCompatTextView.setOnClickListener(new g(shortTVItem2));
        }
        p0 p0Var4 = this.f66521b;
        if (p0Var4 != null && (shapeableImageView = p0Var4.f75892b) != null) {
            b.a aVar2 = et.b.f72960a;
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            Link link5 = shortTVItem.getLink();
            if (link5 == null || (str = link5.getIcon()) == null) {
                str = "";
            }
            b.a.n(aVar2, context, shapeableImageView, str, a0.a(28.0f), a0.a(28.0f), false, false, false, false, false, false, 0, 4064, (Object) null);
        }
    }

    public final void show() {
        if (this.f66520a) {
            setVisibility(0);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTvAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvAdView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f66521b = p0.a(LayoutInflater.from(getContext()).inflate(R$layout.short_tv_view_ad_layout, this));
        setBackgroundResource(R$drawable.view_ad_short_tv_bg);
        setVisibility(8);
    }
}
