package com.transsion.home.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.home.bean.RankAllData;
import com.transsion.moviedetailapi.bean.Subject;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import ol.d;
import zg.c;

/* compiled from: source */
public final class RankAllViewModel extends t0 {

    /* renamed from: a  reason: collision with root package name */
    private final b0 f54896a = new b0();

    /* renamed from: b  reason: collision with root package name */
    private final b0 f54897b = new b0();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f54898c = 1;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final d f54899d = ((d) c.f2522e.a().h(d.class));
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String f54900e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f54901f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public String f54902g;

    /* access modifiers changed from: private */
    public final void m(RankAllData rankAllData) {
        String str;
        List<Subject> subjects;
        if (rankAllData != null) {
            str = rankAllData.getOps();
        } else {
            str = null;
        }
        if (str != null && str.length() != 0 && rankAllData != null && (subjects = rankAllData.getSubjects()) != null) {
            for (Subject subject : subjects) {
                String ops = subject.getOps();
                if (ops == null || ops.length() == 0) {
                    subject.setOps(str);
                }
            }
        }
    }

    private final void n(boolean z10) {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new RankAllViewModel$startRequest$1(z10, this, (Continuation<? super RankAllViewModel$startRequest$1>) null), 2, (Object) null);
    }

    public final b0 i() {
        return this.f54897b;
    }

    public final b0 j() {
        return this.f54896a;
    }

    public final void k(String str, int i11, String str2) {
        this.f54900e = str;
        this.f54901f = i11;
        this.f54902g = str2;
        this.f54898c = 1;
        n(false);
    }

    public final void l() {
        n(true);
    }
}
