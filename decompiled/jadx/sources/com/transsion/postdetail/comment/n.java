package com.transsion.postdetail.comment;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.bean.CommentListBean;
import com.transsion.postdetail.bean.Pager;
import com.transsion.web.api.WebConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n6.a;
import r6.f;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0013\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b \u0010\bJ\u0019\u0010\"\u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0002H\u0014¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u0003H\u0016¢\u0006\u0004\b(\u0010)R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R3\u00103\u001a\u001e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00130,j\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u0013`.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/transsion/postdetail/comment/n;", "Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter;", "Ln6/a;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "Lcom/transsion/postdetail/comment/g0;", "itemClickListener", "<init>", "(Lcom/transsion/postdetail/comment/g0;)V", "Lcom/transsion/postdetail/bean/CommentListBean;", "commentListBean", "", "F1", "(Lcom/transsion/postdetail/bean/CommentListBean;)Ljava/util/List;", "", "subCommentSize", "perPage", "H1", "(II)I", "Lcom/transsion/moviedetailapi/bean/CommentBean;", "commentBean", "nextPage", "Lqo/a;", "E1", "(Lcom/transsion/moviedetailapi/bean/CommentBean;I)Lqo/a;", "Landroid/view/ViewGroup;", "parent", "viewType", "z0", "(Landroid/view/ViewGroup;I)Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "listener", "", "J1", "data", "K1", "(Lcom/transsion/postdetail/bean/CommentListBean;)V", "holder", "item", "D1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ln6/a;)V", "I1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "G", "Lcom/transsion/postdetail/comment/g0;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "H", "Ljava/util/HashMap;", "G1", "()Ljava/util/HashMap;", "mCommentMap", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class n extends BaseMultiItemQuickAdapter<a, BaseViewHolder> implements i {
    private g0 G;
    private final HashMap<String, CommentBean> H;

    public n() {
        this((g0) null, 1, (DefaultConstructorMarker) null);
    }

    private final qo.a E1(CommentBean commentBean, int i11) {
        long j11;
        Long createdAt;
        List<CommentBean> subComments = commentBean.getSubComments();
        if (subComments == null) {
            return null;
        }
        String commentId = commentBean.getCommentId();
        int subCommentCnt = commentBean.getSubCommentCnt();
        int size = subComments.size();
        CommentBean commentBean2 = subComments.get(subComments.size() - 1);
        if (commentBean2 == null || (createdAt = commentBean2.getCreatedAt()) == null) {
            j11 = 0;
        } else {
            j11 = createdAt.longValue();
        }
        return new qo.a(commentId, subCommentCnt, size, false, j11, commentBean.getTopicId(), i11);
    }

    private final List<a> F1(CommentListBean commentListBean) {
        List<CommentBean> commentList;
        int i11;
        int i12;
        Integer perPage;
        String str;
        ArrayList arrayList = new ArrayList();
        this.H.clear();
        if (!(commentListBean == null || (commentList = commentListBean.getCommentList()) == null)) {
            for (CommentBean commentBean : commentList) {
                if (!this.H.containsKey(commentBean.getCommentId())) {
                    arrayList.add(commentBean);
                    HashMap<String, CommentBean> hashMap = this.H;
                    String commentId = commentBean.getCommentId();
                    Intrinsics.e(commentId);
                    hashMap.put(commentId, commentBean);
                    List<CommentBean> subComments = commentBean.getSubComments();
                    if (subComments != null) {
                        for (CommentBean commentBean2 : subComments) {
                            HashMap<String, CommentBean> hashMap2 = this.H;
                            String str2 = null;
                            if (commentBean2 != null) {
                                str = commentBean2.getCommentId();
                            } else {
                                str = null;
                            }
                            if (!hashMap2.containsKey(str)) {
                                HashMap<String, CommentBean> hashMap3 = this.H;
                                if (commentBean2 != null) {
                                    str2 = commentBean2.getCommentId();
                                }
                                Intrinsics.e(str2);
                                hashMap3.put(str2, commentBean2);
                                arrayList.add(commentBean2);
                            }
                        }
                    }
                    List<CommentBean> subComments2 = commentBean.getSubComments();
                    if (subComments2 != null) {
                        i11 = subComments2.size();
                    } else {
                        i11 = 0;
                    }
                    List<CommentBean> subComments3 = commentBean.getSubComments();
                    if (subComments3 != null && (!subComments3.isEmpty()) && commentBean.getSubCommentCnt() > i11) {
                        Pager pager = commentListBean.getPager();
                        if (pager == null || (perPage = pager.getPerPage()) == null) {
                            i12 = 10;
                        } else {
                            i12 = perPage.intValue();
                        }
                        qo.a E1 = E1(commentBean, H1(i11, i12));
                        if (E1 != null) {
                            arrayList.add(E1);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private final int H1(int i11, int i12) {
        return ((i11 - 3) / i12) + 1;
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public void F(BaseViewHolder baseViewHolder, a aVar) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(aVar, WebConstants.FIELD_ITEM);
        if (baseViewHolder instanceof h0) {
            ((h0) baseViewHolder).d(g0(aVar), aVar, this.G);
        }
    }

    public final HashMap<String, CommentBean> G1() {
        return this.H;
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [android.content.Context] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* renamed from: I1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onViewRecycled(com.chad.library.adapter.base.viewholder.BaseViewHolder r5) {
        /*
            r4 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.h(r5, r0)
            super.onViewRecycled(r5)
            boolean r0 = r5 instanceof com.transsion.postdetail.comment.CommentHolder
            r1 = 0
            if (r0 == 0) goto L_0x0018
            android.view.View r5 = r5.itemView
            int r0 = com.transsion.postdetail.R$id.item_comment_user_avatar
            android.view.View r5 = r5.findViewById(r0)
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            goto L_0x0037
        L_0x0018:
            boolean r0 = r5 instanceof com.transsion.postdetail.comment.CommentSubHolder
            if (r0 == 0) goto L_0x0027
            android.view.View r5 = r5.itemView
            int r0 = com.transsion.postdetail.R$id.item_comment_user_avatar
            android.view.View r5 = r5.findViewById(r0)
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            goto L_0x0037
        L_0x0027:
            boolean r0 = r5 instanceof com.transsion.postdetail.comment.HotCommentHolder
            if (r0 == 0) goto L_0x0036
            android.view.View r5 = r5.itemView
            int r0 = com.transsion.postdetail.R$id.item_comment_user_avatar
            android.view.View r5 = r5.findViewById(r0)
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            goto L_0x0037
        L_0x0036:
            r5 = r1
        L_0x0037:
            if (r5 == 0) goto L_0x006a
            android.content.Context r0 = r4.getContext()
            boolean r2 = r0 instanceof android.app.Activity
            if (r2 == 0) goto L_0x0044
            android.app.Activity r0 = (android.app.Activity) r0
            goto L_0x0045
        L_0x0044:
            r0 = r1
        L_0x0045:
            r2 = 1
            if (r0 == 0) goto L_0x004f
            boolean r0 = r0.isDestroyed()
            if (r0 != r2) goto L_0x004f
            goto L_0x0062
        L_0x004f:
            android.content.Context r0 = r4.getContext()
            boolean r3 = r0 instanceof android.app.Activity
            if (r3 == 0) goto L_0x005a
            r1 = r0
            android.app.Activity r1 = (android.app.Activity) r1
        L_0x005a:
            if (r1 == 0) goto L_0x0063
            boolean r0 = r1.isFinishing()
            if (r0 != r2) goto L_0x0063
        L_0x0062:
            return
        L_0x0063:
            com.bumptech.glide.RequestManager r0 = com.bumptech.glide.Glide.with((android.view.View) r5)
            r0.clear((android.view.View) r5)
        L_0x006a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.comment.n.onViewRecycled(com.chad.library.adapter.base.viewholder.BaseViewHolder):void");
    }

    public final void J1(g0 g0Var) {
        this.G = g0Var;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void K1(CommentListBean commentListBean) {
        n1(F1(commentListBean));
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }

    /* renamed from: z0 */
    public BaseViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        BaseViewHolder commentHolder;
        Intrinsics.h(viewGroup, "parent");
        if (i11 == 0) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_comment, viewGroup, false);
            Intrinsics.e(inflate);
            commentHolder = new CommentHolder(inflate);
        } else if (i11 == 1) {
            View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_comment_sub, viewGroup, false);
            Intrinsics.e(inflate2);
            commentHolder = new CommentSubHolder(inflate2);
        } else if (i11 == 2) {
            View inflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_comment_sub_more, viewGroup, false);
            Intrinsics.e(inflate3);
            commentHolder = new CommentSubMoreHolder(inflate3);
        } else if (i11 != 4) {
            return super.onCreateViewHolder(viewGroup, i11);
        } else {
            View inflate4 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_comment_hot, viewGroup, false);
            Intrinsics.e(inflate4);
            commentHolder = new HotCommentHolder(inflate4);
        }
        return commentHolder;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(g0 g0Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : g0Var);
    }

    public n(g0 g0Var) {
        super((List) null, 1, (DefaultConstructorMarker) null);
        this.G = g0Var;
        this.H = new HashMap<>();
    }
}
