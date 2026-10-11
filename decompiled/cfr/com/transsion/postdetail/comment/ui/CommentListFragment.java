/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment.ui;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baseui.R$string;
import com.transsion.baseui.fragment.BaseListFragment;
import com.transsion.postdetail.comment.ui.CommentListFragment$a;
import com.transsion.postdetail.comment.ui.CommentListFragment$b;
import com.transsion.postdetail.comment.ui.CommentListFragment$special$$inlined$viewModels$default$1;
import com.transsion.postdetail.comment.ui.CommentListFragment$special$$inlined$viewModels$default$2;
import com.transsion.postdetail.comment.ui.CommentListFragment$special$$inlined$viewModels$default$3;
import com.transsion.postdetail.comment.ui.CommentListViewModel;
import com.transsion.postdetail.comment.ui.a;
import com.transsion.postdetail.comment.ui.b;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import nh.m;
import r6.f;

public final class CommentListFragment
extends BaseListFragment {
    public static final CommentListFragment$a c;
    private final Lazy b;

    static {
        CommentListFragment$a commentListFragment$a;
        c = commentListFragment$a = new CommentListFragment$a(null);
    }

    public CommentListFragment() {
        Object object = new CommentListFragment$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(CommentListViewModel.class);
        CommentListFragment$special$$inlined$viewModels$default$2 commentListFragment$special$$inlined$viewModels$default$2 = new CommentListFragment$special$$inlined$viewModels$default$2((Function0)object);
        CommentListFragment$special$$inlined$viewModels$default$3 commentListFragment$special$$inlined$viewModels$default$3 = new CommentListFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.b = object = FragmentViewModelLazyKt.a(this, kClass, commentListFragment$special$$inlined$viewModels$default$2, commentListFragment$special$$inlined$viewModels$default$3);
    }

    public static /* synthetic */ Unit O0(CommentListFragment commentListFragment, List list2) {
        return CommentListFragment.S0(commentListFragment, list2);
    }

    private final CommentListViewModel Q0() {
        return (CommentListViewModel)this.b.getValue();
    }

    private final void R0() {
        b0 b02 = this.Q0().m();
        b b9 = new b(this);
        CommentListFragment$b commentListFragment$b = new CommentListFragment$b(b9);
        b02.j(this, commentListFragment$b);
    }

    private static final Unit S0(CommentListFragment commentListFragment, List object) {
        boolean bl;
        boolean bl2;
        commentListFragment.showContentView();
        object = (Collection)object;
        boolean bl3 = true;
        if (object != null && !(bl2 = object.isEmpty())) {
            Object object2 = commentListFragment.getLogViewConfig();
            if (object2 != null) {
                ((hj.b)object2).k(bl3);
            }
            if ((object2 = commentListFragment.p0()) != null) {
                ((BaseQuickAdapter)object2).n1((Collection)object);
            }
        } else {
            object = commentListFragment.p0();
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl = object.isEmpty()) == bl3 && (object = commentListFragment.p0()) != null) {
                View view = commentListFragment.getEmptyView(false);
                ((BaseQuickAdapter)object).Y0(view);
            }
        }
        commentListFragment.I0(false);
        object = commentListFragment.p0();
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null && (bl = ((f)object).r()) == bl3) {
            commentListFragment.B0();
        }
        if (!(bl = ((CommentListViewModel)(object = commentListFragment.Q0())).n())) {
            commentListFragment.C0(false);
        }
        return Unit.a;
    }

    public void G0() {
        this.Q0().k(true);
    }

    public a P0() {
        a a9 = new a();
        return a9;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        String string2;
        boolean bl;
        super.initViewData();
        Bundle bundle = this.getArguments();
        boolean bl2 = true;
        if (bundle != null && (bl = bundle.getBoolean(string2 = "arg_embed_in_parent")) == bl2) {
            this.u0();
        }
        this.I0(bl2);
    }

    public void initViewModel() {
        this.R0();
    }

    public void lazyLoadData() {
        Object object = m.a;
        boolean n8 = ((m)object).e();
        View view = null;
        if (n8) {
            int n9;
            this.I0(false);
            object = this.p0();
            if (object != null && (n9 = ((BaseQuickAdapter)object).getItemCount()) == 0) {
                this.showLoadingView();
            }
            object = this.Q0();
            ((CommentListViewModel)object).k(false);
        } else {
            object = this.p0();
            if (object != null) {
                view = this.getLocalNoNetworkView(false);
                ((BaseQuickAdapter)object).Y0(view);
            }
        }
    }

    public void loadMore() {
        this.Q0().k(false);
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("comments", false, 2, null);
        return b9;
    }

    public void retryLoadData() {
        this.F0();
    }

    public String s0() {
        int n8 = R$string.my_comments;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return string2;
    }
}

