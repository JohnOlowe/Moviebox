.class final LX/2032;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field private final context:Landroid/content/Context;

.field private final dialog:Landroid/app/Dialog;

.field private final id:I

.field private final toggle:Landroid/widget/CompoundButton;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x3f

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Landroid/content/Context;ILandroid/widget/CompoundButton;Landroid/app/Dialog;)V
    .locals 51

    move-object/from16 v4, p4

    move-object/from16 v3, p3

    move/from16 v2, p2

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2032;->context:Landroid/content/Context;

    iput v2, v0, LX/2032;->id:I

    iput-object v3, v0, LX/2032;->toggle:Landroid/widget/CompoundButton;

    iput-object v4, v0, LX/2032;->dialog:Landroid/app/Dialog;

    return-void
.end method

.method public static native cooo()V
.end method

.method public static native ncsn(Ljava/lang/Object;)Landroid/app/Dialog;
.end method

.method public static native ocos(Ljava/lang/Object;)I
.end method

.method public static native ssos(Ljava/lang/Object;)Landroid/content/Context;
.end method


# virtual methods
.method public native onClick(Landroid/view/View;)V
.end method
