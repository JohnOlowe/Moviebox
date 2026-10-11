/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.a0;
import com.transsion.ad.strategy.b;
import com.transsion.shorttv.R$drawable;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.bean.Link;
import com.transsion.shorttv_pugc.bean.ShortTVItem;
import com.transsion.shorttv_pugc.ui.widget.g;
import et.b$a;
import hj.i;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import ms.p0;

public final class ShortTvAdView
extends LinearLayout {
    private boolean a;
    private p0 b;

    public ShortTvAdView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public ShortTvAdView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public ShortTvAdView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        object = LayoutInflater.from(this.getContext());
        int n9 = R$layout.short_tv_view_ad_layout;
        this.b = object = p0.a(((LayoutInflater)object).inflate(n9, (ViewGroup)this));
        int n10 = R$drawable.view_ad_short_tv_bg;
        this.setBackgroundResource(n10);
        this.setVisibility(8);
    }

    public static /* synthetic */ void a(ShortTVItem shortTVItem, View view) {
        ShortTvAdView.b(shortTVItem, view);
    }

    private static final void b(ShortTVItem object, View object2) {
        object2 = i.a;
        Object object3 = new LinkedHashMap();
        ((i)object2).p("short_tv_ad_btn", (Map)object3);
        object2 = com.transsion.ad.strategy.b.a;
        object3 = ((ShortTVItem)object).getLink();
        object3 = object3 != null ? ((Link)object3).getDeeplink() : null;
        object = ((ShortTVItem)object).getLink();
        object = object != null ? ((Link)object).getUrl() : null;
        ((b)object2).a((String)object3, (String)object, null);
    }

    public final void hide() {
        this.setVisibility(8);
    }

    public final void setData(ShortTVItem shortTVItem) {
        boolean bl;
        ShortTvAdView shortTvAdView = this;
        Object object = shortTVItem;
        Object object2 = lg.a.a;
        Object object3 = null;
        Object object4 = shortTVItem != null ? shortTVItem.getLink() : null;
        Object object5 = new StringBuilder();
        ((StringBuilder)object5).append("ShortTvAdView --> setData() --> link = ");
        ((StringBuilder)object5).append(object4);
        object4 = ((StringBuilder)object5).toString();
        object5 = "ShortTvAdView";
        ((a$a)object2).c((String)object5, (String)object4, false);
        if (object != null) {
            object2 = shortTVItem.getLink();
        } else {
            bl = false;
            object2 = null;
        }
        if (object2 == null) {
            shortTvAdView.a = false;
            shortTvAdView.setVisibility(8);
            return;
        }
        shortTvAdView.a = bl = true;
        shortTvAdView.setVisibility(0);
        object2 = shortTvAdView.b;
        if (object2 != null && (object2 = ((p0)object2).d) != null) {
            object4 = shortTVItem.getLink();
            object4 = object4 != null ? ((Link)object4).getTitle() : null;
            ((TextView)object2).setText((CharSequence)object4);
        }
        if ((object2 = shortTvAdView.b) != null && (object2 = ((p0)object2).c) != null) {
            object4 = shortTVItem.getLink();
            if (object4 != null) {
                object3 = ((Link)object4).getBtn();
            }
            ((TextView)object2).setText((CharSequence)object3);
        }
        if ((object2 = shortTvAdView.b) != null && (object2 = ((p0)object2).c) != null) {
            object3 = new g((ShortTVItem)object);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
        }
        if ((object2 = shortTvAdView.b) != null && (object5 = ((p0)object2).b) != null) {
            object3 = et.b.a;
            object4 = this.getContext();
            object2 = "getContext(...)";
            Intrinsics.g(object4, (String)object2);
            object = shortTVItem.getLink();
            if (object == null || (object = ((Link)object).getIcon()) == null) {
                object = "";
            }
            float f9 = 28.0f;
            int n8 = a0.a(f9);
            int n9 = a0.a(f9);
            int n10 = 4064;
            b$a.n((b$a)object3, (Context)object4, (ImageView)object5, (String)object, n8, n9, false, false, false, false, false, false, 0, n10, null);
        }
    }

    public final void show() {
        boolean bl = this.a;
        if (bl) {
            bl = false;
            this.setVisibility(0);
        }
    }
}

