/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.a0;
import com.noober.background.drawable.DrawableCreator$Builder;
import com.noober.background.view.BLConstraintLayout;
import com.tn.lib.widget.R$color;
import com.transsion.commercialization.R$layout;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.LinkedHashMap;
import java.util.Map;
import kk.j;
import kotlin.jvm.internal.Intrinsics;
import mk.a;

public class GameResView
extends BLConstraintLayout
implements ok.a {
    private final j a;
    private String b;
    private a c;
    private final Map d;

    public GameResView(Context object) {
        Intrinsics.h(object, "context");
        super((Context)object);
        this.b = "detail";
        object = new LinkedHashMap();
        this.d = object;
        object = this.getContext();
        int n8 = R$layout.view_game_resource;
        View.inflate((Context)object, n8, this);
        object = j.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
        object = new DrawableCreator$Builder();
        float f9 = a0.a(8.0f);
        object = ((DrawableCreator$Builder)object).setCornersRadius(f9);
        Resources resources = this.getContext().getResources();
        int n9 = R$color.module_04;
        n8 = resources.getColor(n9);
        object = ((DrawableCreator$Builder)object).setSolidColor(n8).build();
        this.setBackground((Drawable)object);
    }

    public GameResView(Context object, AttributeSet object2) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        this.b = "detail";
        object = new LinkedHashMap();
        this.d = object;
        object = this.getContext();
        int n8 = R$layout.view_game_resource;
        View.inflate((Context)object, n8, this);
        object = j.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
        object = new DrawableCreator$Builder();
        float f9 = a0.a(8.0f);
        object = ((DrawableCreator$Builder)object).setCornersRadius(f9);
        object2 = this.getContext().getResources();
        int n9 = R$color.module_04;
        n8 = ((Resources)object2).getColor(n9);
        object = ((DrawableCreator$Builder)object).setSolidColor(n8).build();
        this.setBackground((Drawable)object);
    }

    public GameResView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        this.b = "detail";
        object = new LinkedHashMap();
        this.d = object;
        object = this.getContext();
        int n9 = R$layout.view_game_resource;
        View.inflate((Context)object, n9, this);
        object = j.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
        object = new DrawableCreator$Builder();
        float f9 = a0.a(8.0f);
        object = ((DrawableCreator$Builder)object).setCornersRadius(f9);
        object2 = this.getContext().getResources();
        n8 = R$color.module_04;
        n9 = ((Resources)object2).getColor(n8);
        object = ((DrawableCreator$Builder)object).setSolidColor(n9).build();
        this.setBackground((Drawable)object);
    }

    protected final String getGamePageStyle() {
        return this.b;
    }

    protected final j getViewBinding() {
        return this.a;
    }

    public void setContent(a object) {
        Intrinsics.h(object, "info");
        this.c = object;
        Object object2 = f.a;
        Object object3 = this.getContext();
        Intrinsics.g(object3, "getContext(...)");
        object2 = ((f$a)object2).m((Context)object3);
        object3 = ((a)object).c();
        object2 = ((f$b)object2).g((String)object3);
        int n8 = a0.a(48.0f);
        object2 = ((f$b)object2).m(n8);
        object3 = this.a.b;
        Intrinsics.g(object3, "ivCover");
        ((f$b)object2).d((ImageView)object3);
        object2 = this.a.h;
        object3 = ((a)object).d();
        ((TextView)object2).setText((CharSequence)object3);
        object2 = this.a.g;
        object3 = ((a)object).f();
        ((TextView)object2).setText((CharSequence)object3);
        object2 = this.a.f;
        object3 = ((a)object).e();
        ((TextView)object2).setText((CharSequence)object3);
        object2 = this.a.d;
        object = ((a)object).b();
        ((TextView)object2).setText((CharSequence)object);
    }

    protected final void setGamePageStyle(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.b = string2;
    }

    public void setPageStyle(String string2) {
        Object object;
        Intrinsics.h(string2, "style");
        this.b = string2;
        Object object2 = "fullscreen";
        int n8 = Intrinsics.c(string2, object2);
        int n9 = 0x41000000;
        float f9 = 8.0f;
        if (n8 != 0) {
            object2 = new DrawableCreator$Builder();
            f9 = a0.a(f9);
            object2 = ((DrawableCreator$Builder)object2).setCornersRadius(f9);
            object = this.getContext().getResources();
            int n10 = R$color.black_50;
            n9 = ((Resources)object).getColor(n10);
            object2 = ((DrawableCreator$Builder)object2).setSolidColor(n9).build();
            this.setBackground((Drawable)object2);
            object2 = this.a.h;
            object = this.getContext().getResources();
            n10 = R$color.white;
            n9 = ((Resources)object).getColor(n10);
            ((TextView)object2).setTextColor(n9);
            object2 = this.getContext().getResources();
            n9 = R$color.white_60;
            n8 = ((Resources)object2).getColor(n9);
            this.a.g.setTextColor(n8);
            this.a.f.setTextColor(n8);
            this.a.d.setTextColor(n8);
            object = this.a.i;
            ((View)object).setBackgroundColor(n8);
        } else {
            object2 = "detail";
            n8 = Intrinsics.c(string2, object2);
            if (n8 != 0) {
                object2 = new DrawableCreator$Builder();
                f9 = a0.a(f9);
                object2 = ((DrawableCreator$Builder)object2).setCornersRadius(f9);
                object = this.getContext().getResources();
                int n11 = R$color.module_04;
                n9 = ((Resources)object).getColor(n11);
                object2 = ((DrawableCreator$Builder)object2).setSolidColor(n9).build();
                this.setBackground((Drawable)object2);
                object2 = this.a.h;
                object = this.getContext().getResources();
                n11 = R$color.text_01;
                n9 = ((Resources)object).getColor(n11);
                ((TextView)object2).setTextColor(n9);
                object2 = this.getContext().getResources();
                n9 = R$color.text_01;
                n8 = ((Resources)object2).getColor(n9);
                this.a.g.setTextColor(n8);
                this.a.f.setTextColor(n8);
                this.a.d.setTextColor(n8);
                object = this.a.i;
                ((View)object).setBackgroundColor(n8);
            }
        }
        object2 = this.d;
        n8 = object2.containsKey(string2);
        if (n8 == 0) {
            object2 = this.d;
            object = "";
            object2.put(string2, object);
            object2 = this.c;
            if (object2 != null) {
                object = nk.a.a;
                ((nk.a)object).c((a)object2, string2);
            }
        }
    }
}

