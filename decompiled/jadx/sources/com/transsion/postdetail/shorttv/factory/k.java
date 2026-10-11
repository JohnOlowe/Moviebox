package com.transsion.postdetail.shorttv.factory;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class k implements qs.k {

    /* renamed from: a  reason: collision with root package name */
    private ShareDialogFragment f58106a;

    private final ShareDialogFragment b(String str, String str2, String str3) {
        return ShareDialogFragment.a.b(ShareDialogFragment.f64753s, PostType.SHORT_TV_TYPE, str, "", "TYPE_SUBJECT", str2, (String) null, false, false, false, str3, (String) null, (String) null, 3072, (Object) null);
    }

    public void a(Fragment fragment, String str, String str2, String str3) {
        ShareDialogFragment shareDialogFragment;
        Intrinsics.h(str3, "pageName");
        if (this.f58106a == null) {
            if (str == null) {
                str = "";
            }
            ShareDialogFragment b11 = b(str, str2, str3);
            this.f58106a = b11;
            if (b11 != null) {
                b11.G0(new a());
            }
        }
        if (fragment != null) {
            try {
                if (fragment.isAdded()) {
                    FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                    childFragmentManager.g0();
                    ShareDialogFragment shareDialogFragment2 = this.f58106a;
                    if (shareDialogFragment2 != null && shareDialogFragment2.isAdded()) {
                        return;
                    }
                    if (childFragmentManager.k0("share") == null && (shareDialogFragment = this.f58106a) != null) {
                        shareDialogFragment.show(childFragmentManager, "share");
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: source */
    public static final class a implements com.transsion.share.share.a {
        a() {
        }

        public void a(String str, PostType postType) {
            Intrinsics.h(str, "id");
        }

        public void c(String str, String str2, String str3, String str4) {
            Intrinsics.h(str, "url");
            Intrinsics.h(str2, "fileName");
            Intrinsics.h(str3, "fileSize");
            Intrinsics.h(str4, "fileImage");
        }

        public void d(String str) {
            Intrinsics.h(str, "id");
        }

        public void e(String str) {
            a.C0741a.c(this, str);
        }

        public void b(String str) {
        }
    }
}
