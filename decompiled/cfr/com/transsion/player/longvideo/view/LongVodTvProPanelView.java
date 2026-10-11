/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.view;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.player.longvideo.R$drawable;
import com.transsion.player.longvideo.R$id;
import com.transsion.player.longvideo.R$layout;
import com.transsion.player.longvideo.view.LongVodTvProPanelView$a;
import com.transsion.web.fragment.WebFragmentV2;
import jo.a;
import jo.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class LongVodTvProPanelView
extends ConstraintLayout {
    public static final LongVodTvProPanelView$a Companion;
    private final View a;
    private final View b;
    private FragmentManager c;
    private String d;
    private Function0 e;

    static {
        LongVodTvProPanelView$a longVodTvProPanelView$a;
        Companion = longVodTvProPanelView$a = new LongVodTvProPanelView$a(null);
    }

    public LongVodTvProPanelView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public LongVodTvProPanelView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public LongVodTvProPanelView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        int n9 = R$drawable.long_vod_tv_pro_panel_bg;
        this.setBackgroundResource(n9);
        object = LayoutInflater.from((Context)object);
        n9 = R$layout.long_vod_tv_pro_panel_content;
        ((LayoutInflater)object).inflate(n9, (ViewGroup)this, true);
        int n10 = R$id.tvProWebContainer;
        object = this.findViewById(n10);
        object2 = "findViewById(...)";
        Intrinsics.g(object, (String)object2);
        this.a = object;
        n10 = R$id.tvProScanPrompt;
        object = this.findViewById(n10);
        Intrinsics.g(object, (String)object2);
        this.b = object;
        n10 = R$id.ivTvProClose;
        object = this.findViewById(n10);
        object2 = new a(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = new b(this);
        n9 = R$id.tvProScanButtonBackground;
        ((View)this.findViewById(n9)).setOnClickListener((View.OnClickListener)object);
        n9 = R$id.tvProScanButton;
        ((View)this.findViewById(n9)).setOnClickListener((View.OnClickListener)object);
    }

    public /* synthetic */ LongVodTvProPanelView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ void h(LongVodTvProPanelView longVodTvProPanelView, View view) {
        LongVodTvProPanelView.j(longVodTvProPanelView, view);
    }

    public static /* synthetic */ void i(LongVodTvProPanelView longVodTvProPanelView, View view) {
        LongVodTvProPanelView.k(longVodTvProPanelView, view);
    }

    private static final void j(LongVodTvProPanelView object, View view) {
        object = ((LongVodTvProPanelView)object).e;
        if (object != null) {
            object.invoke();
        }
    }

    private static final void k(LongVodTvProPanelView longVodTvProPanelView, View view) {
        longVodTvProPanelView.m();
    }

    private final String l(String object, String string2) {
        boolean bl = StringsKt.q0((CharSequence)(object = ((Object)StringsKt.n1((CharSequence)object)).toString()));
        if (bl) {
            return "";
        }
        if (string2 != null && !(bl = StringsKt.q0(string2))) {
            object = Uri.parse((String)object).buildUpon();
            String string3 = "pageFrom";
            object = ((Uri.Builder)object).appendQueryParameter(string3, string2).build().toString();
            string2 = "toString(...)";
            Intrinsics.g(object, string2);
        }
        return object;
    }

    private final void m() {
        Navigator navigator = TheRouter.c("/profile/qr_code");
        Context context = this.getContext();
        Navigator.x(navigator, context, null, 2, null);
    }

    private final void n() {
        View view = this.b;
        LongVodTvProPanelView$a longVodTvProPanelView$a = Companion;
        int n8 = LongVodTvProPanelView$a.b(longVodTvProPanelView$a);
        if (n8 != 0) {
            n8 = 0;
            longVodTvProPanelView$a = null;
        } else {
            n8 = 8;
        }
        view.setVisibility(n8);
    }

    public final void bind(FragmentManager object, String string2, Function0 object2) {
        Intrinsics.h(object, "fragmentManager");
        Intrinsics.h(object2, "onClose");
        this.destroyWebFragment();
        this.c = object;
        this.e = object2;
        this.n();
        object2 = this.a;
        int n8 = View.generateViewId();
        ((View)object2).setId(n8);
        int n9 = this.hashCode();
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("LongVodTvProWeb_");
        ((StringBuilder)object3).append(n9);
        this.d = object2 = ((StringBuilder)object3).toString();
        object3 = WebFragmentV2.A.b();
        Bundle bundle = new Bundle();
        String string3 = LongVodTvProPanelView$a.a(Companion);
        string3 = this.l(string3, string2);
        bundle.putString("url", string3);
        boolean bl = true;
        bundle.putBoolean("tool_bar_hidden", bl);
        bundle.putBoolean("tool_status_bar_hidden", bl);
        bundle.putBoolean("load_url_only", bl);
        bundle.putBoolean("embedded_full_width_web", bl);
        bundle.putString("page_from", string2);
        ((Fragment)object3).setArguments(bundle);
        object = ((FragmentManager)object).p();
        int n10 = this.a.getId();
        ((w)object).t(n10, (Fragment)object3, (String)object2).j();
    }

    public final void destroyWebFragment() {
        Object object = this.c;
        Object object2 = this.d;
        if (object != null && object2 != null && (object2 = ((FragmentManager)object).k0((String)object2)) != null) {
            object = ((FragmentManager)object).p().r((Fragment)object2);
            ((w)object).j();
        }
        this.d = null;
        this.c = null;
    }

    protected void onDetachedFromWindow() {
        this.destroyWebFragment();
        this.e = null;
        super.onDetachedFromWindow();
    }
}

