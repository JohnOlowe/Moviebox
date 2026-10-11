/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.share;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialogFragment;
import com.transsion.web.R$string;
import com.transsion.web.share.ImageShareDialog$1;
import com.transsion.web.share.ImageShareDialog$a;
import com.transsion.web.share.ImageShareDialog$b;
import com.transsion.web.share.ImageShareDialog$c;
import com.transsion.web.share.a;
import com.transsion.web.share.b;
import com.transsion.web.share.c;
import com.transsion.web.share.d;
import hj.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kr.p;

public final class ImageShareDialog
extends BaseDialogFragment {
    public static final ImageShareDialog$a f;
    private Uri e;

    static {
        ImageShareDialog$a imageShareDialog$a;
        f = imageShareDialog$a = new ImageShareDialog$a(null);
    }

    public ImageShareDialog() {
        ImageShareDialog$1 imageShareDialog$1 = ImageShareDialog$1.INSTANCE;
        super(imageShareDialog$1);
    }

    public static /* synthetic */ void i0(List list2, ImageShareDialog imageShareDialog, ImageShareDialog$b imageShareDialog$b, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ImageShareDialog.p0(list2, imageShareDialog, imageShareDialog$b, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit j0(ImageShareDialog imageShareDialog, String string2, boolean bl) {
        return ImageShareDialog.s0(imageShareDialog, string2, bl);
    }

    public static /* synthetic */ void k0(ImageShareDialog imageShareDialog, View view) {
        ImageShareDialog.o0(imageShareDialog, view);
    }

    public static /* synthetic */ Unit l0(ImageShareDialog imageShareDialog, String string2, boolean bl) {
        return ImageShareDialog.r0(imageShareDialog, string2, bl);
    }

    private final String m0(String object, String string2) {
        boolean bl;
        Context context;
        Object object2;
        boolean bl2;
        if (object != null && (bl2 = ((com.transsion.baseui.util.a)(object2 = com.transsion.baseui.util.a.a)).c(context = this.getContext(), (String)object))) {
            return object;
        }
        if (string2 != null && (bl = ((com.transsion.baseui.util.a)(object = com.transsion.baseui.util.a.a)).c((Context)(object2 = this.getContext()), string2))) {
            return string2;
        }
        return null;
    }

    private final List n0() {
        ImageShareDialog$c imageShareDialog$c;
        ArrayList<ImageShareDialog$c> arrayList = new ArrayList<ImageShareDialog$c>();
        int n8 = R$mipmap.player_ic_whatsapp;
        int n9 = R$string.whatsapp;
        ImageShareDialog$c imageShareDialog$c2 = imageShareDialog$c;
        imageShareDialog$c = new ImageShareDialog$c(n8, n9, "whatsup", "com.whatsapp", null, 16, null);
        arrayList.add(imageShareDialog$c);
        int n10 = R$mipmap.player_ic_telegram;
        int n11 = R$string.telegram;
        imageShareDialog$c2 = new ImageShareDialog$c(n10, n11, "Telegram", "org.telegram.messenger", "org.telegram.messenger.web");
        arrayList.add(imageShareDialog$c2);
        return arrayList;
    }

    private static final void o0(ImageShareDialog imageShareDialog, View view) {
        imageShareDialog.dismiss();
    }

    private static final void p0(List object, ImageShareDialog imageShareDialog, ImageShareDialog$b object2, BaseQuickAdapter hashMap, View object3, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(hashMap, string2);
        Intrinsics.h(object3, string2);
        object = (ImageShareDialog$c)object.get(n8);
        hashMap = ((ImageShareDialog$c)object).d();
        object3 = ((ImageShareDialog$c)object).b();
        imageShareDialog.q0((String)((Object)hashMap), (String)object3);
        hashMap = new HashMap<String, Object>();
        object2 = ((BaseQuickAdapter)object2).getContext();
        int n9 = ((ImageShareDialog$c)object).a();
        object = ((Context)object2).getString(n9);
        hashMap.put("module_name", object);
        object = i.a;
        object2 = ((i)object).i();
        hashMap.put("source", object2);
        ((i)object).p("web_share_panel", hashMap);
        imageShareDialog.dismiss();
    }

    private final void q0(String object, String string2) {
        string2 = this.m0((String)object, string2);
        Object object2 = "org.telegram.messenger";
        boolean bl = Intrinsics.c(object, object2);
        Object object3 = "requireActivity(...)";
        if (bl) {
            object = p.a;
            object2 = this.requireActivity();
            Intrinsics.g(object2, (String)object3);
            object3 = this.e;
            c c9 = new c(this, string2);
            ((p)object).b((Activity)object2, (Uri)object3, c9);
        } else {
            object2 = "com.whatsapp";
            boolean bl2 = Intrinsics.c(object, object2);
            if (bl2) {
                object = p.a;
                object2 = this.requireActivity();
                Intrinsics.g(object2, (String)object3);
                object3 = this.e;
                d d9 = new d(this, string2);
                ((p)object).a((Activity)object2, string2, (Uri)object3, d9);
            }
        }
    }

    private static final Unit r0(ImageShareDialog imageShareDialog, String string2, boolean bl) {
        imageShareDialog.t0(bl, string2);
        return Unit.a;
    }

    private static final Unit s0(ImageShareDialog imageShareDialog, String string2, boolean bl) {
        imageShareDialog.t0(bl, string2);
        return Unit.a;
    }

    private final void t0(boolean bl, String string2) {
        if (!bl) {
            if (string2 != null && (bl = string2.length())) {
                h h9 = h.a;
                int n8 = R$string.share_failed_tips;
                h9.k(n8);
            } else {
                h h10 = h.a;
                int n9 = R$string.web_app_not_exist;
                h10.k(n9);
            }
        }
    }

    public void c0() {
    }

    public void initView() {
        Object object;
        Object object2 = this.getArguments();
        if (object2 != null) {
            object = "imageUrl";
            object2 = (Uri)((Bundle)object2).getParcelable((String)object);
        } else {
            object2 = null;
        }
        this.e = object2;
        object2 = ((ux.b)this.getMViewBinding()).c;
        Intrinsics.g(object2, "ivShare");
        object = this.e;
        yp.a.a((ImageView)object2, (Uri)object, 4.0f);
        object2 = ((ux.b)this.getMViewBinding()).b;
        object = new a(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object);
        object2 = ((ux.b)this.getMViewBinding()).d;
        int n8 = a0.a(16.0f);
        object = new ig.d(n8);
        ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object);
        Object object3 = ((View)object2).getContext();
        object = new LinearLayoutManager((Context)object3, 0, false);
        ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
        object = this.n0();
        object3 = new ImageShareDialog$b();
        ((BaseQuickAdapter)object3).q1((List)object);
        b b9 = new b((List)object, this, (ImageShareDialog$b)object3);
        ((BaseQuickAdapter)object3).w1(b9);
        ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object3);
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("share_panel", false, 2, null);
        return b9;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
    }

    public void onStart() {
        super.onStart();
        Object object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            int n8;
            WindowManager.LayoutParams layoutParams = ((Window)object).getAttributes();
            layoutParams.height = n8 = a0.a(287.0f);
            layoutParams.width = -1;
            n8 = 80;
            ((Window)object).setGravity(n8);
            Dialog dialog = this.getDialog();
            if (dialog != null) {
                boolean bl = this.Z();
                dialog.setCanceledOnTouchOutside(bl);
            }
            ((Window)object).setAttributes(layoutParams);
        }
    }
}

