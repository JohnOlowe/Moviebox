package com.transsion.moviedetail.staff;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetail.R$mipmap;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.staff.bean.MovieStaffList;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import ej.f;
import ig.f;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\f\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u0018\u0019\u001a\u001bBS\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00126\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0013\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/transsion/moviedetail/staff/s;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "", "", "staffId", "", "staffType", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "firstPosition", "lastPosition", "", "staffScrollCallback", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V", "", "data", "position", "N1", "(Ljava/util/List;I)I", "G", "Ljava/lang/Integer;", "H", "a", "d", "b", "c", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class s extends BaseProviderMultiAdapter<Object> {
    public static final a H = new a((DefaultConstructorMarker) null);
    public static final int I = 1;
    public static final int J = 2;
    public static final int K = 3;
    private final Integer G;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    private static final class b extends BaseItemProvider {
        public void b(BaseViewHolder baseViewHolder, Object obj) {
            Intrinsics.h(baseViewHolder, "helper");
            Intrinsics.h(obj, WebConstants.FIELD_ITEM);
            if (obj instanceof hn.a) {
                hn.a aVar = (hn.a) obj;
                if (aVar.a() >= aVar.c()) {
                    baseViewHolder.setText(R$id.tv_load, R$string.movie_staff_show_less);
                    baseViewHolder.setImageResource(R$id.iv_arrow, R$mipmap.movie_arrow_up);
                    return;
                }
                baseViewHolder.setText(R$id.tv_load, R$string.movie_staff_show_more);
                baseViewHolder.setImageResource(R$id.iv_arrow, R$mipmap.movie_arrow_down);
            }
        }

        public int l() {
            return 2;
        }

        public int m() {
            return R$layout.movie_staff_item_more;
        }
    }

    /* compiled from: source */
    private static final class c extends BaseItemProvider {

        /* renamed from: e  reason: collision with root package name */
        private final String f56233e;

        /* renamed from: f  reason: collision with root package name */
        private final Function2 f56234f;

        /* compiled from: source */
        public static final class a extends RecyclerView.r {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ c f56235a;

            a(c cVar) {
                this.f56235a = cVar;
            }

            public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
                Intrinsics.h(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, i11, i12);
                RecyclerView.m layoutManager = recyclerView.getLayoutManager();
                Intrinsics.f(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                View findViewByPosition = linearLayoutManager.findViewByPosition(findFirstVisibleItemPosition);
                if (findViewByPosition != null) {
                    Rect rect = new Rect();
                    findViewByPosition.getLocalVisibleRect(rect);
                    if ((rect.width() * 100) / findViewByPosition.getWidth() < 70) {
                        findFirstVisibleItemPosition++;
                    }
                }
                View findViewByPosition2 = linearLayoutManager.findViewByPosition(findLastVisibleItemPosition);
                if (findViewByPosition2 != null) {
                    Rect rect2 = new Rect();
                    findViewByPosition2.getLocalVisibleRect(rect2);
                    if ((rect2.width() * 100) / findViewByPosition2.getWidth() < 70) {
                        findLastVisibleItemPosition--;
                    }
                }
                this.f56235a.A().invoke(Integer.valueOf(findFirstVisibleItemPosition), Integer.valueOf(findLastVisibleItemPosition));
            }
        }

        public c(String str, Function2 function2) {
            Intrinsics.h(function2, "callback");
            this.f56233e = str;
            this.f56234f = function2;
        }

        /* access modifiers changed from: private */
        public static final void z(c cVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
            Intrinsics.h(baseQuickAdapter, "adapter");
            Intrinsics.h(view, "v");
            Object item = baseQuickAdapter.getItem(i11);
            Intrinsics.f(item, "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.Staff");
            Staff staff = (Staff) item;
            Navigator.x(TheRouter.c("/movie/staff").J("staff", staff), view.getContext(), (bg.c) null, 2, (Object) null);
            HashMap hashMap = new HashMap();
            hashMap.put("module_name", "staff");
            String str = cVar.f56233e;
            String str2 = "";
            if (str == null) {
                str = str2;
            }
            hashMap.put("staff_id", str);
            String staffId = staff.getStaffId();
            if (staffId != null) {
                str2 = staffId;
            }
            hashMap.put("related_staff_id", str2);
            com.transsion.baselib.helper.a.f52514a.i("staff_info", hashMap);
        }

        public final Function2 A() {
            return this.f56234f;
        }

        public void b(BaseViewHolder baseViewHolder, Object obj) {
            Intrinsics.h(baseViewHolder, "helper");
            Intrinsics.h(obj, WebConstants.FIELD_ITEM);
            RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.f55823rv);
            if (obj instanceof MovieStaffList) {
                if (recyclerView.getLayoutManager() == null) {
                    recyclerView.setLayoutManager(new LinearLayoutManager(k(), 0, false));
                }
                if (recyclerView.getItemDecorationCount() <= 0) {
                    recyclerView.addItemDecoration(new f(8.0f, 0.0f, 12.0f, 2, (DefaultConstructorMarker) null));
                }
                if (recyclerView.getAdapter() == null) {
                    List<Staff> items = ((MovieStaffList) obj).getItems();
                    if (items == null) {
                        items = Collections.emptyList();
                        Intrinsics.g(items, "emptyList(...)");
                    }
                    com.transsion.moviedetail.adapter.b bVar = new com.transsion.moviedetail.adapter.b(items);
                    bVar.w1(new t(this));
                    recyclerView.setAdapter(bVar);
                    recyclerView.addOnScrollListener(new a(this));
                }
            }
        }

        public int l() {
            return 3;
        }

        public int m() {
            return R$layout.movie_staff_item_related;
        }
    }

    /* compiled from: source */
    private static final class d extends BaseItemProvider {

        /* renamed from: e  reason: collision with root package name */
        private final Integer f56236e;

        public d(Integer num) {
            this.f56236e = num;
        }

        public void b(BaseViewHolder baseViewHolder, Object obj) {
            String str;
            String thumbnail;
            ConstraintLayout.b bVar;
            Intrinsics.h(baseViewHolder, "helper");
            Intrinsics.h(obj, WebConstants.FIELD_ITEM);
            if (obj instanceof Subject) {
                ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.iv_cover);
                if (shapeableImageView != null) {
                    Integer num = this.f56236e;
                    if (num != null && num.intValue() == 6) {
                        ViewGroup.LayoutParams layoutParams = shapeableImageView.getLayoutParams();
                        ConstraintLayout.b bVar2 = null;
                        if (layoutParams instanceof ConstraintLayout.b) {
                            bVar = (ConstraintLayout.b) layoutParams;
                        } else {
                            bVar = null;
                        }
                        if (bVar != null) {
                            bVar.I = "h,160:90";
                            bVar2 = bVar;
                        }
                        shapeableImageView.setLayoutParams(bVar2);
                    }
                    f.a aVar = ej.f.f61182a;
                    Context context = shapeableImageView.getContext();
                    Intrinsics.g(context, "getContext(...)");
                    f.b m11 = aVar.m(context);
                    Subject subject = (Subject) obj;
                    Cover cover = subject.getCover();
                    String str2 = "";
                    if (cover == null || (str = cover.getUrl()) == null) {
                        str = str2;
                    }
                    f.b g11 = m11.g(str);
                    Cover cover2 = subject.getCover();
                    if (!(cover2 == null || (thumbnail = cover2.getThumbnail()) == null)) {
                        str2 = thumbnail;
                    }
                    g11.l(str2).d(shapeableImageView);
                }
                AppCompatTextView appCompatTextView = (AppCompatTextView) baseViewHolder.getViewOrNull(R$id.tv_title);
                if (appCompatTextView != null) {
                    appCompatTextView.setText(((Subject) obj).getTitle());
                }
            }
        }

        public int l() {
            return 1;
        }

        public int m() {
            return R$layout.movie_staff_item_subject;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public s(String str, Integer num, Function2<? super Integer, ? super Integer, Unit> function2) {
        super((List) null, 1, (DefaultConstructorMarker) null);
        Intrinsics.h(function2, "staffScrollCallback");
        this.G = num;
        F1(new b());
        F1(new c(str, function2));
        F1(new d(num));
    }

    /* access modifiers changed from: protected */
    public int N1(List<? extends Object> list, int i11) {
        Intrinsics.h(list, "data");
        if (list.get(i11) instanceof Subject) {
            return 1;
        }
        if (list.get(i11) instanceof hn.a) {
            return 2;
        }
        return 3;
    }
}
