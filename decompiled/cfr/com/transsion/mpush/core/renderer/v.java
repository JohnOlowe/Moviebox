/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.renderer;

import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import com.blankj.utilcode.util.Utils;
import com.transsion.mpush.R$dimen;
import com.transsion.mpush.R$id;
import com.transsion.mpush.R$layout;
import com.transsion.mpush.api.PermanentPushMessage;
import com.transsion.mpush.core.config.PermanentConfig;
import com.transsion.mpush.core.config.PushSdkConfig;
import com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer;
import com.transsion.mpush.core.renderer.t;
import com.transsion.mpush.core.renderer.u;
import com.transsion.mpush.core.utils.c;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import ln.a;

public final class v
extends AbsPermanentNotificationRenderer {
    private final Lazy i;
    private final Lazy j;
    private final Integer[] k;

    public v() {
        Object object = new t();
        this.i = object = LazyKt.b((Function0)object);
        object = new u();
        this.j = object = LazyKt.b((Function0)object);
        object = R$id.imageIv1;
        Integer n8 = R$id.imageIv2;
        Integer n9 = R$id.imageIv3;
        Integer n10 = R$id.imageIv4;
        Integer n11 = R$id.imageIv5;
        Integer n12 = R$id.imageIv6;
        Integer n13 = R$id.imageIv7;
        Integer n14 = R$id.imageIv8;
        Integer n15 = R$id.imageIv9;
        Integer n16 = R$id.imageIv10;
        Integer[] integerArray = new Integer[]{object, n8, n9, n10, n11, n12, n13, n14, n15, n16};
        this.k = integerArray;
    }

    public static /* synthetic */ int L() {
        return v.Q();
    }

    public static /* synthetic */ int M() {
        return v.P();
    }

    private final int N() {
        return ((Number)this.j.getValue()).intValue();
    }

    private final int O() {
        return ((Number)this.i.getValue()).intValue();
    }

    private static final int P() {
        Resources resources = ((Context)Utils.a()).getResources();
        int n8 = R$dimen.push_permanent_image_height;
        return (int)resources.getDimension(n8);
    }

    private static final int Q() {
        Resources resources = ((Context)Utils.a()).getResources();
        int n8 = R$dimen.push_permanent_image_width;
        return (int)resources.getDimension(n8);
    }

    private final Bitmap R(Bitmap bitmap2) {
        Object object = c.a;
        Object object2 = Utils.a();
        Object object3 = "getApp(...)";
        Intrinsics.g(object2, (String)object3);
        int n8 = this.O();
        int n9 = this.N();
        object3 = a.a;
        object3 = ((a)object3).i();
        int n10 = ((PushSdkConfig)object3).getDefaultImgRes();
        float f9 = 4.0f;
        int n11 = ((c)object).c(f9);
        int n12 = 64;
        object3 = bitmap2;
        try {
            bitmap2 = c.b((c)object, (Context)object2, bitmap2, n8, n9, n10, n11, false, n12, null);
        }
        catch (Exception exception) {
            object = lg.a.a;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("toResizeBitmap: failed ");
            ((StringBuilder)object2).append(exception);
            object3 = ((StringBuilder)object2).toString();
            n9 = 4;
            n10 = 0;
            object2 = "M_PUSH_SDK";
            n8 = 0;
            a$a.l((a$a)object, (String)object2, (String)object3, false, n9, null);
            bitmap2 = null;
        }
        return bitmap2;
    }

    public Integer A(List list2) {
        Intrinsics.h(list2, "messages");
        return R$layout.push_notification_permanent_big;
    }

    public void s(Context object, RemoteViews object2, RemoteViews stringArray, List list2, List list3, PermanentConfig permanentConfig) {
        int n8;
        int n9;
        v v8 = this;
        RemoteViews remoteViews = object2;
        String[] stringArray2 = stringArray;
        Object object3 = list2;
        List list4 = list3;
        Intrinsics.h(object, "context");
        Intrinsics.h(list2, "messages");
        Intrinsics.h(list3, "bitmaps");
        Object object4 = lg.a.a;
        int n10 = list2.size();
        int n11 = list3.size();
        Object object5 = new StringBuilder();
        object5.append("\u3010\u5e38\u9a7b\u6e32\u67d3\u3011\u5f00\u59cb\u7ed1\u5b9a\u81ea\u5b9a\u4e49\u89c6\u56fe\uff0c\u6d88\u606f\u6570\uff1a");
        object5.append(n10);
        object5.append("\uff0c\u56fe\u7247\u6570\uff1a");
        object5.append(n11);
        Object object6 = object5.toString();
        object5 = new String[]{object6};
        int n12 = 4;
        Bitmap bitmap2 = null;
        Object object7 = "M_PUSH_SDK";
        int n13 = 0;
        Object object8 = null;
        a$a.r((a$a)object4, (String)object7, object5, false, n12, null);
        if (permanentConfig != null) {
            object6 = permanentConfig.getTitle();
        } else {
            n10 = 0;
            object6 = null;
        }
        object6 = object6 != null && (n10 = object6.length()) != 0 ? permanentConfig.getTitle() : ((PermanentPushMessage)CollectionsKt.i0(list2)).getTitle();
        if (object6 == null) {
            object6 = "";
        }
        if (remoteViews != null) {
            n9 = R$id.push_notification_title;
            remoteViews.setTextViewText(n9, (CharSequence)object6);
        }
        if (stringArray2 != null) {
            n9 = R$id.push_notification_title;
            stringArray2.setTextViewText(n9, (CharSequence)object6);
        }
        object6 = list4;
        object6 = list4;
        Iterator iterator = object6.iterator();
        int n14 = 0;
        int n15 = 0;
        while (true) {
            n10 = iterator.hasNext() ? 1 : 0;
            n9 = 3;
            if (n10 == 0) break;
            object6 = iterator.next();
            int n16 = n15 + 1;
            if (n15 < 0) {
                CollectionsKt.u();
            }
            object6 = (Bitmap)object6;
            Object object9 = object7 = CollectionsKt.l0((List)object3, n15);
            object9 = (PermanentPushMessage)object7;
            if (object9 != null && (bitmap2 = v8.R((Bitmap)object6)) != null) {
                if (n15 < n9 && remoteViews != null) {
                    n12 = v8.k[n15];
                    remoteViews.setImageViewBitmap(n12, bitmap2);
                    remoteViews.setViewVisibility(n12, 0);
                    int n17 = 12;
                    n8 = 0;
                    object5 = null;
                    n13 = 0;
                    object8 = null;
                    object6 = this;
                    object4 = object;
                    object7 = object9;
                    n14 = n12;
                    n12 = n17;
                    object3 = bitmap2;
                    bitmap2 = null;
                    object6 = AbsPermanentNotificationRenderer.w(this, (Context)object, (PermanentPushMessage)object9, null, null, n17, null);
                    remoteViews.setOnClickPendingIntent(n14, (PendingIntent)object6);
                } else {
                    object3 = bitmap2;
                }
                if (stringArray2 != null && n15 < (n9 = ((Integer[])(object6 = v8.k)).length)) {
                    n14 = object6[n15];
                    stringArray2.setImageViewBitmap(n14, (Bitmap)object3);
                    stringArray2.setViewVisibility(n14, 0);
                    object6 = v8.k;
                    n10 = ((Integer[])object6).length + -1;
                    if (n15 == n10) {
                        object5 = this.B();
                        object8 = String.valueOf(n15);
                        n12 = 2;
                        bitmap2 = null;
                        n11 = 0;
                        object7 = null;
                        object6 = this;
                        object4 = object;
                        object6 = AbsPermanentNotificationRenderer.w(this, (Context)object, null, (String)object5, (String)object8, n12, null);
                    } else {
                        n12 = 12;
                        bitmap2 = null;
                        n8 = 0;
                        object5 = null;
                        n13 = 0;
                        object8 = null;
                        object6 = this;
                        object4 = object;
                        object7 = object9;
                        object6 = AbsPermanentNotificationRenderer.w(this, (Context)object, (PermanentPushMessage)object9, null, null, n12, null);
                    }
                    stringArray2.setOnClickPendingIntent(n14, (PendingIntent)object6);
                }
            }
            object3 = list2;
            n15 = n16;
            n14 = 0;
        }
        n10 = list3.size();
        object7 = v8.k;
        n11 = ((Integer[])object7).length;
        while (true) {
            n8 = 8;
            if (n10 >= n11) break;
            if (n10 < n9 && remoteViews != null) {
                object8 = v8.k[n10];
                n13 = (Integer)object8;
                remoteViews.setViewVisibility(n13, n8);
            }
            if (stringArray2 != null) {
                object8 = v8.k[n10];
                n13 = (Integer)object8;
                stringArray2.setViewVisibility(n13, n8);
            }
            ++n10;
        }
        n10 = list3.size();
        if (n10 <= (n9 = 5)) {
            if (stringArray2 != null) {
                n10 = R$id.content_layout_2;
                stringArray2.setViewVisibility(n10, n8);
            }
        } else if (stringArray2 != null) {
            n10 = R$id.content_layout_2;
            n9 = 0;
            object4 = null;
            stringArray2.setViewVisibility(n10, 0);
        }
        object6 = lg.a.a;
        object4 = new String[]{"\u3010\u5e38\u9a7b\u6e32\u67d3\u3011\u89c6\u56fe\u7ed1\u5b9a\u5b8c\u6210"};
        object = object6;
        object2 = "M_PUSH_SDK";
        stringArray = object4;
        int n18 = 4;
        a$a.r((a$a)object6, (String)object2, object4, false, n18, null);
    }

    public Integer z(List list2) {
        Intrinsics.h(list2, "messages");
        return R$layout.push_notification_permanent_small;
    }
}

