/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.animation.Animator;
import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.transsion.member.view.InviteUserView;
import com.transsion.member.view.InviteUserView$d$a;
import com.transsion.member.view.InviteUserView$e;
import com.transsion.member.view.d;
import com.transsion.member.view.e;
import com.transsion.member.view.f;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

final class InviteUserView$d
extends RecyclerView$Adapter {
    private final int a;
    final /* synthetic */ InviteUserView b;

    public InviteUserView$d(InviteUserView inviteUserView, int n8) {
        this.b = inviteUserView;
        this.a = n8;
    }

    public static /* synthetic */ void g(InviteUserView inviteUserView, int n8, InviteUserView$e inviteUserView$e, View view) {
        InviteUserView$d.j(inviteUserView, n8, inviteUserView$e, view);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final View h(int n8, ViewGroup object) {
        View view;
        int n9;
        Object object2;
        block6: {
            block7: {
                object2 = this.b;
                int n10 = InviteUserView.access$getLoadMoreEnable$p((InviteUserView)object2);
                n9 = 1;
                if (n10 != 0) {
                    n10 = 4;
                    float f9 = 5.6E-45f;
                    if (n8 == n10 && (n10 = InviteUserView.access$getLoadMoreItemLayoutId$p((InviteUserView)(object2 = this.b))) == 0) {
                        object = this.b.getContext();
                        f9 = 0.0f;
                        object2 = null;
                        int n11 = 0x1010077;
                        view = new ProgressBar((Context)object, null, n11);
                        object = this.b;
                        ((ProgressBar)view).setIndeterminate(n9 != 0);
                        n10 = Build.VERSION.SDK_INT;
                        n9 = 29;
                        if (n10 < n9) return view;
                        n10 = 1112014848;
                        f9 = 50.0f;
                        n9 = InviteUserView.access$dpToPx((InviteUserView)object, f9);
                        d.a((ProgressBar)view, n9);
                        int n12 = InviteUserView.access$dpToPx((InviteUserView)object, f9);
                        e.a((ProgressBar)view, n12);
                        return view;
                    }
                }
                object2 = LayoutInflater.from(this.b.getContext());
                if (n8 == n9) break block7;
                n9 = 2;
                if (n8 != n9) {
                    n9 = 3;
                    if (n8 != n9) {
                        view = this.b;
                        n8 = InviteUserView.access$getLoadMoreItemLayoutId$p((InviteUserView)view);
                        break block6;
                    } else {
                        view = this.b;
                        n8 = InviteUserView.access$getUnActiveItemLayoutId$p((InviteUserView)view);
                    }
                    break block6;
                } else {
                    view = this.b;
                    n8 = InviteUserView.access$getActiveItemLayoutId$p((InviteUserView)view);
                }
                break block6;
            }
            view = this.b;
            n8 = InviteUserView.access$getDoneItemLayoutId$p((InviteUserView)view);
        }
        n9 = 0;
        view = ((LayoutInflater)object2).inflate(n8, (ViewGroup)object, false);
        Intrinsics.e(view);
        return view;
    }

    private static final void j(InviteUserView object, int n8, InviteUserView$e object2, View view) {
        if ((object = InviteUserView.access$getClickListener$p((InviteUserView)object)) != null) {
            Integer n9 = n8;
            int n10 = ((InviteUserView$e)object2).f();
            object2 = n10;
            object.invoke(n9, object2);
        }
    }

    public int getItemCount() {
        int n8 = InviteUserView.access$getList$p(this.b).size();
        int n9 = InviteUserView.access$getLoadMoreEnable$p(this.b);
        return n8 + n9;
    }

    public int getItemViewType(int n8) {
        Object object = InviteUserView.access$getList$p(this.b);
        int n9 = object.size();
        if (n8 >= n9) {
            n8 = 4;
        } else {
            object = InviteUserView.access$getViewBinder$p(this.b);
            if (object != null) {
                Object e9 = InviteUserView.access$getList$p(this.b).get(n8);
                n8 = object.b(n8, e9);
            } else {
                n8 = 1;
            }
        }
        return n8;
    }

    public void i(InviteUserView$e object, int n8) {
        int n9;
        Intrinsics.h(object, "holder");
        Object object2 = ((RecyclerView$b0)object).itemView;
        Object object3 = ((View)object2).getLayoutParams();
        ((ViewGroup.LayoutParams)object3).width = n9 = this.a;
        ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object3);
        int n10 = ((InviteUserView$e)object).f();
        int n11 = 4;
        if (n10 != n11) {
            object2 = InviteUserView.access$getViewBinder$p(this.b);
            if (object2 != null) {
                object3 = InviteUserView.access$getList$p(this.b).get(n8);
                object2.c((InviteUserView$e)object, n8, object3);
            }
            object2 = ((RecyclerView$b0)object).itemView;
            object3 = this.b;
            f f9 = new f((InviteUserView)object3, n8, (InviteUserView$e)object);
            ((View)object2).setOnClickListener(f9);
        } else {
            Object object4 = this.b;
            n8 = InviteUserView.access$isLoadMoreLoading$p((InviteUserView)object4) ? 1 : 0;
            object2 = "itemView";
            if (n8 != 0) {
                object4 = ((RecyclerView$b0)object).itemView;
                Intrinsics.g(object4, (String)object2);
                c.k((View)object4);
                object4 = ((RecyclerView$b0)object).itemView;
                n10 = 1065353216;
                float f10 = 1.0f;
                ((View)object4).setAlpha(f10);
                object4 = ((RecyclerView$b0)object).itemView;
                ((View)object4).setScaleX(f10);
                object = ((RecyclerView$b0)object).itemView;
                ((View)object).setScaleY(f10);
            } else {
                object4 = ((RecyclerView$b0)object).itemView;
                Intrinsics.g(object4, (String)object2);
                c.k((View)object4);
                object4 = this.b;
                n8 = InviteUserView.access$getNeedShowLoadMoreDismissAnimation$p((InviteUserView)object4) ? 1 : 0;
                if (n8 != 0) {
                    object4 = ((RecyclerView$b0)object).itemView.animate();
                    float f11 = 0.1f;
                    object4 = ((ViewPropertyAnimator)object4).scaleX(f11).scaleY(f11);
                    n10 = 0;
                    f11 = 0.0f;
                    object4 = ((ViewPropertyAnimator)object4).alpha(0.0f);
                    long l8 = 200L;
                    object4 = ((ViewPropertyAnimator)object4).setDuration(l8);
                    object3 = this.b;
                    object2 = new InviteUserView$d$a((InviteUserView$e)object, (InviteUserView)object3);
                    object = ((ViewPropertyAnimator)object4).setListener((Animator.AnimatorListener)object2);
                    ((ViewPropertyAnimator)object).start();
                }
            }
        }
    }

    public InviteUserView$e k(ViewGroup view, int n8) {
        Intrinsics.h(view, "parent");
        InviteUserView inviteUserView = this.b;
        view = this.h(n8, (ViewGroup)view);
        InviteUserView$e inviteUserView$e = new InviteUserView$e(inviteUserView, view, n8);
        return inviteUserView$e;
    }
}

