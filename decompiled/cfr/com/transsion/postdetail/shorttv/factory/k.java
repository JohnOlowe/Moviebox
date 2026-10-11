/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.factory;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.transsion.postdetail.shorttv.factory.k$a;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.ShareDialogFragment$a;
import com.transsion.share.share.a;
import kotlin.jvm.internal.Intrinsics;

public final class k
implements qs.k {
    private ShareDialogFragment a;

    private final ShareDialogFragment b(String string2, String string3, String string4) {
        ShareDialogFragment$a shareDialogFragment$a = ShareDialogFragment.s;
        PostType postType = PostType.SHORT_TV_TYPE;
        return ShareDialogFragment$a.b(shareDialogFragment$a, postType, string2, "", "TYPE_SUBJECT", string3, null, false, false, false, string4, null, null, 3072, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Fragment object, String object2, String object3, String string2) {
        Exception exception2;
        block7: {
            String string3 = "share";
            Intrinsics.h(string2, "pageName");
            ShareDialogFragment shareDialogFragment = this.a;
            if (shareDialogFragment == null) {
                if (object2 == null) {
                    object2 = "";
                }
                this.a = object2 = this.b((String)object2, (String)object3, string2);
                if (object2 != null) {
                    object3 = new k$a();
                    ((ShareDialogFragment)object2).G0((a)object3);
                }
            }
            if (object == null) return;
            try {
                boolean bl = ((Fragment)object).isAdded();
                boolean bl2 = true;
                if (bl != bl2) return;
                object = ((Fragment)object).getChildFragmentManager();
                ((FragmentManager)object).g0();
                object2 = this.a;
                if (object2 != null && (bl = ((Fragment)object2).isAdded()) == bl2) {
                    return;
                }
            }
            catch (Exception exception2) {
                break block7;
            }
            object2 = ((FragmentManager)object).k0(string3);
            if (object2 != null) {
                return;
            }
            object2 = this.a;
            if (object2 == null) return;
            ((DialogFragment)object2).show((FragmentManager)object, string3);
            return;
        }
        exception2.printStackTrace();
    }
}

