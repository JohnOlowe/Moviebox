package com.transsion.postdetail.comment.ui;

import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.util.n;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/transsion/postdetail/comment/ui/a;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/moviedetailapi/bean/CommentBean;", "Lr6/i;", "<init>", "()V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "a", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class a extends BaseProviderMultiAdapter<CommentBean> implements i {

    /* renamed from: com.transsion.postdetail.comment.ui.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0693a extends BaseItemProvider {

        /* renamed from: e  reason: collision with root package name */
        private final int f57681e = a0.a(32.0f);

        /* renamed from: f  reason: collision with root package name */
        private final int f57682f = a0.a(51.0f);

        /* renamed from: g  reason: collision with root package name */
        private final int f57683g = a0.a(34.0f);

        public int l() {
            return 0;
        }

        public int m() {
            return R$layout.item_my_comment_list_layout;
        }

        /* renamed from: y */
        public void b(BaseViewHolder baseViewHolder, CommentBean commentBean) {
            Cover cover;
            boolean z10 = true;
            int i11 = 0;
            Intrinsics.h(baseViewHolder, "helper");
            Intrinsics.h(commentBean, WebConstants.FIELD_ITEM);
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.avatarIV);
            f.a aVar = f.f61182a;
            f.b m11 = aVar.m(k());
            String avatarUrl = commentBean.getAvatarUrl();
            String str = "";
            if (avatarUrl == null) {
                avatarUrl = str;
            }
            m11.g(avatarUrl).m(this.f57681e).c(this.f57681e).d(imageView);
            ImageView imageView2 = (ImageView) baseViewHolder.getView(R$id.contentIV);
            imageView2.setImageResource(0);
            List<Cover> imageList = commentBean.getImageList();
            if (!(imageList == null || (cover = (Cover) CollectionsKt.k0(imageList)) == null)) {
                f.b m12 = aVar.m(k());
                String url = cover.getUrl();
                if (url == null) {
                    url = str;
                }
                f.b c11 = m12.g(url).m(this.f57682f).c(this.f57683g);
                String thumbnail = cover.getThumbnail();
                if (thumbnail != null) {
                    str = thumbnail;
                }
                c11.l(str).d(imageView2);
            }
            baseViewHolder.setText(R$id.nameTV, (CharSequence) commentBean.getNickName());
            baseViewHolder.setText(R$id.commentTV, (CharSequence) commentBean.getContent());
            TextView textView = (TextView) baseViewHolder.getView(R$id.timeTV);
            Long createdAt = commentBean.getCreatedAt();
            if (createdAt != null) {
                textView.setText(k().getString(R$string.comment_post_time, new Object[]{n.b(createdAt.longValue())}));
            }
            if (createdAt == null) {
                z10 = false;
            }
            if (!z10) {
                i11 = 8;
            }
            textView.setVisibility(i11);
        }
    }

    public a() {
        super((List) null, 1, (DefaultConstructorMarker) null);
        F1(new C0693a());
    }

    /* access modifiers changed from: protected */
    public int N1(List<CommentBean> list, int i11) {
        Intrinsics.h(list, "data");
        return 0;
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }
}
