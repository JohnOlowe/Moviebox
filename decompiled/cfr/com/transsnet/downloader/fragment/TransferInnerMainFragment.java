/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.b0;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.transfer.impl.TaskState;
import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.impl.client.TransferClient$a;
import com.transsion.transfer.impl.e;
import com.transsion.transfer.impl.f;
import com.transsion.transfer.impl.h;
import com.transsion.transfer.impl.i;
import com.transsnet.downloader.fragment.DownloadTabBaseFragment;
import com.transsnet.downloader.fragment.TransferInnerMainFragment$a;
import com.transsnet.downloader.fragment.TransferInnerMainFragment$b;
import com.transsnet.downloader.fragment.TransferInnerMainFragment$onClientDisconnect$1;
import com.transsnet.downloader.fragment.TransferInnerMainFragment$onStatusChange$1;
import com.transsnet.downloader.fragment.TransferInnerMainFragment$onTaskStateChange$2;
import com.transsnet.downloader.fragment.TransferInnerMainFragment$onTaskStateChange$3;
import com.transsnet.downloader.fragment.TransferInnerMainFragment$serverConnectListener$1;
import com.transsnet.downloader.fragment.TransferMainFragment;
import com.transsnet.downloader.fragment.f7;
import com.transsnet.downloader.fragment.g7;
import com.transsnet.downloader.fragment.h7;
import com.transsnet.downloader.fragment.i7;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel;
import com.transsnet.downloader.widget.TransferBottomToolsView;
import hv.a;
import hv.b;
import iv.h$a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jg.c;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import py.l0;

public final class TransferInnerMainFragment
extends TransferMainFragment
implements i,
f,
a {
    public static final TransferInnerMainFragment$a v;
    private b l;
    private final String m;
    private boolean n;
    private String o;
    private final List p;
    private h q;
    private boolean r;
    private final TransferInnerMainFragment$serverConnectListener$1 s;
    private e t;
    private String u;

    static {
        TransferInnerMainFragment$a transferInnerMainFragment$a;
        v = transferInnerMainFragment$a = new TransferInnerMainFragment$a(null);
    }

    public TransferInnerMainFragment() {
        String string2;
        this.m = "\u5185\u90e8";
        this.o = string2 = "";
        Object object = new ArrayList();
        this.p = object;
        this.s = object = new TransferInnerMainFragment$serverConnectListener$1(this);
        this.u = string2;
    }

    public static /* synthetic */ Unit J0(TransferInnerMainFragment transferInnerMainFragment, Boolean bl) {
        return TransferInnerMainFragment.Z0(transferInnerMainFragment, bl);
    }

    public static /* synthetic */ Unit K0(TransferInnerMainFragment transferInnerMainFragment, String string2) {
        return TransferInnerMainFragment.Y0(transferInnerMainFragment, string2);
    }

    public static /* synthetic */ void L0(TransferInnerMainFragment transferInnerMainFragment, int n8, int n9) {
        TransferInnerMainFragment.h1(transferInnerMainFragment, n8, n9);
    }

    public static /* synthetic */ void M0(TransferInnerMainFragment transferInnerMainFragment) {
        TransferInnerMainFragment.c1(transferInnerMainFragment);
    }

    public static final /* synthetic */ String N0(TransferInnerMainFragment transferInnerMainFragment) {
        return transferInnerMainFragment.u;
    }

    public static final /* synthetic */ String O0(TransferInnerMainFragment transferInnerMainFragment) {
        return transferInnerMainFragment.m;
    }

    public static final /* synthetic */ e P0(TransferInnerMainFragment transferInnerMainFragment) {
        return transferInnerMainFragment.t;
    }

    public static final /* synthetic */ void Q0(TransferInnerMainFragment transferInnerMainFragment) {
        transferInnerMainFragment.b1();
    }

    public static final /* synthetic */ void R0(TransferInnerMainFragment transferInnerMainFragment) {
        transferInnerMainFragment.d1();
    }

    public static final /* synthetic */ void S0(TransferInnerMainFragment transferInnerMainFragment, boolean bl) {
        transferInnerMainFragment.r = bl;
    }

    public static final /* synthetic */ void T0(TransferInnerMainFragment transferInnerMainFragment) {
        transferInnerMainFragment.f1();
    }

    public static final /* synthetic */ void U0(TransferInnerMainFragment transferInnerMainFragment, int n8, int n9) {
        transferInnerMainFragment.g1(n8, n9);
    }

    private final void V0() {
        Object object = (l0)this.getMViewBinding();
        if (object != null && (object = ((l0)object).d) != null) {
            ((TransferBottomToolsView)object).clearSelectStatus();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void W0() {
        Throwable throwable2;
        Object object;
        block4: {
            e e9;
            block3: {
                block2: {
                    a$a a$a = lg.a.a;
                    Object object2 = this.m;
                    object = new StringBuilder();
                    ((StringBuilder)object).append((String)object2);
                    ((StringBuilder)object).append(" TransferMainFragment, \u5df2\u8fde\u63a5\uff0c\u521d\u59cb\u5316\u5ba2\u6237\u7aef");
                    CharSequence charSequence = ((StringBuilder)object).toString();
                    int n8 = 4;
                    object = "Transfer_d";
                    object2 = a$a;
                    a$a.f(a$a, (String)object, (String)charSequence, false, n8, null);
                    try {
                        object2 = Result.Companion;
                        object2 = TransferClient.t;
                        this.t = e9 = ((TransferClient$a)object2).i();
                        boolean bl = e9.h();
                        if (!bl) break block2;
                        object = "Transfer_d";
                        object2 = this.m;
                        charSequence = new StringBuilder();
                        ((StringBuilder)charSequence).append((String)object2);
                        object2 = "  TransferMainFragment, \u521d\u59cb\u5316\u5ba2\u6237\u7aef\uff0chasConnected true";
                        ((StringBuilder)charSequence).append((String)object2);
                        charSequence = ((StringBuilder)charSequence).toString();
                        n8 = 4;
                        object2 = a$a;
                        a$a.f(a$a, (String)object, (String)charSequence, false, n8, null);
                        e9.k(this);
                        this.e1();
                        this.f1();
                        break block3;
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                this.a1();
            }
            Result.constructor-impl(e9);
            return;
        }
        object = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
    }

    private final void X0() {
        Object object = this.getContext();
        if (object == null) {
            return;
        }
        object = lg.a.a;
        Object object2 = this.m;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(" initTransferServer");
        String string2 = ((StringBuilder)object3).toString();
        object2 = object;
        a$a.v((a$a)object, "Transfer_d", string2, false, 4, null);
        object2 = iv.h.s;
        object3 = this.getContext();
        Intrinsics.e(object3);
        this.q = object2 = ((h$a)object2).b((Context)object3);
        object2.a(this);
        object3 = this.s;
        object2.b((Function4)object3);
        boolean bl = ((Collection)object2.c()).isEmpty();
        boolean bl2 = bl ^ true;
        object2 = this.m;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(" --initTransferServer\uff0c isConnect\uff1a");
        ((StringBuilder)object3).append(bl2);
        string2 = ((StringBuilder)object3).toString();
        int n8 = 4;
        object3 = "Transfer_d";
        object2 = object;
        a$a.f((a$a)object, (String)object3, string2, false, n8, null);
        this.r = bl2;
        if (!bl) {
            this.b1();
        } else {
            this.d1();
        }
    }

    private static final Unit Y0(TransferInnerMainFragment object, String object2) {
        boolean bl;
        Object object3 = (l0)((BaseFragment)object).getMViewBinding();
        if (object3 != null && (object3 = ((l0)object3).d) != null) {
            Intrinsics.e(object2);
            ((TransferBottomToolsView)object3).changeStatus((String)object2);
        }
        if (bl = Intrinsics.c(object2, object3 = "status_default")) {
            object = ((DownloadTabBaseFragment)object).j0().h0();
            bl = false;
            object2 = 0;
            ((b0)object).q(object2);
        }
        return Unit.a;
    }

    private static final Unit Z0(TransferInnerMainFragment object, Boolean bl) {
        if ((object = (l0)((BaseFragment)object).getMViewBinding()) != null && (object = ((l0)object).e) != null) {
            Intrinsics.e(bl);
            int n8 = bl.booleanValue();
            if (n8 != 0) {
                n8 = 0;
                bl = null;
            } else {
                n8 = 8;
            }
            ((View)object).setVisibility(n8);
        }
        return Unit.a;
    }

    private final void a1() {
        n0 n02 = o0.a(y0.c());
        TransferInnerMainFragment$onClientDisconnect$1 transferInnerMainFragment$onClientDisconnect$1 = new TransferInnerMainFragment$onClientDisconnect$1(this, null);
        kotlinx.coroutines.i.d(n02, null, null, transferInnerMainFragment$onClientDisconnect$1, 3, null);
    }

    private final void b1() {
        Object object;
        this.p.clear();
        Object object2 = (l0)this.getMViewBinding();
        if (object2 != null && (object2 = ((l0)object2).d) != null) {
            boolean bl = true;
            ((TransferBottomToolsView)object2).showConnectUI(bl);
        }
        if ((object2 = (l0)this.getMViewBinding()) != null && (object2 = ((l0)object2).d) != null) {
            object = "icon_status_send";
            ((TransferBottomToolsView)object2).setLeftIconStatus((String)object);
        }
        if ((object2 = (l0)this.getMViewBinding()) != null && (object2 = ((l0)object2).d) != null) {
            object = new h7(this);
            long l8 = 1000L;
            ((View)object2).postDelayed((Runnable)object, l8);
        }
        a$a a$a = lg.a.a;
        object2 = this.m;
        object = new StringBuilder();
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(" TransferConnect ,\u8fde\u63a5\u6210\u529f");
        String string2 = ((StringBuilder)object).toString();
        a$a.v(a$a, "Transfer_d", string2, false, 4, null);
        this.V0();
    }

    private static final void c1(TransferInnerMainFragment transferInnerMainFragment) {
        transferInnerMainFragment.i1();
    }

    private final void d1() {
        String string2;
        boolean bl;
        Object object = (l0)this.getMViewBinding();
        if (object != null && (object = ((l0)object).d) != null) {
            bl = true;
            ((TransferBottomToolsView)object).showConnectUI(bl);
        }
        if ((object = (l0)this.getMViewBinding()) != null && (object = ((l0)object).d) != null) {
            string2 = "icon_status_close";
            ((TransferBottomToolsView)object).setLeftIconStatus(string2);
        }
        object = (l0)this.getMViewBinding();
        bl = false;
        string2 = null;
        if (object != null && (object = ((l0)object).d) != null) {
            String string3 = (String)CollectionsKt.k0(this.p);
            if (string3 == null) {
                string3 = "";
            }
            ((TransferBottomToolsView)object).showConnectContent(false, string3);
        }
        if ((object = (l0)this.getMViewBinding()) != null && (object = ((l0)object).d) != null) {
            int n8 = 2;
            String string4 = "SEND_STATUS_NONE";
            TransferBottomToolsView.setSendIconStatus$default((TransferBottomToolsView)object, string4, 0, n8, null);
        }
    }

    private final void e1() {
        Object object = this.t;
        if (object == null || (object = object.j()) == null) {
            object = "";
        }
        Object object2 = lg.a.a;
        String string2 = this.m;
        CharSequence charSequence = new StringBuilder();
        charSequence.append(string2);
        charSequence.append("  TransferMainFragment, \u5ba2\u6237\u7aef\uff0cupdateTransferConnectStatus\uff0cserverInfo:");
        charSequence.append((String)object);
        charSequence = charSequence.toString();
        int n8 = 4;
        string2 = "Transfer_d";
        a$a.f((a$a)object2, string2, (String)charSequence, false, n8, null);
        int n9 = object.length();
        if (n9 > 0) {
            this.u = object;
            object2 = (l0)this.getMViewBinding();
            if (object2 != null && (object2 = ((l0)object2).d) != null) {
                string2 = "status_send";
                ((TransferBottomToolsView)object2).changeStatus(string2);
            }
            if ((object2 = (l0)this.getMViewBinding()) != null && (object2 = ((l0)object2).d) != null) {
                string2 = "icon_status_send";
                ((TransferBottomToolsView)object2).setLeftIconStatus(string2);
            }
            object2 = (l0)this.getMViewBinding();
            boolean bl = true;
            if (object2 != null && (object2 = ((l0)object2).d) != null) {
                ((TransferBottomToolsView)object2).showConnectUI(bl);
            }
            if ((object2 = (l0)this.getMViewBinding()) != null && (object2 = ((l0)object2).d) != null) {
                ((TransferBottomToolsView)object2).showConnectContent(bl, (String)object);
            }
        }
    }

    private final void f1() {
        mv.a a9 = mv.a.a;
        int n8 = a9.g().size();
        int n9 = a9.f().size();
        int n10 = a9.e().size();
        int n11 = n8 + n9;
        a$a a$a = lg.a.a;
        String string2 = this.m;
        CharSequence charSequence = new StringBuilder();
        charSequence.append(string2);
        charSequence.append("  onTaskStateChange \u5ba2\u6237\u7aef waitingCount:");
        charSequence.append(n8);
        charSequence.append(",transferCount:");
        charSequence.append(n9);
        charSequence = charSequence.toString();
        a$a.v(a$a, "Transfer_d", (String)charSequence, false, 4, null);
        this.g1(n11, n10);
    }

    private final void g1(int n8, int n9) {
        Object object = (l0)this.getMViewBinding();
        if (object != null && (object = ((l0)object).d) != null) {
            i7 i72 = new i7(this, n8, n9);
            ((View)object).post(i72);
        }
    }

    private static final void h1(TransferInnerMainFragment object, int n8, int n9) {
        a$a a$a = lg.a.a;
        String string2 = ((TransferInnerMainFragment)object).m;
        CharSequence charSequence = new StringBuilder();
        charSequence.append(string2);
        charSequence.append(" onTaskStateChange, transmittingCount\uff1a");
        charSequence.append(n8);
        charSequence.append(",failCount:");
        charSequence.append(n9);
        charSequence.append(" ");
        charSequence = charSequence.toString();
        int n10 = 4;
        string2 = "Transfer_d";
        a$a.v(a$a, string2, (String)charSequence, false, n10, null);
        if (n8 > 0) {
            if (n9 == 0) {
                if ((object = (l0)((BaseFragment)object).getMViewBinding()) != null && (object = ((l0)object).d) != null) {
                    String string3 = "SEND_STATUS_SENDING";
                    ((TransferBottomToolsView)object).setSendIconStatus(string3, n8);
                }
            } else if ((object = (l0)((BaseFragment)object).getMViewBinding()) != null && (object = ((l0)object).d) != null) {
                String string4 = "SEND_STATUS_SENDING_FAIL";
                ((TransferBottomToolsView)object).setSendIconStatus(string4, n8);
            }
        } else {
            n8 = 0;
            int n11 = 2;
            string2 = null;
            if (n9 > 0) {
                if ((object = (l0)((BaseFragment)object).getMViewBinding()) != null && (object = ((l0)object).d) != null) {
                    String string5 = "SEND_STATUS_NONE_FAIL";
                    TransferBottomToolsView.setSendIconStatus$default((TransferBottomToolsView)object, string5, 0, n11, null);
                }
            } else if ((object = (l0)((BaseFragment)object).getMViewBinding()) != null && (object = ((l0)object).d) != null) {
                String string6 = "SEND_STATUS_NONE";
                TransferBottomToolsView.setSendIconStatus$default((TransferBottomToolsView)object, string6, 0, n11, null);
            }
        }
    }

    private final void i1() {
        List list2;
        Object object = this.p;
        boolean bl = object.isEmpty();
        if (!bl) {
            return;
        }
        bl = this.r;
        if (!bl) {
            return;
        }
        object = this.q;
        if (object != null) {
            list2 = this.p;
            object = object.i();
            list2.addAll(object);
        }
        Object object2 = lg.a.a;
        object = this.m;
        list2 = this.p;
        CharSequence charSequence = new StringBuilder();
        charSequence.append((String)object);
        charSequence.append(" updateTransferServerNameInfo ,");
        charSequence.append(list2);
        String string2 = charSequence.toString();
        int n8 = 4;
        charSequence = "Transfer_d";
        a$a.f((a$a)object2, (String)charSequence, string2, false, n8, null);
        object = (l0)this.getMViewBinding();
        boolean bl2 = true;
        if (object != null && (object = ((l0)object).d) != null) {
            ((TransferBottomToolsView)object).showConnectUI(bl2);
        }
        if ((object = (l0)this.getMViewBinding()) != null && (object = ((l0)object).d) != null) {
            object2 = (String)CollectionsKt.k0(this.p);
            if (object2 == null) {
                object2 = "";
            }
            ((TransferBottomToolsView)object).showConnectContent(bl2, (String)object2);
        }
    }

    private final void initViewModel() {
        b0 b02 = this.j0().a0();
        Function1 function1 = new f7(this);
        TransferInnerMainFragment$b transferInnerMainFragment$b = new TransferInnerMainFragment$b(function1);
        b02.j(this, transferInnerMainFragment$b);
        this.k0().N();
        b02 = this.j0().c0();
        function1 = new g7(this);
        transferInnerMainFragment$b = new TransferInnerMainFragment$b(function1);
        b02.j(this, transferInnerMainFragment$b);
    }

    public void B(String string2, long l8, long l9) {
        Intrinsics.h(string2, "remoteFilePath");
    }

    public void C(String string2) {
        Intrinsics.h(string2, "name");
        a$a a$a = lg.a.a;
        Object object = this.m;
        CharSequence charSequence = new StringBuilder();
        charSequence.append((String)object);
        charSequence.append(" ====== setDeviceInfo ,\u8fde\u63a5\u6210\u529fsetDeviceInfo ,\u8fde\u63a5\u6210\u529f:");
        charSequence.append(string2);
        String string3 = charSequence.toString();
        int n8 = 4;
        charSequence = "Transfer_d";
        a$a.v(a$a, (String)charSequence, string3, false, n8, null);
        this.o = string2;
        object = (l0)this.getMViewBinding();
        if (object != null && (object = ((l0)object).d) != null) {
            boolean bl = this.n;
            ((TransferBottomToolsView)object).showConnectContent(bl, string2);
        }
    }

    public l0 E0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = l0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void I(String object, TaskState object2, long l8, long l9, long l10, String string2) {
        Intrinsics.h(object, "remoteFilePath");
        Intrinsics.h(object2, "state");
        object = o0.a(y0.c());
        TransferInnerMainFragment$onTaskStateChange$3 transferInnerMainFragment$onTaskStateChange$3 = new TransferInnerMainFragment$onTaskStateChange$3((TaskState)((Object)object2), this, null);
        object2 = object;
        kotlinx.coroutines.i.d((n0)object, null, null, transferInnerMainFragment$onTaskStateChange$3, 3, null);
    }

    public void K(String object, String object2, TaskState taskState, long l8, long l9) {
        String string2 = "clientIp";
        Intrinsics.h(object, string2);
        Intrinsics.h(object2, "remoteFilePath");
        Intrinsics.h((Object)taskState, "state");
        object = this.p;
        boolean bl = object.isEmpty();
        if (bl && (object = this.q) != null) {
            object2 = this.p;
            object = object.i();
            object2.addAll(object);
        }
        object2 = o0.a(y0.c());
        TransferInnerMainFragment$onTaskStateChange$2 transferInnerMainFragment$onTaskStateChange$2 = new TransferInnerMainFragment$onTaskStateChange$2(this, taskState, null);
        kotlinx.coroutines.i.d((n0)object2, null, null, transferInnerMainFragment$onTaskStateChange$2, 3, null);
    }

    public void L() {
        int n8;
        String[] stringArray;
        String string2;
        a$a a$a;
        CharSequence charSequence;
        boolean bl;
        this.n = bl = true;
        Object object = (l0)this.getMViewBinding();
        if (object != null && (object = ((l0)object).d) != null) {
            charSequence = "icon_status_send";
            ((TransferBottomToolsView)object).setLeftIconStatus((String)charSequence);
        }
        if ((object = (l0)this.getMViewBinding()) != null && (object = ((l0)object).d) != null) {
            int n9 = 2;
            a$a = null;
            string2 = "SEND_STATUS_NONE";
            stringArray = null;
            TransferBottomToolsView.setSendIconStatus$default((TransferBottomToolsView)object, string2, 0, n9, null);
        }
        if ((object = (l0)this.getMViewBinding()) != null && (object = ((l0)object).d) != null) {
            ((TransferBottomToolsView)object).showConnectUI(bl);
        }
        if ((n8 = (object = this.o).length()) > 0 && (object = (l0)this.getMViewBinding()) != null && (object = ((l0)object).d) != null) {
            charSequence = this.o;
            ((TransferBottomToolsView)object).showConnectContent(bl, (String)charSequence);
        }
        a$a = lg.a.a;
        String string3 = this.m;
        object = this.o;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append(" ====== onConnect ,\u8fde\u63a5\u6210\u529f");
        ((StringBuilder)charSequence).append((String)object);
        string3 = ((StringBuilder)charSequence).toString();
        stringArray = new String[]{string3};
        int n10 = 4;
        string2 = "Transfer_d";
        a$a.r(a$a, string2, stringArray, false, n10, null);
        bl = this.isAdded();
        if (bl && !(bl = this.isDetached()) && !(bl = this.isRemoving())) {
            this.V0();
        }
    }

    public void M() {
        this.a1();
    }

    public void N(int n8, int n9) {
        n0 n02 = o0.a(y0.c());
        TransferInnerMainFragment$onStatusChange$1 transferInnerMainFragment$onStatusChange$1 = new TransferInnerMainFragment$onStatusChange$1(this, n8, n9, null);
        int n10 = 3;
        kotlinx.coroutines.i.d(n02, null, null, transferInnerMainFragment$onStatusChange$1, n10, null);
        n8 = this.isAdded() ? 1 : 0;
        if (n8 != 0 && (n8 = (int)(this.isDetached() ? 1 : 0)) == 0 && (n8 = (int)(this.isRemoving() ? 1 : 0)) == 0) {
            HistoricalPlayRecordViewModel historicalPlayRecordViewModel = this.k0();
            historicalPlayRecordViewModel.S();
        }
    }

    public void c() {
        int n8;
        int n9;
        this.n = false;
        Object object = lg.a.a;
        String string2 = this.m;
        String[] stringArray = this.o;
        CharSequence charSequence = new StringBuilder();
        charSequence.append(string2);
        charSequence.append(" ====== onDisconnect onDisconnect: ");
        charSequence.append((String)stringArray);
        string2 = charSequence.toString();
        stringArray = new String[]{string2};
        int n10 = 4;
        string2 = "Transfer_d";
        charSequence = null;
        a$a.r((a$a)object, string2, stringArray, false, n10, null);
        object = (l0)this.getMViewBinding();
        if (object != null && (object = ((l0)object).d) != null) {
            string2 = "icon_status_close";
            ((TransferBottomToolsView)object).setLeftIconStatus(string2);
        }
        if ((object = (l0)this.getMViewBinding()) != null && (object = ((l0)object).d) != null) {
            n9 = 1;
            ((TransferBottomToolsView)object).showConnectUI(n9 != 0);
        }
        if ((n8 = (object = this.o).length()) > 0 && (object = (l0)this.getMViewBinding()) != null && (object = ((l0)object).d) != null) {
            string2 = this.o;
            ((TransferBottomToolsView)object).showConnectContent(false, string2);
        }
        if ((object = (l0)this.getMViewBinding()) != null && (object = ((l0)object).d) != null) {
            n9 = 2;
            stringArray = null;
            charSequence = "SEND_STATUS_NONE";
            TransferBottomToolsView.setSendIconStatus$default((TransferBottomToolsView)object, (String)charSequence, 0, n9, null);
        }
    }

    public void d(String string2) {
        Intrinsics.h(string2, "clientIp");
    }

    public void h(String string2, String string3, long l8, long l9) {
        Intrinsics.h(string2, "clientIp");
        Intrinsics.h(string3, "remoteFilePath");
    }

    public void initData(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        super.initData((View)object, (Bundle)object2);
        this.initViewModel();
        a$a a$a = lg.a.a;
        object = this.m;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append(" TransferMainFragment, initData\uff0c\u5185\u90e8 \u76d1\u542c");
        object = ((StringBuilder)object2).toString();
        String[] stringArray = new String[]{object};
        a$a.r(a$a, "Transfer_d", stringArray, false, 4, null);
        this.X0();
        this.W0();
    }

    public void initView(View object, Bundle object2) {
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.initView((View)object, (Bundle)object2);
        object = (l0)this.getMViewBinding();
        if (object != null && (object = ((l0)object).f) != null) {
            c.e((View)object);
        }
        if ((object = (l0)this.getMViewBinding()) != null && (object = ((l0)object).d) != null) {
            object2 = null;
            ((TransferBottomToolsView)object).setPageStatus(false);
        }
        if ((object = (l0)this.getMViewBinding()) != null && (object = ((l0)object).d) != null) {
            ((TransferBottomToolsView)object).setParentFragment(this);
        }
        if ((object = (l0)this.getMViewBinding()) != null && (object = ((l0)object).d) != null) {
            object2 = this.l;
            ((TransferBottomToolsView)object).setBehaviorListener((b)object2);
        }
    }

    public void j(int n8) {
    }

    public void lazyLoadData() {
    }

    public void m(String string2) {
        Intrinsics.h(string2, "clientIp");
    }

    public void n(String string2, List list2) {
        Intrinsics.h(string2, "clientIp");
        Intrinsics.h(list2, "files");
    }

    public void o(String string2) {
        Intrinsics.h(string2, "remoteFilePath");
    }

    public void onDestroy() {
        super.onDestroy();
        Object object = this.q;
        if (object != null) {
            object.g(this);
        }
        if ((object = this.q) != null) {
            TransferInnerMainFragment$serverConnectListener$1 transferInnerMainFragment$serverConnectListener$1 = this.s;
            object.h(transferInnerMainFragment$serverConnectListener$1);
        }
        if ((object = this.t) != null) {
            object.g(this);
        }
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        Object object = (l0)this.getMViewBinding();
        if (object != null && (object = ((l0)object).d) != null) {
            ((TransferBottomToolsView)object).onPageNotVisible();
        }
    }

    public void onResume() {
        super.onResume();
        this.i1();
    }

    public void onStop() {
        super.onStop();
        Object object = (l0)this.getMViewBinding();
        if (object != null && (object = ((l0)object).d) != null) {
            ((TransferBottomToolsView)object).onPageNotVisible();
        }
    }

    public void p(String string2) {
        Intrinsics.h(string2, "clientIp");
    }

    public void v(b b9) {
        Intrinsics.h(b9, "listener");
        this.l = b9;
    }
}

