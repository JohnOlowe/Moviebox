package com.transsion.mbwidget;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.transsion.mbwidget.utils.a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import org.mvel2.ast.ASTNode;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/transsion/mbwidget/PlayWidgetProvider;", "Landroid/appwidget/AppWidgetProvider;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/appwidget/AppWidgetManager;", "appWidgetManager", "", "appWidgetIds", "", "onUpdate", "(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V", "Landroid/content/Intent;", "intent", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "onDisabled", "(Landroid/content/Context;)V", "onEnabled", "a", "Companion", "DeskWidget_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PlayWidgetProvider extends AppWidgetProvider {

    /* renamed from: a  reason: collision with root package name */
    public static final Companion f55190a = new Companion((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0049, code lost:
            r0 = th;
            r10 = r10;
            r4 = r4;
            r3 = r3;
            r1 = r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x010a, code lost:
            r0 = th;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:39:0x010b, code lost:
            r1 = r4;
            r4 = r10;
            r3 = r11;
            r10 = r6;
         */
        /* JADX WARNING: Exception block dominator not found, dom blocks: [B:11:0x0044, B:22:0x0086] */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x0064  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x008a A[Catch:{ all -> 0x010a, all -> 0x0049 }] */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x00bd A[Catch:{ all -> 0x010a, all -> 0x0049 }] */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x0110 A[Catch:{ all -> 0x010a, all -> 0x0049 }] */
        /* JADX WARNING: Removed duplicated region for block: B:42:0x0116 A[Catch:{ all -> 0x010a, all -> 0x0049 }] */
        /* JADX WARNING: Removed duplicated region for block: B:47:0x013b  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x002e  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object b(android.content.Context r19, android.widget.RemoteViews r20, int r21, kotlin.coroutines.Continuation r22) {
            /*
                r18 = this;
                r0 = r22
                boolean r1 = r0 instanceof com.transsion.mbwidget.PlayWidgetProvider$Companion$bindHistory$1
                if (r1 == 0) goto L_0x0017
                r1 = r0
                com.transsion.mbwidget.PlayWidgetProvider$Companion$bindHistory$1 r1 = (com.transsion.mbwidget.PlayWidgetProvider$Companion$bindHistory$1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L_0x0017
                int r2 = r2 - r3
                r1.label = r2
                r2 = r18
                goto L_0x001e
            L_0x0017:
                com.transsion.mbwidget.PlayWidgetProvider$Companion$bindHistory$1 r1 = new com.transsion.mbwidget.PlayWidgetProvider$Companion$bindHistory$1
                r2 = r18
                r1.<init>(r2, r0)
            L_0x001e:
                java.lang.Object r0 = r1.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r4 = r1.label
                r5 = 154(0x9a, float:2.16E-43)
                r6 = 1
                r7 = 0
                r8 = 0
                r9 = 2
                if (r4 == 0) goto L_0x0064
                if (r4 == r6) goto L_0x0054
                if (r4 != r9) goto L_0x004c
                int r3 = r1.I$0
                java.lang.Object r4 = r1.L$3
                kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4
                java.lang.Object r6 = r1.L$2
                com.transsion.baselib.db.video.VideoDetailPlayBean r6 = (com.transsion.baselib.db.video.VideoDetailPlayBean) r6
                java.lang.Object r10 = r1.L$1
                android.widget.RemoteViews r10 = (android.widget.RemoteViews) r10
                java.lang.Object r1 = r1.L$0
                android.content.Context r1 = (android.content.Context) r1
                kotlin.ResultKt.b(r0)     // Catch:{ all -> 0x0049 }
                goto L_0x00b9
            L_0x0049:
                r0 = move-exception
                goto L_0x012a
            L_0x004c:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L_0x0054:
                int r4 = r1.I$0
                java.lang.Object r6 = r1.L$1
                android.widget.RemoteViews r6 = (android.widget.RemoteViews) r6
                java.lang.Object r10 = r1.L$0
                android.content.Context r10 = (android.content.Context) r10
                kotlin.ResultKt.b(r0)
                r11 = r4
                r4 = r10
                goto L_0x007f
            L_0x0064:
                kotlin.ResultKt.b(r0)
                com.transsion.mbwidget.data.WidgetDataManager r0 = com.transsion.mbwidget.data.WidgetDataManager.f55212a
                r4 = r19
                r1.L$0 = r4
                r10 = r20
                r1.L$1 = r10
                r11 = r21
                r1.I$0 = r11
                r1.label = r6
                java.lang.Object r0 = r0.p(r1)
                if (r0 != r3) goto L_0x007e
                return r3
            L_0x007e:
                r6 = r10
            L_0x007f:
                com.transsion.baselib.db.video.VideoDetailPlayBean r0 = (com.transsion.baselib.db.video.VideoDetailPlayBean) r0
                kotlin.jvm.internal.Ref$ObjectRef r10 = new kotlin.jvm.internal.Ref$ObjectRef
                r10.<init>()
                kotlin.Result$Companion r12 = kotlin.Result.Companion     // Catch:{ all -> 0x010a }
                if (r0 == 0) goto L_0x0110
                com.transsion.mbwidget.utils.BitmapUtils r12 = com.transsion.mbwidget.utils.BitmapUtils.f55239a     // Catch:{ all -> 0x010a }
                android.app.Application r13 = com.blankj.utilcode.util.Utils.a()     // Catch:{ all -> 0x010a }
                java.lang.String r14 = "getApp(...)"
                kotlin.jvm.internal.Intrinsics.g(r13, r14)     // Catch:{ all -> 0x010a }
                java.lang.String r14 = r0.getCoverUrl()     // Catch:{ all -> 0x010a }
                int r15 = dk.a.b(r5)     // Catch:{ all -> 0x010a }
                r1.L$0 = r4     // Catch:{ all -> 0x010a }
                r1.L$1 = r6     // Catch:{ all -> 0x010a }
                r1.L$2 = r0     // Catch:{ all -> 0x010a }
                r1.L$3 = r10     // Catch:{ all -> 0x010a }
                r1.I$0 = r11     // Catch:{ all -> 0x010a }
                r1.label = r9     // Catch:{ all -> 0x010a }
                java.lang.Object r1 = r12.d(r13, r14, r15, r1)     // Catch:{ all -> 0x010a }
                if (r1 != r3) goto L_0x00b0
                return r3
            L_0x00b0:
                r3 = r11
                r17 = r6
                r6 = r0
                r0 = r1
                r1 = r4
                r4 = r10
                r10 = r17
            L_0x00b9:
                android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0     // Catch:{ all -> 0x0049 }
                if (r0 == 0) goto L_0x00c6
                int r11 = r0.getByteCount()     // Catch:{ all -> 0x0049 }
                if (r11 != 0) goto L_0x00c4
                goto L_0x00c6
            L_0x00c4:
                r12 = r0
                goto L_0x00cf
            L_0x00c6:
                com.transsion.mbwidget.utils.BitmapUtils r0 = com.transsion.mbwidget.utils.BitmapUtils.f55239a     // Catch:{ all -> 0x0049 }
                int r11 = com.transsion.mbwidget.R$mipmap.bg_img_widget_small     // Catch:{ all -> 0x0049 }
                android.graphics.Bitmap r0 = r0.b(r11)     // Catch:{ all -> 0x0049 }
                goto L_0x00c4
            L_0x00cf:
                android.app.Application r11 = com.blankj.utilcode.util.Utils.a()     // Catch:{ all -> 0x0049 }
                r0 = 140(0x8c, float:1.96E-43)
                int r13 = dk.a.b(r0)     // Catch:{ all -> 0x0049 }
                int r14 = dk.a.b(r5)     // Catch:{ all -> 0x0049 }
                r0 = 16
                int r16 = dk.a.b(r0)     // Catch:{ all -> 0x0049 }
                r15 = 0
                android.graphics.Bitmap r0 = kg.a.a(r11, r12, r13, r14, r15, r16)     // Catch:{ all -> 0x0049 }
                int r5 = com.transsion.mbwidget.R$id.widget_img     // Catch:{ all -> 0x0049 }
                r10.setImageViewBitmap(r5, r0)     // Catch:{ all -> 0x0049 }
                com.transsion.mbwidget.data.WidgetDataManager r0 = com.transsion.mbwidget.data.WidgetDataManager.f55212a     // Catch:{ all -> 0x0049 }
                java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.d(r3)     // Catch:{ all -> 0x0049 }
                java.lang.String r11 = r6.getSubjectId()     // Catch:{ all -> 0x0049 }
                android.app.PendingIntent r0 = r0.v(r1, r7, r5, r11)     // Catch:{ all -> 0x0049 }
                r4.element = r0     // Catch:{ all -> 0x0049 }
                com.transsion.mbwidget.utils.a r0 = com.transsion.mbwidget.utils.a.f55240a     // Catch:{ all -> 0x0049 }
                java.lang.String r5 = "subject"
                java.lang.String r11 = r6.getSubjectId()     // Catch:{ all -> 0x0049 }
                r0.d(r5, r11)     // Catch:{ all -> 0x0049 }
                r0 = r6
                goto L_0x0114
            L_0x010a:
                r0 = move-exception
                r1 = r4
                r4 = r10
                r3 = r11
                r10 = r6
                goto L_0x012a
            L_0x0110:
                r1 = r4
                r4 = r10
                r3 = r11
                r10 = r6
            L_0x0114:
                if (r0 != 0) goto L_0x0124
                com.transsion.mbwidget.utils.a r0 = com.transsion.mbwidget.utils.a.f55240a     // Catch:{ all -> 0x0049 }
                java.lang.String r5 = "root"
                com.transsion.mbwidget.utils.a.e(r0, r5, r8, r9, r8)     // Catch:{ all -> 0x0049 }
                int r0 = com.transsion.mbwidget.R$id.widget_img     // Catch:{ all -> 0x0049 }
                int r5 = com.transsion.mbwidget.R$mipmap.bg_img_widget_small     // Catch:{ all -> 0x0049 }
                r10.setImageViewResource(r0, r5)     // Catch:{ all -> 0x0049 }
            L_0x0124:
                kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0049 }
                kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x0049 }
                goto L_0x0133
            L_0x012a:
                kotlin.Result$Companion r5 = kotlin.Result.Companion
                java.lang.Object r0 = kotlin.ResultKt.a(r0)
                kotlin.Result.m1constructorimpl(r0)
            L_0x0133:
                int r0 = com.transsion.mbwidget.R$id.widget_root
                T r4 = r4.element
                android.app.PendingIntent r4 = (android.app.PendingIntent) r4
                if (r4 != 0) goto L_0x0145
                com.transsion.mbwidget.data.WidgetDataManager r4 = com.transsion.mbwidget.data.WidgetDataManager.f55212a
                java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.d(r3)
                android.app.PendingIntent r4 = r4.m(r1, r7, r5)
            L_0x0145:
                r10.setOnClickPendingIntent(r0, r4)
                int r0 = com.transsion.mbwidget.R$id.widget_search
                com.transsion.mbwidget.data.WidgetDataManager r4 = com.transsion.mbwidget.data.WidgetDataManager.f55212a
                java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.d(r3)
                android.app.PendingIntent r1 = r4.s(r1, r7, r3)
                r10.setOnClickPendingIntent(r0, r1)
                com.transsion.mbwidget.utils.a r0 = com.transsion.mbwidget.utils.a.f55240a
                java.lang.String r1 = "search"
                com.transsion.mbwidget.utils.a.e(r0, r1, r8, r9, r8)
                kotlin.Unit r0 = kotlin.Unit.f74408a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.mbwidget.PlayWidgetProvider.Companion.b(android.content.Context, android.widget.RemoteViews, int, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final void c(Context context, AppWidgetManager appWidgetManager, int i11) {
            Intrinsics.h(context, "context");
            Intrinsics.h(appWidgetManager, "appWidgetManager");
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PlayWidgetProvider$Companion$updateWidget$1(i11, context, appWidgetManager, (Continuation<? super PlayWidgetProvider$Companion$updateWidget$1>) null), 3, (Object) null);
        }

        private Companion() {
        }
    }

    public void onDisabled(Context context) {
        super.onDisabled(context);
        a.l(a.f55240a, "history_desk_widget", false, (String) null, 4, (Object) null);
    }

    public void onEnabled(Context context) {
        super.onEnabled(context);
        a.l(a.f55240a, "history_desk_widget", true, (String) null, 4, (Object) null);
    }

    public void onReceive(Context context, Intent intent) {
        Intrinsics.h(context, "context");
        Intrinsics.h(intent, "intent");
        super.onReceive(context, intent);
        String action = intent.getAction();
        Bundle extras = intent.getExtras();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Play onReceive:");
        sb2.append(action);
        sb2.append(", ");
        sb2.append(extras);
        if (Intrinsics.c("com.transsion.mbwidget.play.ACTION_CLICK", intent.getAction())) {
            a.f55240a.c(intent);
            String stringExtra = intent.getStringExtra("key_deeplink_widget");
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setFlags(ASTNode.DEOP);
            intent2.setData(Uri.parse(stringExtra));
            context.startActivity(intent2);
        }
    }

    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        Intrinsics.h(context, "context");
        Intrinsics.h(appWidgetManager, "appWidgetManager");
        Intrinsics.h(iArr, "appWidgetIds");
        for (int i11 : iArr) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("appWidgetId:");
            sb2.append(i11);
            f55190a.c(context, appWidgetManager, i11);
        }
    }
}
