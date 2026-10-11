/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.app.Application;
import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.l;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsnet.downloader.fragment.DownloadReDetectorMainDialog;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.util.LocalVideoNotExistUtil$delete$2;
import com.transsnet.downloader.util.LocalVideoNotExistUtil$download$1;
import com.transsnet.downloader.util.LocalVideoNotExistUtil$showErrorDialog$1;
import com.transsnet.downloader.util.u;
import com.transsnet.downloader.util.v;
import com.transsnet.downloader.util.w;
import com.transsnet.downloader.util.x;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import com.transsnet.flow.event.sync.event.LocalVideoEvent;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import lj.n0;
import my.b;
import my.e;

public final class LocalVideoNotExistUtil {
    public static final LocalVideoNotExistUtil a;
    private static final Lazy b;

    static {
        Object object = new LocalVideoNotExistUtil();
        a = object;
        object = new u();
        b = LazyKt.b((Function0)object);
    }

    private LocalVideoNotExistUtil() {
    }

    public static /* synthetic */ n0 a() {
        return LocalVideoNotExistUtil.q();
    }

    public static /* synthetic */ Unit b(List list2, String string2, String string3) {
        return LocalVideoNotExistUtil.t(list2, string2, string3);
    }

    public static /* synthetic */ Unit c(boolean bl, int n8, boolean bl2) {
        return LocalVideoNotExistUtil.o(bl, n8, bl2);
    }

    public static /* synthetic */ Unit d(DownloadBean downloadBean, Function1 function1, b b9) {
        return LocalVideoNotExistUtil.l(downloadBean, function1, b9);
    }

    public static final /* synthetic */ void e(LocalVideoNotExistUtil localVideoNotExistUtil, Context context, String string2, DownloadBean downloadBean, Function1 function1) {
        localVideoNotExistUtil.k(context, string2, downloadBean, function1);
    }

    public static final /* synthetic */ void f(LocalVideoNotExistUtil localVideoNotExistUtil, String string2, String string3, boolean bl, int n8, String string4) {
        localVideoNotExistUtil.m(string2, string3, bl, n8, string4);
    }

    public static final /* synthetic */ void g(LocalVideoNotExistUtil localVideoNotExistUtil, String string2, String string3, boolean bl, int n8) {
        localVideoNotExistUtil.p(string2, string3, bl, n8);
    }

    public static final /* synthetic */ n0 h(LocalVideoNotExistUtil localVideoNotExistUtil) {
        return localVideoNotExistUtil.r();
    }

    public static final /* synthetic */ void i(LocalVideoNotExistUtil localVideoNotExistUtil, Context context, String string2, List list2) {
        localVideoNotExistUtil.s(context, string2, list2);
    }

    public static final /* synthetic */ void j(LocalVideoNotExistUtil localVideoNotExistUtil, int n8) {
        localVideoNotExistUtil.u(n8);
    }

    private final void k(Context object, String object2, DownloadBean downloadBean, Function1 function1) {
        int n8;
        int n9;
        if (downloadBean == null) {
            downloadBean = DownloadEsHelper.m.a().q((String)object2);
        }
        if (downloadBean != null && (n9 = downloadBean.getType()) != (n8 = 1)) {
            object2 = DownloadReDetectorMainDialog.v.c();
            ((BaseDialog)object2).k0((Context)object, "download_anima");
            object = new w(downloadBean, function1);
            ((DownloadReDetectorMainDialog)object2).A0((Function1)object);
            return;
        }
        function1.invoke(null);
    }

    private static final Unit l(DownloadBean object, Function1 function1, b object2) {
        Intrinsics.h(object2, "it");
        object2 = DownloadUtil.a.s((DownloadBean)object);
        ((DownloadBean)object).setPath((String)object2);
        object = ((DownloadBean)object).getPath();
        function1.invoke(object);
        return Unit.a;
    }

    private final void m(String object, String object2, boolean bl, int n8, String string2) {
        Object object3 = DownloadEsHelper.m.a().q((String)object);
        if (object3 != null) {
            a$a a$a = lg.a.a;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("3 delete, resourceId = ");
            ((StringBuilder)object2).append((String)object);
            String string3 = ((StringBuilder)object2).toString();
            a$a.f(a$a, "LocalVideoNotExistUtil", string3, false, 4, null);
            object = p.a;
            object2 = Utils.a();
            object = ((p$a)object).a((Context)object2);
            object2 = new x(bl, n8);
            object.l((DownloadBean)object3, (Function1)object2);
            return;
        }
        kotlinx.coroutines.n0 n02 = o0.a(y0.b());
        String string4 = object;
        object3 = new LocalVideoNotExistUtil$delete$2((String)object, (String)object2, bl, n8, string2, null);
        i.d(n02, null, null, (Function2)object3, 3, null);
    }

    static /* synthetic */ void n(LocalVideoNotExistUtil localVideoNotExistUtil, String string2, String string3, boolean bl, int n8, String string4, int n9, Object object) {
        if ((n9 &= 0x10) != 0) {
            string4 = null;
        }
        localVideoNotExistUtil.m(string2, string3, bl, n8, string4);
    }

    private static final Unit o(boolean bl, int n8, boolean bl2) {
        Object object;
        if (bl) {
            object = a;
            super.u(n8);
        }
        object = new DownloadRefreshEvent("", "", false, false, 12, null);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = DownloadRefreshEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        flowEventBus.postEvent(string2, object, 0L);
        return Unit.a;
    }

    private final void p(String string2, String string3, boolean bl, int n8) {
        kotlinx.coroutines.n0 n02 = o0.a(y0.b());
        LocalVideoNotExistUtil$download$1 localVideoNotExistUtil$download$1 = new LocalVideoNotExistUtil$download$1(string2, string3, bl, n8, null);
        i.d(n02, null, null, localVideoNotExistUtil$download$1, 3, null);
    }

    private static final n0 q() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).q1();
    }

    private final n0 r() {
        return (n0)b.getValue();
    }

    private final void s(Context context, String string2, List list2) {
        boolean bl;
        Object object = list2;
        object = list2;
        if (object != null && !(bl = object.isEmpty())) {
            DownloadBean downloadBean;
            block3: {
                boolean bl2;
                object = list2.iterator();
                while (bl2 = object.hasNext()) {
                    int n8;
                    downloadBean = (DownloadBean)object.next();
                    int n9 = downloadBean.getStatus();
                    if (n9 >= (n8 = 10)) continue;
                    a$a a$a = lg.a.a;
                    int n10 = 4;
                    String string3 = "LocalVideoNotExistUtil";
                    String string4 = "\u5408\u96c6\u5217\u8868, \u5c55\u793a\u8def\u5f84\u9009\u62e9\u5f39\u7a972";
                    a$a.f(a$a, string3, string4, false, n10, null);
                    break block3;
                }
                bl2 = false;
                downloadBean = null;
            }
            if (downloadBean != null) {
                object = a;
                v v8 = new v(list2, string2);
                super.k(context, string2, downloadBean, v8);
            }
        }
    }

    private static final Unit t(List object, String string2, String string3) {
        boolean bl;
        object = ((Iterable)object).iterator();
        while (bl = object.hasNext()) {
            Object object2;
            int n8;
            Object object3 = (DownloadBean)object.next();
            int n9 = ((DownloadBean)object3).getStatus();
            if (n9 >= (n8 = 10)) continue;
            if (string3 != null && (n9 = string3.length()) > 0) {
                object2 = DownloadUtil.a.s((DownloadBean)object3);
                ((DownloadBean)object3).setPath((String)object2);
            }
            object2 = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("\u5267\u96c6, \u672c\u5730\u6e90\u6587\u4ef6\u4e0d\u5b58\u5728\uff0c\u5f00\u59cb\u91cd\u65b0\u4e0b\u8f7d, resourceId = ");
            charSequence.append(string2);
            String string4 = ", path = ";
            charSequence.append(string4);
            charSequence.append(string3);
            charSequence = charSequence.toString();
            boolean bl2 = true;
            String string5 = "long_video_play";
            ((a$a)object2).i(string5, (String)charSequence, bl2);
            object2 = a;
            charSequence = ((DownloadBean)object3).getResourceId();
            if (charSequence == null) {
                charSequence = ((DownloadBean)object3).getUrl();
            }
            object3 = ((DownloadBean)object3).getPath();
            bl2 = false;
            string4 = null;
            int n10 = -1;
            super.p((String)charSequence, (String)object3, false, n10);
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    private final void u(int var1_1) {
        block8: {
            block7: {
                if (var1_1 < 0) {
                    return;
                }
                var2_2 = DownloadListManager.m;
                var3_3 = (DownloadBean)var2_2.a().K().f();
                if (var3_3 != null) {
                    try {
                        var4_4 = var3_3.getSeriesList();
                        if (var4_4 == null) break block7;
                    }
                    catch (Throwable v0) {
                        var5_5 = DownloadListManager.m.a();
lbl11:
                        // 2 sources

                        while (true) {
                            var5_5 = var5_5.K();
                            var5_5.n(var3_3);
                            break block8;
                            break;
                        }
                    }
                    var5_5 = var4_4.remove(var1_1);
                    var5_5 = (DownloadBean)var5_5;
                }
            }
            var5_5 = var2_2.a();
            ** while (true)
        }
    }

    private final void x(Context object, boolean bl, List list2, String object2, String string2, boolean bl2, int n8) {
        Serializable serializable;
        int n9 = 14;
        long l8 = 0L;
        long l9 = 0L;
        Object object3 = serializable;
        Object object4 = object2;
        serializable = new LocalVideoEvent((String)object2, l8, l9, false, true, n9, null);
        object3 = AppScopeVMlProvider.INSTANCE;
        object4 = FlowEventBus.class;
        Object object5 = (FlowEventBus)((AppScopeVMlProvider)object3).getApplicationScopeViewModel((Class)object4);
        String string3 = LocalVideoEvent.class.getName();
        String string4 = "getName(...)";
        Intrinsics.g(string3, string4);
        long l10 = 0L;
        ((FlowEventBus)object5).postEvent(string3, serializable, l10);
        boolean bl3 = true;
        object5 = new e(bl3, false);
        object3 = (FlowEventBus)((AppScopeVMlProvider)object3).getApplicationScopeViewModel((Class)object4);
        object4 = e.class.getName();
        Intrinsics.g(object4, string4);
        ((FlowEventBus)object3).postEvent((String)object4, object5, l10);
        object3 = object;
        boolean bl4 = object instanceof Application;
        if (bl4) {
            object3 = l.a.o();
        }
        object5 = object3;
        object3 = o0.a(y0.c());
        object4 = serializable;
        bl3 = bl;
        string4 = object2;
        n9 = n8;
        serializable = new LocalVideoNotExistUtil$showErrorDialog$1((Context)object5, bl, (String)object2, list2, string2, bl2, n8, null);
        object = object3;
        object2 = serializable;
        int n10 = 3;
        i.d((kotlinx.coroutines.n0)object3, null, null, (Function2)((Object)serializable), n10, null);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final void v(Context context, DownloadBean downloadBean, int n8) {
        void var5_7;
        Intrinsics.h(context, "context");
        String string2 = "bean";
        Intrinsics.h(downloadBean, string2);
        int n9 = downloadBean.getStatus();
        int n10 = 10;
        if (n9 == n10) {
            boolean bl = true;
        } else {
            boolean bl = false;
            string2 = null;
        }
        void var7_10 = var5_7;
        List list2 = downloadBean.getSeriesList();
        string2 = downloadBean.getResourceId();
        if (string2 == null) {
            string2 = downloadBean.getUrl();
        }
        String string3 = downloadBean.getPath();
        boolean bl = downloadBean.isSeries();
        this.x(context, (boolean)var7_10, list2, string2, string3, bl, n8);
    }

    public final void w(Context context, String string2, String string3, boolean bl, int n8) {
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "resourceId");
        this.x(context, false, null, string2, string3, bl, n8);
    }
}

