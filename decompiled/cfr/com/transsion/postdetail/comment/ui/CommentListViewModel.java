/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment.ui;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsion.postdetail.comment.ui.CommentListViewModel$getCommentList$1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import xo.a;
import zg.c;

public final class CommentListViewModel
extends b {
    private final Lazy b;
    private final b0 c;
    private final List d;
    private String e;
    private int f;
    private boolean g;

    public CommentListViewModel(Application arrayList) {
        Intrinsics.h(arrayList, "application");
        super((Application)((Object)arrayList));
        arrayList = new ArrayList();
        arrayList = LazyKt.b((Function0)((Object)arrayList));
        this.b = arrayList;
        arrayList = new ArrayList();
        this.c = arrayList;
        this.d = arrayList = new ArrayList();
        this.e = "1";
        this.f = 20;
        this.g = true;
    }

    public static /* synthetic */ a c() {
        return CommentListViewModel.j();
    }

    public static final /* synthetic */ List d(CommentListViewModel commentListViewModel) {
        return commentListViewModel.d;
    }

    public static final /* synthetic */ a e(CommentListViewModel commentListViewModel) {
        return commentListViewModel.l();
    }

    public static final /* synthetic */ int f(CommentListViewModel commentListViewModel) {
        return commentListViewModel.f;
    }

    public static final /* synthetic */ String g(CommentListViewModel commentListViewModel) {
        return commentListViewModel.e;
    }

    public static final /* synthetic */ void h(CommentListViewModel commentListViewModel, boolean bl) {
        commentListViewModel.g = bl;
    }

    public static final /* synthetic */ void i(CommentListViewModel commentListViewModel, String string2) {
        commentListViewModel.e = string2;
    }

    private static final a j() {
        return (a)zg.c.e.a().h(a.class);
    }

    private final a l() {
        return (a)this.b.getValue();
    }

    public final void k(boolean bl) {
        if (bl) {
            this.e = "1";
            List list2 = this.d;
            list2.clear();
            this.g = bl = true;
        }
        n0 n02 = u0.a(this);
        CommentListViewModel$getCommentList$1 commentListViewModel$getCommentList$1 = new CommentListViewModel$getCommentList$1(this, null);
        i.d(n02, null, null, commentListViewModel$getCommentList$1, 3, null);
    }

    public final b0 m() {
        return this.c;
    }

    public final boolean n() {
        return this.g;
    }
}

