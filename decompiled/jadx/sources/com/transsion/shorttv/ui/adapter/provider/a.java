package com.transsion.shorttv.ui.adapter.provider;

import android.view.View;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.bean.ShortTvItemType;
import com.transsion.shorttv.ui.widget.ShortTVDiscoverHeaderView;
import com.transsion.shorttv.ui.widget.ShortTvCategoryView;
import com.transsion.shorttv.ui.widget.ShortTvOpAppointmentView;
import com.transsion.shorttv.ui.widget.ShortTvOpCustomView;
import com.transsion.shorttv.ui.widget.ShortTvOpRankingView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final String f65380e;

    /* renamed from: com.transsion.shorttv.ui.adapter.provider.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public /* synthetic */ class C0750a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f65381a;

        /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|3|4|5|6|7|8|9|10|11|13) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.transsion.shorttv.bean.ShortTvItemType[] r0 = com.transsion.shorttv.bean.ShortTvItemType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.shorttv.bean.ShortTvItemType r1 = com.transsion.shorttv.bean.ShortTvItemType.APPOINTMENT_LIST     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.shorttv.bean.ShortTvItemType r1 = com.transsion.shorttv.bean.ShortTvItemType.CUSTOM_DATA     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.shorttv.bean.ShortTvItemType r1 = com.transsion.shorttv.bean.ShortTvItemType.OP_SUBJECTS_MOVIE     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.transsion.shorttv.bean.ShortTvItemType r1 = com.transsion.shorttv.bean.ShortTvItemType.PLAY_LIST     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.transsion.shorttv.bean.ShortTvItemType r1 = com.transsion.shorttv.bean.ShortTvItemType.FILTER     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                f65381a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.adapter.provider.a.C0750a.<clinit>():void");
        }
    }

    public a(String str) {
        Intrinsics.h(str, "pageName");
        this.f65380e = str;
    }

    private final boolean z(View view, ShortTvItemType shortTvItemType) {
        int i11;
        if (shortTvItemType == null) {
            i11 = -1;
        } else {
            i11 = C0750a.f65381a[shortTvItemType.ordinal()];
        }
        if (i11 == 1) {
            return view instanceof ShortTvOpAppointmentView;
        }
        if (i11 == 2) {
            return view instanceof ShortTvOpCustomView;
        }
        if (i11 == 3) {
            return view instanceof ShortTvOpRankingView;
        }
        if (i11 == 4) {
            return view instanceof ShortTVDiscoverHeaderView;
        }
        if (i11 != 5) {
            return false;
        }
        return view instanceof ShortTvCategoryView;
    }

    public int l() {
        return 0;
    }

    public int m() {
        return R$layout.layout_view_container;
    }

    /* JADX WARNING: type inference failed for: r6v2 */
    /* JADX WARNING: type inference failed for: r6v7 */
    /* JADX WARNING: type inference failed for: r0v19, types: [com.transsion.shorttv.ui.widget.ShortTvOpAppointmentView] */
    /* JADX WARNING: type inference failed for: r0v20, types: [com.transsion.shorttv.ui.widget.ShortTvOpCustomView] */
    /* JADX WARNING: type inference failed for: r0v21, types: [com.transsion.shorttv.ui.widget.ShortTvOpRankingView] */
    /* JADX WARNING: type inference failed for: r0v22, types: [com.transsion.shorttv.ui.widget.ShortTVDiscoverHeaderView] */
    /* JADX WARNING: type inference failed for: r0v23, types: [com.transsion.shorttv.ui.widget.ShortTvOpAppointmentView] */
    /* JADX WARNING: type inference failed for: r0v24, types: [com.transsion.shorttv.ui.widget.ShortTvOpCustomView] */
    /* JADX WARNING: type inference failed for: r0v25, types: [com.transsion.shorttv.ui.widget.ShortTvOpRankingView] */
    /* JADX WARNING: type inference failed for: r0v26, types: [com.transsion.shorttv.ui.widget.ShortTVDiscoverHeaderView] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x013a  */
    /* JADX WARNING: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* renamed from: y */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(com.chad.library.adapter.base.viewholder.BaseViewHolder r12, xs.a r13) {
        /*
            r11 = this;
            java.lang.String r0 = "helper"
            kotlin.jvm.internal.Intrinsics.h(r12, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.h(r13, r0)
            int r0 = com.transsion.shorttv.R$id.root
            android.view.View r12 = r12.getView(r0)
            android.widget.FrameLayout r12 = (android.widget.FrameLayout) r12
            android.view.View r0 = r13.e()
            if (r0 == 0) goto L_0x003a
            android.view.View r0 = r13.e()
            android.view.ViewParent r0 = r0.getParent()
            if (r0 == 0) goto L_0x002f
            boolean r1 = r0 instanceof android.view.ViewGroup
            if (r1 == 0) goto L_0x002f
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            android.view.View r1 = r13.e()
            r0.removeView(r1)
        L_0x002f:
            r12.removeAllViews()
            android.view.View r13 = r13.e()
            r12.addView(r13)
            return
        L_0x003a:
            com.transsion.shorttv.bean.OperateItem r2 = r13.a()
            if (r2 != 0) goto L_0x0041
            return
        L_0x0041:
            android.content.Context r5 = r11.k()
            com.transsion.shorttv.bean.ShortTvItemType$a r0 = com.transsion.shorttv.bean.ShortTvItemType.Companion
            java.lang.String r1 = r2.getType()
            if (r1 != 0) goto L_0x004f
            java.lang.String r1 = ""
        L_0x004f:
            com.transsion.shorttv.bean.ShortTvItemType r0 = r0.a(r1)
            r1 = 0
            android.view.View r1 = r12.getChildAt(r1)
            r3 = 0
            r4 = 5
            r6 = 4
            r7 = 3
            r8 = 2
            r9 = 1
            r10 = -1
            if (r1 == 0) goto L_0x00d4
            boolean r1 = r11.z(r1, r0)
            if (r1 != 0) goto L_0x0069
            goto L_0x00d4
        L_0x0069:
            r12.removeAllViews()
            if (r0 != 0) goto L_0x006f
            goto L_0x0077
        L_0x006f:
            int[] r1 = com.transsion.shorttv.ui.adapter.provider.a.C0750a.f65381a
            int r0 = r0.ordinal()
            r10 = r1[r0]
        L_0x0077:
            if (r10 == r9) goto L_0x00bc
            if (r10 == r8) goto L_0x00ab
            if (r10 == r7) goto L_0x009a
            if (r10 == r6) goto L_0x0088
            if (r10 == r4) goto L_0x0082
            goto L_0x00cd
        L_0x0082:
            com.transsion.shorttv.ui.widget.ShortTvCategoryView r3 = new com.transsion.shorttv.ui.widget.ShortTvCategoryView
            r3.<init>(r5)
            goto L_0x00cd
        L_0x0088:
            com.transsion.shorttv.ui.widget.ShortTVDiscoverHeaderView r6 = new com.transsion.shorttv.ui.widget.ShortTVDiscoverHeaderView
            java.lang.String r1 = r11.f65380e
            int r3 = r13.c()
            boolean r4 = r13.f()
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
        L_0x0098:
            r3 = r6
            goto L_0x00cd
        L_0x009a:
            com.transsion.shorttv.ui.widget.ShortTvOpRankingView r6 = new com.transsion.shorttv.ui.widget.ShortTvOpRankingView
            java.lang.String r1 = r11.f65380e
            int r3 = r13.c()
            boolean r4 = r13.f()
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            goto L_0x0098
        L_0x00ab:
            com.transsion.shorttv.ui.widget.ShortTvOpCustomView r6 = new com.transsion.shorttv.ui.widget.ShortTvOpCustomView
            java.lang.String r1 = r11.f65380e
            int r3 = r13.c()
            boolean r4 = r13.f()
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            goto L_0x0098
        L_0x00bc:
            com.transsion.shorttv.ui.widget.ShortTvOpAppointmentView r6 = new com.transsion.shorttv.ui.widget.ShortTvOpAppointmentView
            java.lang.String r1 = r11.f65380e
            int r3 = r13.c()
            boolean r4 = r13.f()
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            goto L_0x0098
        L_0x00cd:
            if (r3 == 0) goto L_0x013d
            r12.addView(r3)
            goto L_0x013d
        L_0x00d4:
            r12.removeAllViews()
            if (r0 != 0) goto L_0x00da
            goto L_0x00e2
        L_0x00da:
            int[] r1 = com.transsion.shorttv.ui.adapter.provider.a.C0750a.f65381a
            int r0 = r0.ordinal()
            r10 = r1[r0]
        L_0x00e2:
            if (r10 == r9) goto L_0x0127
            if (r10 == r8) goto L_0x0116
            if (r10 == r7) goto L_0x0105
            if (r10 == r6) goto L_0x00f3
            if (r10 == r4) goto L_0x00ed
            goto L_0x0138
        L_0x00ed:
            com.transsion.shorttv.ui.widget.ShortTvCategoryView r3 = new com.transsion.shorttv.ui.widget.ShortTvCategoryView
            r3.<init>(r5)
            goto L_0x0138
        L_0x00f3:
            com.transsion.shorttv.ui.widget.ShortTVDiscoverHeaderView r6 = new com.transsion.shorttv.ui.widget.ShortTVDiscoverHeaderView
            java.lang.String r1 = r11.f65380e
            int r3 = r13.c()
            boolean r4 = r13.f()
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
        L_0x0103:
            r3 = r6
            goto L_0x0138
        L_0x0105:
            com.transsion.shorttv.ui.widget.ShortTvOpRankingView r6 = new com.transsion.shorttv.ui.widget.ShortTvOpRankingView
            java.lang.String r1 = r11.f65380e
            int r3 = r13.c()
            boolean r4 = r13.f()
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            goto L_0x0103
        L_0x0116:
            com.transsion.shorttv.ui.widget.ShortTvOpCustomView r6 = new com.transsion.shorttv.ui.widget.ShortTvOpCustomView
            java.lang.String r1 = r11.f65380e
            int r3 = r13.c()
            boolean r4 = r13.f()
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            goto L_0x0103
        L_0x0127:
            com.transsion.shorttv.ui.widget.ShortTvOpAppointmentView r6 = new com.transsion.shorttv.ui.widget.ShortTvOpAppointmentView
            java.lang.String r1 = r11.f65380e
            int r3 = r13.c()
            boolean r4 = r13.f()
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            goto L_0x0103
        L_0x0138:
            if (r3 == 0) goto L_0x013d
            r12.addView(r3)
        L_0x013d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.adapter.provider.a.b(com.chad.library.adapter.base.viewholder.BaseViewHolder, xs.a):void");
    }
}
