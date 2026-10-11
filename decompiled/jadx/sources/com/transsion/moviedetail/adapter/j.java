package com.transsion.moviedetail.adapter;

import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetailapi.AbsSubjectListViewModel;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import r6.f;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B3\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0015\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/transsion/moviedetail/adapter/j;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "Lr6/i;", "", "postSubjectList", "Lcom/transsion/moviedetailapi/AbsSubjectListViewModel;", "viewModel", "", "pageName", "pageFrom", "<init>", "(Ljava/util/List;Lcom/transsion/moviedetailapi/AbsSubjectListViewModel;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "", "position", "", "w0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;I)V", "data", "N1", "(Ljava/util/List;I)I", "Q1", "()V", "G", "Lcom/transsion/moviedetailapi/AbsSubjectListViewModel;", "S1", "()Lcom/transsion/moviedetailapi/AbsSubjectListViewModel;", "H", "Ljava/lang/String;", "R1", "()Ljava/lang/String;", "Landroidx/recyclerview/widget/RecyclerView$s;", "I", "Landroidx/recyclerview/widget/RecyclerView$s;", "imageRecycledViewPool", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class j extends BaseProviderMultiAdapter<PostSubjectItem> implements i {
    private final AbsSubjectListViewModel G;
    private final String H;
    private final RecyclerView.s I;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public j(java.util.List<com.transsion.moviedetailapi.bean.PostSubjectItem> r6, com.transsion.moviedetailapi.AbsSubjectListViewModel r7, java.lang.String r8, java.lang.String r9) {
        /*
            r5 = this;
            java.lang.String r0 = "postSubjectList"
            kotlin.jvm.internal.Intrinsics.h(r6, r0)
            java.util.Collection r6 = (java.util.Collection) r6
            java.util.List r6 = kotlin.collections.CollectionsKt.U0(r6)
            r5.<init>(r6)
            r5.G = r7
            r5.H = r8
            androidx.recyclerview.widget.RecyclerView$s r6 = new androidx.recyclerview.widget.RecyclerView$s
            r6.<init>()
            r5.I = r6
            r0 = 0
            if (r7 == 0) goto L_0x0021
            com.transsion.moviedetailapi.enum.PostListSource r1 = r7.A()
            goto L_0x0022
        L_0x0021:
            r1 = r0
        L_0x0022:
            com.transsion.moviedetailapi.enum.PostListSource r2 = com.transsion.moviedetailapi.p007enum.PostListSource.PROFILE
            r3 = 0
            java.lang.Class<com.transsion.postdetailapi.IPostDetailApi> r4 = com.transsion.postdetailapi.IPostDetailApi.class
            if (r1 != r2) goto L_0x003a
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.Object r1 = com.therouter.TheRouter.d(r4, r1)
            com.transsion.postdetailapi.IPostDetailApi r1 = (com.transsion.postdetailapi.IPostDetailApi) r1
            if (r1 == 0) goto L_0x0038
            com.chad.library.adapter.base.provider.BaseItemProvider r6 = r1.o(r8, r9, r6)
            goto L_0x0048
        L_0x0038:
            r6 = r0
            goto L_0x0048
        L_0x003a:
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.Object r1 = com.therouter.TheRouter.d(r4, r1)
            com.transsion.postdetailapi.IPostDetailApi r1 = (com.transsion.postdetailapi.IPostDetailApi) r1
            if (r1 == 0) goto L_0x0038
            com.chad.library.adapter.base.provider.BaseItemProvider r6 = r1.h(r8, r9, r6)
        L_0x0048:
            if (r6 == 0) goto L_0x004d
            r5.F1(r6)
        L_0x004d:
            bn.b r6 = new bn.b
            r6.<init>()
            r5.F1(r6)
            bn.d r6 = new bn.d
            if (r7 == 0) goto L_0x0063
            com.transsion.moviedetailapi.enum.ProfileSubSource r7 = r7.B()
            if (r7 == 0) goto L_0x0063
            java.lang.String r0 = r7.getValue()
        L_0x0063:
            r6.<init>(r8, r0)
            r5.F1(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetail.adapter.j.<init>(java.util.List, com.transsion.moviedetailapi.AbsSubjectListViewModel, java.lang.String, java.lang.String):void");
    }

    /* access modifiers changed from: protected */
    public int N1(List<PostSubjectItem> list, int i11) {
        Intrinsics.h(list, "data");
        if (list.get(i11).isRoomList()) {
            return MediaType.ROOM_LIST.ordinal();
        }
        if (list.get(i11).getNonAdDelegate() != null) {
            return MediaType.SUBJECT_DETAIL_NATIVE_AD.ordinal();
        }
        return MediaType.CONTENT_ALL.ordinal();
    }

    public final void Q1() {
        getData().clear();
        notifyDataSetChanged();
    }

    public final String R1() {
        return this.H;
    }

    public final AbsSubjectListViewModel S1() {
        return this.G;
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }

    /* renamed from: w0 */
    public void onBindViewHolder(BaseViewHolder baseViewHolder, int i11) {
        Intrinsics.h(baseViewHolder, "holder");
        super.onBindViewHolder(baseViewHolder, i11);
        if (((LinearLayoutCompat) baseViewHolder.itemView.findViewById(R$id.root)) != null) {
            AbsSubjectListViewModel absSubjectListViewModel = this.G;
            if (absSubjectListViewModel != null) {
                absSubjectListViewModel.H((PostSubjectItem) getData().get(i11), i11);
            }
            if (i11 != 0) {
                getItemCount();
            }
        }
    }
}
