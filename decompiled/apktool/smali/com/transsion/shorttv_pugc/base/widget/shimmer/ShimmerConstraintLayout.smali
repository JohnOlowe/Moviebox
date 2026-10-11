.class public Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;
.super Landroidx/constraintlayout/widget/ConstraintLayout;
.source "source.java"


# instance fields
.field private final a:Landroid/graphics/Paint;

.field private final b:Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;

.field private c:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;-><init>(Landroid/content/Context;)V

    .line 2
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->a:Landroid/graphics/Paint;

    .line 3
    new-instance v0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;

    invoke-direct {v0}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;-><init>()V

    iput-object v0, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->b:Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;

    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->c:Z

    const/4 v0, 0x0

    .line 5
    invoke-direct {p0, p1, v0}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->init(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 6
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/widget/ConstraintLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 7
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->a:Landroid/graphics/Paint;

    .line 8
    new-instance v0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;

    invoke-direct {v0}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;-><init>()V

    iput-object v0, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->b:Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;

    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->c:Z

    .line 10
    invoke-direct {p0, p1, p2}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->init(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 11
    invoke-direct {p0, p1, p2, p3}, Landroidx/constraintlayout/widget/ConstraintLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 12
    new-instance p3, Landroid/graphics/Paint;

    invoke-direct {p3}, Landroid/graphics/Paint;-><init>()V

    iput-object p3, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->a:Landroid/graphics/Paint;

    .line 13
    new-instance p3, Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;

    invoke-direct {p3}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;-><init>()V

    iput-object p3, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->b:Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;

    const/4 p3, 0x1

    .line 14
    iput-boolean p3, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->c:Z

    .line 15
    invoke-direct {p0, p1, p2}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->init(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0
    .annotation build Landroid/annotation/TargetApi;
        value = 0x15
    .end annotation

    .line 16
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/constraintlayout/widget/ConstraintLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 17
    new-instance p3, Landroid/graphics/Paint;

    invoke-direct {p3}, Landroid/graphics/Paint;-><init>()V

    iput-object p3, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->a:Landroid/graphics/Paint;

    .line 18
    new-instance p3, Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;

    invoke-direct {p3}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;-><init>()V

    iput-object p3, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->b:Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;

    const/4 p3, 0x1

    .line 19
    iput-boolean p3, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->c:Z

    .line 20
    invoke-direct {p0, p1, p2}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->init(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method private init(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, v0, v1}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->b:Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;

    .line 11
    .line 12
    invoke-virtual {v1, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 13
    .line 14
    .line 15
    if-nez p2, :cond_0

    .line 16
    .line 17
    new-instance p1, Lcom/transsion/shorttv_pugc/base/widget/shimmer/a$a;

    .line 18
    .line 19
    invoke-direct {p1}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/a$a;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/a$b;->a()Lcom/transsion/shorttv_pugc/base/widget/shimmer/a;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->setShimmer(Lcom/transsion/shorttv_pugc/base/widget/shimmer/a;)Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    sget-object v1, Lcom/transsion/shorttv/R$styleable;->ShortTvShimmerConstraintLayout:[I

    .line 31
    .line 32
    invoke-virtual {p1, p2, v1, v0, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    :try_start_0
    sget p2, Lcom/transsion/shorttv/R$styleable;->ShortTvShimmerConstraintLayout_short_tv_shimmer_colored:I

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    if-eqz p2, :cond_1

    .line 43
    .line 44
    sget p2, Lcom/transsion/shorttv/R$styleable;->ShortTvShimmerConstraintLayout_short_tv_shimmer_colored:I

    .line 45
    .line 46
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    if-eqz p2, :cond_1

    .line 51
    .line 52
    new-instance p2, Lcom/transsion/shorttv_pugc/base/widget/shimmer/a$c;

    .line 53
    .line 54
    invoke-direct {p2}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/a$c;-><init>()V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :catchall_0
    move-exception p2

    .line 59
    goto :goto_1

    .line 60
    :cond_1
    new-instance p2, Lcom/transsion/shorttv_pugc/base/widget/shimmer/a$a;

    .line 61
    .line 62
    invoke-direct {p2}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/a$a;-><init>()V

    .line 63
    .line 64
    .line 65
    :goto_0
    invoke-virtual {p2, p1}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/a$b;->c(Landroid/content/res/TypedArray;)Lcom/transsion/shorttv_pugc/base/widget/shimmer/a$b;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    invoke-virtual {p2}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/a$b;->a()Lcom/transsion/shorttv_pugc/base/widget/shimmer/a;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p0, p2}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->setShimmer(Lcom/transsion/shorttv_pugc/base/widget/shimmer/a;)Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :goto_1
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 81
    .line 82
    .line 83
    throw p2
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
.end method


# virtual methods
.method public dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->c:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->b:Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;->draw(Landroid/graphics/Canvas;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
.end method

.method public hideShimmer()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->stopShimmer()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->c:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 8
    .line 9
    .line 10
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
.end method

.method public isShimmerStarted()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->b:Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;->a()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
.end method

.method public isShimmerVisible()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->c:Z

    .line 2
    .line 3
    return v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
.end method

.method public onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->c:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->b:Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;->b()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
.end method

.method public onDetachedFromWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->stopShimmer()V

    .line 5
    .line 6
    .line 7
    return-void
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
.end method

.method public onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Landroidx/constraintlayout/widget/ConstraintLayout;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    iget-object p3, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->b:Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;

    .line 13
    .line 14
    const/4 p4, 0x0

    .line 15
    invoke-virtual {p3, p4, p4, p1, p2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 16
    .line 17
    .line 18
    return-void
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
.end method

.method protected onVisibilityChanged(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->onVisibilityChanged(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    iget-boolean p1, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->c:Z

    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    iget-object p1, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->b:Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;->b()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p0}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->stopShimmer()V

    .line 23
    .line 24
    .line 25
    :cond_1
    :goto_0
    return-void
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setShimmer(Lcom/transsion/shorttv_pugc/base/widget/shimmer/a;)Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;
    .locals 1
    .param p1    # Lcom/transsion/shorttv_pugc/base/widget/shimmer/a;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->b:Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;->d(Lcom/transsion/shorttv_pugc/base/widget/shimmer/a;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-boolean p1, p1, Lcom/transsion/shorttv_pugc/base/widget/shimmer/a;->o:Z

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x2

    .line 13
    iget-object v0, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->a:Landroid/graphics/Paint;

    .line 14
    .line 15
    invoke-virtual {p0, p1, v0}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p0, p1, v0}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 22
    .line 23
    .line 24
    :goto_0
    return-object p0
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
.end method

.method public setShimmerListener(Landroid/animation/Animator$AnimatorListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->b:Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;->e(Landroid/animation/Animator$AnimatorListener;)V

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
.end method

.method public showShimmer(Z)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->c:Z

    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->startShimmer()V

    .line 7
    .line 8
    .line 9
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 10
    .line 11
    .line 12
    return-void
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
.end method

.method public startShimmer()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->b:Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;

    invoke-virtual {v0}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;->f()V

    return-void
.end method

.method public startShimmer(ILandroid/animation/AnimatorListenerAdapter;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->b:Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;

    invoke-virtual {v0, p1, p2}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;->g(ILandroid/animation/AnimatorListenerAdapter;)V

    return-void
.end method

.method public stopShimmer()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->b:Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;->h()V

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
.end method

.method protected verifyDrawable(Landroid/graphics/drawable/Drawable;)Z
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->verifyDrawable(Landroid/graphics/drawable/Drawable;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/transsion/shorttv_pugc/base/widget/shimmer/ShimmerConstraintLayout;->b:Lcom/transsion/shorttv_pugc/base/widget/shimmer/b;

    .line 8
    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 15
    :goto_1
    return p1
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
.end method
