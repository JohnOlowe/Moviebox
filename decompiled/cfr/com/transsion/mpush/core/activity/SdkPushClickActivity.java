/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.activity;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.api.PermanentPushMessage;
import com.transsion.mpush.core.activity.SdkPushClickActivity$handleIntent$3;
import com.transsion.mpush.core.features.PermanentPushFeature;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import ln.a;
import ln.b;

public final class SdkPushClickActivity
extends Activity {
    private final n0 a;

    public SdkPushClickActivity() {
        Object object = l2.b(null, 1, null);
        i0 i02 = y0.b();
        this.a = object = o0.a(object.plus(i02));
    }

    private final String b(Object object) {
        boolean bl = object instanceof String;
        object = bl ? (String)object : (!((bl = object instanceof CharSequence) || (bl = object instanceof Number) || (bl = object instanceof Boolean) || (bl = object instanceof Character)) ? null : object.toString());
        return object;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void c(Intent intent) {
        Exception exception522;
        Object object;
        int n8;
        String string2;
        int n9;
        Object object2;
        Object object3;
        Class<PermanentPushFeature> clazz;
        String[] stringArray;
        String string3;
        Object object4;
        block33: {
            int n10;
            int n11;
            Object object5;
            String[] stringArray2;
            int n12;
            boolean bl;
            Object object6;
            Object object7;
            Object object8;
            Object object9;
            SdkPushClickActivity sdkPushClickActivity;
            block35: {
                int n13;
                block34: {
                    String[] stringArray3;
                    boolean bl2;
                    block32: {
                        block31: {
                            String string4;
                            Object object10;
                            int n14;
                            String[] stringArray4;
                            String string5;
                            Object object11;
                            block29: {
                                sdkPushClickActivity = this;
                                object4 = intent;
                                string3 = "\uff0c\u5f02\u5e38\uff1a";
                                object9 = "msg_id";
                                object8 = intent.getStringExtra((String)object9);
                                if (object8 == null) {
                                    return;
                                }
                                object9 = "msg_uri";
                                object7 = intent.getStringExtra((String)object9);
                                stringArray = "is_permanent";
                                object6 = null;
                                bl2 = intent.getBooleanExtra((String)stringArray, false);
                                object9 = bl2 ? "\u5e38\u9a7b\u6d88\u606f" : "\u672c\u5730\u6d88\u606f";
                                clazz = lg.a.a;
                                object3 = new StringBuilder();
                                ((StringBuilder)object3).append("\u3010\u70b9\u51fb\u5904\u7406\u3011\u6536\u5230\u901a\u77e5\u70b9\u51fb\u4e8b\u4ef6\uff0c\u6d88\u606fID\uff1a");
                                ((StringBuilder)object3).append((String)object8);
                                ((StringBuilder)object3).append("\uff0c\u6d88\u606f\u7c7b\u578b\uff1a");
                                ((StringBuilder)object3).append((String)object9);
                                object9 = "\uff0c\u8df3\u8f6c\u94fe\u63a5\uff1a";
                                ((StringBuilder)object3).append((String)object9);
                                ((StringBuilder)object3).append((String)object7);
                                object2 = ((StringBuilder)object3).toString();
                                n9 = 4;
                                string2 = null;
                                object3 = "M_PUSH_SDK";
                                n8 = 0;
                                object = null;
                                a$a.l((a$a)((Object)clazz), (String)object3, (String)object2, false, n9, null);
                                object11 = new LinkedHashMap();
                                try {
                                    object9 = Result.Companion;
                                    object9 = intent.getExtras();
                                    object9 = Result.constructor-impl(object9);
                                }
                                catch (Throwable throwable) {
                                    clazz = Result.Companion;
                                    object9 = Result.constructor-impl(ResultKt.a(throwable));
                                }
                                bl = Result.isFailure-impl(object9);
                                if (bl) {
                                    n13 = 0;
                                    object9 = null;
                                }
                                clazz = object9;
                                clazz = (Bundle)object9;
                                if (clazz != null) {
                                    object9 = ((BaseBundle)((Object)clazz)).keySet();
                                    Intrinsics.g(object9, "keySet(...)");
                                    object9 = (Iterable)object9;
                                    object3 = object9.iterator();
                                    while ((n13 = object3.hasNext()) != 0) {
                                        object2 = object9 = object3.next();
                                        object2 = (String)object9;
                                        try {
                                            object9 = Result.Companion;
                                            object9 = ((BaseBundle)((Object)clazz)).get((String)object2);
                                            object9 = Result.constructor-impl(object9);
                                        }
                                        catch (Throwable throwable) {
                                            object = Result.Companion;
                                            object9 = Result.constructor-impl(ResultKt.a(throwable));
                                        }
                                        n8 = Result.isFailure-impl(object9) ? 1 : 0;
                                        if (n8 != 0) {
                                            n13 = 0;
                                            object9 = null;
                                        }
                                        if (object9 == null || (object9 = sdkPushClickActivity.b(object9)) == null) continue;
                                        object11.put(object2, object9);
                                    }
                                }
                                object9 = lg.a.a;
                                string5 = "M_PUSH_SDK";
                                clazz = new StringBuilder();
                                object3 = "\u3010\u70b9\u51fb\u5904\u7406\u3011\u5f00\u59cb\u4e0a\u62a5\u70b9\u51fb\u57cb\u70b9\uff0c\u6d88\u606fID\uff1a";
                                ((StringBuilder)((Object)clazz)).append((String)object3);
                                ((StringBuilder)((Object)clazz)).append((String)object8);
                                clazz = ((StringBuilder)((Object)clazz)).toString();
                                stringArray4 = new String[]{clazz};
                                n14 = 4;
                                a$a.r((a$a)object9, string5, stringArray4, false, n14, null);
                                boolean bl3 = ((Intent)object4).getBooleanExtra((String)stringArray, false);
                                clazz = "channel_id";
                                string2 = ((Intent)object4).getStringExtra((String)((Object)clazz));
                                clazz = "msg_source";
                                stringArray3 = ((Intent)object4).getStringExtra((String)((Object)clazz));
                                if (!bl3) break block29;
                                n12 = 1;
                                string5 = null;
                                bl = false;
                                clazz = null;
                                stringArray4 = null;
                                stringArray = object;
                                object3 = object7;
                                object2 = object8;
                                object6 = object;
                                n8 = 0;
                                object = null;
                                object10 = object11;
                                object11 = stringArray3;
                                n9 = 0;
                                stringArray3 = null;
                                string4 = string2;
                                try {
                                    stringArray(0, (String)object7, (String)object8, null, null, n12, null);
                                    stringArray = b.a;
                                    stringArray3 = string2;
                                    stringArray.h(sdkPushClickActivity, (PermanentPushMessage)object6, string2, (String)object11);
                                    string5 = "M_PUSH_SDK";
                                    stringArray = new StringBuilder();
                                    clazz = "\u3010\u70b9\u51fb\u5904\u7406\u3011\u5e38\u9a7b\u6d88\u606f\u70b9\u51fb\u57cb\u70b9\u5df2\u4e0a\u62a5\uff0c\u6d88\u606fID\uff1a";
                                    stringArray.append((String)((Object)clazz));
                                    stringArray.append((String)object8);
                                    stringArray = stringArray.toString();
                                    stringArray4 = new String[]{stringArray};
                                    n14 = 4;
                                    a$a.r((a$a)object9, string5, stringArray4, false, n14, null);
                                    break block30;
                                }
                                catch (Exception exception2) {
                                    stringArray2 = object7;
                                    object4 = object8;
                                    object5 = object10;
                                    break block31;
                                }
                            }
                            object10 = object11;
                            object11 = stringArray3;
                            stringArray3 = string2;
                            stringArray = "push_message";
                            stringArray = ((Intent)object4).getParcelableExtra((String)stringArray);
                            if ((stringArray = (LocalPushMessage)stringArray) != null) {
                                block30: {
                                    clazz = b.a;
                                    ((b)((Object)clazz)).g(sdkPushClickActivity, (LocalPushMessage)stringArray, string2, (String)object11);
                                    string5 = "M_PUSH_SDK";
                                    stringArray = new StringBuilder();
                                    clazz = "\u3010\u70b9\u51fb\u5904\u7406\u3011\u672c\u5730\u6d88\u606f\u70b9\u51fb\u57cb\u70b9\u5df2\u4e0a\u62a5\uff0c\u6d88\u606fID\uff1a";
                                    stringArray.append((String)((Object)clazz));
                                    stringArray.append((String)object8);
                                    stringArray = stringArray.toString();
                                    stringArray4 = new String[]{stringArray};
                                    n14 = 4;
                                    a$a.r((a$a)object9, string5, stringArray4, false, n14, null);
                                }
                                stringArray2 = object7;
                                object4 = object8;
                                object5 = object10;
                                break block32;
                            } else {
                                string5 = "M_PUSH_SDK";
                                stringArray = new StringBuilder();
                                clazz = "\u3010\u70b9\u51fb\u5904\u7406\u3011PushMessage\u5bf9\u8c61\u4e22\u5931\uff0c\u4f7f\u7528\u964d\u7ea7\u5904\u7406\uff0c\u6d88\u606fID\uff1a";
                                stringArray.append((String)((Object)clazz));
                                stringArray.append((String)object8);
                                stringArray4 = stringArray.toString();
                                n14 = 4;
                                a$a.l((a$a)object9, string5, (String)stringArray4, false, n14, null);
                                object9 = "msg_type";
                                object9 = ((Intent)object4).getStringExtra((String)object9);
                                stringArray = "msg_style";
                                string4 = ((Intent)object4).getStringExtra((String)stringArray);
                                int n15 = 261229;
                                bl = false;
                                clazz = null;
                                object2 = null;
                                n8 = 0;
                                object = null;
                                string2 = null;
                                long l8 = 0L;
                                stringArray = object11;
                                object3 = object10;
                                string5 = null;
                                long l9 = 0L;
                                n14 = 0;
                                object10 = null;
                                stringArray = object6;
                                object5 = object3;
                                object3 = object8;
                                String[] stringArray5 = stringArray3;
                                stringArray3 = object7;
                                Object object12 = object6;
                                object6 = object11;
                                stringArray2 = object7;
                                object7 = string4;
                                object4 = object8;
                                object8 = object9;
                                try {
                                    stringArray = new LocalPushMessage(0, (String)object3, null, null, (String)stringArray3, null, null, (String)object11, string4, (String)object9, l8, 0, l9, false, false, null, false, 0, n15, null);
                                    object9 = b.a;
                                    clazz = object11;
                                    stringArray = stringArray5;
                                    object3 = object12;
                                    ((b)object9).g(sdkPushClickActivity, (LocalPushMessage)object12, (String)stringArray5, (String)object11);
                                    break block32;
                                }
                                catch (Exception exception3) {
                                    break block31;
                                }
                            }
                            catch (Exception exception4) {
                                stringArray2 = object7;
                                object4 = object8;
                                object5 = object11;
                            }
                        }
                        stringArray = lg.a.a;
                        clazz = new StringBuilder();
                        ((StringBuilder)((Object)clazz)).append("\u3010\u70b9\u51fb\u5904\u7406\u3011\u57cb\u70b9\u4e0a\u62a5\u5f02\u5e38\uff0c\u6d88\u606fID\uff1a");
                        ((StringBuilder)((Object)clazz)).append((String)object4);
                        ((StringBuilder)((Object)clazz)).append(string3);
                        ((StringBuilder)((Object)clazz)).append(object9);
                        object3 = ((StringBuilder)((Object)clazz)).toString();
                        n8 = 4;
                        n9 = 0;
                        stringArray3 = null;
                        clazz = "M_PUSH_SDK";
                        object2 = null;
                        a$a.l((a$a)stringArray, (String)((Object)clazz), (String)object3, false, n8, null);
                        ((Throwable)object9).printStackTrace();
                    }
                    n13 = object4.length();
                    if (n13 > 0) {
                        stringArray = sdkPushClickActivity.a;
                        object2 = new SdkPushClickActivity$handleIntent$3((String)object4, sdkPushClickActivity, null);
                        n8 = 3;
                        n9 = 0;
                        stringArray3 = null;
                        bl = false;
                        clazz = null;
                        object3 = null;
                        i.d((n0)stringArray, null, null, (Function2)object2, n8, null);
                    }
                    if (!bl2) break block34;
                    stringArray = object4;
                    object4 = intent;
                    object9 = intent.getStringExtra("permanent_id");
                    if (object9 != null && (n11 = object9.length()) != 0) {
                        object4 = ln.a.a;
                        clazz = PermanentPushFeature.class;
                        if ((object4 = (PermanentPushFeature)((a)object4).e(clazz)) != null) {
                            ((PermanentPushFeature)object4).j((String)object9);
                        }
                    }
                    break block35;
                }
                stringArray = object4;
                object4 = intent;
                object9 = "notification_id";
                bl = false;
                clazz = null;
                n13 = intent.getIntExtra((String)object9, 0);
                if (n13 != 0) {
                    clazz = lg.a.a;
                    object4 = new StringBuilder();
                    ((StringBuilder)object4).append("SdkPushClickActivity: clearing notification id=");
                    ((StringBuilder)object4).append(n13);
                    object2 = ((StringBuilder)object4).toString();
                    n9 = 4;
                    string2 = null;
                    object3 = "M_PUSH_SDK";
                    n8 = 0;
                    object = null;
                    a$a.f((a$a)((Object)clazz), (String)object3, (String)object2, false, n9, null);
                    sdkPushClickActivity.a(sdkPushClickActivity, n13);
                }
            }
            try {
                object9 = lg.a.a;
                object6 = "M_PUSH_SDK";
                object4 = new StringBuilder();
                clazz = "\u3010\u70b9\u51fb\u5904\u7406\u3011\u5f00\u59cb\u8def\u7531\u8df3\u8f6c\uff0c\u6d88\u606fID\uff1a";
                ((StringBuilder)object4).append((String)((Object)clazz));
                ((StringBuilder)object4).append((String)stringArray);
                clazz = "\uff0c\u94fe\u63a5\uff1a";
                ((StringBuilder)object4).append((String)((Object)clazz));
                clazz = stringArray2;
                ((StringBuilder)object4).append((String)stringArray2);
                object4 = ((StringBuilder)object4).toString();
                object7 = new String[]{object4};
                n10 = 4;
                n12 = 0;
                object8 = null;
                a$a.r((a$a)object9, (String)object6, object7, false, n10, null);
                object4 = ln.a.a;
                object4 = ((a)object4).h();
                if (object4 != null) {
                    object6 = "M_PUSH_SDK";
                    object3 = "\u3010\u70b9\u51fb\u5904\u7406\u3011\u4f7f\u7528\u81ea\u5b9a\u4e49\u8def\u7531\u5904\u7406\u5668";
                    object7 = new String[]{object3};
                    n10 = 4;
                    n12 = 0;
                    object8 = null;
                    a$a.r((a$a)object9, (String)object6, object7, false, n10, null);
                    object3 = object5;
                    object4.onHandleRoute(sdkPushClickActivity, (String)stringArray2, (Map)object5);
                    return;
                }
            }
            catch (Exception exception522) {
                break block33;
            }
            object3 = object5;
            if (stringArray2 != null && (n11 = stringArray2.length()) != 0) {
                object6 = "M_PUSH_SDK";
                object4 = "\u3010\u70b9\u51fb\u5904\u7406\u3011\u4f7f\u7528\u9ed8\u8ba4Intent\u8def\u7531";
                object7 = new String[]{object4};
                n10 = 4;
                n12 = 0;
                object8 = null;
                a$a.r((a$a)object9, (String)object6, object7, false, n10, null);
                object4 = "android.intent.action.VIEW";
                clazz = Uri.parse((String)stringArray2);
                object9 = new Intent((String)object4, (Uri)((Object)clazz));
                n11 = 0x10000000;
                ((Intent)object9).addFlags(n11);
                object4 = object5.entrySet();
                object4 = object4.iterator();
                while (true) {
                    if (!(bl = object4.hasNext())) {
                        ((Context)sdkPushClickActivity).startActivity((Intent)object9);
                        return;
                    }
                    clazz = object4.next();
                    clazz = (Map.Entry)((Object)clazz);
                    object3 = clazz.getKey();
                    object3 = (String)object3;
                    clazz = clazz.getValue();
                    clazz = (String)((Object)clazz);
                    ((Intent)object9).putExtra((String)object3, (String)((Object)clazz));
                }
            }
            object6 = "M_PUSH_SDK";
            object7 = "\u3010\u70b9\u51fb\u5904\u7406\u3011\u8df3\u8f6c\u94fe\u63a5\u4e3a\u7a7a\uff0c\u8df3\u8fc7\u8def\u7531";
            n10 = 4;
            n12 = 0;
            object8 = null;
            a$a.f((a$a)object9, (String)object6, (String)object7, false, n10, null);
            return;
        }
        clazz = lg.a.a;
        object4 = new StringBuilder();
        ((StringBuilder)object4).append("\u3010\u70b9\u51fb\u5904\u7406\u3011\u8def\u7531\u8df3\u8f6c\u5f02\u5e38\uff0c\u6d88\u606fID\uff1a");
        ((StringBuilder)object4).append((String)stringArray);
        ((StringBuilder)object4).append(string3);
        ((StringBuilder)object4).append(exception522);
        object2 = ((StringBuilder)object4).toString();
        n9 = 4;
        string2 = null;
        object3 = "M_PUSH_SDK";
        n8 = 0;
        object = null;
        a$a.l((a$a)((Object)clazz), (String)object3, (String)object2, false, n9, null);
        exception522.printStackTrace();
    }

    public final void a(Context object, int n8) {
        if (object == null) {
            return;
        }
        String string2 = "notification";
        boolean bl = (object = ((Context)object).getSystemService(string2)) instanceof NotificationManager;
        if ((object = bl ? (NotificationManager)object : null) == null) {
            return;
        }
        try {
            ((NotificationManager)object).cancel(n8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    protected void onCreate(Bundle parcelable) {
        super.onCreate((Bundle)parcelable);
        parcelable = this.getIntent();
        Intrinsics.g(parcelable, "getIntent(...)");
        this.c((Intent)parcelable);
        this.finish();
    }

    protected void onDestroy() {
        super.onDestroy();
        o0.d(this.a, null, 1, null);
    }

    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent != null) {
            this.c(intent);
        }
        this.finish();
    }
}

