package com.transsion.usercenter.setting.labelsfeedback.model;

import android.content.Context;
import com.blankj.utilcode.util.o;
import com.google.gson.annotations.SerializedName;
import com.tencent.mmkv.MMKV;
import com.transsion.usercenter.R$string;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b\t\u0018\u0000  2\u00020\u0001:\u0001!B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0002\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u00198\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/transsion/usercenter/setting/labelsfeedback/model/FbOption;", "Ljava/io/Serializable;", "<init>", "()V", "", "id", "", "name", "(ILjava/lang/String;)V", "selectedIndex", "Ljava/lang/Integer;", "getSelectedIndex", "()Ljava/lang/Integer;", "setSelectedIndex", "(Ljava/lang/Integer;)V", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "I", "getId", "()I", "setId", "(I)V", "", "options", "Ljava/util/List;", "getOptions", "()Ljava/util/List;", "setOptions", "(Ljava/util/List;)V", "Companion", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class FbOption implements Serializable {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public static final Lazy<MMKV> mmkv$delegate = LazyKt.b(new ax.a());
    @SerializedName("labelId")

    /* renamed from: id  reason: collision with root package name */
    private int f69563id;
    @SerializedName("labelName")
    private String name = "";
    private List<FbOption> options = CollectionsKt.l();
    private Integer selectedIndex;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final MMKV c() {
            return (MMKV) FbOption.mmkv$delegate.getValue();
        }

        public final List a(Context context) {
            Context context2 = context;
            Intrinsics.h(context2, "context");
            FbOptionList b11 = b();
            if (b11 != null) {
                return b11.getLabelList();
            }
            String string = context2.getString(R$string.feedback_viewing_experience);
            Intrinsics.g(string, "getString(...)");
            String string2 = context2.getString(R$string.feedback_subtitls);
            Intrinsics.g(string2, "getString(...)");
            String string3 = context2.getString(R$string.feedback_download);
            Intrinsics.g(string3, "getString(...)");
            String string4 = context2.getString(R$string.feedback_file_management);
            Intrinsics.g(string4, "getString(...)");
            String string5 = context2.getString(R$string.feedback_copyright);
            Intrinsics.g(string5, "getString(...)");
            String string6 = context2.getString(R$string.feedback_pornographic_content);
            Intrinsics.g(string6, "getString(...)");
            String string7 = context2.getString(R$string.other);
            Intrinsics.g(string7, "getString(...)");
            return CollectionsKt.o(new FbOption(1, string), new FbOption(2, string2), new FbOption(3, string3), new FbOption(4, string4), new FbOption(6, string5), new FbOption(7, string6), new FbOption(5, string7));
        }

        public final FbOptionList b() {
            String k11 = c().k("LAST_SERVER_OPTION");
            if (k11 == null) {
                k11 = "";
            }
            try {
                return (FbOptionList) o.d(k11, FbOptionList.class);
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }

        public final void d(FbOptionList fbOptionList) {
            if (fbOptionList != null) {
                try {
                    FbOption.Companion.c().v("LAST_SERVER_OPTION", o.j(fbOptionList));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        private a() {
        }
    }

    public FbOption() {
    }

    /* access modifiers changed from: private */
    public static final MMKV mmkv_delegate$lambda$0() {
        MMKV I = MMKV.I("feedback_mmkv");
        Intrinsics.g(I, "mmkvWithID(...)");
        return I;
    }

    public final int getId() {
        return this.f69563id;
    }

    public final String getName() {
        return this.name;
    }

    public final List<FbOption> getOptions() {
        return this.options;
    }

    public final Integer getSelectedIndex() {
        return this.selectedIndex;
    }

    public final void setId(int i11) {
        this.f69563id = i11;
    }

    public final void setName(String str) {
        Intrinsics.h(str, "<set-?>");
        this.name = str;
    }

    public final void setOptions(List<FbOption> list) {
        Intrinsics.h(list, "<set-?>");
        this.options = list;
    }

    public final void setSelectedIndex(Integer num) {
        this.selectedIndex = num;
    }

    public FbOption(int i11, String str) {
        Intrinsics.h(str, "name");
        this.f69563id = i11;
        this.name = str;
    }
}
