/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.R$style;
import com.transsion.usercenter.profile.dialog.BlockDialog$a;
import com.transsion.usercenter.profile.dialog.BlockDialog$b;
import com.transsion.usercenter.profile.dialog.BlockDialog$special$$inlined$viewModels$default$2;
import com.transsion.usercenter.profile.dialog.BlockDialog$special$$inlined$viewModels$default$3;
import com.transsion.usercenter.profile.dialog.a;
import com.transsion.usercenter.profile.dialog.b;
import com.transsion.usercenter.profile.dialog.c;
import com.transsion.usercenter.profile.dialog.d;
import com.transsion.usercenter.profile.report.ReportViewModel;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import uh.b$a;

public final class BlockDialog
extends BaseDialog {
    public static final BlockDialog$a h;
    private Function0 c;
    private final Lazy d;
    private String e;
    private UserInfo f;
    private boolean g;

    static {
        BlockDialog$a blockDialog$a;
        h = blockDialog$a = new BlockDialog$a(null);
    }

    public BlockDialog() {
        int n8 = R$layout.layout_block;
        super(n8);
        Object object = new d();
        this.c = object;
        super(this);
        KClass kClass = Reflection.b(ReportViewModel.class);
        BlockDialog$special$$inlined$viewModels$default$2 blockDialog$special$$inlined$viewModels$default$2 = new BlockDialog$special$$inlined$viewModels$default$2((Function0)object);
        BlockDialog$special$$inlined$viewModels$default$3 blockDialog$special$$inlined$viewModels$default$3 = new BlockDialog$special$$inlined$viewModels$default$3((Function0)object, this);
        this.d = object = FragmentViewModelLazyKt.a(this, kClass, blockDialog$special$$inlined$viewModels$default$2, blockDialog$special$$inlined$viewModels$default$3);
        this.g = true;
    }

    public static /* synthetic */ void n0(BlockDialog blockDialog, View view) {
        BlockDialog.z0(blockDialog, view);
    }

    public static /* synthetic */ Unit o0() {
        return BlockDialog.t0();
    }

    public static /* synthetic */ void p0(BlockDialog blockDialog, View view) {
        BlockDialog.y0(blockDialog, view);
    }

    public static /* synthetic */ Unit q0(BlockDialog blockDialog, BaseDto baseDto) {
        return BlockDialog.s0(blockDialog, baseDto);
    }

    private final void r0() {
        b0 b02 = this.w0().i();
        c c9 = new c(this);
        BlockDialog$b blockDialog$b = new BlockDialog$b(c9);
        b02.j(this, blockDialog$b);
    }

    private static final Unit s0(BlockDialog blockDialog, BaseDto object) {
        if (object != null) {
            String string2;
            Object object2 = ((BaseDto)object).getCode();
            boolean bl = Intrinsics.c(object2, string2 = "200");
            if (bl) {
                object = blockDialog.c;
                object.invoke();
            } else {
                object2 = uh.b.a;
                object = ((BaseDto)object).getMsg();
                ((b$a)object2).e((CharSequence)object);
            }
        }
        blockDialog.dismiss();
        return Unit.a;
    }

    private static final Unit t0() {
        return Unit.a;
    }

    private final void u0() {
        Object object = this.f;
        if (object != null && (object = ((UserInfo)object).getUserId()) != null) {
            ReportViewModel reportViewModel = this.w0();
            reportViewModel.g((String)object);
        }
    }

    private final void v0() {
        Object object = this.f;
        if (object != null && (object = ((UserInfo)object).getUserId()) != null) {
            ReportViewModel reportViewModel = this.w0();
            reportViewModel.o((String)object);
        }
    }

    private final ReportViewModel w0() {
        return (ReportViewModel)this.d.getValue();
    }

    private final void x0(View object) {
        int n8 = R$id.tvTitle;
        Object object2 = (TextView)((View)object).findViewById(n8);
        int n9 = R$id.tvDesc;
        TextView textView = (TextView)((View)object).findViewById(n9);
        int n10 = R$id.tvBlock;
        TextView textView2 = (TextView)((View)object).findViewById(n10);
        Object object3 = this.f;
        if (object3 != null) {
            CharSequence charSequence;
            int n11 = this.g;
            String string2 = "?";
            String string3 = " ";
            if (n11 != 0) {
                n11 = R$string.str_unblock;
                charSequence = this.getString(n11);
                String string4 = ((UserInfo)object3).getNickname();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)charSequence);
                stringBuilder.append(string3);
                stringBuilder.append(string4);
                stringBuilder.append(string2);
                charSequence = stringBuilder.toString();
            } else {
                n11 = R$string.str_block;
                charSequence = this.getString(n11);
                String string5 = ((UserInfo)object3).getNickname();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)charSequence);
                stringBuilder.append(string3);
                stringBuilder.append(string5);
                stringBuilder.append(string2);
                charSequence = stringBuilder.toString();
            }
            ((TextView)object2).setText(charSequence);
            n8 = this.g ? 1 : 0;
            if (n8 != 0) {
                object2 = ((UserInfo)object3).getNickname();
                int n12 = R$string.unblock_desc;
                object3 = this.getString(n12);
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append((String)object2);
                ((StringBuilder)charSequence).append(string3);
                ((StringBuilder)charSequence).append((String)object3);
                object2 = ((StringBuilder)charSequence).toString();
            } else {
                object2 = ((UserInfo)object3).getNickname();
                int n13 = R$string.block_desc;
                object3 = this.getString(n13);
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append((String)object2);
                ((StringBuilder)charSequence).append(string3);
                ((StringBuilder)charSequence).append((String)object3);
                object2 = ((StringBuilder)charSequence).toString();
            }
            textView.setText((CharSequence)object2);
        }
        n8 = R$id.tvCancel;
        object = (TextView)((View)object).findViewById(n8);
        object2 = new a(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = new b(this);
        textView2.setOnClickListener((View.OnClickListener)object);
        int n14 = this.g;
        if (n14 != 0) {
            n14 = R$string.str_unblock;
            object = this.getString(n14);
        } else {
            n14 = R$string.str_block;
            object = this.getString(n14);
        }
        textView2.setText((CharSequence)object);
    }

    private static final void y0(BlockDialog blockDialog, View view) {
        blockDialog.dismiss();
    }

    private static final void z0(BlockDialog blockDialog, View view) {
        boolean bl = blockDialog.g;
        if (bl) {
            blockDialog.v0();
        } else {
            blockDialog.u0();
        }
    }

    public final void A0(Context context, String string2, Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.k0(context, string2);
        this.c = function0;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.report_style;
        this.setStyle(0, n8);
    }

    public void onResume() {
        int n8;
        Object object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            n8 = -1;
            int n9 = -2;
            ((Window)object).setLayout(n8, n9);
        }
        if ((object = this.getDialog()) != null && (object = ((Dialog)object).getWindow()) != null) {
            n8 = 17;
            ((Window)object).setGravity(n8);
        }
        super.onResume();
    }

    public void onViewCreated(View view, Bundle object) {
        boolean bl;
        Intrinsics.h(view, "view");
        super.onViewCreated(view, (Bundle)object);
        object = this.getArguments();
        Object object2 = null;
        if (object != null) {
            String string2 = "report_type";
            object = ((BaseBundle)object).getString(string2);
        } else {
            bl = false;
            object = null;
        }
        this.e = object;
        object = this.getArguments();
        if (object != null) {
            object2 = ((Bundle)object).getSerializable("userInfo");
        }
        object2 = (UserInfo)object2;
        this.f = object2;
        object = this.getArguments();
        if (object != null) {
            object2 = "isBlock";
            bl = ((BaseBundle)object).getBoolean((String)object2);
        } else {
            bl = true;
        }
        this.g = bl;
        this.x0(view);
        this.r0();
    }
}

