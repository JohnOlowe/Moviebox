package com.transsion.home.adapter;

import ak.o;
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
import com.transsion.baseui.util.j;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.adapter.f;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import ej.f;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0003*+,B3\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R*\u0010\n\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006-"}, d2 = {"Lcom/transsion/home/adapter/e;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/ugcvideodetail/api/bean/UGCContent;", "Lr6/i;", "", "data", "Lhl/b;", "exposureHelper", "", "showNumberTh", "isEducationList", "<init>", "(Ljava/util/List;Lhl/b;ZZ)V", "", "", "position", "N1", "(Ljava/util/List;I)I", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "", "B0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "G", "Lhl/b;", "H", "Z", "Lcom/transsion/home/adapter/e$c;", "I", "Lcom/transsion/home/adapter/e$c;", "filmItemProvider", "Lcom/transsion/home/adapter/e$b;", "J", "Lcom/transsion/home/adapter/e$b;", "eduFilmItemProvider", "value", "K", "Q1", "()Z", "R1", "(Z)V", "L", "a", "c", "b", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class e extends BaseProviderMultiAdapter<UGCContent> implements i {
    public static final a L = new a((DefaultConstructorMarker) null);
    public static final int M = 8;
    private static final String N = "FilmListAdapter";
    public static final int O = 1;
    public static final int P = 2;
    private final hl.b G;
    private final boolean H;
    private c I;
    private b J;
    private boolean K;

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

        /* renamed from: e  reason: collision with root package name */
        private final hl.b f53388e;

        /* renamed from: f  reason: collision with root package name */
        private final boolean f53389f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f53390g;

        public b(hl.b bVar, boolean z10, boolean z11) {
            this.f53388e = bVar;
            this.f53389f = z10;
            this.f53390g = z11;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:42:0x0100, code lost:
            if (r0 != null) goto L_0x0103;
         */
        /* JADX WARNING: Removed duplicated region for block: B:46:0x0109  */
        /* JADX WARNING: Removed duplicated region for block: B:47:0x0114  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final void A(com.chad.library.adapter.base.viewholder.BaseViewHolder r8, com.transsion.ugcvideodetail.api.bean.UGCVideo r9) {
            /*
                r7 = this;
                int r0 = com.transsion.home.R$id.iv_cover
                android.view.View r0 = r8.getView(r0)
                com.google.android.material.imageview.ShapeableImageView r0 = (com.google.android.material.imageview.ShapeableImageView) r0
                ej.f$a r1 = ej.f.f61182a
                android.content.Context r2 = r7.k()
                ej.f$b r2 = r1.m(r2)
                com.transsion.moviedetailapi.bean.Cover r3 = r9.getCover()
                java.lang.String r4 = ""
                if (r3 == 0) goto L_0x0020
                java.lang.String r3 = r3.getUrl()
                if (r3 != 0) goto L_0x0021
            L_0x0020:
                r3 = r4
            L_0x0021:
                ej.f$b r2 = r2.g(r3)
                int r3 = com.tn.lib.widget.R$color.cl37
                ej.f$b r2 = r2.i(r3)
                com.transsion.moviedetailapi.bean.Cover r3 = r9.getCover()
                if (r3 == 0) goto L_0x0037
                java.lang.String r3 = r3.getThumbnail()
                if (r3 != 0) goto L_0x0038
            L_0x0037:
                r3 = r4
            L_0x0038:
                ej.f$b r2 = r2.l(r3)
                r2.d(r0)
                int r0 = com.transsion.home.R$id.tv_title
                java.lang.String r2 = r9.getTitle()
                if (r2 != 0) goto L_0x0048
                r2 = r4
            L_0x0048:
                r8.setText((int) r0, (java.lang.CharSequence) r2)
                java.lang.String r0 = r9.getWatchNum()
                android.content.Context r2 = r7.k()
                java.lang.String r0 = com.transsion.baseui.util.j.c(r0, r2)
                int r2 = com.transsion.home.R$id.tv_views
                r8.setText((int) r2, (java.lang.CharSequence) r0)
                boolean r0 = r7.f53390g
                r2 = 0
                r3 = 1
                if (r0 == 0) goto L_0x00b2
                ak.o r0 = ak.o.f50104a
                boolean r0 = r0.i()
                if (r0 != 0) goto L_0x00b2
                int r0 = com.transsion.home.R$id.iv_res_post_type
                r8.setGone(r0, r3)
                int r0 = com.transsion.home.R$id.iv_upload_user_icon
                r8.setVisible(r0, r3)
                android.content.Context r0 = r7.k()
                ej.f$b r0 = r1.m(r0)
                com.transsion.ugcvideodetail.api.bean.UGCVideoCreator r1 = r9.getCreator()
                if (r1 == 0) goto L_0x0088
                java.lang.String r1 = r1.getAvatar()
                if (r1 != 0) goto L_0x0089
            L_0x0088:
                r1 = r4
            L_0x0089:
                ej.f$b r0 = r0.g(r1)
                int r1 = com.transsion.home.R$drawable.icon_ugc_user_upload
                ej.f$b r0 = r0.i(r1)
                int r1 = com.transsion.home.R$id.iv_upload_user_icon
                android.view.View r1 = r8.getView(r1)
                android.widget.ImageView r1 = (android.widget.ImageView) r1
                r0.d(r1)
                int r0 = com.transsion.home.R$id.tv_type
                com.transsion.ugcvideodetail.api.bean.UGCVideoCreator r1 = r9.getCreator()
                if (r1 == 0) goto L_0x00ac
                java.lang.String r1 = r1.getNickname()
                if (r1 != 0) goto L_0x00ad
            L_0x00ac:
                r1 = r4
            L_0x00ad:
                r8.setText((int) r0, (java.lang.CharSequence) r1)
                goto L_0x011e
            L_0x00b2:
                int r0 = com.transsion.home.R$id.iv_res_post_type
                r8.setVisible(r0, r3)
                int r0 = com.transsion.home.R$id.iv_upload_user_icon
                r8.setGone(r0, r3)
                java.lang.String r0 = r9.getCategory()
                int r1 = com.transsion.home.R$id.iv_res_post_type
                android.view.View r1 = r8.getView(r1)
                android.widget.ImageView r1 = (android.widget.ImageView) r1
                int r0 = com.transsion.ugcvideodetail.api.UGCVideoTypeKt.e(r0)
                r1.setImageResource(r0)
                ak.o r0 = ak.o.f50104a
                boolean r0 = r0.i()
                if (r0 == 0) goto L_0x00ee
                java.lang.Long r0 = r9.getPublishTime()
                r5 = 0
                if (r0 == 0) goto L_0x00e4
                long r0 = r0.longValue()
                goto L_0x00e5
            L_0x00e4:
                r0 = r5
            L_0x00e5:
                int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r5 <= 0) goto L_0x0102
                java.lang.String r0 = com.transsion.baseui.util.TimeUtilKt.i(r0)
                goto L_0x0103
            L_0x00ee:
                java.util.List r0 = r9.getHashTags()
                if (r0 == 0) goto L_0x0102
                java.lang.Object r0 = kotlin.collections.CollectionsKt.l0(r0, r2)
                com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag r0 = (com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag) r0
                if (r0 == 0) goto L_0x0102
                java.lang.String r0 = r0.getTitle()
                if (r0 != 0) goto L_0x0103
            L_0x0102:
                r0 = r4
            L_0x0103:
                int r1 = r0.length()
                if (r1 != 0) goto L_0x0114
                int r0 = com.transsion.home.R$id.separator
                r8.setVisible(r0, r2)
                int r0 = com.transsion.home.R$id.tv_type
                r8.setText((int) r0, (java.lang.CharSequence) r4)
                goto L_0x011e
            L_0x0114:
                int r1 = com.transsion.home.R$id.separator
                r8.setVisible(r1, r3)
                int r1 = com.transsion.home.R$id.tv_type
                r8.setText((int) r1, (java.lang.CharSequence) r0)
            L_0x011e:
                ak.o r0 = ak.o.f50104a
                boolean r0 = r0.i()
                if (r0 == 0) goto L_0x0129
                r7.z(r8, r9)
            L_0x0129:
                int r0 = com.transsion.home.R$id.tv_duration
                android.content.Context r1 = r7.k()
                java.lang.String r1 = r9.getTimeOrCount(r1)
                r8.setText((int) r0, (java.lang.CharSequence) r1)
                java.lang.String r0 = r9.getCorner()
                int r1 = com.transsion.home.R$id.tag_audio
                android.view.View r1 = r8.getView(r1)
                int r5 = com.transsion.home.R$id.tv_audio_tag
                android.view.View r8 = r8.getView(r5)
                android.widget.TextView r8 = (android.widget.TextView) r8
                if (r0 == 0) goto L_0x0152
                boolean r0 = kotlin.text.StringsKt.q0(r0)
                if (r0 == 0) goto L_0x0151
                goto L_0x0152
            L_0x0151:
                r3 = r2
            L_0x0152:
                if (r3 != 0) goto L_0x0155
                goto L_0x0157
            L_0x0155:
                r2 = 8
            L_0x0157:
                r1.setVisibility(r2)
                java.lang.String r9 = r9.getCorner()
                if (r9 == 0) goto L_0x0161
                r4 = r9
            L_0x0161:
                r8.setText(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.e.b.A(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsion.ugcvideodetail.api.bean.UGCVideo):void");
        }

        private final void y(BaseViewHolder baseViewHolder) {
            int i11;
            int layoutPosition = baseViewHolder.getLayoutPosition();
            View view = baseViewHolder.getView(R$id.tag_ranking);
            TextView textView = (TextView) baseViewHolder.getView(R$id.tv_ranking);
            if (this.f53389f) {
                view.setVisibility(0);
                int i12 = layoutPosition + 1;
                textView.setText(String.valueOf(i12));
                if (i12 == 1) {
                    i11 = R$drawable.bg_ranking_no1;
                } else if (i12 == 2) {
                    i11 = R$drawable.bg_ranking_no2;
                } else if (i12 != 3) {
                    i11 = R$drawable.bg_ranking_normal;
                } else {
                    i11 = R$drawable.bg_ranking_no3;
                }
                view.setBackgroundResource(i11);
                return;
            }
            view.setVisibility(8);
        }

        private final void z(BaseViewHolder baseViewHolder, UGCVideo uGCVideo) {
            RecyclerView recyclerView = (RecyclerView) baseViewHolder.getViewOrNull(R$id.recyclerTag);
            if (recyclerView != null) {
                List<UGCVideoHashTag> filteredHashTags = uGCVideo.getFilteredHashTags();
                Collection collection = filteredHashTags;
                if (collection == null || collection.isEmpty()) {
                    recyclerView.setAdapter((RecyclerView.Adapter) null);
                    recyclerView.setVisibility(8);
                    return;
                }
                recyclerView.setVisibility(0);
                if (recyclerView.getLayoutManager() == null) {
                    recyclerView.setLayoutManager(new LinearLayoutManager(k(), 0, false));
                    recyclerView.setNestedScrollingEnabled(false);
                }
                Intrinsics.e(filteredHashTags);
                recyclerView.setAdapter(new f(filteredHashTags));
            }
        }

        /* renamed from: B */
        public void b(BaseViewHolder baseViewHolder, UGCContent uGCContent) {
            Intrinsics.h(baseViewHolder, "holder");
            Intrinsics.h(uGCContent, "data");
            String topicType = uGCContent.getTopicType();
            a.C0299a aVar = lg.a.f27369a;
            int layoutPosition = baseViewHolder.getLayoutPosition();
            a.C0299a.f(aVar, e.N, "convert: position=" + layoutPosition + ", topicType=" + topicType, false, 4, (Object) null);
            if (Intrinsics.c(topicType, "UGC_VIDEO")) {
                UGCVideo video = uGCContent.getVideo();
                if (video != null) {
                    A(baseViewHolder, video);
                } else {
                    int layoutPosition2 = baseViewHolder.getLayoutPosition();
                    a.C0299a.z(aVar, e.N, "convert: UGC_VIDEO but video is null at position=" + layoutPosition2, false, 4, (Object) null);
                }
            } else {
                int layoutPosition3 = baseViewHolder.getLayoutPosition();
                a.C0299a.z(aVar, e.N, "convert: unsupported topicType=" + topicType + " at position=" + layoutPosition3, false, 4, (Object) null);
            }
            y(baseViewHolder);
        }

        public final void C(boolean z10) {
            this.f53390g = z10;
        }

        public int l() {
            return 2;
        }

        public int m() {
            return R$layout.ugc_item_edu_film_list;
        }
    }

    /* compiled from: source */
    public static final class c extends BaseItemProvider {

        /* renamed from: e  reason: collision with root package name */
        private final hl.b f53391e;

        /* renamed from: f  reason: collision with root package name */
        private final boolean f53392f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f53393g;

        public c(hl.b bVar, boolean z10, boolean z11) {
            this.f53391e = bVar;
            this.f53392f = z10;
            this.f53393g = z11;
        }

        private final void y(BaseViewHolder baseViewHolder) {
            int i11;
            int layoutPosition = baseViewHolder.getLayoutPosition();
            View view = baseViewHolder.getView(R$id.tag_ranking);
            TextView textView = (TextView) baseViewHolder.getView(R$id.tv_ranking);
            if (this.f53392f) {
                view.setVisibility(0);
                int i12 = layoutPosition + 1;
                textView.setText(String.valueOf(i12));
                if (i12 == 1) {
                    i11 = R$drawable.bg_ranking_no1;
                } else if (i12 == 2) {
                    i11 = R$drawable.bg_ranking_no2;
                } else if (i12 != 3) {
                    i11 = R$drawable.bg_ranking_normal;
                } else {
                    i11 = R$drawable.bg_ranking_no3;
                }
                view.setBackgroundResource(i11);
                return;
            }
            view.setVisibility(8);
        }

        private final void z(BaseViewHolder baseViewHolder, UGCVideo uGCVideo) {
            String str;
            String str2;
            String str3;
            UGCVideoHashTag uGCVideoHashTag;
            String str4;
            String str5;
            ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getView(R$id.iv_cover);
            f.a aVar = ej.f.f61182a;
            f.b m11 = aVar.m(k());
            Cover cover = uGCVideo.getCover();
            String str6 = "";
            if (cover == null || (str = cover.getUrl()) == null) {
                str = str6;
            }
            f.b i11 = m11.g(str).i(R$color.cl37);
            Cover cover2 = uGCVideo.getCover();
            if (cover2 == null || (str2 = cover2.getThumbnail()) == null) {
                str2 = str6;
            }
            i11.l(str2).d(shapeableImageView);
            int i12 = R$id.tv_title;
            String title = uGCVideo.getTitle();
            if (title == null) {
                title = str6;
            }
            baseViewHolder.setText(i12, (CharSequence) title);
            baseViewHolder.setText(R$id.tv_views, (CharSequence) j.c(uGCVideo.getWatchNum(), k()));
            int i13 = 0;
            boolean z10 = true;
            if (this.f53393g) {
                baseViewHolder.setGone(R$id.iv_res_post_type, true);
                baseViewHolder.setVisible(R$id.iv_upload_user_icon, true);
                f.b m12 = aVar.m(k());
                UGCVideoCreator creator = uGCVideo.getCreator();
                if (creator == null || (str4 = creator.getAvatar()) == null) {
                    str4 = str6;
                }
                m12.g(str4).i(R$drawable.icon_ugc_user_upload).d((ImageView) baseViewHolder.getView(R$id.iv_upload_user_icon));
                int i14 = R$id.tv_type;
                UGCVideoCreator creator2 = uGCVideo.getCreator();
                if (creator2 == null || (str5 = creator2.getNickname()) == null) {
                    str5 = str6;
                }
                baseViewHolder.setText(i14, (CharSequence) str5);
            } else {
                baseViewHolder.setVisible(R$id.iv_res_post_type, true);
                baseViewHolder.setGone(R$id.iv_upload_user_icon, true);
                UGCVideoTypeKt.i((ImageView) baseViewHolder.getView(R$id.iv_res_post_type), uGCVideo, (Integer) null, 4, (Object) null);
                List<UGCVideoHashTag> hashTags = uGCVideo.getHashTags();
                if (hashTags == null || (uGCVideoHashTag = (UGCVideoHashTag) CollectionsKt.l0(hashTags, 0)) == null || (str3 = uGCVideoHashTag.getTitle()) == null) {
                    str3 = str6;
                }
                if (str3.length() == 0) {
                    baseViewHolder.setVisible(R$id.separator, false);
                    baseViewHolder.setText(R$id.tv_type, (CharSequence) str6);
                } else {
                    baseViewHolder.setVisible(R$id.separator, true);
                    baseViewHolder.setText(R$id.tv_type, (CharSequence) str3);
                }
            }
            baseViewHolder.setText(R$id.tv_duration, (CharSequence) uGCVideo.getTimeOrCount(k()));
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
                str6 = corner2;
            }
            textView.setText(str6);
        }

        /* renamed from: A */
        public void b(BaseViewHolder baseViewHolder, UGCContent uGCContent) {
            Intrinsics.h(baseViewHolder, "holder");
            Intrinsics.h(uGCContent, "data");
            String topicType = uGCContent.getTopicType();
            a.C0299a aVar = lg.a.f27369a;
            int layoutPosition = baseViewHolder.getLayoutPosition();
            a.C0299a.f(aVar, e.N, "convert: position=" + layoutPosition + ", topicType=" + topicType, false, 4, (Object) null);
            if (Intrinsics.c(topicType, "UGC_VIDEO")) {
                UGCVideo video = uGCContent.getVideo();
                if (video != null) {
                    z(baseViewHolder, video);
                } else {
                    int layoutPosition2 = baseViewHolder.getLayoutPosition();
                    a.C0299a.z(aVar, e.N, "convert: UGC_VIDEO but video is null at position=" + layoutPosition2, false, 4, (Object) null);
                }
            } else {
                int layoutPosition3 = baseViewHolder.getLayoutPosition();
                a.C0299a.z(aVar, e.N, "convert: unsupported topicType=" + topicType + " at position=" + layoutPosition3, false, 4, (Object) null);
            }
            y(baseViewHolder);
        }

        public final void B(boolean z10) {
            this.f53393g = z10;
        }

        public int l() {
            return 1;
        }

        public int m() {
            return R$layout.ugc_item_film_list;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(List list, hl.b bVar, boolean z10, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, bVar, (i11 & 4) != 0 ? false : z10, (i11 & 8) != 0 ? false : z11);
    }

    /* renamed from: B0 */
    public void onViewAttachedToWindow(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.onViewAttachedToWindow(baseViewHolder);
        int bindingAdapterPosition = baseViewHolder.getBindingAdapterPosition();
        hl.b bVar = this.G;
        if (bVar != null) {
            RecyclerView.m layoutManager = getRecyclerView().getLayoutManager();
            Intrinsics.f(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            bVar.h((LinearLayoutManager) layoutManager, bindingAdapterPosition, true);
        }
    }

    /* access modifiers changed from: protected */
    public int N1(List<UGCContent> list, int i11) {
        Intrinsics.h(list, "data");
        if (o.f50104a.i()) {
            return 2;
        }
        return 1;
    }

    public final boolean Q1() {
        return this.K;
    }

    public final void R1(boolean z10) {
        this.K = z10;
        c cVar = this.I;
        if (cVar != null) {
            cVar.B(z10);
        }
        b bVar = this.J;
        if (bVar != null) {
            bVar.C(z10);
        }
        notifyItemRangeChanged(0, getData().size());
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(List<UGCContent> list, hl.b bVar, boolean z10, boolean z11) {
        super(list);
        Intrinsics.h(list, "data");
        this.G = bVar;
        this.H = z10;
        this.K = z11;
        c cVar = new c(bVar, z10, z11);
        this.I = cVar;
        b bVar2 = new b(bVar, z10, z11);
        this.J = bVar2;
        F1(cVar);
        F1(bVar2);
    }
}
