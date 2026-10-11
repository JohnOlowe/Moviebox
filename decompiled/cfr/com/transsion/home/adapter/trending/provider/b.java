/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.flexbox.d;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.adapter.trending.provider.a;
import com.transsion.moviedetailapi.bean.ExplainBean;
import com.transsion.moviedetailapi.bean.Subject;
import java.util.List;
import jg.c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

public abstract class b
extends BaseItemProvider {
    private static final void B(b b9, com.transsion.home.adapter.trending.adapter.a object, Subject subject, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "view");
        object = (ExplainBean)CollectionsKt.l0(((BaseQuickAdapter)object).getData(), n8);
        b9.C(view, (ExplainBean)object, subject);
    }

    private final void C(View object, ExplainBean explainBean, Subject subject) {
        Object object2;
        if (explainBean != null && (object2 = explainBean.getDeeplink()) != null) {
            Object object3 = com.transsion.baselib.helper.b.a;
            object2 = Uri.parse((String)object2);
            if ((object2 = ((com.transsion.baselib.helper.b)object3).g((Uri)object2)) != null) {
                int n8;
                object3 = ((Uri)object2).getQueryParameter("type");
                if (object3 == null) {
                    object3 = ((Uri)object2).getPath();
                }
                object2 = TheRouter.c((String)object3);
                object3 = ((Navigator)object2).m().keySet();
                String string2 = "keySet(...)";
                Intrinsics.g(object3, string2);
                object3 = ((Iterable)object3).iterator();
                while (true) {
                    String string3;
                    boolean bl = object3.hasNext();
                    n8 = 2;
                    String string4 = null;
                    if (!bl) break;
                    string2 = (String)object3.next();
                    Intrinsics.e(string2);
                    String string5 = "/movie/detail";
                    boolean bl2 = StringsKt.c0(string2, string5, false, n8, null);
                    if (bl2 || (n8 = (int)(StringsKt.c0(string2, string5 = "/playvideo/detail", false, n8, null) ? 1 : 0)) != 0) {
                        string4 = explainBean.getType();
                        string3 = this.z("EXP", string4, subject);
                        string4 = "ops";
                        ((Navigator)object2).K(string4, string3);
                    }
                    string3 = ((Navigator)object2).m().getString(string2);
                    ((Navigator)object2).K(string2, string3);
                }
                object = ((View)object).getContext();
                Navigator.x((Navigator)object2, (Context)object, null, n8, null);
            }
        }
    }

    public static /* synthetic */ void y(b b9, com.transsion.home.adapter.trending.adapter.a a9, Subject subject, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        b.B(b9, a9, subject, baseQuickAdapter, view, n8);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final String z(String string2, String string3, Subject subject) {
        Exception exception2;
        String string4;
        block4: {
            int n8;
            String string5;
            block3: {
                string4 = null;
                if (subject != null) {
                    try {
                        string5 = subject.getOps();
                        break block3;
                    }
                    catch (Exception exception2) {
                        break block4;
                    }
                }
                n8 = 0;
                string5 = null;
            }
            JSONObject jSONObject = string5 != null && (n8 = string5.length()) != 0 ? (subject != null && (string5 = subject.getOps()) != null ? new JSONObject(string5) : new JSONObject()) : new JSONObject();
            string5 = "rec_type";
            jSONObject.put(string5, string2);
            string2 = "label";
            jSONObject.put(string2, string3);
            return jSONObject.toString();
        }
        exception2.printStackTrace();
        if (subject == null) return string4;
        string4 = subject.getOps();
        return string4;
    }

    /*
     * Unable to fully structure code
     */
    public final void A(BaseViewHolder var1_1, Subject var2_2) {
        block11: {
            Intrinsics.h(var1_1, "helper");
            Intrinsics.h(var2_2, "item");
            var3_3 = R$id.post_title_container;
            var4_4 = (LinearLayoutCompat)var1_1.getViewOrNull(var3_3);
            var5_5 = 1;
            if (var4_4 == null) break block11;
            var6_6 = var2_2.getPostTitle();
            if (var6_6 == null || (var7_7 = var6_6.length()) == 0) ** GOTO lbl-1000
            var6_6 = var2_2.getPostTitle();
            if (var6_6 == null) ** GOTO lbl-1000
            var8_8 = 2;
            var9_9 = null;
            var10_10 = "Trailer-";
            var7_7 = (int)StringsKt.W((String)var6_6, var10_10, false, var8_8, null);
            if (var7_7 != var5_5) lbl-1000:
            // 2 sources

            {
                c.k(var4_4);
                var3_3 = R$id.tag_divider;
                var4_4 = var1_1.getViewOrNull(var3_3);
                if (var4_4 != null) {
                    c.k(var4_4);
                }
            } else lbl-1000:
            // 2 sources

            {
                c.g(var4_4);
                var3_3 = R$id.tag_divider;
                var4_4 = var1_1.getViewOrNull(var3_3);
                if (var4_4 != null) {
                    c.g(var4_4);
                }
            }
        }
        if ((var4_4 = (AppCompatTextView)var1_1.getViewOrNull(var3_3 = R$id.postTitle)) != null) {
            var6_6 = var2_2.getPostTitle();
            var4_4.setText((CharSequence)var6_6);
        }
        if ((var4_4 = (RecyclerView)var1_1.getViewOrNull(var3_3 = R$id.tag_list)) != null) {
            var6_6 = var2_2.getExplains();
            if (var6_6 != null && (var7_7 = (int)var6_6.isEmpty()) == 0) {
                c.k(var4_4);
                var1_1 = var2_2.getExplains();
                if (var1_1 != null) {
                    var11_11 = var4_4.getContext();
                    var6_6 = new FlexboxLayoutManager((Context)var11_11);
                    var8_8 = var4_4.getItemDecorationCount();
                    if (var8_8 == 0) {
                        var9_9 = var4_4.getContext();
                        var11_11 = new d((Context)var9_9);
                        var9_9 = var4_4.getContext();
                        var12_12 = R$drawable.divider_flexbox;
                        var9_9 = androidx.core.content.b.getDrawable((Context)var9_9, var12_12);
                        var11_11.i((Drawable)var9_9);
                        var4_4.addItemDecoration((RecyclerView$l)var11_11);
                    }
                    var6_6.b0(0);
                    var6_6.d0(var5_5);
                    var6_6.c0(0);
                    var4_4.setLayoutManager((RecyclerView$m)var6_6);
                    var13_13 = new com.transsion.home.adapter.trending.adapter.a((List)var1_1);
                    var1_1 = new a(this, var13_13, var2_2);
                    var13_13.w1((p6.d)var1_1);
                    var4_4.setAdapter(var13_13);
                }
            } else {
                c.g(var4_4);
                var14_14 = R$id.tag_divider;
                var1_1 = var1_1.getViewOrNull(var14_14);
                if (var1_1 != null) {
                    c.g((View)var1_1);
                }
            }
        }
    }
}

