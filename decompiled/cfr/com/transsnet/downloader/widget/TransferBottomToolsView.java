/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import ak.x;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.transfer.itransfer.ITransferApi;
import com.transsnet.downloader.R$drawable;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$mipmap;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.fragment.TransferMainFragment;
import com.transsnet.downloader.util.DownloadTransferUtils;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.downloader.widget.TransferBottomToolsView$a;
import com.transsnet.downloader.widget.TransferBottomToolsView$b;
import com.transsnet.downloader.widget.d0;
import com.transsnet.downloader.widget.e0;
import com.transsnet.downloader.widget.f0;
import com.transsnet.downloader.widget.g0;
import com.transsnet.downloader.widget.h0;
import com.transsnet.downloader.widget.i0;
import com.transsnet.downloader.widget.j0;
import com.transsnet.downloader.widget.k0;
import com.transsnet.downloader.widget.l0;
import com.transsnet.downloader.widget.m0;
import com.transsnet.downloader.widget.n0;
import com.transsnet.downloader.widget.o0;
import com.transsnet.downloader.widget.p0;
import hv.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;
import py.k1;
import uh.b$a;

public final class TransferBottomToolsView
extends ConstraintLayout {
    public static final TransferBottomToolsView$a Companion;
    public static final String LEFT_STATUS_CLOSE = "icon_status_close";
    public static final String LEFT_STATUS_SEND = "icon_status_send";
    public static final String SEND_STATUS_NONE = "SEND_STATUS_NONE";
    public static final String SEND_STATUS_NONE_FAIL = "SEND_STATUS_NONE_FAIL";
    public static final String SEND_STATUS_SENDING = "SEND_STATUS_SENDING";
    public static final String SEND_STATUS_SENDING_FAIL = "SEND_STATUS_SENDING_FAIL";
    public static final String STATUS_DEFAULT = "status_default";
    public static final String STATUS_SEND = "status_send";
    public static final String TAG = "Transfer_d";
    private final k1 a;
    private final DownloadViewModel b;
    private int c;
    private String d;
    private boolean e;
    private b f;
    private TransferMainFragment g;
    private boolean h;

    static {
        TransferBottomToolsView$a transferBottomToolsView$a;
        Companion = transferBottomToolsView$a = new TransferBottomToolsView$a(null);
    }

    public TransferBottomToolsView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public TransferBottomToolsView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public TransferBottomToolsView(Context context, AttributeSet object, int n8) {
        boolean bl;
        Intrinsics.h(context, "context");
        super(context, (AttributeSet)object, n8);
        this.d = LEFT_STATUS_CLOSE;
        this.e = bl = true;
        object = this.getContext();
        n8 = R$layout.view_transfer_bottom_tools;
        View.inflate((Context)object, n8, this);
        object = k1.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
        Context context2 = this.getContext();
        Intrinsics.f(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        context2 = (FragmentActivity)context2;
        object = new v0((y0)((Object)context2));
        this.b = object = (DownloadViewModel)((v0)object).a(DownloadViewModel.class);
        this.F();
        this.u();
        this.h = bl;
    }

    private static final void A(TransferBottomToolsView transferBottomToolsView, View view) {
        transferBottomToolsView.N();
    }

    private static final void B(TransferBottomToolsView transferBottomToolsView, View view) {
        transferBottomToolsView.N();
    }

    private static final void C(TransferBottomToolsView transferBottomToolsView, View object) {
        long l8;
        object = com.transsion.baseui.util.c.a;
        View view = transferBottomToolsView.a.x;
        int n8 = view.hashCode();
        boolean bl = ((com.transsion.baseui.util.c)object).a(n8, l8 = 2000L);
        if (bl) {
            return;
        }
        transferBottomToolsView.O();
    }

    private static final void D(TransferBottomToolsView transferBottomToolsView, View object) {
        long l8;
        object = com.transsion.baseui.util.c.a;
        View view = transferBottomToolsView.a.y;
        int n8 = view.hashCode();
        boolean bl = ((com.transsion.baseui.util.c)object).a(n8, l8 = 2000L);
        if (bl) {
            return;
        }
        transferBottomToolsView.O();
    }

    private static final void E(TransferBottomToolsView transferBottomToolsView, View object) {
        long l8;
        object = com.transsion.baseui.util.c.a;
        View view = transferBottomToolsView.a.w;
        int n8 = view.hashCode();
        boolean bl = ((com.transsion.baseui.util.c)object).a(n8, l8 = 2000L);
        if (bl) {
            return;
        }
        transferBottomToolsView.M();
    }

    private final void F() {
        b0 b02 = this.b.h0();
        Context context = this.getContext();
        Object object = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
        Intrinsics.f(context, (String)object);
        context = (FragmentActivity)context;
        Object object2 = new e0(this);
        TransferBottomToolsView$b transferBottomToolsView$b = new TransferBottomToolsView$b((Function1)object2);
        b02.j((u)((Object)context), transferBottomToolsView$b);
        b02 = this.b.k0();
        context = this.getContext();
        Intrinsics.f(context, (String)object);
        context = (FragmentActivity)context;
        object = new f0(this);
        object2 = new TransferBottomToolsView$b((Function1)object);
        b02.j((u)((Object)context), (c0)object2);
    }

    private static final Unit G(TransferBottomToolsView transferBottomToolsView, Integer n8) {
        Intrinsics.e(n8);
        int n9 = n8;
        transferBottomToolsView.setSendSize(n9);
        return Unit.a;
    }

    private static final Unit H(TransferBottomToolsView transferBottomToolsView, Integer n8) {
        int n9;
        Intrinsics.e(n8);
        transferBottomToolsView.c = n9 = n8.intValue();
        return Unit.a;
    }

    /*
     * WARNING - void declaration
     */
    private final boolean I() {
        void var3_6;
        ProgressBar progressBar = this.a.l;
        String string2 = "pbLoading";
        Intrinsics.g(progressBar, string2);
        int bl = progressBar.getVisibility();
        if (bl == 0) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
            progressBar = null;
        }
        return (boolean)var3_6;
    }

    private final void J() {
        this.N();
        this.changeStatus(STATUS_DEFAULT);
    }

    private final void K() {
        b b9 = this.f;
        if (b9 != null) {
            b9.c();
        }
    }

    private final void L() {
        boolean bl = this.e;
        if (bl) {
            return;
        }
        b b9 = this.f;
        if (b9 != null) {
            b9.a();
        }
    }

    private final void M() {
        Object object = new Object[]{};
        Class<ITransferApi> clazz = ITransferApi.class;
        if ((object = (ITransferApi)TheRouter.d(clazz, (Object[])object)) != null) {
            clazz = this.getContext();
            String string2 = "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner";
            Intrinsics.f(clazz, string2);
            clazz = (u)((Object)clazz);
            object.b((u)((Object)clazz));
        }
    }

    private final void N() {
        this.clearSelectStatus();
    }

    private final void O() {
        boolean bl;
        boolean bl2 = this.I();
        Object object = TAG;
        boolean bl3 = true;
        if (bl2) {
            lg.a.a.x((String)object, "onSendClick, isSendLoading-------", bl3);
            b$a b$a = uh.b.a;
            int n8 = R$string.download_transfer_sending;
            b$a.d(n8);
            return;
        }
        Object object2 = this.b;
        int n9 = this.c;
        object2 = ((DownloadViewModel)object2).f0(n9);
        n9 = 0;
        Object object3 = null;
        if (object2 != null) {
            object2 = (List)((LiveData)object2).f();
        } else {
            bl2 = false;
            object2 = null;
        }
        Object object4 = lg.a.a;
        if (object2 != null) {
            n9 = object2.size();
            object3 = n9;
        }
        Object object5 = new StringBuilder();
        String string2 = "onSendClick, size:";
        ((StringBuilder)object5).append(string2);
        ((StringBuilder)object5).append(object3);
        object3 = ((StringBuilder)object5).toString();
        ((a$a)object4).c((String)object, (String)object3, bl3);
        object = object2;
        object = (Collection)object2;
        if (object != null && !(bl = object.isEmpty())) {
            this.setSendLoadingVisibility(bl3);
        }
        long l8 = System.currentTimeMillis();
        object3 = DownloadTransferUtils.a;
        object4 = this.getContext();
        Intrinsics.g(object4, "getContext(...)");
        object5 = new g0(this, l8);
        ((DownloadTransferUtils)object3).e((Context)object4, (List)object2, (Function1)object5);
    }

    private static final Unit P(TransferBottomToolsView transferBottomToolsView, long l8, List object) {
        Intrinsics.h(object, "fileDataList");
        transferBottomToolsView.setSendLoadingVisibility(false);
        a$a a$a = lg.a.a;
        long l9 = System.currentTimeMillis() - l8;
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("transform data duration:");
        ((StringBuilder)object2).append(l9);
        object2 = ((StringBuilder)object2).toString();
        Object object3 = "Transfer_d";
        boolean bl = true;
        a$a.u((String)object3, (String)object2, bl);
        boolean bl2 = transferBottomToolsView.e;
        int n8 = object.size();
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "onSendClick--2, isDownloadTab:";
        stringBuilder.append(string2);
        stringBuilder.append(bl2);
        stringBuilder.append(", size:");
        stringBuilder.append(n8);
        stringBuilder.append(",data:");
        stringBuilder.append(object);
        object2 = stringBuilder.toString();
        a$a.c((String)object3, (String)object2, bl);
        bl2 = transferBottomToolsView.e;
        if (bl2) {
            mv.b.a.j((List)object);
            object3 = new Object[]{};
            object2 = (ITransferApi)TheRouter.d(ITransferApi.class, object3);
            if (object2 != null) {
                object3 = transferBottomToolsView.getContext();
                object = "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner";
                Intrinsics.f(object3, (String)object);
                object3 = (u)object3;
                object2.a((u)object3);
            }
        } else {
            mv.b.a.a((List)object);
            object2 = transferBottomToolsView.f;
            if (object2 != null) {
                object2.b();
            }
        }
        transferBottomToolsView.clearSelectStatus();
        return Unit.a;
    }

    private final void Q(String object) {
        boolean bl = Intrinsics.c(object, LEFT_STATUS_CLOSE);
        String string2 = "groupList";
        String string3 = "ivClose";
        String string4 = "tvClose";
        if (bl) {
            object = this.a.n;
            Intrinsics.g(object, string4);
            jg.c.k((View)object);
            object = this.a.h;
            Intrinsics.g(object, string3);
            jg.c.k((View)object);
            object = this.a.e;
            Intrinsics.g(object, string2);
            jg.c.g((View)object);
        } else {
            object = this.a.n;
            Intrinsics.g(object, string4);
            jg.c.h((View)object);
            object = this.a.h;
            Intrinsics.g(object, string3);
            jg.c.h((View)object);
            object = this.a.e;
            Intrinsics.g(object, string2);
            jg.c.k((View)object);
        }
    }

    public static /* synthetic */ void h(TransferBottomToolsView transferBottomToolsView, View view) {
        TransferBottomToolsView.z(transferBottomToolsView, view);
    }

    public static /* synthetic */ void i(TransferBottomToolsView transferBottomToolsView, View view) {
        TransferBottomToolsView.E(transferBottomToolsView, view);
    }

    public static /* synthetic */ Unit j(TransferBottomToolsView transferBottomToolsView, Integer n8) {
        return TransferBottomToolsView.G(transferBottomToolsView, n8);
    }

    public static /* synthetic */ void k(TransferBottomToolsView transferBottomToolsView, View view) {
        TransferBottomToolsView.C(transferBottomToolsView, view);
    }

    public static /* synthetic */ void l(TransferBottomToolsView transferBottomToolsView, View view) {
        TransferBottomToolsView.x(transferBottomToolsView, view);
    }

    public static /* synthetic */ void m(TransferBottomToolsView transferBottomToolsView, View view) {
        TransferBottomToolsView.B(transferBottomToolsView, view);
    }

    public static /* synthetic */ void n(TransferBottomToolsView transferBottomToolsView, View view) {
        TransferBottomToolsView.D(transferBottomToolsView, view);
    }

    public static /* synthetic */ void o(TransferBottomToolsView transferBottomToolsView, View view) {
        TransferBottomToolsView.w(transferBottomToolsView, view);
    }

    public static /* synthetic */ void p(TransferBottomToolsView transferBottomToolsView, View view) {
        TransferBottomToolsView.v(transferBottomToolsView, view);
    }

    public static /* synthetic */ Unit q(TransferBottomToolsView transferBottomToolsView, long l8, List list2) {
        return TransferBottomToolsView.P(transferBottomToolsView, l8, list2);
    }

    public static /* synthetic */ Unit r(TransferBottomToolsView transferBottomToolsView, Integer n8) {
        return TransferBottomToolsView.H(transferBottomToolsView, n8);
    }

    public static /* synthetic */ void s(TransferBottomToolsView transferBottomToolsView, View view) {
        TransferBottomToolsView.y(transferBottomToolsView, view);
    }

    private final void setLeftUIVisibility(boolean bl) {
        if (!bl) {
            View view = this.a.n;
            Intrinsics.g(view, "tvClose");
            jg.c.g(view);
            view = this.a.h;
            Intrinsics.g(view, "ivClose");
            jg.c.g(view);
            view = this.a.e;
            Intrinsics.g(view, "groupList");
            jg.c.g(view);
            return;
        }
        String string2 = this.d;
        this.Q(string2);
    }

    public static /* synthetic */ void setSendIconStatus$default(TransferBottomToolsView transferBottomToolsView, String string2, int n8, int n9, Object object) {
        if ((n9 &= 2) != 0) {
            n8 = 0;
        }
        transferBottomToolsView.setSendIconStatus(string2, n8);
    }

    private final void setSendLoadingVisibility(boolean bl) {
        String string2;
        int n8;
        View view = this.a.l;
        String string3 = "pbLoading";
        Intrinsics.g(view, string3);
        int n9 = 8;
        if (bl) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = n9;
        }
        view.setVisibility(n8);
        view = this.a.q;
        string2 = "tvSend";
        Intrinsics.g(view, string2);
        if (!bl) {
            n9 = 0;
            string3 = null;
        }
        view.setVisibility(n9);
    }

    private final void setSendSize(int n8) {
        Object object = Utils.a();
        int n9 = R$string.download_transfer_btn_send;
        object = ((Context)object).getString(n9);
        Intrinsics.g(object, "getString(...)");
        AppCompatTextView appCompatTextView = this.a.q;
        if (n8 > 0) {
            int n10 = 99;
            Object object2 = n8 > n10 ? "99+" : Integer.valueOf(n8);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(" (");
            stringBuilder.append(object2);
            object2 = ")";
            stringBuilder.append((String)object2);
            object = stringBuilder.toString();
        }
        appCompatTextView.setText((CharSequence)object);
    }

    public static /* synthetic */ void t(TransferBottomToolsView transferBottomToolsView, View view) {
        TransferBottomToolsView.A(transferBottomToolsView, view);
    }

    private final void u() {
        View view = this.a.u;
        View.OnClickListener onClickListener = new d0(this);
        view.setOnClickListener(onClickListener);
        view = this.a.n;
        onClickListener = new h0(this);
        view.setOnClickListener(onClickListener);
        view = this.a.h;
        onClickListener = new i0(this);
        view.setOnClickListener(onClickListener);
        view = this.a.p;
        onClickListener = new j0(this);
        view.setOnClickListener(onClickListener);
        view = this.a.i;
        onClickListener = new k0(this);
        view.setOnClickListener(onClickListener);
        view = this.a.x;
        onClickListener = new l0(this);
        view.setOnClickListener(onClickListener);
        view = this.a.y;
        onClickListener = new m0(this);
        view.setOnClickListener(onClickListener);
        view = this.a.w;
        onClickListener = new n0(this);
        view.setOnClickListener(onClickListener);
        view = this.a.j;
        onClickListener = new o0(this);
        view.setOnClickListener(onClickListener);
        view = this.a.t;
        onClickListener = new p0(this);
        view.setOnClickListener(onClickListener);
    }

    private static final void v(TransferBottomToolsView transferBottomToolsView, View view) {
        transferBottomToolsView.L();
    }

    private static final void w(TransferBottomToolsView transferBottomToolsView, View view) {
        transferBottomToolsView.L();
    }

    private static final void x(TransferBottomToolsView transferBottomToolsView, View view) {
        transferBottomToolsView.K();
    }

    private static final void y(TransferBottomToolsView transferBottomToolsView, View view) {
        transferBottomToolsView.J();
    }

    private static final void z(TransferBottomToolsView transferBottomToolsView, View view) {
        transferBottomToolsView.J();
    }

    public final void changeStatus(String object) {
        Intrinsics.h(object, "status");
        boolean bl = Intrinsics.c(object, STATUS_SEND);
        String string2 = "groupDef";
        String string3 = "groupSend";
        if (bl) {
            object = this.a.f;
            Intrinsics.g(object, string3);
            jg.c.k((View)object);
            bl = true;
            this.setLeftUIVisibility(bl);
            object = this.a.d;
            Intrinsics.g(object, string2);
            jg.c.g((View)object);
        } else {
            object = this.a.d;
            Intrinsics.g(object, string2);
            jg.c.k((View)object);
            object = this.a.f;
            Intrinsics.g(object, string3);
            jg.c.g((View)object);
            bl = false;
            object = null;
            this.setLeftUIVisibility(false);
        }
    }

    public final void clearSelectStatus() {
        Object object;
        boolean bl;
        Object object2 = this.b.g0().entrySet().iterator();
        while (bl = object2.hasNext()) {
            object = (b0)object2.next().getValue();
            ArrayList arrayList = new ArrayList();
            ((b0)object).q(arrayList);
        }
        object2 = this.b.e0();
        object = Boolean.TRUE;
        ((b0)object2).q(object);
        object2 = this.b.c0();
        object = Boolean.FALSE;
        ((b0)object2).q(object);
        object2 = this.b.h0();
        object = 0;
        ((b0)object2).q(object);
    }

    public final void onPageNotVisible() {
    }

    public final void setBehaviorListener(b b9) {
        this.f = b9;
    }

    public final void setLeftIconStatus(String string2) {
        Intrinsics.h(string2, "status");
        Object object = this.d;
        int n8 = Intrinsics.c(object, string2);
        if (n8 != 0) {
            return;
        }
        this.d = string2;
        object = this.a.f;
        String string3 = "groupSend";
        Intrinsics.g(object, string3);
        n8 = ((View)object).getVisibility();
        if (n8 == 0) {
            this.Q(string2);
        }
    }

    public final void setPageStatus(boolean bl) {
        this.e = bl;
    }

    public final void setParentFragment(TransferMainFragment transferMainFragment) {
        Intrinsics.h(transferMainFragment, "fragment");
        this.g = transferMainFragment;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void setSendIconStatus(String object, int n8) {
        String string2 = "status";
        Intrinsics.h(object, string2);
        int n9 = ((String)object).hashCode();
        int n10 = -562350193;
        String string3 = "";
        if (n9 != n10) {
            n10 = -344681223;
            String string4 = "99+";
            int n11 = 99;
            if (n9 != n10) {
                boolean bl;
                n10 = 695846276;
                if (n9 == n10 && (bl = ((String)object).equals(string2 = SEND_STATUS_SENDING))) {
                    object = this.a.s;
                    if (n8 <= n11) {
                        string4 = String.valueOf(n8);
                    }
                    ((TextView)object).setText(string4);
                    Object object2 = ((View)object).getContext();
                    n9 = R$color.text_01;
                    n8 = androidx.core.content.b.getColor((Context)object2, n9);
                    ((TextView)object).setTextColor(n8);
                    object = Glide.with(this.getContext());
                    object2 = x.a;
                    n8 = ((x)object2).a() ? 1 : 0;
                    n8 = n8 != 0 ? R$mipmap.ic_transfer_send_ing_dark : R$mipmap.ic_transfer_send_ing;
                    object2 = n8;
                    object = ((RequestManager)object).load((Integer)object2);
                    object2 = this.a.j;
                    object = ((RequestBuilder)object).into((ImageView)object2);
                    Intrinsics.e(object);
                    return;
                }
            } else {
                string2 = SEND_STATUS_SENDING_FAIL;
                boolean bl = ((String)object).equals(string2);
                if (bl) {
                    object = this.a.s;
                    if (n8 <= n11) {
                        string4 = String.valueOf(n8);
                    }
                    ((TextView)object).setText(string4);
                    Object object3 = ((View)object).getContext();
                    n9 = R$color.error_red;
                    n8 = androidx.core.content.b.getColor((Context)object3, n9);
                    ((TextView)object).setTextColor(n8);
                    object = Glide.with(this.getContext());
                    n8 = R$mipmap.ic_transfer_send_ing_error;
                    object3 = n8;
                    object = ((RequestManager)object).load((Integer)object3);
                    object3 = this.a.j;
                    object = ((RequestBuilder)object).into((ImageView)object3);
                    Intrinsics.e(object);
                    return;
                }
            }
        } else {
            String string5 = SEND_STATUS_NONE_FAIL;
            boolean bl = ((String)object).equals(string5);
            if (bl) {
                this.a.s.setText(string3);
                object = this.a.j;
                n8 = R$drawable.ic_transfer_send_none_error;
                ((AppCompatImageView)object).setImageResource(n8);
                return;
            }
        }
        this.a.s.setText(string3);
        object = this.a.j;
        n8 = R$drawable.ic_transfer_send_none;
        ((AppCompatImageView)object).setImageResource(n8);
    }

    /*
     * WARNING - void declaration
     */
    public final void showConnectContent(boolean bl, String string2) {
        void var1_4;
        String string3;
        CharSequence charSequence = "clientPhoneName";
        Intrinsics.h(string3, (String)charSequence);
        int n8 = string3.length();
        if (n8 == 0) {
            string3 = "Phone";
        }
        this.h = bl;
        n8 = bl ? R$string.download_transfer_connect_to : R$string.download_transfer_disconnect_to;
        Object object = this.a;
        object = ((k1)object).v;
        Object object2 = this.getContext();
        int n9 = 1;
        Object[] objectArray = new Object[n9];
        int n10 = 0;
        objectArray[0] = string3;
        object2 = ((Context)object2).getString(n8, objectArray);
        try {
            ((TextView)object).setText((CharSequence)object2);
        }
        catch (Throwable throwable) {
            AppCompatTextView appCompatTextView = this.a.v;
            charSequence = this.getContext().getString(n8);
            Intrinsics.g(charSequence, "getString(...)");
            n10 = 4;
            n9 = 0;
            objectArray = null;
            object2 = string3;
            charSequence = StringsKt.Q((String)charSequence, "s%", string3, false, n10, null);
            object = "%1$s";
            charSequence = StringsKt.Q((String)charSequence, (String)object, string3, false, n10, null);
            appCompatTextView.setText(charSequence);
        }
        a$a a$a = lg.a.a;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("showConnectContent, connect:");
        ((StringBuilder)charSequence).append(bl);
        object = " \u8fde\u63a5\u7684\u624b\u673a\u540d:";
        ((StringBuilder)charSequence).append((String)object);
        ((StringBuilder)charSequence).append(string3);
        String string4 = ((StringBuilder)charSequence).toString();
        int n11 = 4;
        String string5 = TAG;
        a$a.f(a$a, string5, string4, false, n11, null);
        if (bl) {
            int n12 = com.transsion.transfer.R$mipmap.transfer_ic_link;
        } else {
            int n13 = com.transsion.transfer.R$mipmap.transfer_ic_unlink;
        }
        this.a.k.setImageResource((int)var1_4);
    }

    public final void showConnectUI(boolean bl) {
        String string2;
        int n8;
        View view = this.a.g;
        String string3 = "groupTopConnect";
        Intrinsics.g(view, string3);
        int n9 = 8;
        if (bl) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = n9;
        }
        view.setVisibility(n8);
        view = this.a.u;
        string2 = "tvTopDisconnect";
        Intrinsics.g(view, string2);
        if (bl) {
            n9 = 0;
            string3 = null;
        }
        view.setVisibility(n9);
    }
}

