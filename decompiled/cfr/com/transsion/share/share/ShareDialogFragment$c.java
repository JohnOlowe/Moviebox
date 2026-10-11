/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.share.share;

import android.content.Context;
import android.os.Build;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.transsion.share.R$string;
import com.transsion.share.bean.PostType;
import com.transsion.share.bean.ShareType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.a;
import kotlin.jvm.internal.Intrinsics;
import kr.o;
import nh.m;

public final class ShareDialogFragment$c
implements kr.a {
    final /* synthetic */ ShareDialogFragment a;

    ShareDialogFragment$c(ShareDialogFragment shareDialogFragment) {
        this.a = shareDialogFragment;
    }

    public void a(jr.a object) {
        Intrinsics.h(object, "shareData");
        ShareDialogFragment.m0(this.a, (jr.a)object);
        Object object2 = ((jr.a)object).c();
        Object object3 = ShareType.DELETE;
        int n8 = 2;
        a a9 = null;
        if (object2 == object3) {
            object = m.a;
            boolean bl = ((m)object).e();
            if (!bl) {
                object = hr.a.a;
                object2 = this.a;
                int n9 = R$string.player_no_network_tip2;
                object2 = object2.getString(n9);
                Intrinsics.g(object2, "getString(...)");
                ((hr.a)object).f((String)object2);
                return;
            }
            object = ShareDialogFragment.k0(this.a);
            if (object != null) {
                object2 = ShareDialogFragment.h0(this.a);
                object3 = ShareDialogFragment.i0(this.a);
                object.a((String)object2, (PostType)((Object)object3));
            }
            object = this.a;
            object2 = "delete";
            ShareDialogFragment.t0((ShareDialogFragment)object, (String)object2, null, n8, null);
            object = this.a;
            ((DialogFragment)object).dismiss();
        } else {
            object2 = ((jr.a)object).c();
            if (object2 == (object3 = ShareType.DOWNLOAD)) {
                int n10 = Build.VERSION.SDK_INT;
                int n11 = 29;
                if (n10 >= n11) {
                    object2 = this.a;
                    ShareDialogFragment.l0((ShareDialogFragment)object2, (jr.a)object);
                } else {
                    object2 = this.a;
                    object3 = o.a;
                    String[] stringArray = ((o)object3).c();
                    n10 = ShareDialogFragment.g0((ShareDialogFragment)object2, stringArray) ? 1 : 0;
                    if (n10 != 0) {
                        object2 = this.a;
                        ShareDialogFragment.l0((ShareDialogFragment)object2, (jr.a)object);
                    } else {
                        object = this.a;
                        object2 = ((o)object3).c();
                        n11 = 11;
                        ((Fragment)object).requestPermissions((String[])object2, n11);
                    }
                }
            } else {
                object2 = ((jr.a)object).c();
                if (object2 == (object3 = ShareType.CHECKOUT)) {
                    object = ShareDialogFragment.k0(this.a);
                    if (object != null) {
                        object2 = ShareDialogFragment.h0(this.a);
                        object.d((String)object2);
                    }
                    object = this.a;
                    object2 = "checkout";
                    ShareDialogFragment.t0((ShareDialogFragment)object, (String)object2, null, n8, null);
                    object = this.a;
                    ((DialogFragment)object).dismiss();
                } else {
                    object2 = ((jr.a)object).c();
                    if (object2 == (object3 = ShareType.REPORT)) {
                        ShareDialogFragment.t0(this.a, "report", null, n8, null);
                        object = hr.a.a;
                        object2 = this.a.requireContext();
                        Intrinsics.g(object2, "requireContext(...)");
                        object3 = ShareDialogFragment.j0(this.a);
                        String string2 = ShareDialogFragment.h0(this.a);
                        a9 = ShareDialogFragment.k0(this.a);
                        ((hr.a)object).e((Context)object2, (String)object3, string2, a9);
                        object = this.a;
                        ((DialogFragment)object).dismiss();
                    } else {
                        object2 = this.a;
                        ShareDialogFragment.l0((ShareDialogFragment)object2, (jr.a)object);
                    }
                }
            }
        }
    }
}

