/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.install;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.transsion.wrapperad.install.AppChangeReceiver$doWork$1;
import com.transsion.wrapperad.install.a;
import com.transsion.wrapperad.install.open.ChangeType;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class AppChangeReceiver
extends BroadcastReceiver {
    public static final /* synthetic */ String a(AppChangeReceiver appChangeReceiver) {
        return appChangeReceiver.c();
    }

    private final void b(Context context, String string2, ChangeType changeType) {
        n0 n02 = o0.a(y0.b());
        AppChangeReceiver$doWork$1 appChangeReceiver$doWork$1 = new AppChangeReceiver$doWork$1(context, string2, changeType, this, null);
        i.d(n02, null, null, appChangeReceiver$doWork$1, 3, null);
    }

    private final String c() {
        String string2 = AppChangeReceiver.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public void onReceive(Context object, Intent object2) {
        block7: {
            Object object3;
            block11: {
                block12: {
                    block10: {
                        String string2;
                        block8: {
                            CharSequence charSequence;
                            Object object4;
                            block9: {
                                boolean bl;
                                Intrinsics.h(object, "context");
                                Intrinsics.h(object2, "intent");
                                string2 = ((Intent)object2).getAction();
                                if (string2 == null) {
                                    return;
                                }
                                object3 = ((Intent)object2).getData();
                                if (object3 == null || (object3 = ((Uri)object3).getSchemeSpecificPart()) == null) break block7;
                                object4 = ((Context)object).getPackageName();
                                int n8 = Intrinsics.c(object3, object4);
                                String string3 = " -- ";
                                String string4 = "AppChangeReceiver --> ";
                                if (n8 != 0) {
                                    object = a.a;
                                    object2 = new StringBuilder();
                                    ((StringBuilder)object2).append(string4);
                                    ((StringBuilder)object2).append((String)object3);
                                    ((StringBuilder)object2).append(string3);
                                    ((StringBuilder)object2).append(string2);
                                    ((StringBuilder)object2).append(" \u4e8b\u4ef6\u88ab\u5ffd\u7565");
                                    object2 = ((StringBuilder)object2).toString();
                                    ((a)object).a((String)object2);
                                    return;
                                }
                                object4 = a.a;
                                charSequence = new StringBuilder();
                                charSequence.append(string4);
                                charSequence.append((String)object3);
                                charSequence.append(string3);
                                charSequence.append(string2);
                                charSequence.append(" \u4e8b\u4ef6\u88ab\u6355\u83b7");
                                string3 = charSequence.toString();
                                ((a)object4).a(string3);
                                n8 = string2.hashCode();
                                int n9 = -810471698;
                                if (n8 == n9) break block8;
                                n9 = 525384130;
                                string4 = null;
                                charSequence = "android.intent.extra.REPLACING";
                                if (n8 == n9) break block9;
                                n9 = 1544582882;
                                if (n8 != n9 || !(bl = string2.equals(object4 = "android.intent.action.PACKAGE_ADDED"))) break block10;
                                boolean bl2 = ((Intent)object2).getBooleanExtra((String)charSequence, false);
                                if (bl2) {
                                    return;
                                }
                                object2 = ChangeType.INSTALLED;
                                break block11;
                            }
                            object4 = "android.intent.action.PACKAGE_REMOVED";
                            boolean bl = string2.equals(object4);
                            if (!bl) break block10;
                            boolean bl3 = ((Intent)object2).getBooleanExtra((String)charSequence, false);
                            if (bl3) {
                                return;
                            }
                            object2 = ChangeType.UNINSTALLED;
                            break block11;
                        }
                        object2 = "android.intent.action.PACKAGE_REPLACED";
                        boolean bl = string2.equals(object2);
                        if (bl) break block12;
                    }
                    return;
                }
                object2 = ChangeType.UPDATED;
            }
            this.b((Context)object, (String)object3, (ChangeType)((Object)object2));
        }
    }
}

