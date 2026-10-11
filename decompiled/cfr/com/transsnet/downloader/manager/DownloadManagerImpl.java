/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadException;
import com.transsion.postdetailapi.IPostDetailApi;
import com.transsnet.downloader.callback.DownloadTaskStat;
import com.transsnet.downloader.core.DownloadResponseImpl;
import com.transsnet.downloader.core.DownloadTaskImpl;
import com.transsnet.downloader.core.DownloadTaskImpl2;
import com.transsnet.downloader.core.task.DownloadTaskUtil;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.DownloadManagerImpl$3;
import com.transsnet.downloader.manager.DownloadManagerImpl$a;
import com.transsnet.downloader.manager.DownloadManagerImpl$deleteItem$1;
import com.transsnet.downloader.manager.DownloadManagerImpl$getDownloadByResId$2;
import com.transsnet.downloader.manager.DownloadManagerImpl$getDownloadedPlayBean$1;
import com.transsnet.downloader.manager.DownloadManagerImpl$getDownloadedPlayBean$2;
import com.transsnet.downloader.manager.DownloadManagerImpl$onPreDownloadSuccess$1;
import com.transsnet.downloader.manager.DownloadManagerImpl$prepareDownload$1;
import com.transsnet.downloader.manager.DownloadManagerImpl$registerNetwork$1;
import com.transsnet.downloader.manager.DownloadManagerImpl$remove$1$1;
import com.transsnet.downloader.manager.DownloadManagerImpl$removeDownload$1$1;
import com.transsnet.downloader.manager.DownloadManagerImpl$requestNewSource$1;
import com.transsnet.downloader.manager.DownloadManagerImpl$scheduleDownloadTask$1;
import com.transsnet.downloader.manager.DownloadManagerImpl$transferFile$1;
import com.transsnet.downloader.manager.DownloadManagerImpl$transformDownloadPlayUrl$3;
import com.transsnet.downloader.manager.DownloadManagerImpl$waitDownloadingAndStartNewTask$1;
import com.transsnet.downloader.manager.DownloadStatusIconManager;
import com.transsnet.downloader.manager.FinishDownloadHelper;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.g$a;
import com.transsnet.downloader.manager.h;
import com.transsnet.downloader.manager.i;
import com.transsnet.downloader.manager.j;
import com.transsnet.downloader.manager.k;
import com.transsnet.downloader.manager.l;
import com.transsnet.downloader.manager.m;
import com.transsnet.downloader.manager.n;
import com.transsnet.downloader.manager.o;
import com.transsnet.downloader.notification.DownloadNotificationUtils;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import lj.m0;
import lj.n0;
import lj.s0;
import my.e;
import ny.b;
import qy.a;
import zg.c;

public final class DownloadManagerImpl
implements g,
com.transsnet.downloader.core.task.c {
    public static final DownloadManagerImpl$a y;
    private static final Lazy z;
    private String a = "DownloadImp";
    private ConcurrentHashMap b;
    private List c;
    private com.transsnet.downloader.core.c d;
    private oy.c e;
    private long f;
    private nh.n g;
    private ConcurrentHashMap h;
    private ConcurrentHashMap i;
    private b j;
    private final Set k;
    private final Set l;
    private final Set m;
    private final Set n;
    private final Lazy o;
    private DownloadTaskStat p;
    private Set q;
    private Set r;
    private final Lazy s;
    private final com.transsnet.downloader.proxy.b t;
    private final kotlinx.coroutines.n0 u;
    private final kotlinx.coroutines.n0 v;
    private final Lazy w;
    private final Lazy x;

    static {
        Object object;
        y = object = new DownloadManagerImpl$a(null);
        object = LazyThreadSafetyMode.SYNCHRONIZED;
        h h9 = new h();
        z = LazyKt.a((LazyThreadSafetyMode)((Object)object), h9);
    }

    public DownloadManagerImpl(oy.c object) {
        Object object2 = new ConcurrentHashMap();
        this.b = object2;
        this.c = object2;
        object2 = new ConcurrentHashMap();
        this.h = object2;
        object2 = new ConcurrentHashMap();
        this.i = object2;
        super();
        this.k = object2;
        super();
        this.l = object2;
        super();
        this.m = object2;
        super();
        this.n = object2;
        object2 = new i();
        this.o = object2 = LazyKt.b((Function0)object2);
        Object object3 = null;
        this.p = object2 = new DownloadTaskStat(0, 0, 0, 0);
        object2 = new CopyOnWriteArraySet();
        this.q = object2;
        object2 = new CopyOnWriteArraySet();
        this.r = object2;
        object2 = new j();
        this.s = object2 = LazyKt.b((Function0)object2);
        this.u = object2 = o0.a(y0.c());
        this.v = object2 = o0.a(y0.b());
        object2 = new k();
        this.w = object2 = LazyKt.b((Function0)object2);
        object2 = new l();
        this.x = object2 = LazyKt.b((Function0)object2);
        this.e = object == null ? (object = new oy.c()) : object;
        object = new com.transsnet.downloader.proxy.b();
        object2 = Utils.a();
        object3 = "getApp(...)";
        Intrinsics.g(object2, (String)object3);
        ((com.transsnet.downloader.proxy.b)object).g((Context)object2);
        object2 = ((com.transsnet.downloader.proxy.b)object).e();
        if (object2 != null) {
            this.e((m0)object2);
        }
        this.t = object;
        DownloadEsHelper.m.a();
        object2 = this.q;
        object3 = this.e;
        this.d = object = new DownloadResponseImpl(this, (Set)object2, (oy.c)object3);
        DownloadNotificationUtils.a.E();
        object2 = o0.a(y0.b());
        DownloadManagerImpl$3 downloadManagerImpl$3 = new DownloadManagerImpl$3(this, null);
        kotlinx.coroutines.i.d((kotlinx.coroutines.n0)object2, null, null, downloadManagerImpl$3, 3, null);
        this.H0();
        DownloadListManager.I(DownloadListManager.m.a(), false, false, null, 7, null);
        object = new FinishDownloadHelper();
        this.e((m0)object);
    }

    private static final IPostDetailApi A0() {
        Object[] objectArray = new Object[]{};
        return (IPostDetailApi)TheRouter.d(IPostDetailApi.class, objectArray);
    }

    private final boolean B0(DownloadBean object) {
        boolean bl;
        boolean n8 = this.A((DownloadBean)object);
        Object object2 = null;
        boolean bl2 = true;
        if (!n8 && !(bl = ((DownloadBean)object).isDownloading())) {
            long l8;
            long l9;
            long l10;
            long l11;
            Object object3 = nh.m.a;
            boolean bl3 = ((nh.m)object3).e();
            if (!bl3) {
                return false;
            }
            boolean bl4 = ((DownloadBean)object).isVideo();
            if (bl4 && (l11 = (l10 = (l9 = (object3 = ((DownloadBean)object).getSize()) != null ? (Long)object3 : 0L) - (l8 = 0x3200000L)) == 0L ? 0 : (l10 < 0L ? -1 : 1)) >= 0) {
                String[] stringArray;
                l9 = ((DownloadBean)object).getProgress();
                l8 = 0x500000L;
                long l12 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
                String string2 = "download";
                if (l12 >= 0) {
                    object3 = lg.a.a;
                    object = ((DownloadBean)object).getTotalTitleName();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("preDownload, is downloaded do nothing, name = ");
                    stringBuilder.append((String)object);
                    object = stringBuilder.toString();
                    object = new String[]{object};
                    ((a$a)object3).p(string2, (String[])object, bl2);
                    return false;
                }
                object3 = this.h;
                int n9 = ((ConcurrentHashMap)object3).size();
                if (n9 > 0) {
                    object3 = this.i;
                    CharSequence charSequence = ((DownloadBean)object).getResourceId();
                    if (charSequence == null) {
                        charSequence = ((DownloadBean)object).getUrl();
                    }
                    object3.put(charSequence, object);
                    object3 = lg.a.a;
                    object = ((DownloadBean)object).getTotalTitleName();
                    charSequence = new StringBuilder();
                    ((StringBuilder)charSequence).append("preDownload, \u5f53\u524d\u5df2\u6709\u4efb\u52a1\u5728\u9884\u4e0b\u8f7d\uff0c\u52a0\u5165\u7b49\u5f85\u961f\u5217, name = ");
                    ((StringBuilder)charSequence).append((String)object);
                    object = ((StringBuilder)charSequence).toString();
                    object = new String[]{object};
                    ((a$a)object3).p(string2, (String[])object, bl2);
                    return false;
                }
                this.z0((DownloadBean)object);
                ((DownloadBean)object).setPreDownload(bl2);
                object3 = this.i;
                object2 = ((DownloadBean)object).getResourceId();
                if (object2 == null) {
                    object2 = ((DownloadBean)object).getUrl();
                }
                ((ConcurrentHashMap)object3).remove(object2);
                object3 = this.e;
                object2 = null;
                if (object3 != null && (stringArray = this.d) != null) {
                    object2 = this.k0((oy.c)object3, (com.transsnet.downloader.core.c)stringArray, (DownloadBean)object);
                }
                object3 = lg.a.a;
                stringArray = ((DownloadBean)object).getTotalTitleName();
                StringBuilder stringBuilder = new StringBuilder();
                String string3 = "start preDownload, name = ";
                stringBuilder.append(string3);
                stringBuilder.append((String)stringArray);
                stringArray = stringBuilder.toString();
                stringArray = new String[]{stringArray};
                ((a$a)object3).p(string2, stringArray, bl2);
                if (object2 != null) {
                    object3 = this.h;
                    string2 = ((DownloadBean)object).getResourceId();
                    if (string2 == null) {
                        string2 = ((DownloadBean)object).getUrl();
                    }
                    object3.put(string2, object2);
                }
                ((DownloadBean)object).setStatus(bl2 ? 1 : 0);
                object3 = this.d;
                if (object3 != null) {
                    object3.a((DownloadBean)object);
                }
                if (object2 != null) {
                    object2.start();
                }
                return bl2;
            }
            return false;
        }
        a$a a$a = lg.a.a;
        String string4 = this.a;
        object = ((DownloadBean)object).getName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("preDownload, isDownloading name = ");
        stringBuilder.append((String)object);
        stringBuilder.append(" ");
        object = stringBuilder.toString();
        object = new String[]{object};
        a$a.p(string4, (String[])object, bl2);
        return false;
    }

    private final void C0() {
        int n8;
        boolean bl;
        Object object = nh.m.a;
        boolean n9 = ((nh.m)object).e();
        if (!n9) {
            return;
        }
        Object object2 = lg.a.a;
        Object object3 = this.a;
        int n10 = this.i.size();
        String[] stringArray = new StringBuilder();
        stringArray.append("preDownloadNextTask, pool size = ");
        stringArray.append(n10);
        stringArray = stringArray.toString();
        int n11 = 4;
        String string2 = null;
        int n12 = 0;
        CharSequence charSequence = null;
        a$a.f((a$a)object2, (String)object3, (String)stringArray, false, n11, null);
        object = new ArrayList();
        object2 = this.i.entrySet().iterator();
        while (bl = object2.hasNext()) {
            long l8;
            object3 = (Map.Entry)object2.next();
            stringArray = (String)object3.getKey();
            long l9 = ((DownloadBean)(object3 = (DownloadBean)object3.getValue())).getProgress();
            long l10 = l9 - (l8 = 0x500000L);
            n12 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (n12 >= 0) {
                a$a a$a = lg.a.a;
                string2 = this.a;
                object3 = ((DownloadBean)object3).getName();
                charSequence = new StringBuilder();
                charSequence.append("preDownloadNextTask, is downloaded do nothing, name = ");
                charSequence.append((String)object3);
                String string3 = charSequence.toString();
                int n13 = 4;
                a$a.f(a$a, string2, string3, false, n13, null);
                object.add(stringArray);
                continue;
            }
            int n14 = ((DownloadBean)object3).getStatus();
            n12 = 6;
            n11 = 1;
            if (n14 == n12) {
                n14 = ((DownloadBean)object3).getErrorCount();
                if (n14 >= (n12 = 3)) continue;
                n8 = ((DownloadBean)object3).getErrorCount() + n11;
                ((DownloadBean)object3).setErrorCount(n8);
            }
            object2 = lg.a.a;
            stringArray = ((DownloadBean)object3).getTotalTitleName();
            charSequence = new StringBuilder();
            string2 = "preDownloadNextTask, try start, name = ";
            charSequence.append(string2);
            charSequence.append((String)stringArray);
            stringArray = charSequence.toString();
            stringArray = new String[]{stringArray};
            charSequence = "download";
            ((a$a)object2).p((String)charSequence, stringArray, n11 != 0);
            this.B0((DownloadBean)object3);
            break;
        }
        if ((n8 = object.isEmpty()) == 0) {
            object = object.iterator();
            while ((n8 = object.hasNext()) != 0) {
                object2 = (String)object.next();
                object3 = this.i;
                ((ConcurrentHashMap)object3).remove(object2);
            }
        }
    }

    private final void D0(DownloadBean downloadBean) {
        boolean bl = ThreadUtils.j();
        if (bl) {
            this.E0(downloadBean);
        } else {
            kotlinx.coroutines.n0 n02 = this.u;
            bl = false;
            DownloadManagerImpl$prepareDownload$1 downloadManagerImpl$prepareDownload$1 = new DownloadManagerImpl$prepareDownload$1(this, downloadBean, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(n02, null, null, downloadManagerImpl$prepareDownload$1, n8, null);
        }
    }

    private final void E0(DownloadBean object) {
        a$a a$a = lg.a.a;
        Object object2 = this.n0();
        Object object3 = ((DownloadBean)object).getTotalTitleName();
        CharSequence charSequence = ((DownloadBean)object).getResourceId();
        CharSequence charSequence2 = ((DownloadBean)object).getSubjectId();
        int n8 = ((DownloadBean)object).getStatus();
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object2);
        ((StringBuilder)object4).append(" --> prepareDownloadNext() --> 2- prepareDownload,name = ");
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append(",resourceId = ");
        ((StringBuilder)object4).append((String)charSequence);
        ((StringBuilder)object4).append("\uff0csubjectId = ");
        ((StringBuilder)object4).append((String)charSequence2);
        ((StringBuilder)object4).append(", status = ");
        ((StringBuilder)object4).append(n8);
        object2 = ((StringBuilder)object4).toString();
        String string2 = "download";
        int n9 = 1;
        a$a.c(string2, (String)object2, n9 != 0);
        int n10 = ((DownloadBean)object).getStatus();
        int n11 = 0;
        Object object5 = null;
        String string3 = " ";
        int n12 = 2;
        if (n10 != n12 && (n10 = ((DownloadBean)object).getStatus()) != n9) {
            int n13;
            ((DownloadBean)object).setPreDownload(false);
            object2 = this.b;
            object3 = ((DownloadBean)object).getResourceId();
            if (object3 == null) {
                object3 = ((DownloadBean)object).getUrl();
            }
            if ((n10 = (int)(((ConcurrentHashMap)object2).containsKey(object3) ? 1 : 0)) != 0) {
                n10 = ((DownloadBean)object).isDownloading() ? 1 : 0;
                if (n10 == 0) {
                    object2 = this.b;
                    object3 = ((DownloadBean)object).getResourceId();
                    if (object3 == null) {
                        object3 = ((DownloadBean)object).getUrl();
                    }
                    ((ConcurrentHashMap)object2).remove(object3);
                    object2 = this.n0();
                    object3 = ((DownloadBean)object).getName();
                    charSequence = new StringBuilder();
                    ((StringBuilder)charSequence).append((String)object2);
                    ((StringBuilder)charSequence).append(" --> prepareDownloadNext() --> prepareDownload, isDownloading, error status , remove  name = ");
                    ((StringBuilder)charSequence).append((String)object3);
                    charSequence = ((StringBuilder)charSequence).toString();
                    n8 = 4;
                    n13 = 0;
                    object4 = null;
                    object3 = "download";
                    charSequence2 = null;
                    object2 = a$a;
                    a$a.f(a$a, (String)object3, (String)charSequence, false, n8, null);
                } else {
                    object2 = this.n0();
                    object = ((DownloadBean)object).getName();
                    object3 = new StringBuilder();
                    ((StringBuilder)object3).append((String)object2);
                    ((StringBuilder)object3).append(" --> prepareDownloadNext() --> prepareDownload, isDownloading name = ");
                    ((StringBuilder)object3).append((String)object);
                    object = ((StringBuilder)object3).toString();
                    object = new String[]{object};
                    a$a.p(string2, (String[])object, n9 != 0);
                    return;
                }
            }
            n10 = this.u0() ? 1 : 0;
            object3 = " , wait  = ";
            charSequence = ", error  = ";
            charSequence2 = " --> prepareDownloadNext() --> 1--prepareDownload, name = ";
            if (n10 != 0) {
                n10 = this.B0((DownloadBean)object) ? 1 : 0;
                if (n10 == 0) {
                    n10 = 3;
                    ((DownloadBean)object).setStatus(n10);
                    object2 = this.d;
                    if (object2 != null) {
                        object2.a((DownloadBean)object);
                    }
                }
                object2 = this.k;
                String string4 = ((DownloadBean)object).getResourceId();
                if (string4 == null) {
                    string4 = ((DownloadBean)object).getUrl();
                }
                object2.add(string4);
                object2 = this.n0();
                string4 = ((DownloadBean)object).getName();
                int n14 = ((DownloadBean)object).getStatus();
                object4 = this.l;
                n13 = object4.size();
                object5 = this.m;
                n11 = object5.size();
                Set set = this.k;
                n12 = set.size();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)object2);
                stringBuilder.append((String)charSequence2);
                stringBuilder.append(string4);
                object2 = ", add wait, status = ";
                stringBuilder.append((String)object2);
                stringBuilder.append(n14);
                stringBuilder.append(",loading  = ");
                stringBuilder.append(n13);
                stringBuilder.append((String)charSequence);
                stringBuilder.append(n11);
                stringBuilder.append((String)object3);
                stringBuilder.append(n12);
                stringBuilder.append(string3);
                object = stringBuilder.toString();
                a$a.c(string2, (String)object, n9 != 0);
                this.S0();
            } else {
                object2 = this.i;
                Object object6 = ((DownloadBean)object).getResourceId();
                if (object6 == null) {
                    object6 = ((DownloadBean)object).getUrl();
                }
                ((ConcurrentHashMap)object2).remove(object6);
                object2 = this.h;
                object6 = ((DownloadBean)object).getResourceId();
                if (object6 == null) {
                    object6 = ((DownloadBean)object).getUrl();
                }
                ((ConcurrentHashMap)object2).remove(object6);
                object2 = this.h;
                n10 = ((ConcurrentHashMap)object2).isEmpty() ? 1 : 0;
                if (n10 != 0 && (n10 = (object2 = this.i).isEmpty()) == 0) {
                    this.C0();
                }
                object2 = this.e;
                n8 = 0;
                object6 = null;
                if (object2 != null && (object4 = this.d) != null) {
                    object6 = this.k0((oy.c)object2, (com.transsnet.downloader.core.c)object4, (DownloadBean)object);
                }
                string2 = object6;
                if (object6 != null) {
                    object2 = this.b;
                    object6 = ((DownloadBean)object).getResourceId();
                    if (object6 == null) {
                        object6 = ((DownloadBean)object).getUrl();
                    }
                    object2.put(object6, string2);
                }
                ((DownloadBean)object).setStatus(n9);
                object2 = this.d;
                if (object2 != null) {
                    object2.a((DownloadBean)object);
                }
                this.j0((DownloadBean)object);
                object2 = this.k;
                object6 = ((DownloadBean)object).getResourceId();
                if (object6 == null) {
                    object6 = ((DownloadBean)object).getUrl();
                }
                object2.remove(object6);
                object2 = this.m;
                object6 = ((DownloadBean)object).getResourceId();
                if (object6 == null) {
                    object6 = ((DownloadBean)object).getUrl();
                }
                object2.remove(object6);
                object2 = this.l;
                object6 = ((DownloadBean)object).getResourceId();
                if (object6 == null) {
                    object6 = ((DownloadBean)object).getUrl();
                }
                object2.add(object6);
                object2 = this.n0();
                object = ((DownloadBean)object).getName();
                object6 = this.l;
                n8 = object6.size();
                n13 = this.m.size();
                Set set = this.k;
                n9 = set.size();
                object5 = new StringBuilder();
                ((StringBuilder)object5).append((String)object2);
                ((StringBuilder)object5).append((String)charSequence2);
                ((StringBuilder)object5).append((String)object);
                object = ", add loading, loading  = ";
                ((StringBuilder)object5).append((String)object);
                ((StringBuilder)object5).append(n8);
                ((StringBuilder)object5).append((String)charSequence);
                ((StringBuilder)object5).append(n13);
                ((StringBuilder)object5).append((String)object3);
                ((StringBuilder)object5).append(n9);
                ((StringBuilder)object5).append(string3);
                charSequence = ((StringBuilder)object5).toString();
                n8 = 4;
                n13 = 0;
                object4 = null;
                object3 = "download";
                charSequence2 = null;
                object2 = a$a;
                a$a.v(a$a, (String)object3, (String)charSequence, false, n8, null);
                this.S0();
                if (string2 != null) {
                    string2.start();
                }
            }
            return;
        }
        object2 = this.n0();
        object3 = ((DownloadBean)object).getName();
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append((String)object2);
        ((StringBuilder)charSequence).append(" --> prepareDownloadNext() --> prepareDownload, status-- name = ");
        ((StringBuilder)charSequence).append((String)object3);
        ((StringBuilder)charSequence).append(string3);
        charSequence = ((StringBuilder)charSequence).toString();
        n8 = 4;
        boolean bl = false;
        object4 = null;
        object3 = "download";
        charSequence2 = null;
        object2 = a$a;
        a$a.f(a$a, (String)object3, (String)charSequence, false, n8, null);
        n10 = ((DownloadBean)object).isPreDownload() ? 1 : 0;
        if (n10 != 0) {
            ((DownloadBean)object).setPreDownload(false);
            object2 = this.n0();
            object3 = ((DownloadBean)object).getName();
            int n15 = ((DownloadBean)object).getEpse();
            charSequence2 = new StringBuilder();
            ((StringBuilder)charSequence2).append((String)object2);
            ((StringBuilder)charSequence2).append(" --> prepareDownloadNext() --> preDownload \u9884\u4e0b\u8f7d\u8f6c\u6b63\u53d8\u6210\u5f53\u524d\u4e0b\u8f7d = ");
            ((StringBuilder)charSequence2).append((String)object3);
            ((StringBuilder)charSequence2).append(" , epse = ");
            ((StringBuilder)charSequence2).append(n15);
            charSequence = ((StringBuilder)charSequence2).toString();
            n8 = 4;
            bl = false;
            object4 = null;
            charSequence2 = null;
            object2 = a$a;
            a$a.f(a$a, "download", (String)charSequence, false, n8, null);
            object2 = this.h;
            object3 = ((DownloadBean)object).getResourceId();
            if (object3 == null) {
                object3 = ((DownloadBean)object).getUrl();
            }
            object2 = (com.transsnet.downloader.core.task.b)((ConcurrentHashMap)object2).get(object3);
            object3 = this.k;
            charSequence = ((DownloadBean)object).getResourceId();
            if (charSequence == null) {
                charSequence = ((DownloadBean)object).getUrl();
            }
            object3.remove(charSequence);
            object3 = this.m;
            charSequence = ((DownloadBean)object).getResourceId();
            if (charSequence == null) {
                charSequence = ((DownloadBean)object).getUrl();
            }
            object3.remove(charSequence);
            object3 = this.l;
            charSequence = ((DownloadBean)object).getResourceId();
            if (charSequence == null) {
                charSequence = ((DownloadBean)object).getUrl();
            }
            object3.add(charSequence);
            ((DownloadBean)object).setStatus(n12);
            object3 = this.d;
            if (object3 != null) {
                object3.a((DownloadBean)object);
            }
            this.S0();
            if (object2 != null) {
                this.R0();
                object3 = this.b;
                charSequence = ((DownloadBean)object).getResourceId();
                if (charSequence == null) {
                    charSequence = ((DownloadBean)object).getUrl();
                }
                object3.put(charSequence, object2);
                object2 = this.h;
                object3 = ((DownloadBean)object).getResourceId();
                if (object3 == null) {
                    object3 = ((DownloadBean)object).getUrl();
                }
                ((ConcurrentHashMap)object2).remove(object3);
            }
        }
        if ((n10 = (int)(((nh.m)(object2 = nh.m.a)).e() ? 1 : 0)) == 0) {
            object2 = this.n0();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append(" --> prepareDownloadNext() --> not net\uff0c 2 error");
            object2 = ((StringBuilder)object3).toString();
            object2 = new String[]{object2};
            a$a.p(string2, (String[])object2, n9 != 0);
            n10 = 6;
            ((DownloadBean)object).setStatus(n10);
            int n16 = 9;
            charSequence = "noNetWork";
            object2 = new DownloadException(n16, (String)charSequence);
            ((DownloadBean)object).setException((DownloadException)object2);
            this.v((DownloadBean)object);
        }
    }

    private final void F0() {
        boolean bl;
        Object object = this.c.iterator();
        while (bl = object.hasNext()) {
            StringBuilder stringBuilder;
            Object object2;
            Object object3;
            Object object4 = (DownloadBean)object.next();
            int bl2 = ((DownloadBean)object4).getStatus();
            int bl3 = 6;
            int n8 = 3;
            if (bl2 != n8 && (bl2 = ((DownloadBean)object4).getStatus()) != bl3 && ((bl2 = (int)(((DownloadBean)object4).isDownloading() ? 1 : 0)) == 0 || (bl2 = (int)(((DownloadBean)object4).isPreDownload() ? 1 : 0)) == 0)) continue;
            bl2 = ((DownloadBean)object4).getStatus();
            String string2 = "download";
            int n9 = 1;
            if (bl2 == bl3) {
                CharSequence charSequence;
                object3 = nh.m.a;
                bl2 = ((nh.m)object3).e() ? 1 : 0;
                if (bl2 != 0 && (bl2 = (int)(((DownloadBean)object4).isNoNetError() ? 1 : 0)) == 0) {
                    bl2 = ((DownloadBean)object4).getErrorCount();
                    if (bl2 >= n8) {
                        object3 = lg.a.a;
                        object4 = ((DownloadBean)object4).getName();
                        charSequence = new StringBuilder();
                        String string3 = "prepareDownloadNextTask, \u5931\u8d25\u8d85\u9650~\u4e0d\u518d\u6267\u884c\uff0cname = ";
                        ((StringBuilder)charSequence).append(string3);
                        ((StringBuilder)charSequence).append((String)object4);
                        object4 = ((StringBuilder)charSequence).toString();
                        ((a$a)object3).c(string2, (String)object4, n9 != 0);
                        continue;
                    }
                    int n10 = ((DownloadBean)object4).getErrorCount() + n9;
                    ((DownloadBean)object4).setErrorCount(n10);
                } else {
                    a$a a$a = lg.a.a;
                    String string4 = this.a;
                    object4 = ((DownloadBean)object4).getName();
                    object3 = new StringBuilder();
                    charSequence = "prepareDownloadNextTask, no net\uff0ccontinue, name = ";
                    ((StringBuilder)object3).append((String)charSequence);
                    ((StringBuilder)object3).append((String)object4);
                    object2 = ((StringBuilder)object3).toString();
                    int n11 = 4;
                    stringBuilder = null;
                    a$a.f(a$a, string4, (String)object2, false, n11, null);
                    continue;
                }
            }
            object = lg.a.a;
            object3 = ((DownloadBean)object4).getName();
            int n12 = ((DownloadBean)object4).getStatus();
            boolean bl4 = ((DownloadBean)object4).isPreDownload();
            long l8 = ((DownloadBean)object4).getProgress();
            object2 = ((DownloadBean)object4).getSize();
            stringBuilder = new StringBuilder();
            String string5 = "prepareDownloadNextTask, name = ";
            stringBuilder.append(string5);
            stringBuilder.append((String)object3);
            stringBuilder.append(", from next, status: ");
            stringBuilder.append(n12);
            stringBuilder.append(",isPreDownload:");
            stringBuilder.append(bl4);
            stringBuilder.append(", progress: ");
            stringBuilder.append(l8);
            stringBuilder.append(",size:");
            stringBuilder.append(object2);
            object3 = stringBuilder.toString();
            ((a$a)object).c(string2, (String)object3, n9 != 0);
            object = this.k;
            object3 = ((DownloadBean)object4).getResourceId();
            if (object3 == null) {
                object3 = ((DownloadBean)object4).getUrl();
            }
            object.remove(object3);
            object = this.m;
            object3 = ((DownloadBean)object4).getResourceId();
            if (object3 == null) {
                object3 = ((DownloadBean)object4).getUrl();
            }
            object.remove(object3);
            this.D0((DownloadBean)object4);
            break;
        }
    }

    private static final n0 G0() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).q1();
    }

    private final void H0() {
        DownloadManagerImpl$registerNetwork$1 downloadManagerImpl$registerNetwork$1 = new DownloadManagerImpl$registerNetwork$1(this);
        this.g = downloadManagerImpl$registerNetwork$1;
        nh.m.a.l(downloadManagerImpl$registerNetwork$1);
    }

    private static final Unit I0(DownloadManagerImpl object, DownloadBean object2, Function1 function1, String object3, boolean bl) {
        int n8;
        Object object4;
        int n9;
        boolean bl2;
        String string2;
        Object object5;
        boolean bl3;
        ((DownloadManagerImpl)object).K0((DownloadBean)object2);
        Object object6 = ((DownloadManagerImpl)object).b;
        Object object7 = ((DownloadBean)object2).getResourceId();
        if (object7 == null) {
            object7 = ((DownloadBean)object2).getUrl();
        }
        ((ConcurrentHashMap)object6).remove(object7);
        object6 = ((DownloadManagerImpl)object).i;
        object7 = ((DownloadBean)object2).getResourceId();
        if (object7 == null) {
            object7 = ((DownloadBean)object2).getUrl();
        }
        ((ConcurrentHashMap)object6).remove(object7);
        object6 = ((DownloadManagerImpl)object).h;
        object7 = ((DownloadBean)object2).getResourceId();
        if (object7 == null) {
            object7 = ((DownloadBean)object2).getUrl();
        }
        ((ConcurrentHashMap)object6).remove(object7);
        object6 = ((DownloadManagerImpl)object).c.iterator();
        while (bl3 = object6.hasNext()) {
            object7 = (DownloadBean)object6.next();
            object5 = ((DownloadBean)object7).getResourceId();
            bl2 = Intrinsics.c(object5, string2 = ((DownloadBean)object2).getResourceId());
            if (!bl2) continue;
            object6 = ((DownloadManagerImpl)object).c;
            object6.remove(object7);
            object5 = lg.a.a;
            string2 = ((DownloadManagerImpl)object).a;
            n9 = 4;
            object4 = "remove ~~";
            n8 = 0;
            a$a.f((a$a)object5, string2, (String)object4, false, n9, null);
            break;
        }
        if ((object6 = ((DownloadManagerImpl)object).d) != null) {
            object6.a((DownloadBean)object2);
        }
        object7 = ((DownloadManagerImpl)object).v;
        object4 = new DownloadManagerImpl$remove$1$1((String)object3, (DownloadBean)object2, null);
        n8 = 3;
        n9 = 0;
        bl2 = false;
        kotlinx.coroutines.i.d((kotlinx.coroutines.n0)object7, null, null, (Function2)object4, n8, null);
        ((DownloadManagerImpl)object).F0();
        int n10 = 1;
        bl3 = false;
        object3 = new e(n10 != 0, false);
        object6 = AppScopeVMlProvider.INSTANCE;
        object7 = FlowEventBus.class;
        object5 = (FlowEventBus)((AppScopeVMlProvider)object6).getApplicationScopeViewModel((Class)object7);
        string2 = e.class.getName();
        object4 = "getName(...)";
        Intrinsics.g(string2, (String)object4);
        long l8 = 0L;
        ((FlowEventBus)object5).postEvent(string2, object3, l8);
        object3 = new my.a();
        object6 = (FlowEventBus)((AppScopeVMlProvider)object6).getApplicationScopeViewModel((Class)object7);
        object7 = my.a.class.getName();
        Intrinsics.g(object7, (String)object4);
        ((FlowEventBus)object6).postEvent((String)object7, object3, l8);
        if (bl) {
            object3 = ((DownloadBean)object2).getSubjectId();
            n10 = ((DownloadBean)object2).getSe();
            int n11 = ((DownloadBean)object2).getEp();
            object7 = new StringBuilder();
            ((StringBuilder)object7).append((String)object3);
            ((StringBuilder)object7).append(n10);
            ((StringBuilder)object7).append(n11);
            object2 = ((StringBuilder)object7).toString();
            super.t0((String)object2);
        }
        if (function1 != null) {
            object = bl;
            function1.invoke(object);
        }
        return Unit.a;
    }

    public static /* synthetic */ n0 J() {
        return DownloadManagerImpl.G0();
    }

    private static final Unit J0(Function1 function1, DownloadManagerImpl downloadManagerImpl, boolean bl) {
        if (function1 != null) {
            Boolean bl2 = bl;
            function1.invoke(bl2);
        }
        a$a a$a = lg.a.a;
        String string2 = downloadManagerImpl.a;
        a$a.f(a$a, string2, "remove success ,prepareDownloadNextTask", false, 4, null);
        downloadManagerImpl.S0();
        downloadManagerImpl.F0();
        return Unit.a;
    }

    public static /* synthetic */ a K() {
        return DownloadManagerImpl.Q0();
    }

    private final void K0(DownloadBean downloadBean) {
        Set set = this.l;
        String string2 = downloadBean.getResourceId();
        if (string2 == null) {
            string2 = downloadBean.getUrl();
        }
        set.remove(string2);
        set = this.m;
        string2 = downloadBean.getResourceId();
        if (string2 == null) {
            string2 = downloadBean.getUrl();
        }
        set.remove(string2);
        set = this.k;
        string2 = downloadBean.getResourceId();
        if (string2 == null) {
            string2 = downloadBean.getUrl();
        }
        set.remove(string2);
        set = this.n;
        string2 = downloadBean.getResourceId();
        if (string2 == null) {
            string2 = downloadBean.getUrl();
        }
        set.remove(string2);
        this.S0();
    }

    public static /* synthetic */ DownloadManagerImpl L() {
        return DownloadManagerImpl.p0();
    }

    private final void L0(List list2, int n8, Function1 function1) {
        DownloadBean downloadBean = (DownloadBean)list2.get(n8);
        String string2 = downloadBean.getPath();
        o o8 = new o(downloadBean, this, n8, list2, function1, string2);
        this.l0(downloadBean, false, o8);
    }

    public static /* synthetic */ Unit M(Function1 function1, DownloadManagerImpl downloadManagerImpl, boolean bl) {
        return DownloadManagerImpl.J0(function1, downloadManagerImpl, bl);
    }

    private static final Unit M0(DownloadBean object, DownloadManagerImpl object2, int n8, List object3, Function1 function1, String string2, boolean bl) {
        Object object4 = lg.a.a;
        String string3 = ((DownloadBean)object).getName();
        String string4 = ((DownloadBean)object).getResourceId();
        StringBuilder stringBuilder = new StringBuilder();
        Object object5 = "removeDownload ,db success, remove file, name = ";
        stringBuilder.append((String)object5);
        stringBuilder.append(string3);
        stringBuilder.append(", resourceId\uff1a");
        stringBuilder.append(string4);
        string3 = stringBuilder.toString();
        string4 = "download";
        int n9 = 1;
        ((a$a)object4).u(string4, string3, n9 != 0);
        ((DownloadManagerImpl)object2).K0((DownloadBean)object);
        object4 = ((DownloadManagerImpl)object2).b;
        string3 = ((DownloadBean)object).getResourceId();
        if (string3 == null) {
            string3 = ((DownloadBean)object).getUrl();
        }
        ((ConcurrentHashMap)object4).remove(string3);
        object4 = ((DownloadManagerImpl)object2).i;
        string3 = ((DownloadBean)object).getResourceId();
        if (string3 == null) {
            string3 = ((DownloadBean)object).getUrl();
        }
        ((ConcurrentHashMap)object4).remove(string3);
        object4 = ((DownloadManagerImpl)object2).h;
        string3 = ((DownloadBean)object).getResourceId();
        if (string3 == null) {
            string3 = ((DownloadBean)object).getUrl();
        }
        ((ConcurrentHashMap)object4).remove(string3);
        ((DownloadManagerImpl)object2).c.remove(object);
        object4 = ((DownloadManagerImpl)object2).d;
        if (object4 != null) {
            object4.a((DownloadBean)object);
        }
        object5 = ((DownloadManagerImpl)object2).v;
        object4 = null;
        DownloadManagerImpl$removeDownload$1$1 downloadManagerImpl$removeDownload$1$1 = new DownloadManagerImpl$removeDownload$1$1(string2, (DownloadBean)object, null);
        int n10 = 3;
        kotlinx.coroutines.i.d((kotlinx.coroutines.n0)object5, null, null, downloadManagerImpl$removeDownload$1$1, n10, null);
        int n11 = object3.size() - n9;
        if (n8 >= n11) {
            object = new e(n9 != 0, false);
            object2 = AppScopeVMlProvider.INSTANCE;
            Object object6 = FlowEventBus.class;
            object3 = (FlowEventBus)((AppScopeVMlProvider)object2).getApplicationScopeViewModel((Class)object6);
            string2 = e.class.getName();
            object4 = "getName(...)";
            Intrinsics.g(string2, (String)object4);
            long l8 = 0L;
            ((FlowEventBus)object3).postEvent(string2, object, l8);
            object = new my.a();
            object2 = (FlowEventBus)((AppScopeVMlProvider)object2).getApplicationScopeViewModel((Class)object6);
            object6 = my.a.class.getName();
            Intrinsics.g(object6, (String)object4);
            ((FlowEventBus)object2).postEvent((String)object6, object, l8);
            if (function1 != null) {
                object = Boolean.TRUE;
                function1.invoke(object);
            }
        } else {
            ((DownloadManagerImpl)object2).L0((List)object3, n8 += n9, function1);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit N(DownloadBean downloadBean, DownloadManagerImpl downloadManagerImpl, int n8, List list2, Function1 function1, String string2, boolean bl) {
        return DownloadManagerImpl.M0(downloadBean, downloadManagerImpl, n8, list2, function1, string2, bl);
    }

    private final void N0(DownloadBean downloadBean) {
        kotlinx.coroutines.n0 n02 = o0.a(y0.b());
        DownloadManagerImpl$requestNewSource$1 downloadManagerImpl$requestNewSource$1 = new DownloadManagerImpl$requestNewSource$1(this, downloadBean, null);
        kotlinx.coroutines.i.d(n02, null, null, downloadManagerImpl$requestNewSource$1, 3, null);
    }

    public static /* synthetic */ IPostDetailApi O() {
        return DownloadManagerImpl.A0();
    }

    private final void O0(boolean bl) {
        boolean bl2 = this.v0();
        if (bl2) {
            boolean bl3;
            Object object = lg.a.a;
            Object object2 = new StringBuilder();
            String string2 = "resumeAll, ";
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append(bl);
            object2 = ((StringBuilder)object2).toString();
            String string3 = "download";
            boolean bl4 = true;
            ((a$a)object).c(string3, (String)object2, bl4);
            object = this.c.iterator();
            while (bl3 = object.hasNext()) {
                object2 = (DownloadBean)object.next();
                Object object3 = lg.a.a;
                String string4 = ((DownloadBean)object2).getTotalTitleName();
                boolean bl5 = ((DownloadBean)object2).isAutoPause();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(bl);
                String string5 = ", pauseInner:";
                stringBuilder.append(string5);
                stringBuilder.append(string4);
                stringBuilder.append(", isAutoPause:");
                stringBuilder.append(bl5);
                string4 = stringBuilder.toString();
                ((a$a)object3).c(string3, string4, bl4);
                if (bl) {
                    int n8 = ((DownloadBean)object2).isAutoPause();
                    if (n8 == 0 || (n8 = ((DownloadBean)object2).isDownloading()) != 0) continue;
                    object3 = this.b;
                    n8 = object3.isEmpty();
                    if (n8 == 0) {
                        n8 = 3;
                        ((DownloadBean)object2).setStatus(n8);
                        object3 = this.d;
                        if (object3 == null) continue;
                        object3.a((DownloadBean)object2);
                        continue;
                    }
                    this.D0((DownloadBean)object2);
                    continue;
                }
                this.D0((DownloadBean)object2);
            }
        }
    }

    public static /* synthetic */ Unit P(DownloadManagerImpl downloadManagerImpl, DownloadBean downloadBean, Function1 function1, String string2, boolean bl) {
        return DownloadManagerImpl.I0(downloadManagerImpl, downloadBean, function1, string2, bl);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private final void P0(List object) {
        DownloadBean downloadBean;
        DownloadBean downloadBean2;
        boolean bl;
        Object object2;
        DownloadManagerImpl downloadManagerImpl = this;
        Object object3 = lg.a.a;
        Object object4 = this.a;
        if (object != null) {
            int n8 = object.size();
            object2 = n8;
        } else {
            boolean bl2 = false;
            object2 = null;
        }
        CharSequence charSequence = new StringBuilder();
        CharSequence charSequence2 = "resumeAllDownloading , uncomplete size = ";
        ((StringBuilder)charSequence).append((String)charSequence2);
        ((StringBuilder)charSequence).append(object2);
        object2 = ((StringBuilder)charSequence).toString();
        int n9 = 4;
        Object object5 = null;
        charSequence = null;
        a$a.f((a$a)object3, (String)object4, (String)object2, false, n9, null);
        int n10 = 4;
        int n11 = 2;
        int n12 = 3;
        int n13 = 1;
        if (object == null) {
            bl = false;
            downloadBean2 = null;
            downloadBean = null;
        } else {
            boolean bl3;
            object5 = object;
            object5 = ((Iterable)object).iterator();
            bl = false;
            downloadBean2 = null;
            downloadBean = null;
            while (bl3 = object5.hasNext()) {
                int n14;
                Iterator iterator;
                int n15;
                int n16;
                int n17;
                DownloadBean downloadBean3 = (DownloadBean)object5.next();
                int n18 = downloadBean3.getStatus();
                String string2 = ", name = ";
                if (n18 != n13 && n18 != n17) {
                    int n19;
                    String string3;
                    String string4;
                    String string5;
                    Object object6;
                    Object object7;
                    if (n18 != n16 && n18 != n15) {
                        int n20 = 6;
                        if (n18 == n20) {
                            if (downloadBean == null) {
                                downloadBean = downloadBean3;
                            }
                            object7 = lg.a.a;
                            object6 = downloadBean3.getResourceId();
                            string5 = downloadBean3.getName();
                            object4 = downloadBean3.getName();
                            charSequence2 = new StringBuilder();
                            string4 = "init add errorSet , resId = ";
                            ((StringBuilder)charSequence2).append(string4);
                            ((StringBuilder)charSequence2).append((String)object6);
                            ((StringBuilder)charSequence2).append(string2);
                            ((StringBuilder)charSequence2).append(string5);
                            ((StringBuilder)charSequence2).append(string2);
                            ((StringBuilder)charSequence2).append((String)object4);
                            string3 = ((StringBuilder)charSequence2).toString();
                            n19 = 4;
                            object6 = object7;
                            a$a.f((a$a)object7, "DownloadStatus", string3, false, n19, null);
                            string5 = downloadManagerImpl.a;
                            object4 = downloadBean3.getResourceId();
                            charSequence2 = new StringBuilder();
                            ((StringBuilder)charSequence2).append(string4);
                            ((StringBuilder)charSequence2).append((String)object4);
                            string3 = ((StringBuilder)charSequence2).toString();
                            a$a.f((a$a)object7, string5, string3, false, n19, null);
                            object4 = downloadManagerImpl.m;
                            charSequence2 = downloadBean3.getResourceId();
                            if (charSequence2 == null) {
                                charSequence2 = downloadBean3.getUrl();
                            }
                            object4.add(charSequence2);
                        }
                        iterator = object5;
                    } else {
                        long l8;
                        long l9;
                        long l10;
                        if (downloadBean2 == null) {
                            downloadBean2 = downloadBean3;
                        }
                        n17 = downloadBean3.getStatus();
                        charSequence2 = ", epse = ";
                        if (n17 == n16 && (n17 = (int)((l10 = (l9 = downloadBean3.getProgress()) - (l8 = 0x500000L)) == 0L ? 0 : (l10 < 0L ? -1 : 1))) < 0) {
                            object6 = lg.a.a;
                            string5 = downloadManagerImpl.a;
                            object4 = downloadBean3.getName();
                            n14 = downloadBean3.getEpse();
                            object7 = new StringBuilder();
                            ((StringBuilder)object7).append("init-----preDownload \uff0cadd to pool, name = ");
                            ((StringBuilder)object7).append((String)object4);
                            ((StringBuilder)object7).append((String)charSequence2);
                            ((StringBuilder)object7).append(n14);
                            string3 = ((StringBuilder)object7).toString();
                            n19 = 4;
                            a$a.f((a$a)object6, string5, string3, false, n19, null);
                            object3 = downloadManagerImpl.i;
                            object4 = downloadBean3.getResourceId();
                            if (object4 == null) {
                                object4 = downloadBean3.getUrl();
                            }
                            object3.put(object4, downloadBean3);
                        }
                        object3 = lg.a.a;
                        object4 = downloadBean3.getResourceId();
                        string4 = downloadBean3.getName();
                        object7 = new StringBuilder();
                        string5 = "init add waitSet , resId = ";
                        ((StringBuilder)object7).append(string5);
                        ((StringBuilder)object7).append((String)object4);
                        ((StringBuilder)object7).append(string2);
                        ((StringBuilder)object7).append(string4);
                        string3 = ((StringBuilder)object7).toString();
                        n19 = 4;
                        object6 = object3;
                        string4 = string5;
                        string5 = "DownloadStatus";
                        a$a.f((a$a)object3, string5, string3, false, n19, null);
                        string5 = downloadManagerImpl.a;
                        object4 = downloadBean3.getResourceId();
                        n18 = downloadBean3.getEpse();
                        object6 = downloadBean3.getName();
                        n16 = downloadBean3.getStatus();
                        object = charSequence2;
                        long l11 = downloadBean3.getProgress();
                        iterator = object5;
                        object5 = new StringBuilder();
                        ((StringBuilder)object5).append(string4);
                        ((StringBuilder)object5).append((String)object4);
                        object4 = charSequence2;
                        ((StringBuilder)object5).append((String)charSequence2);
                        ((StringBuilder)object5).append(n18);
                        ((StringBuilder)object5).append(string2);
                        ((StringBuilder)object5).append((String)object6);
                        ((StringBuilder)object5).append(", status = ");
                        ((StringBuilder)object5).append(n16);
                        ((StringBuilder)object5).append(",progress = ");
                        ((StringBuilder)object5).append(l11);
                        string3 = ((StringBuilder)object5).toString();
                        object6 = object3;
                        a$a.f((a$a)object3, string5, string3, false, n19, null);
                        object3 = downloadManagerImpl.k;
                        object4 = downloadBean3.getResourceId();
                        if (object4 == null) {
                            object4 = downloadBean3.getUrl();
                        }
                        object3.add(object4);
                    }
                } else {
                    iterator = object5;
                    object3 = ((Iterable)downloadManagerImpl.c).iterator();
                    n17 = 0;
                    object4 = null;
                    while ((n16 = object3.hasNext()) != 0) {
                        object2 = (DownloadBean)object3.next();
                        charSequence = downloadBean3.getResourceId();
                        n16 = Intrinsics.c(charSequence, object2 = ((DownloadBean)object2).getResourceId()) ? 1 : 0;
                        if (n16 == 0) continue;
                        n17 = 1;
                    }
                    object3 = downloadManagerImpl.b;
                    object2 = downloadBean3.getResourceId();
                    if (object2 == null) {
                        object2 = downloadBean3.getUrl();
                    }
                    if ((n15 = ((ConcurrentHashMap)object3).containsKey(object2)) == 0) {
                        n17 = 0;
                        object4 = null;
                    }
                    if ((n15 = (int)(downloadBean3.isPreDownload() ? 1 : 0)) != 0) {
                        n17 = 0;
                        object4 = null;
                    }
                    if (n17 == 0) {
                        object3 = lg.a.a;
                        object4 = downloadBean3.getResourceId();
                        if (object4 == null) {
                            object4 = downloadBean3.getUrl();
                        }
                        object2 = new StringBuilder();
                        ((StringBuilder)object2).append("init resume , resId = ");
                        ((StringBuilder)object2).append((String)object4);
                        charSequence2 = ((StringBuilder)object2).toString();
                        n14 = 4;
                        bl = false;
                        charSequence = "DownloadStatus";
                        object5 = null;
                        object2 = object3;
                        a$a.f((a$a)object3, (String)charSequence, (String)charSequence2, false, n14, null);
                        object4 = downloadManagerImpl.a;
                        object2 = downloadBean3.getResourceId();
                        if (object2 == null) {
                            object2 = downloadBean3.getUrl();
                        }
                        charSequence = downloadBean3.getName();
                        charSequence2 = new StringBuilder();
                        object5 = "resumeAllDownloading init resume  , resId = ";
                        ((StringBuilder)charSequence2).append((String)object5);
                        ((StringBuilder)charSequence2).append((String)object2);
                        ((StringBuilder)charSequence2).append(string2);
                        ((StringBuilder)charSequence2).append((String)charSequence);
                        object2 = ((StringBuilder)charSequence2).toString();
                        n13 = 1;
                        ((a$a)object3).c((String)object4, (String)object2, n13 != 0);
                        n15 = 3;
                        downloadBean3.setStatus(n15);
                        downloadManagerImpl.t(downloadBean3, n13 != 0);
                    }
                    bl = true;
                }
                this.S0();
                object3 = downloadManagerImpl.c;
                n15 = object3.contains(downloadBean3);
                if (n15 == 0) {
                    object3 = lg.a.a;
                    object4 = downloadManagerImpl.a;
                    object2 = downloadBean3.getName();
                    charSequence = new StringBuilder();
                    charSequence2 = "resumeAllDownloading\uff0c add 2 cache, name = ";
                    ((StringBuilder)charSequence).append((String)charSequence2);
                    ((StringBuilder)charSequence).append((String)object2);
                    object2 = ((StringBuilder)charSequence).toString();
                    n13 = 1;
                    ((a$a)object3).c((String)object4, (String)object2, n13 != 0);
                    object3 = downloadManagerImpl.c;
                    object3.add(downloadBean3);
                }
                object5 = iterator;
                n15 = 4;
                n17 = 2;
                n16 = 3;
                n13 = 1;
            }
        }
        if (bl) return;
        if (downloadBean2 != null) {
            void var11_22;
            int n21;
            int n22 = downloadBean2.getStatus();
            if (n22 == (n21 = 4)) {
                boolean bl4 = true;
            } else {
                boolean bl5 = false;
                object3 = null;
            }
            if (var11_22 == false) {
                object3 = lg.a.a;
                object4 = downloadManagerImpl.a;
                object2 = downloadBean2.getName();
                charSequence = new StringBuilder();
                charSequence2 = "------ has no loading, use wait, name = ";
                ((StringBuilder)charSequence).append((String)charSequence2);
                ((StringBuilder)charSequence).append((String)object2);
                object2 = ((StringBuilder)charSequence).toString();
                n13 = 1;
                ((a$a)object3).c((String)object4, (String)object2, n13 != 0);
                object3 = downloadManagerImpl.k;
                object4 = downloadBean2.getResourceId();
                if (object4 == null) {
                    object4 = downloadBean2.getUrl();
                }
                object3.remove(object4);
                downloadBean2.setStatus(3);
                boolean bl6 = false;
                object3 = null;
                int n23 = 2;
                boolean bl7 = false;
                object2 = null;
                g$a.a(downloadManagerImpl, downloadBean2, false, n23, null);
                this.S0();
                return;
            }
        }
        if (downloadBean == null) return;
        object3 = lg.a.a;
        object4 = downloadManagerImpl.a;
        object2 = downloadBean.getName();
        charSequence = new StringBuilder();
        charSequence2 = "------ has no loading, use error, name = ";
        ((StringBuilder)charSequence).append((String)charSequence2);
        ((StringBuilder)charSequence).append((String)object2);
        object2 = ((StringBuilder)charSequence).toString();
        n13 = 1;
        ((a$a)object3).c((String)object4, (String)object2, n13 != 0);
        object3 = downloadManagerImpl.m;
        object4 = downloadBean.getResourceId();
        if (object4 == null) {
            object4 = downloadBean.getUrl();
        }
        object3.remove(object4);
        downloadBean.setStatus(3);
        boolean bl8 = false;
        object3 = null;
        int n24 = 2;
        boolean bl9 = false;
        object2 = null;
        g$a.a(downloadManagerImpl, downloadBean, false, n24, null);
        this.S0();
    }

    public static /* synthetic */ jj.a Q() {
        return DownloadManagerImpl.i0();
    }

    private static final a Q0() {
        return (a)zg.c.e.a().h(a.class);
    }

    public static final /* synthetic */ jj.a R(DownloadManagerImpl downloadManagerImpl) {
        return downloadManagerImpl.m0();
    }

    private final void R0() {
        Object object;
        int n8;
        Iterator iterator = this.b;
        int n9 = ((ConcurrentHashMap)((Object)iterator)).size();
        if (n9 >= (n8 = (object = this.e) != null ? ((oy.c)object).e() : 2)) {
            iterator = this.b.entrySet().iterator();
            n8 = iterator.hasNext() ? 1 : 0;
            if (n8 != 0) {
                iterator = (Map.Entry)iterator.next();
                object = (String)iterator.getKey();
                iterator = ((com.transsnet.downloader.core.task.b)iterator.getValue()).b();
                int n10 = 3;
                ((DownloadBean)((Object)iterator)).setStatus(n10);
                Object object2 = this.d;
                if (object2 != null) {
                    object2.a((DownloadBean)((Object)iterator));
                }
                object2 = this.l;
                String string2 = ((DownloadBean)((Object)iterator)).getResourceId();
                if (string2 == null) {
                    string2 = ((DownloadBean)((Object)iterator)).getUrl();
                }
                object2.remove(string2);
                object2 = this.k;
                string2 = ((DownloadBean)((Object)iterator)).getResourceId();
                if (string2 == null) {
                    string2 = ((DownloadBean)((Object)iterator)).getUrl();
                }
                object2.add(string2);
                object2 = lg.a.a;
                string2 = ((DownloadBean)((Object)iterator)).getResourceId();
                iterator = ((DownloadBean)((Object)iterator)).getTotalTitleName();
                CharSequence charSequence = new StringBuilder();
                String string3 = "\u6709\u5176\u4ed6\u8d44\u6e90\u8fdb\u5165\u8fb9\u4e0b\u8fb9\u64ad \u5f53\u524d\u8d44\u6e90\u8f6c\u6362\u4e3awaiting setCurDownloadingToWait() --> 2--downloading2wait,resourceId=";
                charSequence.append(string3);
                charSequence.append(string2);
                string2 = ",name = ";
                charSequence.append(string2);
                charSequence.append((String)((Object)iterator));
                charSequence.append(" ");
                iterator = charSequence.toString();
                boolean bl = true;
                charSequence = "download";
                ((a$a)object2).c((String)charSequence, (String)((Object)iterator), bl);
                this.S0();
            } else {
                n8 = 0;
                object = null;
            }
            if (object != null) {
                iterator = (com.transsnet.downloader.core.task.b)this.b.remove(object);
            }
        }
    }

    public static final /* synthetic */ ConcurrentHashMap S(DownloadManagerImpl downloadManagerImpl) {
        return downloadManagerImpl.b;
    }

    private final void S0() {
        b b9 = this.j;
        if (b9 != null) {
            DownloadTaskStat downloadTaskStat = this.p;
            int n8 = this.k.size();
            downloadTaskStat.setWaitCount(n8);
            downloadTaskStat = this.p;
            n8 = this.l.size();
            downloadTaskStat.setLoadingCount(n8);
            downloadTaskStat = this.p;
            n8 = this.m.size();
            downloadTaskStat.setErrorCount(n8);
            downloadTaskStat = this.p;
            n8 = this.n.size();
            downloadTaskStat.setDoneCount(n8);
            a$a a$a = lg.a.a;
            String string2 = this.a;
            downloadTaskStat = this.p;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("-------- statChange, downloadStat = ");
            stringBuilder.append(downloadTaskStat);
            stringBuilder.append(" ");
            String string3 = stringBuilder.toString();
            int n9 = 4;
            a$a.f(a$a, string2, string3, false, n9, null);
            downloadTaskStat = this.p;
            b9.a(downloadTaskStat);
        }
    }

    public static final /* synthetic */ ConcurrentHashMap T(DownloadManagerImpl downloadManagerImpl) {
        return downloadManagerImpl.h;
    }

    private final void T0(DownloadBean downloadBean) {
        int n8;
        int n9 = downloadBean.getRootPathType();
        if (n9 == (n8 = 1)) {
            downloadBean.setTransferFailed(false);
            return;
        }
        n9 = downloadBean.getType();
        if (n9 == n8) {
            return;
        }
        kotlinx.coroutines.n0 n02 = this.v;
        DownloadManagerImpl$transferFile$1 downloadManagerImpl$transferFile$1 = new DownloadManagerImpl$transferFile$1(downloadBean, null);
        kotlinx.coroutines.i.d(n02, null, null, downloadManagerImpl$transferFile$1, 3, null);
    }

    public static final /* synthetic */ com.transsnet.downloader.core.c U(DownloadManagerImpl downloadManagerImpl) {
        return downloadManagerImpl.d;
    }

    private final void U0(DownloadBean downloadBean) {
        Set set = this.m;
        String string2 = downloadBean.getResourceId();
        if (string2 == null) {
            string2 = downloadBean.getUrl();
        }
        set.add(string2);
        set = this.l;
        string2 = downloadBean.getResourceId();
        if (string2 == null) {
            string2 = downloadBean.getUrl();
        }
        set.remove(string2);
        this.S0();
        this.F0();
    }

    public static final /* synthetic */ Set V(DownloadManagerImpl downloadManagerImpl) {
        return downloadManagerImpl.r;
    }

    private final void V0(DownloadBean downloadBean) {
        Set set = this.k;
        String string2 = downloadBean.getResourceId();
        if (string2 == null) {
            string2 = downloadBean.getUrl();
        }
        set.remove(string2);
        set = this.m;
        string2 = downloadBean.getResourceId();
        if (string2 == null) {
            string2 = downloadBean.getUrl();
        }
        set.remove(string2);
        this.D0(downloadBean);
    }

    public static final /* synthetic */ List W(DownloadManagerImpl downloadManagerImpl) {
        return downloadManagerImpl.c;
    }

    private final void W0(DownloadBean object) {
        boolean bl = ((DownloadBean)object).isCompleted();
        if (!bl && !(bl = ((DownloadBean)object).isRemoved())) {
            boolean bl2;
            Object object2 = lg.a.a;
            Object object3 = this.a;
            Object object4 = ((DownloadBean)object).getSubjectId();
            Object object5 = ((DownloadBean)object).getResourceId();
            Object object6 = ((DownloadBean)object).getTotalTitleName();
            int n8 = ((DownloadBean)object).getStatus();
            CharSequence charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("1- waitDownloadingAndStartNewTask,\u8fdb\u5165\u8fb9\u4e0b\u8fb9\u64ad subjectId=");
            ((StringBuilder)charSequence).append((String)object4);
            String string2 = ",resourceId=";
            ((StringBuilder)charSequence).append(string2);
            ((StringBuilder)charSequence).append((String)object5);
            ((StringBuilder)charSequence).append(",name = ");
            ((StringBuilder)charSequence).append((String)object6);
            ((StringBuilder)charSequence).append(",status = ");
            ((StringBuilder)charSequence).append(n8);
            object5 = ((StringBuilder)charSequence).toString();
            n8 = 4;
            charSequence = null;
            int n9 = 0;
            object6 = null;
            object4 = object2;
            a$a.v((a$a)object2, (String)object3, (String)object5, false, n8, null);
            boolean bl22 = true;
            ((DownloadBean)object).setDownloadingPlay(bl22);
            int bl3 = ((DownloadBean)object).getStatus();
            int n10 = 2;
            String string3 = " ";
            boolean bl4 = false;
            String string4 = "download";
            if (bl3 != n10 && (bl2 = ((DownloadBean)object).getStatus()) != bl22) {
                block28: {
                    boolean bl5;
                    boolean bl6;
                    object4 = this.i;
                    object3 = ((DownloadBean)object).getResourceId();
                    if (object3 == null) {
                        object3 = ((DownloadBean)object).getUrl();
                    }
                    ((ConcurrentHashMap)object4).remove(object3);
                    object4 = this.h;
                    object3 = ((DownloadBean)object).getResourceId();
                    if (object3 == null) {
                        object3 = ((DownloadBean)object).getUrl();
                    }
                    ((ConcurrentHashMap)object4).remove(object3);
                    ((DownloadBean)object).setPreDownload(false);
                    object4 = this.b;
                    object3 = ((DownloadBean)object).getResourceId();
                    if (object3 == null) {
                        object3 = ((DownloadBean)object).getUrl();
                    }
                    if (bl6 = ((ConcurrentHashMap)object4).containsKey(object3)) {
                        boolean bl7 = ((DownloadBean)object).isDownloading();
                        if (!bl7) {
                            object4 = this.b;
                            object3 = ((DownloadBean)object).getResourceId();
                            if (object3 == null) {
                                object3 = ((DownloadBean)object).getUrl();
                            }
                            ((ConcurrentHashMap)object4).remove(object3);
                            object3 = this.a;
                            object4 = ((DownloadBean)object).getName();
                            object5 = new StringBuilder();
                            ((StringBuilder)object5).append("waitDownloadingAndStartNewTask, isDownloading,error status , remove  name = ");
                            ((StringBuilder)object5).append((String)object4);
                            object5 = ((StringBuilder)object5).toString();
                            n8 = 4;
                            charSequence = null;
                            n9 = 0;
                            object6 = null;
                            object4 = object2;
                            a$a.f((a$a)object2, (String)object3, (String)object5, false, n8, null);
                        } else {
                            object = ((DownloadBean)object).getName();
                            object4 = new StringBuilder();
                            ((StringBuilder)object4).append("waitDownloadingAndStartNewTask, isDownloading name = ");
                            ((StringBuilder)object4).append((String)object);
                            ((StringBuilder)object4).append(string3);
                            object = ((StringBuilder)object4).toString();
                            object = new String[]{object};
                            ((a$a)object2).p(string4, (String[])object, bl22);
                            return;
                        }
                    }
                    this.R0();
                    object2 = this.c.iterator();
                    while (bl5 = object2.hasNext()) {
                        object4 = (DownloadBean)object2.next();
                        object3 = ((DownloadBean)object4).getResourceId();
                        boolean bl8 = Intrinsics.c(object3, object5 = ((DownloadBean)object).getResourceId());
                        if (!bl8) continue;
                        bl4 = bl22;
                        break block28;
                    }
                    object4 = object;
                }
                if (!bl4) {
                    object2 = this.c;
                    object2.add(object4);
                }
                object2 = this.e;
                boolean bl9 = false;
                object3 = null;
                if (object2 != null && (object5 = this.d) != null) {
                    object3 = this.k0((oy.c)object2, (com.transsnet.downloader.core.c)object5, (DownloadBean)object);
                }
                if (object3 != null) {
                    object = this.b;
                    object2 = ((DownloadBean)object4).getResourceId();
                    if (object2 == null) {
                        object2 = ((DownloadBean)object4).getUrl();
                    }
                    object.put(object2, object3);
                }
                ((DownloadBean)object4).setStatus(bl22 ? 1 : 0);
                object = this.d;
                if (object != null) {
                    object.a((DownloadBean)object4);
                }
                this.j0((DownloadBean)object4);
                object = this.k;
                object2 = ((DownloadBean)object4).getResourceId();
                if (object2 == null) {
                    object2 = ((DownloadBean)object4).getUrl();
                }
                object.remove(object2);
                object = this.m;
                object2 = ((DownloadBean)object4).getResourceId();
                if (object2 == null) {
                    object2 = ((DownloadBean)object4).getUrl();
                }
                object.remove(object2);
                object = this.l;
                object2 = ((DownloadBean)object4).getResourceId();
                if (object2 == null) {
                    object2 = ((DownloadBean)object4).getUrl();
                }
                object.add(object2);
                object = lg.a.a;
                object2 = ((DownloadBean)object4).getName();
                object4 = this.l;
                int n11 = object4.size();
                object5 = this.m;
                int n12 = object5.size();
                object6 = this.k;
                n9 = object6.size();
                StringBuilder stringBuilder = new StringBuilder();
                charSequence = "\u7531\u8fb9\u4e0b\u8fb9\u64ad\u89e6\u53d1\u7684\u4e0b\u8f7d\u8981\u5f00\u59cb\u4e86 2--prepareDownload, name = ";
                stringBuilder.append((String)charSequence);
                stringBuilder.append((String)object2);
                stringBuilder.append(", add loading, loading  = ");
                stringBuilder.append(n11);
                stringBuilder.append(", error  = ");
                stringBuilder.append(n12);
                stringBuilder.append(" , wait  = ");
                stringBuilder.append(n9);
                stringBuilder.append(string3);
                object2 = stringBuilder.toString();
                object2 = new String[]{object2};
                ((a$a)object).p(string4, (String[])object2, bl22);
                this.S0();
                if (object3 != null) {
                    object3.start();
                }
                return;
            }
            object4 = ((DownloadBean)object).getSubjectId();
            object5 = ((DownloadBean)object).getResourceId();
            object6 = ((DownloadBean)object).getName();
            StringBuilder stringBuilder = new StringBuilder();
            charSequence = "\u4e0b\u8f7d\u4e2d\u7684 \u53d8\u6210\u5f53\u524d\u8fb9\u4e0b\u8fb9\u64ad\u7684 waitDownloadingAndStartNewTask, subjectId=";
            stringBuilder.append((String)charSequence);
            stringBuilder.append((String)object4);
            stringBuilder.append(string2);
            stringBuilder.append((String)object5);
            stringBuilder.append(",status-- name = ");
            stringBuilder.append((String)object6);
            stringBuilder.append(string3);
            object4 = stringBuilder.toString();
            object4 = new String[]{object4};
            ((a$a)object2).p(string4, (String[])object4, bl22);
            boolean bl10 = ((DownloadBean)object).isPreDownload();
            if (bl10) {
                ((DownloadBean)object).setPreDownload(false);
                object4 = ((DownloadBean)object).getSubjectId();
                object5 = ((DownloadBean)object).getResourceId();
                object6 = ((DownloadBean)object).getName();
                n8 = ((DownloadBean)object).getEpse();
                charSequence = new StringBuilder();
                string3 = "preDownload \u9884\u4e0b\u8f7d\u7684 \u8f6c\u6b63\u53d8\u6210\u5f53\u524d\u8fb9\u4e0b\u8fb9\u64ad\u7684 subjectId=";
                ((StringBuilder)charSequence).append(string3);
                ((StringBuilder)charSequence).append((String)object4);
                ((StringBuilder)charSequence).append(string2);
                ((StringBuilder)charSequence).append((String)object5);
                ((StringBuilder)charSequence).append(",name= ");
                ((StringBuilder)charSequence).append((String)object6);
                ((StringBuilder)charSequence).append(" , epse = ");
                ((StringBuilder)charSequence).append(n8);
                object4 = ((StringBuilder)charSequence).toString();
                object4 = new String[]{object4};
                ((a$a)object2).p(string4, (String[])object4, bl22);
                object2 = this.k;
                object4 = ((DownloadBean)object).getResourceId();
                if (object4 == null) {
                    object4 = ((DownloadBean)object).getUrl();
                }
                object2.remove(object4);
                object2 = this.m;
                object4 = ((DownloadBean)object).getResourceId();
                if (object4 == null) {
                    object4 = ((DownloadBean)object).getUrl();
                }
                object2.remove(object4);
                object2 = this.l;
                object4 = ((DownloadBean)object).getResourceId();
                if (object4 == null) {
                    object4 = ((DownloadBean)object).getUrl();
                }
                object2.add(object4);
                ((DownloadBean)object).setStatus(n10);
                object2 = this.d;
                if (object2 != null) {
                    object2.a((DownloadBean)object);
                }
                this.S0();
                object2 = this.h;
                object4 = ((DownloadBean)object).getResourceId();
                if (object4 == null) {
                    object4 = ((DownloadBean)object).getUrl();
                }
                if ((object2 = (com.transsnet.downloader.core.task.b)((ConcurrentHashMap)object2).get(object4)) != null) {
                    this.R0();
                    object4 = this.b;
                    object3 = ((DownloadBean)object).getResourceId();
                    if (object3 == null) {
                        object3 = ((DownloadBean)object).getUrl();
                    }
                    object4.put(object3, object2);
                    object2 = this.h;
                    object4 = ((DownloadBean)object).getResourceId();
                    if (object4 == null) {
                        object4 = ((DownloadBean)object).getUrl();
                    }
                    ((ConcurrentHashMap)object2).remove(object4);
                }
            }
        }
    }

    public static final /* synthetic */ Lazy X() {
        return z;
    }

    public static final /* synthetic */ ConcurrentHashMap Y(DownloadManagerImpl downloadManagerImpl) {
        return downloadManagerImpl.i;
    }

    public static final /* synthetic */ com.transsnet.downloader.proxy.b Z(DownloadManagerImpl downloadManagerImpl) {
        return downloadManagerImpl.t;
    }

    public static final /* synthetic */ n0 a0(DownloadManagerImpl downloadManagerImpl) {
        return downloadManagerImpl.r0();
    }

    public static final /* synthetic */ a b0(DownloadManagerImpl downloadManagerImpl) {
        return downloadManagerImpl.s0();
    }

    public static final /* synthetic */ String c0(DownloadManagerImpl downloadManagerImpl) {
        return downloadManagerImpl.a;
    }

    public static final /* synthetic */ void d0(DownloadManagerImpl downloadManagerImpl) {
        downloadManagerImpl.C0();
    }

    public static final /* synthetic */ void e0(DownloadManagerImpl downloadManagerImpl, DownloadBean downloadBean) {
        downloadManagerImpl.E0(downloadBean);
    }

    public static final /* synthetic */ void f0(DownloadManagerImpl downloadManagerImpl, DownloadBean downloadBean) {
        downloadManagerImpl.U0(downloadBean);
    }

    public static final /* synthetic */ void g0(DownloadManagerImpl downloadManagerImpl, DownloadBean downloadBean) {
        downloadManagerImpl.V0(downloadBean);
    }

    public static final /* synthetic */ void h0(DownloadManagerImpl downloadManagerImpl, DownloadBean downloadBean) {
        downloadManagerImpl.W0(downloadBean);
    }

    private static final jj.a i0() {
        Object object = Utils.a();
        if (object != null) {
            AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
            object = appDatabase$g1.b((Context)object).o1();
        } else {
            object = null;
        }
        return object;
    }

    private final void j0(DownloadBean downloadBean) {
        DownloadNotificationUtils.a.n(downloadBean);
    }

    private final com.transsnet.downloader.core.task.b k0(oy.c c9, com.transsnet.downloader.core.c c10, DownloadBean downloadBean) {
        Object object = DownloadTaskUtil.a;
        boolean bl = ((DownloadTaskUtil)object).j();
        if (bl) {
            com.transsnet.downloader.proxy.b b9 = this.t;
            DownloadManagerImpl downloadManagerImpl = this;
            object = new DownloadTaskImpl2(c10, b9, downloadBean, c9, this);
        } else {
            com.transsnet.downloader.proxy.b b10 = this.t;
            object = new DownloadTaskImpl(c10, b10, downloadBean, c9, this);
        }
        return object;
    }

    private final void l0(DownloadBean downloadBean, boolean bl, Function1 function1) {
        kotlinx.coroutines.n0 n02 = this.v;
        DownloadManagerImpl$deleteItem$1 downloadManagerImpl$deleteItem$1 = new DownloadManagerImpl$deleteItem$1(downloadBean, this, function1, null);
        kotlinx.coroutines.i.d(n02, null, null, downloadManagerImpl$deleteItem$1, 3, null);
    }

    private final jj.a m0() {
        return (jj.a)this.o.getValue();
    }

    private final String n0() {
        return DownloadManagerImpl.class.getSimpleName();
    }

    private static final DownloadManagerImpl p0() {
        DownloadManagerImpl downloadManagerImpl = new DownloadManagerImpl(null);
        return downloadManagerImpl;
    }

    private final IPostDetailApi q0() {
        return (IPostDetailApi)this.x.getValue();
    }

    private final n0 r0() {
        return (n0)this.w.getValue();
    }

    private final a s0() {
        return (a)this.s.getValue();
    }

    private final void t0(String string2) {
        IPostDetailApi iPostDetailApi = this.q0();
        if (iPostDetailApi != null) {
            iPostDetailApi.m(string2);
        }
    }

    private final boolean u0() {
        Iterator iterator = this.b;
        int n8 = ((ConcurrentHashMap)((Object)iterator)).size();
        Object object = this.e;
        int n9 = object != null ? ((oy.c)object).e() : 2;
        boolean bl = false;
        a$a a$a = null;
        if (n8 >= n9) {
            iterator = this.b.entrySet().iterator();
            n9 = iterator.hasNext() ? 1 : 0;
            if (n9 != 0) {
                iterator = (Map.Entry)iterator.next();
                object = (String)iterator.getKey();
                iterator = ((com.transsnet.downloader.core.task.b)iterator.getValue()).b();
                a$a = lg.a.a;
                String string2 = this.a;
                String string3 = ((DownloadBean)((Object)iterator)).getTotalTitleName();
                int n10 = ((DownloadBean)((Object)iterator)).getStatus();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("curTask, name = ");
                stringBuilder.append(string3);
                stringBuilder.append(",status = ");
                stringBuilder.append(n10);
                string3 = stringBuilder.toString();
                int n11 = 4;
                n10 = 0;
                a$a.f(a$a, string2, string3, false, n11, null);
                bl = ((DownloadBean)((Object)iterator)).isDownloading();
            } else {
                object = "";
            }
            if (!bl && (n8 = object.length()) > 0) {
                iterator = this.b;
                ((ConcurrentHashMap)((Object)iterator)).remove(object);
            }
        }
        return bl;
    }

    private final boolean v0() {
        long l8 = SystemClock.elapsedRealtime();
        long l9 = this.f;
        long l10 = (l8 -= l9) - (l9 = 500L);
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            this.f = l8 = SystemClock.elapsedRealtime();
            return true;
        }
        return false;
    }

    private final void w0(boolean bl) {
        Object object = lg.a.a;
        Object object2 = this.a;
        CharSequence charSequence = new StringBuilder();
        String string2 = "isAutoPause, isAutoPause:";
        charSequence.append(string2);
        charSequence.append(bl);
        charSequence = charSequence.toString();
        boolean bl2 = true;
        ((a$a)object).c((String)object2, (String)charSequence, bl2);
        boolean bl3 = this.v0();
        if (bl3) {
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("pauseAll, ");
            ((StringBuilder)object2).append(bl);
            object2 = ((StringBuilder)object2).toString();
            charSequence = "download";
            ((a$a)object).c((String)charSequence, (String)object2, bl2);
            object = this.c.iterator();
            while (bl3 = object.hasNext()) {
                object2 = (DownloadBean)object.next();
                if (bl) {
                    int n8;
                    int n9 = ((DownloadBean)object2).getStatus();
                    if (n9 == (n8 = 4)) continue;
                    a$a a$a = lg.a.a;
                    String string3 = ((DownloadBean)object2).getTotalTitleName();
                    StringBuilder stringBuilder = new StringBuilder();
                    String string4 = "pauseAll, pauseInner:";
                    stringBuilder.append(string4);
                    stringBuilder.append(string3);
                    string3 = stringBuilder.toString();
                    a$a.c((String)charSequence, string3, bl2);
                    ((DownloadBean)object2).setAutoPause(bl2);
                    this.x0((DownloadBean)object2, false);
                    continue;
                }
                this.x0((DownloadBean)object2, false);
            }
        }
    }

    private final void x0(DownloadBean object, boolean bl) {
        Object object2;
        CharSequence charSequence;
        String string2;
        boolean bl2;
        boolean bl3;
        Object object3;
        Object object4;
        Object object5;
        int n8;
        block11: {
            boolean bl4;
            n8 = 0;
            ((DownloadBean)object).setPreDownload(false);
            object5 = this.c.iterator();
            while (bl4 = object5.hasNext()) {
                object4 = (DownloadBean)object5.next();
                String string3 = ((DownloadBean)object4).getResourceId();
                bl3 = Intrinsics.c(string3, object3 = ((DownloadBean)object).getResourceId());
                if (!bl3) continue;
                break block11;
            }
            bl4 = false;
            object4 = null;
        }
        if (object4 == null) {
            object5 = this.c;
            object5.add(object);
            object4 = object;
        }
        object5 = this.b;
        object = ((DownloadBean)object).getResourceId();
        object = (com.transsnet.downloader.core.task.b)object5.get(object);
        n8 = 4;
        bl3 = true;
        if (object != null && !(bl2 = Intrinsics.c(object3 = object.b(), object4))) {
            object3 = lg.a.a;
            string2 = this.a;
            charSequence = ((DownloadBean)object4).getTotalTitleName();
            object2 = object.b();
            StringBuilder stringBuilder = new StringBuilder();
            String string4 = "------pause, name: ";
            stringBuilder.append(string4);
            stringBuilder.append((String)charSequence);
            stringBuilder.append(", info:");
            stringBuilder.append(object2);
            charSequence = stringBuilder.toString();
            ((a$a)object3).c(string2, (String)charSequence, bl3);
            object = object.b();
            ((DownloadBean)object).setStatus(n8);
        }
        object = this.l;
        object3 = ((DownloadBean)object4).getResourceId();
        if (object3 == null) {
            object3 = ((DownloadBean)object4).getUrl();
        }
        object.remove(object3);
        object = this.m;
        object3 = ((DownloadBean)object4).getResourceId();
        if (object3 == null) {
            object3 = ((DownloadBean)object4).getUrl();
        }
        object.remove(object3);
        object = this.k;
        object3 = ((DownloadBean)object4).getResourceId();
        if (object3 == null) {
            object3 = ((DownloadBean)object4).getUrl();
        }
        object.add(object3);
        object = lg.a.a;
        object3 = this.a;
        string2 = ((DownloadBean)object4).getTotalTitleName();
        charSequence = new StringBuilder();
        object2 = "pause, name: ";
        ((StringBuilder)charSequence).append((String)object2);
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append(", downloadNext:");
        ((StringBuilder)charSequence).append(bl);
        ((StringBuilder)charSequence).append("\uff0c info:");
        ((StringBuilder)charSequence).append(object4);
        string2 = ((StringBuilder)charSequence).toString();
        ((a$a)object).c((String)object3, string2, bl3);
        this.S0();
        ((DownloadBean)object4).setStatus(n8);
        object = this.b;
        object5 = ((DownloadBean)object4).getResourceId();
        if (object5 == null) {
            object5 = ((DownloadBean)object4).getUrl();
        }
        ((ConcurrentHashMap)object).remove(object5);
        object = this.h;
        object5 = ((DownloadBean)object4).getResourceId();
        if (object5 == null) {
            object5 = ((DownloadBean)object4).getUrl();
        }
        ((ConcurrentHashMap)object).remove(object5);
        object = this.i;
        object5 = ((DownloadBean)object4).getResourceId();
        if (object5 == null) {
            object5 = ((DownloadBean)object4).getUrl();
        }
        ((ConcurrentHashMap)object).remove(object5);
        object = this.d;
        if (object != null) {
            object.a((DownloadBean)object4);
        }
        if (bl) {
            this.F0();
        }
    }

    static /* synthetic */ void y0(DownloadManagerImpl downloadManagerImpl, DownloadBean downloadBean, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = true;
        }
        downloadManagerImpl.x0(downloadBean, bl);
    }

    private final void z0(DownloadBean downloadBean) {
        Object object = this.h;
        boolean bl = object.isEmpty();
        if (!bl) {
            boolean bl2;
            object = this.h.entrySet().iterator();
            while (bl2 = object.hasNext()) {
                Object object2 = (Map.Entry)object.next();
                String string2 = (String)object2.getKey();
                object2 = ((com.transsnet.downloader.core.task.b)object2.getValue()).b();
                Object object3 = lg.a.a;
                String string3 = ((DownloadBean)object2).getTotalTitleName();
                boolean bl3 = System.identityHashCode(downloadBean);
                CharSequence charSequence = new StringBuilder();
                String string4 = "pause current preDownload, add to pool, name = ";
                charSequence.append(string4);
                charSequence.append(string3);
                charSequence.append("\uff0cHashCode = ");
                charSequence.append(bl3 ? 1 : 0);
                charSequence.append(" ");
                string3 = charSequence.toString();
                bl3 = true;
                charSequence = "download";
                ((a$a)object3).c((String)charSequence, string3, bl3);
                this.i.put(string2, object2);
                object3 = ((DownloadBean)object2).getResourceId();
                string3 = downloadBean != null ? downloadBean.getResourceId() : null;
                int n8 = Intrinsics.c(object3, string3);
                if (n8 == 0) {
                    n8 = 3;
                    ((DownloadBean)object2).setStatus(n8);
                }
                object2 = this.h;
                ((ConcurrentHashMap)object2).remove(string2);
            }
        }
    }

    public boolean A(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadInfo");
        ConcurrentHashMap concurrentHashMap = this.b;
        String string2 = downloadBean.getResourceId();
        if (string2 == null) {
            string2 = downloadBean.getUrl();
        }
        return concurrentHashMap.containsKey(string2);
    }

    public void B() {
        this.z0(null);
    }

    /*
     * Unable to fully structure code
     */
    public Object C(Continuation var1_1) {
        block11: {
            block12: {
                block8: {
                    block9: {
                        block10: {
                            var2_2 = var1_1 instanceof DownloadManagerImpl$scheduleDownloadTask$1;
                            if (var2_2 == 0) ** GOTO lbl-1000
                            var3_3 = var1_1;
                            var3_3 = (DownloadManagerImpl$scheduleDownloadTask$1)var1_1;
                            var4_4 = var3_3.label;
                            var5_5 = -1 << -1;
                            var6_6 = var4_4 & var5_5;
                            if (var6_6 != 0) {
                                var3_3.label = var4_4 -= var5_5;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var3_3 = new DownloadManagerImpl$scheduleDownloadTask$1(this, (Continuation)var1_1);
                            }
                            var1_1 = var3_3.result;
                            var7_7 = IntrinsicsKt.f();
                            var5_5 = var3_3.label;
                            var6_6 = 2;
                            var8_8 = 1;
                            if (var5_5 == 0) break block8;
                            if (var5_5 == var8_8) break block9;
                            if (var5_5 != var6_6) break block10;
                            ResultKt.b(var1_1);
                            break block11;
                        }
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    ResultKt.b(var1_1);
                    break block12;
                }
                ResultKt.b(var1_1);
                var1_1 = DownloadEsHelper.m.a();
                var3_3.label = var8_8;
                var1_1 = var1_1.C((Continuation)var3_3);
                if (var1_1 == var7_7) {
                    return var7_7;
                }
            }
            var1_1 = (List)var1_1;
            this.P0((List)var1_1);
            var1_1 = DownloadEsHelper.m.a();
            var3_3.label = var6_6;
            var5_5 = 0;
            var9_9 = null;
            var6_6 = 0;
            var10_10 = null;
            var1_1 = DownloadEsHelper.B(var1_1, false, (Continuation)var3_3, var8_8, null);
            if (var1_1 == var7_7) {
                return var7_7;
            }
        }
        var1_1 = (List)var1_1;
        if (var1_1 != null) {
            var1_1 = ((Iterable)var1_1).iterator();
            while ((var2_2 = var1_1.hasNext()) != 0) {
                var3_3 = (DownloadBean)var1_1.next();
                var4_4 = var3_3.isRead();
                if (var4_4 != var8_8) {
                    var7_7 = this.n;
                    var9_9 = var3_3.getResourceId();
                    if (var9_9 == null) {
                        var9_9 = var3_3.getUrl();
                    }
                    var4_4 = (int)var7_7.remove(var9_9);
                    Boxing.a((boolean)var4_4);
                }
                var11_11 = lg.a.a;
                var7_7 = var3_3.getResourceId();
                var2_2 = var3_3.isRead();
                var9_9 = new StringBuilder();
                var10_10 = "init add doneSet, resId = ";
                var9_9.append(var10_10);
                var9_9.append((String)var7_7);
                var7_7 = "\uff0c it.isRead = ";
                var9_9.append((String)var7_7);
                var9_9.append(var2_2);
                var12_12 = var9_9.toString();
                var13_13 = 4;
                var14_14 = "DownloadStatus";
                a$a.f(var11_11, var14_14, var12_12, false, var13_13, null);
            }
        }
        return Unit.a;
    }

    public void D(List object) {
        int n8;
        Object object2;
        int n9;
        Object object3 = "list";
        Intrinsics.h(object, (String)object3);
        int n10 = object.isEmpty();
        if (n10 != 0) {
            return;
        }
        n10 = object.size();
        int n11 = 0;
        String string2 = null;
        int n12 = 1;
        if (n10 == n12) {
            object = (DownloadBean)object.get(0);
            this.p((DownloadBean)object);
            return;
        }
        object3 = this.e;
        n10 = object3 != null ? ((oy.c)object3).e() : n12;
        Iterator iterator = null;
        for (int i8 = 0; i8 < n10; ++i8) {
            n9 = object.size();
            if (i8 >= n9) continue;
            object2 = (DownloadBean)object.get(i8);
            this.p((DownloadBean)object2);
        }
        iterator = object;
        iterator = ((Iterable)object).iterator();
        n9 = 0;
        object2 = null;
        while (true) {
            int n13;
            boolean bl = iterator.hasNext();
            n8 = 3;
            if (!bl) break;
            Object object4 = iterator.next();
            int n14 = n9 + 1;
            if (n9 < 0) {
                CollectionsKt.u();
            }
            object4 = (DownloadBean)object4;
            long l8 = System.currentTimeMillis();
            long l9 = n9;
            Object object5 = l8 + l9;
            ((DownloadBean)object4).setUpdateTimeStamp((Long)object5);
            l8 = System.currentTimeMillis() + l9;
            ((DownloadBean)object4).setCreateAt(l8);
            if (n9 >= n10 && n9 != (n13 = object.size() - n12)) {
                object2 = this.i;
                object5 = ((DownloadBean)object4).getResourceId();
                if (object5 == null) {
                    object5 = ((DownloadBean)object4).getUrl();
                }
                object2.put(object5, object4);
                object2 = this.h;
                object5 = ((DownloadBean)object4).getResourceId();
                if (object5 == null) {
                    object5 = ((DownloadBean)object4).getUrl();
                }
                ((ConcurrentHashMap)object2).remove(object5);
                object2 = this.c;
                n9 = object2.contains(object4) ? 1 : 0;
                if (n9 == 0) {
                    object2 = this.c;
                    object2.add(object4);
                }
                ((DownloadBean)object4).setPreDownload(false);
                ((DownloadBean)object4).setStatus(n8);
                object2 = this.d;
                if (object2 != null) {
                    object2.a((DownloadBean)object4);
                }
                object2 = this.k;
                String string3 = ((DownloadBean)object4).getResourceId();
                if (string3 == null) {
                    string3 = ((DownloadBean)object4).getUrl();
                }
                object2.add(string3);
                this.S0();
            }
            n9 = n14;
        }
        n11 = object.size() - n12;
        if (n11 >= (n10 -= n12)) {
            object3 = this.c;
            n10 = object3.contains(object = (DownloadBean)object.get(n11)) ? 1 : 0;
            if (n10 == 0) {
                object3 = this.c;
                object3.add(object);
            }
            if ((n10 = (int)(this.B0((DownloadBean)object) ? 1 : 0)) == 0) {
                ((DownloadBean)object).setStatus(n8);
                object3 = this.d;
                if (object3 != null) {
                    object3.a((DownloadBean)object);
                }
            }
            object3 = this.k;
            string2 = ((DownloadBean)object).getResourceId();
            if (string2 == null) {
                string2 = ((DownloadBean)object).getUrl();
            }
            object3.add(string2);
        }
        this.S0();
    }

    public void E() {
        this.S0();
    }

    public void F(s0 s02) {
        Intrinsics.h(s02, "listener");
        this.r.add(s02);
    }

    public void G(DownloadBean downloadBean) {
        String string2 = "downloadInfo";
        Intrinsics.h(downloadBean, string2);
        int n8 = this.v0();
        if (n8 != 0) {
            n8 = 2;
            DownloadManagerImpl.y0(this, downloadBean, false, n8, null);
        }
    }

    public void H() {
        this.t.c();
    }

    public void I(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadInfo");
        kotlinx.coroutines.n0 n02 = this.u;
        DownloadManagerImpl$onPreDownloadSuccess$1 downloadManagerImpl$onPreDownloadSuccess$1 = new DownloadManagerImpl$onPreDownloadSuccess$1(this, downloadBean, null);
        kotlinx.coroutines.i.d(n02, null, null, downloadManagerImpl$onPreDownloadSuccess$1, 3, null);
    }

    public Object a(String string2, int n8, String string3, Continuation continuation) {
        i0 i02 = y0.b();
        DownloadManagerImpl$transformDownloadPlayUrl$3 downloadManagerImpl$transformDownloadPlayUrl$3 = new DownloadManagerImpl$transformDownloadPlayUrl$3(string2, n8, string3, this, null);
        return kotlinx.coroutines.i.g(i02, downloadManagerImpl$transformDownloadPlayUrl$3, continuation);
    }

    public void b(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadInfo");
        this.T0(downloadBean);
        Object object = this.i;
        Object object2 = downloadBean.getResourceId();
        if (object2 == null) {
            object2 = downloadBean.getUrl();
        }
        ((ConcurrentHashMap)object).remove(object2);
        object = this.b;
        object2 = downloadBean.getResourceId();
        if (object2 == null) {
            object2 = downloadBean.getUrl();
        }
        ((ConcurrentHashMap)object).remove(object2);
        object = this.h;
        object2 = downloadBean.getResourceId();
        if (object2 == null) {
            object2 = downloadBean.getUrl();
        }
        ((ConcurrentHashMap)object).remove(object2);
        boolean bl = this.c.remove(downloadBean);
        a$a a$a = lg.a.a;
        String string2 = this.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("remove index ");
        ((StringBuilder)object2).append(bl);
        String string3 = ((StringBuilder)object2).toString();
        int n8 = 4;
        StringBuilder stringBuilder = null;
        object2 = a$a;
        a$a.f(a$a, string2, string3, false, n8, null);
        object = this.n;
        object2 = downloadBean.getResourceId();
        if (object2 == null) {
            object2 = downloadBean.getUrl();
        }
        object.add(object2);
        object = this.k;
        object2 = downloadBean.getResourceId();
        if (object2 == null) {
            object2 = downloadBean.getUrl();
        }
        object.remove(object2);
        object = DownloadStatusIconManager.h.a();
        boolean bl2 = false;
        ((DownloadStatusIconManager)object).w(false);
        object = this.l;
        object2 = downloadBean.getResourceId();
        if (object2 == null) {
            object2 = downloadBean.getUrl();
        }
        object.remove(object2);
        object = downloadBean.getName();
        object2 = downloadBean.getSubjectId();
        string2 = downloadBean.getResourceId();
        int n9 = downloadBean.getStatus();
        stringBuilder = new StringBuilder();
        String string4 = "onDownloadSuccess, name = ";
        stringBuilder.append(string4);
        stringBuilder.append((String)object);
        stringBuilder.append(" subjectId=");
        stringBuilder.append((String)object2);
        stringBuilder.append(" resourceId=");
        stringBuilder.append(string2);
        stringBuilder.append(", status = ");
        stringBuilder.append(n9);
        stringBuilder.append(" ");
        object = stringBuilder.toString();
        object = new String[]{object};
        bl2 = true;
        string2 = "download";
        a$a.p(string2, (String[])object, bl2);
        object = ((Iterable)this.r).iterator();
        while (bl2 = object.hasNext()) {
            object2 = (s0)object.next();
            object2.b(downloadBean);
        }
        this.S0();
        this.F0();
    }

    public void c(DownloadBean downloadBean, boolean bl) {
        boolean bl2;
        Intrinsics.h(downloadBean, "downloadInfo");
        Iterator iterator = ((Iterable)this.r).iterator();
        while (bl2 = iterator.hasNext()) {
            s0 s02 = (s0)iterator.next();
            s02.c(downloadBean, bl);
        }
    }

    public void d() {
        this.C0();
    }

    public void e(m0 m02) {
        Intrinsics.h(m02, "listener");
        this.q.add(m02);
    }

    public Object f(String string2, Continuation continuation) {
        return DownloadEsHelper.m.a().o(string2, continuation);
    }

    public void g(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadInfo");
        Set set = this.k;
        String string2 = downloadBean.getResourceId();
        if (string2 == null) {
            string2 = downloadBean.getUrl();
        }
        set.remove(string2);
        set = this.m;
        string2 = downloadBean.getResourceId();
        if (string2 == null) {
            string2 = downloadBean.getUrl();
        }
        set.remove(string2);
        this.D0(downloadBean);
    }

    public String h(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "bean");
        return this.t.f(downloadBean);
    }

    public boolean i() {
        return this.b.isEmpty() ^ true;
    }

    /*
     * Unable to fully structure code
     */
    public Object j(String var1_1, Continuation var2_2) {
        block8: {
            block7: {
                block5: {
                    block6: {
                        var3_3 = var2_2 instanceof DownloadManagerImpl$getDownloadedPlayBean$2;
                        if (!var3_3) ** GOTO lbl-1000
                        var4_4 = var2_2;
                        var4_4 = (DownloadManagerImpl$getDownloadedPlayBean$2)var2_2;
                        var5_5 = var4_4.label;
                        var6_6 = -1 << -1;
                        var7_7 = var5_5 & var6_6;
                        if (var7_7 != 0) {
                            var4_4.label = var5_5 -= var6_6;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var4_4 = new DownloadManagerImpl$getDownloadedPlayBean$2(this, (Continuation)var2_2);
                        }
                        var2_2 = var4_4.result;
                        var8_8 = IntrinsicsKt.f();
                        var6_6 = var4_4.label;
                        var7_7 = 1;
                        if (var6_6 == 0) break block5;
                        if (var6_6 != var7_7) break block6;
                        ResultKt.b(var2_2);
                        break block7;
                    }
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                ResultKt.b(var2_2);
                var2_2 = DownloadEsHelper.m;
                var9_9 = var2_2.a().S((String)var1_1);
                if (var9_9 == null) {
                    var2_2 = var2_2.a();
                    var4_4.label = var7_7;
                    if ((var2_2 = var2_2.R((String)var1_1, var4_4)) == var8_8) {
                        return var8_8;
                    } else {
                        ** GOTO lbl33
                    }
                }
                break block8;
            }
            var9_9 = var2_2;
            var9_9 = (DownloadBean)var2_2;
        }
        if (var9_9 == null || (var10_10 = var9_9.isCompleted()) != var7_7 || (var1_1 = var9_9.getPath()) == null || (var10_10 = var1_1.length()) <= 0) {
            var6_6 = 0;
            var9_9 = null;
        }
        return var9_9;
    }

    public void k(DownloadBean downloadBean) {
        String string2 = "downloadInfo";
        Intrinsics.h(downloadBean, string2);
        boolean bl = ThreadUtils.j();
        if (bl) {
            this.W0(downloadBean);
        } else {
            kotlinx.coroutines.n0 n02 = this.u;
            bl = false;
            string2 = null;
            DownloadManagerImpl$waitDownloadingAndStartNewTask$1 downloadManagerImpl$waitDownloadingAndStartNewTask$1 = new DownloadManagerImpl$waitDownloadingAndStartNewTask$1(this, downloadBean, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(n02, null, null, downloadManagerImpl$waitDownloadingAndStartNewTask$1, n8, null);
        }
    }

    public void l(DownloadBean downloadBean, Function1 function1) {
        Intrinsics.h(downloadBean, "downloadInfo");
        String string2 = downloadBean.getPath();
        n n8 = new n(this, downloadBean, function1, string2);
        this.l0(downloadBean, true, n8);
    }

    public void m() {
        this.w0(false);
    }

    public void n(b b9) {
        Intrinsics.h(b9, "listener");
        DownloadTaskStat downloadTaskStat = this.p;
        int n8 = this.k.size();
        downloadTaskStat.setWaitCount(n8);
        downloadTaskStat = this.p;
        n8 = this.l.size();
        downloadTaskStat.setLoadingCount(n8);
        downloadTaskStat = this.p;
        n8 = this.m.size();
        downloadTaskStat.setErrorCount(n8);
        downloadTaskStat = this.p;
        n8 = this.n.size();
        downloadTaskStat.setDoneCount(n8);
        downloadTaskStat = this.p;
        b9.a(downloadTaskStat);
        this.j = b9;
    }

    public void o() {
        this.t.h();
    }

    public Object o0(Continuation continuation) {
        return DownloadEsHelper.m.a().y(continuation);
    }

    public void p(DownloadBean object) {
        Intrinsics.h(object, "downloadInfo");
        a$a a$a = lg.a.a;
        String[] stringArray = this.n0();
        CharSequence charSequence = new StringBuilder();
        charSequence.append((String)stringArray);
        charSequence.append(" --> download() --> downloadInfo = ");
        charSequence.append(object);
        stringArray = charSequence.toString();
        charSequence = null;
        String string2 = "download";
        a$a.c(string2, (String)stringArray, false);
        boolean bl = this.A((DownloadBean)object);
        if (bl) {
            object = this.n0();
            stringArray = new StringBuilder();
            stringArray.append((String)object);
            stringArray.append(" --> download() --> \u4efb\u52a1\u5df2\u5b58\u5728");
            string2 = stringArray.toString();
            a$a.f(a$a, "download", string2, false, 4, null);
            return;
        }
        DownloadEsHelper.m.a().h();
        stringArray = this.c;
        bl = stringArray.contains(object);
        if (!bl) {
            stringArray = this.c;
            stringArray.add(object);
        }
        stringArray = this.n0();
        charSequence = ((DownloadBean)object).getName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)stringArray);
        stringBuilder.append(" --> download() -->, \u6dfb\u52a0\u65b0\u7684\u4efb\u52a1 -- name = ");
        stringBuilder.append((String)charSequence);
        stringBuilder.append(" ");
        stringArray = stringBuilder.toString();
        stringArray = new String[]{stringArray};
        a$a.p(string2, stringArray, true);
        this.D0((DownloadBean)object);
    }

    public void q() {
        this.t.b();
    }

    public void r(oy.c c9) {
        int n8;
        int n9;
        Intrinsics.h(c9, "config");
        Object object = this.e;
        if (object == null || object == null || (n9 = ((oy.c)object).e()) != (n8 = c9.e())) {
            int n10;
            n9 = c9.e();
            String string2 = " ";
            String string3 = ", cur:";
            String string4 = "download";
            int n11 = 1;
            if (n9 > n11 && (n9 = ((ConcurrentHashMap)(object = this.b)).size()) < (n10 = c9.e())) {
                object = this.c.iterator();
                while ((n10 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                    int n12;
                    DownloadBean downloadBean = (DownloadBean)object.next();
                    int n13 = downloadBean.isDownloading();
                    if (n13 != 0 || (n13 = downloadBean.getStatus()) == (n12 = 4)) continue;
                    n13 = c9.e();
                    Object object2 = this.b;
                    n12 = object2.size();
                    if ((n13 -= n12) <= 0) continue;
                    a$a a$a = lg.a.a;
                    object2 = this.n0();
                    int n14 = c9.e();
                    ConcurrentHashMap concurrentHashMap = this.b;
                    int n15 = concurrentHashMap.size();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append((String)object2);
                    stringBuilder.append(" --> set new config, start other task, task:");
                    stringBuilder.append(n14);
                    stringBuilder.append(string3);
                    stringBuilder.append(n15);
                    stringBuilder.append(string2);
                    object2 = stringBuilder.toString();
                    object2 = new String[]{object2};
                    a$a.p(string4, (String[])object2, n11 != 0);
                    this.p(downloadBean);
                }
            } else {
                object = this.b;
                n9 = ((ConcurrentHashMap)object).size();
                if (n9 > n11 && (n9 = ((ConcurrentHashMap)(object = this.b)).size()) > (n10 = c9.e())) {
                    object = this.c;
                    for (n9 = object.size() - n11; n9 > 0; n9 += -1) {
                        ConcurrentHashMap concurrentHashMap;
                        int n16;
                        Object object3 = (DownloadBean)this.c.get(n9);
                        int n17 = ((DownloadBean)object3).isDownloading();
                        if (n17 == 0 || (n17 = c9.e()) > (n16 = (concurrentHashMap = this.b).size())) continue;
                        n17 = 0;
                        this.x0((DownloadBean)object3, false);
                        object3 = lg.a.a;
                        String[] stringArray = this.n0();
                        n16 = c9.e();
                        ConcurrentHashMap concurrentHashMap2 = this.b;
                        int n18 = concurrentHashMap2.size();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append((String)stringArray);
                        stringBuilder.append(" --> set new config, pause task, task:");
                        stringBuilder.append(n16);
                        stringBuilder.append(string3);
                        stringBuilder.append(n18);
                        stringBuilder.append(string2);
                        stringArray = stringBuilder.toString();
                        stringArray = new String[]{stringArray};
                        ((a$a)object3).p(string4, stringArray, n11 != 0);
                    }
                }
            }
        }
        this.e = c9;
    }

    public void s(String string2, Function1 function1) {
        Object object;
        Object object2;
        boolean bl;
        Intrinsics.h(function1, "callback");
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Object object3 = this.c.iterator();
        while (bl = object3.hasNext()) {
            object2 = (DownloadBean)object3.next();
            object = ((DownloadBean)object2).getResourceId();
            boolean bl2 = TextUtils.equals((CharSequence)object, string2);
            if (!bl2) continue;
            ref$ObjectRef.element = object2;
            function1.invoke(object2);
            break;
        }
        if ((object3 = ref$ObjectRef.element) == null) {
            DownloadManagerImpl$getDownloadByResId$2 downloadManagerImpl$getDownloadByResId$2;
            object3 = this.u;
            object2 = downloadManagerImpl$getDownloadByResId$2;
            object = string2;
            downloadManagerImpl$getDownloadByResId$2 = new DownloadManagerImpl$getDownloadByResId$2(ref$ObjectRef, string2, function1, this, null);
            int n8 = 3;
            object = object3;
            kotlinx.coroutines.i.d((kotlinx.coroutines.n0)object3, null, null, downloadManagerImpl$getDownloadByResId$2, n8, null);
        }
    }

    public void t(DownloadBean downloadBean, boolean bl) {
        String string2 = "downloadInfo";
        Intrinsics.h(downloadBean, string2);
        boolean bl2 = this.v0();
        if (bl2 || bl) {
            Object object = this.c;
            bl = object.contains(downloadBean);
            if (!bl) {
                object = this.c;
                object.add(downloadBean);
            }
            object = lg.a.a;
            string2 = this.a;
            String string3 = downloadBean.getTotalTitleName();
            int bl3 = downloadBean.getStatus();
            StringBuilder stringBuilder = new StringBuilder();
            String string4 = "resume, name = ";
            stringBuilder.append(string4);
            stringBuilder.append(string3);
            stringBuilder.append(", cur status = ");
            stringBuilder.append(bl3);
            stringBuilder.append(", ");
            stringBuilder.append(downloadBean);
            string3 = stringBuilder.toString();
            boolean bl4 = true;
            ((a$a)object).c(string2, string3, bl4);
            object = this.k;
            string2 = downloadBean.getResourceId();
            if (string2 == null) {
                string2 = downloadBean.getUrl();
            }
            object.remove(string2);
            object = this.m;
            string2 = downloadBean.getResourceId();
            if (string2 == null) {
                string2 = downloadBean.getUrl();
            }
            object.remove(string2);
            this.D0(downloadBean);
        }
    }

    /*
     * Unable to fully structure code
     */
    public Object u(String var1_1, int var2_2, int var3_3, Continuation var4_4) {
        block8: {
            block7: {
                block5: {
                    block6: {
                        var5_5 = var4_4 instanceof DownloadManagerImpl$getDownloadedPlayBean$1;
                        if (!var5_5) ** GOTO lbl-1000
                        var6_6 = var4_4;
                        var6_6 = (DownloadManagerImpl$getDownloadedPlayBean$1)var4_4;
                        var7_7 = var6_6.label;
                        var8_8 = -1 << -1;
                        var9_9 = var7_7 & var8_8;
                        if (var9_9 != 0) {
                            var6_6.label = var7_7 -= var8_8;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var6_6 = new DownloadManagerImpl$getDownloadedPlayBean$1(this, (Continuation)var4_4);
                        }
                        var4_4 = var6_6.result;
                        var10_10 = IntrinsicsKt.f();
                        var8_8 = var6_6.label;
                        var9_9 = 1;
                        if (var8_8 == 0) break block5;
                        if (var8_8 != var9_9) break block6;
                        ResultKt.b(var4_4);
                        break block7;
                    }
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                ResultKt.b(var4_4);
                var4_4 = DownloadEsHelper.m;
                var11_11 = var4_4.a().K((String)var1_1, var2_2, var3_3);
                if (var11_11 == null) {
                    var4_4 = var4_4.a();
                    var6_6.label = var9_9;
                    if ((var4_4 = var4_4.J((String)var1_1, var2_2, var3_3, var6_6)) == var10_10) {
                        return var10_10;
                    } else {
                        ** GOTO lbl33
                    }
                }
                break block8;
            }
            var11_11 = var4_4;
            var11_11 = (DownloadBean)var4_4;
        }
        if (var11_11 == null || (var12_12 = var11_11.isCompleted()) != var9_9 || (var1_1 = var11_11.getPath()) == null || (var12_12 = var1_1.length()) <= 0) {
            var8_8 = 0;
            var11_11 = null;
        }
        return var11_11;
    }

    public void v(DownloadBean object) {
        Intrinsics.h(object, "downloadInfo");
        boolean bl = false;
        ((DownloadBean)object).setPreDownload(false);
        Object object2 = this.b;
        String string2 = ((DownloadBean)object).getResourceId();
        if (string2 == null) {
            string2 = ((DownloadBean)object).getUrl();
        }
        ((ConcurrentHashMap)object2).remove(string2);
        object2 = this.d;
        if (object2 != null) {
            object2.a((DownloadBean)object);
        }
        object2 = this.i;
        string2 = ((DownloadBean)object).getResourceId();
        if (string2 == null) {
            string2 = ((DownloadBean)object).getUrl();
        }
        ((ConcurrentHashMap)object2).remove(string2);
        object2 = this.h;
        string2 = ((DownloadBean)object).getResourceId();
        if (string2 == null) {
            string2 = ((DownloadBean)object).getUrl();
        }
        ((ConcurrentHashMap)object2).remove(string2);
        object2 = DownloadUtil.a;
        bl = ((DownloadUtil)object2).E((DownloadBean)object);
        if (bl) {
            this.N0((DownloadBean)object);
            return;
        }
        object2 = this.m;
        string2 = ((DownloadBean)object).getResourceId();
        if (string2 == null) {
            string2 = ((DownloadBean)object).getUrl();
        }
        object2.add(string2);
        object2 = this.l;
        string2 = ((DownloadBean)object).getResourceId();
        if (string2 == null) {
            string2 = ((DownloadBean)object).getUrl();
        }
        object2.remove(string2);
        object2 = lg.a.a;
        string2 = ((DownloadBean)object).getName();
        String string3 = ((DownloadBean)object).getResourceId();
        object = ((DownloadBean)object).getSubjectId();
        int n8 = this.l.size();
        int n9 = this.m.size();
        int n10 = this.k.size();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Download Failed, name = ");
        stringBuilder.append(string2);
        stringBuilder.append(", resourceId = ");
        stringBuilder.append(string3);
        stringBuilder.append("\uff0csubjectId = ");
        stringBuilder.append((String)object);
        stringBuilder.append("\uff0cremove from loading, add to error\uff0c loading  = ");
        stringBuilder.append(n8);
        stringBuilder.append(", error  = ");
        stringBuilder.append(n9);
        stringBuilder.append(" , wait  = ");
        stringBuilder.append(n10);
        stringBuilder.append(" ");
        object = stringBuilder.toString();
        ((a$a)object2).i("download", (String)object, true);
        this.S0();
        this.F0();
    }

    public void w() {
        this.O0(false);
    }

    public void x(m0 m02) {
        Intrinsics.h(m02, "listener");
        Set set = this.q;
        boolean bl = set.contains(m02);
        if (bl) {
            set = this.q;
            set.remove(m02);
        }
    }

    public Long y() {
        boolean bl;
        Iterator iterator = this.c.iterator();
        long l8 = 0L;
        while (bl = iterator.hasNext()) {
            DownloadBean downloadBean = (DownloadBean)iterator.next();
            long l9 = downloadBean.getProgress();
            l8 += l9;
        }
        return l8;
    }

    public void z(List list2, Function1 function1) {
        Object object;
        Object object2 = lg.a.a;
        String string2 = this.a;
        if (list2 != null) {
            int n8 = list2.size();
            object = n8;
        } else {
            boolean bl = false;
            object = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "remove list ,size = ";
        stringBuilder.append(string3);
        stringBuilder.append(object);
        object = stringBuilder.toString();
        int n9 = 4;
        stringBuilder = null;
        a$a.f((a$a)object2, string2, (String)object, false, n9, null);
        if (list2 != null) {
            object2 = new m(function1, this);
            function1 = null;
            this.L0(list2, 0, (Function1)object2);
        }
    }
}

