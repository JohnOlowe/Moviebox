package com.transsion.mpush.core.renderer;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import com.blankj.utilcode.util.Utils;
import com.transsion.mpush.R$dimen;
import com.transsion.mpush.R$id;
import com.transsion.mpush.R$layout;
import com.transsion.mpush.api.PermanentPushMessage;
import com.transsion.mpush.core.config.PermanentConfig;
import com.transsion.mpush.core.utils.c;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import ln.a;

/* compiled from: source */
public final class v extends AbsPermanentNotificationRenderer {

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f56471i = LazyKt.b(new t());

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f56472j = LazyKt.b(new u());

    /* renamed from: k  reason: collision with root package name */
    private final Integer[] f56473k = {Integer.valueOf(R$id.imageIv1), Integer.valueOf(R$id.imageIv2), Integer.valueOf(R$id.imageIv3), Integer.valueOf(R$id.imageIv4), Integer.valueOf(R$id.imageIv5), Integer.valueOf(R$id.imageIv6), Integer.valueOf(R$id.imageIv7), Integer.valueOf(R$id.imageIv8), Integer.valueOf(R$id.imageIv9), Integer.valueOf(R$id.imageIv10)};

    private final int N() {
        return ((Number) this.f56472j.getValue()).intValue();
    }

    private final int O() {
        return ((Number) this.f56471i.getValue()).intValue();
    }

    /* access modifiers changed from: private */
    public static final int P() {
        return (int) Utils.a().getResources().getDimension(R$dimen.push_permanent_image_height);
    }

    /* access modifiers changed from: private */
    public static final int Q() {
        return (int) Utils.a().getResources().getDimension(R$dimen.push_permanent_image_width);
    }

    private final Bitmap R(Bitmap bitmap) {
        try {
            c cVar = c.f56514a;
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            return c.b(cVar, a11, bitmap, O(), N(), a.f62636a.i().getDefaultImgRes(), cVar.c(4.0f), false, 64, (Object) null);
        } catch (Exception e11) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.l(aVar, "M_PUSH_SDK", "toResizeBitmap: failed " + e11, false, 4, (Object) null);
            return null;
        }
    }

    public Integer A(List list) {
        Intrinsics.h(list, "messages");
        return Integer.valueOf(R$layout.push_notification_permanent_big);
    }

    public void s(Context context, RemoteViews remoteViews, RemoteViews remoteViews2, List list, List list2, PermanentConfig permanentConfig) {
        String str;
        String str2;
        Bitmap R;
        Bitmap bitmap;
        PendingIntent pendingIntent;
        RemoteViews remoteViews3 = remoteViews;
        RemoteViews remoteViews4 = remoteViews2;
        List list3 = list;
        List list4 = list2;
        Intrinsics.h(context, "context");
        Intrinsics.h(list3, "messages");
        Intrinsics.h(list4, "bitmaps");
        a.C0299a.r(lg.a.f27369a, "M_PUSH_SDK", new String[]{"【常驻渲染】开始绑定自定义视图，消息数：" + list.size() + "，图片数：" + list2.size()}, false, 4, (Object) null);
        if (permanentConfig != null) {
            str = permanentConfig.getTitle();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            str2 = ((PermanentPushMessage) CollectionsKt.i0(list)).getTitle();
        } else {
            str2 = permanentConfig.getTitle();
        }
        if (str2 == null) {
            str2 = "";
        }
        if (remoteViews3 != null) {
            remoteViews3.setTextViewText(R$id.push_notification_title, str2);
        }
        if (remoteViews4 != null) {
            remoteViews4.setTextViewText(R$id.push_notification_title, str2);
        }
        int i11 = 0;
        int i12 = 0;
        for (Object next : list4) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                CollectionsKt.u();
            }
            Bitmap bitmap2 = (Bitmap) next;
            PermanentPushMessage permanentPushMessage = (PermanentPushMessage) CollectionsKt.l0(list3, i12);
            if (!(permanentPushMessage == null || (R = R(bitmap2)) == null)) {
                if (i12 >= 3 || remoteViews3 == null) {
                    bitmap = R;
                } else {
                    int intValue = this.f56473k[i12].intValue();
                    remoteViews3.setImageViewBitmap(intValue, R);
                    remoteViews3.setViewVisibility(intValue, i11);
                    bitmap = R;
                    remoteViews3.setOnClickPendingIntent(intValue, AbsPermanentNotificationRenderer.w(this, context, permanentPushMessage, (String) null, (String) null, 12, (Object) null));
                }
                if (remoteViews4 != null) {
                    Integer[] numArr = this.f56473k;
                    if (i12 < numArr.length) {
                        int intValue2 = numArr[i12].intValue();
                        remoteViews4.setImageViewBitmap(intValue2, bitmap);
                        remoteViews4.setViewVisibility(intValue2, 0);
                        if (i12 == this.f56473k.length - 1) {
                            pendingIntent = AbsPermanentNotificationRenderer.w(this, context, (PermanentPushMessage) null, B(), String.valueOf(i12), 2, (Object) null);
                        } else {
                            pendingIntent = AbsPermanentNotificationRenderer.w(this, context, permanentPushMessage, (String) null, (String) null, 12, (Object) null);
                        }
                        remoteViews4.setOnClickPendingIntent(intValue2, pendingIntent);
                    }
                }
            }
            list3 = list;
            i12 = i13;
            i11 = 0;
        }
        int length = this.f56473k.length;
        for (int size = list2.size(); size < length; size++) {
            if (size < 3 && remoteViews3 != null) {
                remoteViews3.setViewVisibility(this.f56473k[size].intValue(), 8);
            }
            if (remoteViews4 != null) {
                remoteViews4.setViewVisibility(this.f56473k[size].intValue(), 8);
            }
        }
        if (list2.size() <= 5) {
            if (remoteViews4 != null) {
                remoteViews4.setViewVisibility(R$id.content_layout_2, 8);
            }
        } else if (remoteViews4 != null) {
            remoteViews4.setViewVisibility(R$id.content_layout_2, 0);
        }
        a.C0299a.r(lg.a.f27369a, "M_PUSH_SDK", new String[]{"【常驻渲染】视图绑定完成"}, false, 4, (Object) null);
    }

    public Integer z(List list) {
        Intrinsics.h(list, "messages");
        return Integer.valueOf(R$layout.push_notification_permanent_small);
    }
}
