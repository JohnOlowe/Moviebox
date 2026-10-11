/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.version.update;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.version.update.NoticeConfig;
import com.transsion.version.update.RemoteVersionInfo;
import com.transsion.version.update.UpdateManager;
import com.transsion.version.update.UpdateVersionRequest$startCheckUpdate$1;
import com.transsion.version.update.UpdateVersionRequest$startCheckUpdate$3;
import com.transsion.version.update.a;
import com.transsion.version.update.d;
import com.transsion.version.update.dialog.UpdateDialog;
import com.transsion.version.update.dialog.UpdateDialog$a;
import com.transsion.version.update.e;
import com.transsion.version.update.f;
import com.transsion.version.update.g;
import com.transsion.version.update.h;
import com.transsion.version.update.i;
import com.transsion.version.update.j;
import fx.h$a;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import zg.c;

public final class UpdateVersionRequest {
    private final String a;
    private n0 b;
    private final Lazy c;
    private RemoteVersionInfo d;

    public UpdateVersionRequest() {
        this.a = "update";
        Object object = o0.a(y0.b());
        this.b = object;
        object = new g();
        this.c = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ Unit a(UpdateVersionRequest updateVersionRequest, Activity activity, RemoteVersionInfo remoteVersionInfo, String string2, boolean bl, String string3) {
        return UpdateVersionRequest.p(updateVersionRequest, activity, remoteVersionInfo, string2, bl, string3);
    }

    public static /* synthetic */ Unit b(String string2, RemoteVersionInfo remoteVersionInfo, boolean bl) {
        return UpdateVersionRequest.m(string2, remoteVersionInfo, bl);
    }

    public static /* synthetic */ a c() {
        return UpdateVersionRequest.g();
    }

    public static /* synthetic */ Unit d(String string2, RemoteVersionInfo remoteVersionInfo, boolean bl) {
        return UpdateVersionRequest.n(string2, remoteVersionInfo, bl);
    }

    public static final /* synthetic */ void e(UpdateVersionRequest updateVersionRequest, Activity activity, String string2, RemoteVersionInfo remoteVersionInfo, boolean bl) {
        updateVersionRequest.o(activity, string2, remoteVersionInfo, bl);
    }

    private final boolean f(NoticeConfig noticeConfig) {
        CharSequence charSequence;
        long l8;
        UpdateVersionRequest updateVersionRequest = this;
        int n8 = noticeConfig != null ? noticeConfig.getNotifyTimes() : 3;
        if (noticeConfig != null) {
            float f9 = noticeConfig.getNotifyInterval();
            l8 = (long)f9;
        } else {
            l8 = 24;
        }
        Object object = "";
        if (noticeConfig == null || (charSequence = noticeConfig.getUpdateVersionName()) == null) {
            charSequence = object;
        }
        Object object2 = com.transsion.version.update.d.a;
        object = ((d)object2).b().getString("showed_target_version_name", (String)object);
        MMKV mMKV = ((d)object2).b();
        String string2 = "update_dialog_showed_times";
        int n9 = 0;
        int n10 = mMKV.getInt(string2, 0);
        a$a a$a = lg.a.a;
        String string3 = updateVersionRequest.a;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("checkShowUpdateDialog \u4e4b\u524d\u5df2\u5c55\u793a\u7248\u672c ");
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append("   \u8ba1\u5212\u7248\u672c ");
        ((StringBuilder)object3).append((String)charSequence);
        String string4 = " \u5df2\u5c55\u793a\u6b21\u6570 ";
        ((StringBuilder)object3).append(string4);
        ((StringBuilder)object3).append(n10);
        String string5 = ((StringBuilder)object3).toString();
        int n11 = 4;
        object3 = a$a;
        String string6 = string4;
        string4 = null;
        a$a.f(a$a, string3, string5, false, n11, null);
        int n12 = Intrinsics.c(object, charSequence);
        if (!n12) {
            object = ((d)object2).b();
            ((MMKV)object).putInt(string2, 0);
            n10 = 0;
            mMKV = null;
        }
        long l9 = System.currentTimeMillis();
        object2 = ((d)object2).b();
        string2 = "update_dialog_show_timestamp";
        long l10 = ((MMKV)object2).getLong(string2, 0L);
        long l11 = 60;
        long l12 = l8 * l11 * l11;
        int n13 = 1000;
        l11 = n13;
        long l13 = (l12 *= l11) - (l9 -= l10);
        n12 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
        int n14 = 1;
        if (n12 < 0) {
            n12 = n14;
        } else {
            n12 = 0;
            object = null;
        }
        if (n10 < n8 && n12) {
            n9 = n14;
        }
        string3 = updateVersionRequest.a;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("checkShowUpdateDialog \u68c0\u67e5\u7ed3\u679c\u4e3a ");
        ((StringBuilder)charSequence).append(n9 != 0);
        object2 = string6;
        ((StringBuilder)charSequence).append(string6);
        ((StringBuilder)charSequence).append(n10);
        ((StringBuilder)charSequence).append(" \u63d0\u9192\u6b21\u6570 ");
        ((StringBuilder)charSequence).append(n8);
        ((StringBuilder)charSequence).append(" \u95f4\u9694\u65f6\u957f\u4e3a ");
        ((StringBuilder)charSequence).append(l8);
        ((StringBuilder)charSequence).append(" \u5c0f\u65f6 \u95f4\u9694\u65f6\u957f\u662f\u5426\u5408\u683c ");
        ((StringBuilder)charSequence).append(n12 != 0);
        string5 = ((StringBuilder)charSequence).toString();
        object3 = a$a;
        a$a.f(a$a, string3, string5, false, 4, null);
        return n9;
    }

    private static final a g() {
        return (a)zg.c.e.a().h(a.class);
    }

    private final boolean i() {
        boolean bl;
        String string2;
        Object object = com.transsion.version.update.d.a;
        MMKV mMKV = ((d)object).b();
        boolean bl2 = mMKV.getBoolean(string2 = "NEW_USER_FIRST_LAUNCH", bl = true);
        if (bl2) {
            object = ((d)object).b();
            bl = false;
            ((MMKV)object).putBoolean(string2, false);
        }
        return bl2;
    }

    private final void j(String string2, RemoteVersionInfo object) {
        boolean bl;
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
        Object object2 = "check";
        linkedHashMap.put("action", object2);
        String string3 = null;
        if (object != null) {
            bl = ((RemoteVersionInfo)object).getHasUpdate();
            object2 = bl;
        } else {
            bl = false;
            object2 = null;
        }
        object2 = String.valueOf(object2);
        String string4 = "check_result";
        linkedHashMap.put(string4, object2);
        if (object != null) {
            bl = ((RemoteVersionInfo)object).getForceUpdate();
            object2 = bl;
        } else {
            bl = false;
            object2 = null;
        }
        object2 = String.valueOf(object2);
        string4 = "force_update";
        linkedHashMap.put(string4, object2);
        if (object != null && (object = ((RemoteVersionInfo)object).getNoticeConfig()) != null) {
            string3 = ((NoticeConfig)object).getUpdateVersionName();
        }
        object = String.valueOf(string3);
        linkedHashMap.put("target_version_name", object);
        linkedHashMap.put("page_from", string2);
        e.a.b(linkedHashMap);
    }

    private final void k(Activity activity, RemoteVersionInfo object, String string2, boolean bl, String string3) {
        int n8 = activity instanceof FragmentActivity;
        if (n8 != 0) {
            Object object2 = UpdateDialog.h;
            Object object3 = new i(string2, (RemoteVersionInfo)object);
            object = ((UpdateDialog$a)object2).a((RemoteVersionInfo)object, bl, (Function1)object3);
            n8 = Build.VERSION.SDK_INT;
            int n9 = 24;
            if (n8 >= n9) {
                object2 = activity;
                object2 = (FragmentActivity)activity;
                n8 = f.a((FragmentActivity)object2) ? 1 : 0;
            } else {
                n8 = 0;
                object2 = null;
            }
            if (n8 == 0) {
                object2 = activity;
                object2 = (FragmentActivity)activity;
                object3 = ((FragmentActivity)object2).getSupportFragmentManager();
                Intrinsics.g(object3, "getSupportFragmentManager(...)");
                String string4 = UpdateDialog.class.getSimpleName();
                boolean bl2 = ((Activity)object2).isFinishing();
                if (!bl2 && (n8 = (int)(((Activity)object2).isDestroyed() ? 1 : 0)) == 0 && (n8 = (int)(((FragmentManager)object3).T0() ? 1 : 0)) == 0 && (n8 = (int)(((Fragment)object).isAdded() ? 1 : 0)) == 0 && (object2 = ((FragmentManager)object3).k0(string4)) == null) {
                    ((BaseDialog)object).k0(activity, string4);
                }
            }
        } else {
            h$a h$a = fx.h.g;
            j j8 = new j(string2, (RemoteVersionInfo)object);
            object = h$a.a(activity, (RemoteVersionInfo)object, bl, j8);
            n8 = ie.h.a(activity) ? 1 : 0;
            if (n8 == 0) {
                ((ck.j)object).g(activity);
            }
        }
        e.a.c(string2, bl, "mb", string3);
    }

    static /* synthetic */ void l(UpdateVersionRequest updateVersionRequest, Activity activity, RemoteVersionInfo remoteVersionInfo, String string2, boolean bl, String string3, int n8, Object object) {
        if ((n8 &= 0x10) != 0) {
            string3 = "";
        }
        updateVersionRequest.k(activity, remoteVersionInfo, string2, bl, string3);
    }

    private static final Unit m(String string2, RemoteVersionInfo remoteVersionInfo, boolean bl) {
        Object object = e.a;
        String string3 = "mb";
        ((e)object).a(string2, bl, string3);
        if (bl) {
            hx.a a9 = new hx.a();
            object = Utils.a();
            a9.a(string2, (Context)object, remoteVersionInfo);
        }
        return Unit.a;
    }

    private static final Unit n(String string2, RemoteVersionInfo remoteVersionInfo, boolean bl) {
        Object object = e.a;
        String string3 = "mb";
        ((e)object).a(string2, bl, string3);
        if (bl) {
            hx.a a9 = new hx.a();
            object = Utils.a();
            a9.a(string2, (Context)object, remoteVersionInfo);
        }
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void o(Activity activity, String string2, RemoteVersionInfo remoteVersionInfo, boolean bl) {
        Object object = UpdateManager.f.a();
        boolean bl2 = ((UpdateManager)object).d();
        if (!bl2) {
            int n8 = 16;
            UpdateVersionRequest.l(this, activity, remoteVersionInfo, string2, bl, null, n8, null);
            return;
        }
        object = remoteVersionInfo.getNoticeConfig();
        if (object == null || (object = ((NoticeConfig)object).getUpdateVersionName()) == null) {
            object = "";
        }
        Object object2 = object;
        gx.a a9 = gx.a.a;
        object = new h(this, activity, remoteVersionInfo, string2, bl);
        a9.a(string2, bl, activity, (String)object2, (Function1)object);
    }

    private static final Unit p(UpdateVersionRequest updateVersionRequest, Activity activity, RemoteVersionInfo remoteVersionInfo, String string2, boolean bl, String string3) {
        Intrinsics.h(string3, "errorMsg");
        updateVersionRequest.k(activity, remoteVersionInfo, string2, bl, string3);
        return Unit.a;
    }

    public final a h() {
        return (a)this.c.getValue();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object q(Activity var1_1, String var2_2, String var3_3, String var4_4, boolean var5_5, Continuation var6_6) {
        block13: {
            block14: {
                var7_7 = this;
                var8_8 = var6_6;
                var9_10 = var6_6 instanceof UpdateVersionRequest$startCheckUpdate$1;
                if (var9_10 == 0) ** GOTO lbl-1000
                var10_11 = var6_6;
                var10_11 = (UpdateVersionRequest$startCheckUpdate$1)var6_6;
                var11_12 = var10_11.label;
                var12_13 = -1 << -1;
                var13_14 = var11_12 & var12_13;
                if (var13_14 != 0) {
                    var10_11.label = var11_12 -= var12_13;
                } else lbl-1000:
                // 2 sources

                {
                    var10_11 = new UpdateVersionRequest$startCheckUpdate$1(this, (Continuation)var8_8);
                }
                var8_8 = var10_11.result;
                var14_15 = IntrinsicsKt.f();
                var12_13 = var10_11.label;
                var15_16 = 1;
                if (var12_13 == 0) break block14;
                if (var12_13 != var15_16) {
                    var8_8 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var8_8;
                }
                var11_12 = (int)var10_11.Z$0;
                var16_17 = (String)var10_11.L$1;
                var10_11 = (Activity)var10_11.L$0;
                try {
                    ResultKt.b(var8_8);
                    var17_18 = var11_12;
                    var18_19 = var16_17;
                    var16_17 = var10_11;
                    ** GOTO lbl-1000
                }
                catch (Exception var8_9) {
                    break block13;
                }
            }
            ResultKt.b(var8_8);
            {
                var8_8 = this.h();
                var16_17 = "";
                var18_19 = var1_1;
                var10_11.L$0 = var1_1;
                var19_20 = var2_2;
                var10_11.L$1 = var2_2;
                var17_18 = (int)var5_5;
                var10_11.Z$0 = var5_5;
                var10_11.label = var15_16;
                var8_8 = var8_8.a((String)var3_3, (String)var16_17, (Continuation)var10_11);
                if (var8_8 == var14_15) {
                    return var14_15;
                }
                var16_17 = var1_1;
                var18_19 = var2_2;
            }
lbl-1000:
            // 2 sources

            {
                var8_8 = (BaseDto)var8_8;
                if (var8_8 != null) {
                    var10_11 = var8_8.getCode();
                } else {
                    var9_10 = 0;
                    var10_11 = null;
                }
                var14_15 = "0";
                var9_10 = Intrinsics.c(var10_11, var14_15);
                if (var9_10 == 0) return Boxing.a(false);
                var10_11 = var8_8.getData();
                if (var10_11 == null) return Boxing.a(false);
                var19_20 = var8_8 = var8_8.getData();
                var7_7.d = var19_20 = (RemoteVersionInfo)var8_8;
                this.j((String)var18_19, (RemoteVersionInfo)var19_20);
                if (var19_20 == null) return Boxing.a(false);
                var20_21 = var19_20.getHasUpdate();
                if (var20_21 != var15_16) return Boxing.a(false);
                var8_8 = var19_20.getNoticeConfig();
                if (var8_8 != null) {
                    var20_21 = var8_8.getUpdateVersionCode();
                    var10_11 = com.transsion.version.update.d.a;
                    var10_11 = var10_11.b();
                    var14_15 = "target_version_code";
                    var10_11.putInt((String)var14_15, var20_21);
                }
                if ((var20_21 = (int)var19_20.getForceUpdate()) == 0 && (var9_10 = this.i()) != 0) {
                    var8_8 = lg.a.a;
                    var10_11 = var7_7.a;
                    var14_15 = "\u65b0\u7528\u6237\u9996\u6b21\u542f\u52a8\u4e0d\u5c55\u793a \u975e\u5f3a\u5236 \u66f4\u65b0\u5f39\u7a97";
                    var12_13 = 4;
                    var13_14 = 0;
                    var18_19 = null;
                    var19_20 = null;
                    var1_1 = var8_8;
                    var2_2 = var10_11;
                    var3_3 = var14_15;
                    var5_5 = var12_13;
                    var6_6 = null;
                    a$a.f((a$a)var8_8, (String)var10_11, (String)var14_15, false, var12_13, null);
                    return Boxing.a((boolean)var15_16);
                }
                if (var20_21 == 0 && var17_18 == 0) {
                    var8_8 = var19_20.getNoticeConfig();
                    var20_21 = (int)this.f((NoticeConfig)var8_8);
                    if (var20_21 == 0) return Boxing.a((boolean)var15_16);
                }
                var8_8 = lg.a.a;
                var10_11 = var7_7.a;
                var14_15 = "start \u5c55\u793a \u66f4\u65b0\u5f39\u7a97";
                var21_22 = 4;
                var22_23 = null;
                var23_24 = null;
                var1_1 = var8_8;
                var2_2 = var10_11;
                var3_3 = var14_15;
                var5_5 = var21_22;
                var6_6 = null;
                a$a.f((a$a)var8_8, (String)var10_11, (String)var14_15, false, var21_22, null);
                var8_8 = var7_7.b;
                var22_23 = y0.c();
                var21_22 = 0;
                var10_11 = var23_24;
                var14_15 = this;
                var23_24 = new UpdateVersionRequest$startCheckUpdate$3(this, (Activity)var16_17, (String)var18_19, (RemoteVersionInfo)var19_20, (boolean)var17_18, null);
                var9_10 = 2;
                var11_12 = 0;
                var14_15 = null;
                var12_13 = 0;
                var16_17 = null;
                var1_1 = var8_8;
                var2_2 = var22_23;
                var3_3 = null;
                var5_5 = var9_10;
                var6_6 = null;
                kotlinx.coroutines.i.d((n0)var8_8, var22_23, null, var23_24, var9_10, null);
                return Boxing.a((boolean)var15_16);
            }
        }
        var8_9.printStackTrace();
        return Boxing.a(false);
    }
}

