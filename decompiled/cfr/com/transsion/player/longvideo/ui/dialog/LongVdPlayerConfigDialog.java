/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui.dialog;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.therouter.TheRouter;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.longvideo.R$id;
import com.transsion.player.longvideo.R$layout;
import com.transsion.player.longvideo.constants.LongVodPlayerConfigType;
import com.transsion.player.longvideo.intercept.h0;
import com.transsion.player.longvideo.member.LongVodResolutionMemberView;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog$a;
import com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog$isIntercept$1;
import com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog$isIntercept$isUnlocked$1;
import com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog$onViewCreated$1$1$1;
import com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog$special$$inlined$activityViewModels$default$1;
import com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog$special$$inlined$activityViewModels$default$2;
import com.transsion.player.longvideo.ui.dialog.a;
import com.transsion.player.longvideo.ui.dialog.b;
import com.transsion.player.longvideo.ui.dialog.c;
import com.transsion.player.longvideo.ui.dialog.d;
import com.transsnet.downloader.R$style;
import java.io.Serializable;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;
import lg.a$a;

public final class LongVdPlayerConfigDialog
extends BaseDialog {
    private LongVodPlayerView c;
    private go.a d;
    private String e;
    private LongVodPlayerConfigType f;
    private List g;
    private final Lazy h;
    private final Float[] i;
    private List j;
    private final HashMap k;
    private go.b l;
    private final Lazy m;

    public LongVdPlayerConfigDialog() {
        Object object;
        int n8 = R$layout.long_vod_dialog_player_config;
        super(n8);
        this.f = object = LongVodPlayerConfigType.BITRATE;
        object = Reflection.b(a.class);
        Serializable serializable = new LongVdPlayerConfigDialog$special$$inlined$activityViewModels$default$1(this);
        Serializable serializable2 = new LongVdPlayerConfigDialog$special$$inlined$activityViewModels$default$2(this);
        object = FragmentViewModelLazyKt.a(this, (KClass)object, serializable, serializable2);
        this.h = object;
        object = Float.valueOf(0.5f);
        serializable = Float.valueOf(0.75f);
        serializable2 = Float.valueOf(1.0f);
        Float f9 = Float.valueOf(1.25f);
        Float f10 = Float.valueOf(1.5f);
        Float f11 = Float.valueOf(1.75f);
        Float f12 = Float.valueOf(2.0f);
        Float[] floatArray = new Float[]{object, serializable, serializable2, f9, f10, f11, f12};
        this.i = floatArray;
        super();
        this.j = object;
        super();
        this.k = object;
        super();
        object = LazyKt.b((Function0)object);
        this.m = object;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object A0(go.b var1_1, go.a var2_2, Continuation var3_3) {
        var4_4 = var3_3 instanceof LongVdPlayerConfigDialog$isIntercept$1;
        if (!var4_4) ** GOTO lbl-1000
        var5_5 = var3_3;
        var5_5 = (LongVdPlayerConfigDialog$isIntercept$1)var3_3;
        var6_6 = var5_5.label;
        var7_7 = -1 << -1;
        var8_8 = var6_6 & var7_7;
        if (var8_8 != 0) {
            var5_5.label = var6_6 -= var7_7;
        } else lbl-1000:
        // 2 sources

        {
            var5_5 = new LongVdPlayerConfigDialog$isIntercept$1(this, (Continuation)var3_3);
        }
        var3_3 = var5_5.result;
        var9_9 = IntrinsicsKt.f();
        var7_7 = var5_5.label;
        var8_8 = 1;
        var10_10 = null;
        if (var7_7 == 0) ** GOTO lbl26
        if (var7_7 == var8_8) {
            var2_2 = var1_1 = var5_5.L$1;
            var2_2 = (go.a)var1_1;
            var1_1 = (go.b)var5_5.L$0;
            ResultKt.b(var3_3);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl26:
            // 1 sources

            ResultKt.b(var3_3);
            var3_3 = this.f;
            var11_11 /* !! */  = LongVodPlayerConfigType.BITRATE;
            if (var3_3 != var11_11 /* !! */ ) {
                return Boxing.a(false);
            }
            var11_11 /* !! */  = new Object[0];
            var3_3 = (IPremiumApi)TheRouter.d(IPremiumApi.class, var11_11 /* !! */ );
            if (var3_3 != null) {
                var12_12 = var3_3.c();
            } else {
                var12_12 = false;
                var3_3 = null;
            }
            if (var12_12) {
                return Boxing.a(false);
            }
            var3_3 = y0.b();
            var11_11 /* !! */  = new LongVdPlayerConfigDialog$isIntercept$isUnlocked$1(this, (go.a)var2_2, null);
            var5_5.L$0 = var1_1;
            var5_5.L$1 = var2_2;
            var5_5.label = var8_8;
            if ((var3_3 = kotlinx.coroutines.i.g((CoroutineContext)var3_3, (Function2)var11_11 /* !! */ , (Continuation)var5_5)) == var9_9) {
                return var9_9;
            }
        }
        var3_3 = (Boolean)var3_3;
        var12_12 = var3_3.booleanValue();
        if (var12_12) {
            a$a.f(lg.a.a, "premium_p", "LongVdPlayerConfigDialog --> isIntercept() --> \u5f53\u524d\u5df2\u7ecf\u89e3\u9501\uff0c\u4e0d\u62e6\u622a", false, 4, null);
            return Boxing.a(false);
        }
        var3_3 = h0.a;
        if (var2_2 != null) {
            var5_5 = var2_2.m();
        } else {
            var4_4 = false;
            var5_5 = null;
        }
        var1_1 = var1_1.d();
        var13_13 = var3_3.e((Subject)var5_5, (String)var1_1);
        if (var2_2 != null) {
            var10_10 = var2_2.m();
        }
        if (var2_2 != null) {
            var14_14 = var2_2.e();
        } else {
            var14_14 = 0;
            var2_2 = null;
        }
        var14_14 = (int)var3_3.c(var10_10, var14_14);
        if (var14_14 != 0) {
            a$a.f(lg.a.a, "premium_p", "LongVdPlayerConfigDialog --> isIntercept() --> \u5f53\u524d\u662f\u514d\u8d39\u5267\u96c6\u4e0d\u62e6\u622a", false, 4, null);
            return Boxing.a(false);
        }
        return Boxing.a(var13_13);
    }

    private static final Comparable B0(go.b b9) {
        Intrinsics.h(b9, "it");
        return Integer.valueOf(b9.d().length());
    }

    private static final Comparable C0(go.b b9) {
        Intrinsics.h(b9, "it");
        return b9.d();
    }

    private static final void D0(LongVdPlayerConfigDialog longVdPlayerConfigDialog, go.b b9, View callback) {
        LifecycleCoroutineScope lifecycleCoroutineScope;
        callback = longVdPlayerConfigDialog.getActivity();
        boolean bl = callback instanceof AppCompatActivity;
        callback = bl ? (AppCompatActivity)callback : null;
        if (callback != null && (lifecycleCoroutineScope = v.a((u)((Object)callback))) != null) {
            LongVdPlayerConfigDialog$onViewCreated$1$1$1 longVdPlayerConfigDialog$onViewCreated$1$1$1 = new LongVdPlayerConfigDialog$onViewCreated$1$1$1(b9, longVdPlayerConfigDialog, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, longVdPlayerConfigDialog$onViewCreated$1$1$1, n8, null);
        }
    }

    private static final PlaybackRecordDao E0() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).v1();
    }

    private final void F0(go.b b9) {
        boolean bl = b9.e();
        if (bl) {
            return;
        }
        Object object = this.k;
        Object object2 = this.l;
        if ((object = (LongVodResolutionMemberView)object.get(object2)) != null) {
            int n8 = -1;
            ((LongVodResolutionMemberView)object).setTextColor(n8);
        }
        if ((object = (LongVodResolutionMemberView)this.k.get(b9)) != null) {
            object2 = this.d;
            ((LongVodResolutionMemberView)object).setGradientColorsV2(b9, (go.a)object2);
        }
        this.l = b9;
        this.y0().c(b9);
        this.dismiss();
    }

    public static /* synthetic */ void n0(LongVdPlayerConfigDialog longVdPlayerConfigDialog, go.b b9, View view) {
        LongVdPlayerConfigDialog.D0(longVdPlayerConfigDialog, b9, view);
    }

    public static /* synthetic */ PlaybackRecordDao o0() {
        return LongVdPlayerConfigDialog.E0();
    }

    public static /* synthetic */ Comparable p0(go.b b9) {
        return LongVdPlayerConfigDialog.C0(b9);
    }

    public static /* synthetic */ Comparable q0(go.b b9) {
        return LongVdPlayerConfigDialog.B0(b9);
    }

    public static final /* synthetic */ go.a r0(LongVdPlayerConfigDialog longVdPlayerConfigDialog) {
        return longVdPlayerConfigDialog.d;
    }

    public static final /* synthetic */ LongVodPlayerView s0(LongVdPlayerConfigDialog longVdPlayerConfigDialog) {
        return longVdPlayerConfigDialog.c;
    }

    public static final /* synthetic */ String t0(LongVdPlayerConfigDialog longVdPlayerConfigDialog) {
        return longVdPlayerConfigDialog.e;
    }

    public static final /* synthetic */ PlaybackRecordDao u0(LongVdPlayerConfigDialog longVdPlayerConfigDialog) {
        return longVdPlayerConfigDialog.z0();
    }

    public static final /* synthetic */ Object v0(LongVdPlayerConfigDialog longVdPlayerConfigDialog, go.b b9, go.a a9, Continuation continuation) {
        return longVdPlayerConfigDialog.A0(b9, a9, continuation);
    }

    public static final /* synthetic */ void w0(LongVdPlayerConfigDialog longVdPlayerConfigDialog, go.b b9) {
        longVdPlayerConfigDialog.F0(b9);
    }

    private final void x0(String string2) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        Object object = "dialog_name";
        hashMap.put((String)object, string2);
        string2 = this.e;
        if (string2 != null) {
            object = hj.i.a;
            ((hj.i)object).r(string2, hashMap);
        }
    }

    private final a y0() {
        return (a)this.h.getValue();
    }

    private final PlaybackRecordDao z0() {
        return (PlaybackRecordDao)this.m.getValue();
    }

    public final void G0(String string2, LongVodPlayerConfigType longVodPlayerConfigType, List list2, go.a a9, LongVodPlayerView longVodPlayerView) {
        Intrinsics.h((Object)longVodPlayerConfigType, "configType");
        Intrinsics.h(longVodPlayerView, "longVodPlayerView");
        this.e = string2;
        this.f = longVodPlayerConfigType;
        this.g = list2;
        this.d = a9;
        this.c = longVodPlayerView;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void onCreate(Bundle object) {
        int n8 = 2;
        int n9 = 1;
        super.onCreate((Bundle)object);
        int n10 = R$style.DownloadBottomDialogTheme;
        this.setStyle(0, n10);
        object = this.f;
        Object object2 = LongVdPlayerConfigDialog$a.a;
        n10 = ((Enum)object).ordinal();
        n10 = object2[n10];
        if (n10 != n9) {
            if (n10 != n8) {
                object = new NoWhenBranchMatchedException();
                throw object;
            }
            this.x0("dialog_stream_resolution");
            object = this.g;
            if (object == null) return;
            object = object.iterator();
            while (true) {
                Object object3;
                boolean bl;
                if (!(bl = object.hasNext())) {
                    object = this.j;
                    object2 = new c;
                    ((c)object2)();
                    object3 = new d();
                    Function1[] function1Array = new Function1[n8];
                    function1Array[0] = object2;
                    function1Array[n9] = object3;
                    Comparator comparator = ComparisonsKt.b(function1Array);
                    CollectionsKt.A((List)object, comparator);
                    return;
                }
                object2 = (go.b)object.next();
                object3 = this.j;
                object3.add(object2);
                boolean bl2 = ((go.b)object2).e();
                if (!bl2) continue;
                this.l = object2;
            }
        }
        this.x0("dialog_stream_speed");
        object = com.transsion.player.longvideo.helper.v.a;
        float f9 = ((com.transsion.player.longvideo.helper.v)object).a();
        this.j.clear();
        Float[] floatArray = this.i;
        int n11 = floatArray.length;
        int n12 = 0;
        Object var7_9 = null;
        while (n12 < n11) {
            Object object4 = floatArray[n12];
            float f10 = ((Float)object4).floatValue();
            float f11 = f9 - f10;
            float f12 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
            f12 = f12 == false ? (float)n9 : 0.0f;
            object4 = String.valueOf(f10);
            LongVodPlayerConfigType longVodPlayerConfigType = LongVodPlayerConfigType.SPEED;
            go.b b9 = new go.b((boolean)f12, (String)object4, longVodPlayerConfigType);
            object4 = this.j;
            object4.add(b9);
            boolean bl = b9.e();
            if (bl) {
                this.l = b9;
            }
            n12 += n9;
        }
    }

    public void onViewCreated(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, (Bundle)object2);
        int n8 = R$id.ll_root;
        object2 = (LinearLayout)((View)object).findViewById(n8);
        float f9 = 48.0f;
        int n9 = com.blankj.utilcode.util.i.e(f9);
        int n10 = -1;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(n10, n9);
        Iterator iterator = this.j.iterator();
        while (true) {
            boolean bl = iterator.hasNext();
            Object object3 = null;
            if (!bl) break;
            go.b b9 = (go.b)iterator.next();
            Context context = ((View)object).getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(context, string2);
            int n11 = 2;
            LongVodResolutionMemberView longVodResolutionMemberView = new LongVodResolutionMemberView(context, null, n11, null);
            object3 = this.d;
            longVodResolutionMemberView.setConfig(b9, (go.a)object3);
            object3 = new b(this, b9);
            longVodResolutionMemberView.setOnClickListener((View.OnClickListener)object3);
            ((ViewGroup)object2).addView((View)longVodResolutionMemberView, layoutParams);
            object3 = this.k;
            object3.put(b9, longVodResolutionMemberView);
        }
        object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            float f10;
            n8 = jg.c.f() ? 1 : 0;
            n8 = n8 != 0 ? com.tn.lib.widget.R$style.ActionSheetDialogLeft : com.tn.lib.widget.R$style.ActionSheetDialogRight;
            ((Window)object).setWindowAnimations(n8);
            n8 = jg.c.f() ? 1 : 0;
            if (n8 != 0) {
                n8 = 0x800003;
                f10 = 1.1754948E-38f;
            } else {
                n8 = 0x800005;
                f10 = 1.175495E-38f;
            }
            ((Window)object).setGravity(n8);
            ((Window)object).setDimAmount(0.0f);
            ((Window)object).setBackgroundDrawable(null);
            f10 = 140.0f;
            n8 = a0.a(f10);
            ((Window)object).setLayout(n8, n10);
            object = ImmersionBar.with(this);
            object2 = BarHide.FLAG_HIDE_BAR;
            ((ImmersionBar)object).hideBar((BarHide)((Object)object2));
            ((ImmersionBar)object).init();
        }
    }
}

