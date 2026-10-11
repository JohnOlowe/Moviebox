package com.transsion.tinker.lib.custom.check;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@Keep
/* compiled from: source */
public final class BffCheckUpdateData {
    @SerializedName("hotUpdates")
    public List<BffPatchInfo> hotUpdates;
}
