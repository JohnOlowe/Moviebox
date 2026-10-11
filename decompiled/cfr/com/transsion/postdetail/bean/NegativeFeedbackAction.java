/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class NegativeFeedbackAction {
    private final String actionType;
    private final String iconUrl;
    private final Integer sort;
    private final String submitToastText;
    private final String title;

    public NegativeFeedbackAction() {
        this(null, null, null, null, null, 31, null);
    }

    public NegativeFeedbackAction(String string2, String string3, String string4, Integer n8, String string5) {
        this.actionType = string2;
        this.title = string3;
        this.submitToastText = string4;
        this.sort = n8;
        this.iconUrl = string5;
    }

    public /* synthetic */ NegativeFeedbackAction(String object, String object2, String string2, Integer object3, String object4, int n8, DefaultConstructorMarker object5) {
        String string3;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object5 = null;
        } else {
            object5 = object;
        }
        int n10 = n8 & 2;
        Object object6 = n10 != 0 ? null : object2;
        n10 = n8 & 4;
        String string4 = n10 != 0 ? null : string2;
        n10 = n8 & 8;
        Object object7 = n10 != 0 ? null : object3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            n8 = 0;
            string3 = null;
        } else {
            string3 = object4;
        }
        object = this;
        object2 = object5;
        string2 = object6;
        object3 = string4;
        object4 = object7;
        this((String)object5, (String)object6, string4, (Integer)object7, string3);
    }

    public static /* synthetic */ NegativeFeedbackAction copy$default(NegativeFeedbackAction negativeFeedbackAction, String string2, String object, String string3, Integer object2, String string4, int n8, Object object3) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = negativeFeedbackAction.actionType;
        }
        if ((n9 = n8 & 2) != 0) {
            object = negativeFeedbackAction.title;
        }
        object3 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = negativeFeedbackAction.submitToastText;
        }
        String string5 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = negativeFeedbackAction.sort;
        }
        Integer n11 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string4 = negativeFeedbackAction.iconUrl;
        }
        String string6 = string4;
        object = negativeFeedbackAction;
        string3 = string2;
        object2 = object3;
        string4 = string5;
        object3 = string6;
        return negativeFeedbackAction.copy(string2, (String)object2, string5, n11, string6);
    }

    public final String component1() {
        return this.actionType;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.submitToastText;
    }

    public final Integer component4() {
        return this.sort;
    }

    public final String component5() {
        return this.iconUrl;
    }

    public final NegativeFeedbackAction copy(String string2, String string3, String string4, Integer n8, String string5) {
        NegativeFeedbackAction negativeFeedbackAction = new NegativeFeedbackAction(string2, string3, string4, n8, string5);
        return negativeFeedbackAction;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof NegativeFeedbackAction;
        if (!bl2) {
            return false;
        }
        object = (NegativeFeedbackAction)object;
        Object object2 = this.actionType;
        Object object3 = ((NegativeFeedbackAction)object).actionType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((NegativeFeedbackAction)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.submitToastText;
        object3 = ((NegativeFeedbackAction)object).submitToastText;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.sort;
        object3 = ((NegativeFeedbackAction)object).sort;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.iconUrl;
        object = ((NegativeFeedbackAction)object).iconUrl;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final Integer getSort() {
        return this.sort;
    }

    public final String getSubmitToastText() {
        return this.submitToastText;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.actionType;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.title;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.submitToastText;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.sort;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.iconUrl;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.actionType;
        String string3 = this.title;
        String string4 = this.submitToastText;
        Integer n8 = this.sort;
        String string5 = this.iconUrl;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NegativeFeedbackAction(actionType=");
        stringBuilder.append(string2);
        stringBuilder.append(", title=");
        stringBuilder.append(string3);
        stringBuilder.append(", submitToastText=");
        stringBuilder.append(string4);
        stringBuilder.append(", sort=");
        stringBuilder.append(n8);
        stringBuilder.append(", iconUrl=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

