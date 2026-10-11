/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.dialog;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.widget.R$string;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.dialog.BaseDialogFragment;
import com.transsion.edcation.bean.EducationInterestResp;
import com.transsion.edcation.dialog.InterestSelectDialog;
import com.transsion.edcation.dialog.InterestSelectDialog$getInterestList$2$onSuccess$1;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import sg.a;

public final class InterestSelectDialog$getInterestList$2
extends a {
    final /* synthetic */ InterestSelectDialog d;

    InterestSelectDialog$getInterestList$2(InterestSelectDialog interestSelectDialog) {
        this.d = interestSelectDialog;
    }

    public void a(String object, String object2) {
        InterestSelectDialog.r0(this.d);
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "error: ";
        stringBuilder.append(string2);
        stringBuilder.append((String)object);
        stringBuilder.append(", msg:");
        stringBuilder.append((String)object2);
        object = this.d;
        boolean bl = ((Fragment)object).isAdded();
        if (bl && !(bl = ((Fragment)(object = this.d)).isDetached()) && !(bl = ((Fragment)(object = this.d)).isRemoving())) {
            object = h.a;
            object2 = Utils.a();
            int n8 = R$string.error_load_failed;
            object2 = ((Context)object2).getString(n8);
            ((h)object).l((CharSequence)object2);
            object = this.d;
            ((BaseDialogFragment)object).a0();
        }
    }

    public void e(EducationInterestResp object) {
        int n8;
        Object object2;
        super.c(object);
        InterestSelectDialog.r0(this.d);
        if (object != null && (object2 = ((EducationInterestResp)object).getOptions()) != null) {
            n8 = object2.size();
            object2 = n8;
        } else {
            n8 = 0;
            object2 = null;
        }
        Object object3 = new StringBuilder();
        Object object4 = "list is empty: ";
        ((StringBuilder)object3).append((String)object4);
        ((StringBuilder)object3).append(object2);
        object2 = this.d.getContext();
        if (object2 == null) {
            return;
        }
        if (object != null && (object = ((EducationInterestResp)object).getOptions()) != null && (n8 = (int)(object.isEmpty() ? '\u0001' : '\u0000')) == 0) {
            object3 = v.a(this.d);
            object4 = y0.c();
            object2 = this.d;
            InterestSelectDialog$getInterestList$2$onSuccess$1 interestSelectDialog$getInterestList$2$onSuccess$1 = new InterestSelectDialog$getInterestList$2$onSuccess$1((InterestSelectDialog)object2, (List)object, null);
            int n9 = 2;
            i.d((n0)object3, (CoroutineContext)object4, null, interestSelectDialog$getInterestList$2$onSuccess$1, n9, null);
        }
    }
}

