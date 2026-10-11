/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.seek;

import android.content.Context;
import com.transsion.mpush.api.INotificationRenderer;
import com.transsion.mpush.api.IPushFeature;
import com.transsion.mpush.api.IPushFeature$DefaultImpls;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.config.PushMsgType;
import com.transsion.mpush.core.renderer.AbsNotificationRenderer;
import com.transsion.mpush.core.utils.PushPreference;
import com.transsion.push.feature.seek.SeekPushFeature$a;
import com.transsion.push.feature.seek.SeekPushFeature$onTrigger$1;
import com.transsion.push.feature.seek.b;
import java.util.Collection;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

public final class SeekPushFeature
implements IPushFeature {
    public static final SeekPushFeature$a d;
    private Context a;
    private final n0 b;
    private INotificationRenderer c;

    static {
        SeekPushFeature$a seekPushFeature$a;
        d = seekPushFeature$a = new SeekPushFeature$a(null);
    }

    public SeekPushFeature() {
        Object object = l2.b(null, 1, null);
        i0 i02 = y0.b();
        this.b = object = o0.a(object.plus(i02));
        this.c = object = new b();
    }

    public static final /* synthetic */ void a(SeekPushFeature seekPushFeature, int n8) {
        seekPushFeature.b(n8);
    }

    private final void b(int n8) {
        boolean bl;
        Object object = d;
        Object object2 = this.a;
        String string2 = "context";
        Object object3 = null;
        if (object2 == null) {
            Intrinsics.z(string2);
            bl = false;
            object2 = null;
        }
        if ((n8 = (int)(((SeekPushFeature$a)object).a((Context)object2) ? 1 : 0)) != 0) {
            a$a.f(lg.a.a, "PushRegisterManager", "\u3010\u6c42\u7247\u63a8\u9001\u3011\u5f53\u5929\u5df2\u5c55\u793a\uff0c\u8df3\u8fc7", false, 4, null);
            return;
        }
        object = PushPreference.a;
        object2 = this.a;
        if (object2 == null) {
            Intrinsics.z(string2);
            bl = false;
            object2 = null;
        }
        object2 = object = ((PushPreference)object).h((Context)object2);
        object2 = (Collection)object;
        if (object2 != null && !(bl = object2.isEmpty())) {
            int n9;
            String string3;
            Object object4;
            block10: {
                object = ((Iterable)object).iterator();
                while (bl = object.hasNext()) {
                    int n10;
                    object4 = object2 = object.next();
                    object4 = (LocalPushMessage)object2;
                    if (object4 == null || (string3 = ((LocalPushMessage)object4).getDeeplink()) == null || ((string3 = ((LocalPushMessage)object4).getTitle()) == null || (n10 = string3.length()) == 0) && ((object4 = ((LocalPushMessage)object4).getDesc()) == null || (n9 = object4.length()) == 0)) {
                        continue;
                    }
                    break block10;
                }
                bl = false;
                object2 = null;
            }
            if ((object2 = (LocalPushMessage)object2) == null) {
                a$a.f(lg.a.a, "PushRegisterManager", "\u3010\u6c42\u7247\u63a8\u9001\u3011\u65e0\u6709\u6548\u6d88\u606f", false, 4, null);
                return;
            }
            object = PushMsgType.SUBJECT_SEEKING.getType();
            ((LocalPushMessage)object2).setType((String)object);
            object4 = lg.a.a;
            object = ((LocalPushMessage)object2).getMessageId();
            string3 = ((LocalPushMessage)object2).getTitle();
            String[] stringArray = new StringBuilder();
            stringArray.append("\u3010\u6c42\u7247\u63a8\u9001\u3011\u51c6\u5907\u5c55\u793a\uff0c\u6d88\u606fID\uff1a");
            stringArray.append((String)object);
            stringArray.append("\uff0c\u6807\u9898\uff1a");
            stringArray.append(string3);
            object = stringArray.toString();
            stringArray = new String[]{object};
            int n11 = 4;
            string3 = "PushRegisterManager";
            a$a.r((a$a)object4, string3, stringArray, false, n11, null);
            object = ln.b.a;
            object4 = this.a;
            if (object4 == null) {
                Intrinsics.z(string2);
                n9 = 0;
                object4 = null;
            }
            ((ln.b)object).j((Context)object4, (LocalPushMessage)object2);
            object = this.c;
            object4 = this.a;
            if (object4 == null) {
                Intrinsics.z(string2);
            } else {
                object3 = object4;
            }
            object.show((Context)object3, (LocalPushMessage)object2);
            return;
        }
        a$a.f(lg.a.a, "PushRegisterManager", "\u3010\u6c42\u7247\u63a8\u9001\u3011seekingItems \u7f13\u5b58\u4e3a\u7a7a", false, 4, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void c() {
        Object object;
        Object object2;
        Object object3;
        block6: {
            Throwable throwable2;
            block5: {
                block4: {
                    block3: {
                        object3 = this.c;
                        boolean bl = object3 instanceof b;
                        object2 = null;
                        if (!bl) return;
                        object3 = (b)object3;
                        if (object3 == null) {
                            return;
                        }
                        try {
                            object = Result.Companion;
                            object = this.a;
                            if (object != null) break block3;
                            object = "context";
                            Intrinsics.z((String)object);
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    object2 = object;
                }
                ((AbsNotificationRenderer)object3).l((Context)object2);
                object3 = Unit.a;
                object3 = Result.constructor-impl(object3);
                break block6;
            }
            object = Result.Companion;
            object3 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object3 = Result.exceptionOrNull-impl(object3);
        if (object3 == null) return;
        object = lg.a.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("\u3010\u6c42\u7247\u63a8\u9001\u3011\u9884\u521b\u5efa\u901a\u77e5\u6e20\u9053\u5931\u8d25\uff1a");
        ((StringBuilder)object2).append(object3);
        String string2 = ((StringBuilder)object2).toString();
        int n8 = 4;
        object2 = "PushRegisterManager";
        a$a.l((a$a)object, (String)object2, string2, false, n8, null);
    }

    public void destroy() {
        o0.d(this.b, null, 1, null);
    }

    public void init(Context context) {
        Intrinsics.h(context, "context");
        this.a = context;
        this.c();
    }

    public void onMessageReceive(String string2, Object object) {
        IPushFeature$DefaultImpls.onMessageReceive(this, string2, object);
    }

    public void onTrigger(int n8) {
        int n9 = 4;
        if (n8 != n9 && n8 != (n9 = 1) && n8 != (n9 = 2)) {
            return;
        }
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\u3010\u6c42\u7247\u63a8\u9001\u3011\u6536\u5230\u89e6\u53d1\u4e8b\u4ef6\uff0c\u89e6\u53d1\u6e90\uff1a");
        stringBuilder.append(n8);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "PushRegisterManager", string2, false, 4, null);
        n0 n02 = this.b;
        SeekPushFeature$onTrigger$1 seekPushFeature$onTrigger$1 = new SeekPushFeature$onTrigger$1(this, n8, null);
        i.d(n02, null, null, seekPushFeature$onTrigger$1, 3, null);
    }

    public boolean refreshMessage(Object object) {
        Object object2;
        Object object3 = "message";
        Intrinsics.h(object, (String)object3);
        boolean bl = object instanceof LocalPushMessage;
        if (bl && (bl = Intrinsics.c(object3 = ((LocalPushMessage)(object = (LocalPushMessage)object)).getType(), object2 = PushMsgType.SUBJECT_SEEKING.getType()))) {
            object3 = this.c;
            object2 = this.a;
            if (object2 == null) {
                Intrinsics.z("context");
                object2 = null;
            }
            object3.show((Context)object2, (LocalPushMessage)object);
            return true;
        }
        return false;
    }
}

