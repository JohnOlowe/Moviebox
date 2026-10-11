/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.activate.ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.ad.ps.activate.PSActivateManager;
import com.transsion.ad.ps.activate.PsActivateBean;
import com.transsion.wrapperad.R$id;
import com.transsion.wrapperad.R$layout;
import com.transsion.wrapperad.activate.ui.LongVodActivateDialog;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import zx.a;
import zx.b;
import zx.e;

public final class LongVodActivateAdView
extends FrameLayout {
    private e a;
    private final List b;
    private PsActivateBean c;

    public LongVodActivateAdView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public LongVodActivateAdView(Context arrayList, AttributeSet attributeSet) {
        Intrinsics.h(arrayList, "context");
        super((Context)((Object)arrayList), attributeSet);
        this.b = arrayList = new ArrayList();
    }

    public /* synthetic */ LongVodActivateAdView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static /* synthetic */ void a(TextView textView, PsActivateBean psActivateBean, e e9, LongVodActivateAdView longVodActivateAdView, LongVodActivateDialog longVodActivateDialog, View view) {
        LongVodActivateAdView.d(textView, psActivateBean, e9, longVodActivateAdView, longVodActivateDialog, view);
    }

    public static /* synthetic */ void b(TextView textView, LongVodActivateAdView longVodActivateAdView, LongVodActivateDialog longVodActivateDialog, e e9, View view, View view2) {
        LongVodActivateAdView.c(textView, longVodActivateAdView, longVodActivateDialog, e9, view, view2);
    }

    private static final void c(TextView textView, LongVodActivateAdView object, LongVodActivateDialog object2, e e9, View view, View object3) {
        object3 = PSActivateManager.a.b();
        if (object3 != null) {
            ((LongVodActivateAdView)object).showAd((PsActivateBean)object3, (LongVodActivateDialog)object2, e9);
        } else {
            object = lg.a.a;
            int n8 = 2;
            e9 = null;
            object3 = "LongVodActivateAdView --> showAd() --> \u6ca1\u6709\u5e7f\u544a\u4e86";
            a$a.g((a$a)object, (String)object3, false, n8, null);
            int n9 = 8;
            if (view != null && (object2 = (ImageView)view.findViewById(n8 = R$id.ivRefresh)) != null) {
                ((ImageView)object2).setVisibility(n9);
            }
            textView.setVisibility(n9);
        }
    }

    private static final void d(TextView object, PsActivateBean object2, e e9, LongVodActivateAdView longVodActivateAdView, LongVodActivateDialog longVodActivateDialog, View object3) {
        String string2;
        object3 = ti.e.a;
        boolean bl = ((ti.e)object3).b((Context)(object = ((View)object).getContext()), string2 = ((PsActivateBean)object2).getPackageName());
        if (bl) {
            bl = true;
            e9.a(bl);
        } else {
            bl = false;
            object = null;
            e9.a(false);
        }
        longVodActivateAdView.c = object2;
        if (longVodActivateDialog != null) {
            object = "open";
            object2 = ((PsActivateBean)object2).getPackageName();
            longVodActivateDialog.q0((String)object, (String)object2);
        }
    }

    public final void destroy() {
    }

    public final void showAd(PsActivateBean psActivateBean, LongVodActivateDialog longVodActivateDialog, e e9) {
        Object object;
        int n8;
        Intrinsics.h(psActivateBean, "activateAd");
        Intrinsics.h(e9, "listener");
        this.a = e9;
        this.b.add(psActivateBean);
        Object object2 = lg.a.a;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("LongVodActivateAdView --> showAd() --> ");
        ((StringBuilder)object3).append(psActivateBean);
        object3 = ((StringBuilder)object3).toString();
        Object object4 = null;
        int n9 = 2;
        Object object5 = null;
        a$a.g((a$a)object2, (String)object3, false, n9, null);
        object2 = psActivateBean.getShowContent();
        boolean bl = TextUtils.isEmpty((CharSequence)object2);
        if (bl) {
            object2 = LayoutInflater.from(this.getContext());
            n8 = R$layout.long_vod_activate_ad_view_style_1_layout;
            object2 = ((LayoutInflater)object2).inflate(n8, null);
        } else {
            object2 = LayoutInflater.from(this.getContext());
            n8 = R$layout.long_vod_activate_ad_view_style_2_layout;
            object2 = ((LayoutInflater)object2).inflate(n8, null);
        }
        this.removeAllViews();
        this.addView((View)object2);
        n8 = R$id.activateAdImage;
        object3 = (AppCompatImageView)((View)object2).findViewById(n8);
        object4 = "getContext(...)";
        if (object3 != null) {
            object = f.a;
            object5 = ((View)object3).getContext();
            Intrinsics.g(object5, (String)object4);
            object = ((f$a)object).m((Context)object5);
            object5 = psActivateBean.getShowContent();
            object = ((f$b)object).g((String)object5);
            ((f$b)object).d((ImageView)object3);
        }
        if ((object3 = (AppCompatImageView)((View)object2).findViewById(n8 = R$id.activateAdIcon)) != null) {
            object = f.a;
            object5 = ((View)object3).getContext();
            Intrinsics.g(object5, (String)object4);
            object4 = ((f$a)object).m((Context)object5);
            object = psActivateBean.getIconUrl();
            object4 = ((f$b)object4).g((String)object);
            ((f$b)object4).d((ImageView)object3);
        }
        if ((object3 = (TextView)((View)object2).findViewById(n8 = R$id.activateAdTitle)) != null) {
            object4 = psActivateBean.getAppName();
            ((TextView)object3).setText((CharSequence)object4);
        }
        if ((object3 = (TextView)((View)object2).findViewById(n8 = R$id.activateAdDescription)) != null) {
            object4 = psActivateBean.getSimpleDescription();
            ((TextView)object3).setText((CharSequence)object4);
        }
        n8 = R$id.tvTryMore;
        Object object6 = object3 = ((View)object2).findViewById(n8);
        object6 = (TextView)object3;
        if (object6 != null) {
            a a9;
            object3 = a9;
            object4 = object6;
            object = this;
            object5 = longVodActivateDialog;
            a9 = new a((TextView)object6, this, longVodActivateDialog, e9, (View)object2);
            ((View)object6).setOnClickListener(a9);
        }
        if ((object2 = (TextView)((View)object2).findViewById(n8 = R$id.activateAdBtn)) != null) {
            object3 = psActivateBean.getButtonText();
            ((TextView)object2).setText((CharSequence)object3);
            object3 = object6;
            object4 = object2;
            object = psActivateBean;
            object5 = e9;
            object6 = new b((TextView)object2, psActivateBean, e9, this, longVodActivateDialog);
            ((View)object2).setOnClickListener((View.OnClickListener)object6);
        }
    }
}

