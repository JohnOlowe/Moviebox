/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.page;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.method.MovementMethod;
import android.text.method.ScrollingMovementMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import bw.h;
import bw.i;
import bw.l;
import bw.n;
import com.tencent.mmkv.MMKV;
import com.transsion.upgradesdk.R$id;
import com.transsion.upgradesdk.R$layout;
import com.transsion.upgradesdk.R$string;
import com.transsion.upgradesdk.bean.UpgradeData;
import com.transsion.upgradesdk.page.a;
import com.transsion.upgradesdk.page.b;
import com.transsion.upgradesdk.page.c;
import com.transsion.upgradesdk.page.d;
import com.transsion.upgradesdk.page.e;
import java.io.Serializable;
import java.math.BigDecimal;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class f
extends DialogFragment {
    public TextView a;
    public TextView b;
    public ImageView c;
    public TextView d;
    public TextView e;
    public TextView f;
    public TextView g;
    public UpgradeData h;
    public int i = 1;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;
    public final Lazy m;

    public f() {
        Object object = new a(this);
        this.j = object = LazyKt.b((Function0)object);
        object = new b(this);
        this.k = object = LazyKt.b((Function0)object);
        object = new e(this);
        this.l = object = LazyKt.b((Function0)object);
        object = new c(this);
        this.m = object = LazyKt.b((Function0)object);
    }

    public static void X() {
        Handler handler = new Handler();
        aw.d d9 = new aw.d();
        handler.postDelayed(d9, 300L);
    }

    public static final void a0(f f9, View object) {
        int n8;
        Intrinsics.h(f9, "this$0");
        object = f9.h;
        if (object == null) {
            Intrinsics.z("upgradeData");
            n8 = 0;
            object = null;
        }
        if ((n8 = ((UpgradeData)object).isForceUpdate()) != 0) {
            n8 = f9.i;
            Boolean bl = (Boolean)f9.l.getValue();
            int n9 = bl.booleanValue();
            com.transsion.upgradesdk.bean.c c9 = com.transsion.upgradesdk.bean.c.c;
            String string2 = "exitapp";
            bw.l.e(n8, n9 != 0, string2, c9);
            object = yv.f.o.a().g;
            if (object != null) {
                n9 = 2;
                object.onDialogClick(n9);
            }
            f9.dismiss();
            com.transsion.upgradesdk.page.f.X();
        } else {
            n8 = f9.i;
            Boolean bl = (Boolean)f9.l.getValue();
            int n10 = bl.booleanValue();
            com.transsion.upgradesdk.bean.c c10 = com.transsion.upgradesdk.bean.c.c;
            String string3 = "later";
            bw.l.e(n8, n10 != 0, string3, c10);
            object = yv.f.o.a().g;
            if (object != null) {
                n10 = 3;
                object.onDialogClick(n10);
            }
            f9.dismiss();
        }
    }

    public static final boolean b0(f object, DialogInterface object2, int n8, KeyEvent object3) {
        object2 = "this$0";
        Intrinsics.h(object, (String)object2);
        int n9 = 4;
        if (n8 == n9 && (n8 = object3.getAction()) == 0) {
            Object object4 = ((f)object).h;
            if (object4 == null) {
                Intrinsics.z("upgradeData");
                n8 = 0;
                object4 = null;
            }
            if ((n8 = (int)(object4.isForceUpdate() ? 1 : 0)) != 0) {
                n9 = ((f)object).i;
                boolean bl = (Boolean)((f)object).l.getValue();
                object4 = com.transsion.upgradesdk.bean.c.c;
                object3 = "back_exit";
                bw.l.e(n9, bl, (String)object3, (com.transsion.upgradesdk.bean.c)((Object)object4));
                object = yv.f.o.a().g;
                if (object != null) {
                    n9 = 5;
                    object.onDialogClick(n9);
                }
                com.transsion.upgradesdk.page.f.X();
            } else {
                n8 = ((f)object).i;
                boolean bl = (Boolean)((f)object).l.getValue();
                object3 = com.transsion.upgradesdk.bean.c.c;
                String string2 = "back";
                bw.l.e(n8, bl, string2, (com.transsion.upgradesdk.bean.c)((Object)object3));
                object = yv.f.o.a().g;
                if (object != null) {
                    object.onDialogClick(n9);
                }
            }
        }
        return false;
    }

    public static final void c0() {
        System.exit(0);
        RuntimeException runtimeException = new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        throw runtimeException;
    }

    public static final void d0(f f9, View object) {
        int n8;
        Intrinsics.h(f9, "this$0");
        int n9 = f9.i;
        Serializable serializable = (Boolean)f9.l.getValue();
        boolean n10 = (Boolean)serializable;
        Object object2 = com.transsion.upgradesdk.bean.c.c;
        Object object3 = "update";
        bw.l.e(n9, n10, (String)object3, object2);
        object = yv.f.o.a().g;
        if (object != null) {
            int n11 = 1;
            object.onDialogClick(n11);
        }
        object = f9.h;
        boolean bl = false;
        serializable = null;
        object2 = "upgradeData";
        if (object == null) {
            Intrinsics.z((String)object2);
            n9 = 0;
            object = null;
        }
        object = ((UpgradeData)object).getPkg();
        object3 = f9.h;
        if (object3 == null) {
            Intrinsics.z((String)object2);
            n8 = 0;
            object3 = null;
        }
        n8 = ((UpgradeData)object3).getDirectDwl();
        UpgradeData upgradeData = f9.h;
        if (upgradeData == null) {
            Intrinsics.z((String)object2);
        } else {
            serializable = upgradeData;
        }
        int n12 = ((UpgradeData)serializable).getHoverBtn();
        object2 = new d(f9);
        n.c((String)object, n8, n12, (Function0)object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void Y(View object) {
        block27: {
            Exception exception3;
            block26: {
                Object object2;
                block21: {
                    String string2;
                    block23: {
                        block25: {
                            Exception exception22;
                            block24: {
                                Object object3;
                                block22: {
                                    int n8;
                                    Object object4;
                                    int n9;
                                    int n10 = R$id.icon_stub;
                                    object2 = (ViewStub)((View)object).findViewById(n10);
                                    object3 = this.h;
                                    String string3 = "upgradeData";
                                    string2 = null;
                                    if (object3 == null) {
                                        Intrinsics.z(string3);
                                        n9 = 0;
                                        object3 = null;
                                    }
                                    n9 = (n9 = Intrinsics.c(object3 = ((UpgradeData)object3).getPkg(), object4 = "com.transsion.phonemaster")) != 0 ? R$layout.layout_icon_pm_style : R$layout.layout_icon_sdk_default;
                                    ((ViewStub)object2).setLayoutResource(n9);
                                    object2 = ((ViewStub)object2).inflate();
                                    n9 = R$id.iv_icon;
                                    object2 = (ImageView)((View)object2).findViewById(n9);
                                    this.c = object2;
                                    n10 = R$id.tv_name;
                                    object2 = (TextView)((View)object).findViewById(n10);
                                    this.a = object2;
                                    n10 = R$id.tv_version;
                                    object2 = (TextView)((View)object).findViewById(n10);
                                    this.b = object2;
                                    n10 = R$id.tv_size;
                                    object2 = (TextView)((View)object).findViewById(n10);
                                    this.d = object2;
                                    n10 = R$id.tv_message;
                                    object2 = (TextView)((View)object).findViewById(n10);
                                    this.e = object2;
                                    n10 = R$id.tv_cancel;
                                    object2 = (TextView)((View)object).findViewById(n10);
                                    this.f = object2;
                                    n10 = R$id.tv_ok;
                                    object2 = (TextView)((View)object).findViewById(n10);
                                    this.g = object2;
                                    n10 = R$id.scrollView;
                                    object = (ScrollView)((View)object).findViewById(n10);
                                    try {
                                        object = yv.f.o;
                                        object = ((yv.d)object).a();
                                        object = ((yv.f)object).e();
                                        object = ((vv.b)object).b;
                                        if (object != null && (object2 = this.c) != null) {
                                            ((ImageView)object2).setImageDrawable((Drawable)object);
                                        }
                                        object = this.b;
                                        object2 = ":  ";
                                        if (object != null) {
                                            object3 = new StringBuilder();
                                            n8 = R$string.upgrade_sdk_text_version;
                                            object4 = this.getString(n8);
                                            ((StringBuilder)object3).append((String)object4);
                                            ((StringBuilder)object3).append((String)object2);
                                            object4 = this.h;
                                            if (object4 == null) {
                                                Intrinsics.z(string3);
                                                n8 = 0;
                                                object4 = null;
                                            }
                                            object4 = ((UpgradeData)object4).getPkgVersionName();
                                            ((StringBuilder)object3).append((String)object4);
                                            object3 = ((StringBuilder)object3).toString();
                                            ((TextView)object).setText((CharSequence)object3);
                                        }
                                        object = this.d;
                                        if (object != null) {
                                            double d9;
                                            object3 = new StringBuilder();
                                            n8 = R$string.upgrade_sdk_text_size;
                                            object4 = this.getString(n8);
                                            ((StringBuilder)object3).append((String)object4);
                                            ((StringBuilder)object3).append((String)object2);
                                            object2 = this.h;
                                            if (object2 == null) {
                                                Intrinsics.z(string3);
                                                n10 = 0;
                                                object2 = null;
                                            }
                                            long l8 = ((UpgradeData)object2).getPkgSize();
                                            long l9 = 0x100000L;
                                            double d10 = 5.180654E-318;
                                            n10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
                                            if (n10 < 0) {
                                                d9 = l8;
                                                l9 = 1024L;
                                                d10 = l9;
                                                d9 /= d10;
                                                object2 = "K";
                                            } else {
                                                long l10 = 0x40000000L;
                                                long l11 = l8 - l10;
                                                n10 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                                                if (n10 < 0) {
                                                    d9 = l8;
                                                    d10 = l9;
                                                    d9 /= d10;
                                                    object2 = "M";
                                                } else {
                                                    d9 = l8;
                                                    d10 = l10;
                                                    d9 /= d10;
                                                    object2 = "G";
                                                }
                                            }
                                            BigDecimal bigDecimal = new BigDecimal(d9);
                                            object4 = new StringBuilder();
                                            int n11 = 1;
                                            int n12 = 4;
                                            BigDecimal bigDecimal2 = bigDecimal.setScale(n11, n12);
                                            double d11 = bigDecimal2.doubleValue();
                                            ((StringBuilder)object4).append(d11);
                                            ((StringBuilder)object4).append((String)object2);
                                            object2 = ((StringBuilder)object4).toString();
                                            ((StringBuilder)object3).append((String)object2);
                                            object2 = ((StringBuilder)object3).toString();
                                            ((TextView)object).setText((CharSequence)object2);
                                        }
                                        object = this.e;
                                        if (object != null) {
                                            object2 = this.h;
                                            if (object2 == null) {
                                                Intrinsics.z(string3);
                                                n10 = 0;
                                                object2 = null;
                                            }
                                            object2 = ((UpgradeData)object2).getUpgradeMessage();
                                            ((TextView)object).setText((CharSequence)object2);
                                        }
                                        if ((object = this.getContext()) == null) break block21;
                                        object2 = this.f;
                                        if (object2 != null) {
                                            object3 = this.h;
                                            if (object3 == null) {
                                                Intrinsics.z(string3);
                                                n9 = 0;
                                                object3 = null;
                                            }
                                            object3 = ((UpgradeData)object3).getCancelButtonText((Context)object);
                                            ((TextView)object2).setText((CharSequence)object3);
                                        }
                                        if ((object2 = this.a) == null) break block21;
                                        object3 = "context";
                                        Intrinsics.h(object, (String)object3);
                                        object3 = ((Context)object).getPackageManager();
                                    }
                                    catch (Exception exception3) {}
                                    try {
                                        string3 = ((Context)object).getPackageName();
                                        n8 = 0;
                                        object4 = null;
                                        object3 = ((PackageManager)object3).getPackageInfo(string3, 0);
                                        object3 = ((PackageInfo)object3).applicationInfo;
                                        int n13 = ((ApplicationInfo)object3).labelRes;
                                        if (n13 == 0) break block22;
                                        object = ((Context)object).getResources();
                                        object = ((Resources)object).getString(n13);
                                        break block23;
                                    }
                                    catch (Exception exception22) {
                                        break block24;
                                    }
                                }
                                object = ((ApplicationInfo)object3).nonLocalizedLabel;
                                if (object == null) break block25;
                                object = object.toString();
                                break block23;
                            }
                            exception22.printStackTrace();
                            break block26;
                        }
                        object = null;
                    }
                    if (object != null) {
                        object = StringsKt.n1((CharSequence)object);
                        string2 = object.toString();
                    }
                    ((TextView)object2).setText(string2);
                }
                if ((object = this.e) != null) {
                    object2 = new ScrollingMovementMethod();
                    ((TextView)object).setMovementMethod((MovementMethod)object2);
                }
                break block27;
            }
            exception3.printStackTrace();
            this.dismiss();
        }
        this.e0();
    }

    public final void Z(FragmentManager fragmentManager) {
        String string2 = "manager";
        Intrinsics.h(fragmentManager, string2);
        boolean bl = fragmentManager.L0();
        if (!bl && !(bl = fragmentManager.T0())) {
            boolean bl2;
            string2 = "UpgradeBottomDialog";
            Fragment fragment = fragmentManager.k0(string2);
            if (fragment != null && (bl2 = fragment.isAdded())) {
                return;
            }
            bl2 = this.isAdded();
            if (!bl2) {
                this.show(fragmentManager, string2);
            }
        }
    }

    public final void e0() {
        View.OnClickListener onClickListener;
        TextView textView = this.f;
        if (textView != null) {
            onClickListener = new aw.b(this);
            textView.setOnClickListener(onClickListener);
        }
        if ((textView = this.g) != null) {
            onClickListener = new aw.c(this);
            textView.setOnClickListener(onClickListener);
        }
    }

    public final View onCreateView(LayoutInflater object, ViewGroup object2, Bundle object3) {
        int n8;
        block11: {
            boolean bl;
            block10: {
                Intrinsics.h(object, "inflater");
                object3 = (Number)this.m.getValue();
                int n9 = ((Number)object3).intValue();
                n8 = 1;
                n9 = n9 == n8 ? R$layout.upgradesdk_layout_dialog_os16 : R$layout.upgradesdk_layout_dialog_os15;
                object = ((LayoutInflater)object).inflate(n9, (ViewGroup)object2, false);
                object2 = yv.f.o;
                object2 = ((yv.d)object2).a();
                object2 = ((yv.f)object2).b;
                Intrinsics.e(object2);
                this.h = object2;
                if (object2 != null) break block10;
                object2 = "upgradeData";
                Intrinsics.z((String)object2);
                bl = false;
                object2 = null;
            }
            bl = ((UpgradeData)object2).isForceUpdate();
            if (!bl) break block11;
            n8 = 2;
        }
        this.i = n8;
        Intrinsics.e(object);
        try {
            this.Y((View)object);
        }
        catch (Exception exception) {
            this.dismiss();
        }
        return object;
    }

    public final void onDestroy() {
        super.onDestroy();
        yv.f f9 = yv.f.o.a();
        Intrinsics.h(this, "dialog");
        f f10 = f9.i;
        if (f10 == this) {
            f10 = null;
            f9.i = null;
        }
    }

    public final void onDismiss(DialogInterface object) {
        String string2 = "dialog";
        Intrinsics.h(object, string2);
        super.onDismiss((DialogInterface)object);
        object = yv.f.o.a().g;
        if (object != null) {
            object.onDialogDismiss();
        }
    }

    public final void onStart() {
        boolean bl;
        Object object;
        Window window;
        super.onStart();
        Object object2 = this.getDialog();
        if (object2 != null && (window = ((Dialog)object2).getWindow()) != null && (object = this.getContext()) != null) {
            Intrinsics.e(object);
            bw.d.a(window, (Context)object);
        }
        int n8 = 0;
        window = null;
        if (object2 != null) {
            ((Dialog)object2).setCanceledOnTouchOutside(false);
        }
        if ((object2 = this.getContext()) != null && !(bl = ((Boolean)(object = (Boolean)this.l.getValue())).booleanValue())) {
            object = bw.i.b;
            Object object3 = ((h)object).a((Context)object2);
            long l8 = System.currentTimeMillis();
            String string2 = "KV_UPGRADE_POPUP_LAST_TIME";
            String string3 = "key";
            Intrinsics.h(string2, string3);
            object3 = ((i)object3).a;
            if (object3 != null) {
                ((MMKV)object3).t(string2, l8);
            }
            object3 = ((h)object).a((Context)object2);
            String string4 = "KV_UPGRADE_POPUP_TIMES";
            Intrinsics.h(string4, string3);
            object3 = ((i)object3).a;
            if (object3 != null) {
                n8 = ((MMKV)object3).g(string4, 0);
            }
            ++n8;
            object2 = ((h)object).a((Context)object2);
            Intrinsics.h(string4, string3);
            object2 = ((i)object2).a;
            if (object2 != null) {
                ((MMKV)object2).s(string4, n8);
            }
        }
    }

    public final void onViewCreated(View object, Bundle object2) {
        int n8;
        Object object3 = "view";
        Intrinsics.h(object, object3);
        super.onViewCreated((View)object, (Bundle)object2);
        object = this.getDialog();
        if (object != null) {
            object2 = new aw.a(this);
            ((Dialog)object).setOnKeyListener((DialogInterface.OnKeyListener)object2);
        }
        if ((object = (Integer)this.j.getValue()) != null) {
            n8 = ((Number)object).intValue();
            object2 = this.f;
            if (object2 != null) {
                ((TextView)object2).setTextColor(n8);
            }
        }
        if ((object = (Integer)this.k.getValue()) != null) {
            n8 = ((Number)object).intValue();
            object2 = this.g;
            if (object2 != null) {
                ((TextView)object2).setTextColor(n8);
            }
        }
        n8 = this.i;
        object2 = (Boolean)this.l.getValue();
        boolean bl = (Boolean)object2;
        object3 = com.transsion.upgradesdk.bean.c.c;
        bw.l.d(n8, bl, (com.transsion.upgradesdk.bean.c)((Object)object3));
        object = yv.f.o.a().g;
        if (object != null) {
            object.onDialogShow();
        }
    }
}

