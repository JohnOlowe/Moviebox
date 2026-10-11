/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.memberapi.IPremiumApi;
import com.transsnet.downloader.util.b0;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;
import py.j1;

public final class PlaybackResolutionView
extends FrameLayout {
    private final j1 a;

    public PlaybackResolutionView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public PlaybackResolutionView(Context object, AttributeSet attributeSet) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet);
        object = j1.c(LayoutInflater.from((Context)object), this, true);
        Intrinsics.g(object, "inflate(...)");
        this.a = object;
        this.setVisibility(8);
    }

    public /* synthetic */ PlaybackResolutionView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final j1 getBinding() {
        return this.a;
    }

    public final void setResolution(String object) {
        int n8;
        int n9;
        Object object2 = "resolution";
        Intrinsics.h(object, (String)object2);
        int n10 = object.length();
        int n11 = 8;
        if (n10 == 0) {
            this.setVisibility(n11);
            return;
        }
        n10 = 0;
        object2 = null;
        this.setVisibility(0);
        Object object3 = lg.a.a;
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("PlaybackResolutionView --> setResolution() --> resolution = ");
        ((StringBuilder)object4).append((String)object);
        Object object5 = ((StringBuilder)object4).toString();
        int n12 = 4;
        int n13 = 0;
        Object object6 = null;
        a$a.f((a$a)object3, "premium_p", (String)object5, false, n12, null);
        object4 = new Object[]{};
        object3 = (IPremiumApi)TheRouter.d(IPremiumApi.class, (Object[])object4);
        int n14 = object3 != null ? object3.t() : 720;
        object6 = new String[]{","};
        int n15 = 6;
        n12 = 0;
        object5 = object;
        object = StringsKt.S0((CharSequence)object, (String[])object6, false, 0, n15, null);
        object4 = new ArrayList();
        object = object.iterator();
        while ((n9 = object.hasNext()) != 0) {
            object5 = (String)object.next();
            object6 = b0.a;
            object5 = ((Object)StringsKt.n1((CharSequence)object5)).toString();
            n9 = ((b0)object6).a((String)object5);
            n13 = ((Number)(object5 = Integer.valueOf(n9))).intValue();
            if (n13 <= 0) {
                n9 = 0;
                object5 = null;
            }
            if (object5 == null) continue;
            object4.add(object5);
        }
        object = (Integer)CollectionsKt.w0((Iterable)object4);
        if (object != null) {
            n8 = (Integer)object;
        } else {
            n8 = 0;
            object = null;
        }
        object4 = this.a.c;
        object5 = new StringBuilder();
        ((StringBuilder)object5).append(n8);
        object6 = "P";
        ((StringBuilder)object5).append((String)object6);
        object5 = ((StringBuilder)object5).toString();
        ((TextView)object4).setText((CharSequence)object5);
        if (n8 >= n14) {
            ((View)this.a.b).setVisibility(0);
            object = this.a.c;
            object2 = this.getContext();
            n11 = R$color.color_FFDFB0;
            n10 = ((Context)object2).getColor(n11);
            ((TextView)object).setTextColor(n10);
        } else {
            ((View)this.a.b).setVisibility(n11);
            object = this.a.c;
            object2 = this.getContext();
            n11 = R$color.white_80;
            n10 = ((Context)object2).getColor(n11);
            ((TextView)object).setTextColor(n10);
        }
    }
}

