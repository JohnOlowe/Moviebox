/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import android.app.Application;
import android.content.Context;
import android.os.Environment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.transsion.transfer.impl.ClientViewModel$a;
import com.transsion.transfer.impl.ClientViewModel$b;
import com.transsion.transfer.impl.ClientViewModel$connect$2$1;
import com.transsion.transfer.impl.a;
import com.transsion.transfer.impl.b;
import com.transsion.transfer.impl.c;
import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.impl.client.TransferClient$a;
import com.transsion.transfer.impl.d;
import com.transsion.transfer.impl.entity.FileData;
import com.transsion.transfer.impl.f;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

public final class ClientViewModel
extends androidx.lifecycle.b {
    private final Application b;
    private final b0 c;
    private final jv.b d;
    private final jv.b e;
    private final jv.b f;
    private final jv.b g;
    private String h;
    private final ClientViewModel$a i;
    private final ClientViewModel$b j;

    public ClientViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        this.b = object;
        this.c = object = new b0();
        this.d = object = new jv.b();
        this.e = object = new jv.b();
        this.f = object = new jv.b();
        this.g = object = new jv.b();
        this.i = object = new ClientViewModel$a(this);
        this.j = object = new ClientViewModel$b(this);
    }

    private static final Unit A(Function1 function1, Exception serializable) {
        boolean bl;
        String string2 = serializable != null ? serializable.getMessage() : null;
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "sendServerCreateNotify:  ";
        stringBuilder.append(string3);
        stringBuilder.append(string2);
        if (serializable == null) {
            bl = true;
        } else {
            bl = false;
            serializable = null;
        }
        serializable = Boolean.valueOf(bl);
        function1.invoke(serializable);
        return Unit.a;
    }

    private static final Unit D(List list2) {
        Intrinsics.h(list2, "it");
        kv.b b9 = kv.b.a;
        int n8 = list2.size();
        String string2 = TransferClient.t.k();
        b9.m(n8, string2);
        return Unit.a;
    }

    public static /* synthetic */ Unit c(ClientViewModel clientViewModel, List list2, Exception exception) {
        return ClientViewModel.t(clientViewModel, list2, exception);
    }

    public static /* synthetic */ Unit d(ClientViewModel clientViewModel, Function2 function2, boolean bl, String string2) {
        return ClientViewModel.l(clientViewModel, function2, bl, string2);
    }

    public static /* synthetic */ Unit e(List list2) {
        return ClientViewModel.D(list2);
    }

    public static /* synthetic */ Unit f(Function1 function1, Exception exception) {
        return ClientViewModel.A(function1, exception);
    }

    public static final /* synthetic */ jv.b g(ClientViewModel clientViewModel) {
        return clientViewModel.e;
    }

    public static final /* synthetic */ b0 h(ClientViewModel clientViewModel) {
        return clientViewModel.c;
    }

    public static final /* synthetic */ jv.b i(ClientViewModel clientViewModel) {
        return clientViewModel.f;
    }

    public static final /* synthetic */ void j(ClientViewModel clientViewModel, String string2) {
        clientViewModel.h = string2;
    }

    private static final Unit l(ClientViewModel clientViewModel, Function2 function2, boolean bl, String string2) {
        Intrinsics.h(string2, "error");
        b0 b02 = clientViewModel.c;
        Boolean bl2 = bl;
        b02.n(bl2);
        n0 n02 = u0.a(clientViewModel);
        a2 a22 = y0.c();
        ClientViewModel$connect$2$1 clientViewModel$connect$2$1 = new ClientViewModel$connect$2$1(function2, bl, string2, null);
        kotlinx.coroutines.i.d(n02, a22, null, clientViewModel$connect$2$1, 2, null);
        return Unit.a;
    }

    private final File m() {
        Object object = Utils.a();
        String string2 = Environment.DIRECTORY_DOWNLOADS;
        object = ((Context)object).getExternalFilesDir(string2);
        File file = new File((File)object, "transfer");
        return file;
    }

    private static final Unit t(ClientViewModel object, List object2, Exception object3) {
        if (object3 == null) {
            object3 = new StringBuilder();
            String string2 = "getTransferList: ";
            ((StringBuilder)object3).append(string2);
            ((StringBuilder)object3).append(object2);
            object = ((ClientViewModel)object).d;
            ((jv.b)object).n(object2);
        } else {
            ((Throwable)object3).printStackTrace();
            object = ((Throwable)object3).getMessage();
            object2 = new StringBuilder();
            object3 = "getTransferList error: ";
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append((String)object);
            object = " ";
            ((StringBuilder)object2).append((String)object);
        }
        return Unit.a;
    }

    public final void B(Function0 function0) {
        Intrinsics.h(function0, "callback");
        Object object = TransferClient.t;
        boolean bl = ((TransferClient$a)object).g();
        if (!bl) {
            function0.invoke();
            return;
        }
        object = ((TransferClient$a)object).i();
        Object object2 = this.j;
        object.k((f)object2);
        object2 = this.i;
        object.b((Function3)object2);
        object.c(function0);
    }

    public final void C(List list2) {
        Intrinsics.h(list2, "files");
        Object object = list2;
        object = list2;
        boolean bl = object.isEmpty();
        if (!bl) {
            object = TransferClient.t;
            boolean bl2 = ((TransferClient$a)object).g();
            if (!bl2) {
                return;
            }
            object = ((TransferClient$a)object).i();
            Object object2 = this.j;
            object.k((f)object2);
            object2 = this.i;
            object.b((Function3)object2);
            object2 = this.m().getAbsolutePath();
            Intrinsics.g(object2, "getAbsolutePath(...)");
            a a9 = new a();
            object.i((String)object2, list2, a9);
        }
    }

    public final void k(Function2 function2) {
        Object object = TransferClient.t;
        boolean bl = ((TransferClient$a)object).g();
        if (!bl) {
            if (function2 != null) {
                object = Boolean.FALSE;
                String string2 = "no connect info";
                function2.invoke(object, string2);
            }
            return;
        }
        object = ((TransferClient$a)object).i();
        Object object2 = this.j;
        object.k((f)object2);
        object2 = this.i;
        object.b((Function3)object2);
        object2 = new c(this, function2);
        object.d((Function2)object2);
    }

    public final LiveData n() {
        return this.e;
    }

    public final LiveData o() {
        return this.c;
    }

    protected void onCleared() {
        super.onCleared();
        Object object = TransferClient.t;
        boolean bl = ((TransferClient$a)object).g();
        if (bl) {
            object = ((TransferClient$a)object).i();
            ClientViewModel$b clientViewModel$b = this.j;
            object.g(clientViewModel$b);
            bl = false;
            clientViewModel$b = null;
            object.b(null);
        }
    }

    public final String p() {
        Object object = TransferClient.t;
        boolean bl = ((TransferClient$a)object).g();
        if (!bl) {
            return "";
        }
        object = ((TransferClient$a)object).i();
        Object object2 = this.j;
        object.k((f)object2);
        object2 = this.i;
        object.b((Function3)object2);
        object = object.j();
        if (object != null) {
            this.h = object;
        }
        return object;
    }

    public final LiveData q() {
        return this.g;
    }

    public final int r() {
        return mv.a.a.e().size();
    }

    public final void s(boolean bl) {
        Object object = mv.a.a;
        boolean bl2 = ((mv.a)object).h();
        if (!bl2 && !bl) {
            jv.b b9 = this.d;
            object = ((mv.a)object).d();
            b9.n(object);
        } else {
            Object object2 = TransferClient.t;
            boolean bl3 = ((TransferClient$a)object2).g();
            if (!bl3) {
                return;
            }
            object = kv.b.a;
            Object object3 = ((TransferClient$a)object2).k();
            ((kv.b)object).i((String)object3);
            object2 = ((TransferClient$a)object2).i();
            object = this.j;
            object2.k((f)object);
            object = this.i;
            object2.b((Function3)object);
            object = this.m().getAbsolutePath();
            Intrinsics.g(object, "getAbsolutePath(...)");
            object3 = new b(this);
            object2.e((String)object, (Function2)object3);
        }
    }

    public final LiveData u() {
        return this.d;
    }

    public final LiveData v() {
        return this.f;
    }

    public final int w() {
        mv.a a9 = mv.a.a;
        int n8 = a9.f().size();
        int n9 = a9.g().size();
        return n8 + n9;
    }

    public final boolean x() {
        Object object = TransferClient.t;
        boolean bl = ((TransferClient$a)object).g();
        if (!bl) {
            return false;
        }
        object = ((TransferClient$a)object).i();
        Object object2 = this.j;
        object.k((f)object2);
        object2 = this.i;
        object.b((Function3)object2);
        return object.h();
    }

    public final void y(FileData fileData) {
        Intrinsics.h(fileData, "fileData");
        Object object = TransferClient.t;
        boolean bl = ((TransferClient$a)object).g();
        if (!bl) {
            return;
        }
        object = ((TransferClient$a)object).i();
        Object object2 = this.j;
        object.k((f)object2);
        object2 = this.i;
        object.b((Function3)object2);
        object.f(fileData);
    }

    public final void z(Function1 function1) {
        Intrinsics.h(function1, "callback");
        Object object = TransferClient.t;
        boolean bl = ((TransferClient$a)object).g();
        if (!bl) {
            return;
        }
        object = ((TransferClient$a)object).i();
        Object object2 = this.j;
        object.k((f)object2);
        object2 = this.i;
        object.b((Function3)object2);
        object2 = new d(function1);
        object.a((Function1)object2);
    }
}

