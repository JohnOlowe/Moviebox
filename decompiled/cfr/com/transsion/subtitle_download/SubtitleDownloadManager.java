/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download;

import android.text.TextUtils;
import com.transsion.subtitle_download.SubtitleDownloadManager$deleteSubtitle$2;
import com.transsion.subtitle_download.SubtitleDownloadManager$getSubtitleList$2;
import com.transsion.subtitle_download.SubtitleDownloadManager$migration$2;
import com.transsion.subtitle_download.a;
import com.transsion.subtitle_download.bean.SubtitleAppType;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.task.GetInStationSubtitleListTask;
import com.transsion.subtitle_download.task.q;
import com.transsion.subtitle_download.utils.ObserveNetworkState;
import com.transsion.subtitle_download.utils.b;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.y0;

public final class SubtitleDownloadManager {
    public static final SubtitleDownloadManager a;
    private static SubtitleAppType b;
    private static final CopyOnWriteArrayList c;
    private static Function0 d;

    static {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        a = copyOnWriteArrayList;
        b = SubtitleAppType.MB;
        c = copyOnWriteArrayList = new CopyOnWriteArrayList();
    }

    private SubtitleDownloadManager() {
    }

    public static final /* synthetic */ String a(SubtitleDownloadManager subtitleDownloadManager) {
        return subtitleDownloadManager.i();
    }

    private final String i() {
        String string2 = SubtitleDownloadManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public final void b(a a9) {
        Intrinsics.h(a9, "listener");
        c.add(a9);
    }

    public final Object c(String object, Continuation object2) {
        SubtitleDownloadManager$deleteSubtitle$2 subtitleDownloadManager$deleteSubtitle$2;
        i0 i02 = y0.b();
        object = i.g(i02, subtitleDownloadManager$deleteSubtitle$2 = new SubtitleDownloadManager$deleteSubtitle$2((String)object, null), (Continuation)object2);
        if (object == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }

    public final void d(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        GetInStationSubtitleListTask.a.h(subtitleDownloadTable);
    }

    public final void e(String string2, String string3, String string4, String string5, String string6, int n8, int n9, int n10, int n11, String string7, Function1 function1) {
        GetInStationSubtitleListTask.a.i(string2, string3, string5, n9, n10, n11, string4, string6, string7, n8, function1);
    }

    public final void f(String string2, String string3, String string4, String string5, String string6, String string7, String string8, Function1 function1) {
        Intrinsics.h(string4, "videoResourceId");
        Intrinsics.h(string8, "idType");
        GetInStationSubtitleListTask.a.j(string2, string3, string4, string5, string6, string7, string8, function1);
    }

    public final String g() {
        Object object = d;
        object = object != null ? (String)object.invoke() : null;
        return object;
    }

    public final SubtitleAppType h() {
        return b;
    }

    public final Object j(String string2, Continuation continuation) {
        i0 i02 = y0.b();
        SubtitleDownloadManager$getSubtitleList$2 subtitleDownloadManager$getSubtitleList$2 = new SubtitleDownloadManager$getSubtitleList$2(string2, null);
        return i.g(i02, subtitleDownloadManager$getSubtitleList$2, continuation);
    }

    public final void k(SubtitleAppType object) {
        Intrinsics.h(object, "appType");
        b = object;
        object = com.transsion.subtitle_download.utils.b.a;
        String string2 = this.i();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> init() --> \u5b57\u5e55\u4e0b\u8f7d\u5de5\u5177\u521d\u59cb\u5316");
        string2 = stringBuilder.toString();
        ((b)object).b(string2);
        ObserveNetworkState.a.d();
    }

    public final void l(Function0 function0) {
        d = function0;
    }

    public final Object m(SubtitleDownloadTable object, Continuation object2) {
        Object object3 = ((SubtitleDownloadTable)object).getPath();
        boolean bl = TextUtils.isEmpty((CharSequence)object3);
        if (!(bl || (bl = TextUtils.isEmpty((CharSequence)(object3 = ((SubtitleDownloadTable)object).getResourceId()))) || (bl = TextUtils.isEmpty((CharSequence)(object3 = ((SubtitleDownloadTable)object).getId()))))) {
            object3 = y0.b();
            Object var6_7 = null;
            SubtitleDownloadManager$migration$2 subtitleDownloadManager$migration$2 = new SubtitleDownloadManager$migration$2((SubtitleDownloadTable)object, null);
            if ((object = i.g((CoroutineContext)object3, subtitleDownloadManager$migration$2, (Continuation)object2)) == (object2 = IntrinsicsKt.f())) {
                return object;
            }
            return Unit.a;
        }
        object2 = com.transsion.subtitle_download.utils.b.a;
        object3 = this.i();
        String string2 = ((SubtitleDownloadTable)object).getPath();
        String string3 = ((SubtitleDownloadTable)object).getResourceId();
        object = ((SubtitleDownloadTable)object).getId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object3);
        stringBuilder.append(" --> migration() --> \u7f3a\u5c11\u5fc5\u8981\u5b57\u6bb5 --> path = ");
        stringBuilder.append(string2);
        stringBuilder.append(" -- resourceId = ");
        stringBuilder.append(string3);
        stringBuilder.append(" -- id = ");
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        ((b)object2).b((String)object);
        return Unit.a;
    }

    public final void n(SubtitleDownloadTable subtitleDownloadTable) {
        boolean bl;
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
        q.a.c(subtitleDownloadTable);
        Iterator iterator = c.iterator();
        while (bl = iterator.hasNext()) {
            a a9 = (a)iterator.next();
            a9.onComplete(subtitleDownloadTable);
        }
    }

    public final void o(Exception exception, SubtitleDownloadTable subtitleDownloadTable) {
        boolean bl;
        Intrinsics.h(exception, "e");
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        Iterator iterator = c.iterator();
        while (bl = iterator.hasNext()) {
            a a9 = (a)iterator.next();
            a9.onFail(exception, subtitleDownloadTable);
        }
    }

    public final void p(int n8, SubtitleDownloadTable subtitleDownloadTable) {
        boolean bl;
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
        Iterator iterator = c.iterator();
        while (bl = iterator.hasNext()) {
            a a9 = (a)iterator.next();
            a9.onDownloading(n8, subtitleDownloadTable);
        }
    }

    public final void q(SubtitleDownloadTable subtitleDownloadTable) {
        boolean bl;
        Intrinsics.h(subtitleDownloadTable, "bean");
        Iterator iterator = c.iterator();
        while (bl = iterator.hasNext()) {
            a a9 = (a)iterator.next();
            a9.onSaveDownload(subtitleDownloadTable);
        }
    }

    public final void r(SubtitleDownloadTable subtitleDownloadTable) {
        boolean bl;
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
        Iterator iterator = c.iterator();
        while (bl = iterator.hasNext()) {
            a a9 = (a)iterator.next();
            a9.onUnGzZip(subtitleDownloadTable);
        }
    }

    public final void s(a a9) {
        Intrinsics.h(a9, "listener");
        c.remove(a9);
    }
}

