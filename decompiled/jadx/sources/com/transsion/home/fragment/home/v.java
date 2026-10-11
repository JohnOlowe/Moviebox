package com.transsion.home.fragment.home;

import ak.k;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.blankj.utilcode.util.o;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.tn.lib.widget.R$color;
import com.transsion.mb.config.manager.ConfigBean;
import ej.f;
import hj.i;
import java.util.LinkedHashMap;
import jg.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sm.f;

/* compiled from: source */
public final class v {

    /* renamed from: b  reason: collision with root package name */
    public static final a f54307b = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    public static final int f54308c = 8;

    /* renamed from: a  reason: collision with root package name */
    private final ImageView f54309a;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public v(ImageView imageView) {
        Intrinsics.h(imageView, "ivNovelIcon");
        this.f54309a = imageView;
        b();
    }

    private final void b() {
        String str = null;
        ConfigBean d11 = f.d(f.f2508c.a(), "sa_novel_icon_config", false, 2, (Object) null);
        if (d11 != null) {
            str = d11.getValue();
        }
        if (str == null || str.length() == 0) {
            c.g(this.f54309a);
            return;
        }
        try {
            HomeNovelIconBean homeNovelIconBean = (HomeNovelIconBean) o.d(str, HomeNovelIconBean.class);
            String deeplink = homeNovelIconBean.getDeeplink();
            if (deeplink != null) {
                if (deeplink.length() != 0) {
                    String icUrl = homeNovelIconBean.getIcUrl();
                    if (icUrl != null) {
                        f.a aVar = ej.f.f61182a;
                        Context context = this.f54309a.getContext();
                        Intrinsics.g(context, "getContext(...)");
                        aVar.m(context).g(icUrl).i(R$color.transparent).d(this.f54309a);
                    }
                    c.k(this.f54309a);
                    d();
                    this.f54309a.setOnClickListener(new u(this, homeNovelIconBean));
                    return;
                }
            }
            c.g(this.f54309a);
        } catch (Throwable unused) {
            c.g(this.f54309a);
        }
    }

    /* access modifiers changed from: private */
    public static final void c(v vVar, HomeNovelIconBean homeNovelIconBean, View view) {
        vVar.e();
        k.h(homeNovelIconBean.getDeeplink(), (String) null, 1, (Object) null);
    }

    private final void d() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("module_name", RewardPlus.ICON);
        linkedHashMap.put("item_type", "novel");
        i.f61672a.D("Trending", linkedHashMap);
    }

    private final void e() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("module_name", RewardPlus.ICON);
        linkedHashMap.put("item_type", "novel");
        i.f61672a.p("Trending", linkedHashMap);
    }
}
