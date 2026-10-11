/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.renderer;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.transsion.mpush.R$id;
import com.transsion.mpush.R$layout;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.config.PushSdkConfig;
import com.transsion.mpush.core.renderer.AbsNotificationRenderer;
import com.transsion.mpush.core.renderer.l;
import com.transsion.mpush.core.renderer.m;
import com.transsion.mpush.core.renderer.n;
import com.transsion.mpush.core.renderer.o;
import com.transsion.mpush.core.renderer.p;
import com.transsion.mpush.core.renderer.q;
import com.transsion.mpush.core.renderer.r;
import com.transsion.mpush.core.utils.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import ln.a;

public final class s
extends AbsNotificationRenderer {
    private final Lazy e;
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;
    private final Lazy i;
    private final Lazy j;
    private final Lazy k;

    public s() {
        Object object = new l();
        this.e = object = LazyKt.b((Function0)object);
        object = new m();
        this.f = object = LazyKt.b((Function0)object);
        object = new n();
        this.g = object = LazyKt.b((Function0)object);
        object = new o();
        this.h = object = LazyKt.b((Function0)object);
        object = new p();
        this.i = object = LazyKt.b((Function0)object);
        object = new q();
        this.j = object = LazyKt.b((Function0)object);
        object = new r(this);
        this.k = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ int H() {
        return s.O();
    }

    public static /* synthetic */ int I() {
        return s.S();
    }

    public static /* synthetic */ int J() {
        return s.Q();
    }

    public static /* synthetic */ int K(s s8) {
        return s.e0(s8);
    }

    public static /* synthetic */ int L() {
        return s.P();
    }

    public static /* synthetic */ int M() {
        return s.T();
    }

    public static /* synthetic */ float N() {
        return s.R();
    }

    private static final int O() {
        return a0.a(100.0f);
    }

    private static final int P() {
        return a0.a(168.0f);
    }

    private static final int Q() {
        return a0.a(40.0f);
    }

    private static final float R() {
        return a0.a(4.0f);
    }

    private static final int S() {
        return a0.a(56.0f);
    }

    private static final int T() {
        return a0.a(71.0f);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private final Bitmap U(Context object, Bitmap object2, boolean bl) {
        void var3_5;
        int n8 = bl ? this.a0() : this.b0();
        int n9 = n8;
        if (bl) {
            int n10 = this.V();
        } else {
            int n11 = this.W();
        }
        c c9 = c.a;
        PushSdkConfig pushSdkConfig = a.a.i();
        int n12 = pushSdkConfig.getDefaultImgRes();
        float f9 = this.X();
        int n13 = (int)f9;
        int n14 = 64;
        object = c.b(c9, (Context)object, (Bitmap)object2, n9, (int)var3_5, n12, n13, false, n14, null);
        if (object != null) return object;
        return object2;
    }

    private final int V() {
        return ((Number)this.e.getValue()).intValue();
    }

    private final int W() {
        return ((Number)this.f.getValue()).intValue();
    }

    private final float X() {
        return ((Number)this.g.getValue()).floatValue();
    }

    private final int Y() {
        return ((Number)this.h.getValue()).intValue();
    }

    private final int Z() {
        return ((Number)this.i.getValue()).intValue();
    }

    private final int a0() {
        return ((Number)this.j.getValue()).intValue();
    }

    private final int b0() {
        return ((Number)this.k.getValue()).intValue();
    }

    /*
     * WARNING - void declaration
     */
    private final Bitmap c0(Context object, Bitmap object2, boolean bl) {
        void var3_5;
        if (bl) {
            int n8 = this.Y();
        } else {
            int n9 = this.V();
        }
        int n10 = this.Z();
        c c9 = c.a;
        PushSdkConfig pushSdkConfig = a.a.i();
        int n11 = pushSdkConfig.getDefaultImgRes();
        float f9 = this.X();
        int n12 = (int)f9;
        int n13 = 64;
        object = c.b(c9, (Context)object, (Bitmap)object2, (int)var3_5, n10, n11, n12, false, n13, null);
        if (object != null) {
            object2 = object;
        }
        return object2;
    }

    private final boolean d0(LocalPushMessage localPushMessage) {
        return Intrinsics.c(localPushMessage.getStyle(), "101") ^ true;
    }

    private static final int e0(s s8) {
        int n8 = y.e();
        int n9 = s8.V();
        return n8 - n9;
    }

    public void q(Context object, RemoteViews remoteViews, RemoteViews remoteViews2, LocalPushMessage object2, Bitmap bitmap2, Object object3) {
        Intrinsics.h(object, "context");
        object3 = "message";
        Intrinsics.h(object2, (String)object3);
        boolean bl = this.d0((LocalPushMessage)object2);
        a$a a$a = lg.a.a;
        Object object4 = ((LocalPushMessage)object2).getMessageId();
        Object object5 = bl ? "\u7ad6\u5c4f" : "\u6a2a\u5c4f";
        String[] stringArray = new StringBuilder();
        stringArray.append("\u3010\u672c\u5730\u6e32\u67d3\u3011\u5f00\u59cb\u7ed1\u5b9a\u81ea\u5b9a\u4e49\u89c6\u56fe\uff0c\u6d88\u606fID\uff1a");
        stringArray.append((String)object4);
        stringArray.append("\uff0c\u7c7b\u578b\uff1a");
        stringArray.append((String)object5);
        object4 = stringArray.toString();
        stringArray = new String[]{object4};
        int n8 = 4;
        object5 = "M_PUSH_SDK";
        object4 = a$a;
        a$a.r(a$a, (String)object5, stringArray, false, n8, null);
        if (remoteViews2 != null) {
            int n9 = R$id.push_notification_title;
            object5 = ((LocalPushMessage)object2).getTitle();
            remoteViews2.setTextViewText(n9, (CharSequence)object5);
            n9 = R$id.push_notification_content;
            object5 = ((LocalPushMessage)object2).getDesc();
            remoteViews2.setTextViewText(n9, (CharSequence)object5);
            n9 = R$id.push_notification_cimage;
            object5 = this.U((Context)object, bitmap2, bl);
            remoteViews2.setImageViewBitmap(n9, (Bitmap)object5);
        }
        if (remoteViews != null) {
            int n10 = R$id.push_notification_title;
            object2 = ((LocalPushMessage)object2).getTitle();
            remoteViews.setTextViewText(n10, (CharSequence)object2);
            n10 = R$id.push_notification_cimage;
            object = this.c0((Context)object, bitmap2, bl);
            remoteViews.setImageViewBitmap(n10, (Bitmap)object);
        }
        stringArray = new String[]{"\u3010\u672c\u5730\u6e32\u67d3\u3011\u89c6\u56fe\u7ed1\u5b9a\u5b8c\u6210"};
        object4 = a$a;
        a$a.r(a$a, "M_PUSH_SDK", stringArray, false, 4, null);
    }

    public Integer v(LocalPushMessage object) {
        String string2 = "message";
        Intrinsics.h(object, string2);
        int n8 = this.d0((LocalPushMessage)object);
        if (n8 != 0) {
            n8 = R$layout.push_sdk_notification_portrait_collapsed;
            object = n8;
        } else {
            n8 = R$layout.push_sdk_notification_collapsed;
            object = n8;
        }
        return object;
    }

    public Integer w(LocalPushMessage object) {
        String string2 = "message";
        Intrinsics.h(object, string2);
        int n8 = this.d0((LocalPushMessage)object);
        if (n8 != 0) {
            n8 = R$layout.push_sdk_notification_portrait;
            object = n8;
        } else {
            n8 = R$layout.push_sdk_notification_landscape;
            object = n8;
        }
        return object;
    }
}

