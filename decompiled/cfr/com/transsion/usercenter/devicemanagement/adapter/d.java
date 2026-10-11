/*
 * Decompiled with CFR 0.152.
 */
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
import com.transsion.usercenter.devicemanagement.adapter.c;
import com.transsion.usercenter.devicemanagement.adapter.d$a;
import ej.f;
import ej.f$a;
import ej.f$b;
import hj.i;
import java.io.Serializable;
import java.util.Map;
import jw.e;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class d
extends BaseQuickAdapter {
    public static final d$a F;
    private static final String G = "/profile/device_management";
    private static final String H = "module_name";
    private static final String I = "type";
    private static final String J = "link_device";
    private static final String K = "button";

    static {
        d$a d$a;
        F = d$a = new d$a(null);
    }

    public d() {
        int n8 = R$layout.item_upgrade_right;
        super(n8, null, 2, null);
    }

    public static /* synthetic */ void B1(d d9, String string2, View view) {
        d.E1(d9, string2, view);
    }

    private final void C1(TextView textView, ImageView imageView, int n8) {
        int n9 = 0;
        boolean bl = n8 <= 0;
        Integer n10 = n8;
        String string2 = null;
        if (bl) {
            n8 = 0;
            n10 = null;
        }
        if (n10 != null) {
            string2 = n10.toString();
        }
        textView.setText(string2);
        if (!bl) {
            n9 = 8;
        }
        imageView.setVisibility(n9);
    }

    private static final void E1(d d9, String string2, View view) {
        d9.F1();
        k.g(string2, "&pageFrom=/profile/device_management");
    }

    private final void F1() {
        i i8 = i.a;
        Serializable serializable = TuplesKt.a(H, J);
        Object object = TuplesKt.a(I, K);
        Pair[] pairArray = new Pair[]{serializable, object};
        serializable = MapsKt.j(pairArray);
        object = ClickType.FEATURE;
        i8.q(G, (Map)((Object)serializable), (ClickType)((Object)object));
    }

    protected void D1(BaseViewHolder object, e object2) {
        int n8;
        int n9;
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        int n10 = R$id.featureIcon;
        Object object3 = (ImageView)((BaseViewHolder)object).getView(n10);
        Object object4 = ((e)object2).c();
        if (object4 != null && (n9 = (int)(StringsKt.q0((CharSequence)object4) ? 1 : 0)) == 0) {
            object4 = f.a;
            Object object5 = ((View)object3).getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object5, string2);
            object4 = ((f$a)object4).m((Context)object5);
            object5 = ((e)object2).c();
            object4 = ((f$b)object4).g((String)object5);
            n8 = R$color.transparent;
            object4 = ((f$b)object4).i(n8);
            ((f$b)object4).d((ImageView)object3);
        } else {
            n9 = R$drawable.ic_feature_phone;
            ((ImageView)object3).setImageResource(n9);
        }
        n10 = R$id.featureName;
        object4 = ((e)object2).d();
        ((BaseViewHolder)object).setText(n10, (CharSequence)object4);
        n10 = R$id.basicCount;
        object3 = (TextView)((BaseViewHolder)object).getView(n10);
        n9 = R$id.basicUnavailable;
        object4 = (ImageView)((BaseViewHolder)object).getView(n9);
        n8 = ((e)object2).a();
        this.C1((TextView)object3, (ImageView)object4, n8);
        n10 = R$id.proCount;
        object3 = (TextView)((BaseViewHolder)object).getView(n10);
        n9 = R$id.proUnavailable;
        object4 = (ImageView)((BaseViewHolder)object).getView(n9);
        n8 = ((e)object2).e();
        this.C1((TextView)object3, (ImageView)object4, n8);
        n10 = R$id.featureInfo;
        object = ((BaseViewHolder)object).getView(n10);
        object2 = ((e)object2).b();
        n10 = 0;
        object3 = null;
        if (object2 == null || (n9 = (int)(StringsKt.q0((CharSequence)object2) ? 1 : 0)) != 0) {
            object2 = null;
        }
        if (object2 == null) {
            n9 = 8;
        } else {
            n9 = 0;
            object4 = null;
        }
        ((View)object).setVisibility(n9);
        if (object2 != null) {
            object3 = new c(this, (String)object2);
        }
        ((View)object).setOnClickListener((View.OnClickListener)object3);
    }
}

