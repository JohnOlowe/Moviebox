/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.share;

import android.app.Dialog;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.bottomsheet.c;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.a;
import com.transsion.baseui.util.q;
import com.transsion.web.R$id;
import com.transsion.web.R$layout;
import com.transsion.web.R$string;
import com.transsion.web.share.WebShareDialog$a;
import com.transsion.web.share.WebShareDialog$b;
import com.transsion.web.share.WebShareDialog$c;
import com.transsion.web.share.e;
import com.transsion.web.share.f;
import hj.b;
import hj.i;
import ig.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

public final class WebShareDialog
extends BaseDialog {
    public static final WebShareDialog$a g;
    private String c;
    private String d = "web_share_panel";
    private boolean e = true;
    private Function3 f;

    static {
        WebShareDialog$a webShareDialog$a;
        g = webShareDialog$a = new WebShareDialog$a(null);
    }

    public static /* synthetic */ void n0(List list2, WebShareDialog webShareDialog, WebShareDialog$b webShareDialog$b, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        WebShareDialog.q0(list2, webShareDialog, webShareDialog$b, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void o0(WebShareDialog webShareDialog, View view) {
        WebShareDialog.p0(webShareDialog, view);
    }

    private static final void p0(WebShareDialog webShareDialog, View view) {
        webShareDialog.dismiss();
    }

    private static final void q0(List object, WebShareDialog webShareDialog, WebShareDialog$b object2, BaseQuickAdapter hashMap, View object3, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(hashMap, string2);
        Intrinsics.h(object3, string2);
        object = (WebShareDialog$c)object.get(n8);
        hashMap = webShareDialog.f;
        if (hashMap != null) {
            object3 = ((WebShareDialog$c)object).d();
            String string3 = ((WebShareDialog$c)object).b();
            string2 = ((WebShareDialog$c)object).e();
            hashMap.invoke(object3, string3, string2);
        }
        hashMap = new HashMap<Object, Object>();
        object2 = ((BaseQuickAdapter)object2).getContext();
        int n9 = ((WebShareDialog$c)object).a();
        object = ((Context)object2).getString(n9);
        object2 = "module_name";
        hashMap.put(object2, object);
        object = webShareDialog.c;
        if (object == null) {
            object = "";
        }
        hashMap.put("source", object);
        object2 = webShareDialog.d;
        hashMap.put("dialog_name", object2);
        i.a.p("MbShareDialog", hashMap);
        webShareDialog.dismiss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
    }

    public Dialog onCreateDialog(Bundle object) {
        object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        c c9 = new c((Context)object);
        Window window = c9.getWindow();
        if (window != null) {
            int n8;
            window.setGravity(80);
            float f9 = 0.5f;
            window.setDimAmount(f9);
            WindowManager.LayoutParams layoutParams = window.getAttributes();
            if (layoutParams == null) {
                layoutParams = new WindowManager.LayoutParams();
            }
            a a9 = a.a;
            layoutParams.width = n8 = a9.b((Context)object);
            layoutParams.height = -2;
            n8 = 0;
            object = null;
            window.setBackgroundDrawable(null);
            window.setAttributes(layoutParams);
        }
        return c9;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.h(layoutInflater, "inflater");
        int n8 = R$layout.dialog_share;
        return layoutInflater.inflate(n8, viewGroup, false);
    }

    public void onViewCreated(View hashMap, Bundle arrayList) {
        float f9;
        String string2;
        String string3;
        int n8;
        int n9;
        int n10;
        int n11;
        int n12;
        Object object;
        Object object2 = "view";
        Intrinsics.h(hashMap, (String)object2);
        super.onViewCreated((View)((Object)hashMap), (Bundle)((Object)arrayList));
        arrayList = this.getArguments();
        if (arrayList != null) {
            object2 = "json";
            arrayList = ((BaseBundle)((Object)arrayList)).getString((String)object2);
        } else {
            arrayList = null;
        }
        int n13 = TextUtils.isEmpty((CharSequence)((Object)arrayList));
        if (n13 != 0) {
            arrayList = "{}";
        }
        object2 = new JSONObject((String)((Object)arrayList));
        arrayList = ((JSONObject)object2).optString("title");
        Object object3 = ((JSONObject)object2).optString("H5Source");
        this.c = object3;
        object3 = this.getLogViewConfig();
        if (object3 != null && (object3 = ((b)object3).g()) != null) {
            object = this.c;
            if (object == null) {
                object = "";
            }
            String string4 = "source";
            object3.put(string4, object);
        }
        if ((n12 = this.e) == 0 && (object3 = ((View)((Object)hashMap)).findViewById(n12 = R$id.ll_title)) != null) {
            n11 = 8;
            ((View)object3).setVisibility(n11);
        }
        if ((object3 = (TextView)((View)((Object)hashMap)).findViewById(n12 = R$id.tv_title)) != null) {
            ((TextView)object3).setText((CharSequence)((Object)arrayList));
        }
        arrayList = new ArrayList<Object>();
        object3 = "WhatsApp";
        String string5 = ((JSONObject)object2).optString((String)object3);
        Intrinsics.e(string5);
        n12 = string5.length();
        if (n12 > 0) {
            n10 = R$mipmap.player_ic_whatsapp;
            n9 = R$string.whatsapp;
            n8 = 16;
            string3 = "com.whatsapp";
            string2 = null;
            object = object3;
            object3 = new WebShareDialog$c(n10, n9, string5, string3, null, n8, null);
            arrayList.add(object3);
        }
        object3 = "Telegram";
        string5 = ((JSONObject)object2).optString((String)object3);
        Intrinsics.e(string5);
        n12 = string5.length();
        if (n12 > 0) {
            n10 = R$mipmap.player_ic_telegram;
            n9 = R$string.telegram;
            string3 = "org.telegram.messenger";
            string2 = "org.telegram.messenger.web";
            object = object3;
            object3 = new WebShareDialog$c(n10, n9, string5, string3, string2);
            arrayList.add(object3);
        }
        object3 = "CopyLink";
        string5 = ((JSONObject)object2).optString((String)object3);
        Intrinsics.e(string5);
        n13 = string5.length();
        if (n13 > 0) {
            n10 = R$mipmap.player_ic_copy_link;
            n9 = R$string.copy_link;
            n8 = 16;
            string3 = "";
            string2 = null;
            object = object2;
            object2 = new WebShareDialog$c(n10, n9, string5, string3, null, n8, null);
            arrayList.add(object2);
        }
        if ((object2 = ((View)((Object)hashMap)).findViewById(n13 = R$id.ll_title)) != null) {
            n12 = com.blankj.utilcode.util.i.e(6.0f);
            f9 = n12;
            q.c((View)object2, f9);
        }
        if ((object2 = ((View)((Object)hashMap)).findViewById(n13 = R$id.iv_close)) != null) {
            object3 = new e(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
        }
        if ((hashMap = (RecyclerView)((View)((Object)hashMap)).findViewById(n13 = R$id.share_list)) != null) {
            f9 = 16.0f;
            n12 = a0.a(f9);
            object2 = new d(n12);
            ((RecyclerView)((Object)hashMap)).addItemDecoration((RecyclerView$l)object2);
            object3 = ((View)((Object)hashMap)).getContext();
            n11 = 0;
            object = null;
            object2 = new LinearLayoutManager((Context)object3, 0, false);
            ((RecyclerView)((Object)hashMap)).setLayoutManager((RecyclerView$m)object2);
            object2 = new WebShareDialog$b();
            ((BaseQuickAdapter)object2).q1(arrayList);
            object3 = new f(arrayList, this, (WebShareDialog$b)object2);
            ((BaseQuickAdapter)object2).w1((p6.d)object3);
            ((RecyclerView)((Object)hashMap)).setAdapter((RecyclerView$Adapter)object2);
        }
        hashMap = new HashMap<String, Object>();
        object2 = this.d;
        hashMap.put("dialog_name", object2);
        i.a.r("MbShareDialog", hashMap);
    }

    public final void r0(Function3 function3) {
        this.f = function3;
    }

    public final void s0(String string2) {
        Intrinsics.h(string2, "name");
        this.d = string2;
    }

    public final void t0(boolean bl) {
        this.e = bl;
    }
}

