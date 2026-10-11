package com.transsion.mbwidget.data;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.o;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.mbwidget.HotSubjectWidgetProvider;
import com.transsion.mbwidget.PlayWidgetProvider;
import com.transsion.mbwidget.R$string;
import com.transsion.mbwidget.d;
import com.transsion.mbwidget.utils.BitmapUtils;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import org.mvel2.ast.ASTNode;
import zg.c;

/* compiled from: source */
public final class WidgetDataManager {

    /* renamed from: a  reason: collision with root package name */
    public static final WidgetDataManager f55212a = new WidgetDataManager();

    /* renamed from: b  reason: collision with root package name */
    private static volatile long f55213b;

    /* renamed from: c  reason: collision with root package name */
    private static long f55214c = 3540000;

    /* renamed from: d  reason: collision with root package name */
    private static final Lazy f55215d = LazyKt.b(new k());

    /* renamed from: e  reason: collision with root package name */
    private static final Lazy f55216e = LazyKt.b(new l());

    /* renamed from: f  reason: collision with root package name */
    private static VideoDetailPlayBean f55217f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static final CopyOnWriteArrayList f55218g = new CopyOnWriteArrayList();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public static final CopyOnWriteArrayList f55219h = new CopyOnWriteArrayList();

    /* renamed from: i  reason: collision with root package name */
    private static String f55220i;

    /* renamed from: j  reason: collision with root package name */
    private static volatile CopyOnWriteArrayList f55221j = new CopyOnWriteArrayList();

    private WidgetDataManager() {
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00a4 A[Catch:{ all -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00ef A[Catch:{ all -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0129 A[Catch:{ all -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x017e  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object A(kotlin.coroutines.Continuation r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.transsion.mbwidget.data.WidgetDataManager$requestData$1
            if (r0 == 0) goto L_0x0014
            r0 = r11
            com.transsion.mbwidget.data.WidgetDataManager$requestData$1 r0 = (com.transsion.mbwidget.data.WidgetDataManager$requestData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r4 = r0
            goto L_0x001a
        L_0x0014:
            com.transsion.mbwidget.data.WidgetDataManager$requestData$1 r0 = new com.transsion.mbwidget.data.WidgetDataManager$requestData$1
            r0.<init>(r10, r11)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r11 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r4.label
            java.lang.String r7 = "DeskWidget_"
            r8 = 1
            r9 = 0
            if (r1 == 0) goto L_0x003d
            if (r1 != r8) goto L_0x0035
            java.lang.Object r0 = r4.L$0
            com.transsion.mbwidget.data.WidgetDataManager r0 = (com.transsion.mbwidget.data.WidgetDataManager) r0
            kotlin.ResultKt.b(r11)     // Catch:{ all -> 0x0032 }
            goto L_0x0077
        L_0x0032:
            r11 = move-exception
            goto L_0x016e
        L_0x0035:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x003d:
            kotlin.ResultKt.b(r11)
            kotlin.Result$Companion r11 = kotlin.Result.Companion     // Catch:{ all -> 0x0032 }
            java.util.concurrent.CopyOnWriteArrayList r11 = f55218g     // Catch:{ all -> 0x0032 }
            int r11 = r11.size()     // Catch:{ all -> 0x0032 }
            r1 = 2
            if (r11 >= r1) goto L_0x004e
            r11 = 8
            goto L_0x004f
        L_0x004e:
            r11 = r9
        L_0x004f:
            java.util.concurrent.CopyOnWriteArrayList r1 = f55219h     // Catch:{ all -> 0x0032 }
            int r1 = r1.size()     // Catch:{ all -> 0x0032 }
            r2 = 3
            if (r1 >= r2) goto L_0x005b
            r1 = 16
            goto L_0x005c
        L_0x005b:
            r1 = r9
        L_0x005c:
            com.transsion.mbwidget.data.a r2 = r10.l()     // Catch:{ all -> 0x0032 }
            com.transsion.mbwidget.data.WidgetRequestBody r3 = new com.transsion.mbwidget.data.WidgetRequestBody     // Catch:{ all -> 0x0032 }
            r3.<init>(r11, r1)     // Catch:{ all -> 0x0032 }
            r4.L$0 = r10     // Catch:{ all -> 0x0032 }
            r4.label = r8     // Catch:{ all -> 0x0032 }
            r11 = 0
            r5 = 2
            r6 = 0
            r1 = r2
            r2 = r3
            r3 = r11
            java.lang.Object r11 = com.transsion.mbwidget.data.a.C0685a.b(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0032 }
            if (r11 != r0) goto L_0x0076
            return r0
        L_0x0076:
            r0 = r10
        L_0x0077:
            com.tn.lib.net.bean.BaseDto r11 = (com.tn.lib.net.bean.BaseDto) r11     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = r11.getCode()     // Catch:{ all -> 0x0032 }
            java.lang.String r2 = "0"
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r2)     // Catch:{ all -> 0x0032 }
            if (r1 == 0) goto L_0x0167
            java.lang.Object r11 = r11.getData()     // Catch:{ all -> 0x0032 }
            com.transsion.mbwidget.data.DeskWidgetResp r11 = (com.transsion.mbwidget.data.DeskWidgetResp) r11     // Catch:{ all -> 0x0032 }
            if (r11 == 0) goto L_0x0167
            java.util.concurrent.CopyOnWriteArrayList r1 = f55218g     // Catch:{ all -> 0x0032 }
            java.util.List r2 = r11.getHotList()     // Catch:{ all -> 0x0032 }
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch:{ all -> 0x0032 }
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x0032 }
            r3.<init>()     // Catch:{ all -> 0x0032 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x0032 }
        L_0x009e:
            boolean r4 = r2.hasNext()     // Catch:{ all -> 0x0032 }
            if (r4 == 0) goto L_0x00d5
            java.lang.Object r4 = r2.next()     // Catch:{ all -> 0x0032 }
            r5 = r4
            com.transsion.moviedetailapi.bean.Subject r5 = (com.transsion.moviedetailapi.bean.Subject) r5     // Catch:{ all -> 0x0032 }
            com.transsion.moviedetailapi.bean.Cover r6 = r5.getCover()     // Catch:{ all -> 0x0032 }
            if (r6 == 0) goto L_0x00bc
            java.lang.Integer r6 = r6.getWidth()     // Catch:{ all -> 0x0032 }
            if (r6 == 0) goto L_0x00bc
            int r6 = r6.intValue()     // Catch:{ all -> 0x0032 }
            goto L_0x00bd
        L_0x00bc:
            r6 = r9
        L_0x00bd:
            com.transsion.moviedetailapi.bean.Cover r5 = r5.getCover()     // Catch:{ all -> 0x0032 }
            if (r5 == 0) goto L_0x00ce
            java.lang.Integer r5 = r5.getHeight()     // Catch:{ all -> 0x0032 }
            if (r5 == 0) goto L_0x00ce
            int r5 = r5.intValue()     // Catch:{ all -> 0x0032 }
            goto L_0x00cf
        L_0x00ce:
            r5 = r9
        L_0x00cf:
            if (r6 > r5) goto L_0x009e
            r3.add(r4)     // Catch:{ all -> 0x0032 }
            goto L_0x009e
        L_0x00d5:
            r1.addAll(r3)     // Catch:{ all -> 0x0032 }
            java.util.concurrent.CopyOnWriteArrayList r1 = f55219h     // Catch:{ all -> 0x0032 }
            java.util.List r2 = r11.getInterestList()     // Catch:{ all -> 0x0032 }
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch:{ all -> 0x0032 }
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x0032 }
            r3.<init>()     // Catch:{ all -> 0x0032 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x0032 }
        L_0x00e9:
            boolean r4 = r2.hasNext()     // Catch:{ all -> 0x0032 }
            if (r4 == 0) goto L_0x0120
            java.lang.Object r4 = r2.next()     // Catch:{ all -> 0x0032 }
            r5 = r4
            com.transsion.moviedetailapi.bean.Subject r5 = (com.transsion.moviedetailapi.bean.Subject) r5     // Catch:{ all -> 0x0032 }
            com.transsion.moviedetailapi.bean.Cover r6 = r5.getCover()     // Catch:{ all -> 0x0032 }
            if (r6 == 0) goto L_0x0107
            java.lang.Integer r6 = r6.getWidth()     // Catch:{ all -> 0x0032 }
            if (r6 == 0) goto L_0x0107
            int r6 = r6.intValue()     // Catch:{ all -> 0x0032 }
            goto L_0x0108
        L_0x0107:
            r6 = r9
        L_0x0108:
            com.transsion.moviedetailapi.bean.Cover r5 = r5.getCover()     // Catch:{ all -> 0x0032 }
            if (r5 == 0) goto L_0x0119
            java.lang.Integer r5 = r5.getHeight()     // Catch:{ all -> 0x0032 }
            if (r5 == 0) goto L_0x0119
            int r5 = r5.intValue()     // Catch:{ all -> 0x0032 }
            goto L_0x011a
        L_0x0119:
            r5 = r9
        L_0x011a:
            if (r6 > r5) goto L_0x00e9
            r3.add(r4)     // Catch:{ all -> 0x0032 }
            goto L_0x00e9
        L_0x0120:
            r1.addAll(r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = r11.getSearchBarText()     // Catch:{ all -> 0x0032 }
            if (r1 == 0) goto L_0x0136
            int r1 = r1.length()     // Catch:{ all -> 0x0032 }
            if (r1 != 0) goto L_0x0130
            goto L_0x0136
        L_0x0130:
            java.lang.String r1 = r11.getSearchBarText()     // Catch:{ all -> 0x0032 }
            f55220i = r1     // Catch:{ all -> 0x0032 }
        L_0x0136:
            lg.a$a r1 = lg.a.f27369a     // Catch:{ all -> 0x0032 }
            java.util.List r2 = r11.getHotList()     // Catch:{ all -> 0x0032 }
            int r2 = r2.size()     // Catch:{ all -> 0x0032 }
            java.util.List r3 = r11.getInterestList()     // Catch:{ all -> 0x0032 }
            int r3 = r3.size()     // Catch:{ all -> 0x0032 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0032 }
            r4.<init>()     // Catch:{ all -> 0x0032 }
            java.lang.String r5 = "RequestList: hot:"
            r4.append(r5)     // Catch:{ all -> 0x0032 }
            r4.append(r2)     // Catch:{ all -> 0x0032 }
            java.lang.String r2 = ", in:"
            r4.append(r2)     // Catch:{ all -> 0x0032 }
            r4.append(r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r2 = r4.toString()     // Catch:{ all -> 0x0032 }
            r1.c(r7, r2, r8)     // Catch:{ all -> 0x0032 }
            r0.B(r11)     // Catch:{ all -> 0x0032 }
        L_0x0167:
            kotlin.Unit r11 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0032 }
            java.lang.Object r11 = kotlin.Result.m1constructorimpl(r11)     // Catch:{ all -> 0x0032 }
            goto L_0x0178
        L_0x016e:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r11 = kotlin.ResultKt.a(r11)
            java.lang.Object r11 = kotlin.Result.m1constructorimpl(r11)
        L_0x0178:
            java.lang.Throwable r11 = kotlin.Result.m4exceptionOrNullimpl(r11)
            if (r11 == 0) goto L_0x0194
            lg.a$a r0 = lg.a.f27369a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "requestData -onFailure: "
            r1.append(r2)
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            r0.c(r7, r11, r8)
        L_0x0194:
            r10.f()
            kotlin.Unit r11 = kotlin.Unit.f74408a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mbwidget.data.WidgetDataManager.A(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void B(DeskWidgetResp deskWidgetResp) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new WidgetDataManager$saveToCache$1(deskWidgetResp, (Continuation<? super WidgetDataManager$saveToCache$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final VideoDetailPlayDao C() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).D1();
    }

    private final void f() {
        DeskWidgetResp i11;
        CopyOnWriteArrayList copyOnWriteArrayList = f55219h;
        if ((copyOnWriteArrayList.isEmpty() || f55218g.isEmpty()) && (i11 = i()) != null) {
            if (copyOnWriteArrayList.isEmpty() && !i11.getInterestList().isEmpty()) {
                copyOnWriteArrayList.addAll(i11.getInterestList());
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = f55218g;
            if (copyOnWriteArrayList2.isEmpty() && !i11.getHotList().isEmpty()) {
                copyOnWriteArrayList2.addAll(i11.getHotList());
            }
        }
    }

    private final Object g(List list, Continuation continuation) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            f55218g.remove(bVar.b());
            f55219h.remove(bVar.b());
        }
        if (!f55218g.isEmpty() && !f55219h.isEmpty()) {
            return Unit.f74408a;
        }
        Object A = A(continuation);
        if (A == IntrinsicsKt.f()) {
            return A;
        }
        return Unit.f74408a;
    }

    private final DeskWidgetResp i() {
        boolean z10;
        String string = d.f55196a.k().getString("hot_widget_cache_key", (String) null);
        a.C0299a aVar = a.f27369a;
        if (string == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aVar.c("DeskWidget_", "widget load cache:" + z10, true);
        try {
            Result.Companion companion = Result.Companion;
            return (DeskWidgetResp) o.d(string, DeskWidgetResp.class);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
            return null;
        }
    }

    private final a l() {
        return (a) f55215d.getValue();
    }

    private final PendingIntent n(Context context, boolean z10, String str, Integer num, String str2, String str3, String str4) {
        Class cls;
        int i11;
        if (z10) {
            cls = HotSubjectWidgetProvider.class;
        } else {
            cls = PlayWidgetProvider.class;
        }
        Intent intent = new Intent(context, cls);
        if (Build.VERSION.SDK_INT >= 31) {
            i11 = 201326592;
        } else {
            i11 = ASTNode.NOJIT;
        }
        intent.putExtra("appWidgetId", num);
        intent.putExtra("key_deeplink_widget", str);
        intent.putExtra("key_subject_id_widget", str2);
        intent.putExtra("key_module_name", str3);
        if (str4 == null) {
            if (z10) {
                str4 = "com.transsion.mbwidget.hot.ACTION_CLICK";
            } else {
                str4 = "com.transsion.mbwidget.play.ACTION_CLICK";
            }
        }
        intent.setAction(str4);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, (int) System.currentTimeMillis(), intent, i11);
        Intrinsics.g(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    static /* synthetic */ PendingIntent o(WidgetDataManager widgetDataManager, Context context, boolean z10, String str, Integer num, String str2, String str3, String str4, int i11, Object obj) {
        String str5;
        String str6;
        String str7;
        if ((i11 & 16) != 0) {
            str5 = null;
        } else {
            str5 = str2;
        }
        if ((i11 & 32) != 0) {
            str6 = null;
        } else {
            str6 = str3;
        }
        if ((i11 & 64) != 0) {
            str7 = null;
        } else {
            str7 = str4;
        }
        return widgetDataManager.n(context, z10, str, num, str5, str6, str7);
    }

    private final Subject r(int i11, HashSet hashSet) {
        List m11 = j.f55226a.m();
        Collections.shuffle(m11);
        if (i11 == 0) {
            return z(f55219h, m11, hashSet);
        }
        if (i11 == 1) {
            return z(f55218g, m11, hashSet);
        }
        if (i11 != 2) {
            return null;
        }
        return z(f55219h, m11, hashSet);
    }

    private final VideoDetailPlayDao w() {
        return (VideoDetailPlayDao) f55216e.getValue();
    }

    /* access modifiers changed from: private */
    public static final a x() {
        return (a) c.f2522e.a().h(a.class);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: com.transsion.moviedetailapi.bean.Subject} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.transsion.moviedetailapi.bean.Subject} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: com.transsion.moviedetailapi.bean.Subject} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: com.transsion.moviedetailapi.bean.Subject} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.transsion.moviedetailapi.bean.Subject z(java.util.List r4, java.util.List r5, java.util.Set r6) {
        /*
            r3 = this;
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L_0x0006:
            boolean r0 = r4.hasNext()
            r1 = 0
            if (r0 == 0) goto L_0x001f
            java.lang.Object r0 = r4.next()
            r2 = r0
            com.transsion.moviedetailapi.bean.Subject r2 = (com.transsion.moviedetailapi.bean.Subject) r2
            java.lang.String r2 = r2.getSubjectId()
            boolean r2 = r6.add(r2)
            if (r2 == 0) goto L_0x0006
            goto L_0x0020
        L_0x001f:
            r0 = r1
        L_0x0020:
            com.transsion.moviedetailapi.bean.Subject r0 = (com.transsion.moviedetailapi.bean.Subject) r0
            if (r0 != 0) goto L_0x0045
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r4 = r5.iterator()
        L_0x002a:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0042
            java.lang.Object r5 = r4.next()
            r0 = r5
            com.transsion.moviedetailapi.bean.Subject r0 = (com.transsion.moviedetailapi.bean.Subject) r0
            java.lang.String r0 = r0.getSubjectId()
            boolean r0 = r6.add(r0)
            if (r0 == 0) goto L_0x002a
            r1 = r5
        L_0x0042:
            r0 = r1
            com.transsion.moviedetailapi.bean.Subject r0 = (com.transsion.moviedetailapi.bean.Subject) r0
        L_0x0045:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mbwidget.data.WidgetDataManager.z(java.util.List, java.util.List, java.util.Set):com.transsion.moviedetailapi.bean.Subject");
    }

    public final Subject h(String str) {
        Object obj;
        if (str == null) {
            return null;
        }
        Iterator it = f55221j.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.c(((b) obj).b().getSubjectId(), str)) {
                break;
            }
        }
        b bVar = (b) obj;
        if (bVar != null) {
            return bVar.b();
        }
        return null;
    }

    public final VideoDetailPlayBean j() {
        String str;
        String str2;
        String str3;
        Subject subject = (Subject) CollectionsKt.v0(f55218g);
        if (subject == null) {
            subject = (Subject) CollectionsKt.u0(j.f55226a.m());
        }
        String subjectId = subject.getSubjectId();
        if (subjectId == null) {
            str = "";
        } else {
            str = subjectId;
        }
        String subjectId2 = subject.getSubjectId();
        if (subjectId2 == null) {
            str2 = "";
        } else {
            str2 = subjectId2;
        }
        String title = subject.getTitle();
        Cover cover = subject.getCover();
        if (cover == null || (str3 = cover.getUrl()) == null) {
            str3 = "";
        }
        return new VideoDetailPlayBean(str, str2, 0, 0, 0, title, str3, (String) null, (String) null, 0, (String) null, (Long) null, (Long) null, (String) null, (Integer) null, false, (String) null, (String) null, (String) null, 0, (ArrayList) null, (Long) null, (Long) null, false, false, false, (String) null, 134217628, (DefaultConstructorMarker) null);
    }

    public final Object k(String str, int i11, Continuation continuation) {
        Integer n11 = j.f55226a.n(str);
        if (n11 != null) {
            return BitmapUtils.f55239a.b(n11.intValue());
        }
        BitmapUtils bitmapUtils = BitmapUtils.f55239a;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return bitmapUtils.d(a11, str, i11, continuation);
    }

    public final PendingIntent m(Context context, boolean z10, Integer num) {
        Intrinsics.h(context, "context");
        return o(this, context, z10, "oneroom://com.community.oneroom?type=/main/tab&bottomTab=home&channel=desk_widget", num, (String) null, "root", (String) null, 80, (Object) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object p(kotlin.coroutines.Continuation r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.transsion.mbwidget.data.WidgetDataManager$getPlayHistory$1
            if (r0 == 0) goto L_0x0013
            r0 = r12
            com.transsion.mbwidget.data.WidgetDataManager$getPlayHistory$1 r0 = (com.transsion.mbwidget.data.WidgetDataManager$getPlayHistory$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.mbwidget.data.WidgetDataManager$getPlayHistory$1 r0 = new com.transsion.mbwidget.data.WidgetDataManager$getPlayHistory$1
            r0.<init>(r11, r12)
        L_0x0018:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            kotlin.ResultKt.b(r12)
            goto L_0x0051
        L_0x0029:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0031:
            kotlin.ResultKt.b(r12)
            com.transsion.baselib.db.video.VideoDetailPlayBean r12 = f55217f
            if (r12 == 0) goto L_0x0041
            boolean r12 = r11.y()
            if (r12 != 0) goto L_0x0041
            com.transsion.baselib.db.video.VideoDetailPlayBean r12 = f55217f
            return r12
        L_0x0041:
            com.transsion.baselib.db.video.VideoDetailPlayDao r12 = r11.w()
            r0.label = r3
            r2 = 0
            r4 = 50
            java.lang.Object r12 = r12.d(r2, r4, r0)
            if (r12 != r1) goto L_0x0051
            return r1
        L_0x0051:
            java.util.List r12 = (java.util.List) r12
            r0 = 0
            if (r12 == 0) goto L_0x0095
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
        L_0x005c:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L_0x0093
            java.lang.Object r1 = r12.next()
            r2 = r1
            com.transsion.baselib.db.video.VideoDetailPlayBean r2 = (com.transsion.baselib.db.video.VideoDetailPlayBean) r2
            java.lang.Long r4 = r2.getTotalDuration()
            r5 = 1
            if (r4 == 0) goto L_0x0079
            long r7 = r4.longValue()
            long r5 = kotlin.ranges.RangesKt.g(r7, r5)
        L_0x0079:
            long r7 = r2.getProgress()
            r4 = 100
            long r9 = (long) r4
            long r7 = r7 * r9
            long r7 = r7 / r5
            java.lang.String r2 = r2.getId()
            boolean r2 = android.text.TextUtils.isDigitsOnly(r2)
            if (r2 == 0) goto L_0x005c
            r4 = 80
            int r2 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r2 > 0) goto L_0x005c
            r0 = r1
        L_0x0093:
            com.transsion.baselib.db.video.VideoDetailPlayBean r0 = (com.transsion.baselib.db.video.VideoDetailPlayBean) r0
        L_0x0095:
            f55217f = r0
            lg.a$a r12 = lg.a.f27369a
            com.transsion.baselib.db.video.VideoDetailPlayBean r0 = f55217f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "getPlayHistory curHistory: "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "DeskWidget_"
            r12.i(r1, r0, r3)
            com.transsion.baselib.db.video.VideoDetailPlayBean r12 = f55217f
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mbwidget.data.WidgetDataManager.p(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final PendingIntent q(Context context, boolean z10, Integer num) {
        Intrinsics.h(context, "context");
        return o(this, context, z10, "oneroom://com.community.oneroom?type=/main/tab&bottomTab=home&channel=desk_widget", num, "refresh_all", ToolBar.REFRESH, (String) null, 64, (Object) null);
    }

    public final PendingIntent s(Context context, boolean z10, Integer num) {
        Intrinsics.h(context, "context");
        return o(this, context, z10, "oneroom://com.community.oneroom?type=/search/activity/search_manager&type=3&channel=desk_widget", num, (String) null, "search", (String) null, 80, (Object) null);
    }

    public final String t() {
        String str = f55220i;
        if (str != null) {
            return str;
        }
        String string = Utils.a().getString(R$string.widget_search_tips);
        Intrinsics.g(string, "getString(...)");
        return string;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00e1 A[LOOP:1: B:28:0x00db->B:30:0x00e1, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x012d A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0142 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0157  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0170  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0189  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object u(java.lang.String r12, java.lang.String r13, kotlin.coroutines.Continuation r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.transsion.mbwidget.data.WidgetDataManager$getShowList$1
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.transsion.mbwidget.data.WidgetDataManager$getShowList$1 r0 = (com.transsion.mbwidget.data.WidgetDataManager$getShowList$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.mbwidget.data.WidgetDataManager$getShowList$1 r0 = new com.transsion.mbwidget.data.WidgetDataManager$getShowList$1
            r0.<init>(r11, r14)
        L_0x0018:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            java.lang.String r3 = "DeskWidget_"
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L_0x004f
            if (r2 == r6) goto L_0x003c
            if (r2 != r5) goto L_0x0034
            java.lang.Object r12 = r0.L$0
            java.lang.String r12 = (java.lang.String) r12
            kotlin.ResultKt.b(r14)
            goto L_0x0143
        L_0x0034:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x003c:
            java.lang.Object r12 = r0.L$2
            com.transsion.mbwidget.data.b r12 = (com.transsion.mbwidget.data.b) r12
            java.lang.Object r13 = r0.L$1
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r2 = r0.L$0
            java.lang.String r2 = (java.lang.String) r2
            kotlin.ResultKt.b(r14)
            r14 = r12
            r12 = r2
            goto L_0x00cd
        L_0x004f:
            kotlin.ResultKt.b(r14)
            boolean r14 = r11.y()
            lg.a$a r2 = lg.a.f27369a
            java.util.concurrent.CopyOnWriteArrayList r7 = f55218g
            int r7 = r7.size()
            java.util.concurrent.CopyOnWriteArrayList r8 = f55219h
            int r8 = r8.size()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "refreshId:"
            r9.append(r10)
            r9.append(r13)
            java.lang.String r10 = "，historyId:"
            r9.append(r10)
            r9.append(r12)
            java.lang.String r10 = ", size:"
            r9.append(r10)
            r9.append(r7)
            java.lang.String r7 = ", in:"
            r9.append(r7)
            r9.append(r8)
            java.lang.String r7 = r9.toString()
            r2.c(r3, r7, r6)
            if (r13 == 0) goto L_0x0124
            java.util.concurrent.CopyOnWriteArrayList r14 = f55221j
            java.util.Iterator r14 = r14.iterator()
        L_0x0098:
            boolean r2 = r14.hasNext()
            if (r2 == 0) goto L_0x00b4
            java.lang.Object r2 = r14.next()
            r7 = r2
            com.transsion.mbwidget.data.b r7 = (com.transsion.mbwidget.data.b) r7
            com.transsion.moviedetailapi.bean.Subject r7 = r7.b()
            java.lang.String r7 = r7.getSubjectId()
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r13)
            if (r7 == 0) goto L_0x0098
            goto L_0x00b5
        L_0x00b4:
            r2 = r4
        L_0x00b5:
            r14 = r2
            com.transsion.mbwidget.data.b r14 = (com.transsion.mbwidget.data.b) r14
            if (r14 == 0) goto L_0x011e
            java.util.List r2 = kotlin.collections.CollectionsKt.e(r14)
            r0.L$0 = r12
            r0.L$1 = r13
            r0.L$2 = r14
            r0.label = r6
            java.lang.Object r2 = r11.g(r2, r0)
            if (r2 != r1) goto L_0x00cd
            return r1
        L_0x00cd:
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            r2.add(r12)
            java.util.concurrent.CopyOnWriteArrayList r7 = f55221j
            java.util.Iterator r7 = r7.iterator()
        L_0x00db:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x00f3
            java.lang.Object r8 = r7.next()
            com.transsion.mbwidget.data.b r8 = (com.transsion.mbwidget.data.b) r8
            com.transsion.moviedetailapi.bean.Subject r8 = r8.b()
            java.lang.String r8 = r8.getSubjectId()
            r2.add(r8)
            goto L_0x00db
        L_0x00f3:
            int r7 = r14.a()
            com.transsion.moviedetailapi.bean.Subject r2 = r11.r(r7, r2)
            if (r2 == 0) goto L_0x011e
            java.util.concurrent.CopyOnWriteArrayList r12 = f55221j
            java.util.List r12 = kotlin.collections.CollectionsKt.U0(r12)
            int r13 = r14.a()
            com.transsion.mbwidget.data.b r0 = new com.transsion.mbwidget.data.b
            int r14 = r14.a()
            r0.<init>(r14, r2)
            r12.set(r13, r0)
            java.util.concurrent.CopyOnWriteArrayList r13 = new java.util.concurrent.CopyOnWriteArrayList
            r14 = r12
            java.util.Collection r14 = (java.util.Collection) r14
            r13.<init>(r14)
            f55221j = r13
            return r12
        L_0x011e:
            java.lang.String r14 = "refresh_all"
            boolean r14 = kotlin.jvm.internal.Intrinsics.c(r13, r14)
        L_0x0124:
            java.util.concurrent.CopyOnWriteArrayList r13 = f55221j
            int r13 = r13.size()
            r2 = 3
            if (r13 < r2) goto L_0x0132
            if (r14 != 0) goto L_0x0132
            java.util.concurrent.CopyOnWriteArrayList r12 = f55221j
            return r12
        L_0x0132:
            java.util.concurrent.CopyOnWriteArrayList r13 = f55221j
            r0.L$0 = r12
            r0.L$1 = r4
            r0.L$2 = r4
            r0.label = r5
            java.lang.Object r13 = r11.g(r13, r0)
            if (r13 != r1) goto L_0x0143
            return r1
        L_0x0143:
            java.util.HashSet r13 = new java.util.HashSet
            r13.<init>()
            r13.add(r12)
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            r14 = 0
            com.transsion.moviedetailapi.bean.Subject r0 = r11.r(r14, r13)
            if (r0 == 0) goto L_0x016a
            com.transsion.mbwidget.data.b r1 = new com.transsion.mbwidget.data.b
            r1.<init>(r14, r0)
            r12.add(r1)
            java.lang.String r14 = r0.getSubjectId()
            boolean r14 = r13.add(r14)
            kotlin.coroutines.jvm.internal.Boxing.a(r14)
        L_0x016a:
            com.transsion.moviedetailapi.bean.Subject r14 = r11.r(r6, r13)
            if (r14 == 0) goto L_0x0183
            com.transsion.mbwidget.data.b r0 = new com.transsion.mbwidget.data.b
            r0.<init>(r6, r14)
            r12.add(r0)
            java.lang.String r14 = r14.getSubjectId()
            boolean r14 = r13.add(r14)
            kotlin.coroutines.jvm.internal.Boxing.a(r14)
        L_0x0183:
            com.transsion.moviedetailapi.bean.Subject r14 = r11.r(r5, r13)
            if (r14 == 0) goto L_0x019c
            com.transsion.mbwidget.data.b r0 = new com.transsion.mbwidget.data.b
            r0.<init>(r5, r14)
            r12.add(r0)
            java.lang.String r14 = r14.getSubjectId()
            boolean r14 = r13.add(r14)
            kotlin.coroutines.jvm.internal.Boxing.a(r14)
        L_0x019c:
            long r0 = java.lang.System.currentTimeMillis()
            f55213b = r0
            lg.a$a r14 = lg.a.f27369a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "showList:"
            r0.append(r1)
            r0.append(r13)
            java.lang.String r13 = r0.toString()
            r14.c(r3, r13, r6)
            java.util.concurrent.CopyOnWriteArrayList r13 = new java.util.concurrent.CopyOnWriteArrayList
            r13.<init>(r12)
            f55221j = r13
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mbwidget.data.WidgetDataManager.u(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final PendingIntent v(Context context, boolean z10, Integer num, String str) {
        Intrinsics.h(context, "context");
        return o(this, context, z10, "oneroom://com.community.oneroom?type=/movie/detail&channel=desk_widget&id=" + str + "&ops=%7B%22trace_id%22%3A%226516b509cfdb36d11f9026a5b2981871%22%7D", num, str, "subject", (String) null, 64, (Object) null);
    }

    public final boolean y() {
        if (System.currentTimeMillis() - f55213b > f55214c) {
            return true;
        }
        return false;
    }
}
