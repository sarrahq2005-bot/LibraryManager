/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package libraryManager;

/**
 *
 * @author taif
 */
public class UndoAction {
    
    /*
    private String actionType; //استعارة ولا ارجاع
private Book book;  //الكتاب اللي صارت عليه العملية
private Borrowing affectedBorrowing;   //سجل الاستعارة القديم اللي تغيرت حالته بسبب العملية
private Borrowing allocatedBorrowing;  //سجل الاستعارة الجديد إذا تم إعطاء نسخة لطالب من قائمة الانتظار عند الإرجاع
private int previousAvailableCopies;   //عدد النسخ المتاحة قبل تنفيذ العملية
    
    public UndoAction(...) 
public String getActionType() 
public Book getBook()
public Borrowing getAffectedBorrowing()
public Borrowing getAllocatedBorrowing()
public int getPreviousAvailableCopies() 
    
    //مهممممممم
      هذا الكلاس وظيفته تخزين معلومات العملية فقط  
    اما تنفيذ عملية التراجع نفسه هيكون في ميثود undoLastOperation() الموجودة في كلاس Library
    //شو اللي هيصير مع كل سيناريو
    استعارة عادية
    - لطالب يستعير كتابًا.
- ننشئ Borrowing جديدًا.
- ننقص عدد النسخ المتاحة.
- نخزن العملية في undoStack
    
    -ارجاع كتاب مع وجود طالب في قائمة الانتظار
    - الطالب الأول يُرجع الكتاب.
- الطالب التالي يحصل على النسخة مباشرة.
- سجل استعارة الأول يصبح Returned.
- ننشئ سجل استعارة جديدًا للطالب التالي.
- نخزن السجلين في UndoAction
    */
    
}
