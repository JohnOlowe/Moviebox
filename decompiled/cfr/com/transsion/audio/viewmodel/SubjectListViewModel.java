/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.audio.viewmodel.SubjectListViewModel$a;
import com.transsion.audio.viewmodel.SubjectListViewModel$getDownloadList$1;
import com.transsion.audio.viewmodel.f;
import com.transsion.audio.viewmodel.g;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import qy.a;
import zg.c;

public final class SubjectListViewModel
extends t0 {
    public static final SubjectListViewModel$a c;
    private final Lazy a;
    private final Lazy b;

    static {
        SubjectListViewModel$a subjectListViewModel$a;
        c = subjectListViewModel$a = new SubjectListViewModel$a(null);
    }

    public SubjectListViewModel() {
        Object object = new f();
        this.a = object = LazyKt.b((Function0)object);
        object = new g();
        this.b = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ a b() {
        return SubjectListViewModel.j();
    }

    public static /* synthetic */ b0 c() {
        return SubjectListViewModel.e();
    }

    public static final /* synthetic */ a d(SubjectListViewModel subjectListViewModel) {
        return subjectListViewModel.i();
    }

    private static final b0 e() {
        b0 b02 = new b0();
        return b02;
    }

    public static /* synthetic */ void h(SubjectListViewModel subjectListViewModel, boolean bl, String string2, String string3, int n8, int n9, int n10, int n11, int n12, Object object) {
        int n13;
        String string4;
        int n14 = n12 & 4;
        String string5 = n14 != 0 ? (string4 = "1") : string3;
        n14 = n12 & 8;
        int n15 = 8;
        int n16 = n14 != 0 ? n15 : n8;
        n14 = n12 & 0x10;
        int n17 = n14 != 0 ? (n14 = 1) : n9;
        n14 = n12 & 0x20;
        int n18 = n14 != 0 ? n15 : n10;
        n14 = n12 & 0x40;
        if (n14 != 0) {
            n14 = 0;
            string4 = null;
            n13 = 0;
        } else {
            n13 = n11;
        }
        subjectListViewModel.g(bl, string2, string5, n16, n17, n18, n13);
    }

    private final a i() {
        return (a)this.a.getValue();
    }

    private static final a j() {
        return (a)zg.c.e.a().h(a.class);
    }

    public final b0 f() {
        return (b0)this.b.getValue();
    }

    public final void g(boolean bl, String string2, String string3, int n8, int n9, int n10, int n11) {
        Intrinsics.h(string3, "nextPage");
        n0 n02 = u0.a(this);
        SubjectListViewModel$getDownloadList$1 subjectListViewModel$getDownloadList$1 = new SubjectListViewModel$getDownloadList$1(this, string2, string3, n8, n9, n10, n11, bl, null);
        n9 = 3;
        i.d(n02, null, null, subjectListViewModel$getDownloadList$1, n9, null);
    }
}

