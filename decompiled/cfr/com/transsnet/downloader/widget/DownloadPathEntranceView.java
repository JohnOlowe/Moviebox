/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.constraintlayout.widget.Group;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.i;
import com.noober.background.drawable.DrawableCreator$Builder;
import com.noober.background.view.BLConstraintLayout;
import com.transsnet.downloader.R$color;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.widget.q;
import com.transsnet.downloader.widget.r;
import java.io.File;
import jg.c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;
import oh.b;
import py.x0;

public final class DownloadPathEntranceView
extends BLConstraintLayout {
    private final String a;
    private final x0 b;
    private final String c;
    private final int d;
    private Function1 e;
    private Function1 f;

    public DownloadPathEntranceView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public DownloadPathEntranceView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public DownloadPathEntranceView(Context object, AttributeSet object2, int n8) {
        int n9;
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        this.a = "DownloadPathEntranceView";
        object2 = Utils.a();
        n8 = R$string.available;
        object2 = ((Context)object2).getString(n8);
        Intrinsics.g(object2, "getString(...)");
        this.c = object2;
        this.d = n9 = a0.a(16.0f);
        n9 = R$layout.layout_download_re_path_entrance;
        View.inflate((Context)object, n9, this);
        object = x0.a(this);
        Intrinsics.g(object, "bind(...)");
        this.b = object;
        this.j();
    }

    public static /* synthetic */ void h(DownloadPathEntranceView downloadPathEntranceView, View view) {
        DownloadPathEntranceView.l(downloadPathEntranceView, view);
    }

    public static /* synthetic */ void i(DownloadPathEntranceView downloadPathEntranceView, View view) {
        DownloadPathEntranceView.k(downloadPathEntranceView, view);
    }

    private final void j() {
        float f9;
        int n8;
        float f10;
        int n9;
        Object object;
        block3: {
            block2: {
                object = this.getLayoutParams();
                if (object == null) break block2;
                object = this.getLayoutParams();
                String string2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
                Intrinsics.f(object, string2);
                object = (ConstraintLayout$b)object;
                if (object != null) break block3;
            }
            n9 = -1;
            f10 = 0.0f / 0.0f;
            n8 = -2;
            f9 = 0.0f / 0.0f;
            object = new ConstraintLayout$b(n9, n8);
        }
        n9 = this.d;
        ((ViewGroup.MarginLayoutParams)object).setMarginStart(n9);
        n9 = this.d;
        ((ViewGroup.MarginLayoutParams)object).setMarginEnd(n9);
        this.setLayoutParams((ViewGroup.LayoutParams)object);
        object = new DrawableCreator$Builder();
        f10 = 8.0f;
        f9 = a0.a(f10);
        object = ((DrawableCreator$Builder)object).setCornersRadius(f9);
        Object object2 = this.getContext().getResources();
        int n10 = R$color.download_module_1;
        n8 = ((Resources)object2).getColor(n10);
        object = ((DrawableCreator$Builder)object).setSolidColor(n8).build();
        this.setBackground((Drawable)object);
        this.onPermissionRefresh();
        object = this.b.i;
        object2 = new q(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.b.g;
        object2 = new r(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.b.b;
        Intrinsics.g(object, "clPermission");
        f10 = i.e(f10);
        com.transsion.baseui.util.q.c((View)object, f10);
    }

    private static final void k(DownloadPathEntranceView object, View view) {
        object = ((DownloadPathEntranceView)object).f;
        if (object != null) {
            Intrinsics.e(view);
            object.invoke(view);
        }
    }

    private static final void l(DownloadPathEntranceView object, View view) {
        float f9;
        TextView textView = ((DownloadPathEntranceView)object).b.g;
        float f10 = textView.getAlpha();
        float f11 = f10 - (f9 = 1.0f);
        float f12 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
        if (f12 == false && (object = ((DownloadPathEntranceView)object).e) != null) {
            Intrinsics.e(view);
            object.invoke(view);
        }
    }

    public final void onPermissionDenied() {
        this.b.g.setAlpha(0.4f);
        Group group = this.b.c;
        Intrinsics.g(group, "groupPermission");
        jg.c.k(group);
    }

    public final void onPermissionGranted() {
        Object object = lg.a.a;
        String string2 = this.a;
        a$a.f((a$a)object, string2, "onPermissionGranted", false, 4, null);
        object = this.b.c;
        Intrinsics.g(object, "groupPermission");
        jg.c.g((View)object);
        this.b.g.setAlpha(1.0f);
    }

    public final void onPermissionRefresh() {
        DownloadUtil downloadUtil = DownloadUtil.a;
        boolean bl = downloadUtil.D();
        if (!bl) {
            this.onPermissionDenied();
        } else {
            this.onPermissionGranted();
        }
    }

    public final void setChangeClickCallback(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.e = function1;
    }

    public final void setPermissionClickCallback(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.f = function1;
    }

    public final void updatePathName(String object, long l8) {
        Intrinsics.h(object, "pathName");
        Object object2 = Utils.a();
        int n8 = R$string.sdcard_name;
        object2 = ((Context)object2).getString(n8);
        Intrinsics.g(object2, "getString(...)");
        n8 = 0;
        CharSequence charSequence = null;
        Object object3 = null;
        int n9 = 2;
        boolean bl = StringsKt.c0((CharSequence)object, (CharSequence)object2, false, n9, null);
        if (bl) {
            object2 = File.separator;
            charSequence = lj.b.a.f();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object);
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append((String)charSequence);
            object = ((StringBuilder)object3).toString();
        }
        object2 = this.b.h;
        charSequence = new StringBuilder();
        object3 = this.getContext();
        int n10 = R$string.download_path_title_prefix;
        object3 = ((Context)object3).getString(n10);
        ((StringBuilder)charSequence).append((String)object3);
        object3 = " ";
        ((StringBuilder)charSequence).append((String)object3);
        ((StringBuilder)charSequence).append((String)object);
        object = ((StringBuilder)charSequence).toString();
        ((TextView)object2).setText((CharSequence)object);
        object = this.b.f;
        object2 = new StringBuilder();
        long l9 = 0L;
        n8 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        String string2 = n8 <= 0 ? "0Mb" : oh.b.a(l8, n9);
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append((String)object3);
        string2 = this.c;
        ((StringBuilder)object2).append(string2);
        string2 = ((StringBuilder)object2).toString();
        ((TextView)object).setText(string2);
        object = ((Context)Utils.a()).getResources();
        int n11 = n8 <= 0 ? com.tn.lib.widget.R$color.error_50 : com.tn.lib.widget.R$color.text_02;
        int n12 = ((Resources)object).getColor(n11);
        this.b.f.setTextColor(n12);
    }
}

