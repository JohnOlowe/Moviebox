/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.view.View;
import com.transsion.baseui.fragment.BaseListFragment;
import com.transsion.postdetail.ui.adapter.f;
import com.transsion.postdetail.ui.fragment.PostRecommendFragment;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import sj.b;
import sj.b$a;
import to.a;

public final class PostRecommendFragment$b
implements sj.a {
    final /* synthetic */ PostRecommendFragment a;

    PostRecommendFragment$b(PostRecommendFragment postRecommendFragment) {
        this.a = postRecommendFragment;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(int n8, long l8, View object) {
        Throwable throwable2;
        block5: {
            Object object2;
            object = this.a;
            try {
                object2 = Result.Companion;
                object2 = ((BaseListFragment)object).p0();
            }
            catch (Throwable throwable2) {
                break block5;
            }
            boolean bl = object2 instanceof f;
            if (bl) {
                Object object3 = lg.a.a;
                object2 = b.j;
                String string2 = ((b$a)object2).a();
                object2 = new StringBuilder();
                String string3 = "exposure position  ";
                ((StringBuilder)object2).append(string3);
                ((StringBuilder)object2).append(n8);
                string3 = ((StringBuilder)object2).toString();
                int n9 = 4;
                a$a.f((a$a)object3, string2, string3, false, n9, null);
                object2 = PostRecommendFragment.V0((PostRecommendFragment)object);
                if (object2 != null) {
                    object = ((BaseListFragment)object).p0();
                    object3 = "null cannot be cast to non-null type com.transsion.postdetail.ui.adapter.PostRecommendAdapter";
                    Intrinsics.f(object, (String)object3);
                    object = (f)object;
                    ((a)object2).a((f)object, n8, l8);
                }
            }
            Unit unit = Unit.a;
            Result.constructor-impl(unit);
            return;
        }
        Object object4 = ResultKt.a(throwable2);
        Result.constructor-impl(object4);
    }
}

