/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.bean.CommentListBean;
import com.transsion.postdetail.bean.Pager;
import com.transsion.postdetail.comment.CommentHolder;
import com.transsion.postdetail.comment.CommentSubHolder;
import com.transsion.postdetail.comment.CommentSubMoreHolder;
import com.transsion.postdetail.comment.HotCommentHolder;
import com.transsion.postdetail.comment.g0;
import com.transsion.postdetail.comment.h0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qo.a;
import r6.i;

public final class n
extends BaseMultiItemQuickAdapter
implements i {
    private g0 G;
    private final HashMap H;

    public n() {
        this((g0)null, 1, (DefaultConstructorMarker)null);
    }

    public n(g0 hashMap) {
        super(null, 1, null);
        this.G = hashMap;
        this.H = hashMap = new HashMap();
    }

    public /* synthetic */ n(g0 g02, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            g02 = null;
        }
        this(g02);
    }

    private final a E1(CommentBean commentBean, int n8) {
        Object object = commentBean.getSubComments();
        if (object != null) {
            String string2 = commentBean.getCommentId();
            int n9 = commentBean.getSubCommentCnt();
            int n10 = object.size();
            int n11 = object.size() + -1;
            long l8 = (object = (CommentBean)object.get(n11)) != null && (object = ((CommentBean)object).getCreatedAt()) != null ? (Long)object : 0L;
            String string3 = commentBean.getTopicId();
            a a9 = new a(string2, n9, n10, false, l8, string3, n8);
            return a9;
        }
        return null;
    }

    private final List F1(CommentListBean commentListBean) {
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Iterator iterator = this.H;
        ((HashMap)((Object)iterator)).clear();
        if (commentListBean != null && (iterator = commentListBean.getCommentList()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            while (bl = iterator.hasNext()) {
                int n8;
                int n9;
                Object object = this.H;
                n6.a a9 = (CommentBean)iterator.next();
                Object object2 = a9.getCommentId();
                int n10 = object.containsKey(object2);
                if (n10 != 0) continue;
                arrayList.add(a9);
                object = this.H;
                object2 = a9.getCommentId();
                Intrinsics.e(object2);
                object.put(object2, a9);
                object = a9.getSubComments();
                if (object != null) {
                    object = ((Iterable)object).iterator();
                    while ((n9 = object.hasNext()) != 0) {
                        object2 = (CommentBean)object.next();
                        HashMap hashMap = this.H;
                        String string2 = null;
                        String string3 = object2 != null ? ((CommentBean)object2).getCommentId() : null;
                        n8 = hashMap.containsKey(string3);
                        if (n8 != 0) continue;
                        hashMap = this.H;
                        if (object2 != null) {
                            string2 = ((CommentBean)object2).getCommentId();
                        }
                        Intrinsics.e(string2);
                        hashMap.put(string2, object2);
                        arrayList.add(object2);
                    }
                }
                if ((object = a9.getSubComments()) != null) {
                    n10 = object.size();
                } else {
                    n10 = 0;
                    object = null;
                }
                if ((object2 = a9.getSubComments()) == null) continue;
                object2 = (Collection)object2;
                n9 = object2.isEmpty();
                n8 = 1;
                if ((n9 ^= n8) != n8 || (n9 = a9.getSubCommentCnt()) <= n10 || (a9 = this.E1((CommentBean)a9, n10 = this.H1(n10, n9 = (object2 = commentListBean.getPager()) != null && (object2 = ((Pager)object2).getPerPage()) != null ? (Integer)object2 : 10))) == null) continue;
                arrayList.add(a9);
            }
        }
        return arrayList;
    }

    private final int H1(int n8, int n9) {
        return (n8 + -3) / n9 + 1;
    }

    protected void D1(BaseViewHolder object, n6.a a9) {
        Intrinsics.h(object, "holder");
        String string2 = "item";
        Intrinsics.h(a9, string2);
        int n8 = object instanceof h0;
        if (n8 != 0) {
            object = (h0)object;
            n8 = this.g0(a9);
            g0 g02 = this.G;
            object.d(n8, a9, g02);
        }
    }

    public final HashMap G1() {
        return this.H;
    }

    public void I1(BaseViewHolder object) {
        block12: {
            Object object2;
            block14: {
                block13: {
                    object2 = "holder";
                    Intrinsics.h(object, (String)object2);
                    super.onViewRecycled((RecyclerView$b0)object);
                    int n8 = object instanceof CommentHolder;
                    Object object3 = null;
                    if (n8 != 0) {
                        object = ((RecyclerView$b0)object).itemView;
                        n8 = R$id.item_comment_user_avatar;
                        object = (ImageView)((View)object).findViewById(n8);
                    } else {
                        n8 = object instanceof CommentSubHolder;
                        if (n8 != 0) {
                            object = ((RecyclerView$b0)object).itemView;
                            n8 = R$id.item_comment_user_avatar;
                            object = (ImageView)((View)object).findViewById(n8);
                        } else {
                            n8 = object instanceof HotCommentHolder;
                            if (n8 != 0) {
                                object = ((RecyclerView$b0)object).itemView;
                                n8 = R$id.item_comment_user_avatar;
                                object = (ImageView)((View)object).findViewById(n8);
                            } else {
                                object = null;
                            }
                        }
                    }
                    if (object == null) break block12;
                    object2 = this.getContext();
                    int n9 = object2 instanceof Activity;
                    if (n9 != 0) {
                        object2 = (Activity)object2;
                    } else {
                        n8 = 0;
                        object2 = null;
                    }
                    n9 = 1;
                    if (object2 != null && (n8 = (int)(((Activity)object2).isDestroyed() ? 1 : 0)) == n9) break block13;
                    object2 = this.getContext();
                    boolean bl = object2 instanceof Activity;
                    if (bl) {
                        object3 = object2;
                        object3 = (Activity)object2;
                    }
                    if (object3 == null || (n8 = (int)(((Activity)object3).isFinishing() ? 1 : 0)) != n9) break block14;
                }
                return;
            }
            object2 = Glide.with((View)object);
            ((RequestManager)object2).clear((View)object);
        }
    }

    public final void J1(g0 g02) {
        this.G = g02;
    }

    public final void K1(CommentListBean object) {
        object = this.F1((CommentListBean)object);
        this.n1((Collection)object);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public BaseViewHolder z0(ViewGroup object, int n8) {
        Object object2;
        Intrinsics.h(object, "parent");
        if (n8 != 0) {
            int n9 = 1;
            if (n8 != n9) {
                n9 = 2;
                if (n8 != n9) {
                    n9 = 4;
                    if (n8 != n9) {
                        return super.z0((ViewGroup)object, n8);
                    }
                    object2 = LayoutInflater.from(((View)object).getContext());
                    n9 = R$layout.item_comment_hot;
                    object = ((LayoutInflater)object2).inflate(n9, (ViewGroup)object, false);
                    Intrinsics.e(object);
                    object2 = new HotCommentHolder((View)object);
                    return object2;
                }
                object2 = LayoutInflater.from(((View)object).getContext());
                n9 = R$layout.item_comment_sub_more;
                object = ((LayoutInflater)object2).inflate(n9, (ViewGroup)object, false);
                Intrinsics.e(object);
                return new CommentSubMoreHolder((View)object);
            }
            object2 = LayoutInflater.from(((View)object).getContext());
            n9 = R$layout.item_comment_sub;
            object = ((LayoutInflater)object2).inflate(n9, (ViewGroup)object, false);
            Intrinsics.e(object);
            return new CommentSubHolder((View)object);
        }
        object2 = LayoutInflater.from(((View)object).getContext());
        int n10 = R$layout.item_comment;
        object = ((LayoutInflater)object2).inflate(n10, (ViewGroup)object, false);
        Intrinsics.e(object);
        return new CommentHolder((View)object);
    }
}

