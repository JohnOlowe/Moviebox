package com.transsion.transfer.impl;

import android.app.Application;
import android.os.Environment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.impl.entity.FileData;
import java.io.File;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class ClientViewModel extends androidx.lifecycle.b {

    /* renamed from: b  reason: collision with root package name */
    private final Application f67738b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final b0 f67739c = new b0();

    /* renamed from: d  reason: collision with root package name */
    private final jv.b f67740d = new jv.b();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final jv.b f67741e = new jv.b();
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final jv.b f67742f = new jv.b();

    /* renamed from: g  reason: collision with root package name */
    private final jv.b f67743g = new jv.b();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public String f67744h;

    /* renamed from: i  reason: collision with root package name */
    private final a f67745i = new a(this);

    /* renamed from: j  reason: collision with root package name */
    private final b f67746j = new b(this);

    /* compiled from: source */
    public static final class a implements Function3 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ClientViewModel f67747a;

        a(ClientViewModel clientViewModel) {
            this.f67747a = clientViewModel;
        }

        public void a(String str, boolean z10, String str2) {
            this.f67747a.f67744h = str;
            this.f67747a.f67739c.n(Boolean.valueOf(z10));
            if (!z10) {
                kv.b.f75613a.j(str2, TransferClient.f67800t.k());
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((String) obj, ((Boolean) obj2).booleanValue(), (String) obj3);
            return Unit.f74408a;
        }
    }

    /* compiled from: source */
    public static final class b implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ClientViewModel f67748a;

        b(ClientViewModel clientViewModel) {
            this.f67748a = clientViewModel;
        }

        public void B(String str, long j11, long j12) {
            Intrinsics.h(str, "remoteFilePath");
            this.f67748a.f67742f.n(new Pair(str, new Triple(TaskState.TRANSFERRING, Long.valueOf(j11), Long.valueOf(j12))));
        }

        public void I(String str, TaskState taskState, long j11, long j12, long j13, String str2) {
            String str3 = str;
            TaskState taskState2 = taskState;
            Intrinsics.h(str, "remoteFilePath");
            Intrinsics.h(taskState, "state");
            if (taskState2 == TaskState.CONNECTING) {
                kv.b.f75613a.h(str, j12, TransferClient.f67800t.k());
            } else {
                long j14 = j12;
                if (taskState2 == TaskState.FINISH) {
                    kv.b.f75613a.g(str, true, (String) null, j12, j13, TransferClient.f67800t.k());
                } else if (taskState2 == TaskState.ERROR || taskState2 == TaskState.NO_FILE) {
                    kv.b.f75613a.g(str, false, "file no found", j11, j13, TransferClient.f67800t.k());
                }
            }
            this.f67748a.f67742f.n(new Pair(str, new Triple(taskState, Long.valueOf(j11), Long.valueOf(j12))));
        }

        public void M() {
            this.f67748a.f67739c.n(Boolean.FALSE);
            kv.b.f75613a.j("normal", TransferClient.f67800t.k());
        }

        public void j(int i11) {
            this.f67748a.f67741e.n(Integer.valueOf(i11));
        }

        public void o(String str) {
            Intrinsics.h(str, "remoteFilePath");
            this.f67748a.f67742f.n(new Pair(str, null));
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ClientViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
        this.f67738b = application;
    }

    /* access modifiers changed from: private */
    public static final Unit A(Function1 function1, Exception exc) {
        String str;
        boolean z10;
        if (exc != null) {
            str = exc.getMessage();
        } else {
            str = null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sendServerCreateNotify:  ");
        sb2.append(str);
        if (exc == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        function1.invoke(Boolean.valueOf(z10));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit D(List list) {
        Intrinsics.h(list, "it");
        kv.b.f75613a.m(list.size(), TransferClient.f67800t.k());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit l(ClientViewModel clientViewModel, Function2 function2, boolean z10, String str) {
        Intrinsics.h(str, "error");
        clientViewModel.f67739c.n(Boolean.valueOf(z10));
        t1 unused = k.d(u0.a(clientViewModel), y0.c(), (CoroutineStart) null, new ClientViewModel$connect$2$1(function2, z10, str, (Continuation<? super ClientViewModel$connect$2$1>) null), 2, (Object) null);
        return Unit.f74408a;
    }

    private final File m() {
        return new File(Utils.a().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "transfer");
    }

    /* access modifiers changed from: private */
    public static final Unit t(ClientViewModel clientViewModel, List list, Exception exc) {
        if (exc == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("getTransferList: ");
            sb2.append(list);
            clientViewModel.f67740d.n(list);
        } else {
            exc.printStackTrace();
            String message = exc.getMessage();
            StringBuilder sb3 = new StringBuilder();
            sb3.append("getTransferList error: ");
            sb3.append(message);
            sb3.append(" ");
        }
        return Unit.f74408a;
    }

    public final void B(Function0 function0) {
        Intrinsics.h(function0, "callback");
        TransferClient.a aVar = TransferClient.f67800t;
        if (!aVar.g()) {
            function0.invoke();
            return;
        }
        e i11 = aVar.i();
        i11.k(this.f67746j);
        i11.b(this.f67745i);
        i11.c(function0);
    }

    public final void C(List list) {
        Intrinsics.h(list, "files");
        if (!list.isEmpty()) {
            TransferClient.a aVar = TransferClient.f67800t;
            if (aVar.g()) {
                e i11 = aVar.i();
                i11.k(this.f67746j);
                i11.b(this.f67745i);
                String absolutePath = m().getAbsolutePath();
                Intrinsics.g(absolutePath, "getAbsolutePath(...)");
                i11.i(absolutePath, list, new a());
            }
        }
    }

    public final void k(Function2 function2) {
        TransferClient.a aVar = TransferClient.f67800t;
        if (aVar.g()) {
            e i11 = aVar.i();
            i11.k(this.f67746j);
            i11.b(this.f67745i);
            i11.d(new c(this, function2));
        } else if (function2 != null) {
            function2.invoke(Boolean.FALSE, "no connect info");
        }
    }

    public final LiveData n() {
        return this.f67741e;
    }

    public final LiveData o() {
        return this.f67739c;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        TransferClient.a aVar = TransferClient.f67800t;
        if (aVar.g()) {
            e i11 = aVar.i();
            i11.g(this.f67746j);
            i11.b((Function3) null);
        }
    }

    public final String p() {
        TransferClient.a aVar = TransferClient.f67800t;
        if (!aVar.g()) {
            return "";
        }
        e i11 = aVar.i();
        i11.k(this.f67746j);
        i11.b(this.f67745i);
        String j11 = i11.j();
        if (j11 != null) {
            this.f67744h = j11;
        }
        return j11;
    }

    public final LiveData q() {
        return this.f67743g;
    }

    public final int r() {
        return mv.a.f76015a.e().size();
    }

    public final void s(boolean z10) {
        mv.a aVar = mv.a.f76015a;
        if (aVar.h() || z10) {
            TransferClient.a aVar2 = TransferClient.f67800t;
            if (aVar2.g()) {
                kv.b.f75613a.i(aVar2.k());
                e i11 = aVar2.i();
                i11.k(this.f67746j);
                i11.b(this.f67745i);
                String absolutePath = m().getAbsolutePath();
                Intrinsics.g(absolutePath, "getAbsolutePath(...)");
                i11.e(absolutePath, new b(this));
                return;
            }
            return;
        }
        this.f67740d.n(aVar.d());
    }

    public final LiveData u() {
        return this.f67740d;
    }

    public final LiveData v() {
        return this.f67742f;
    }

    public final int w() {
        mv.a aVar = mv.a.f76015a;
        return aVar.f().size() + aVar.g().size();
    }

    public final boolean x() {
        TransferClient.a aVar = TransferClient.f67800t;
        if (!aVar.g()) {
            return false;
        }
        e i11 = aVar.i();
        i11.k(this.f67746j);
        i11.b(this.f67745i);
        return i11.h();
    }

    public final void y(FileData fileData) {
        Intrinsics.h(fileData, "fileData");
        TransferClient.a aVar = TransferClient.f67800t;
        if (aVar.g()) {
            e i11 = aVar.i();
            i11.k(this.f67746j);
            i11.b(this.f67745i);
            i11.f(fileData);
        }
    }

    public final void z(Function1 function1) {
        Intrinsics.h(function1, "callback");
        TransferClient.a aVar = TransferClient.f67800t;
        if (aVar.g()) {
            e i11 = aVar.i();
            i11.k(this.f67746j);
            i11.b(this.f67745i);
            i11.a(new d(function1));
        }
    }
}
