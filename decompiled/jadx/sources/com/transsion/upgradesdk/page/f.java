package com.transsion.upgradesdk.page;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.ApplicationInfo;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.media.session.PlaybackStateCompat;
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
import aw.a;
import aw.b;
import aw.d;
import bw.h;
import bw.i;
import bw.l;
import bw.n;
import com.mbridge.msdk.MBridgeConstans;
import com.tencent.mmkv.MMKV;
import com.transsion.upgradesdk.R$id;
import com.transsion.upgradesdk.R$layout;
import com.transsion.upgradesdk.R$string;
import com.transsion.upgradesdk.bean.UpgradeData;
import com.transsion.upgradesdk.bean.c;
import com.transsion.upgradesdk.manager.UpgradeDialogCallback;
import java.math.BigDecimal;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/transsion/upgradesdk/page/f;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "upgradesdk_release"}, k = 1, mv = {1, 9, 0})
/* compiled from: source */
public final class f extends DialogFragment {

    /* renamed from: a  reason: collision with root package name */
    public TextView f68745a;

    /* renamed from: b  reason: collision with root package name */
    public TextView f68746b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f68747c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f68748d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f68749e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f68750f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f68751g;

    /* renamed from: h  reason: collision with root package name */
    public UpgradeData f68752h;

    /* renamed from: i  reason: collision with root package name */
    public int f68753i = 1;

    /* renamed from: j  reason: collision with root package name */
    public final Lazy f68754j = LazyKt.b(new a(this));

    /* renamed from: k  reason: collision with root package name */
    public final Lazy f68755k = LazyKt.b(new b(this));

    /* renamed from: l  reason: collision with root package name */
    public final Lazy f68756l = LazyKt.b(new e(this));

    /* renamed from: m  reason: collision with root package name */
    public final Lazy f68757m = LazyKt.b(new c(this));

    public static void X() {
        new Handler().postDelayed(new d(), 300);
    }

    public static final void a0(f fVar, View view) {
        Intrinsics.h(fVar, "this$0");
        UpgradeData upgradeData = fVar.f68752h;
        if (upgradeData == null) {
            Intrinsics.z("upgradeData");
            upgradeData = null;
        }
        if (upgradeData.isForceUpdate()) {
            l.e(fVar.f68753i, ((Boolean) fVar.f68756l.getValue()).booleanValue(), "exitapp", c.DEFAULT);
            UpgradeDialogCallback upgradeDialogCallback = yv.f.f77549o.a().f77557g;
            if (upgradeDialogCallback != null) {
                upgradeDialogCallback.onDialogClick(2);
            }
            fVar.dismiss();
            X();
            return;
        }
        l.e(fVar.f68753i, ((Boolean) fVar.f68756l.getValue()).booleanValue(), "later", c.DEFAULT);
        UpgradeDialogCallback upgradeDialogCallback2 = yv.f.f77549o.a().f77557g;
        if (upgradeDialogCallback2 != null) {
            upgradeDialogCallback2.onDialogClick(3);
        }
        fVar.dismiss();
    }

    public static final boolean b0(f fVar, DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        Intrinsics.h(fVar, "this$0");
        if (i11 != 4 || keyEvent.getAction() != 0) {
            return false;
        }
        UpgradeData upgradeData = fVar.f68752h;
        if (upgradeData == null) {
            Intrinsics.z("upgradeData");
            upgradeData = null;
        }
        if (upgradeData.isForceUpdate()) {
            l.e(fVar.f68753i, ((Boolean) fVar.f68756l.getValue()).booleanValue(), "back_exit", c.DEFAULT);
            UpgradeDialogCallback upgradeDialogCallback = yv.f.f77549o.a().f77557g;
            if (upgradeDialogCallback != null) {
                upgradeDialogCallback.onDialogClick(5);
            }
            X();
            return false;
        }
        l.e(fVar.f68753i, ((Boolean) fVar.f68756l.getValue()).booleanValue(), "back", c.DEFAULT);
        UpgradeDialogCallback upgradeDialogCallback2 = yv.f.f77549o.a().f77557g;
        if (upgradeDialogCallback2 == null) {
            return false;
        }
        upgradeDialogCallback2.onDialogClick(4);
        return false;
    }

    public static final void c0() {
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    public static final void d0(f fVar, View view) {
        Intrinsics.h(fVar, "this$0");
        l.e(fVar.f68753i, ((Boolean) fVar.f68756l.getValue()).booleanValue(), "update", c.DEFAULT);
        UpgradeDialogCallback upgradeDialogCallback = yv.f.f77549o.a().f77557g;
        if (upgradeDialogCallback != null) {
            upgradeDialogCallback.onDialogClick(1);
        }
        UpgradeData upgradeData = fVar.f68752h;
        UpgradeData upgradeData2 = null;
        if (upgradeData == null) {
            Intrinsics.z("upgradeData");
            upgradeData = null;
        }
        String pkg = upgradeData.getPkg();
        UpgradeData upgradeData3 = fVar.f68752h;
        if (upgradeData3 == null) {
            Intrinsics.z("upgradeData");
            upgradeData3 = null;
        }
        int directDwl = upgradeData3.getDirectDwl();
        UpgradeData upgradeData4 = fVar.f68752h;
        if (upgradeData4 == null) {
            Intrinsics.z("upgradeData");
        } else {
            upgradeData2 = upgradeData4;
        }
        n.c(pkg, directDwl, upgradeData2.getHoverBtn(), new d(fVar));
    }

    public final void Y(View view) {
        int i11;
        String str;
        double d11;
        String str2;
        ImageView imageView;
        ViewStub viewStub = (ViewStub) view.findViewById(R$id.icon_stub);
        UpgradeData upgradeData = this.f68752h;
        String str3 = null;
        if (upgradeData == null) {
            Intrinsics.z("upgradeData");
            upgradeData = null;
        }
        if (Intrinsics.c(upgradeData.getPkg(), "com.transsion.phonemaster")) {
            i11 = R$layout.layout_icon_pm_style;
        } else {
            i11 = R$layout.layout_icon_sdk_default;
        }
        viewStub.setLayoutResource(i11);
        this.f68747c = (ImageView) viewStub.inflate().findViewById(R$id.iv_icon);
        this.f68745a = (TextView) view.findViewById(R$id.tv_name);
        this.f68746b = (TextView) view.findViewById(R$id.tv_version);
        this.f68748d = (TextView) view.findViewById(R$id.tv_size);
        this.f68749e = (TextView) view.findViewById(R$id.tv_message);
        this.f68750f = (TextView) view.findViewById(R$id.tv_cancel);
        this.f68751g = (TextView) view.findViewById(R$id.tv_ok);
        ScrollView scrollView = (ScrollView) view.findViewById(R$id.scrollView);
        try {
            Drawable drawable = yv.f.f77549o.a().e().f77399b;
            if (!(drawable == null || (imageView = this.f68747c) == null)) {
                imageView.setImageDrawable(drawable);
            }
            TextView textView = this.f68746b;
            if (textView != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(getString(R$string.upgrade_sdk_text_version));
                sb2.append(":  ");
                UpgradeData upgradeData2 = this.f68752h;
                if (upgradeData2 == null) {
                    Intrinsics.z("upgradeData");
                    upgradeData2 = null;
                }
                sb2.append(upgradeData2.getPkgVersionName());
                textView.setText(sb2.toString());
            }
            TextView textView2 = this.f68748d;
            if (textView2 != null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(getString(R$string.upgrade_sdk_text_size));
                sb3.append(":  ");
                UpgradeData upgradeData3 = this.f68752h;
                if (upgradeData3 == null) {
                    Intrinsics.z("upgradeData");
                    upgradeData3 = null;
                }
                long pkgSize = upgradeData3.getPkgSize();
                if (pkgSize < PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
                    d11 = ((double) pkgSize) / ((double) 1024);
                    str2 = "K";
                } else if (pkgSize < 1073741824) {
                    d11 = ((double) pkgSize) / ((double) PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
                    str2 = "M";
                } else {
                    d11 = ((double) pkgSize) / ((double) 1073741824);
                    str2 = "G";
                }
                BigDecimal bigDecimal = new BigDecimal(d11);
                sb3.append(bigDecimal.setScale(1, 4).doubleValue() + str2);
                textView2.setText(sb3.toString());
            }
            TextView textView3 = this.f68749e;
            if (textView3 != null) {
                UpgradeData upgradeData4 = this.f68752h;
                if (upgradeData4 == null) {
                    Intrinsics.z("upgradeData");
                    upgradeData4 = null;
                }
                textView3.setText(upgradeData4.getUpgradeMessage());
            }
            Context context = getContext();
            if (context != null) {
                TextView textView4 = this.f68750f;
                if (textView4 != null) {
                    UpgradeData upgradeData5 = this.f68752h;
                    if (upgradeData5 == null) {
                        Intrinsics.z("upgradeData");
                        upgradeData5 = null;
                    }
                    textView4.setText(upgradeData5.getCancelButtonText(context));
                }
                TextView textView5 = this.f68745a;
                if (textView5 != null) {
                    Intrinsics.h(context, "context");
                    try {
                        ApplicationInfo applicationInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo;
                        int i12 = applicationInfo.labelRes;
                        if (i12 != 0) {
                            str = context.getResources().getString(i12);
                        } else {
                            CharSequence charSequence = applicationInfo.nonLocalizedLabel;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            }
                            str = null;
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    if (str != null) {
                        str3 = StringsKt.n1(str).toString();
                    }
                    textView5.setText(str3);
                }
            }
            TextView textView6 = this.f68749e;
            if (textView6 != null) {
                textView6.setMovementMethod(new ScrollingMovementMethod());
            }
        } catch (Exception e12) {
            e12.printStackTrace();
            dismiss();
        }
        e0();
    }

    public final void Z(FragmentManager fragmentManager) {
        Intrinsics.h(fragmentManager, "manager");
        if (!fragmentManager.L0() && !fragmentManager.T0()) {
            Fragment k02 = fragmentManager.k0("UpgradeBottomDialog");
            if ((k02 == null || !k02.isAdded()) && !isAdded()) {
                show(fragmentManager, "UpgradeBottomDialog");
            }
        }
    }

    public final void e0() {
        TextView textView = this.f68750f;
        if (textView != null) {
            textView.setOnClickListener(new b(this));
        }
        TextView textView2 = this.f68751g;
        if (textView2 != null) {
            textView2.setOnClickListener(new aw.c(this));
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i11;
        Intrinsics.h(layoutInflater, "inflater");
        int i12 = 1;
        if (((Number) this.f68757m.getValue()).intValue() == 1) {
            i11 = R$layout.upgradesdk_layout_dialog_os16;
        } else {
            i11 = R$layout.upgradesdk_layout_dialog_os15;
        }
        View inflate = layoutInflater.inflate(i11, viewGroup, false);
        try {
            UpgradeData upgradeData = yv.f.f77549o.a().f77552b;
            Intrinsics.e(upgradeData);
            this.f68752h = upgradeData;
            if (upgradeData == null) {
                Intrinsics.z("upgradeData");
                upgradeData = null;
            }
            if (upgradeData.isForceUpdate()) {
                i12 = 2;
            }
            this.f68753i = i12;
            Intrinsics.e(inflate);
            Y(inflate);
        } catch (Exception unused) {
            dismiss();
        }
        return inflate;
    }

    public final void onDestroy() {
        super.onDestroy();
        yv.f a11 = yv.f.f77549o.a();
        Intrinsics.h(this, "dialog");
        if (a11.f77559i == this) {
            a11.f77559i = null;
        }
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        UpgradeDialogCallback upgradeDialogCallback = yv.f.f77549o.a().f77557g;
        if (upgradeDialogCallback != null) {
            upgradeDialogCallback.onDialogDismiss();
        }
    }

    public final void onStart() {
        Window window;
        Context context;
        super.onStart();
        Dialog dialog = getDialog();
        if (!(dialog == null || (window = dialog.getWindow()) == null || (context = getContext()) == null)) {
            Intrinsics.e(context);
            bw.d.a(window, context);
        }
        int i11 = 0;
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        Context context2 = getContext();
        if (context2 != null && !((Boolean) this.f68756l.getValue()).booleanValue()) {
            h hVar = i.f64510b;
            i a11 = hVar.a(context2);
            long currentTimeMillis = System.currentTimeMillis();
            Intrinsics.h("KV_UPGRADE_POPUP_LAST_TIME", "key");
            MMKV mmkv = a11.f64512a;
            if (mmkv != null) {
                mmkv.t("KV_UPGRADE_POPUP_LAST_TIME", currentTimeMillis);
            }
            i a12 = hVar.a(context2);
            Intrinsics.h("KV_UPGRADE_POPUP_TIMES", "key");
            MMKV mmkv2 = a12.f64512a;
            if (mmkv2 != null) {
                i11 = mmkv2.g("KV_UPGRADE_POPUP_TIMES", 0);
            }
            int i12 = i11 + 1;
            i a13 = hVar.a(context2);
            Intrinsics.h("KV_UPGRADE_POPUP_TIMES", "key");
            MMKV mmkv3 = a13.f64512a;
            if (mmkv3 != null) {
                mmkv3.s("KV_UPGRADE_POPUP_TIMES", i12);
            }
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new a(this));
        }
        Integer num = (Integer) this.f68754j.getValue();
        if (num != null) {
            int intValue = num.intValue();
            TextView textView = this.f68750f;
            if (textView != null) {
                textView.setTextColor(intValue);
            }
        }
        Integer num2 = (Integer) this.f68755k.getValue();
        if (num2 != null) {
            int intValue2 = num2.intValue();
            TextView textView2 = this.f68751g;
            if (textView2 != null) {
                textView2.setTextColor(intValue2);
            }
        }
        l.d(this.f68753i, ((Boolean) this.f68756l.getValue()).booleanValue(), c.DEFAULT);
        UpgradeDialogCallback upgradeDialogCallback = yv.f.f77549o.a().f77557g;
        if (upgradeDialogCallback != null) {
            upgradeDialogCallback.onDialogShow();
        }
    }
}
