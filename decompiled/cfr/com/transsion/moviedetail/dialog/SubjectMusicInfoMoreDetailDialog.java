/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.dialog;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import cn.i;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.moviedetail.dialog.SubjectMusicInfoMoreDetailDialog$a;
import com.transsion.moviedetail.view.InfoExtendView;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import dn.d;
import dn.e;
import dn.f;
import ej.f$a;
import ej.f$b;
import g.a;
import hj.b;
import java.io.Serializable;
import java.util.Collection;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class SubjectMusicInfoMoreDetailDialog
extends BaseBottomDialogFragment {
    public static final SubjectMusicInfoMoreDetailDialog$a d;
    private Subject b;
    private String c;

    static {
        SubjectMusicInfoMoreDetailDialog$a subjectMusicInfoMoreDetailDialog$a;
        d = subjectMusicInfoMoreDetailDialog$a = new SubjectMusicInfoMoreDetailDialog$a(null);
    }

    public static /* synthetic */ void o0(SubjectMusicInfoMoreDetailDialog subjectMusicInfoMoreDetailDialog, Staff staff, View view) {
        SubjectMusicInfoMoreDetailDialog.x0(subjectMusicInfoMoreDetailDialog, staff, view);
    }

    public static /* synthetic */ void p0(SubjectMusicInfoMoreDetailDialog subjectMusicInfoMoreDetailDialog, Staff staff, View view) {
        SubjectMusicInfoMoreDetailDialog.w0(subjectMusicInfoMoreDetailDialog, staff, view);
    }

    public static /* synthetic */ void q0(SubjectMusicInfoMoreDetailDialog subjectMusicInfoMoreDetailDialog, View view) {
        SubjectMusicInfoMoreDetailDialog.s0(subjectMusicInfoMoreDetailDialog, view);
    }

    private static final void s0(SubjectMusicInfoMoreDetailDialog subjectMusicInfoMoreDetailDialog, View view) {
        BaseBottomDialogFragment.m0(subjectMusicInfoMoreDetailDialog, false, 1, null);
    }

    private final void t0(Staff object) {
        Object object2 = TheRouter.c("/movie/staff");
        String string2 = "staff";
        object = ((Navigator)object2).J(string2, (Serializable)object);
        object2 = this.getContext();
        if (object2 == null) {
            return;
        }
        Navigator.x((Navigator)object, (Context)object2, null, 2, null);
    }

    private final void u0(Subject object) {
        int n8;
        Object object2;
        if (object != null) {
            object2 = ((Subject)object).getDescription();
        } else {
            n8 = 0;
            object2 = null;
        }
        if (object2 != null && (n8 = object2.length()) != 0) {
            object2 = (i)this.getMViewBinding();
            if (object2 != null && (object2 = ((i)object2).b) != null) {
                ((InfoExtendView)object2).showData((Subject)object);
            }
            if ((object = (i)this.getMViewBinding()) != null && (object = ((i)object).b) != null) {
                jg.c.k((View)object);
            }
        } else {
            object = (i)this.getMViewBinding();
            if (object != null && (object = ((i)object).b) != null) {
                jg.c.g((View)object);
            }
        }
    }

    private final void v0(Subject object) {
        this.b = object;
        this.u0((Subject)object);
        Object object2 = (i)this.getMViewBinding();
        if (object2 != null) {
            int n8;
            Object object3 = ((i)object2).g;
            Object object4 = ((Subject)object).getTitle();
            ((TextView)object3).setText((CharSequence)object4);
            g.a(((Subject)object).getSubjectType());
            object3 = new SpannableStringBuilder();
            object4 = " | ";
            ((SpannableStringBuilder)object3).append((CharSequence)object4);
            Object object5 = ((Subject)object).getCountryName();
            int n9 = TextUtils.isEmpty((CharSequence)object5);
            if (n9 == 0) {
                object5 = ((Subject)object).getCountryName();
                ((SpannableStringBuilder)object3).append((CharSequence)object5);
            }
            object5 = ((Subject)object).getGenre();
            n9 = TextUtils.isEmpty((CharSequence)object5);
            int n10 = 2;
            if (n9 == 0) {
                n9 = ((SpannableStringBuilder)object3).length();
                if (n9 > n10) {
                    ((SpannableStringBuilder)object3).append((CharSequence)object4);
                }
                object5 = ((Subject)object).getGenre();
                ((SpannableStringBuilder)object3).append((CharSequence)object5);
            }
            if ((n9 = (int)(TextUtils.isEmpty((CharSequence)(object5 = ((Subject)object).getReleaseDate())) ? 1 : 0)) == 0) {
                n9 = ((SpannableStringBuilder)object3).length();
                if (n9 > n10) {
                    ((SpannableStringBuilder)object3).append((CharSequence)object4);
                }
                if ((object5 = ((Subject)object).getReleaseDate()) != null) {
                    n10 = 4;
                    object5 = StringsKt.y1((String)object5, n10);
                } else {
                    n9 = 0;
                    object5 = null;
                }
                ((SpannableStringBuilder)object3).append((CharSequence)object5);
            }
            object5 = ((Subject)object).getDurationSeconds();
            n10 = 0;
            if (object5 != null) {
                n9 = (Integer)object5;
            } else {
                n9 = 0;
                object5 = null;
            }
            if (n9 > 0) {
                ((SpannableStringBuilder)object3).append((CharSequence)object4);
                object4 = ((Subject)object).getDurationSeconds();
                if (object4 != null) {
                    n8 = (Integer)object4;
                } else {
                    n8 = 0;
                    object4 = null;
                }
                long l8 = n8;
                long l9 = 1000L;
                object4 = TimeUtilKt.n(l8 *= l9);
                ((SpannableStringBuilder)object3).append((CharSequence)object4);
            }
            object4 = ((i)object2).i;
            ((TextView)object4).setText((CharSequence)object3);
            object = ((Subject)object).getStaffList();
            if (object != null) {
                object3 = object;
                object3 = (Collection)object;
                boolean bl = object3.isEmpty();
                n8 = 8;
                if (!bl) {
                    object3 = ((Staff)(object = (Staff)object.get(0))).getAvatarUrl();
                    bl = TextUtils.isEmpty((CharSequence)object3);
                    if (bl) {
                        ((View)((i)object2).c).setVisibility(n8);
                        object = ((i)object2).e;
                        ((View)object).setVisibility(n8);
                    } else {
                        object3 = ej.f.a;
                        object4 = this.requireActivity();
                        object5 = "requireActivity(...)";
                        Intrinsics.g(object4, (String)object5);
                        object3 = ((f$a)object3).m((Context)object4);
                        object4 = ((Staff)object).getAvatarUrl();
                        if (object4 == null) {
                            object4 = "";
                        }
                        object3 = ((f$b)object3).g((String)object4);
                        object4 = ((i)object2).c;
                        object5 = "ivAvatar";
                        Intrinsics.g(object4, (String)object5);
                        ((f$b)object3).d((ImageView)object4);
                        object3 = ((i)object2).c;
                        object4 = new e(this, (Staff)object);
                        ((View)object3).setOnClickListener((View.OnClickListener)object4);
                        object3 = ((i)object2).e;
                        object4 = new f(this, (Staff)object);
                        ((View)object3).setOnClickListener((View.OnClickListener)object4);
                        object2 = ((i)object2).e;
                        object = ((Staff)object).getName();
                        ((TextView)object2).setText((CharSequence)object);
                    }
                } else {
                    ((View)((i)object2).c).setVisibility(n8);
                    object = ((i)object2).e;
                    ((View)object).setVisibility(n8);
                }
            }
        }
    }

    private static final void w0(SubjectMusicInfoMoreDetailDialog subjectMusicInfoMoreDetailDialog, Staff staff, View view) {
        subjectMusicInfoMoreDetailDialog.t0(staff);
    }

    private static final void x0(SubjectMusicInfoMoreDetailDialog subjectMusicInfoMoreDetailDialog, Staff staff, View view) {
        subjectMusicInfoMoreDetailDialog.t0(staff);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        Object object = (i)this.getMViewBinding();
        if (object != null && (object = ((i)object).d) != null) {
            d d9 = new d(this);
            ((View)object).setOnClickListener(d9);
        }
    }

    public void initViewData() {
        String string2;
        Object object;
        Object object2 = this.getArguments();
        Object object3 = null;
        if (object2 != null) {
            object = "data_key_resource_detectors";
            object2 = ((Bundle)object2).getSerializable((String)object);
        } else {
            object2 = null;
        }
        boolean bl = object2 instanceof Subject;
        object2 = bl ? (Subject)object2 : null;
        this.b = object2;
        object2 = object2 != null ? ((Subject)object2).getSubjectId() : null;
        this.c = (String)object2;
        object2 = this.getLogViewConfig();
        if (object2 != null) {
            bl = true;
            ((b)object2).k(bl);
        }
        if ((object2 = this.getLogViewConfig()) != null && (object2 = ((b)object2).g()) != null) {
            object = this.b;
            if (object == null || (object = ((Subject)object).getSubjectId()) == null) {
                object = "";
            }
            string2 = "subject_id";
            object2.put(string2, object);
        }
        if ((object2 = this.getLogViewConfig()) != null && (object2 = ((b)object2).g()) != null) {
            object = this.b;
            if (object != null) {
                object = ((Subject)object).getSubjectType();
            } else {
                bl = false;
                object = null;
            }
            object = String.valueOf(object);
            string2 = "subject_type";
            object2.put(string2, object);
        }
        if ((object2 = this.getLogViewConfig()) != null && (object2 = ((b)object2).g()) != null) {
            object = this.b;
            if (object != null) {
                object = ((Subject)object).getHasResource();
            } else {
                bl = false;
                object = null;
            }
            object = String.valueOf(object);
            string2 = "has_resource";
            object2.put(string2, object);
        }
        if ((object2 = (i)this.getMViewBinding()) != null && (object2 = ((i)object2).i) != null) {
            object = this.getContext();
            if (object != null) {
                int n8 = R$drawable.ic_tag_music;
                object = a.b((Context)object, n8);
            } else {
                bl = false;
                object = null;
            }
            ((AppCompatTextView)object2).setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable)object, null, null, null);
        }
        if ((object2 = this.b) != null) {
            g.a(((Subject)object2).getSubjectType());
            object3 = (i)this.getMViewBinding();
            if (object3 != null && (object3 = ((i)object3).g) != null) {
                object = ((Subject)object2).getTitle();
                ((TextView)object3).setText((CharSequence)object);
            }
            this.v0((Subject)object2);
        }
    }

    public void initViewModel() {
    }

    public b newLogViewConfig() {
        b b9 = new b("detail_info", false, 2, null);
        return b9;
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                this.logPause();
            } else {
                this.logResume();
            }
        }
    }

    public i r0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = i.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void retryLoadData() {
    }
}

