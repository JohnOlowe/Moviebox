/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.adapter;

import ak.x;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.moviedetailapi.bean.ExplainBean;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class a
extends BaseQuickAdapter {
    public static final int G = 8;
    private final List F;

    public a(List list2) {
        Intrinsics.h(list2, "datas");
        int n8 = R$layout.post_title_tag;
        List list3 = list2;
        list3 = CollectionsKt.U0(list2);
        super(n8, list3);
        this.F = list2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void B1(BaseViewHolder baseViewHolder, ExplainBean explainBean) {
        Object object;
        int n8;
        Object object2 = baseViewHolder;
        Intrinsics.h(baseViewHolder, "holder");
        Object object3 = "item";
        Object object4 = explainBean;
        Intrinsics.h(explainBean, (String)object3);
        int n9 = R$id.tv_tag;
        object2 = (AppCompatTextView)baseViewHolder.getViewOrNull(n9);
        if (object2 == null) return;
        object3 = explainBean.getText();
        SpannableString spannableString = new SpannableString((CharSequence)object3);
        int n10 = 1;
        List list2 = null;
        int n11 = 2;
        if (object3 != null && (n8 = StringsKt.c0((CharSequence)object3, (CharSequence)(object = "\""), false, n11, null)) == n10) {
            int n12 = 6;
            object = object3;
            int n13 = StringsKt.o0((CharSequence)object3, "\"", 0, false, n12, null);
            n9 = StringsKt.v0((CharSequence)object3, "\"", 0, false, n12, null);
            object = ((View)object2).getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object, string2);
            object = jg.a.c((Context)object);
            int n14 = 33;
            spannableString.setSpan(object, n13, n9, n14);
            object = new StyleSpan(n11);
            spannableString.setSpan(object, n13, n9, n14);
        }
        ((TextView)object2).setText(spannableString);
        try {
            int n15;
            String string3 = explainBean.getColor();
            if (string3 != null) {
                object3 = ",";
                String[] stringArray = new String[]{object3};
                int n16 = 6;
                list2 = StringsKt.S0(string3, stringArray, false, 0, n16, null);
            }
            object3 = ((View)object2).getBackground();
            object4 = "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable";
            Intrinsics.f(object3, (String)object4);
            object3 = (GradientDrawable)object3;
            if (list2 != null && (n15 = list2.size()) == (n8 = 4)) {
                object4 = x.a;
                n15 = ((x)object4).a() ? 1 : 0;
                if (n15 != 0) {
                    object4 = list2.get(n10);
                    object4 = (String)object4;
                    n15 = Color.parseColor((String)object4);
                    ((GradientDrawable)object3).setColor(n15);
                    n9 = 3;
                    object3 = list2.get(n9);
                    object3 = (String)object3;
                    n9 = Color.parseColor((String)object3);
                    ((TextView)object2).setTextColor(n9);
                    return;
                }
                object4 = list2.get(0);
                object4 = (String)object4;
                n15 = Color.parseColor((String)object4);
                ((GradientDrawable)object3).setColor(n15);
                object3 = list2.get(n11);
                object3 = (String)object3;
                n9 = Color.parseColor((String)object3);
                ((TextView)object2).setTextColor(n9);
                return;
            }
            object4 = ((View)object2).getContext();
            n8 = R$color.bg_08;
            n15 = b.getColor((Context)object4, n8);
            ((GradientDrawable)object3).setColor(n15);
            object3 = ((View)object2).getContext();
            n15 = R$color.text_01;
            n9 = b.getColor((Context)object3, n15);
            ((TextView)object2).setTextColor(n9);
            return;
        }
        catch (Exception exception) {
            object3 = ((View)object2).getContext();
            int n17 = R$drawable.bg_post_title_tag;
            object3 = b.getDrawable((Context)object3, n17);
            ((View)object2).setBackground((Drawable)object3);
            object3 = ((View)object2).getContext();
            n17 = R$color.text_12;
            n9 = b.getColor((Context)object3, n17);
            ((TextView)object2).setTextColor(n9);
        }
    }

    public int getItemCount() {
        return this.F.size();
    }
}

