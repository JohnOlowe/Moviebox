/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.version.update;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.text.TextUtils;
import bh.a;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.c;
import com.tencent.mmkv.MMKV;
import com.transsion.upgradesdk.manager.UpgradeSdkManager;
import com.transsion.version.update.UpdateManager$a;
import com.transsion.version.update.UpdateManager$startCheckUpdate$1;
import com.transsion.version.update.UpdateVersionRequest;
import com.transsion.version.update.d;
import com.transsion.version.update.e;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;

public final class UpdateManager {
    public static final UpdateManager$a f;
    private static volatile UpdateManager g;
    private UpdateVersionRequest a;
    private final String b;
    private final String c;
    private final String d;
    private final HashSet e;

    static {
        UpdateManager$a updateManager$a;
        f = updateManager$a = new UpdateManager$a(null);
    }

    public UpdateManager() {
        String string2;
        String string3;
        Object object = new UpdateVersionRequest();
        this.a = object;
        this.b = object = "TECNO";
        this.c = string3 = "INFINIX";
        this.d = string2 = "ITEL";
        this.e = object = SetsKt.g(object, string3, string2);
    }

    public static final /* synthetic */ UpdateManager a() {
        return g;
    }

    public static final /* synthetic */ void b(UpdateManager updateManager) {
        g = updateManager;
    }

    private final boolean f() {
        Object object = com.transsion.version.update.d.a;
        MMKV mMKV = ((d)object).b();
        String string2 = "key_last_installed_version_v2";
        boolean bl = false;
        int n8 = mMKV.getInt(string2, 0);
        int n9 = com.blankj.utilcode.util.c.f();
        if (n8 != 0 && n8 < n9) {
            bl = true;
        }
        if (bl) {
            object = ((d)object).b();
            ((MMKV)object).putInt(string2, n9);
        }
        return bl;
    }

    public static /* synthetic */ Object j(UpdateManager updateManager, Activity activity, String string2, String string3, String string4, boolean bl, Continuation continuation, int n8, Object object) {
        if ((n8 &= 0x10) != 0) {
            bl = false;
        }
        return updateManager.i(activity, string2, string3, string4, bl, continuation);
    }

    public final void c() {
        Object object = com.transsion.version.update.d.a;
        Object object2 = ((d)object).b();
        int n8 = 0;
        int n9 = ((MMKV)object2).getInt("key_last_installed_version_v2", 0);
        Object object3 = ((d)object).b();
        Object object4 = "";
        Pair[] pairArray = "key_user_clicked_dialog_type";
        object3 = ((MMKV)object3).getString((String)pairArray, (String)object4);
        int n10 = this.f();
        if (n10 != 0 && object3 != null && (n10 = object3.length()) > 0) {
            ((d)object).b().remove((String)pairArray);
            object = com.transsion.version.update.e.a;
            object4 = TuplesKt.a("action", "update_success");
            object2 = String.valueOf(n9);
            object2 = TuplesKt.a("last_version", object2);
            object3 = TuplesKt.a("dialog_type", object3);
            int n11 = 3;
            pairArray = new Pair[n11];
            pairArray[0] = object4;
            n8 = 1;
            pairArray[n8] = object2;
            n9 = 2;
            pairArray[n9] = object3;
            object2 = MapsKt.l(pairArray);
            ((e)object).b((Map)object2);
        }
    }

    public final boolean d() {
        Object object;
        boolean bl;
        block4: {
            boolean bl2;
            String string2;
            Iterator iterator;
            Object object2 = bh.a.a.c();
            if (object2 == null || (object2 = ((MMKV)object2).getString((String)((Object)(iterator = "phone_brand")), string2 = Build.BRAND)) == null) {
                object2 = Build.BRAND;
            }
            boolean bl3 = TextUtils.isEmpty((CharSequence)object2);
            bl = false;
            string2 = null;
            if (bl3) {
                return false;
            }
            a$a a$a = lg.a.a;
            iterator = new Iterator();
            ((StringBuilder)((Object)iterator)).append("brand ");
            ((StringBuilder)((Object)iterator)).append((String)object2);
            Object object3 = ((StringBuilder)((Object)iterator)).toString();
            int n8 = 4;
            object = "update";
            int n9 = 0;
            a$a.f(a$a, (String)object, (String)object3, false, n8, null);
            Intrinsics.e(object2);
            iterator = Locale.ROOT;
            object2 = ((String)object2).toUpperCase((Locale)((Object)iterator));
            Intrinsics.g(object2, "toUpperCase(...)");
            iterator = this.e.iterator();
            do {
                boolean bl4 = iterator.hasNext();
                bl2 = false;
                object = null;
                if (!bl4) break block4;
                a$a = iterator.next();
                object3 = a$a;
            } while (!(bl2 = StringsKt.W((String)object2, (String)(object3 = (String)((Object)a$a)), false, n9 = 2, null)));
            object = a$a;
        }
        if (object != null) {
            bl = true;
        }
        return bl;
    }

    public final void e(String string2) {
        Object object = "appKey";
        Intrinsics.h(string2, (String)object);
        boolean bl = this.d();
        if (bl) {
            object = UpgradeSdkManager.getInstance();
            Application application = Utils.a();
            ((UpgradeSdkManager)object).init(application, string2, false);
        }
    }

    public final boolean g() {
        int n8;
        MMKV mMKV = com.transsion.version.update.d.a.b();
        String string2 = "target_version_code";
        boolean bl = false;
        int n9 = mMKV.getInt(string2, 0);
        if (n9 > (n8 = com.blankj.utilcode.util.c.f())) {
            bl = true;
        }
        return bl;
    }

    public final void h(String string2) {
        d d9 = com.transsion.version.update.d.a;
        d9.b().putString("showed_target_version_name", string2);
        Object object = d9.b();
        String string3 = "update_dialog_showed_times";
        int n8 = ((MMKV)object).getInt(string3, 0);
        MMKV mMKV = d9.b();
        mMKV.putInt(string3, ++n8);
        object = d9.b();
        long l8 = System.currentTimeMillis();
        ((MMKV)object).putLong("update_dialog_show_timestamp", l8);
        a$a a$a = lg.a.a;
        int n9 = d9.b().getInt(string3, 0);
        object = new StringBuilder();
        ((StringBuilder)object).append("\u8bb0\u5f55\u5c55\u793a\u7248\u672c\u4e3a ");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append("\u5df2\u5c55\u793a\u6b21\u6570\u4e3a ");
        ((StringBuilder)object).append(n9);
        String string4 = ((StringBuilder)object).toString();
        a$a.f(a$a, "update", string4, false, 4, null);
    }

    /*
     * Unable to fully structure code
     */
    public final Object i(Activity var1_1, String var2_2, String var3_3, String var4_4, boolean var5_5, Continuation var6_6) {
        block9: {
            block8: {
                block7: {
                    block5: {
                        block6: {
                            var7_7 = var6_6 instanceof UpdateManager$startCheckUpdate$1;
                            if (var7_7) {
                                var8_8 = var6_6;
                                var8_8 = (UpdateManager$startCheckUpdate$1)var6_6;
                                var9_9 = var8_8.label;
                                var10_10 = -1 << -1;
                                var11_11 = var9_9 & var10_10;
                                if (var11_11 != 0) {
                                    var8_8.label = var9_9 -= var10_10;
lbl10:
                                    // 2 sources

                                    while (true) {
                                        continue;
                                        break;
                                    }
                                }
                            }
                            var8_8 = new UpdateManager$startCheckUpdate$1(this, (Continuation)var6_6);
                            ** while (true)
                            var12_12 = var8_8;
                            var6_6 = var8_8.result;
                            var8_8 = IntrinsicsKt.f();
                            var9_9 = var12_12.label;
                            var13_13 = 1;
                            if (var9_9 == 0) break block5;
                            if (var9_9 != var13_13) break block6;
                            ResultKt.b(var6_6);
                            break block7;
                        }
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    ResultKt.b(var6_6);
                    var14_14 = this.a;
                    if (var14_14 != null) {
                        var12_12.label = var13_13;
                        var6_6 = var14_14.q((Activity)var1_1, var2_2, var3_3, var4_4, var5_5, var12_12);
                        if (var6_6 == var8_8) {
                            return var8_8;
                        } else {
                            ** GOTO lbl35
                        }
                    }
                    break block8;
                }
                var6_6 = (Boolean)var6_6;
                break block9;
            }
            var6_6 = null;
        }
        this.c();
        var1_1 = Boxing.a((boolean)var13_13);
        return Boxing.a(Intrinsics.c(var6_6, var1_1));
    }
}

