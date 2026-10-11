package com.transsion.edcation.dialog;

import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.widget.R$string;
import com.tn.lib.widget.toast.core.h;
import com.transsion.edcation.bean.EducationInterestResp;
import com.transsion.edcation.bean.InterestBean;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import sg.a;

/* compiled from: source */
public final class InterestSelectDialog$getInterestList$2 extends a {

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ InterestSelectDialog f53266d;

    InterestSelectDialog$getInterestList$2(InterestSelectDialog interestSelectDialog) {
        this.f53266d = interestSelectDialog;
    }

    public void a(String str, String str2) {
        String unused = this.f53266d.f53264g;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("error: ");
        sb2.append(str);
        sb2.append(", msg:");
        sb2.append(str2);
        if (this.f53266d.isAdded() && !this.f53266d.isDetached() && !this.f53266d.isRemoving()) {
            h.f33286a.l(Utils.a().getString(R$string.error_load_failed));
            this.f53266d.a0();
        }
    }

    /* renamed from: e */
    public void c(EducationInterestResp educationInterestResp) {
        Integer num;
        List<InterestBean> options;
        List<InterestBean> options2;
        super.c(educationInterestResp);
        String unused = this.f53266d.f53264g;
        if (educationInterestResp == null || (options2 = educationInterestResp.getOptions()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(options2.size());
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("list is empty: ");
        sb2.append(num);
        if (this.f53266d.getContext() != null && educationInterestResp != null && (options = educationInterestResp.getOptions()) != null && !options.isEmpty()) {
            t1 unused2 = k.d(v.a(this.f53266d), y0.c(), (CoroutineStart) null, new InterestSelectDialog$getInterestList$2$onSuccess$1(this.f53266d, options, (Continuation<? super InterestSelectDialog$getInterestList$2$onSuccess$1>) null), 2, (Object) null);
        }
    }
}
