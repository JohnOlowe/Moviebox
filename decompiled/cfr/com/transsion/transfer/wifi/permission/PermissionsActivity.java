/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.permission;

import ak.x;
import android.content.Intent;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import androidx.activity.OnBackPressedDispatcher;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.transfer.R$string;
import com.transsion.transfer.wifi.bean.PermissionState;
import com.transsion.transfer.wifi.permission.PermissionsActivity$a;
import com.transsion.transfer.wifi.permission.PermissionsActivity$b;
import com.transsion.transfer.wifi.permission.PermissionsBean;
import com.transsion.transfer.wifi.permission.a;
import com.transsion.transfer.wifi.permission.c;
import com.transsion.transfer.wifi.permission.d;
import com.transsion.transfer.wifi.util.WifiUtils;
import com.transsion.transfer.wifi.util.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class PermissionsActivity
extends BaseNewActivity {
    private List i;
    private c j;
    private String k;

    public PermissionsActivity() {
        ArrayList arrayList;
        this.i = arrayList = new ArrayList();
        this.k = "";
    }

    public static /* synthetic */ void F0(PermissionsActivity permissionsActivity, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        PermissionsActivity.K0(permissionsActivity, baseQuickAdapter, view, n8);
    }

    public static final /* synthetic */ List G0(PermissionsActivity permissionsActivity) {
        return permissionsActivity.i;
    }

    private final void I0() {
        this.setResult(-1);
        this.finish();
    }

    private final void J0() {
        Object object = ((gv.a)this.getMViewBinding()).c;
        Object object2 = new NpaLinearLayoutManager(this);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        object2 = new PermissionsActivity$a((RecyclerView)object);
        ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
        object = new c();
        object2 = new a(this);
        ((BaseQuickAdapter)object).w1((p6.d)object2);
        this.j = object;
        object = ((gv.a)this.getMViewBinding()).c;
        object2 = this.j;
        ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
    }

    private static final void K0(PermissionsActivity permissionsActivity, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "<unused var>";
        Intrinsics.h(view, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl = object instanceof PermissionsBean;
        if (bl) {
            object = (PermissionsBean)object;
            permissionsActivity.L0((PermissionsBean)object);
        }
    }

    private final void L0(PermissionsBean object) {
        Object object2;
        Object object3;
        Object object4 = ((PermissionsBean)object).getState();
        if (object4 == (object3 = PermissionState.PERMISSION_REQUEST)) {
            return;
        }
        object4 = ((PermissionsBean)object).getState();
        if (object4 == (object2 = PermissionState.PERMISSION_GRANTED)) {
            return;
        }
        object4 = kv.c.a;
        object2 = this.getIntent();
        object2 = object2 != null ? ((Intent)object2).getAction() : null;
        String string2 = ((PermissionsBean)object).getPermission();
        ((kv.c)object4).l((String)object2, string2, (PermissionState)((Object)object3));
        this.k = object4 = ((PermissionsBean)object).getPermission();
        object4 = ((PermissionsBean)object).getPermission();
        object3 = "mb.permission.WIFI";
        boolean bl = TextUtils.equals((CharSequence)object3, (CharSequence)object4);
        if (!bl && (bl = ActivityCompat.j(this, (String)(object4 = ((PermissionsBean)object).getPermission())))) {
            object = g.a;
            object4 = this.getClassTag();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object4);
            ((StringBuilder)object3).append(" --> itemClick() --> \u5982\u679c\u662f\u4e0d\u518d\u8be2\u95ee\uff0c\u90a3\u5c31\u76f4\u63a5\u8df3\u8f6c\u5230\u8bbe\u7f6e\u9875\u9762");
            object4 = ((StringBuilder)object3).toString();
            g.h((g)object, (String)object4, false, 2, null);
            d.a.h(this);
            return;
        }
        object4 = ((PermissionsBean)object).getPermission();
        boolean n8 = Intrinsics.c(object4, object3);
        if (n8) {
            object = WifiUtils.a;
            ((WifiUtils)object).w(this);
        } else {
            object3 = "android.permission.WRITE_SETTINGS";
            bl = Intrinsics.c(object4, object3);
            if (bl) {
                object = WifiUtils.a;
                ((WifiUtils)object).v(this);
            } else {
                object4 = d.a;
                object3 = ((PermissionsBean)object).getPermission();
                boolean bl2 = ((d)object4).f((String)object3);
                if (!bl2) {
                    object = ((PermissionsBean)object).getPermission();
                    int n9 = 101;
                    ((d)object4).i(this, (String)object, n9);
                }
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void M0() {
        block10: {
            block9: {
                var1_1 /* !! */  = this.getIntent();
                var2_2 = false;
                var3_3 = null;
                if (var1_1 /* !! */  != null) {
                    var1_1 /* !! */  = var1_1 /* !! */ .getAction();
                } else {
                    var4_4 = false;
                    var1_1 /* !! */  = null;
                }
                if (var1_1 /* !! */  == null) ** GOTO lbl-1000
                var5_5 = var1_1 /* !! */ .hashCode();
                if (var5_5 == (var6_6 = -726963349)) break block9;
                var6_6 = -616897536;
                if (var5_5 != var6_6 || !(var4_4 = var1_1 /* !! */ .equals(var7_7 /* !! */  = "com.transsion.transfer.wifi.util.send"))) ** GOTO lbl-1000
                var1_1 /* !! */  = d.a.e();
                break block10;
            }
            var7_7 /* !! */  = "com.transsion.transfer.wifi.util.receive";
            var4_4 = var1_1 /* !! */ .equals(var7_7 /* !! */ );
            if (var4_4) {
                var1_1 /* !! */  = d.a.c();
            } else lbl-1000:
            // 3 sources

            {
                var1_1 /* !! */  = new ArrayList();
            }
        }
        this.i = var1_1 /* !! */ ;
        var1_1 /* !! */  = this.k;
        var4_4 = TextUtils.isEmpty((CharSequence)var1_1 /* !! */ );
        if (!var4_4) {
            var1_1 /* !! */  = d.a;
            var7_7 /* !! */  = this.k;
            var4_4 = var1_1 /* !! */ .f((String)var7_7 /* !! */ );
            var1_1 /* !! */  = var4_4 != false ? PermissionState.PERMISSION_GRANTED : PermissionState.PERMISSION_DENIED;
            var7_7 /* !! */  = kv.c.a;
            var8_8 /* !! */  = this.getIntent();
            if (var8_8 /* !! */  != null) {
                var3_3 = var8_8 /* !! */ .getAction();
            }
            var8_8 /* !! */  = this.k;
            var7_7 /* !! */ .l((String)var3_3, (String)var8_8 /* !! */ , (PermissionState)var1_1 /* !! */ );
            this.k = var1_1 /* !! */  = "";
        }
        if ((var1_1 /* !! */  = this.j) != null) {
            var3_3 = this.i;
            var1_1 /* !! */ .n1((Collection)var3_3);
        }
        var1_1 /* !! */  = ((Iterable)this.i).iterator();
        var2_2 = true;
        while ((var5_5 = (int)var1_1 /* !! */ .hasNext()) != 0) {
            var7_7 /* !! */  = ((PermissionsBean)var1_1 /* !! */ .next()).getState();
            if (var7_7 /* !! */  != (var8_8 /* !! */  = PermissionState.PERMISSION_DENIED)) continue;
            var2_2 = false;
            var3_3 = null;
        }
        if (var2_2) {
            this.I0();
        }
    }

    public gv.a H0() {
        gv.a a9 = gv.a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public String i0() {
        return "";
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void n0() {
    }

    public void o0() {
        TitleLayout titleLayout = ((gv.a)this.getMViewBinding()).d;
        Object object = this.getResources();
        int n8 = R$string.transfer_wifi_preparations;
        object = ((Resources)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        titleLayout.setTitleText((String)object);
        this.J0();
    }

    protected void onDestroy() {
        super.onDestroy();
        kv.c c9 = kv.c.a;
        Object object = this.getIntent();
        object = object != null ? ((Intent)object).getAction() : null;
        c9.m((String)object);
    }

    public void onRequestPermissionsResult(int n8, String[] stringArray, int[] object) {
        Intrinsics.h(stringArray, "permissions");
        String string2 = "grantResults";
        Intrinsics.h(object, string2);
        super.onRequestPermissionsResult(n8, stringArray, (int[])object);
        int n9 = 101;
        if (n8 == n9) {
            d d9;
            n8 = ((int[])object).length;
            n9 = 0;
            stringArray = null;
            if (n8 == 0) {
                n8 = 1;
            } else {
                n8 = 0;
                d9 = null;
            }
            if (n8 == 0 && (n8 = object[0]) == 0) {
                d9 = d.a;
                object = this.i;
                n8 = d9.g((List)object) ? 1 : 0;
                if (n8 != 0) {
                    this.I0();
                } else {
                    this.setResult(0);
                }
            }
        }
    }

    public void onResume() {
        super.onResume();
        this.M0();
    }

    public void p0() {
        OnBackPressedDispatcher onBackPressedDispatcher = this.getOnBackPressedDispatcher();
        PermissionsActivity$b permissionsActivity$b = new PermissionsActivity$b(this);
        onBackPressedDispatcher.i(this, permissionsActivity$b);
    }

    public boolean q0() {
        return false;
    }

    public void retryLoadData() {
    }

    public void s0() {
    }
}

