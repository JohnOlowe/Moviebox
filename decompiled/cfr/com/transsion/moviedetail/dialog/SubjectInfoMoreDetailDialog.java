/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import cn.p;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.helper.a;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.dialog.SubjectInfoMoreDetailDialog$a;
import com.transsion.moviedetail.fragment.StarringFragment;
import com.transsion.moviedetail.view.CustomTextViewGroup;
import com.transsion.moviedetail.view.InfoExtendView;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsion.ninegridview.ImageInfo;
import com.transsion.ninegridview.preview.ImagePreviewActivity;
import com.transsion.ninegridview.preview.ImagePreviewActivity$a;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import ej.f;
import ej.f$a;
import ej.f$b;
import hj.b;
import java.util.Collection;
import java.util.List;
import jg.c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class SubjectInfoMoreDetailDialog
extends BaseBottomDialogFragment {
    public static final SubjectInfoMoreDetailDialog$a d;
    private Subject b;
    private String c;

    static {
        SubjectInfoMoreDetailDialog$a subjectInfoMoreDetailDialog$a;
        d = subjectInfoMoreDetailDialog$a = new SubjectInfoMoreDetailDialog$a(null);
    }

    public static /* synthetic */ void o0(SubjectInfoMoreDetailDialog subjectInfoMoreDetailDialog, View view) {
        SubjectInfoMoreDetailDialog.s0(subjectInfoMoreDetailDialog, view);
    }

    public static /* synthetic */ void p0(SubjectInfoMoreDetailDialog subjectInfoMoreDetailDialog, View view) {
        SubjectInfoMoreDetailDialog.t0(subjectInfoMoreDetailDialog, view);
    }

    private final String q0(String string2) {
        int n8;
        int n9 = string2.length();
        if (n9 >= (n8 = 4)) {
            n9 = 0;
            string2 = string2.substring(0, n8);
            String string3 = "substring(...)";
            Intrinsics.g(string2, string3);
        }
        return string2;
    }

    private static final void s0(SubjectInfoMoreDetailDialog object, View object2) {
        object = object.b;
        if (object != null && (object = object.getCover()) != null) {
            int n8;
            float f9;
            Object object3 = a.a;
            int n9 = 60;
            a.j((a)object3, "detail_info", "preview", null, null, null, null, n9, null);
            object3 = new ImageInfo();
            Object object4 = object.getUrl();
            ((ImageInfo)object3).bigImageUrl = object4;
            object4 = object.getThumbnail();
            ((ImageInfo)object3).thumbnailUrl = object4;
            object4 = object.getHeight();
            float f10 = 0.0f;
            if (object4 != null) {
                int n10 = (Integer)object4;
                f9 = n10;
            } else {
                boolean bl = false;
                object4 = null;
                f9 = 0.0f;
            }
            ((ImageInfo)object3).imageViewHeight = f9;
            object = object.getWidth();
            if (object != null) {
                n8 = object.intValue();
                f10 = n8;
            }
            ((ImageInfo)object3).imageViewWidth = f10;
            n8 = 1;
            object = new ImageInfo[n8];
            object[0] = object3;
            object = CollectionsKt.q(object);
            object3 = ImagePreviewActivity.Companion;
            object2 = ((View)object2).getContext();
            object4 = "getContext(...)";
            Intrinsics.g(object2, (String)object4);
            ((ImagePreviewActivity$a)object3).a((Context)object2, 0, (List)object);
        }
    }

    private static final void t0(SubjectInfoMoreDetailDialog subjectInfoMoreDetailDialog, View view) {
        BaseBottomDialogFragment.m0(subjectInfoMoreDetailDialog, false, 1, null);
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
            object2 = (p)this.getMViewBinding();
            if (object2 != null && (object2 = ((p)object2).d) != null) {
                ((InfoExtendView)object2).showData((Subject)object);
            }
            if ((object = (p)this.getMViewBinding()) != null && (object = ((p)object).d) != null) {
                jg.c.k((View)object);
            }
        } else {
            object = (p)this.getMViewBinding();
            if (object != null && (object = ((p)object).d) != null) {
                jg.c.g((View)object);
            }
        }
    }

    private final void v0(Subject object) {
        boolean bl;
        int n8;
        Object object2;
        if (object != null && (object2 = ((Subject)object).getSubjectType()) != null) {
            int n9 = ((Number)object2).intValue();
            SubjectType subjectType = SubjectType.AUDIO;
            n8 = subjectType.getValue();
            SubjectType subjectType2 = SubjectType.MUSIC;
            int n10 = subjectType2.getValue();
            if (n9 <= n10 && n8 <= n9) {
                return;
            }
        }
        if (object != null) {
            object = ((Subject)object).getStaffList();
        } else {
            bl = false;
            object = null;
        }
        object = (Collection)object;
        if (object != null && !(bl = object.isEmpty())) {
            object = this.getChildFragmentManager();
            Intrinsics.g(object, "getChildFragmentManager(...)");
            object = ((FragmentManager)object).p();
            Intrinsics.g(object, "beginTransaction()");
            object2 = new StarringFragment();
            n8 = R$id.fl_starring;
            ((w)object).s(n8, (Fragment)object2);
            ((w)object).j();
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        View.OnClickListener onClickListener;
        Object object = (p)this.getMViewBinding();
        if (object != null && (object = ((p)object).f) != null) {
            onClickListener = new dn.b(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (p)this.getMViewBinding()) != null && (object = ((p)object).j) != null) {
            onClickListener = new dn.c(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    public void initViewData() {
        Object object;
        int n8;
        Object object2;
        Object object3;
        Object object4;
        Object object5 = null;
        int n9 = 1;
        Object object6 = this.getArguments();
        int n10 = 0;
        Object object7 = null;
        if (object6 != null) {
            object4 = "data_key_resource_detectors";
            object6 = ((Bundle)object6).getSerializable((String)object4);
        } else {
            object6 = null;
        }
        int n11 = object6 instanceof Subject;
        object6 = n11 != 0 ? (Subject)object6 : null;
        this.b = object6;
        object6 = object6 != null ? ((Subject)object6).getSubjectId() : null;
        this.c = (String)object6;
        object6 = this.getLogViewConfig();
        if (object6 != null) {
            ((b)object6).k(n9 != 0);
        }
        object6 = this.getLogViewConfig();
        object4 = "";
        if (object6 != null && (object6 = ((b)object6).g()) != null) {
            object3 = this.b;
            if (object3 == null || (object3 = ((Subject)object3).getSubjectId()) == null) {
                object3 = object4;
            }
            object2 = "subject_id";
            object6.put(object2, object3);
        }
        if ((object6 = this.getLogViewConfig()) != null && (object6 = ((b)object6).g()) != null) {
            object3 = this.b;
            if (object3 != null) {
                object3 = ((Subject)object3).getSubjectType();
            } else {
                n8 = 0;
                object3 = null;
            }
            object3 = String.valueOf(object3);
            object2 = "subject_type";
            object6.put(object2, object3);
        }
        if ((object6 = this.getLogViewConfig()) != null && (object6 = ((b)object6).g()) != null) {
            object3 = this.b;
            if (object3 != null) {
                object3 = ((Subject)object3).getHasResource();
            } else {
                n8 = 0;
                object3 = null;
            }
            object3 = String.valueOf(object3);
            object2 = "has_resource";
            object6.put(object2, object3);
        }
        if ((object6 = (p)this.getMViewBinding()) != null && (object6 = ((p)object6).f) != null) {
            object3 = f.a;
            object2 = this.requireContext();
            object = "requireContext(...)";
            Intrinsics.g(object2, (String)object);
            object3 = ((f$a)object3).m((Context)object2);
            object2 = this.b;
            if (object2 == null || (object2 = ((Subject)object2).getCover()) == null || (object2 = ((Cover)object2).getUrl()) == null) {
                object2 = object4;
            }
            object3 = ((f$b)object3).g((String)object2);
            object2 = this.b;
            if (object2 == null || (object2 = ((Subject)object2).getCover()) == null || (object2 = ((Cover)object2).getThumbnail()) == null) {
                object2 = object4;
            }
            object3 = ((f$b)object3).l((String)object2);
            ((f$b)object3).d((ImageView)object6);
        }
        if ((object6 = this.b) != null) {
            int n12;
            String[] stringArray;
            Object object8;
            object3 = ((Subject)object6).getSubjectType();
            n8 = g.a((Integer)object3);
            object2 = (p)this.getMViewBinding();
            if (object2 != null && (object2 = ((p)object2).e) != null) {
                ((AppCompatImageView)object2).setImageResource(n8);
            }
            if ((object3 = (p)this.getMViewBinding()) != null && (object3 = ((p)object3).m) != null) {
                object2 = ((Subject)object6).getTitle();
                ((TextView)object3).setText((CharSequence)object2);
            }
            object3 = ((Subject)object6).getSeNum();
            object2 = ",";
            if (object3 != null) {
                n8 = ((Number)object3).intValue();
                if (n8 > n9) {
                    object = this.getContext();
                    if (object != null) {
                        n10 = R$string.movie_detail_seasons;
                        object3 = n8;
                        object8 = new Object[n9];
                        object8[0] = object3;
                        object7 = ((Context)object).getString(n10, (Object[])object8);
                    }
                    if ((object8 = (p)this.getMViewBinding()) != null && (object8 = ((p)object8).p) != null) {
                        if (object7 != null) {
                            object4 = object7;
                        }
                        ((TextView)object8).setText((CharSequence)object4);
                    }
                } else {
                    object = ((Subject)object6).getSubtitles();
                    if (object != null && (object7 = StringsKt.S0((CharSequence)object, stringArray = new String[]{object2}, false, 0, n12 = 6, null)) != null) {
                        object7 = (Collection)object7;
                        n10 = object7.size();
                    } else {
                        n10 = 0;
                        object7 = null;
                    }
                    n11 = 10;
                    if (n10 > n11) {
                        object7 = (p)this.getMViewBinding();
                        if (object7 != null && (object7 = ((p)object7).p) != null) {
                            object4 = Utils.a();
                            n8 = R$string.movie_detail_subtitles_count;
                            object8 = new Object[n9];
                            object8[0] = object = "10+";
                            object8 = ((Context)object4).getString(n8, (Object[])object8);
                            ((TextView)object7).setText((CharSequence)object8);
                        }
                    } else if (n10 > n9) {
                        object4 = (p)this.getMViewBinding();
                        if (object4 != null && (object4 = ((p)object4).p) != null) {
                            object3 = Utils.a();
                            int n13 = R$string.movie_detail_subtitles_count;
                            object7 = String.valueOf(n10);
                            object8 = new Object[n9];
                            object8[0] = object7;
                            object8 = ((Context)object3).getString(n13, (Object[])object8);
                            ((TextView)object4).setText((CharSequence)object8);
                        }
                    } else {
                        object8 = (p)this.getMViewBinding();
                        if (object8 != null && (object8 = ((p)object8).p) != null) {
                            jg.c.g((View)object8);
                        }
                        if ((object8 = (p)this.getMViewBinding()) != null && (object8 = ((p)object8).s) != null) {
                            jg.c.g((View)object8);
                        }
                    }
                }
            }
            if ((n9 = ((Subject)object6).isMusicType()) != 0) {
                object8 = (p)this.getMViewBinding();
                if (object8 != null && (object8 = ((p)object8).h) != null) {
                    jg.c.g((View)object8);
                }
                if ((object8 = (p)this.getMViewBinding()) != null && (object8 = ((p)object8).o) != null) {
                    jg.c.g((View)object8);
                }
                if ((object8 = ((Subject)object6).getCountryName()) != null && (object7 = (p)this.getMViewBinding()) != null && (object7 = ((p)object7).k) != null) {
                    ((CustomTextViewGroup)object7).setText((String)object8);
                }
                if ((object = ((Subject)object6).getGenre()) != null) {
                    stringArray = new String[]{object2};
                    n12 = 6;
                    object5 = ((Object)StringsKt.n1((String)StringsKt.S0((CharSequence)object, stringArray, false, 0, n12, null).get(0))).toString();
                    object8 = (p)this.getMViewBinding();
                    if (object8 != null && (object8 = ((p)object8).r) != null) {
                        ((CustomTextViewGroup)object8).setText((String)object5);
                    }
                }
                if ((object5 = ((Subject)object6).getReleaseDate()) != null && (object8 = (p)this.getMViewBinding()) != null && (object8 = ((p)object8).q) != null) {
                    object5 = this.q0((String)object5);
                    ((CustomTextViewGroup)object8).setText((String)object5);
                }
            } else {
                object8 = ((Subject)object6).getRestrictLevel();
                if (object8 != null && (object7 = (p)this.getMViewBinding()) != null && (object7 = ((p)object7).n) != null) {
                    ((CustomTextViewGroup)object7).setText((String)object8);
                }
                if ((object8 = ((Subject)object6).getReleaseDate()) != null && (object7 = (p)this.getMViewBinding()) != null && (object7 = ((p)object7).q) != null) {
                    object8 = this.q0((String)object8);
                    ((CustomTextViewGroup)object7).setText((String)object8);
                }
                if ((object8 = ((Subject)object6).getCountryName()) != null && (object7 = (p)this.getMViewBinding()) != null && (object7 = ((p)object7).k) != null) {
                    ((CustomTextViewGroup)object7).setText((String)object8);
                }
                if ((object = ((Subject)object6).getGenre()) != null) {
                    stringArray = new String[]{object2};
                    n12 = 6;
                    object5 = ((Object)StringsKt.n1((String)StringsKt.S0((CharSequence)object, stringArray, false, 0, n12, null).get(0))).toString();
                    object8 = (p)this.getMViewBinding();
                    if (object8 != null && (object8 = ((p)object8).r) != null) {
                        ((CustomTextViewGroup)object8).setText((String)object5);
                    }
                }
                if ((object5 = (p)this.getMViewBinding()) != null && (object5 = ((p)object5).o) != null) {
                    object8 = ((Subject)object6).getImdbRate();
                    ((TextView)object5).setText((CharSequence)object8);
                }
            }
            object5 = this.b;
            this.u0((Subject)object5);
            object5 = this.b;
            this.v0((Subject)object5);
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

    public p r0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = p.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void retryLoadData() {
    }
}

