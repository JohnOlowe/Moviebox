/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import ak.k;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.blankj.utilcode.util.o;
import com.tn.lib.widget.R$color;
import com.transsion.home.fragment.home.HomeNovelIconBean;
import com.transsion.home.fragment.home.u;
import com.transsion.home.fragment.home.v$a;
import com.transsion.mb.config.manager.ConfigBean;
import ej.f$a;
import ej.f$b;
import hj.i;
import java.util.LinkedHashMap;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import sm.f;

public final class v {
    public static final v$a b;
    public static final int c;
    private final ImageView a;

    static {
        v$a v$a;
        b = v$a = new v$a(null);
        c = 8;
    }

    public v(ImageView imageView) {
        Intrinsics.h(imageView, "ivNovelIcon");
        this.a = imageView;
        this.b();
    }

    public static /* synthetic */ void a(v v8, HomeNovelIconBean homeNovelIconBean, View view) {
        v.c(v8, homeNovelIconBean, view);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void b() {
        int n8;
        Object object = f.c.a();
        Object object2 = "sa_novel_icon_config";
        int n9 = 0;
        Object object3 = null;
        int n10 = 2;
        String string2 = null;
        if ((object = f.d((f)object, (String)object2, false, n10, null)) != null) {
            string2 = ((ConfigBean)object).getValue();
        }
        if (string2 != null && (n8 = string2.length()) != 0) {
            object = HomeNovelIconBean.class;
            try {
                int n11;
                object = o.d(string2, object);
                object = (HomeNovelIconBean)object;
                object2 = ((HomeNovelIconBean)object).getDeeplink();
                if (object2 != null && (n11 = object2.length()) != 0) {
                    object2 = ((HomeNovelIconBean)object).getIcUrl();
                    if (object2 != null) {
                        object3 = ej.f.a;
                        Object object4 = this.a;
                        object4 = ((View)object4).getContext();
                        string2 = "getContext(...)";
                        Intrinsics.g(object4, string2);
                        object3 = ((f$a)object3).m((Context)object4);
                        object2 = ((f$b)object3).g((String)object2);
                        n9 = R$color.transparent;
                        object2 = ((f$b)object2).i(n9);
                        object3 = this.a;
                        ((f$b)object2).d((ImageView)object3);
                    }
                    object2 = this.a;
                    jg.c.k((View)object2);
                    this.d();
                    object2 = this.a;
                    object3 = new u(this, (HomeNovelIconBean)object);
                    ((View)object2).setOnClickListener((View.OnClickListener)object3);
                    return;
                }
                object = this.a;
                jg.c.g((View)object);
                return;
            }
            catch (Throwable throwable) {
                object = this.a;
                jg.c.g((View)object);
            }
            return;
        }
        jg.c.g(this.a);
    }

    private static final void c(v v8, HomeNovelIconBean homeNovelIconBean, View view) {
        v8.e();
        k.h(homeNovelIconBean.getDeeplink(), null, 1, null);
    }

    private final void d() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("module_name", "icon");
        linkedHashMap.put("item_type", "novel");
        i.a.D("Trending", linkedHashMap);
    }

    private final void e() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("module_name", "icon");
        linkedHashMap.put("item_type", "novel");
        i.a.p("Trending", linkedHashMap);
    }
}

