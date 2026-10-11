/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.dialog;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.RequestListener;
import com.therouter.TheRouter;
import com.transsion.ad.strategy.b;
import com.transsion.bean.HomePopupEntity;
import com.transsion.bean.HomePopupInfo;
import com.transsion.commercialization.R$id;
import com.transsion.commercialization.R$layout;
import com.transsion.commercialization.dialog.TrendingFloatView$a;
import com.transsion.commercialization.dialog.TrendingFloatView$b;
import com.transsion.commercializationapi.ICommonDialogApi;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lk.h;
import lk.i;
import lk.j;

public final class TrendingFloatView
extends FrameLayout {
    public static final TrendingFloatView$a Companion;
    private HomePopupEntity a;

    static {
        TrendingFloatView$a trendingFloatView$a;
        Companion = trendingFloatView$a = new TrendingFloatView$a(null);
    }

    public TrendingFloatView(Context object) {
        Intrinsics.h(object, "context");
        super((Context)object);
        object = LayoutInflater.from(this.getContext());
        int n8 = R$layout.widget_float_view_layout;
        object = ((LayoutInflater)object).inflate(n8, (ViewGroup)this, false);
        n8 = -2;
        this.addView((View)object, n8, n8);
        this.setVisibility(8);
    }

    public TrendingFloatView(Context object, AttributeSet attributeSet) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet);
        object = LayoutInflater.from(this.getContext());
        int n8 = R$layout.widget_float_view_layout;
        object = ((LayoutInflater)object).inflate(n8, (ViewGroup)this, false);
        n8 = -2;
        this.addView((View)object, n8, n8);
        this.setVisibility(8);
    }

    public TrendingFloatView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        object = LayoutInflater.from(this.getContext());
        int n9 = R$layout.widget_float_view_layout;
        object = ((LayoutInflater)object).inflate(n9, (ViewGroup)this, false);
        n9 = -2;
        this.addView((View)object, n9, n9);
        this.setVisibility(8);
    }

    public static /* synthetic */ void a(TrendingFloatView trendingFloatView, HomePopupEntity homePopupEntity) {
        TrendingFloatView.g(trendingFloatView, homePopupEntity);
    }

    public static final /* synthetic */ String access$getClassTag(TrendingFloatView trendingFloatView) {
        return trendingFloatView.getClassTag();
    }

    public static final /* synthetic */ void access$reportShow(TrendingFloatView trendingFloatView) {
        trendingFloatView.f();
    }

    public static /* synthetic */ void b(HomePopupEntity homePopupEntity, TrendingFloatView trendingFloatView, View view) {
        TrendingFloatView.i(homePopupEntity, trendingFloatView, view);
    }

    public static /* synthetic */ void c(TrendingFloatView trendingFloatView, HomePopupEntity homePopupEntity, View view) {
        TrendingFloatView.h(trendingFloatView, homePopupEntity, view);
    }

    private final void d(boolean bl) {
        int n8;
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        Object object = this.a;
        String string2 = null;
        if (object != null && (object = ((HomePopupEntity)object).getWidget()) != null) {
            long l8 = ((HomePopupInfo)object).getId();
            object = l8;
        } else {
            n8 = 0;
            object = null;
        }
        object = String.valueOf(object);
        String string3 = "widget_id";
        hashMap.put(string3, object);
        object = this.a;
        if (object != null && (object = ((HomePopupEntity)object).getWidget()) != null) {
            n8 = ((HomePopupInfo)object).getType();
            object = n8;
        } else {
            n8 = 0;
            object = null;
        }
        object = String.valueOf(object);
        string3 = "widget_type";
        hashMap.put(string3, object);
        object = this.a;
        if (object != null && (object = ((HomePopupEntity)object).getWidget()) != null) {
            string2 = ((HomePopupInfo)object).getName();
        }
        object = String.valueOf(string2);
        string2 = "widget_name";
        hashMap.put(string2, object);
        if (bl) {
            String string4 = "widget_close";
            object = "close";
            hashMap.put(string4, object);
        }
        hj.i.a.p("home_common_widget", hashMap);
    }

    static /* synthetic */ void e(TrendingFloatView trendingFloatView, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        trendingFloatView.d(bl);
    }

    private final void f() {
        int n8;
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        Object object = this.a;
        String string2 = null;
        if (object != null && (object = ((HomePopupEntity)object).getWidget()) != null) {
            long l8 = ((HomePopupInfo)object).getId();
            object = l8;
        } else {
            n8 = 0;
            object = null;
        }
        object = String.valueOf(object);
        String string3 = "widget_id";
        hashMap.put(string3, object);
        object = this.a;
        if (object != null && (object = ((HomePopupEntity)object).getWidget()) != null) {
            n8 = ((HomePopupInfo)object).getType();
            object = n8;
        } else {
            n8 = 0;
            object = null;
        }
        object = String.valueOf(object);
        string3 = "widget_type";
        hashMap.put(string3, object);
        object = this.a;
        if (object != null && (object = ((HomePopupEntity)object).getWidget()) != null) {
            string2 = ((HomePopupInfo)object).getName();
        }
        object = String.valueOf(string2);
        hashMap.put("widget_name", object);
        hj.i.a.D("home_common_widget", hashMap);
    }

    private static final void g(TrendingFloatView trendingFloatView, HomePopupEntity homePopupEntity) {
        int n8 = R$id.ivClose;
        AppCompatImageView appCompatImageView = (AppCompatImageView)trendingFloatView.findViewById(n8);
        ((View)appCompatImageView).setVisibility(0);
        j j8 = new j(trendingFloatView, homePopupEntity);
        appCompatImageView.setOnClickListener(j8);
    }

    private final String getClassTag() {
        String string2 = TrendingFloatView.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private static final void h(TrendingFloatView trendingFloatView, HomePopupEntity homePopupEntity, View object) {
        trendingFloatView.setVisibility(8);
        object = new Object[]{};
        Class<ICommonDialogApi> clazz = ICommonDialogApi.class;
        object = (ICommonDialogApi)TheRouter.d(clazz, (Object[])object);
        if (object != null) {
            object.a(homePopupEntity);
        }
        trendingFloatView.d(true);
    }

    private static final void i(HomePopupEntity homePopupEntity, TrendingFloatView trendingFloatView, View view) {
        boolean bl;
        Object object;
        Object object2 = b.a;
        Object object3 = "";
        if (homePopupEntity == null || (object = homePopupEntity.getWidget()) == null || (object = ((HomePopupInfo)object).getExternalUrl()) == null) {
            object = object3;
        }
        if (!(bl = ((b)object2).g((String)object))) {
            int n8;
            String string2;
            if (homePopupEntity != null && (object = homePopupEntity.getWidget()) != null && (object = ((HomePopupInfo)object).getInnerUrl()) != null && !(bl = StringsKt.W((String)object, string2 = "oneroom://com.community.oneroom?type=", false, n8 = 2, null))) {
                object3 = homePopupEntity.getWidget().getExternalUrl();
                object = homePopupEntity.getWidget().getInnerUrl();
                n8 = 4;
                string2 = null;
                b.b((b)object2, (String)object3, (String)object, null, n8, null);
            } else {
                zj.b b9 = zj.b.a;
                Context context = trendingFloatView.getContext();
                object2 = "getContext(...)";
                Intrinsics.g(context, (String)object2);
                Object object4 = homePopupEntity != null && (object2 = homePopupEntity.getWidget()) != null && (object2 = ((HomePopupInfo)object2).getInnerUrl()) != null ? object2 : object3;
                int n9 = 4;
                zj.b.d(b9, context, (String)object4, null, n9, null);
            }
            int n10 = 1;
            object3 = trendingFloatView;
            TrendingFloatView.e(trendingFloatView, false, n10, null);
        }
    }

    public final void showData(HomePopupEntity homePopupEntity) {
        Object object;
        int n8;
        Object object2;
        int n9 = 0;
        Object object3 = null;
        if (homePopupEntity != null && (object2 = homePopupEntity.getWidget()) != null) {
            object2 = ((HomePopupInfo)object2).getImg();
        } else {
            n8 = 0;
            object2 = null;
        }
        n8 = TextUtils.isEmpty((CharSequence)object2);
        if (n8 != 0) {
            this.setVisibility(8);
            return;
        }
        object2 = this.a;
        if (object2 != null && (object2 = ((HomePopupEntity)object2).getWidget()) != null) {
            object2 = ((HomePopupInfo)object2).getImg();
        } else {
            n8 = 0;
            object2 = null;
        }
        object = homePopupEntity != null && (object = homePopupEntity.getWidget()) != null ? ((HomePopupInfo)object).getImg() : null;
        n8 = TextUtils.equals((CharSequence)object2, (CharSequence)object);
        if (n8 != 0) {
            return;
        }
        this.a = homePopupEntity;
        object2 = Glide.with(Utils.a());
        if (homePopupEntity != null && (object = homePopupEntity.getWidget()) != null) {
            object3 = ((HomePopupInfo)object).getImg();
        }
        object3 = ((RequestManager)object2).load((String)object3);
        object2 = new TrendingFloatView$b(this);
        object3 = ((RequestBuilder)object3).listener((RequestListener)object2);
        n8 = R$id.iv;
        object2 = (ImageView)this.findViewById(n8);
        ((RequestBuilder)object3).into((ImageView)object2);
        if (homePopupEntity != null && (object3 = homePopupEntity.getWidget()) != null) {
            n9 = ((HomePopupInfo)object3).getCloseDelay();
        } else {
            n9 = 0;
            object3 = null;
        }
        long l8 = (long)n9 * 1000L;
        object = new h(this, homePopupEntity);
        this.postDelayed((Runnable)object, l8);
        object3 = new i(homePopupEntity, this);
        this.setOnClickListener((View.OnClickListener)object3);
    }
}

