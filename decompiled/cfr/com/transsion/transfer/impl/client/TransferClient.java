/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.client;

import android.os.Build;
import com.google.gson.Gson;
import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$j;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$k;
import com.transsion.transfer.androidasync.http.b0;
import com.transsion.transfer.androidasync.http.b0$c;
import com.transsion.transfer.impl.PingPongHelper;
import com.transsion.transfer.impl.PingPongHelper$a;
import com.transsion.transfer.impl.TaskState;
import com.transsion.transfer.impl.client.TransferClient$a;
import com.transsion.transfer.impl.client.TransferClient$b;
import com.transsion.transfer.impl.client.TransferClient$c;
import com.transsion.transfer.impl.client.TransferClient$d;
import com.transsion.transfer.impl.client.TransferClient$e;
import com.transsion.transfer.impl.client.TransferClient$f;
import com.transsion.transfer.impl.client.TransferClient$fetchList$1;
import com.transsion.transfer.impl.client.TransferClient$g;
import com.transsion.transfer.impl.client.TransferClient$h;
import com.transsion.transfer.impl.client.a;
import com.transsion.transfer.impl.client.b;
import com.transsion.transfer.impl.client.c;
import com.transsion.transfer.impl.client.d;
import com.transsion.transfer.impl.client.g;
import com.transsion.transfer.impl.client.h;
import com.transsion.transfer.impl.client.i;
import com.transsion.transfer.impl.client.j;
import com.transsion.transfer.impl.client.n;
import com.transsion.transfer.impl.client.o;
import com.transsion.transfer.impl.e;
import com.transsion.transfer.impl.entity.FileData;
import com.transsion.transfer.impl.f;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class TransferClient
implements e {
    public static final TransferClient$a t;
    private static final String u;
    private static volatile e v;
    private static String w;
    private static String x;
    private static String y;
    private final String a;
    private final String b;
    private final String c;
    private final Lazy d;
    private final Lazy e;
    private final Lazy f;
    private final Lazy g;
    private volatile b0 h;
    private boolean i;
    private final Lazy j;
    private PingPongHelper k;
    private final Lazy l;
    private String m;
    private Function3 n;
    private boolean o;
    private final PingPongHelper$a p;
    private final TransferClient$b q;
    private final CopyOnWriteArrayList r;
    private final TransferClient$h s;

    static {
        Object object = new TransferClient$a(null);
        t = object;
        object = TransferClient.class.getName();
        Intrinsics.g(object, "getName(...)");
        u = object;
    }

    private TransferClient(String object, String string2, String string3) {
        this.a = object;
        this.b = string2;
        this.c = string3;
        object = new a();
        this.d = object = LazyKt.b((Function0)object);
        object = new b();
        this.e = object = LazyKt.b((Function0)object);
        object = new c(this);
        this.f = object = LazyKt.b((Function0)object);
        object = new d(this);
        this.g = object = LazyKt.b((Function0)object);
        object = new com.transsion.transfer.impl.client.e();
        this.j = object = LazyKt.b((Function0)object);
        object = new com.transsion.transfer.impl.client.f(this);
        this.l = object = LazyKt.b((Function0)object);
        this.p = object = new TransferClient$g(this);
        this.q = object = new TransferClient$b(this);
        object = new CopyOnWriteArrayList();
        this.r = object;
        this.s = object = new TransferClient$h(this);
    }

    public /* synthetic */ TransferClient(String string2, String string3, String string4, DefaultConstructorMarker defaultConstructorMarker) {
        this(string2, string3, string4);
    }

    public static final /* synthetic */ Gson A(TransferClient transferClient) {
        return transferClient.f0();
    }

    public static final /* synthetic */ e B() {
        return v;
    }

    public static final /* synthetic */ PingPongHelper C(TransferClient transferClient) {
        return transferClient.k;
    }

    public static final /* synthetic */ TransferClient$h D(TransferClient transferClient) {
        return transferClient.s;
    }

    public static final /* synthetic */ String E() {
        return w;
    }

    public static final /* synthetic */ String F(TransferClient transferClient) {
        return transferClient.a;
    }

    public static final /* synthetic */ String G() {
        return u;
    }

    public static final /* synthetic */ String H() {
        return y;
    }

    public static final /* synthetic */ CopyOnWriteArrayList I(TransferClient transferClient) {
        return transferClient.r;
    }

    public static final /* synthetic */ void J(TransferClient transferClient, String string2, int n8) {
        transferClient.n0(string2, n8);
    }

    public static final /* synthetic */ void K(TransferClient transferClient, List list2) {
        transferClient.o0(list2);
    }

    public static final /* synthetic */ void L(String string2) {
        x = string2;
    }

    public static final /* synthetic */ void M(e e9) {
        v = e9;
    }

    public static final /* synthetic */ void N(TransferClient transferClient, PingPongHelper pingPongHelper) {
        transferClient.k = pingPongHelper;
    }

    public static final /* synthetic */ void O(TransferClient transferClient, String string2) {
        transferClient.m = string2;
    }

    public static final /* synthetic */ void P(String string2) {
        w = string2;
    }

    public static final /* synthetic */ void Q(TransferClient transferClient, b0 b02) {
        transferClient.h = b02;
    }

    public static final /* synthetic */ void R(String string2) {
        y = string2;
    }

    private static final AsyncHttpClient S() {
        return AsyncHttpClient.w();
    }

    private static final n T(TransferClient transferClient) {
        AsyncHttpClient asyncHttpClient = transferClient.b0();
        Intrinsics.g(asyncHttpClient, "<get-client>(...)");
        String string2 = transferClient.b;
        String string3 = transferClient.c;
        String string4 = transferClient.g0();
        TransferClient$h transferClient$h = transferClient.s;
        n n8 = new n(asyncHttpClient, string2, string3, string4, transferClient$h);
        return n8;
    }

    private static final String U() {
        return Build.MODEL;
    }

    private static final Unit V(TransferClient transferClient, Function0 function0) {
        Object object = transferClient.h;
        if (object != null) {
            object.close();
        }
        transferClient.i = false;
        object = transferClient.k;
        if (object != null) {
            ((PingPongHelper)object).o();
        }
        function0.invoke();
        transferClient.e0().q();
        return Unit.a;
    }

    private final void W(Function2 function2) {
        this.o = false;
        AsyncHttpClient asyncHttpClient = this.b0();
        String string2 = this.b;
        Object object = this.c;
        String string3 = this.d0();
        Intrinsics.g(string3, "<get-deviceName>(...)");
        string3 = jv.a.b(string3);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("/pingpong?clientIp=");
        stringBuilder.append(string2);
        stringBuilder.append("&transferId=");
        stringBuilder.append((String)object);
        stringBuilder.append("&deviceName=");
        stringBuilder.append(string3);
        string2 = stringBuilder.toString();
        string2 = this.h0(string2);
        object = new h(this, function2);
        asyncHttpClient.L(string2, "socket_connect", (AsyncHttpClient$k)object);
    }

    private static final void X(TransferClient object, Function2 function2, Exception object2, b0 b02) {
        boolean bl = false;
        ((TransferClient)object).i = false;
        if (object2 == null) {
            Object object3;
            ((TransferClient)object).h = b02;
            Object object4 = ((TransferClient)object).h;
            if (object4 != null) {
                object3 = new i((TransferClient)object);
                object4.J((b0$c)object3);
            }
            if ((object4 = ((TransferClient)object).h) != null) {
                object3 = new j((TransferClient)object, b02);
                object4.p((bv.a)object3);
            }
            object3 = ((TransferClient)object).a;
            Intrinsics.e(b02);
            PingPongHelper$a pingPongHelper$a = ((TransferClient)object).p;
            object4 = new PingPongHelper((String)object3, false, b02, pingPongHelper$a);
            ((PingPongHelper)object4).n();
            ((TransferClient)object).k = object4;
        } else {
            ((Throwable)object2).printStackTrace();
            object = ((TransferClient)object).a;
            String string2 = ((Throwable)object2).getMessage();
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "serverIP:";
            stringBuilder.append(string3);
            stringBuilder.append((String)object);
            stringBuilder.append(" connect error: ");
            stringBuilder.append(string2);
            object = " ";
            stringBuilder.append((String)object);
        }
        if (object2 == null && b02 != null) {
            bl = true;
        }
        object = bl;
        if ((object2 = ((Throwable)object2).getMessage()) == null) {
            object2 = "";
        }
        function2.invoke(object, object2);
    }

    private static final void Y(TransferClient transferClient, String string2) {
        Intrinsics.e(string2);
        transferClient.j0(string2);
    }

    private static final void Z(TransferClient object, b0 b02, Exception object2) {
        object2 = ((TransferClient)object).k;
        if (object2 != null) {
            ((PingPongHelper)object2).o();
        }
        object2 = ((TransferClient)object).p;
        object = ((TransferClient)object).a;
        Intrinsics.e(b02);
        object2.a((String)object, b02);
    }

    private static final o a0(TransferClient transferClient) {
        AsyncHttpClient asyncHttpClient = transferClient.b0();
        Intrinsics.g(asyncHttpClient, "<get-client>(...)");
        String string2 = transferClient.b;
        String string3 = transferClient.c;
        String string4 = transferClient.g0();
        TransferClient$h transferClient$h = transferClient.s;
        TransferClient$b transferClient$b = transferClient.q;
        o o8 = new o(asyncHttpClient, string2, string3, string4, transferClient$h, transferClient$b);
        return o8;
    }

    private final AsyncHttpClient b0() {
        return (AsyncHttpClient)this.e.getValue();
    }

    private final n c0() {
        return (n)this.g.getValue();
    }

    private final String d0() {
        return (String)this.d.getValue();
    }

    private final o e0() {
        return (o)this.f.getValue();
    }

    private final Gson f0() {
        return (Gson)this.j.getValue();
    }

    private final String g0() {
        return (String)this.l.getValue();
    }

    private final String h0(String string2) {
        CharSequence charSequence = this.g0();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)charSequence);
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("getUrl baseUrl: ");
        ((StringBuilder)charSequence).append(string2);
        return string2;
    }

    private static final Gson i0() {
        Gson gson = new Gson();
        return gson;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean j0(String object) {
        Exception exception2;
        int n8;
        block5: {
            int n9;
            block4: {
                block3: {
                    n9 = 0;
                    Object object2 = null;
                    Object object3 = "cmd";
                    String[] stringArray = null;
                    n8 = StringsKt.W((String)object, (String)object3, false, 2, null) ? 1 : 0;
                    if (n8 == 0) return false;
                    n8 = 1;
                    object2 = "?";
                    try {
                        String[] stringArray2 = new String[]{object2};
                        int n10 = 6;
                        int n11 = 0;
                        object = StringsKt.S0((CharSequence)object, stringArray2, false, 0, n10, null);
                        object3 = object2 = object.get(0);
                        object3 = (CharSequence)object2;
                        object2 = "=";
                        stringArray = new String[]{object2};
                        n11 = 6;
                        stringArray2 = null;
                        object2 = StringsKt.S0((CharSequence)object3, stringArray, false, 0, n11, null);
                        object2 = object2.get(n8);
                        object2 = (String)object2;
                        n9 = Integer.parseInt((String)object2);
                        int n12 = object.size();
                        if (n12 <= n8) break block3;
                        object3 = object = object.get(n8);
                        object3 = (CharSequence)object;
                        object = "&";
                        stringArray = new String[]{object};
                        n11 = 6;
                        stringArray2 = null;
                        object = StringsKt.S0((CharSequence)object3, stringArray, false, 0, n11, null);
                        break block4;
                    }
                    catch (Exception exception2) {
                        break block5;
                    }
                }
                object = new ArrayList();
            }
            if (n9 < 0) {
                this.k0(n9, (List)object);
                return n8 != 0;
            }
            object = this.s;
            ((TransferClient$h)object).j(n9);
            return n8 != 0;
        }
        exception2.printStackTrace();
        return n8 != 0;
    }

    private final void k0(int n8, List object) {
        int n9 = -2;
        if (n8 != n9) {
            b0 b02;
            int n10 = -1;
            if (n8 == n10 && (b02 = this.h) != null) {
                b02.close();
            }
        } else {
            Object object2;
            Object object3;
            Object object4 = new LinkedHashMap();
            object = ((Iterable)object).iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                object3 = object.next();
                object2 = object3;
                object2 = (String)object3;
                String[] stringArray = new String[]{"="};
                int n11 = 6;
                object3 = StringsKt.S0(object2, stringArray, false, 0, n11, null);
                object2 = object3.get(0);
                int n12 = 1;
                object3 = jv.a.a((String)object3.get(n12));
                object4.put(object2, object3);
            }
            this.m = object4 = (String)object4.get("deviceName");
            object = this.n;
            if (object != null) {
                object3 = Boolean.TRUE;
                object2 = "client";
                object.invoke(object4, object3, object2);
            }
        }
    }

    public static /* synthetic */ void l(TransferClient transferClient, String string2) {
        TransferClient.Y(transferClient, string2);
    }

    private static final String l0(TransferClient object) {
        object = ((TransferClient)object).a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("http://");
        stringBuilder.append((String)object);
        stringBuilder.append(":9890");
        return stringBuilder.toString();
    }

    public static /* synthetic */ Gson m() {
        return TransferClient.i0();
    }

    private final void m0(Function0 function0) {
        AsyncHttpClient asyncHttpClient = this.b0();
        Object object = t;
        Object object2 = this.h0("/client/notifyClientClose");
        String string2 = this.b;
        String string3 = this.c;
        object = ((TransferClient$a)object).c((String)object2, string2, string3);
        object2 = new TransferClient$c(function0);
        asyncHttpClient.v((com.transsion.transfer.androidasync.http.j)object, (AsyncHttpClient$j)object2);
    }

    public static /* synthetic */ String n(TransferClient transferClient) {
        return TransferClient.l0(transferClient);
    }

    private final void n0(String object, int n8) {
        AsyncHttpClient asyncHttpClient = this.b0();
        Object object2 = t;
        ArrayList<Object> arrayList = this.h0("/client/notifyFileTaskError");
        Object object3 = this.b;
        String string2 = this.c;
        object2 = ((TransferClient$a)object2).d((String)((Object)arrayList), (String)object3, string2);
        arrayList = new ArrayList<Object>();
        Object object4 = n8;
        object3 = new Pair(object, object4);
        arrayList.add(object3);
        object4 = this.f0().toJson(arrayList);
        object = new cv.f((String)object4);
        ((com.transsion.transfer.androidasync.http.j)object2).w((cv.a)object);
        object = new TransferClient$e();
        asyncHttpClient.v((com.transsion.transfer.androidasync.http.j)object2, (AsyncHttpClient$j)object);
    }

    public static /* synthetic */ Unit o(TransferClient transferClient, Function0 function0) {
        return TransferClient.V(transferClient, function0);
    }

    private final void o0(List list2) {
        boolean bl = list2.isEmpty();
        if (bl) {
            return;
        }
        AsyncHttpClient asyncHttpClient = this.b0();
        Object object = t;
        Object object2 = this.h0("/client/notifyFileTaskFinish");
        String string2 = this.b;
        String string3 = this.c;
        object = ((TransferClient$a)object).d((String)object2, string2, string3);
        string2 = this.f0().toJson(list2);
        object2 = new cv.f(string2);
        ((com.transsion.transfer.androidasync.http.j)object).w((cv.a)object2);
        object2 = new TransferClient$f(list2);
        asyncHttpClient.v((com.transsion.transfer.androidasync.http.j)object, (AsyncHttpClient$j)object2);
    }

    public static /* synthetic */ o p(TransferClient transferClient) {
        return TransferClient.a0(transferClient);
    }

    public static /* synthetic */ void q(TransferClient transferClient, b0 b02, Exception exception) {
        TransferClient.Z(transferClient, b02, exception);
    }

    public static /* synthetic */ AsyncHttpClient r() {
        return TransferClient.S();
    }

    public static /* synthetic */ String s() {
        return TransferClient.U();
    }

    public static /* synthetic */ n t(TransferClient transferClient) {
        return TransferClient.T(transferClient);
    }

    public static /* synthetic */ void u(TransferClient transferClient, Function2 function2, Exception exception, b0 b02) {
        TransferClient.X(transferClient, function2, exception, b02);
    }

    public static final /* synthetic */ void v(TransferClient transferClient, Function2 function2) {
        transferClient.W(function2);
    }

    public static final /* synthetic */ String w() {
        return x;
    }

    public static final /* synthetic */ String x(TransferClient transferClient) {
        return transferClient.b;
    }

    public static final /* synthetic */ boolean y(TransferClient transferClient) {
        return transferClient.o;
    }

    public static final /* synthetic */ o z(TransferClient transferClient) {
        return transferClient.e0();
    }

    public void a(Function1 function1) {
        Intrinsics.h(function1, "callback");
        AsyncHttpClient asyncHttpClient = this.b0();
        Object object = t;
        Object object2 = this.h0("/client/notifyServerCreate");
        String string2 = this.b;
        String string3 = this.c;
        object = ((TransferClient$a)object).c((String)object2, string2, string3);
        object2 = new TransferClient$d(function1);
        asyncHttpClient.v((com.transsion.transfer.androidasync.http.j)object, (AsyncHttpClient$j)object2);
    }

    public void b(Function3 function3) {
        this.n = function3;
    }

    public void c(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.o = true;
        g g9 = new g(this, function0);
        this.m0(g9);
        this.r.clear();
    }

    public void d(Function2 function2) {
        boolean bl;
        Intrinsics.h(function2, "listener");
        Object object = this.h;
        boolean bl2 = true;
        if (object != null && (object = this.h) != null && (bl = object.isOpen()) == bl2 || (bl = this.i)) {
            object = this.h;
            Object object2 = this.h;
            if (object2 != null) {
                boolean bl3 = object2.isOpen();
                object2 = bl3;
            } else {
                boolean bl4 = false;
                object2 = null;
            }
            boolean bl5 = this.i;
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "connect: socket:";
            stringBuilder.append(string2);
            stringBuilder.append(object);
            stringBuilder.append(", socket#isOpen:");
            stringBuilder.append(object2);
            stringBuilder.append(", socketConnecting:");
            stringBuilder.append(bl5);
            object = this.h;
            if (object == null || (object = this.h) == null || (bl = object.isOpen()) != bl2) {
                bl2 = false;
            }
            object = bl2;
            function2.invoke(object, "connect is process");
            return;
        }
        this.i = bl2;
        this.W(function2);
    }

    public void e(String string2, Function2 function2) {
        Intrinsics.h(string2, "root");
        Intrinsics.h(function2, "callback");
        AsyncHttpClient asyncHttpClient = this.b0();
        Object object = t;
        Object object2 = this.h0("/client/getTransferFilesList");
        String string3 = this.b;
        String string4 = this.c;
        object = ((TransferClient$a)object).c((String)object2, string3, string4);
        object2 = new TransferClient$fetchList$1(function2, this, string2);
        asyncHttpClient.v((com.transsion.transfer.androidasync.http.j)object, (AsyncHttpClient$j)object2);
    }

    public void f(FileData fileData) {
        Intrinsics.h(fileData, "fileData");
        this.e0().t(fileData);
    }

    public void g(f f9) {
        Intrinsics.h(f9, "listener");
        this.r.remove(f9);
    }

    public boolean h() {
        boolean bl;
        boolean bl2;
        b0 b02 = this.h;
        boolean bl3 = false;
        if (b02 != null && (bl2 = b02.isOpen()) == (bl = true)) {
            bl3 = bl;
        }
        return bl3;
    }

    public void i(String string2, List list2, Function1 function1) {
        boolean bl;
        TransferClient transferClient = this;
        Object object = list2;
        Object object2 = function1;
        List list3 = string2;
        Intrinsics.h(string2, "root");
        Intrinsics.h(list2, "files");
        Intrinsics.h(function1, "notifyFileListener");
        ArrayList<Object> arrayList = new ArrayList<Object>();
        this.c0().e(list2);
        object = list2;
        list3 = new List();
        object = object.iterator();
        while (bl = object.hasNext()) {
            Object e9 = object.next();
            Object object3 = e9;
            object3 = (FileData)e9;
            boolean bl2 = ((FileData)object3).verifyFile();
            if (bl2) {
                TransferClient$h transferClient$h = transferClient.s;
                String string3 = ((FileData)object3).getFileRemotePath();
                TaskState taskState = TaskState.FINISH;
                long l8 = ((FileData)object3).getFileSize();
                long l9 = ((FileData)object3).getFileSize();
                long l10 = -1;
                transferClient$h.I(string3, taskState, l8, l9, l10, null);
                object3 = ((FileData)object3).getFileRemotePath();
                arrayList.add(object3);
            }
            if (bl2) continue;
            list3.add(e9);
        }
        object = CollectionsKt.U0(list3);
        list3 = CollectionsKt.U0(arrayList);
        object2.invoke(list3);
        transferClient.o0(arrayList);
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("transferFiles: ");
        ((StringBuilder)object2).append(object);
        this.e0().p((List)object);
    }

    public String j() {
        return this.m;
    }

    public void k(f f9) {
        Intrinsics.h(f9, "listener");
        this.r.remove(f9);
        this.r.add(f9);
    }
}

