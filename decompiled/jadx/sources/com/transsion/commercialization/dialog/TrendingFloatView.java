package com.transsion.commercialization.dialog;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.therouter.TheRouter;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.bean.HomePopupEntity;
import com.transsion.bean.HomePopupInfo;
import com.transsion.commercialization.R$id;
import com.transsion.commercialization.R$layout;
import com.transsion.commercializationapi.ICommonDialogApi;
import hj.i;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lk.h;
import lk.j;
import zj.c;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001aB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/transsion/commercialization/dialog/TrendingFloatView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "getClassTag", "()Ljava/lang/String;", "", "f", "()V", "", "isClose", "d", "(Z)V", "Lcom/transsion/bean/HomePopupEntity;", "homePopup", "showData", "(Lcom/transsion/bean/HomePopupEntity;)V", "a", "Lcom/transsion/bean/HomePopupEntity;", "mHomePopup", "Companion", "Commercialization_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TrendingFloatView extends FrameLayout {
    public static final a Companion = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private HomePopupEntity f52960a;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements RequestListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TrendingFloatView f52961a;

        b(TrendingFloatView trendingFloatView) {
            this.f52961a = trendingFloatView;
        }

        /* renamed from: a */
        public boolean onResourceReady(Drawable drawable, Object obj, Target target, DataSource dataSource, boolean z10) {
            Intrinsics.h(drawable, "p0");
            Intrinsics.h(obj, "p1");
            Intrinsics.h(dataSource, "p3");
            a.C0299a aVar = lg.a.f27369a;
            String access$getClassTag = this.f52961a.getClassTag();
            a.C0299a.f(aVar, "zxb_popup", access$getClassTag + " --> init() --> onResourceReady() --> 图片加载成功", false, 4, (Object) null);
            this.f52961a.f();
            this.f52961a.setVisibility(0);
            return false;
        }

        public boolean onLoadFailed(GlideException glideException, Object obj, Target target, boolean z10) {
            Intrinsics.h(target, "p2");
            return true;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TrendingFloatView(Context context) {
        super(context);
        Intrinsics.h(context, "context");
        addView(LayoutInflater.from(getContext()).inflate(R$layout.widget_float_view_layout, this, false), -2, -2);
        setVisibility(8);
    }

    private final void d(boolean z10) {
        Long l11;
        Integer num;
        HomePopupInfo widget;
        HomePopupInfo widget2;
        HomePopupInfo widget3;
        HashMap hashMap = new HashMap();
        HomePopupEntity homePopupEntity = this.f52960a;
        String str = null;
        if (homePopupEntity == null || (widget3 = homePopupEntity.getWidget()) == null) {
            l11 = null;
        } else {
            l11 = Long.valueOf(widget3.getId());
        }
        hashMap.put("widget_id", String.valueOf(l11));
        HomePopupEntity homePopupEntity2 = this.f52960a;
        if (homePopupEntity2 == null || (widget2 = homePopupEntity2.getWidget()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(widget2.getType());
        }
        hashMap.put("widget_type", String.valueOf(num));
        HomePopupEntity homePopupEntity3 = this.f52960a;
        if (!(homePopupEntity3 == null || (widget = homePopupEntity3.getWidget()) == null)) {
            str = widget.getName();
        }
        hashMap.put("widget_name", String.valueOf(str));
        if (z10) {
            hashMap.put("widget_close", "close");
        }
        i.f61672a.p("home_common_widget", hashMap);
    }

    static /* synthetic */ void e(TrendingFloatView trendingFloatView, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        trendingFloatView.d(z10);
    }

    /* access modifiers changed from: private */
    public final void f() {
        Long l11;
        Integer num;
        HomePopupInfo widget;
        HomePopupInfo widget2;
        HomePopupInfo widget3;
        HashMap hashMap = new HashMap();
        HomePopupEntity homePopupEntity = this.f52960a;
        String str = null;
        if (homePopupEntity == null || (widget3 = homePopupEntity.getWidget()) == null) {
            l11 = null;
        } else {
            l11 = Long.valueOf(widget3.getId());
        }
        hashMap.put("widget_id", String.valueOf(l11));
        HomePopupEntity homePopupEntity2 = this.f52960a;
        if (homePopupEntity2 == null || (widget2 = homePopupEntity2.getWidget()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(widget2.getType());
        }
        hashMap.put("widget_type", String.valueOf(num));
        HomePopupEntity homePopupEntity3 = this.f52960a;
        if (!(homePopupEntity3 == null || (widget = homePopupEntity3.getWidget()) == null)) {
            str = widget.getName();
        }
        hashMap.put("widget_name", String.valueOf(str));
        i.f61672a.D("home_common_widget", hashMap);
    }

    /* access modifiers changed from: private */
    public static final void g(TrendingFloatView trendingFloatView, HomePopupEntity homePopupEntity) {
        AppCompatImageView appCompatImageView = (AppCompatImageView) trendingFloatView.findViewById(R$id.ivClose);
        appCompatImageView.setVisibility(0);
        appCompatImageView.setOnClickListener(new j(trendingFloatView, homePopupEntity));
    }

    /* access modifiers changed from: private */
    public final String getClassTag() {
        String simpleName = TrendingFloatView.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public static final void h(TrendingFloatView trendingFloatView, HomePopupEntity homePopupEntity, View view) {
        trendingFloatView.setVisibility(8);
        ICommonDialogApi iCommonDialogApi = (ICommonDialogApi) TheRouter.d(ICommonDialogApi.class, new Object[0]);
        if (iCommonDialogApi != null) {
            iCommonDialogApi.a(homePopupEntity);
        }
        trendingFloatView.d(true);
    }

    /* access modifiers changed from: private */
    public static final void i(HomePopupEntity homePopupEntity, TrendingFloatView trendingFloatView, View view) {
        String str;
        String str2;
        HomePopupInfo widget;
        String innerUrl;
        HomePopupInfo widget2;
        String innerUrl2;
        HomePopupInfo widget3;
        com.transsion.ad.strategy.b bVar = com.transsion.ad.strategy.b.f51585a;
        if (homePopupEntity == null || (widget3 = homePopupEntity.getWidget()) == null || (str = widget3.getExternalUrl()) == null) {
            str = "";
        }
        if (!bVar.g(str)) {
            if (homePopupEntity == null || (widget2 = homePopupEntity.getWidget()) == null || (innerUrl2 = widget2.getInnerUrl()) == null || StringsKt.W(innerUrl2, "oneroom://com.community.oneroom?type=", false, 2, (Object) null)) {
                zj.b bVar2 = zj.b.f64392a;
                Context context = trendingFloatView.getContext();
                Intrinsics.g(context, "getContext(...)");
                if (homePopupEntity == null || (widget = homePopupEntity.getWidget()) == null || (innerUrl = widget.getInnerUrl()) == null) {
                    str2 = "";
                } else {
                    str2 = innerUrl;
                }
                zj.b.d(bVar2, context, str2, (c) null, 4, (Object) null);
            } else {
                com.transsion.ad.strategy.b.b(bVar, homePopupEntity.getWidget().getExternalUrl(), homePopupEntity.getWidget().getInnerUrl(), (AdPlans) null, 4, (Object) null);
            }
            TrendingFloatView trendingFloatView2 = trendingFloatView;
            e(trendingFloatView, false, 1, (Object) null);
        }
    }

    public final void showData(HomePopupEntity homePopupEntity) {
        String str;
        String str2;
        String str3;
        int i11;
        HomePopupInfo widget;
        HomePopupInfo widget2;
        HomePopupInfo widget3;
        HomePopupInfo widget4;
        HomePopupInfo widget5;
        String str4 = null;
        if (homePopupEntity == null || (widget5 = homePopupEntity.getWidget()) == null) {
            str = null;
        } else {
            str = widget5.getImg();
        }
        if (TextUtils.isEmpty(str)) {
            setVisibility(8);
            return;
        }
        HomePopupEntity homePopupEntity2 = this.f52960a;
        if (homePopupEntity2 == null || (widget4 = homePopupEntity2.getWidget()) == null) {
            str2 = null;
        } else {
            str2 = widget4.getImg();
        }
        if (homePopupEntity == null || (widget3 = homePopupEntity.getWidget()) == null) {
            str3 = null;
        } else {
            str3 = widget3.getImg();
        }
        if (!TextUtils.equals(str2, str3)) {
            this.f52960a = homePopupEntity;
            RequestManager with = Glide.with((Context) Utils.a());
            if (!(homePopupEntity == null || (widget2 = homePopupEntity.getWidget()) == null)) {
                str4 = widget2.getImg();
            }
            with.load(str4).listener(new b(this)).into((ImageView) findViewById(R$id.f52927iv));
            if (homePopupEntity == null || (widget = homePopupEntity.getWidget()) == null) {
                i11 = 0;
            } else {
                i11 = widget.getCloseDelay();
            }
            postDelayed(new h(this, homePopupEntity), ((long) i11) * 1000);
            setOnClickListener(new lk.i(homePopupEntity, this));
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TrendingFloatView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        addView(LayoutInflater.from(getContext()).inflate(R$layout.widget_float_view_layout, this, false), -2, -2);
        setVisibility(8);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TrendingFloatView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        addView(LayoutInflater.from(getContext()).inflate(R$layout.widget_float_view_layout, this, false), -2, -2);
        setVisibility(8);
    }
}
