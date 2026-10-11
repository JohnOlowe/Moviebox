.class final LX/2006;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# instance fields
.field private final message:Landroid/widget/TextView;

.field private final more:Landroid/widget/TextView;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x46

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Landroid/widget/TextView;Landroid/widget/TextView;)V
    .locals 51

    move-object/from16 v2, p2

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2006;->message:Landroid/widget/TextView;

    iput-object v2, v0, LX/2006;->more:Landroid/widget/TextView;

    return-void
.end method

.method public static native ococ(Ljava/lang/Object;)Landroid/widget/TextView;
.end method

.method public static native snnn(Ljava/lang/Object;)Landroid/widget/TextView;
.end method


# virtual methods
.method public native onClick(Landroid/view/View;)V
.end method

.method public native onGlobalLayout()V
.end method
