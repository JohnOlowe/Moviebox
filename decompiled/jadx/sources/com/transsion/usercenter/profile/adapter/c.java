package com.transsion.usercenter.profile.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import ej.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u0017\u0018B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\u00020\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/transsion/usercenter/profile/adapter/c;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "Lr6/i;", "", "data", "Lsj/b;", "exposureHelper", "<init>", "(Ljava/util/List;Lsj/b;)V", "", "", "position", "N1", "(Ljava/util/List;I)I", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "", "B0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "G", "Lsj/b;", "H", "a", "b", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class c extends BaseProviderMultiAdapter<UGCVideo> implements i {
    public static final a H = new a((DefaultConstructorMarker) null);
    private static final String I = "UserProfileVideoAdapter";
    public static final int J = 1;
    private final sj.b G;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends BaseItemProvider {
        private final void y(BaseViewHolder baseViewHolder, UGCVideo uGCVideo) {
            String str;
            String str2;
            String str3;
            long j11;
            UGCVideoHashTag uGCVideoHashTag;
            ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getView(R$id.iv_cover);
            f.b m11 = f.f61182a.m(k());
            Cover cover = uGCVideo.getCover();
            String str4 = "";
            if (cover == null || (str = cover.getUrl()) == null) {
                str = str4;
            }
            f.b i11 = m11.g(str).i(R$color.cl37);
            Cover cover2 = uGCVideo.getCover();
            if (cover2 == null || (str2 = cover2.getThumbnail()) == null) {
                str2 = str4;
            }
            i11.l(str2).d(shapeableImageView);
            int i12 = R$id.tv_title;
            String title = uGCVideo.getTitle();
            if (title == null) {
                title = str4;
            }
            baseViewHolder.setText(i12, (CharSequence) title);
            baseViewHolder.setText(R$id.tv_views, (CharSequence) j.c(uGCVideo.getWatchNum(), k()));
            List<UGCVideoHashTag> hashTags = uGCVideo.getHashTags();
            int i13 = 0;
            if (hashTags == null || (uGCVideoHashTag = (UGCVideoHashTag) CollectionsKt.l0(hashTags, 0)) == null) {
                str3 = null;
            } else {
                str3 = uGCVideoHashTag.getTitle();
            }
            boolean z10 = true;
            if (str3 == null || str3.length() == 0) {
                baseViewHolder.setVisible(R$id.separator, false);
                baseViewHolder.setText(R$id.tv_type, (CharSequence) str4);
            } else {
                baseViewHolder.setVisible(R$id.separator, true);
                baseViewHolder.setText(R$id.tv_type, (CharSequence) str3);
            }
            UGCVideoTypeKt.i((ImageView) baseViewHolder.getView(R$id.iv_res_post_type), uGCVideo, (Integer) null, 4, (Object) null);
            Long duration = uGCVideo.getDuration();
            if (duration != null) {
                j11 = duration.longValue();
            } else {
                j11 = 0;
            }
            baseViewHolder.setText(R$id.tv_duration, (CharSequence) TimeUtilKt.q(j11));
            String corner = uGCVideo.getCorner();
            View view = baseViewHolder.getView(R$id.tag_audio);
            TextView textView = (TextView) baseViewHolder.getView(R$id.tv_audio_tag);
            if (corner != null && !StringsKt.q0(corner)) {
                z10 = false;
            }
            if (z10) {
                i13 = 8;
            }
            view.setVisibility(i13);
            String corner2 = uGCVideo.getCorner();
            if (corner2 != null) {
                str4 = corner2;
            }
            textView.setText(str4);
        }

        public int l() {
            return 1;
        }

        public int m() {
            return R$layout.user_profile_item_video;
        }

        /* renamed from: z */
        public void b(BaseViewHolder baseViewHolder, UGCVideo uGCVideo) {
            Intrinsics.h(baseViewHolder, "holder");
            Intrinsics.h(uGCVideo, "data");
            a.C0299a aVar = lg.a.f27369a;
            int layoutPosition = baseViewHolder.getLayoutPosition();
            String ugcVideoId = uGCVideo.getUgcVideoId();
            a.C0299a.f(aVar, c.I, "convert position=" + layoutPosition + " id=" + ugcVideoId, false, 4, (Object) null);
            y(baseViewHolder, uGCVideo);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(List<UGCVideo> list, sj.b bVar) {
        super(list);
        Intrinsics.h(list, "data");
        this.G = bVar;
        F1(new b());
    }

    /* renamed from: B0 */
    public void onViewAttachedToWindow(BaseViewHolder baseViewHolder) {
        sj.b bVar;
        Intrinsics.h(baseViewHolder, "holder");
        super.onViewAttachedToWindow(baseViewHolder);
        int bindingAdapterPosition = baseViewHolder.getBindingAdapterPosition();
        RecyclerView.m layoutManager = getRecyclerView().getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (bVar = this.G) != null) {
            bVar.i(layoutManager, bindingAdapterPosition, true, false);
        }
    }

    /* access modifiers changed from: protected */
    public int N1(List<? extends UGCVideo> list, int i11) {
        Intrinsics.h(list, "data");
        return 1;
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }
}
