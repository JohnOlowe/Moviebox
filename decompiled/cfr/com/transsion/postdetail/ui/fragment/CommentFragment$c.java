/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.postdetail.helper.a;
import com.transsion.postdetail.ui.fragment.CommentFragment;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

public final class CommentFragment$c
implements sj.a {
    final /* synthetic */ CommentFragment a;
    final /* synthetic */ String b;

    CommentFragment$c(CommentFragment commentFragment, String string2) {
        this.a = commentFragment;
        this.b = string2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(int n8, long l8, View view) {
        Throwable throwable2;
        Object object;
        block8: {
            block7: {
                Set set;
                String string2;
                int n9;
                int n10;
                Object object2;
                String string3;
                block6: {
                    object = this.a;
                    string3 = this.b;
                    try {
                        object2 = Result.Companion;
                        object2 = CommentFragment.r0((CommentFragment)object);
                        if (object2 != null && n8 >= 0 && n8 < (n10 = ((BaseQuickAdapter)object2).getItemCount())) break block6;
                        break block7;
                    }
                    catch (Throwable throwable2) {
                        break block8;
                    }
                }
                n10 = (object2 = ((BaseQuickAdapter)object2).f0(n8)) instanceof CommentBean;
                if (n10 != 0) {
                    object2 = (CommentBean)object2;
                } else {
                    n9 = 0;
                    object2 = null;
                }
                if (object2 != null && (string2 = ((CommentBean)object2).getCommentId()) != null && (n10 = (int)((set = CommentFragment.p0((CommentFragment)object)).contains(string2) ? 1 : 0)) == 0) {
                    set = CommentFragment.p0((CommentFragment)object);
                    set.add(string2);
                    n9 = ((CommentBean)object2).isSubComment();
                    object2 = n9 != 0 ? "reply" : "main";
                    Object object3 = object2;
                    object2 = com.transsion.postdetail.helper.a.a;
                    String string4 = CommentFragment.v0((CommentFragment)object);
                    String string5 = CommentFragment.s0((CommentFragment)object);
                    String string6 = CommentFragment.w0((CommentFragment)object);
                    String string7 = CommentFragment.u0((CommentFragment)object);
                    String string8 = CommentFragment.t0((CommentFragment)object);
                    String string9 = CommentFragment.x0((CommentFragment)object);
                    String string10 = CommentFragment.o0((CommentFragment)object);
                    object = object2;
                    n9 = n8;
                    ((a)object2).g(string3, n8, l8, string2, string4, (String)object3, string5, string6, string7, string8, string9, string10);
                }
            }
            Unit unit = Unit.a;
            Result.constructor-impl(unit);
            return;
        }
        object = Result.Companion;
        Object object4 = ResultKt.a(throwable2);
        Result.constructor-impl(object4);
    }
}

