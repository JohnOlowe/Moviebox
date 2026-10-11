package com.transsion.transfer.impl.client;

import android.os.Build;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.gson.Gson;
import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.b0;
import com.transsion.transfer.androidasync.http.i;
import com.transsion.transfer.androidasync.http.k;
import com.transsion.transfer.impl.PingPongHelper;
import com.transsion.transfer.impl.TaskState;
import com.transsion.transfer.impl.entity.FileData;
import java.util.ArrayList;
import java.util.Iterator;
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

/* compiled from: source */
public final class TransferClient implements com.transsion.transfer.impl.e {

    /* renamed from: t  reason: collision with root package name */
    public static final a f67800t = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public static final String f67801u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public static volatile com.transsion.transfer.impl.e f67802v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public static String f67803w;
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public static String f67804x;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public static String f67805y;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f67806a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final String f67807b;

    /* renamed from: c  reason: collision with root package name */
    private final String f67808c;

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f67809d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f67810e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f67811f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f67812g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public volatile b0 f67813h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f67814i;

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f67815j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public PingPongHelper f67816k;

    /* renamed from: l  reason: collision with root package name */
    private final Lazy f67817l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public String f67818m;

    /* renamed from: n  reason: collision with root package name */
    private Function3 f67819n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public boolean f67820o;

    /* renamed from: p  reason: collision with root package name */
    private final PingPongHelper.a f67821p;

    /* renamed from: q  reason: collision with root package name */
    private final b f67822q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public final CopyOnWriteArrayList f67823r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public final h f67824s;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public static final Unit f(Function0 function0) {
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.f74408a;
        }

        private final String h() {
            long currentTimeMillis = System.currentTimeMillis();
            String str = Build.BRAND;
            String str2 = Build.MODEL;
            String str3 = Build.PRODUCT;
            return jv.d.b(currentTimeMillis + "&1000&" + str + UrlUtils.AND_MARK + str2 + UrlUtils.AND_MARK + str3);
        }

        public static /* synthetic */ void m(a aVar, String str, String str2, String str3, Function0 function0, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                str3 = aVar.h();
            }
            aVar.l(str, str2, str3, function0);
        }

        /* access modifiers changed from: private */
        public static final Unit n(Function0 function0) {
            function0.invoke();
            TransferClient.f67802v = null;
            return Unit.f74408a;
        }

        public final com.transsion.transfer.androidasync.http.h c(String str, String str2, String str3) {
            Intrinsics.h(str, "url");
            Intrinsics.h(str2, "clientIp");
            Intrinsics.h(str3, "transferId");
            com.transsion.transfer.androidasync.http.h hVar = new com.transsion.transfer.androidasync.http.h(str);
            hVar.c("clientIp", str2);
            hVar.c("transferId", str3);
            hVar.c("transferProtocolVersion", "1");
            hVar.y(AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS);
            return hVar;
        }

        public final i d(String str, String str2, String str3) {
            Intrinsics.h(str, "url");
            Intrinsics.h(str2, "clientIp");
            Intrinsics.h(str3, "transferId");
            i iVar = new i(str);
            iVar.c("clientIp", str2);
            iVar.c("transferId", str3);
            iVar.c("transferProtocolVersion", "1");
            iVar.y(AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS);
            return iVar;
        }

        public final void e(Function0 function0) {
            TransferClient.f67803w = null;
            TransferClient.f67804x = null;
            TransferClient.f67805y = null;
            mv.a.f76015a.b();
            if (TransferClient.f67802v != null) {
                com.transsion.transfer.impl.e B = TransferClient.f67802v;
                if (B != null) {
                    B.c(new k(function0));
                }
                TransferClient.f67802v = null;
            } else if (function0 != null) {
                function0.invoke();
            }
        }

        public final boolean g() {
            boolean z10;
            String w11;
            boolean z11;
            String H;
            boolean z12;
            String E = TransferClient.f67803w;
            if (E == null) {
                return false;
            }
            if (E.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!(!z10) || (w11 = TransferClient.f67804x) == null) {
                return false;
            }
            if (w11.length() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!(!z11) || (H = TransferClient.f67805y) == null) {
                return false;
            }
            if (H.length() == 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (!z12) {
                return true;
            }
            return false;
        }

        public final com.transsion.transfer.impl.e i() {
            com.transsion.transfer.impl.e B = TransferClient.f67802v;
            if (B == null) {
                synchronized (this) {
                    String E = TransferClient.f67803w;
                    Intrinsics.e(E);
                    String w11 = TransferClient.f67804x;
                    Intrinsics.e(w11);
                    String H = TransferClient.f67805y;
                    Intrinsics.e(H);
                    B = new TransferClient(E, w11, H, (DefaultConstructorMarker) null);
                    TransferClient.f67802v = B;
                }
            }
            return B;
        }

        public final String j() {
            return TransferClient.f67801u;
        }

        public final String k() {
            return TransferClient.f67805y;
        }

        public final void l(String str, String str2, String str3, Function0 function0) {
            Intrinsics.h(str, "serverIpNew");
            Intrinsics.h(str2, "clientIpNew");
            Intrinsics.h(str3, "transferIdNew");
            Intrinsics.h(function0, "callback");
            TransferClient.f67803w = str;
            TransferClient.f67804x = str2;
            TransferClient.f67805y = str3;
            if (TransferClient.f67802v == null) {
                function0.invoke();
                return;
            }
            com.transsion.transfer.impl.e B = TransferClient.f67802v;
            if (B != null) {
                B.c(new l(function0));
            }
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements Function2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TransferClient f67825a;

        b(TransferClient transferClient) {
            this.f67825a = transferClient;
        }

        public void a(List list, boolean z10) {
            Intrinsics.h(list, "list");
            this.f67825a.o0(list);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((List) obj, ((Boolean) obj2).booleanValue());
            return Unit.f74408a;
        }
    }

    /* compiled from: source */
    public static final class c extends AsyncHttpClient.j {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f67826a;

        c(Function0 function0) {
            this.f67826a = function0;
        }

        /* renamed from: d */
        public void c(Exception exc, k kVar, String str) {
            String str2;
            this.f67826a.invoke();
            TransferClient.f67800t.j();
            if (exc != null) {
                str2 = exc.getMessage();
            } else {
                str2 = null;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onCompleted: notifyServerClientClose ,");
            sb2.append(str2);
        }
    }

    /* compiled from: source */
    public static final class d extends AsyncHttpClient.j {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function1 f67827a;

        d(Function1 function1) {
            this.f67827a = function1;
        }

        /* renamed from: d */
        public void c(Exception exc, k kVar, String str) {
            String str2;
            TransferClient.f67800t.j();
            if (exc != null) {
                str2 = exc.getMessage();
            } else {
                str2 = null;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onCompleted: sendServerCreateNotify , e:");
            sb2.append(str2);
            this.f67827a.invoke(exc);
        }
    }

    /* compiled from: source */
    public static final class e extends AsyncHttpClient.j {
        e() {
        }

        /* renamed from: d */
        public void c(Exception exc, k kVar, String str) {
            String str2;
            TransferClient.f67800t.j();
            if (exc != null) {
                str2 = exc.getMessage();
            } else {
                str2 = null;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onCompleted: notifyServerClientSpaceLimit ,");
            sb2.append(str2);
        }
    }

    /* compiled from: source */
    public static final class f extends AsyncHttpClient.j {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f67828a;

        f(List list) {
            this.f67828a = list;
        }

        /* renamed from: d */
        public void c(Exception exc, k kVar, String str) {
            String str2;
            TransferClient.f67800t.j();
            List list = this.f67828a;
            if (exc != null) {
                str2 = exc.getMessage();
            } else {
                str2 = null;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onCompleted: notifyServerTaskFinish:");
            sb2.append(list);
            sb2.append(" ,");
            sb2.append(str2);
        }
    }

    /* compiled from: source */
    public static final class g implements PingPongHelper.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TransferClient f67832a;

        g(TransferClient transferClient) {
            this.f67832a = transferClient;
        }

        /* access modifiers changed from: private */
        public static final Unit c(TransferClient transferClient, boolean z10, String str) {
            Intrinsics.h(str, "error");
            if (!z10) {
                TransferClient.f67800t.j();
                transferClient.f67813h = null;
                transferClient.f67824s.M();
                transferClient.e0().q();
                transferClient.f67818m = null;
            } else {
                TransferClient.f67800t.j();
            }
            return Unit.f74408a;
        }

        public void a(String str, b0 b0Var) {
            Intrinsics.h(str, "remoteIp");
            Intrinsics.h(b0Var, "socket");
            TransferClient.f67800t.j();
            boolean y10 = this.f67832a.f67820o;
            String F = this.f67832a.f67806a;
            String x10 = this.f67832a.f67807b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("client detach socket has closed, disconnectByUser:");
            sb2.append(y10);
            sb2.append(", serverIp: ");
            sb2.append(F);
            sb2.append(", clientIp: ");
            sb2.append(x10);
            sb2.append(", start auto connect");
            b0Var.close();
            PingPongHelper C = this.f67832a.f67816k;
            if (C != null) {
                C.o();
            }
            this.f67832a.f67816k = null;
            if (!this.f67832a.f67820o) {
                TransferClient transferClient = this.f67832a;
                transferClient.W(new m(transferClient));
            }
        }
    }

    /* compiled from: source */
    public static final class h implements com.transsion.transfer.impl.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TransferClient f67833a;

        h(TransferClient transferClient) {
            this.f67833a = transferClient;
        }

        public void B(String str, long j11, long j12) {
            Object obj;
            Intrinsics.h(str, "remoteFilePath");
            Iterator it = mv.a.f76015a.d().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.c(str, ((FileData) obj).getFileRemotePath())) {
                    break;
                }
            }
            FileData fileData = (FileData) obj;
            if (fileData != null) {
                fileData.setState(2);
                fileData.setDownloadSize(j11);
                fileData.setFileSize(j12);
            }
            for (com.transsion.transfer.impl.f B : this.f67833a.f67823r) {
                B.B(str, j11, j12);
            }
        }

        public void I(String str, TaskState taskState, long j11, long j12, long j13, String str2) {
            Object obj;
            String str3 = str;
            TaskState taskState2 = taskState;
            Intrinsics.h(str3, "remoteFilePath");
            Intrinsics.h(taskState2, "state");
            Iterator it = mv.a.f76015a.d().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.c(str3, ((FileData) obj).getFileRemotePath())) {
                    break;
                }
            }
            FileData fileData = (FileData) obj;
            if (fileData == null || fileData.getState() == 5 || fileData.getState() == 6 || fileData.getState() == 3 || fileData.getState() == 4 || fileData.getState() == 7) {
                long j14 = j11;
                long j15 = j12;
            } else {
                fileData.setState(FileData.Companion.a(taskState2));
                fileData.setDownloadSize(j11);
                fileData.setFileSize(j12);
            }
            for (com.transsion.transfer.impl.f I : this.f67833a.f67823r) {
                I.I(str, taskState, j11, j12, j13, str2);
                long j16 = j12;
            }
            if (taskState2 == TaskState.SPACE_LIMIT) {
                this.f67833a.n0(str3, 7);
            }
        }

        public void M() {
            for (FileData fileData : mv.a.f76015a.d()) {
                if (!(fileData.getState() == 4 || fileData.getState() == 3 || fileData.getState() == 7)) {
                    fileData.setState(5);
                }
            }
            for (com.transsion.transfer.impl.f M : this.f67833a.f67823r) {
                M.M();
            }
        }

        public void j(int i11) {
            for (com.transsion.transfer.impl.f j11 : this.f67833a.f67823r) {
                j11.j(i11);
            }
        }

        public void o(String str) {
            Intrinsics.h(str, "remoteFilePath");
            for (com.transsion.transfer.impl.f o11 : this.f67833a.f67823r) {
                o11.o(str);
            }
        }
    }

    static {
        String name = TransferClient.class.getName();
        Intrinsics.g(name, "getName(...)");
        f67801u = name;
    }

    public /* synthetic */ TransferClient(String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3);
    }

    /* access modifiers changed from: private */
    public static final AsyncHttpClient S() {
        return AsyncHttpClient.w();
    }

    /* access modifiers changed from: private */
    public static final n T(TransferClient transferClient) {
        AsyncHttpClient b02 = transferClient.b0();
        Intrinsics.g(b02, "<get-client>(...)");
        return new n(b02, transferClient.f67807b, transferClient.f67808c, transferClient.g0(), transferClient.f67824s);
    }

    /* access modifiers changed from: private */
    public static final String U() {
        return Build.MODEL;
    }

    /* access modifiers changed from: private */
    public static final Unit V(TransferClient transferClient, Function0 function0) {
        b0 b0Var = transferClient.f67813h;
        if (b0Var != null) {
            b0Var.close();
        }
        transferClient.f67814i = false;
        PingPongHelper pingPongHelper = transferClient.f67816k;
        if (pingPongHelper != null) {
            pingPongHelper.o();
        }
        function0.invoke();
        transferClient.e0().q();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void W(Function2 function2) {
        this.f67820o = false;
        AsyncHttpClient b02 = b0();
        String str = this.f67807b;
        String str2 = this.f67808c;
        String d02 = d0();
        Intrinsics.g(d02, "<get-deviceName>(...)");
        String b11 = jv.a.b(d02);
        b02.L(h0("/pingpong?clientIp=" + str + "&transferId=" + str2 + "&deviceName=" + b11), "socket_connect", new h(this, function2));
    }

    /* access modifiers changed from: private */
    public static final void X(TransferClient transferClient, Function2 function2, Exception exc, b0 b0Var) {
        boolean z10 = false;
        transferClient.f67814i = false;
        if (exc == null) {
            transferClient.f67813h = b0Var;
            b0 b0Var2 = transferClient.f67813h;
            if (b0Var2 != null) {
                b0Var2.J(new i(transferClient));
            }
            b0 b0Var3 = transferClient.f67813h;
            if (b0Var3 != null) {
                b0Var3.p(new j(transferClient, b0Var));
            }
            String str = transferClient.f67806a;
            Intrinsics.e(b0Var);
            PingPongHelper pingPongHelper = new PingPongHelper(str, false, b0Var, transferClient.f67821p);
            pingPongHelper.n();
            transferClient.f67816k = pingPongHelper;
        } else {
            exc.printStackTrace();
            String str2 = transferClient.f67806a;
            String message = exc.getMessage();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("serverIP:");
            sb2.append(str2);
            sb2.append(" connect error: ");
            sb2.append(message);
            sb2.append(" ");
        }
        if (exc == null && b0Var != null) {
            z10 = true;
        }
        Boolean valueOf = Boolean.valueOf(z10);
        String message2 = exc.getMessage();
        if (message2 == null) {
            message2 = "";
        }
        function2.invoke(valueOf, message2);
    }

    /* access modifiers changed from: private */
    public static final void Y(TransferClient transferClient, String str) {
        Intrinsics.e(str);
        transferClient.j0(str);
    }

    /* access modifiers changed from: private */
    public static final void Z(TransferClient transferClient, b0 b0Var, Exception exc) {
        PingPongHelper pingPongHelper = transferClient.f67816k;
        if (pingPongHelper != null) {
            pingPongHelper.o();
        }
        PingPongHelper.a aVar = transferClient.f67821p;
        String str = transferClient.f67806a;
        Intrinsics.e(b0Var);
        aVar.a(str, b0Var);
    }

    /* access modifiers changed from: private */
    public static final o a0(TransferClient transferClient) {
        AsyncHttpClient b02 = transferClient.b0();
        Intrinsics.g(b02, "<get-client>(...)");
        return new o(b02, transferClient.f67807b, transferClient.f67808c, transferClient.g0(), transferClient.f67824s, transferClient.f67822q);
    }

    private final AsyncHttpClient b0() {
        return (AsyncHttpClient) this.f67810e.getValue();
    }

    private final n c0() {
        return (n) this.f67812g.getValue();
    }

    private final String d0() {
        return (String) this.f67809d.getValue();
    }

    /* access modifiers changed from: private */
    public final o e0() {
        return (o) this.f67811f.getValue();
    }

    /* access modifiers changed from: private */
    public final Gson f0() {
        return (Gson) this.f67815j.getValue();
    }

    private final String g0() {
        return (String) this.f67817l.getValue();
    }

    private final String h0(String str) {
        String str2 = g0() + str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("getUrl baseUrl: ");
        sb2.append(str2);
        return str2;
    }

    /* access modifiers changed from: private */
    public static final Gson i0() {
        return new Gson();
    }

    private final boolean j0(String str) {
        List list;
        if (!StringsKt.W(str, "cmd", false, 2, (Object) null)) {
            return false;
        }
        try {
            List S0 = StringsKt.S0(str, new String[]{UrlUtils.QUESTION_MARK}, false, 0, 6, (Object) null);
            int parseInt = Integer.parseInt((String) StringsKt.S0((CharSequence) S0.get(0), new String[]{UrlUtils.EQUAL_MARK}, false, 0, 6, (Object) null).get(1));
            if (S0.size() > 1) {
                list = StringsKt.S0((CharSequence) S0.get(1), new String[]{UrlUtils.AND_MARK}, false, 0, 6, (Object) null);
            } else {
                list = new ArrayList();
            }
            if (parseInt < 0) {
                k0(parseInt, list);
            } else {
                this.f67824s.j(parseInt);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return true;
    }

    private final void k0(int i11, List list) {
        b0 b0Var;
        if (i11 == -2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List S0 = StringsKt.S0((String) it.next(), new String[]{UrlUtils.EQUAL_MARK}, false, 0, 6, (Object) null);
                linkedHashMap.put(S0.get(0), jv.a.a((String) S0.get(1)));
            }
            String str = (String) linkedHashMap.get("deviceName");
            this.f67818m = str;
            Function3 function3 = this.f67819n;
            if (function3 != null) {
                function3.invoke(str, Boolean.TRUE, "client");
            }
        } else if (i11 == -1 && (b0Var = this.f67813h) != null) {
            b0Var.close();
        }
    }

    /* access modifiers changed from: private */
    public static final String l0(TransferClient transferClient) {
        String str = transferClient.f67806a;
        return "http://" + str + ":9890";
    }

    private final void m0(Function0 function0) {
        b0().v(f67800t.c(h0("/client/notifyClientClose"), this.f67807b, this.f67808c), new c(function0));
    }

    /* access modifiers changed from: private */
    public final void n0(String str, int i11) {
        AsyncHttpClient b02 = b0();
        i d11 = f67800t.d(h0("/client/notifyFileTaskError"), this.f67807b, this.f67808c);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair(str, Integer.valueOf(i11)));
        d11.w(new cv.f(f0().toJson((Object) arrayList)));
        b02.v(d11, new e());
    }

    /* access modifiers changed from: private */
    public final void o0(List list) {
        if (!list.isEmpty()) {
            AsyncHttpClient b02 = b0();
            i d11 = f67800t.d(h0("/client/notifyFileTaskFinish"), this.f67807b, this.f67808c);
            d11.w(new cv.f(f0().toJson((Object) list)));
            b02.v(d11, new f(list));
        }
    }

    public void a(Function1 function1) {
        Intrinsics.h(function1, "callback");
        b0().v(f67800t.c(h0("/client/notifyServerCreate"), this.f67807b, this.f67808c), new d(function1));
    }

    public void b(Function3 function3) {
        this.f67819n = function3;
    }

    public void c(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.f67820o = true;
        m0(new g(this, function0));
        this.f67823r.clear();
    }

    public void d(Function2 function2) {
        Boolean bool;
        b0 b0Var;
        b0 b0Var2;
        Intrinsics.h(function2, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        boolean z10 = true;
        if ((this.f67813h == null || (b0Var2 = this.f67813h) == null || !b0Var2.isOpen()) && !this.f67814i) {
            this.f67814i = true;
            W(function2);
            return;
        }
        b0 b0Var3 = this.f67813h;
        b0 b0Var4 = this.f67813h;
        if (b0Var4 != null) {
            bool = Boolean.valueOf(b0Var4.isOpen());
        } else {
            bool = null;
        }
        boolean z11 = this.f67814i;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("connect: socket:");
        sb2.append(b0Var3);
        sb2.append(", socket#isOpen:");
        sb2.append(bool);
        sb2.append(", socketConnecting:");
        sb2.append(z11);
        if (this.f67813h == null || (b0Var = this.f67813h) == null || !b0Var.isOpen()) {
            z10 = false;
        }
        function2.invoke(Boolean.valueOf(z10), "connect is process");
    }

    public void e(String str, Function2 function2) {
        Intrinsics.h(str, "root");
        Intrinsics.h(function2, "callback");
        b0().v(f67800t.c(h0("/client/getTransferFilesList"), this.f67807b, this.f67808c), new TransferClient$fetchList$1(function2, this, str));
    }

    public void f(FileData fileData) {
        Intrinsics.h(fileData, "fileData");
        e0().t(fileData);
    }

    public void g(com.transsion.transfer.impl.f fVar) {
        Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f67823r.remove(fVar);
    }

    public boolean h() {
        b0 b0Var = this.f67813h;
        if (b0Var == null || !b0Var.isOpen()) {
            return false;
        }
        return true;
    }

    public void i(String str, List list, Function1 function1) {
        List list2 = list;
        Function1 function12 = function1;
        Intrinsics.h(str, "root");
        Intrinsics.h(list2, "files");
        Intrinsics.h(function12, "notifyFileListener");
        ArrayList arrayList = new ArrayList();
        c0().e(list2);
        ArrayList arrayList2 = new ArrayList();
        for (Object next : list2) {
            FileData fileData = (FileData) next;
            boolean verifyFile = fileData.verifyFile();
            if (verifyFile) {
                this.f67824s.I(fileData.getFileRemotePath(), TaskState.FINISH, fileData.getFileSize(), fileData.getFileSize(), -1, (String) null);
                arrayList.add(fileData.getFileRemotePath());
            }
            if (!verifyFile) {
                arrayList2.add(next);
            }
        }
        List U0 = CollectionsKt.U0(arrayList2);
        function12.invoke(CollectionsKt.U0(arrayList));
        o0(arrayList);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("transferFiles: ");
        sb2.append(U0);
        e0().p(U0);
    }

    public String j() {
        return this.f67818m;
    }

    public void k(com.transsion.transfer.impl.f fVar) {
        Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f67823r.remove(fVar);
        this.f67823r.add(fVar);
    }

    private TransferClient(String str, String str2, String str3) {
        this.f67806a = str;
        this.f67807b = str2;
        this.f67808c = str3;
        this.f67809d = LazyKt.b(new a());
        this.f67810e = LazyKt.b(new b());
        this.f67811f = LazyKt.b(new c(this));
        this.f67812g = LazyKt.b(new d(this));
        this.f67815j = LazyKt.b(new e());
        this.f67817l = LazyKt.b(new f(this));
        this.f67821p = new g(this);
        this.f67822q = new b(this);
        this.f67823r = new CopyOnWriteArrayList();
        this.f67824s = new h(this);
    }
}
